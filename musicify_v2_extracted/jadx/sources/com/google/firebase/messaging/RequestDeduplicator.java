package com.google.firebase.messaging;

import F.C1093a;
import Ve.InterfaceC2599b;
import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class RequestDeduplicator {
    private final Executor executor;
    private final Map<String, Ve.k<String>> getTokenRequests = new C1093a();

    /* JADX INFO: compiled from: MusicApp */
    public interface GetTokenRequest {
        Ve.k<String> start();
    }

    public RequestDeduplicator(Executor executor) {
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Ve.k lambda$getOrStartGetTokenRequest$0(String str, Ve.k kVar) throws Exception {
        synchronized (this) {
            this.getTokenRequests.remove(str);
        }
        return kVar;
    }

    public synchronized Ve.k<String> getOrStartGetTokenRequest(final String str, GetTokenRequest getTokenRequest) {
        Ve.k<String> kVar = this.getTokenRequests.get(str);
        if (kVar != null) {
            Log.isLoggable(Constants.TAG, 3);
            return kVar;
        }
        Log.isLoggable(Constants.TAG, 3);
        Ve.k kVarI = getTokenRequest.start().i(this.executor, new InterfaceC2599b() { // from class: com.google.firebase.messaging.o
            @Override // Ve.InterfaceC2599b
            public final Object c(Ve.k kVar2) {
                return this.f55592a.lambda$getOrStartGetTokenRequest$0(str, kVar2);
            }
        });
        this.getTokenRequests.put(str, (Ve.k<String>) kVarI);
        return kVarI;
    }
}
