package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class X0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f51206d;

    public /* synthetic */ X0(com.apple.android.music.replayinapp.r.c r1, p456wa.B0 r2, p308oi.l r3, int r4) {
            r0 = this;
            r4 = 1
            r0.f51203a = r4
            r0.<init>()
            r0.f51204b = r1
            r0.f51205c = r2
            r0.f51206d = r3
            return
    }

    public /* synthetic */ X0(kotlin.jvm.internal.F r2, androidx.lifecycle.C2925x r3, F7.r r4) {
            r1 = this;
            r0 = 0
            r1.f51203a = r0
            r1.<init>()
            r1.f51204b = r2
            r1.f51205c = r3
            r1.f51206d = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f51203a
            switch(r0) {
                case 0: goto L21;
                default: goto L5;
            }
        L5:
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r9 = 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r0 = r7.f51205c
            wa.B0 r0 = (p456wa.B0) r0
            oi.l r1 = r7.f51206d
            java.lang.Object r7 = r7.f51204b
            com.apple.android.music.replayinapp.r$c r7 = (com.apple.android.music.replayinapp.r.c) r7
            com.apple.android.music.replayinapp.p.a(r7, r0, r1, r8, r9)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L21:
            java.lang.Long r8 = (java.lang.Long) r8
            long r1 = r8.longValue()
            java.lang.Object r8 = r7.f51204b
            kotlin.jvm.internal.F r8 = (kotlin.jvm.internal.F) r8
            T r0 = r8.f62969a
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            r6 = 0
            if (r0 == 0) goto L35
            r0.a(r6)
        L35:
            com.apple.android.music.utils.Z0 r0 = new com.apple.android.music.utils.Z0
            oi.l r3 = r7.f51206d
            F7.r r3 = (F7.r) r3
            r5 = 0
            r4 = r9
            r0.<init>(r1, r3, r4, r5)
            java.lang.Object r7 = r7.f51205c
            androidx.lifecycle.x r7 = (androidx.lifecycle.C2925x) r7
            r9 = 3
            Nj.J0 r7 = Nj.C1699g.c(r7, r6, r6, r0, r9)
            r8.f62969a = r7
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
