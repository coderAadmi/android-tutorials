package com.callmeprady.androidtutorials.caching

import android.app.Application
import okhttp3.Cache
import okhttp3.Interceptor
import okhttp3.OkHttp
import okhttp3.OkHttpClient
import okhttp3.Response
import java.io.File

fun provideOkHttpClient(context : Application): OkHttpClient {
    return OkHttpClient()
        .newBuilder()
        .cache(Cache(File(context.cacheDir,"myapp"),10*1024))
        .addInterceptor(object : Interceptor{
            override fun intercept(chain: Interceptor.Chain): Response {
                val response = chain.proceed(chain.request()).apply {

                }
                return response
            }

        })
        .build()
}