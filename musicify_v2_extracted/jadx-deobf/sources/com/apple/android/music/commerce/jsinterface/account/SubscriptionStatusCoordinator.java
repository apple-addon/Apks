package com.apple.android.music.commerce.jsinterface.account;

import android.webkit.JavascriptInterface;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p347Qb.C4777a;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.InterfaceC18310e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionStatusCoordinator {
    @JavascriptInterface
    public void invalidateLastKnownStatus() {
        C4777a c4777a = C4777a.f15977a;
        Continuation<SubscriptionStatus> continuation = new Continuation<SubscriptionStatus>() { // from class: com.apple.android.music.commerce.jsinterface.account.SubscriptionStatusCoordinator.1
            @Override // kotlin.coroutines.Continuation
            public InterfaceC18310e getContext() {
                C7858c c7858c = C4087Y.f13770a;
                return C6890q.f23247a;
            }

            @Override // kotlin.coroutines.Continuation
            public void resumeWith(Object obj) {
            }
        };
        c4777a.getClass();
        C4777a.m7050d(c4777a, true, continuation, 2);
    }
}
