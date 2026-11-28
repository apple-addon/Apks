package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3287h1 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f39150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f39152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f39153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ui.modal.Y0 f39154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f39155g;

    public C3287h1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, boolean r2, int r3, p506z0.InterfaceC6996r0 r4, p506z0.InterfaceC7000t0<java.lang.Boolean> r5, com.apple.android.music.ui.modal.Y0 r6, p506z0.InterfaceC6996r0 r7) {
            r0 = this;
            r0.<init>()
            r0.f39149a = r1
            r0.f39150b = r2
            r0.f39151c = r3
            r0.f39152d = r4
            r0.f39153e = r5
            r0.f39154f = r6
            r0.f39155g = r7
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r9 = this;
            S.A r10 = (S.A) r10
            r5 = r11
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            java.lang.String r12 = "$this$CustomBottomSheet"
            kotlin.jvm.internal.l.g(r10, r12)
            r10 = r11 & 17
            r11 = 16
            if (r10 != r11) goto L22
            boolean r10 = r5.j()
            if (r10 != 0) goto L1d
            goto L22
        L1d:
            r5.I()
            goto L127
        L22:
            java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r10 = r9.f39149a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r10.A1()
            boolean r11 = r11.isAnthemEnabled()
            if (r11 == 0) goto L127
            boolean r11 = r9.f39150b
            if (r11 == 0) goto L127
            z0.t0<java.lang.Boolean> r11 = r9.f39153e
            java.lang.Object r11 = r11.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L127
            O0.i$a r11 = O0.i.a.f14365a
            int r12 = r9.f39151c
            float r12 = com.apple.android.music.utils.ExtensionsKt.v(r5, r12)
            z0.r0 r0 = r9.f39152d
            int r0 = r0.p()
            float r0 = com.apple.android.music.utils.ExtensionsKt.v(r5, r0)
            float r12 = r12 - r0
            r0 = 0
            r1 = 1
            O0.i r12 = S.C2062f1.h(r11, r0, r12, r1)
            S.e$l r0 = S.C2057e.f18733c
            O0.e$a r1 = O0.c.a.f14350m
            r2 = 0
            S.z r0 = S.C2099x.a(r0, r1, r5, r2)
            long r1 = r5.m()
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r5.q()
            O0.i r12 = O0.h.c(r12, r5)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r4 = r5.k()
            if (r4 == 0) goto L122
            r5.G()
            boolean r4 = r5.g()
            if (r4 == 0) goto L8e
            r5.H(r3)
            goto L91
        L8e:
            r5.r()
        L91:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r3, r5)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r0, r5)
            r12 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r11, r12)
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r11 = r10.y1()
            q7.j r3 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.x1(r10, r11, r5)
            com.apple.android.music.ui.modal.Y0 r11 = r9.f39154f
            r12 = 612934038(0x2488a196, float:5.9254335E-17)
            r5.P(r12)
            boolean r12 = r5.C(r10)
            java.lang.Object r1 = r5.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != 0) goto Ld2
            if (r1 != r8) goto Ldb
        Ld2:
            Gj.l r1 = new Gj.l
            r12 = 2
            r1.<init>(r10, r12)
            r5.t(r1)
        Ldb:
            oi.l r1 = (p308oi.l) r1
            r10 = 612964887(0x24891a17, float:5.945848E-17)
            java.lang.Object r10 = A.b.c(r5, r10)
            z0.r0 r9 = r9.f39155g
            if (r10 != r8) goto Lf1
            U5.V r10 = new U5.V
            r12 = 3
            r10.<init>(r9, r12)
            r5.t(r10)
        Lf1:
            r4 = r10
            oi.l r4 = (p308oi.l) r4
            r5.J()
            r6 = 24582(0x6006, float:3.4447E-41)
            r7 = 0
            xh.Q<com.apple.android.music.ui.modal.u0> r2 = r11.f50829a
            p453w7.C6572i.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r5.u()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            r11 = 2105713021(0x7d82a17d, float:2.1704767E37)
            r5.P(r11)
            java.lang.Object r11 = r5.A()
            if (r11 != r8) goto L119
            Ba.a0 r11 = new Ba.a0
            r12 = 5
            r11.<init>(r9, r12)
            r5.t(r11)
        L119:
            oi.l r11 = (p308oi.l) r11
            r5.J()
            p506z0.V.c(r10, r11, r5)
            goto L127
        L122:
            Nj.K.g()
            r9 = 0
            throw r9
        L127:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
