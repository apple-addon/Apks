package com.google.firebase.messaging;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;
import p108F.C1199a;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class RequestDeduplicator {
    private final Executor executor;
    private final Map<String, AbstractC7201k<String>> getTokenRequests = new C1199a();

    /* JADX INFO: compiled from: MusicApp */
    public interface GetTokenRequest {
        AbstractC7201k<String> start();
    }

    public RequestDeduplicator(Executor executor) {
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC7201k lambda$getOrStartGetTokenRequest$0(String str, AbstractC7201k abstractC7201k) throws Exception {
        synchronized (this) {
            this.getTokenRequests.remove(str);
        }
        return abstractC7201k;
    }

    public synchronized AbstractC7201k<String> getOrStartGetTokenRequest(final String str, GetTokenRequest getTokenRequest) {
        AbstractC7201k<String> abstractC7201k = this.getTokenRequests.get(str);
        if (abstractC7201k != null) {
            Log.isLoggable(Constants.TAG, 3);
            return abstractC7201k;
        }
        Log.isLoggable(Constants.TAG, 3);
        AbstractC7201k abstractC7201kMo9669i = getTokenRequest.start().mo9669i(this.executor, new InterfaceC7192b() { // from class: com.google.firebase.messaging.o
            @Override // p452Ve.InterfaceC7192b
            /* JADX INFO: renamed from: c */
            public final Object mo45c(AbstractC7201k abstractC7201k2) {
                return this.f57067a.lambda$getOrStartGetTokenRequest$0(str, abstractC7201k2);
            }
        });
        this.getTokenRequests.put(str, (AbstractC7201k<String>) abstractC7201kMo9669i);
        return abstractC7201kMo9669i;
    }
}
