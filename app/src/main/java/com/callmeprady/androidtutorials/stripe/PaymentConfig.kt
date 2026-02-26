package com.callmeprady.androidtutorials.stripe

data class PaymentConfig(
    val paymentIntent : String,
    val customer : String,
    val customerSessionClientSecret : String,
    val publishableKey : String
)


interface SecurePaymentApiService{
    suspend fun getPaymentConfig(): Result<PaymentConfig>
}