package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H0 extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f38737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38738b;

    public H0(androidx.fragment.app.ComponentCallbacksC2867o r1, p020ai.k r2) {
            r0 = this;
            r0.f38737a = r1
            r0.f38738b = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final androidx.lifecycle.e0.c invoke() {
            r2 = this;
            java.lang.Object r0 = r2.f38738b
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
            boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
            if (r1 == 0) goto Lf
            androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L1a
            androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
            if (r0 != 0) goto L19
            goto L1a
        L19:
            return r0
        L1a:
            androidx.fragment.app.o r2 = r2.f38737a
            androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
            java.lang.String r0 = "defaultViewModelProviderFactory"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }
}
