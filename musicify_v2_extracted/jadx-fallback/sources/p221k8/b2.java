package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0.C2558y f62319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f62320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f62321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62323f;

    public b2(java.lang.String r1, V0.C2558y r2, int r3, p308oi.a<kotlin.Unit> r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f62318a = r1
            r0.f62319b = r2
            r0.f62320c = r3
            r0.f62321d = r4
            r0.f62322e = r5
            r0.f62323f = r6
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r34, p506z0.InterfaceC6988n r35, java.lang.Integer r36) {
            r33 = this;
            r0 = r33
            r1 = r34
            S.A r1 = (S.A) r1
            r14 = r35
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r2 = r36
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$Card"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r14.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r14.I()
            goto L232
        L29:
            O0.i$a r1 = O0.i.a.f14365a
            float r2 = p221k8.d2.f62343b
            O0.i r2 = S.O0.f(r1, r2)
            O0.e$b r3 = O0.c.a.f14349k
            S.e$k r4 = S.C2057e.f18731a
            r5 = 48
            S.a1 r3 = S.Y0.a(r4, r3, r14, r5)
            long r6 = r14.m()
            int r4 = java.lang.Long.hashCode(r6)
            z0.J0 r6 = r14.q()
            O0.i r2 = O0.h.c(r2, r14)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r14.k()
            r18 = 0
            if (r8 == 0) goto L239
            r14.G()
            boolean r8 = r14.g()
            if (r8 == 0) goto L67
            r14.H(r7)
            goto L6a
        L67:
            r14.r()
        L6a:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r8, r14)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r3, r14)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r4, r6)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r4)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r9, r14)
            float r2 = p221k8.d2.f62342a
            O0.i r2 = S.C2062f1.n(r1, r2)
            j7.a r10 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r10 = r10.a()
            z0.E1 r11 = Rb.n.f17011f
            java.lang.Object r11 = r14.y(r11)
            bc.f r11 = (p036bc.f) r11
            a0.g r11 = r11.f35683h
            r16 = 0
            r17 = 2852(0xb24, float:3.997E-42)
            r12 = r3
            java.lang.String r3 = r0.f62318a
            r13 = r4
            r4 = 0
            r15 = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            r19 = r7
            r7 = 0
            r20 = r9
            V0.y r9 = r0.f62319b
            r21 = r8
            r8 = r10
            r10 = 0
            r22 = r6
            r6 = r11
            r11 = 0
            r23 = r12
            int r12 = r0.f62320c
            r24 = r13
            r13 = 0
            r25 = r15
            r15 = 3078(0xc06, float:4.313E-42)
            r34 = r1
            r27 = r19
            r32 = r20
            r28 = r21
            r30 = r22
            r29 = r23
            r31 = r24
            r1 = r25
            Sb.G1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r2 = 1065353216(0x3f800000, float:1.0)
            double r3 = (double) r2
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto Le0
            goto Le5
        Le0:
            java.lang.String r3 = "invalid weight; must be greater than zero"
            T.a.a(r3)
        Le5:
            S.x0 r4 = new S.x0
            r3 = 1
            r4.<init>(r2, r3)
            float r5 = p221k8.d2.f62344c
            r6 = 0
            r9 = 14
            r7 = 0
            r8 = 0
            O0.i r2 = S.O0.j(r4, r5, r6, r7, r8, r9)
            O0.e$a r3 = O0.c.a.f14350m
            S.e$l r4 = S.C2057e.f18733c
            S.z r1 = S.C2099x.a(r4, r3, r14, r1)
            long r3 = r14.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r14.q()
            O0.i r2 = O0.h.c(r2, r14)
            z0.c r5 = r14.k()
            if (r5 == 0) goto L235
            r14.G()
            boolean r5 = r14.g()
            if (r5 == 0) goto L125
            r5 = r27
            r14.H(r5)
        L122:
            r5 = r28
            goto L129
        L125:
            r14.r()
            goto L122
        L129:
            p506z0.H1.c(r1, r5, r14)
            r12 = r29
            p506z0.H1.c(r4, r12, r14)
            r1 = r30
            r13 = r31
            F9.k.e(r3, r14, r1, r14, r13)
            r1 = r32
            p506z0.H1.c(r2, r1, r14)
            r1 = -1433807043(0xffffffffaa89d73d, float:-2.448544E-13)
            r14.P(r1)
            java.lang.String r2 = r0.f62322e
            if (r2 == 0) goto L183
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r14.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r4 = r1.f35667z
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r14.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35716t
            z1.X r22 = r1.d(r14)
            r25 = 0
            r26 = 131066(0x1fffa, float:1.83663E-40)
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r23 = r14
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r14 = r23
        L183:
            r14.J()
            r1 = -1433797548(0xffffffffaa89fc54, float:-2.4511177E-13)
            r14.P(r1)
            java.lang.String r2 = r0.f62323f
            if (r2 == 0) goto L1cc
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r14.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r4 = r1.f35615B
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r14.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.w
            z1.X r22 = r1.d(r14)
            r25 = 0
            r26 = 131066(0x1fffa, float:1.83663E-40)
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r23 = r14
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r14 = r23
        L1cc:
            r14.J()
            r14.u()
            float r1 = p221k8.d2.f62345d
            r2 = r34
            O0.i r3 = S.C2062f1.n(r2, r1)
            r1 = 401989609(0x17f5dfe9, float:1.5889277E-24)
            r14.P(r1)
            oi.a<kotlin.Unit> r0 = r0.f62321d
            boolean r1 = r14.O(r0)
            java.lang.Object r2 = r14.A()
            if (r1 != 0) goto L1f0
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L1fa
        L1f0:
            Ba.J r2 = new Ba.J
            r1 = 9
            r2.<init>(r0, r1)
            r14.t(r2)
        L1fa:
            r7 = r2
            oi.a r7 = (p308oi.a) r7
            r14.J()
            r5 = 0
            r8 = 15
            r4 = 0
            r6 = 0
            O0.i r0 = K.U.c(r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = "concert_set_list_play_button"
            O0.i r4 = com.apple.android.music.utils.ExtensionsKt.b(r0, r1, r14)
            r0 = 2131231666(0x7f0803b2, float:1.807942E38)
            r1 = 54
            b1.d r2 = p411u1.f.b(r0, r14, r1)
            r0 = 2132019153(0x7f1407d1, float:1.9676633E38)
            java.lang.String r3 = O1.q.s(r14, r0)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r14.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r5 = r0.f35667z
            r8 = 0
            r9 = 0
            r7 = r14
            p446w0.R1.c(r2, r3, r4, r5, r7, r8, r9)
            r14.u()
        L232:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L235:
            Nj.K.g()
            throw r18
        L239:
            Nj.K.g()
            throw r18
    }
}
