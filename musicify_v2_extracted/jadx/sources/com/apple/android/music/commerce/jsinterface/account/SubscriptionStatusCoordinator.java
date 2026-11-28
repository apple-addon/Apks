package com.apple.android.music.commerce.jsinterface.account;

import Nj.Y;
import Qb.a;
import Uj.q;
import Xj.c;
import android.webkit.JavascriptInterface;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import kotlin.coroutines.Continuation;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionStatusCoordinator {
    @JavascriptInterface
    public void invalidateLastKnownStatus() {
        a aVar = a.f15781a;
        Continuation<SubscriptionStatus> continuation = new Continuation<SubscriptionStatus>() { // from class: com.apple.android.music.commerce.jsinterface.account.SubscriptionStatusCoordinator.1
            @Override // kotlin.coroutines.Continuation
            public e getContext() {
                c cVar = Y.f13596a;
                return q.f22955a;
            }

            @Override // kotlin.coroutines.Continuation
            public void resumeWith(Object obj) {
            }
        };
        aVar.getClass();
        a.d(aVar, true, continuation, 2);
    }
}
