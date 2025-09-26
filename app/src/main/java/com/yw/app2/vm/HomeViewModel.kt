package com.yw.app2.vm

import android.app.Application
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import com.yw.IClientCallback
import com.yw.IRemoteService

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private var remoteService: IRemoteService? = null
    private var _message = mutableStateOf("")
    val message: State<String> get() = _message

    private val clientCallback = object : IClientCallback.Stub() {
        override fun onMessageReceived(msg: String) {
            Log.i("20250925","msg:$msg")
            _message.value = msg
        }
    }

    fun bindService(context: Context) {
        val intent = Intent("com.yw.IRemoteService").apply {
            setPackage("com.yw.myapplication")
        }
        context.bindService(intent, object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
                remoteService = IRemoteService.Stub.asInterface(service)
                remoteService?.registerCallback(clientCallback)
            }

            override fun onServiceDisconnected(name: ComponentName?) {
                remoteService = null
            }
        }, Context.BIND_AUTO_CREATE)
    }


    fun sendMessage(text: String) {
        Log.i("20250925","此处走到了remoteService：：$remoteService ")
        remoteService?.sendMessage(text)
    }


    override fun onCleared() {
        remoteService?.unregisterCallback(clientCallback)
        super.onCleared()
    }


}