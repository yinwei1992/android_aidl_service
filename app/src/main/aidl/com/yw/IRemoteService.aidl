package com.yw;
import com.yw.IClientCallback;

interface IRemoteService {
       void sendMessage(String msg);
       void registerCallback(IClientCallback cb);
       void unregisterCallback(IClientCallback cb);
}