package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3275d1 implements p308oi.q<S.R0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f39108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p337q7.k f39112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ T0.InterfaceC2347o f39113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f39114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f39115h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ui.modal.Y0 f39116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39117k;
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<kotlin.Pair<java.lang.Integer, java.lang.Integer>> f39118x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f39119y;

    public C3275d1(p506z0.InterfaceC6996r0 r1, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2, int r3, int r4, p337q7.k r5, T0.InterfaceC2347o r6, float r7, boolean r8, com.apple.android.music.ui.modal.Y0 r9, p506z0.InterfaceC7000t0 r10, p506z0.InterfaceC7000t0 r11, p506z0.InterfaceC7000t0 r12, p506z0.InterfaceC6996r0 r13) {
            r0 = this;
            r0.<init>()
            r0.f39108a = r1
            r0.f39109b = r2
            r0.f39110c = r3
            r0.f39111d = r4
            r0.f39112e = r5
            r0.f39113f = r6
            r0.f39114g = r7
            r0.f39115h = r8
            r0.f39116j = r9
            r0.f39117k = r10
            r0.l = r11
            r0.f39118x = r12
            r0.f39119y = r13
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.R0 r17, p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r16 = this;
            r0 = r16
            r1 = 1
            r2 = 0
            r3 = r17
            S.R0 r3 = (S.R0) r3
            r14 = r18
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r4 = r19
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r3, r5)
            r3 = r4 & 17
            r4 = 16
            if (r3 != r4) goto L2b
            boolean r3 = r14.j()
            if (r3 != 0) goto L26
            goto L2b
        L26:
            r14.I()
            goto L1df
        L2b:
            O0.i$a r4 = O0.i.a.f14365a
            z0.r0 r3 = r0.f39108a
            int r3 = r3.p()
            float r6 = com.apple.android.music.utils.ExtensionsKt.v(r14, r3)
            r5 = 0
            r9 = 13
            r7 = 0
            r8 = 0
            O0.i r3 = S.O0.j(r4, r5, r6, r7, r8, r9)
            S.e$k r5 = S.C2057e.f18731a
            O0.e$b r6 = O0.c.a.f14348j
            S.a1 r5 = S.Y0.a(r5, r6, r14, r2)
            long r6 = r14.m()
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r14.q()
            O0.i r3 = O0.h.c(r3, r14)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r9 = r14.k()
            if (r9 == 0) goto L1e2
            r14.G()
            boolean r9 = r14.g()
            if (r9 == 0) goto L72
            r14.H(r8)
            goto L75
        L72:
            r14.r()
        L75:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r8, r14)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r5, r14)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r5, r14)
            r3 = 1065353216(0x3f800000, float:1.0)
            double r5 = (double) r3
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L9d
        L9b:
            r5 = r4
            goto La3
        L9d:
            java.lang.String r5 = "invalid weight; must be greater than zero"
            T.a.a(r5)
            goto L9b
        La3:
            S.x0 r4 = new S.x0
            r4.<init>(r3, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r3 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = r0.f39109b
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r6 = r3.y1()
            q7.j r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.x1(r3, r6, r14)
            kotlin.Pair r9 = new kotlin.Pair
            int r7 = r0.f39110c
            float r7 = (float) r7
            O1.f r8 = new O1.f
            r8.<init>(r7)
            int r7 = r0.f39111d
            float r7 = (float) r7
            O1.f r10 = new O1.f
            r10.<init>(r7)
            r9.<init>(r8, r10)
            com.apple.android.music.collection.mediaapi.fragment.b1 r7 = new com.apple.android.music.collection.mediaapi.fragment.b1
            z0.t0 r8 = r0.f39117k
            r7.<init>(r3, r8)
            r10 = 398022984(0x17b95948, float:1.1977883E-24)
            H0.h r7 = H0.i.c(r10, r1, r7, r14)
            com.apple.android.music.collection.mediaapi.fragment.c1 r10 = new com.apple.android.music.collection.mediaapi.fragment.c1
            T0.o r11 = r0.f39113f
            z0.t0<java.lang.Boolean> r12 = r0.l
            r10.<init>(r3, r11, r8, r12)
            r8 = -990435959(0xffffffffc4f72589, float:-1977.173)
            H0.h r8 = H0.i.c(r8, r1, r10, r14)
            r10 = 613155250(0x248c01b2, float:6.0718194E-17)
            r14.P(r10)
            boolean r10 = r14.C(r11)
            boolean r12 = r14.C(r3)
            r10 = r10 | r12
            java.lang.Object r12 = r14.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != 0) goto L100
            if (r12 != r13) goto L108
        L100:
            b9.y r12 = new b9.y
            r12.<init>(r11, r1, r3)
            r14.t(r12)
        L108:
            r10 = r12
            oi.a r10 = (p308oi.a) r10
            r14.J()
            r1 = 613165857(0x248c2b21, float:6.0788385E-17)
            r14.P(r1)
            boolean r1 = r14.C(r3)
            java.lang.Object r12 = r14.A()
            z0.t0<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r15 = r0.f39118x
            if (r1 != 0) goto L122
            if (r12 != r13) goto L12b
        L122:
            Ta.Y r12 = new Ta.Y
            r1 = 2
            r12.<init>(r3, r1, r15)
            r14.t(r12)
        L12b:
            oi.a r12 = (p308oi.a) r12
            r1 = 613139798(0x248bc556, float:6.061594E-17)
            java.lang.Object r1 = A.b.c(r14, r1)
            if (r1 != r13) goto L13e
            com.apple.android.music.collection.mediaapi.fragment.Z0 r1 = new com.apple.android.music.collection.mediaapi.fragment.Z0
            r1.<init>(r15)
            r14.t(r1)
        L13e:
            oi.p r1 = (p308oi.p) r1
            r14.J()
            r15 = 613187565(0x248c7fed, float:6.0932036E-17)
            r14.P(r15)
            boolean r15 = r14.C(r11)
            java.lang.Object r2 = r14.A()
            if (r15 != 0) goto L159
            if (r2 != r13) goto L156
            goto L159
        L156:
            r17 = r1
            goto L166
        L159:
            com.apple.android.music.collection.mediaapi.fragment.a1 r2 = new com.apple.android.music.collection.mediaapi.fragment.a1
            z0.r0 r15 = r0.f39119y
            r17 = r1
            r1 = 0
            r2.<init>(r11, r1, r15)
            r14.t(r2)
        L166:
            oi.l r2 = (p308oi.l) r2
            r14.J()
            r1 = r5
            q7.k r5 = r0.f39112e
            r15 = 100690944(0x6006c00, float:2.415347E-35)
            r11 = r13
            r13 = r2
            r2 = r11
            r11 = r12
            r12 = r17
            p453w7.C.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            float r4 = r0.f39114g
            O0.i r4 = S.C2062f1.s(r1, r4)
            E1.M.c(r4, r14)
            r4 = 613202618(0x248cbaba, float:6.103165E-17)
            r14.P(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r3.A1()
            boolean r4 = r4.isAnthemEnabled()
            if (r4 == 0) goto L1d9
            boolean r4 = r0.f39115h
            if (r4 != 0) goto L1d9
            z0.E1 r4 = Rb.n.f17008c
            java.lang.Object r4 = r14.y(r4)
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35832r
            O0.i r4 = S.C2062f1.s(r1, r4)
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r1 = r3.y1()
            q7.j r7 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.x1(r3, r1, r14)
            com.apple.android.music.ui.modal.Y0 r0 = r0.f39116j
            r1 = 613221998(0x248d066e, float:6.1159895E-17)
            r14.P(r1)
            boolean r1 = r14.C(r3)
            java.lang.Object r5 = r14.A()
            if (r1 != 0) goto L1c1
            if (r5 != r2) goto L1ca
        L1c1:
            R4.n r5 = new R4.n
            r1 = 3
            r5.<init>(r3, r1)
            r14.t(r5)
        L1ca:
            oi.l r5 = (p308oi.l) r5
            r14.J()
            r8 = 0
            r10 = 0
            xh.Q<com.apple.android.music.ui.modal.u0> r6 = r0.f50829a
            r11 = 16
            r9 = r14
            p453w7.C6572i.a(r4, r5, r6, r7, r8, r9, r10, r11)
        L1d9:
            r14.J()
            r14.u()
        L1df:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1e2:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
