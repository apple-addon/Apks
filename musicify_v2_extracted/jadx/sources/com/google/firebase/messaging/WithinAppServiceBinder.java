package com.google.firebase.messaging;

import Ve.InterfaceC2602e;
import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class WithinAppServiceBinder extends Binder {
    private final IntentHandler intentHandler;

    /* JADX INFO: compiled from: MusicApp */
    public interface IntentHandler {
        Ve.k<Void> handle(Intent intent);
    }

    public WithinAppServiceBinder(IntentHandler intentHandler) {
        this.intentHandler = intentHandler;
    }

    public void send(final WithinAppServiceConnection.BindRequest bindRequest) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        Log.isLoggable(Constants.TAG, 3);
        this.intentHandler.handle(bindRequest.intent).c(new p007a5.i(), new InterfaceC2602e() { // from class: com.google.firebase.messaging.s
            @Override // Ve.InterfaceC2602e
            public final void b(Ve.k kVar) {
                bindRequest.finish();
            }
        });
    }
}
