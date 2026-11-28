package com.apple.android.music.connect.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0014\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/connect/fragments/ReportConcernFragment;", "LYb/f;", "<init>", "()V", "Ll8/b;", "concernsResponse", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "postConcernResult", "", "selectedConcernId", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;", "lyricsViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReportConcernFragment extends Yb.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f42932c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42934b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> f42935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42936b;

        public a(java.util.List<? extends java.util.Map.Entry<java.lang.String, java.lang.String>> r1, com.apple.android.music.connect.fragments.ReportConcernFragment r2) {
                r0 = this;
                r0.<init>()
                r0.f42935a = r1
                r0.f42936b = r2
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(U.InterfaceC2404d r32, java.lang.Integer r33, p506z0.InterfaceC6988n r34, java.lang.Integer r35) {
                r31 = this;
                r0 = r31
                r1 = r32
                U.d r1 = (U.InterfaceC2404d) r1
                r2 = r33
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r7 = r34
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                r3 = r35
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.String r4 = "$this$items"
                kotlin.jvm.internal.l.g(r1, r4)
                r1 = r3 & 48
                if (r1 != 0) goto L2f
                boolean r1 = r7.e(r2)
                if (r1 == 0) goto L2c
                r1 = 32
                goto L2e
            L2c:
                r1 = 16
            L2e:
                r3 = r3 | r1
            L2f:
                r1 = r3
                r3 = r1 & 145(0x91, float:2.03E-43)
                r4 = 144(0x90, float:2.02E-43)
                if (r3 != r4) goto L42
                boolean r3 = r7.j()
                if (r3 != 0) goto L3d
                goto L42
            L3d:
                r7.I()
                goto L2d7
            L42:
                O0.i$a r11 = O0.i.a.f14365a
                r3 = 2131099797(0x7f060095, float:1.7811957E38)
                long r3 = p411u1.a.a(r7, r3)
                java.util.List<java.util.Map$Entry<java.lang.String, java.lang.String>> r12 = r0.f42935a
                if (r2 != 0) goto L7e
                r5 = -1736118639(0xffffffff9884ee91, float:-3.436209E-24)
                r7.P(r5)
                z0.E1 r5 = Rb.n.f17011f
                java.lang.Object r6 = r7.y(r5)
                bc.f r6 = (p036bc.f) r6
                a0.g r6 = r6.f35685j
                java.lang.Object r5 = r7.y(r5)
                bc.f r5 = (p036bc.f) r5
                a0.g r5 = r5.f35685j
                a0.f r8 = new a0.f
                r8.<init>()
                a0.f r9 = new a0.f
                r9.<init>()
                a0.g r13 = new a0.g
                a0.b r6 = r6.f28628a
                a0.b r5 = r5.f28629b
                r13.<init>(r6, r5, r9, r8)
                r7.J()
                goto Lbe
            L7e:
                int r5 = p042bi.o.s(r12)
                if (r2 != r5) goto Lb3
                r5 = -1735522261(0xffffffff988e082b, float:-3.6714387E-24)
                r7.P(r5)
                z0.E1 r5 = Rb.n.f17011f
                java.lang.Object r6 = r7.y(r5)
                bc.f r6 = (p036bc.f) r6
                a0.g r6 = r6.f35685j
                java.lang.Object r5 = r7.y(r5)
                bc.f r5 = (p036bc.f) r5
                a0.g r5 = r5.f35685j
                a0.f r8 = new a0.f
                r8.<init>()
                a0.f r9 = new a0.f
                r9.<init>()
                a0.g r13 = new a0.g
                a0.b r5 = r5.f28630c
                a0.b r6 = r6.f28631d
                r13.<init>(r8, r9, r5, r6)
                r7.J()
                goto Lbe
            Lb3:
                r5 = -1734946715(0xffffffff9896d065, float:-3.8984516E-24)
                r7.P(r5)
                r7.J()
                V0.a0$a r13 = V0.a0.f23213a
            Lbe:
                O0.i r3 = K.C1565w.b(r11, r3, r13)
                z0.E1 r13 = Rb.n.f17008c
                java.lang.Object r4 = r7.y(r13)
                bc.l r4 = (p036bc.l) r4
                float r4 = r4.f35822g
                java.lang.Object r5 = r7.y(r13)
                bc.l r5 = (p036bc.l) r5
                float r5 = r5.f35822g
                r6 = 82595103(0x4ec4d1f, float:5.5554158E-36)
                r7.P(r6)
                r6 = 2131165680(0x7f0701f0, float:1.7945584E38)
                r14 = 0
                if (r2 != 0) goto Le5
                float r8 = E1.M.f(r7, r6)
                goto Le6
            Le5:
                float r8 = (float) r14
            Le6:
                r7.J()
                r9 = 82604047(0x4ec700f, float:5.5586243E-36)
                r7.P(r9)
                int r9 = p042bi.o.s(r12)
                if (r2 != r9) goto Lfa
                float r9 = E1.M.f(r7, r6)
                goto Lfb
            Lfa:
                float r9 = (float) r14
            Lfb:
                r7.J()
                O0.i r3 = S.O0.i(r3, r4, r8, r5, r9)
                S.e$l r4 = S.C2057e.f18733c
                O0.e$a r5 = O0.c.a.f14350m
                S.z r4 = S.C2099x.a(r4, r5, r7, r14)
                long r8 = r7.m()
                int r5 = java.lang.Long.hashCode(r8)
                z0.J0 r8 = r7.q()
                O0.i r3 = O0.h.c(r3, r7)
                o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
                r9.getClass()
                o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r9 = r7.k()
                r16 = 0
                if (r9 == 0) goto L2de
                r7.G()
                boolean r9 = r7.g()
                if (r9 == 0) goto L136
                r7.H(r15)
                goto L139
            L136:
                r7.r()
            L139:
                o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r4, r9, r7)
                o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r8, r4, r7)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r7, r5, r8)
                o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r7, r5)
                o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r3, r14, r7)
                r3 = -1407651255(0xffffffffac18f249, float:-2.1734994E-12)
                r7.P(r3)
                r3 = 1065353216(0x3f800000, float:1.0)
                if (r2 <= 0) goto L188
                r10 = r3
                O0.i r3 = S.C2062f1.e(r11, r10)
                float r6 = E1.M.f(r7, r6)
                r18 = r4
                r17 = r5
                r4 = r6
                r5 = 0
                r19 = r8
                r8 = 6
                r20 = r9
                r9 = 4
                r34 = r13
                r35 = r14
                r14 = r17
                r13 = r19
                r10 = r20
                r17 = r1
                r1 = r18
                p446w0.C1.a(r3, r4, r5, r7, r8, r9)
                goto L192
            L188:
                r17 = r1
                r1 = r4
                r10 = r9
                r34 = r13
                r35 = r14
                r14 = r5
                r13 = r8
            L192:
                r7.J()
                r3 = 2131166577(0x7f070571, float:1.7947403E38)
                float r3 = E1.M.f(r7, r3)
                r4 = 2
                r5 = 0
                O0.i r18 = S.C2062f1.h(r11, r3, r5, r4)
                r3 = -1407629940(0xffffffffac19458c, float:-2.1781214E-12)
                r7.P(r3)
                com.apple.android.music.connect.fragments.ReportConcernFragment r0 = r0.f42936b
                boolean r3 = r7.C(r0)
                boolean r4 = r7.C(r12)
                r3 = r3 | r4
                r4 = r17 & 112(0x70, float:1.57E-43)
                r5 = 1
                r6 = 32
                if (r4 != r6) goto L1bc
                r4 = r5
                goto L1bd
            L1bc:
                r4 = 0
            L1bd:
                r3 = r3 | r4
                java.lang.Object r4 = r7.A()
                if (r3 != 0) goto L1c8
                z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
                if (r4 != r3) goto L1d0
            L1c8:
                Zb.d r4 = new Zb.d
                r4.<init>(r0, r12, r2)
                r7.t(r4)
            L1d0:
                r22 = r4
                oi.a r22 = (p308oi.a) r22
                r7.J()
                r20 = 0
                r23 = 15
                r19 = 0
                r21 = 0
                O0.i r3 = K.U.c(r18, r19, r20, r21, r22, r23)
                O0.e$b r4 = O0.c.a.f14349k
                S.e$k r6 = S.C2057e.f18731a
                r8 = 48
                S.a1 r4 = S.Y0.a(r6, r4, r7, r8)
                long r8 = r7.m()
                int r6 = java.lang.Long.hashCode(r8)
                z0.J0 r8 = r7.q()
                O0.i r3 = O0.h.c(r3, r7)
                z0.c r9 = r7.k()
                if (r9 == 0) goto L2da
                r7.G()
                boolean r9 = r7.g()
                if (r9 == 0) goto L210
                r7.H(r15)
                goto L213
            L210:
                r7.r()
            L213:
                p506z0.H1.c(r4, r10, r7)
                p506z0.H1.c(r8, r1, r7)
                F9.k.e(r6, r7, r13, r7, r14)
                r1 = r35
                p506z0.H1.c(r3, r1, r7)
                r1 = r34
                java.lang.Object r1 = r7.y(r1)
                bc.l r1 = (p036bc.l) r1
                float r14 = r1.f35822g
                r1 = r12
                r12 = 0
                r16 = 11
                r13 = 0
                r15 = 0
                O0.i r3 = S.O0.j(r11, r12, r13, r14, r15, r16)
                r10 = 1065353216(0x3f800000, float:1.0)
                double r8 = (double) r10
                r11 = 0
                int r4 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                if (r4 <= 0) goto L23f
                goto L244
            L23f:
                java.lang.String r4 = "invalid weight; must be greater than zero"
                T.a.a(r4)
            L244:
                S.x0 r4 = new S.x0
                r4.<init>(r10, r5)
                O0.i r4 = r3.d1(r4)
                java.lang.Object r3 = r1.get(r2)
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r3 = r3.getValue()
                java.lang.String r3 = (java.lang.String) r3
                z0.E1 r6 = Rb.n.f17010e
                java.lang.Object r6 = r7.y(r6)
                bc.g r6 = (p036bc.g) r6
                g8.a r6 = r6.f35716t
                z1.X r23 = r6.d(r7)
                z0.E1 r6 = Rb.n.f17009d
                java.lang.Object r6 = r7.y(r6)
                bc.a r6 = (p036bc.a) r6
                long r8 = r6.f35667z
                K1.h r15 = new K1.h
                r6 = 5
                r15.<init>(r6)
                r26 = 0
                r27 = 130040(0x1fbf8, float:1.82225E-40)
                r29 = r8
                r9 = r5
                r5 = r29
                r24 = r7
                r7 = 0
                r10 = r9
                r9 = 0
                r11 = r10
                r10 = 0
                r12 = r11
                r11 = 0
                r14 = r12
                r12 = 0
                r16 = r14
                r14 = 0
                r18 = r16
                r16 = 0
                r19 = r18
                r18 = 0
                r20 = r19
                r19 = 0
                r21 = r20
                r20 = 0
                r22 = r21
                r21 = 0
                r25 = r22
                r22 = 0
                r28 = r25
                r25 = 0
                p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
                r7 = r24
                z0.E1 r3 = p446w0.W1.f78710c
                O1.f r4 = new O1.f
                r5 = 2143289344(0x7fc00000, float:NaN)
                r4.<init>(r5)
                z0.P0 r3 = r3.b(r4)
                com.apple.android.music.connect.fragments.c r4 = new com.apple.android.music.connect.fragments.c
                r4.<init>(r0, r1, r2)
                r0 = 999995823(0x3b9ab9af, float:0.0047218422)
                r9 = 1
                H0.h r0 = H0.i.c(r0, r9, r4, r7)
                r1 = 56
                p506z0.F.a(r3, r0, r7, r1)
                r7.u()
                r7.u()
            L2d7:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L2da:
                Nj.K.g()
                throw r16
            L2de:
                Nj.K.g()
                throw r16
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42937a;

        public b(com.apple.android.music.connect.fragments.ReportConcernFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f42937a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r22, p506z0.InterfaceC6988n r23, java.lang.Integer r24) {
                r21 = this;
                r0 = r22
                U.d r0 = (U.InterfaceC2404d) r0
                r14 = r23
                z0.n r14 = (p506z0.InterfaceC6988n) r14
                r1 = r24
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.lang.String r2 = "$this$item"
                kotlin.jvm.internal.l.g(r0, r2)
                r0 = r1 & 17
                r1 = 16
                if (r0 != r1) goto L27
                boolean r0 = r14.j()
                if (r0 != 0) goto L22
                goto L27
            L22:
                r14.I()
                goto Lf3
            L27:
                O0.i$a r0 = O0.i.a.f14365a
                r1 = 1065353216(0x3f800000, float:1.0)
                O0.i r2 = S.C2062f1.e(r0, r1)
                r0 = 2131165647(0x7f0701cf, float:1.7945517E38)
                float r4 = E1.M.f(r14, r0)
                r0 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r6 = E1.M.f(r14, r0)
                r5 = 0
                r7 = 5
                r3 = 0
                O0.i r0 = S.O0.j(r2, r3, r4, r5, r6, r7)
                r1 = 2131099797(0x7f060095, float:1.7811957E38)
                long r2 = p411u1.a.a(r14, r1)
                z0.E1 r4 = Rb.n.f17011f
                java.lang.Object r5 = r14.y(r4)
                bc.f r5 = (p036bc.f) r5
                a0.g r5 = r5.f35685j
                O0.i r0 = K.C1565w.b(r0, r2, r5)
                z0.E1 r2 = Rb.n.f17010e
                java.lang.Object r2 = r14.y(r2)
                bc.g r2 = (p036bc.g) r2
                g8.a r2 = r2.f35716t
                z1.X r19 = r2.d(r14)
                w0.Y2 r2 = p446w0.Y2.f78795a
                z0.E1 r2 = Rb.n.f17009d
                java.lang.Object r3 = r14.y(r2)
                bc.a r3 = (p036bc.a) r3
                long r5 = r3.f35667z
                java.lang.Object r2 = r14.y(r2)
                bc.a r2 = (p036bc.a) r2
                long r2 = r2.f35667z
                r7 = r5
                long r5 = p411u1.a.a(r14, r1)
                long r9 = p411u1.a.a(r14, r1)
                r11 = r4
                r3 = r2
                r1 = r7
                r7 = r9
                long r9 = V0.C2558y.f23310h
                r15 = 0
                r18 = 2147477452(0x7fffe7cc, float:NaN)
                r17 = r14
                r13 = 0
                r20 = r11
                r11 = r9
                r22 = r0
                r0 = r20
                w0.u5 r13 = p446w0.Y2.c(r1, r3, r5, r7, r9, r11, r13, r15, r17, r18)
                r14 = r17
                java.lang.Object r0 = r14.y(r0)
                bc.f r0 = (p036bc.f) r0
                a0.g r12 = r0.f35685j
                int r0 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
                r0 = r21
                com.apple.android.music.connect.fragments.ReportConcernFragment r0 = r0.f42937a
                com.apple.android.music.connect.activity.ReportConcernViewModel r1 = r0.t1()
                java.lang.String r1 = r1.getConcernComments()
                if (r1 != 0) goto Lba
                java.lang.String r1 = ""
            Lba:
                r2 = 82793605(0x4ef5485, float:5.626625E-36)
                r14.P(r2)
                boolean r2 = r14.C(r0)
                java.lang.Object r3 = r14.A()
                if (r2 != 0) goto Lce
                z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r2) goto Ld7
            Lce:
                Sb.F5 r3 = new Sb.F5
                r2 = 7
                r3.<init>(r0, r2)
                r14.t(r3)
            Ld7:
                r2 = r3
                oi.l r2 = (p308oi.l) r2
                r14.J()
                H0.h r6 = com.apple.android.music.connect.fragments.a.f42950a
                r11 = 5
                r17 = 1572696(0x17ff58, float:2.203816E-39)
                r4 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r15 = 12582912(0xc00000, float:1.7632415E-38)
                r16 = 805306368(0x30000000, float:4.656613E-10)
                r3 = r22
                r5 = r19
                p446w0.C6432j3.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            Lf3:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42938a;

        public c(com.apple.android.music.connect.fragments.ReportConcernFragment r1) {
                r0 = this;
                r0.f42938a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.connect.fragments.ReportConcernFragment r0 = r0.f42938a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42939a;

        public d(com.apple.android.music.connect.fragments.ReportConcernFragment r1) {
                r0 = this;
                r0.f42939a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.connect.fragments.ReportConcernFragment r0 = r0.f42939a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42940a;

        public e(com.apple.android.music.connect.fragments.ReportConcernFragment r1) {
                r0 = this;
                r0.f42940a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.connect.fragments.ReportConcernFragment r1 = r1.f42940a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42941a;

        public f(com.apple.android.music.connect.fragments.ReportConcernFragment r1) {
                r0 = this;
                r0.f42941a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.connect.fragments.ReportConcernFragment r0 = r0.f42941a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42942a;

        public g(com.apple.android.music.connect.fragments.ReportConcernFragment r1) {
                r0 = this;
                r0.f42942a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.connect.fragments.ReportConcernFragment r0 = r0.f42942a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42943a;

        public h(com.apple.android.music.connect.fragments.ReportConcernFragment r1) {
                r0 = this;
                r0.f42943a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.connect.fragments.ReportConcernFragment r1 = r1.f42943a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42944a;

        public i(com.apple.android.music.connect.fragments.ReportConcernFragment r1) {
                r0 = this;
                r0.f42944a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.connect.fragments.ReportConcernFragment r0 = r0.f42944a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment.i f42945a;

        public j(com.apple.android.music.connect.fragments.ReportConcernFragment.i r1) {
                r0 = this;
                r0.f42945a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.connect.fragments.ReportConcernFragment$i r0 = r0.f42945a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42946a;

        public k(p020ai.k r1) {
                r0 = this;
                r0.f42946a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f42946a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42947a;

        public l(p020ai.k r1) {
                r0 = this;
                r0.f42947a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f42947a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42949b;

        public m(com.apple.android.music.connect.fragments.ReportConcernFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f42948a = r1
                r0.f42949b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f42949b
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
                com.apple.android.music.connect.fragments.ReportConcernFragment r2 = r2.f42948a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public ReportConcernFragment() {
            r6 = this;
            r6.<init>()
            com.apple.android.music.connect.fragments.ReportConcernFragment$i r0 = new com.apple.android.music.connect.fragments.ReportConcernFragment$i
            r0.<init>(r6)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.connect.fragments.ReportConcernFragment$j r2 = new com.apple.android.music.connect.fragments.ReportConcernFragment$j
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.connect.activity.ReportConcernViewModel> r2 = com.apple.android.music.connect.activity.ReportConcernViewModel.class
            vi.d r2 = r1.b(r2)
            com.apple.android.music.connect.fragments.ReportConcernFragment$k r3 = new com.apple.android.music.connect.fragments.ReportConcernFragment$k
            r3.<init>(r0)
            com.apple.android.music.connect.fragments.ReportConcernFragment$l r4 = new com.apple.android.music.connect.fragments.ReportConcernFragment$l
            r4.<init>(r0)
            com.apple.android.music.connect.fragments.ReportConcernFragment$m r5 = new com.apple.android.music.connect.fragments.ReportConcernFragment$m
            r5.<init>(r6, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r2, r3, r4, r5)
            r6.f42933a = r0
            java.lang.Class<com.apple.android.music.collection.DialogFlowViewModel> r0 = com.apple.android.music.collection.DialogFlowViewModel.class
            vi.d r0 = r1.b(r0)
            com.apple.android.music.connect.fragments.ReportConcernFragment$f r1 = new com.apple.android.music.connect.fragments.ReportConcernFragment$f
            r1.<init>(r6)
            com.apple.android.music.connect.fragments.ReportConcernFragment$g r2 = new com.apple.android.music.connect.fragments.ReportConcernFragment$g
            r2.<init>(r6)
            com.apple.android.music.connect.fragments.ReportConcernFragment$h r3 = new com.apple.android.music.connect.fragments.ReportConcernFragment$h
            r3.<init>(r6)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r0, r1, r2, r3)
            r6.f42934b = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r0 = 1413335356(0x543dc93c, float:3.2605E12)
            r3.P(r0)
            com.apple.android.music.connect.activity.ReportConcernViewModel r0 = r2.t1()
            androidx.lifecycle.H r0 = r0.getConcernBagResponseLiveResult()
            z0.t0 r0 = com.apple.android.music.library3.librarypin.j.g(r0, r3)
            java.lang.Object r0 = r0.getValue()
            l8.b r0 = (p240l8.b) r0
            r1 = 1820593890(0x6c840ee2, float:1.2771879E27)
            r3.P(r1)
            r1 = 0
            if (r0 != 0) goto L23
            r0 = r1
            goto L2a
        L23:
            int r4 = r4 << 3
            r4 = r4 & 112(0x70, float:1.57E-43)
            r2.s1(r0, r3, r4)
        L2a:
            r3.J()
            if (r0 != 0) goto L34
            r2 = 1
            r4 = 0
            Sb.E1.a(r1, r3, r4, r2)
        L34:
            r3.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            com.apple.android.music.connect.activity.ReportConcernViewModel r2 = r1.t1()
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto L1a
            java.lang.String r0 = "concern_type"
            java.lang.String r1 = r1.getString(r0)
            if (r1 == 0) goto L1a
            l8.a r1 = p240l8.a.valueOf(r1)
            goto L1b
        L1a:
            r1 = 0
        L1b:
            r2.requestConcernsFromBag(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L1c
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L1c
            androidx.lifecycle.d0 r2 = r2.f42934b
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.collection.DialogFlowViewModel r2 = (com.apple.android.music.collection.DialogFlowViewModel) r2
            r0 = 0
            r2.notifyPromptMessage(r0)
        L1c:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r22) {
            r21 = this;
            r0 = r21
            java.lang.String r1 = "item"
            r2 = r22
            kotlin.jvm.internal.l.g(r2, r1)
            androidx.fragment.app.t r1 = r0.requireActivity()
            java.lang.String r3 = "input_method"
            java.lang.Object r1 = r1.getSystemService(r3)
            boolean r3 = r1 instanceof android.view.inputmethod.InputMethodManager
            r4 = 0
            if (r3 == 0) goto L1b
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            goto L1c
        L1b:
            r1 = r4
        L1c:
            r3 = 0
            if (r1 == 0) goto L2a
            android.view.View r5 = r0.requireView()
            android.os.IBinder r5 = r5.getWindowToken()
            r1.hideSoftInputFromWindow(r5, r3)
        L2a:
            int r1 = r2.getItemId()
            r5 = 2131363698(0x7f0a0772, float:1.8347212E38)
            if (r1 != r5) goto L15e
            androidx.fragment.app.o r1 = r0.getParentFragment()
            boolean r2 = r1 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r2 == 0) goto L3e
            com.apple.android.music.collection.fragment.DialogHostFragment r1 = (com.apple.android.music.collection.fragment.DialogHostFragment) r1
            goto L3f
        L3e:
            r1 = r4
        L3f:
            if (r1 == 0) goto L4a
            com.apple.android.music.collection.DialogHostViewModel r1 = r1.d1()
            if (r1 == 0) goto L4a
            r1.notifyPositiveOptionEnabled(r3)
        L4a:
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel> r2 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.connect.fragments.ReportConcernFragment$c r2 = new com.apple.android.music.connect.fragments.ReportConcernFragment$c
            r2.<init>(r0)
            com.apple.android.music.connect.fragments.ReportConcernFragment$d r5 = new com.apple.android.music.connect.fragments.ReportConcernFragment$d
            r5.<init>(r0)
            com.apple.android.music.connect.fragments.ReportConcernFragment$e r6 = new com.apple.android.music.connect.fragments.ReportConcernFragment$e
            r6.<init>(r0)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r0, r1, r2, r5, r6)
            com.apple.android.music.connect.activity.ReportConcernViewModel r2 = r0.t1()
            android.os.Bundle r5 = r0.getArguments()
            if (r5 == 0) goto L14e
            java.lang.String r6 = "concern_type"
            java.lang.String r5 = r5.getString(r6)
            if (r5 == 0) goto L14e
            l8.a r7 = p240l8.a.valueOf(r5)
            if (r7 == 0) goto L14e
            android.os.Bundle r5 = r0.getArguments()
            if (r5 == 0) goto L8b
            java.lang.String r6 = "connect_post_id"
            java.lang.String r5 = r5.getString(r6)
            r8 = r5
            goto L8c
        L8b:
            r8 = r4
        L8c:
            android.os.Bundle r5 = r0.getArguments()
            if (r5 == 0) goto L9a
            java.lang.String r6 = "connect_post_comment_id"
            java.lang.String r5 = r5.getString(r6)
            r9 = r5
            goto L9b
        L9a:
            r9 = r4
        L9b:
            android.os.Bundle r5 = r0.getArguments()
            if (r5 == 0) goto La9
            java.lang.String r6 = "connect_post_target_id"
            java.lang.String r5 = r5.getString(r6)
            r10 = r5
            goto Laa
        La9:
            r10 = r4
        Laa:
            android.os.Bundle r5 = r0.getArguments()
            if (r5 == 0) goto Lb6
            java.lang.String r3 = "connect_post_target_type"
            int r3 = r5.getInt(r3)
        Lb6:
            r11 = r3
            android.os.Bundle r3 = r0.getArguments()
            if (r3 == 0) goto Lc5
            java.lang.String r5 = "connect_post_target_auc_type"
            java.lang.String r3 = r3.getString(r5)
            r15 = r3
            goto Lc6
        Lc5:
            r15 = r4
        Lc6:
            android.os.Bundle r3 = r0.getArguments()
            if (r3 == 0) goto Ld4
            java.lang.String r5 = "lyricsVersion"
            java.lang.String r3 = r3.getString(r5)
            r12 = r3
            goto Ld5
        Ld4:
            r12 = r4
        Ld5:
            android.os.Bundle r3 = r0.getArguments()
            if (r3 == 0) goto Le3
            java.lang.String r5 = "lyricsLineId"
            java.lang.String r3 = r3.getString(r5)
            r13 = r3
            goto Le4
        Le3:
            r13 = r4
        Le4:
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r1
            java.lang.String r14 = r1.getCurrentSystemLyricsLanguage()
            android.os.Bundle r1 = r0.getArguments()
            if (r1 == 0) goto Lfd
            java.lang.String r3 = "songId"
            java.lang.String r1 = r1.getString(r3)
            r16 = r1
            goto Lff
        Lfd:
            r16 = r4
        Lff:
            android.os.Bundle r1 = r0.getArguments()
            if (r1 == 0) goto L10e
            java.lang.String r3 = "artistId"
            java.lang.String r1 = r1.getString(r3)
            r17 = r1
            goto L110
        L10e:
            r17 = r4
        L110:
            android.os.Bundle r1 = r0.getArguments()
            if (r1 == 0) goto L123
            java.lang.String r3 = "intent_key_report_a_concern_item"
            java.lang.Class<com.apple.android.music.model.QueryContext> r5 = com.apple.android.music.model.QueryContext.class
            java.io.Serializable r1 = com.apple.android.music.utils.ExtensionsKt.l(r1, r3, r5)
            com.apple.android.music.model.QueryContext r1 = (com.apple.android.music.model.QueryContext) r1
            r18 = r1
            goto L125
        L123:
            r18 = r4
        L125:
            android.os.Bundle r1 = r0.getArguments()
            if (r1 == 0) goto L134
            java.lang.String r3 = "sessionID"
            java.lang.String r1 = r1.getString(r3)
            r19 = r1
            goto L136
        L134:
            r19 = r4
        L136:
            android.os.Bundle r0 = r0.getArguments()
            if (r0 == 0) goto L142
            java.lang.String r1 = "revisionID"
            java.lang.String r4 = r0.getString(r1)
        L142:
            r20 = r4
            l8.c r6 = new l8.c
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r2.postConcern(r6)
            r0 = 1
            return r0
        L14e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Mandatory BUNDLE_KEY_CONCERN_TYPE argument missing for "
            java.lang.String r2 = "ReportConcernFragment"
            java.lang.String r3 = "!"
            java.lang.String r1 = F9.j.c(r1, r2, r3)
            r0.<init>(r1)
            throw r0
        L15e:
            boolean r0 = super.onOptionsItemSelected(r22)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            android.os.Bundle r3 = r2.getArguments()
            r4 = 0
            r0 = 1
            if (r3 == 0) goto L40
            boolean r3 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r3)
            if (r3 != r0) goto L40
            androidx.lifecycle.d0 r3 = r2.f42934b
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.collection.DialogFlowViewModel r3 = (com.apple.android.music.collection.DialogFlowViewModel) r3
            r1 = 2132019370(0x7f1408aa, float:1.9677073E38)
            java.lang.String r1 = r2.getString(r1)
            r3.notifyPromptMessage(r1)
            androidx.fragment.app.o r3 = r2.getParentFragment()
            boolean r1 = r3 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r1 == 0) goto L33
            com.apple.android.music.collection.fragment.DialogHostFragment r3 = (com.apple.android.music.collection.fragment.DialogHostFragment) r3
            goto L34
        L33:
            r3 = r4
        L34:
            if (r3 == 0) goto L40
            com.apple.android.music.collection.DialogHostViewModel r3 = r3.d1()
            if (r3 == 0) goto L40
            r1 = 0
            r3.notifyPositiveOptionEnabled(r1)
        L40:
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L70
            boolean r3 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r3)
            if (r3 != r0) goto L70
            androidx.fragment.app.o r3 = r2.getParentFragment()
            boolean r0 = r3 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r0 == 0) goto L57
            com.apple.android.music.collection.fragment.DialogHostFragment r3 = (com.apple.android.music.collection.fragment.DialogHostFragment) r3
            goto L58
        L57:
            r3 = r4
        L58:
            if (r3 == 0) goto L70
            androidx.lifecycle.C r0 = r2.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.connect.fragments.d r1 = new com.apple.android.music.connect.fragments.d
            r1.<init>(r2, r3, r4)
            r3 = 3
            Nj.C1699g.c(r0, r4, r4, r1, r3)
        L70:
            com.apple.android.music.connect.activity.ReportConcernViewModel r3 = r2.t1()
            androidx.lifecycle.H r3 = r3.getResponseLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            I.t0 r0 = new I.t0
            r1 = 5
            r0.<init>(r2, r1)
            com.apple.android.music.connect.fragments.ReportConcernFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.connect.fragments.ReportConcernFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r0)
            r3.observe(r4, r2)
            return
    }

    public final void s1(p240l8.b r38, p506z0.InterfaceC6988n r39, int r40) {
            r37 = this;
            r0 = r37
            r1 = r38
            r2 = r40
            r3 = -396453765(0xffffffffe85e987b, float:-4.2047125E24)
            r4 = r39
            z0.q r13 = r4.i(r3)
            r3 = r2 & 6
            r4 = 2
            if (r3 != 0) goto L1f
            boolean r3 = r13.C(r1)
            if (r3 == 0) goto L1c
            r3 = 4
            goto L1d
        L1c:
            r3 = r4
        L1d:
            r3 = r3 | r2
            goto L20
        L1f:
            r3 = r2
        L20:
            r5 = r2 & 48
            if (r5 != 0) goto L30
            boolean r5 = r13.C(r0)
            if (r5 == 0) goto L2d
            r5 = 32
            goto L2f
        L2d:
            r5 = 16
        L2f:
            r3 = r3 | r5
        L30:
            r3 = r3 & 19
            r5 = 18
            if (r3 != r5) goto L42
            boolean r3 = r13.j()
            if (r3 != 0) goto L3d
            goto L42
        L3d:
            r13.I()
            goto L292
        L42:
            O0.i$a r5 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.d(r5, r3)
            O0.e r7 = O0.c.a.f14339a
            r14 = 0
            m1.a0 r7 = S.C2076l.d(r7, r14)
            long r8 = r13.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r13.T()
            O0.i r6 = O0.h.c(r6, r13)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r10 = r13.f86139S
            if (r10 == 0) goto L71
            r13.H(r15)
            goto L74
        L71:
            r13.r()
        L74:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r10, r13)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r7, r13)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r8)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r11, r13)
            com.apple.android.music.connect.activity.ReportConcernViewModel r6 = r0.t1()
            androidx.lifecycle.H r6 = r6.getResponseLiveData()
            z0.t0 r29 = com.apple.android.music.library3.librarypin.j.g(r6, r13)
            r6 = -1673573015(0xffffffff9c3f4d69, float:-6.329665E-22)
            r13.P(r6)
            java.lang.Object r6 = r29.getValue()
            com.apple.android.music.common.T0 r6 = (com.apple.android.music.common.T0) r6
            r30 = 0
            if (r6 == 0) goto Lb0
            com.apple.android.music.common.U0 r6 = r6.f40702a
            goto Lb2
        Lb0:
            r6 = r30
        Lb2:
            com.apple.android.music.common.U0 r12 = com.apple.android.music.common.U0.LOADING
            if (r6 != r12) goto Lbb
            r6 = 1056964608(0x3f000000, float:0.5)
        Lb8:
            r16 = r10
            goto Lbd
        Lbb:
            r6 = r3
            goto Lb8
        Lbd:
            r10 = 0
            r17 = r11
            r11 = 0
            r18 = r8
            r8 = r6
            r6 = 0
            r19 = r7
            r7 = 0
            r20 = r9
            r9 = 0
            r21 = r12
            r12 = 524283(0x7fffb, float:7.34677E-40)
            r31 = r16
            r35 = r17
            r34 = r18
            r32 = r19
            r33 = r20
            r36 = r21
            O0.i r6 = V0.L.c(r5, r6, r7, r8, r9, r10, r11, r12)
            O0.i r6 = S.C2062f1.d(r6, r3)
            r7 = -1673571890(0xffffffff9c3f51ce, float:-6.330233E-22)
            r13.P(r7)
            android.os.Bundle r7 = r0.getArguments()
            r8 = 1
            if (r7 == 0) goto Lf8
            boolean r7 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r7)
            if (r7 != r8) goto Lf8
            goto L11d
        Lf8:
            r7 = 2131099796(0x7f060094, float:1.7811955E38)
            long r9 = p411u1.a.a(r13, r7)
            V0.a0$a r7 = V0.a0.f23213a
            O0.i r16 = K.C1565w.b(r6, r9, r7)
            z0.E1 r6 = Rb.n.f17008c
            java.lang.Object r6 = r13.y(r6)
            bc.l r6 = (p036bc.l) r6
            float r6 = r6.f35822g
            r19 = 0
            r20 = 0
            r17 = 0
            r21 = 13
            r18 = r6
            O0.i r6 = S.O0.j(r16, r17, r18, r19, r20, r21)
        L11d:
            r13.Y(r14)
            r13.Y(r14)
            z0.E1 r7 = Rb.n.f17008c
            java.lang.Object r9 = r13.y(r7)
            bc.l r9 = (p036bc.l) r9
            float r9 = r9.f35817b
            r10 = 0
            O0.i r6 = S.O0.h(r6, r9, r10, r4)
            S.e$l r9 = S.C2057e.f18733c
            O0.e$a r11 = O0.c.a.f14350m
            S.z r9 = S.C2099x.a(r9, r11, r13, r14)
            long r11 = r13.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r13.T()
            O0.i r6 = O0.h.c(r6, r13)
            r13.G()
            boolean r8 = r13.f86139S
            if (r8 == 0) goto L155
            r13.H(r15)
        L152:
            r8 = r31
            goto L159
        L155:
            r13.r()
            goto L152
        L159:
            p506z0.H1.c(r9, r8, r13)
            r8 = r32
            p506z0.H1.c(r12, r8, r13)
            r8 = r33
            r9 = r34
            J3.C1366x.f(r11, r13, r8, r13, r9)
            r8 = r35
            p506z0.H1.c(r6, r8, r13)
            java.lang.Object r6 = r13.y(r7)
            bc.l r6 = (p036bc.l) r6
            float r6 = r6.f35822g
            O0.i r4 = S.O0.h(r5, r6, r10, r4)
            int r6 = r1.f63437b
            java.lang.String r6 = O1.q.s(r13, r6)
            z0.E1 r8 = Rb.n.f17009d
            java.lang.Object r8 = r13.y(r8)
            bc.a r8 = (p036bc.a) r8
            long r8 = r8.f35614A
            z0.E1 r10 = Rb.n.f17010e
            java.lang.Object r10 = r13.y(r10)
            bc.g r10 = (p036bc.g) r10
            g8.a r10 = r10.f35719x
            z1.X r24 = r10.d(r13)
            K1.h r10 = new K1.h
            r11 = 5
            r10.<init>(r11)
            r23 = 0
            r26 = 0
            r12 = r5
            r11 = r7
            r5 = r4
            r4 = r6
            r6 = r8
            r8 = 0
            r16 = r10
            r10 = 0
            r15 = r11
            r11 = 0
            r17 = r12
            r12 = 0
            r25 = r13
            r18 = r14
            r13 = 0
            r19 = r15
            r15 = 0
            r20 = r17
            r21 = r18
            r17 = 0
            r22 = r19
            r19 = 0
            r27 = r20
            r20 = 0
            r28 = r21
            r21 = 0
            r31 = r22
            r22 = 0
            r32 = r27
            r27 = 0
            r33 = r28
            r28 = 130040(0x1fbf8, float:1.82225E-40)
            r3 = r31
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r13 = r25
            java.util.Map<java.lang.String, java.lang.String> r4 = r1.f63439d
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = p042bi.v.M0(r4)
            java.lang.Object r3 = r13.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r7 = r3.f35822g
            r8 = 0
            r9 = 0
            r6 = 0
            r10 = 13
            r5 = r32
            O0.i r3 = S.O0.j(r5, r6, r7, r8, r9, r10)
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r3, r5)
            r5 = -936435109(0xffffffffc82f225b, float:-179337.42)
            r13.P(r5)
            boolean r5 = r13.C(r4)
            boolean r6 = r13.C(r0)
            r5 = r5 | r6
            java.lang.Object r6 = r13.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto L21d
            if (r6 != r7) goto L226
        L21d:
            K.j0 r6 = new K.j0
            r5 = 1
            r6.<init>(r4, r5, r0)
            r13.t(r6)
        L226:
            r12 = r6
            oi.l r12 = (p308oi.l) r12
            r4 = 0
            r13.Y(r4)
            r10 = 0
            r11 = 0
            r5 = 0
            r6 = 0
            r8 = r7
            r7 = 0
            r9 = r8
            r8 = 0
            r14 = r9
            r9 = 0
            r15 = r14
            r14 = 0
            r16 = r15
            r15 = 510(0x1fe, float:7.15E-43)
            r4 = r3
            r3 = r16
            U.C2403c.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r4 = 1
            r13.Y(r4)
            r5 = -1673244523(0xffffffff9c445095, float:-6.495511E-22)
            r13.P(r5)
            java.lang.Object r5 = r29.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            if (r5 == 0) goto L25a
            com.apple.android.music.common.U0 r5 = r5.f40702a
        L257:
            r6 = r36
            goto L25d
        L25a:
            r5 = r30
            goto L257
        L25d:
            if (r5 != r6) goto L28b
            r5 = -1673235224(0xffffffff9c4474e8, float:-6.500206E-22)
            r13.P(r5)
            java.lang.Object r5 = r13.A()
            if (r5 != r3) goto L274
            Sb.B1 r5 = new Sb.B1
            r3 = 2
            r5.<init>(r3)
            r13.t(r5)
        L274:
            r10 = r5
            oi.a r10 = (p308oi.a) r10
            r3 = 0
            r13.Y(r3)
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r11 = 28
            r5 = r32
            O0.i r5 = K.U.b(r5, r6, r7, r8, r9, r10, r11)
            Sb.E1.a(r5, r13, r3, r3)
            goto L28c
        L28b:
            r3 = 0
        L28c:
            r13.Y(r3)
            r13.Y(r4)
        L292:
            z0.S0 r3 = r13.a0()
            if (r3 == 0) goto L2a0
            I.z0 r4 = new I.z0
            r5 = 1
            r4.<init>(r2, r5, r0, r1)
            r3.f85921d = r4
        L2a0:
            return
    }

    public final com.apple.android.music.connect.activity.ReportConcernViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f42933a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.connect.activity.ReportConcernViewModel r0 = (com.apple.android.music.connect.activity.ReportConcernViewModel) r0
            return r0
    }
}
