package com.callmeprady.androidtutorials.stripe


import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.stripe.android.PaymentConfiguration
import com.stripe.android.paymentsheet.PaymentSheet
import com.stripe.android.paymentsheet.PaymentSheetResult


@Composable
fun PayPage(securePaymentApiService : SecurePaymentApiService){

    /**
     * gives callback for success, error & cancelled events
     */
    val paymentSheet = remember { PaymentSheet.Builder{ paymentSheetResult ->

        when(paymentSheetResult){
            is PaymentSheetResult.Canceled -> {

            }
            is PaymentSheetResult.Completed -> {

            }
            is PaymentSheetResult.Failed -> {

            }
        }
    }
    }.build()


    /**
     * Next, fetch the PaymentIntent client secret,
     *         Customer Session client secret,
     *         Customer ID,
     *         and publishable key
     *         from the endpoint you created in the previous step.
     * Set the publishable key using PaymentConfiguration and store the others for use when you present the PaymentSheet.
     */
    val context = LocalContext.current
    var customerConfig by remember { mutableStateOf<PaymentSheet.CustomerConfiguration?>(null) }
    var paymentIntentClientSecret by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(context) {
        // Make a request to your own server and retrieve payment configurations
        val networkResult = securePaymentApiService.getPaymentConfig()
        if (networkResult.isSuccess) {
            networkResult.getOrNull()?.let { netRes ->
                paymentIntentClientSecret = netRes.paymentIntent
                customerConfig = PaymentSheet.CustomerConfiguration.createWithCustomerSession(
                    id = netRes.customer,
                    clientSecret = netRes.customerSessionClientSecret
                )
                PaymentConfiguration.init(context, netRes.publishableKey)

            }
        }
    }


    /**
     * When the customer taps your checkout button,
     * call presentWithPaymentIntent to present the payment sheet.
     * After the customer completes the payment,
     * the sheet dismisses and the PaymentSheetResultCallback is called with a PaymentSheetResult.
     */
    Button({

        val currentConfig = customerConfig
        val currentClientSecret = paymentIntentClientSecret

        if (currentConfig != null && currentClientSecret != null) {
            presentPaymentSheet(paymentSheet, currentConfig, currentClientSecret)
        }

    }) {
        Text("Click to initiate payment")
    }


}


/**
 * Setting allowsDelayedPaymentMethods to true allows delayed notification payment methods like US bank accounts.
 * For these payment methods, the final payment status isn’t known when the PaymentSheet completes,
 * and instead succeeds or fails later.
 * If you support these types of payment methods,
 *       inform the customer their order is confirmed and only fulfill their order
 *       (for example, ship their product) when the payment is successful.
 *
 *
 *       ======== google pay enable ===========
 *
 *       1. manifest ->
 *       <application>
 *   ...
 *   <meta-data
 *     android:name="com.google.android.gms.wallet.api.enabled"
 *     android:value="true" />
 * </application>
 *
 *    2. add google pay config to configuration object=======
 *       val googlePayConfiguration = PaymentSheet.GooglePayConfiguration(
 *   environment = PaymentSheet.GooglePayConfiguration.Environment.Test,
 *   countryCode = "US",
 *   currencyCode = "USD" // Required for Setup Intents, optional for Payment Intents
 * )
 * val configuration = PaymentSheet.Configuration.Builder(merchantDisplayName = "My merchant name")
 *   .googlePay(googlePayConfiguration)
 *   .build()
 */
private fun presentPaymentSheet(
    paymentSheet: PaymentSheet,
    customerConfig: PaymentSheet.CustomerConfiguration,
    paymentIntentClientSecret: String
) {
    paymentSheet.presentWithPaymentIntent(
        paymentIntentClientSecret,
        PaymentSheet.Configuration.Builder(merchantDisplayName = "Call me prady store")
            .customer(customerConfig)

            // Set `allowsDelayedPaymentMethods` to true if your business handles
            // delayed notification payment methods like US bank accounts.
            .allowsDelayedPaymentMethods(true)
            .build()
    )
}
