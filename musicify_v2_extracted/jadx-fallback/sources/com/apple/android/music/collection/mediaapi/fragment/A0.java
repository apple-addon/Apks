package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A0 extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38594b;

    public /* synthetic */ A0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f38593a = r2
            r0.f38594b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f38593a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f38594b
            p1.P r1 = (p312p1.P) r1
            Nj.G r1 = r1.f67831c
            r0 = 0
            Nj.H.d(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L12:
            java.lang.Object r1 = r1.f38594b
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            androidx.lifecycle.f0 r1 = r1.getViewModelStore()
            return r1
    }
}
