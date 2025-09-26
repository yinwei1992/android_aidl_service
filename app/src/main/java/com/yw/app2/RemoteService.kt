package com.yw.app2

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.os.RemoteCallbackList
import android.util.Log
import com.yw.IClientCallback
import com.yw.IRemoteService
import kotlin.ranges.until


public  class RemoteService: Service() {

    private var callbacks = RemoteCallbackList<IClientCallback>()

    private val binder = object : IRemoteService.Stub() {
        override fun sendMessage(msg: String?) {
            Log.i("app111","msg::$msg")
            notifyClients("app2:$msg")
        }

        override fun registerCallback(cb: IClientCallback?) {
            callbacks.register(cb)
        }

        override fun unregisterCallback(cb: IClientCallback?) {
           callbacks.unregister(cb)
        }

    }

    private fun notifyClients(msg: String) {
        val n = callbacks.beginBroadcast()
        for (i in 0 until n) {
            try {
                callbacks.getBroadcastItem(i)?.onMessageReceived(msg)
            }catch (e: Exception){
                e.printStackTrace()
            }
        }
        callbacks.finishBroadcast()
    }


    override fun onBind(p0: Intent?): IBinder? = binder
}