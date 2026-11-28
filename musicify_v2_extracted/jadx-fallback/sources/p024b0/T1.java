package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.C0 f34376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p507z1.C7015c f34377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M0.q<p308oi.l<p024b0.C3009h1, kotlin.Unit>> f34378c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$3$1", f = "TextLinkScope.kt", l = {247}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p024b0.W0 f34380b;

        public a(p024b0.W0 r1, kotlin.coroutines.Continuation<? super b0.T1.a> r2) {
                r0 = this;
                r0.f34380b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                b0.T1$a r1 = new b0.T1$a
                b0.W0 r0 = r0.f34380b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                b0.T1$a r0 = (b0.T1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f34379a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3f
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                r4.f34379a = r2
                b0.W0 r5 = r4.f34380b
                r5.getClass()
                F.H r1 = new F.H
                r2 = 0
                r1.<init>(r2)
                Q.k r2 = r5.f34425a
                Qj.o0 r2 = r2.c()
                b0.V0 r3 = new b0.V0
                r3.<init>(r1, r5)
                r2.getClass()
                fi.a r4 = Qj.o0.l(r2, r3, r4)
                if (r4 != r0) goto L3a
                goto L3c
            L3a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L3c:
                if (r4 != r0) goto L3f
                return r0
            L3f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p506z0.Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p024b0.T1 f34381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f34382b;

        public b(p024b0.T1 r1, p308oi.l r2) {
                r0 = this;
                r0.<init>()
                r0.f34381a = r1
                r0.f34382b = r2
                return
        }

        @Override // p506z0.Q
        public final void dispose() {
                r1 = this;
                b0.T1 r0 = r1.f34381a
                M0.q<oi.l<b0.h1, kotlin.Unit>> r0 = r0.f34378c
                oi.l r1 = r1.f34382b
                r0.remove(r1)
                return
        }
    }

    public T1(p507z1.C7015c r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r2.f34376a = r0
            Nj.B r0 = new Nj.B
            r1 = 3
            r0.<init>(r1)
            z1.c r3 = r3.a(r0)
            r2.f34377b = r3
            M0.q r3 = new M0.q
            r3.<init>()
            r2.f34378c = r3
            return
    }

    public static p507z1.C7015c.d c(p507z1.C7015c.d r3, p507z1.Q r4) {
            z1.s r4 = r4.f86314b
            int r0 = r4.f86402f
            int r0 = r0 + (-1)
            r1 = 0
            int r4 = r4.c(r0, r1)
            r0 = 0
            int r2 = r3.f86358b
            if (r2 >= r4) goto L1d
            int r2 = r3.f86359c
            int r4 = java.lang.Math.min(r2, r4)
            r2 = 11
            z1.c$d r3 = p507z1.C7015c.d.a(r3, r0, r1, r4, r2)
            return r3
        L1d:
            return r0
    }

    public final void a(p506z0.InterfaceC6988n r26, int r27) {
            r25 = this;
            r0 = r25
            r1 = r27
            r2 = 1154651354(0x44d294da, float:1684.6516)
            r3 = r26
            z0.q r2 = r3.i(r2)
            boolean r3 = r2.C(r0)
            r5 = 2
            if (r3 == 0) goto L16
            r3 = 4
            goto L17
        L16:
            r3 = r5
        L17:
            r3 = r3 | r1
            r6 = r3 & 3
            r8 = 0
            if (r6 == r5) goto L1f
            r6 = 1
            goto L20
        L1f:
            r6 = r8
        L20:
            r9 = r3 & 1
            boolean r6 = r2.s(r9, r6)
            if (r6 == 0) goto L1d1
            z0.E1 r6 = p312p1.C5675o0.f67975r
            java.lang.Object r6 = r2.y(r6)
            p1.g1 r6 = (p312p1.g1) r6
            z1.c r9 = r0.f34377b
            java.lang.String r10 = r9.f86347b
            int r10 = r10.length()
            java.util.List r9 = r9.b(r10)
            r10 = r9
            java.util.Collection r10 = (java.util.Collection) r10
            int r10 = r10.size()
            r11 = r8
        L44:
            if (r11 >= r10) goto L1d4
            java.lang.Object r12 = r9.get(r11)
            z1.c$d r12 = (p507z1.C7015c.d) r12
            int r13 = r12.f86358b
            int r14 = r12.f86359c
            r15 = 716130110(0x2aaf473e, float:3.113568E-13)
            if (r13 == r14) goto L1c1
            r13 = 725478935(0x2b3dee17, float:6.7476705E-13)
            r2.P(r13)
            java.lang.Object r13 = r2.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r14) goto L67
            Q.l r13 = J3.C1344j.c(r2)
        L67:
            Q.k r13 = (Q.k) r13
            r26 = 4
            O0.i$a r4 = O0.i.a.f14365a
            r23 = r5
            V.z r5 = new V.z
            r24 = 1
            r7 = 1
            r5.<init>(r0, r7, r12)
            O0.i r4 = V0.L.a(r4, r5)
            java.lang.Object r5 = r2.A()
            if (r5 != r14) goto L8a
            Ba.q r5 = new Ba.q
            r7 = 2
            r5.<init>(r7)
            r2.t(r5)
        L8a:
            oi.l r5 = (p308oi.l) r5
            O0.i r4 = p447w1.v.b(r4, r8, r5)
            b0.Y1 r5 = new b0.Y1
            b0.S1 r7 = new b0.S1
            r7.<init>(r0, r12)
            r5.<init>(r7)
            O0.i r4 = r4.d1(r5)
            O0.i r4 = K.C1558s0.a(r4, r13)
            i1.t$a r5 = p173i1.InterfaceC5062t.f59526a
            r5.getClass()
            i1.b r5 = p173i1.v.f59530c
            O0.i r16 = Qd.b.h(r4, r5)
            boolean r4 = r2.C(r0)
            boolean r5 = r2.O(r12)
            r4 = r4 | r5
            boolean r5 = r2.C(r6)
            r4 = r4 | r5
            java.lang.Object r5 = r2.A()
            if (r4 != 0) goto Lc3
            if (r5 != r14) goto Lcc
        Lc3:
            b0.P1 r5 = new b0.P1
            r4 = 0
            r5.<init>(r0, r12, r6, r4)
            r2.t(r5)
        Lcc:
            r21 = r5
            oi.a r21 = (p308oi.a) r21
            r19 = 0
            r20 = 0
            r18 = 0
            r22 = 508(0x1fc, float:7.12E-43)
            r17 = r13
            O0.i r4 = K.U.d(r16, r17, r18, r19, r20, r21, r22)
            S.C2076l.a(r4, r2, r8)
            T r4 = r12.f86357a
            z1.o r4 = (p507z1.AbstractC7027o) r4
            z1.S r5 = r4.b()
            if (r5 == 0) goto L1b9
            z1.L r7 = r5.f86319a
            if (r7 != 0) goto Lfd
            z1.L r7 = r5.f86320b
            if (r7 != 0) goto Lfd
            z1.L r7 = r5.f86321c
            if (r7 != 0) goto Lfd
            z1.L r5 = r5.f86322d
            if (r5 != 0) goto Lfd
            goto L1b9
        Lfd:
            r5 = 726303039(0x2b4a813f, float:7.194418E-13)
            r2.P(r5)
            java.lang.Object r5 = r2.A()
            if (r5 != r14) goto L111
            b0.W0 r5 = new b0.W0
            r5.<init>(r13)
            r2.t(r5)
        L111:
            b0.W0 r5 = (p024b0.W0) r5
            kotlin.Unit r7 = kotlin.Unit.f62964a
            java.lang.Object r13 = r2.A()
            r15 = 0
            if (r13 != r14) goto L124
            b0.T1$a r13 = new b0.T1$a
            r13.<init>(r5, r15)
            r2.t(r13)
        L124:
            oi.p r13 = (p308oi.p) r13
            p506z0.V.g(r7, r13, r2)
            z0.A0 r7 = r5.f34426b
            int r7 = r7.p()
            r7 = r7 & 2
            if (r7 == 0) goto L136
            r7 = r24
            goto L137
        L136:
            r7 = r8
        L137:
            java.lang.Boolean r16 = java.lang.Boolean.valueOf(r7)
            z0.A0 r7 = r5.f34426b
            int r13 = r7.p()
            r13 = r13 & 1
            if (r13 == 0) goto L148
            r13 = r24
            goto L149
        L148:
            r13 = r8
        L149:
            java.lang.Boolean r17 = java.lang.Boolean.valueOf(r13)
            int r7 = r7.p()
            r7 = r7 & 4
            if (r7 == 0) goto L158
            r7 = r24
            goto L159
        L158:
            r7 = r8
        L159:
            java.lang.Boolean r18 = java.lang.Boolean.valueOf(r7)
            z1.S r7 = r4.b()
            if (r7 == 0) goto L168
            z1.L r7 = r7.f86319a
            r19 = r7
            goto L16a
        L168:
            r19 = r15
        L16a:
            z1.S r7 = r4.b()
            if (r7 == 0) goto L175
            z1.L r7 = r7.f86320b
            r20 = r7
            goto L177
        L175:
            r20 = r15
        L177:
            z1.S r7 = r4.b()
            if (r7 == 0) goto L182
            z1.L r7 = r7.f86321c
            r21 = r7
            goto L184
        L182:
            r21 = r15
        L184:
            z1.S r4 = r4.b()
            if (r4 == 0) goto L18c
            z1.L r15 = r4.f86322d
        L18c:
            r22 = r15
            java.lang.Object[] r4 = new java.lang.Object[]{r16, r17, r18, r19, r20, r21, r22}
            boolean r7 = r2.C(r0)
            boolean r13 = r2.O(r12)
            r7 = r7 | r13
            java.lang.Object r13 = r2.A()
            if (r7 != 0) goto L1a3
            if (r13 != r14) goto L1ac
        L1a3:
            b0.Q1 r13 = new b0.Q1
            r7 = 0
            r13.<init>(r0, r12, r5, r7)
            r2.t(r13)
        L1ac:
            oi.l r13 = (p308oi.l) r13
            int r5 = r3 << 6
            r5 = r5 & 896(0x380, float:1.256E-42)
            r0.b(r4, r13, r2, r5)
        L1b5:
            r2.Y(r8)
            goto L1bd
        L1b9:
            r2.P(r15)
            goto L1b5
        L1bd:
            r2.Y(r8)
            goto L1cb
        L1c1:
            r23 = r5
            r26 = 4
            r24 = 1
            r2.P(r15)
            goto L1bd
        L1cb:
            int r11 = r11 + 1
            r5 = r23
            goto L44
        L1d1:
            r2.I()
        L1d4:
            z0.S0 r2 = r2.a0()
            if (r2 == 0) goto L1e2
            b0.R1 r3 = new b0.R1
            r4 = 0
            r3.<init>(r1, r4, r0)
            r2.f85921d = r3
        L1e2:
            return
    }

    public final void b(java.lang.Object[] r8, p308oi.l<? super p024b0.C3009h1, kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11) {
            r7 = this;
            r0 = -2083052099(0xffffffff83d725bd, float:-1.2645229E-36)
            z0.q r10 = r10.i(r0)
            r0 = r11 & 48
            r1 = 32
            if (r0 != 0) goto L19
            boolean r0 = r10.C(r9)
            if (r0 == 0) goto L15
            r0 = r1
            goto L17
        L15:
            r0 = 16
        L17:
            r0 = r0 | r11
            goto L1a
        L19:
            r0 = r11
        L1a:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L2a
            boolean r2 = r10.C(r7)
            if (r2 == 0) goto L27
            r2 = 256(0x100, float:3.59E-43)
            goto L29
        L27:
            r2 = 128(0x80, float:1.8E-43)
        L29:
            r0 = r0 | r2
        L2a:
            int r2 = r8.length
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = -358306546(0xffffffffeaa4ad0e, float:-9.954053E25)
            r10.F(r3, r2)
            int r2 = r8.length
            boolean r2 = r10.e(r2)
            r3 = 0
            r4 = 4
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L40:
            r2 = r3
        L41:
            r0 = r0 | r2
            int r2 = r8.length
            r5 = r3
        L44:
            if (r5 >= r2) goto L55
            r6 = r8[r5]
            boolean r6 = r10.C(r6)
            if (r6 == 0) goto L50
            r6 = r4
            goto L51
        L50:
            r6 = r3
        L51:
            r0 = r0 | r6
            int r5 = r5 + 1
            goto L44
        L55:
            r10.Y(r3)
            r2 = r0 & 14
            if (r2 != 0) goto L5e
            r0 = r0 | 2
        L5e:
            r2 = r0 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            r5 = 1
            if (r2 == r4) goto L67
            r2 = r5
            goto L68
        L67:
            r2 = r3
        L68:
            r4 = r0 & 1
            boolean r2 = r10.s(r4, r2)
            if (r2 == 0) goto Lae
            i6.q r2 = new i6.q
            r4 = 2
            r2.<init>(r4)
            r2.a(r9)
            r2.b(r8)
            java.lang.Object r2 = r2.f59666a
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r4 = r2.size()
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.Object[] r2 = r2.toArray(r4)
            boolean r4 = r10.C(r7)
            r0 = r0 & 112(0x70, float:1.57E-43)
            if (r0 != r1) goto L93
            r3 = r5
        L93:
            r0 = r4 | r3
            java.lang.Object r1 = r10.A()
            if (r0 != 0) goto L9f
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto La8
        L9f:
            O.z1 r1 = new O.z1
            r0 = 5
            r1.<init>(r7, r0, r9)
            r10.t(r1)
        La8:
            oi.l r1 = (p308oi.l) r1
            p506z0.V.d(r2, r1, r10)
            goto Lb1
        Lae:
            r10.I()
        Lb1:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto Lc3
            W.s0 r0 = new W.s0
            r5 = 1
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f85921d = r0
        Lc3:
            return
    }
}
