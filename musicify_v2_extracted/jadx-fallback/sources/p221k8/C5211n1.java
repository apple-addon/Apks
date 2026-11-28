package p221k8;

/* JADX INFO: renamed from: k8.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5211n1 {

    /* JADX INFO: renamed from: k8.n1$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationRecentSectionKt$ConcertHubLocationRecentSection$1$1", f = "ConcertHubLocationRecentSection.kt", l = {30}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K.p1 f62459b;

        public a(K.p1 r1, kotlin.coroutines.Continuation<? super p221k8.C5211n1.a> r2) {
                r0 = this;
                r0.f62459b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                k8.n1$a r1 = new k8.n1$a
                K.p1 r0 = r0.f62459b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                k8.n1$a r0 = (p221k8.C5211n1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f62458a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2c
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f62458a = r2
                K.p1 r4 = r3.f62459b
                z0.A0 r1 = r4.f9759a
                int r1 = r1.p()
                int r1 = 0 - r1
                float r1 = (float) r1
                java.lang.Object r3 = D1.c.w(r4, r1, r3)
                if (r3 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: k8.n1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K.p1 f62460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Sb.B3<p200j8.C> f62461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f62462c;

        public b(K.p1 r1, Sb.B3<p200j8.C> r2, p308oi.l<? super p200j8.C, kotlin.Unit> r3) {
                r0 = this;
                r0.<init>()
                r0.f62460a = r1
                r0.f62461b = r2
                r0.f62462c = r3
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
                r13 = this;
                r6 = r14
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r15 = (java.lang.Number) r15
                int r14 = r15.intValue()
                r14 = r14 & 3
                r15 = 2
                if (r14 != r15) goto L1a
                boolean r14 = r6.j()
                if (r14 != 0) goto L15
                goto L1a
            L15:
                r6.I()
                goto Lf1
            L1a:
                O0.i$a r14 = O0.i.a.f14365a
                K.p1 r15 = r13.f62460a
                r9 = 1
                O0.i r14 = K.i1.c(r14, r15, r9, r9)
                S.e$l r15 = S.C2057e.f18733c
                O0.e$a r0 = O0.c.a.f14350m
                r10 = 0
                S.z r15 = S.C2099x.a(r15, r0, r6, r10)
                long r0 = r6.m()
                int r0 = java.lang.Long.hashCode(r0)
                z0.J0 r1 = r6.q()
                O0.i r14 = O0.h.c(r14, r6)
                o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
                r2.getClass()
                o1.E$a r2 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r3 = r6.k()
                r11 = 0
                if (r3 == 0) goto Lf4
                r6.G()
                boolean r3 = r6.g()
                if (r3 == 0) goto L57
                r6.H(r2)
                goto L5a
            L57:
                r6.r()
            L5a:
                o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r15, r2, r6)
                o1.g$a$e r15 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r1, r15, r6)
                java.lang.Integer r15 = java.lang.Integer.valueOf(r0)
                o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r6, r15, r0)
                o1.g$a$a r15 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r6, r15)
                o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r14, r15, r6)
                r14 = -1792847102(0xffffffff95235302, float:-3.298307E-26)
                r6.P(r14)
                Sb.B3<j8.C> r14 = r13.f62461b
                java.util.List<T> r15 = r14.f19361a
                java.util.Iterator r15 = r15.iterator()
                r0 = r10
            L86:
                boolean r1 = r15.hasNext()
                if (r1 == 0) goto Leb
                java.lang.Object r1 = r15.next()
                int r12 = r0 + 1
                if (r0 < 0) goto Le7
                j8.C r1 = (p200j8.C) r1
                r2 = r0
                r0 = r1
                b1.d r1 = p371s0.c.a()
                r3 = -1776182012(0xffffffff96219d04, float:-1.3055022E-25)
                r6.P(r3)
                oi.l<j8.C, kotlin.Unit> r3 = r13.f62462c
                boolean r4 = r6.O(r3)
                boolean r5 = r6.O(r0)
                r4 = r4 | r5
                java.lang.Object r5 = r6.A()
                if (r4 != 0) goto Lb7
                z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
                if (r5 != r4) goto Lc0
            Lb7:
                k8.j0 r5 = new k8.j0
                r4 = 1
                r5.<init>(r3, r4, r0)
                r6.t(r5)
            Lc0:
                oi.a r5 = (p308oi.a) r5
                r6.J()
                java.util.List<T> r3 = r14.f19361a
                int r4 = r3.size()
                int r4 = r4 - r9
                if (r2 >= r4) goto Ld1
                r2 = r3
                r3 = r9
                goto Ld3
            Ld1:
                r2 = r3
                r3 = r10
            Ld3:
                int r2 = r2.size()
                if (r2 != r9) goto Ldc
                r4 = r9
            Lda:
                r2 = r5
                goto Lde
            Ldc:
                r4 = r10
                goto Lda
            Lde:
                r5 = 0
                r7 = 0
                r8 = 32
                p221k8.C5220q1.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                r0 = r12
                goto L86
            Le7:
                p042bi.o.z()
                throw r11
            Leb:
                r6.J()
                r6.u()
            Lf1:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            Lf4:
                Nj.K.g()
                throw r11
        }
    }

    public static final void a(Sb.B3<p200j8.C> r9, p308oi.l<? super p200j8.C, kotlin.Unit> r10, p308oi.a<kotlin.Unit> r11, float r12, p506z0.InterfaceC6988n r13, int r14) {
            java.lang.String r0 = "recentLocationsState"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onUpdateSelection"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "clearRecentLocations"
            kotlin.jvm.internal.l.g(r11, r0)
            r0 = -777658406(0xffffffffd1a5dfda, float:-8.905315E10)
            z0.q r6 = r13.i(r0)
            boolean r13 = r6.O(r9)
            if (r13 == 0) goto L1e
            r13 = 4
            goto L1f
        L1e:
            r13 = 2
        L1f:
            r13 = r13 | r14
            boolean r0 = r6.C(r10)
            if (r0 == 0) goto L29
            r0 = 32
            goto L2b
        L29:
            r0 = 16
        L2b:
            r13 = r13 | r0
            boolean r0 = r6.C(r11)
            if (r0 == 0) goto L35
            r0 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r0 = 128(0x80, float:1.8E-43)
        L37:
            r13 = r13 | r0
            boolean r0 = r6.d(r12)
            if (r0 == 0) goto L41
            r0 = 2048(0x800, float:2.87E-42)
            goto L43
        L41:
            r0 = 1024(0x400, float:1.435E-42)
        L43:
            r13 = r13 | r0
            r0 = r13 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            if (r0 != r1) goto L56
            boolean r0 = r6.j()
            if (r0 != 0) goto L51
            goto L56
        L51:
            r6.I()
        L54:
            r2 = r11
            goto Lb8
        L56:
            java.util.List<T> r0 = r9.f19361a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L54
            K.p1 r0 = K.i1.b(r6)
            java.lang.Object r1 = p042bi.v.d0(r9)
            r2 = -2088716331(0xffffffff8380b7d5, float:-7.56537E-37)
            r6.P(r2)
            boolean r2 = r6.O(r0)
            java.lang.Object r3 = r6.A()
            if (r2 != 0) goto L7a
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L83
        L7a:
            k8.n1$a r3 = new k8.n1$a
            r2 = 0
            r3.<init>(r0, r2)
            r6.t(r3)
        L83:
            oi.p r3 = (p308oi.p) r3
            r2 = 0
            r6.Y(r2)
            p506z0.V.g(r1, r3, r6)
            r1 = 2132019295(0x7f14085f, float:1.967692E38)
            java.lang.String r1 = O1.q.s(r6, r1)
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 0
            r4 = 1
            O0.i r3 = S.C2062f1.h(r2, r3, r12, r4)
            float r2 = p221k8.C5214o1.f62470a
            a0.g r5 = p003a0.h.a(r2)
            k8.n1$b r2 = new k8.n1$b
            r2.<init>(r0, r9, r10)
            r0 = 230238248(0xdb92828, float:1.1411173E-30)
            H0.h r4 = H0.i.c(r0, r4, r2, r6)
            int r13 = r13 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            r7 = r13 | 3072(0xc00, float:4.305E-42)
            r8 = 0
            r2 = r11
            p221k8.C5243y1.a(r1, r2, r3, r4, r5, r6, r7, r8)
        Lb8:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto Lc9
            r11 = r10
            r10 = r9
            k8.m1 r9 = new k8.m1
            r13 = r12
            r12 = r2
            r9.<init>(r10, r11, r12, r13, r14)
            r0.f85921d = r9
        Lc9:
            return
    }
}
