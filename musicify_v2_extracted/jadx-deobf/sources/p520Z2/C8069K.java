package p520Z2;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import p292Nj.AbstractC4044C;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p436Uj.C6877d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8069K {
    @SuppressLint({"VisibleForTests"})
    /* JADX INFO: renamed from: a */
    public static final void m10617a(BroadcastReceiver broadcastReceiver, AbstractC4044C abstractC4044C, InterfaceC21237p interfaceC21237p) {
        if (C8092W.f28082a.get()) {
            throw new IllegalStateException("goAsync must never be called when the AsyncRequestWorker is meant to be used");
        }
        C6877d c6877dM6142a = C4054H.m6142a(abstractC4044C);
        C4101g.m6221c(c6877dM6142a, null, null, new C8067J(c6877dM6142a, broadcastReceiver.goAsync(), interfaceC21237p, null), 3);
    }
}
