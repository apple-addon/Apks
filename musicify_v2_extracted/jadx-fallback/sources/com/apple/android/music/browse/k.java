package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f38379c;

    public /* synthetic */ k(java.lang.Object r1, p020ai.InterfaceC2826f r2, int r3, int r4) {
            r0 = this;
            r0.f38377a = r4
            r0.f38378b = r1
            r0.f38379c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f38377a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L1f;
                default: goto Lc;
            }
        Lc:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f38378b
            H0.h r0 = (H0.h) r0
            ai.f r1 = r1.f38379c
            H0.h r1 = (H0.h) r1
            p331q0.W0.a(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1f:
            r3 = 49
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f38378b
            com.apple.android.music.browse.m r0 = (com.apple.android.music.browse.m) r0
            ai.f r1 = r1.f38379c
            oi.l r1 = (p308oi.l) r1
            r0.a(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
