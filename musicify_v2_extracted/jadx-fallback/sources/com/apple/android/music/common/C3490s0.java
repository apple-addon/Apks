package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3490s0 extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f41764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41765b;

    public C3490s0(com.apple.android.music.common.BaseActivityFragment r1, p020ai.k r2) {
            r0 = this;
            r0.f41764a = r1
            r0.f41765b = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final androidx.lifecycle.e0.c invoke() {
            r2 = this;
            java.lang.Object r0 = r2.f41765b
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
            com.apple.android.music.common.BaseActivityFragment r2 = r2.f41764a
            androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
            java.lang.String r0 = "defaultViewModelProviderFactory"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }
}
