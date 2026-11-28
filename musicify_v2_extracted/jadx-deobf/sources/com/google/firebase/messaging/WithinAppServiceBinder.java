package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7195e;
import p544a5.ExecutorC8417i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class WithinAppServiceBinder extends Binder {
    private final IntentHandler intentHandler;

    /* JADX INFO: compiled from: MusicApp */
    public interface IntentHandler {
        AbstractC7201k<Void> handle(Intent intent);
    }

    public WithinAppServiceBinder(IntentHandler intentHandler) {
        this.intentHandler = intentHandler;
    }

    public void send(final WithinAppServiceConnection.BindRequest bindRequest) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        Log.isLoggable(Constants.TAG, 3);
        this.intentHandler.handle(bindRequest.intent).mo9663c(new ExecutorC8417i(), new InterfaceC7195e() { // from class: com.google.firebase.messaging.s
            @Override // p452Ve.InterfaceC7195e
            /* JADX INFO: renamed from: b */
            public final void mo388b(AbstractC7201k abstractC7201k) {
                bindRequest.finish();
            }
        });
    }
}
