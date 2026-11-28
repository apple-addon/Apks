package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3307o0 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f39231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.G f39233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f39234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p277n7.a.C0776a f39235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f39236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f39237g;

    public C3307o0(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1, int r2, Nj.G r3, X.C2677d r4, p277n7.a.C0776a r5, boolean r6, p308oi.l r7) {
            r0 = this;
            r0.<init>()
            r0.f39231a = r1
            r0.f39232b = r2
            r0.f39233c = r3
            r0.f39234d = r4
            r0.f39235e = r5
            r0.f39236f = r6
            r0.f39237g = r7
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r11 = this;
            S.A r12 = (S.A) r12
            r4 = r13
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            java.lang.String r14 = "$this$Card"
            kotlin.jvm.internal.l.g(r12, r14)
            r12 = r13 & 17
            r13 = 16
            if (r12 != r13) goto L22
            boolean r12 = r4.j()
            if (r12 != 0) goto L1d
            goto L22
        L1d:
            r4.I()
            goto L119
        L22:
            O0.i$a r12 = O0.i.a.f14365a
            r13 = -1511178320(0xffffffffa5ed3fb0, float:-4.1156103E-16)
            r4.P(r13)
            java.lang.Object r13 = r4.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r14) goto L3b
            I.c1 r13 = new I.c1
            r0 = 4
            r13.<init>(r0)
            r4.t(r13)
        L3b:
            oi.l r13 = (p308oi.l) r13
            r4.J()
            O0.i r12 = p447w1.v.a(r12, r13)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r13 = r11.f39231a
            float r0 = r13.f38844c
            O0.i r12 = S.C2062f1.f(r12, r0)
            float r0 = r13.f38844c
            O0.i r12 = S.C2062f1.s(r12, r0)
            long r0 = V0.C2558y.f23310h
            V0.a0$a r2 = V0.a0.f23213a
            O0.i r5 = K.C1565w.b(r12, r0, r2)
            r12 = -1511173481(0xffffffffa5ed5297, float:-4.1168911E-16)
            r4.P(r12)
            int r12 = r11.f39232b
            boolean r0 = r4.e(r12)
            Nj.G r1 = r11.f39233c
            boolean r2 = r4.C(r1)
            r0 = r0 | r2
            X.d r2 = r11.f39234d
            boolean r3 = r4.O(r2)
            r0 = r0 | r3
            java.lang.Object r3 = r4.A()
            if (r0 != 0) goto L7c
            if (r3 != r14) goto L84
        L7c:
            com.apple.android.music.collection.mediaapi.fragment.l0 r3 = new com.apple.android.music.collection.mediaapi.fragment.l0
            r3.<init>(r12, r1, r2)
            r4.t(r3)
        L84:
            r9 = r3
            oi.a r9 = (p308oi.a) r9
            r4.J()
            r7 = 0
            r10 = 15
            r6 = 0
            r8 = 0
            O0.i r0 = K.U.c(r5, r6, r7, r8, r9, r10)
            n7.a$a r1 = r11.f39235e
            java.util.List<java.lang.String> r12 = r1.f65772i
            if (r12 == 0) goto Ld0
            r11 = 398541254(0x17c141c6, float:1.2488936E-24)
            r4.P(r11)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r13.x1()
            boolean r2 = r11.isPlaylistCollaborator()
            r11 = -1511155991(0xffffffffa5ed96e9, float:-4.1215207E-16)
            r4.P(r11)
            boolean r11 = r4.C(r13)
            java.lang.Object r12 = r4.A()
            if (r11 != 0) goto Lb9
            if (r12 != r14) goto Lc2
        Lb9:
            Ba.K r12 = new Ba.K
            r11 = 2
            r12.<init>(r13, r11)
            r4.t(r12)
        Lc2:
            r3 = r12
            oi.a r3 = (p308oi.a) r3
            r4.J()
            r5 = 0
            p453w7.i0.a(r0, r1, r2, r3, r4, r5)
            r4.J()
            goto L119
        Ld0:
            r12 = 398880766(0x17c66ffe, float:1.2823721E-24)
            r4.P(r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r12 = r13.x1()
            Qj.x0 r12 = r12.getTitleToShow()
            z0.t0 r12 = C4.f.c(r12, r4)
            java.lang.Object r12 = r12.getValue()
            r2 = r12
            java.lang.String r2 = (java.lang.String) r2
            r12 = -1511142994(0xffffffffa5edc9ae, float:-4.124961E-16)
            r4.P(r12)
            oi.l<java.lang.String, kotlin.Unit> r12 = r11.f39237g
            boolean r13 = r4.O(r12)
            java.lang.Object r3 = r4.A()
            if (r13 != 0) goto Lfd
            if (r3 != r14) goto L106
        Lfd:
            com.apple.android.music.collection.mediaapi.fragment.m0 r3 = new com.apple.android.music.collection.mediaapi.fragment.m0
            r13 = 0
            r3.<init>(r12, r13)
            r4.t(r3)
        L106:
            oi.l r3 = (p308oi.l) r3
            r4.J()
            r7 = 0
            boolean r11 = r11.f39236f
            r5 = 0
            r6 = r4
            r4 = r3
            r3 = r11
            p453w7.c0.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r4 = r6
            r4.J()
        L119:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
