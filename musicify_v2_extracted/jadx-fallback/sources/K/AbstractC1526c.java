package K;

/* JADX INFO: renamed from: K.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1526c extends p291o1.AbstractC5575m implements p291o1.D0, p133g1.f, p291o1.G0, p291o1.L0, p291o1.InterfaceC5565h, p291o1.InterfaceC5572k0, p112f1.d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final K.AbstractC1526c.b f9582n0 = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Q.k f9583Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public K.I0 f9584T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f9585U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.lang.String f9586V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p447w1.C6557l f9587W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f9588X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f9589Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final K.C1545l0 f9590Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public K.I0 f9591a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p173i1.O f9592b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public p291o1.InterfaceC5569j f9593c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Q.m.b f9594d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Q.g f9595e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final F.E<Q.m.b> f9596f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f9597g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Q.m.b f9598h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Q.k f9599i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f9600j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public K.AbstractC1526c.a f9601k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Nj.J0 f9602l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final K.AbstractC1526c.b f9603m0;

    /* JADX INFO: renamed from: K.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K.AbstractC1526c f9604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p112f1.c f9605b;

        public a(K.AbstractC1526c r1) {
                r0 = this;
                r0.<init>()
                r0.f9604a = r1
                return
        }

        public final void a() {
                r1 = this;
                f1.c r0 = r1.f9605b
                if (r0 == 0) goto Ld
                r0 = 0
                r1.f9605b = r0
                K.c r1 = r1.f9604a
                r0 = 1
                r1.y2(r0)
            Ld:
                return
        }
    }

    /* JADX INFO: renamed from: K.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: renamed from: K.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class C0081c extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.Boolean, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Boolean r19) {
                r18 = this;
                r0 = r19
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                r1 = r18
                java.lang.Object r1 = r1.receiver
                K.c r1 = (K.AbstractC1526c) r1
                if (r0 == 0) goto L14
                r1.B2()
                goto L81
            L14:
                Q.k r0 = r1.f9583Q
                r2 = 0
                F.E<Q.m$b> r3 = r1.f9596f0
                if (r0 == 0) goto L79
                java.lang.Object[] r0 = r3.f3665c
                long[] r4 = r3.f3663a
                int r5 = r4.length
                int r5 = r5 + (-2)
                r6 = 3
                if (r5 < 0) goto L69
                r8 = 0
            L26:
                r9 = r4[r8]
                long r11 = ~r9
                r13 = 7
                long r11 = r11 << r13
                long r11 = r11 & r9
                r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r11 = r11 & r13
                int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r11 == 0) goto L64
                int r11 = r8 - r5
                int r11 = ~r11
                int r11 = r11 >>> 31
                r12 = 8
                int r11 = 8 - r11
                r13 = 0
            L40:
                if (r13 >= r11) goto L62
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r9
                r16 = 128(0x80, double:6.3E-322)
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 >= 0) goto L5e
                int r14 = r8 << 3
                int r14 = r14 + r13
                r14 = r0[r14]
                Q.m$b r14 = (Q.m.b) r14
                Nj.G r15 = r1.f2()
                K.g r7 = new K.g
                r7.<init>(r1, r14, r2)
                Nj.C1699g.c(r15, r2, r2, r7, r6)
            L5e:
                long r9 = r9 >> r12
                int r13 = r13 + 1
                goto L40
            L62:
                if (r11 != r12) goto L69
            L64:
                if (r8 == r5) goto L69
                int r8 = r8 + 1
                goto L26
            L69:
                Q.m$b r0 = r1.f9598h0
                if (r0 == 0) goto L79
                Nj.G r4 = r1.f2()
                K.h r5 = new K.h
                r5.<init>(r1, r0, r2)
                Nj.C1699g.c(r4, r2, r2, r5, r6)
            L79:
                r3.c()
                r1.f9598h0 = r2
                r1.C2()
            L81:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: K.c$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionCancel$1$1$1", f = "Clickable.kt", l = {1726}, m = "invokeSuspend", v = 1)
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f9607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.a f9608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Nj.InterfaceC1688a0 f9609d;

        public d(Q.k r1, Q.m.a r2, Nj.InterfaceC1688a0 r3, kotlin.coroutines.Continuation<? super K.AbstractC1526c.d> r4) {
                r0 = this;
                r0.f9607b = r1
                r0.f9608c = r2
                r0.f9609d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                K.c$d r3 = new K.c$d
                Q.m$a r0 = r2.f9608c
                Nj.a0 r1 = r2.f9609d
                Q.k r2 = r2.f9607b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.c$d r0 = (K.AbstractC1526c.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f9606a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f9606a = r2
                Q.m$a r4 = r3.f9608c
                Q.k r1 = r3.f9607b
                java.lang.Object r4 = r1.b(r4, r3)
                if (r4 != r0) goto L25
                return r0
            L25:
                Nj.a0 r3 = r3.f9609d
                if (r3 == 0) goto L2c
                r3.dispose()
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: K.c$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$1", f = "Clickable.kt", l = {1669, 1674, 1675}, m = "invokeSuspend", v = 1)
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Q.m.c f9610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f9612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f9613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Q.k f9614e;

        public e(Nj.J0 r1, long r2, Q.k r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f9612c = r1
                r0.f9613d = r2
                r0.f9614e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                K.c$e r0 = new K.c$e
                Q.k r4 = r6.f9614e
                Nj.J0 r1 = r6.f9612c
                long r2 = r6.f9613d
                r5 = r8
                r0.<init>(r1, r2, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.c$e r0 = (K.AbstractC1526c.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f9611b
                Q.k r2 = r7.f9614e
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L27
                if (r1 == r5) goto L23
                if (r1 == r4) goto L1d
                if (r1 != r3) goto L15
                p020ai.r.b(r8)
                goto L58
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                Q.m$c r1 = r7.f9610a
                p020ai.r.b(r8)
                goto L4c
            L23:
                p020ai.r.b(r8)
                goto L35
            L27:
                p020ai.r.b(r8)
                r7.f9611b = r5
                Nj.J0 r8 = r7.f9612c
                java.lang.Object r8 = r8.L(r7)
                if (r8 != r0) goto L35
                goto L57
            L35:
                Q.m$b r8 = new Q.m$b
                long r5 = r7.f9613d
                r8.<init>(r5)
                Q.m$c r1 = new Q.m$c
                r1.<init>(r8)
                r7.f9610a = r1
                r7.f9611b = r4
                java.lang.Object r8 = r2.b(r8, r7)
                if (r8 != r0) goto L4c
                goto L57
            L4c:
                r8 = 0
                r7.f9610a = r8
                r7.f9611b = r3
                java.lang.Object r7 = r2.b(r1, r7)
                if (r7 != r0) goto L58
            L57:
                return r0
            L58:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: K.c$f */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$2$1", f = "Clickable.kt", l = {1686}, m = "invokeSuspend", v = 1)
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.k f9617c;

        public f(Q.k r1, Q.m.b r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f9616b = r2
                r0.f9617c = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                K.c$f r2 = new K.c$f
                Q.m$b r0 = r1.f9616b
                Q.k r1 = r1.f9617c
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.c$f r0 = (K.AbstractC1526c.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f9615a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Q.m$c r4 = new Q.m$c
                Q.m$b r1 = r3.f9616b
                r4.<init>(r1)
                r3.f9615a = r2
                Q.k r1 = r3.f9617c
                java.lang.Object r3 = r1.b(r4, r3)
                if (r3 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: K.c$g */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$1", f = "Clickable.kt", l = {1624, 1625}, m = "invokeSuspend", v = 1)
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f9619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f9621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ K.AbstractC1526c f9622e;

        public g(Q.k r1, Q.m.b r2, boolean r3, K.AbstractC1526c r4, kotlin.coroutines.Continuation<? super K.AbstractC1526c.g> r5) {
                r0 = this;
                r0.f9619b = r1
                r0.f9620c = r2
                r0.f9621d = r3
                r0.f9622e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                K.c$g r0 = new K.c$g
                Q.m$b r2 = r6.f9620c
                Q.k r1 = r6.f9619b
                boolean r3 = r6.f9621d
                K.c r4 = r6.f9622e
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.c$g r0 = (K.AbstractC1526c.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f9618a
                Q.m$b r2 = r7.f9620c
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r8)
                goto L37
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                p020ai.r.b(r8)
                goto L2c
            L1e:
                p020ai.r.b(r8)
                long r5 = K.W.f9555a
                r7.f9618a = r4
                java.lang.Object r8 = Nj.S.b(r5, r7)
                if (r8 != r0) goto L2c
                goto L36
            L2c:
                r7.f9618a = r3
                Q.k r8 = r7.f9619b
                java.lang.Object r8 = r8.b(r2, r7)
                if (r8 != r0) goto L37
            L36:
                return r0
            L37:
                boolean r8 = r7.f9621d
                K.c r7 = r7.f9622e
                if (r8 == 0) goto L40
                r7.f9598h0 = r2
                goto L42
            L40:
                r7.f9594d0 = r2
            L42:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: K.c$h */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$2", f = "Clickable.kt", l = {1638}, m = "invokeSuspend", v = 1)
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f9624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9625c;

        public h(Q.k r1, Q.m.b r2, kotlin.coroutines.Continuation<? super K.AbstractC1526c.h> r3) {
                r0 = this;
                r0.f9624b = r1
                r0.f9625c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                K.c$h r2 = new K.c$h
                Q.k r0 = r1.f9624b
                Q.m$b r1 = r1.f9625c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.c$h r0 = (K.AbstractC1526c.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f9623a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f9623a = r2
                Q.m$b r4 = r3.f9625c
                Q.k r1 = r3.f9624b
                java.lang.Object r3 = r1.b(r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: K.c$i */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1", f = "Clickable.kt", l = {1548}, m = "invokeSuspend", v = 1)
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K.AbstractC1526c f9627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9628c;

        public i(K.AbstractC1526c r1, Q.m.b r2, kotlin.coroutines.Continuation<? super K.AbstractC1526c.i> r3) {
                r0 = this;
                r0.f9627b = r1
                r0.f9628c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                K.c$i r2 = new K.c$i
                K.c r0 = r1.f9627b
                Q.m$b r1 = r1.f9628c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.c$i r0 = (K.AbstractC1526c.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f9626a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                K.c r4 = r3.f9627b
                Q.k r4 = r4.f9583Q
                if (r4 == 0) goto L29
                r3.f9626a = r2
                Q.m$b r1 = r3.f9628c
                java.lang.Object r3 = r4.b(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: K.c$j */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2", f = "Clickable.kt", l = {1559}, m = "invokeSuspend", v = 1)
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K.AbstractC1526c f9630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.m.b f9631c;

        public j(K.AbstractC1526c r1, Q.m.b r2, kotlin.coroutines.Continuation<? super K.AbstractC1526c.j> r3) {
                r0 = this;
                r0.f9630b = r1
                r0.f9631c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                K.c$j r2 = new K.c$j
                K.c r0 = r1.f9630b
                Q.m$b r1 = r1.f9631c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.c$j r0 = (K.AbstractC1526c.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f9629a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2e
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                K.c r5 = r4.f9630b
                Q.k r5 = r5.f9583Q
                if (r5 == 0) goto L2e
                Q.m$c r1 = new Q.m$c
                Q.m$b r3 = r4.f9631c
                r1.<init>(r3)
                r4.f9629a = r2
                java.lang.Object r4 = r5.b(r1, r4)
                if (r4 != r0) goto L2e
                return r0
            L2e:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: K.c$k */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$1", f = "Clickable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K.AbstractC1526c f9632a;

        public k(K.AbstractC1526c r1, kotlin.coroutines.Continuation<? super K.AbstractC1526c.k> r2) {
                r0 = this;
                r0.f9632a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                K.c$k r1 = new K.c$k
                K.c r0 = r0.f9632a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.c$k r0 = (K.AbstractC1526c.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                K.c r4 = r4.f9632a
                Q.g r5 = r4.f9595e0
                if (r5 != 0) goto L24
                Q.g r5 = new Q.g
                r5.<init>()
                Q.k r0 = r4.f9583Q
                if (r0 == 0) goto L22
                Nj.G r1 = r4.f2()
                K.d r2 = new K.d
                r3 = 0
                r2.<init>(r0, r5, r3)
                r0 = 3
                Nj.C1699g.c(r1, r3, r3, r2, r0)
            L22:
                r4.f9595e0 = r5
            L24:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: K.c$l */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$2", f = "Clickable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K.AbstractC1526c f9633a;

        public l(K.AbstractC1526c r1, kotlin.coroutines.Continuation<? super K.AbstractC1526c.l> r2) {
                r0 = this;
                r0.f9633a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                K.c$l r1 = new K.c$l
                K.c r0 = r0.f9633a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.c$l r0 = (K.AbstractC1526c.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                K.c r4 = r4.f9633a
                Q.g r5 = r4.f9595e0
                if (r5 == 0) goto L24
                Q.h r0 = new Q.h
                r0.<init>(r5)
                Q.k r5 = r4.f9583Q
                r1 = 0
                if (r5 == 0) goto L22
                Nj.G r2 = r4.f2()
                K.e r3 = new K.e
                r3.<init>(r5, r0, r1)
                r5 = 3
                Nj.C1699g.c(r2, r1, r1, r3, r5)
            L22:
                r4.f9595e0 = r1
            L24:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            K.c$b r0 = new K.c$b
            r0.<init>()
            K.AbstractC1526c.f9582n0 = r0
            return
    }

    public AbstractC1526c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public AbstractC1526c(Q.k r8, K.I0 r9, boolean r10, boolean r11, java.lang.String r12, p447w1.C6557l r13, p308oi.a r14) {
            r7 = this;
            r7.<init>()
            r7.f9583Q = r8
            r7.f9584T = r9
            r7.f9585U = r10
            r7.f9586V = r12
            r7.f9587W = r13
            r7.f9588X = r11
            r7.f9589Y = r14
            K.l0 r9 = new K.l0
            K.c$c r0 = new K.c$c
            java.lang.String r5 = "onFocusChange(Z)V"
            r6 = 0
            r1 = 1
            java.lang.Class<K.c> r3 = K.AbstractC1526c.class
            java.lang.String r4 = "onFocusChange"
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 0
            r9.<init>(r8, r7, r0)
            r2.f9590Z = r9
            int r8 = F.r.f3668a
            F.E r8 = new F.E
            r9 = 6
            r8.<init>(r9)
            r2.f9596f0 = r8
            r8 = 0
            r2.f9597g0 = r8
            Q.k r8 = r2.f9583Q
            r2.f9599i0 = r8
            if (r8 != 0) goto L3c
            r7 = 1
        L3c:
            r2.f9600j0 = r7
            K.c$b r7 = K.AbstractC1526c.f9582n0
            r2.f9603m0 = r7
            return
    }

    public final void A2(long r8, boolean r10) {
            r7 = this;
            Q.k r1 = r7.f9583Q
            if (r1 == 0) goto L39
            Q.m$b r2 = new Q.m$b
            r2.<init>(r8)
            boolean r8 = r7.w2()
            r9 = 3
            r6 = 0
            if (r8 == 0) goto L24
            Nj.G r8 = r7.f2()
            K.c$g r0 = new K.c$g
            r5 = 0
            r4 = r7
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            Nj.J0 r7 = Nj.C1699g.c(r8, r6, r6, r0, r9)
            r4.f9602l0 = r7
            return
        L24:
            r4 = r7
            r3 = r10
            if (r3 == 0) goto L2b
            r4.f9598h0 = r2
            goto L2d
        L2b:
            r4.f9594d0 = r2
        L2d:
            Nj.G r7 = r4.f2()
            K.c$h r8 = new K.c$h
            r8.<init>(r1, r2, r6)
            Nj.C1699g.c(r7, r6, r6, r8, r9)
        L39:
            return
    }

    public final void B2() {
            r3 = this;
            o1.j r0 = r3.f9593c0
            if (r0 == 0) goto L5
            goto L30
        L5:
            boolean r0 = r3.f9585U
            if (r0 == 0) goto Lc
            K.I0 r0 = r3.f9591a0
            goto Le
        Lc:
            K.I0 r0 = r3.f9584T
        Le:
            if (r0 == 0) goto L30
            Q.k r1 = r3.f9583Q
            if (r1 != 0) goto L1b
            Q.l r1 = new Q.l
            r1.<init>()
            r3.f9583Q = r1
        L1b:
            K.l0 r1 = r3.f9590Z
            Q.k r2 = r3.f9583Q
            r1.w2(r2)
            Q.k r1 = r3.f9583Q
            kotlin.jvm.internal.l.d(r1)
            o1.j r0 = r0.a(r1)
            r3.r2(r0)
            r3.f9593c0 = r0
        L30:
            return
    }

    @Override // p112f1.d
    public final void C1() {
            r0 = this;
            K.c$a r0 = r0.f9601k0
            if (r0 == 0) goto L7
            r0.a()
        L7:
            return
    }

    public void C2() {
            r0 = this;
            return
    }

    public abstract boolean D2(android.view.KeyEvent r1);

    public abstract void E2(android.view.KeyEvent r1);

    public final void F2(Q.k r4, K.I0 r5, boolean r6, boolean r7, java.lang.String r8, p447w1.C6557l r9, p308oi.a<kotlin.Unit> r10) {
            r3 = this;
            Q.k r0 = r3.f9599i0
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L13
            r3.x2()
            r3.f9599i0 = r4
            r3.f9583Q = r4
            r4 = r2
            goto L14
        L13:
            r4 = r1
        L14:
            K.I0 r0 = r3.f9584T
            boolean r0 = kotlin.jvm.internal.l.c(r0, r5)
            if (r0 != 0) goto L1f
            r3.f9584T = r5
            r4 = r2
        L1f:
            boolean r5 = r3.f9585U
            if (r5 == r6) goto L2b
            r3.f9585U = r6
            if (r6 == 0) goto L2a
            r3.u0()
        L2a:
            r4 = r2
        L2b:
            boolean r5 = r3.f9588X
            K.l0 r6 = r3.f9590Z
            if (r5 == r7) goto L46
            if (r7 == 0) goto L37
            r3.r2(r6)
            goto L3d
        L37:
            r3.s2(r6)
            r3.x2()
        L3d:
            o1.E r5 = p291o1.C5571k.g(r3)
            r5.Q()
            r3.f9588X = r7
        L46:
            java.lang.String r5 = r3.f9586V
            boolean r5 = kotlin.jvm.internal.l.c(r5, r8)
            if (r5 != 0) goto L57
            r3.f9586V = r8
            o1.E r5 = p291o1.C5571k.g(r3)
            r5.Q()
        L57:
            w1.l r5 = r3.f9587W
            boolean r5 = kotlin.jvm.internal.l.c(r5, r9)
            if (r5 != 0) goto L68
            r3.f9587W = r9
            o1.E r5 = p291o1.C5571k.g(r3)
            r5.Q()
        L68:
            r3.f9589Y = r10
            boolean r5 = r3.f9600j0
            Q.k r7 = r3.f9599i0
            if (r7 != 0) goto L72
            r8 = r2
            goto L73
        L72:
            r8 = r1
        L73:
            if (r5 == r8) goto L81
            if (r7 != 0) goto L78
            r1 = r2
        L78:
            r3.f9600j0 = r1
            if (r1 != 0) goto L81
            o1.j r5 = r3.f9593c0
            if (r5 != 0) goto L81
            goto L82
        L81:
            r2 = r4
        L82:
            if (r2 == 0) goto L97
            o1.j r4 = r3.f9593c0
            if (r4 != 0) goto L8c
            boolean r5 = r3.f9600j0
            if (r5 != 0) goto L97
        L8c:
            if (r4 == 0) goto L91
            r3.s2(r4)
        L91:
            r4 = 0
            r3.f9593c0 = r4
            r3.B2()
        L97:
            Q.k r3 = r3.f9583Q
            r6.w2(r3)
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r5) {
            r4 = this;
            w1.l r0 = r4.f9587W
            if (r0 == 0) goto L9
            int r0 = r0.f80145a
            p447w1.H.n(r5, r0)
        L9:
            java.lang.String r0 = r4.f9586V
            K.b r1 = new K.b
            r2 = 0
            r1.<init>(r4, r2)
            vi.l<java.lang.Object>[] r2 = p447w1.H.f80111a
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r2 = p447w1.C6561p.f80154b
            w1.a r3 = new w1.a
            r3.<init>(r0, r1)
            r5.d(r2, r3)
            boolean r0 = r4.f9588X
            if (r0 == 0) goto L27
            K.l0 r0 = r4.f9590Z
            r0.I0(r5)
            goto L2a
        L27:
            p447w1.H.a(r5)
        L2a:
            r4.u2(r5)
            return
    }

    @Override // p133g1.f
    public final boolean O0(android.view.KeyEvent r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p112f1.d
    public final void V0(p112f1.a r11, p173i1.EnumC5059p r12) {
            r10 = this;
            r10.B2()
            boolean r0 = r10.f9588X
            if (r0 == 0) goto Lfc
            K.c$a r0 = r10.f9601k0
            if (r0 != 0) goto L12
            K.c$a r0 = new K.c$a
            r0.<init>(r10)
            r10.f9601k0 = r0
        L12:
            K.c$a r0 = r10.f9601k0
            if (r0 == 0) goto Lfc
            oi.a<kotlin.Unit> r10 = r10.f9589Y
            i1.p r1 = p173i1.EnumC5059p.Main
            java.util.ArrayList r11 = r11.f57472a
            r2 = 0
            if (r12 != r1) goto Ld5
            f1.c r12 = r0.f9605b
            r1 = 1
            K.c r3 = r0.f9604a
            if (r12 != 0) goto L4e
            int r10 = r11.size()
            r12 = r2
        L2b:
            if (r12 >= r10) goto Lfc
            java.lang.Object r4 = r11.get(r12)
            f1.c r4 = (p112f1.c) r4
            boolean r5 = r4.f57483h
            if (r5 != 0) goto L4b
            boolean r4 = r4.f57479d
            if (r4 == 0) goto L4b
            java.lang.Object r10 = r11.get(r2)
            f1.c r10 = (p112f1.c) r10
            r0.f9605b = r10
            long r11 = r10.f57478c
            r3.A2(r11, r1)
            r10.f57484i = r1
            return
        L4b:
            int r12 = r12 + 1
            goto L2b
        L4e:
            int r4 = r11.size()
            r5 = r2
        L53:
            long r6 = r12.f57478c
            if (r5 >= r4) goto L90
            java.lang.Object r8 = r11.get(r5)
            f1.c r8 = (p112f1.c) r8
            boolean r9 = r8.f57483h
            if (r9 == 0) goto L8d
            boolean r8 = r8.f57479d
            if (r8 == 0) goto L8d
            java.lang.Object r10 = r11.get(r2)
            f1.c r10 = (p112f1.c) r10
            long r10 = r10.f57478c
            long r10 = U0.c.e(r10, r6)
            z0.E1 r12 = p312p1.C5675o0.f67976s
            java.lang.Object r12 = p291o1.C5567i.a(r3, r12)
            p1.p1 r12 = (p312p1.p1) r12
            float r12 = r12.g()
            float r10 = U0.c.c(r10)
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 <= 0) goto Lfc
            r0.a()
            return
        L8d:
            int r5 = r5 + 1
            goto L53
        L90:
            int r12 = r11.size()
            r4 = r2
        L95:
            if (r4 >= r12) goto Lc3
            java.lang.Object r5 = r11.get(r4)
            f1.c r5 = (p112f1.c) r5
            boolean r8 = r5.f57484i
            if (r8 != 0) goto Lac
            boolean r8 = r5.f57483h
            if (r8 == 0) goto Lac
            boolean r5 = r5.f57479d
            if (r5 != 0) goto Lac
            int r4 = r4 + 1
            goto L95
        Lac:
            int r10 = r11.size()
        Lb0:
            if (r2 >= r10) goto Lfc
            java.lang.Object r12 = r11.get(r2)
            f1.c r12 = (p112f1.c) r12
            boolean r12 = r12.f57484i
            if (r12 == 0) goto Lc0
            r0.a()
            return
        Lc0:
            int r2 = r2 + 1
            goto Lb0
        Lc3:
            java.lang.Object r11 = r11.get(r2)
            f1.c r11 = (p112f1.c) r11
            r11.f57484i = r1
            r3.z2(r6, r1)
            r10.invoke()
            r10 = 0
            r0.f9605b = r10
            return
        Ld5:
            i1.p r10 = p173i1.EnumC5059p.Final
            if (r12 != r10) goto Lfc
            f1.c r10 = r0.f9605b
            if (r10 == 0) goto Lfc
            int r10 = r11.size()
        Le1:
            if (r2 >= r10) goto Lfc
            java.lang.Object r12 = r11.get(r2)
            f1.c r12 = (p112f1.c) r12
            boolean r1 = r12.f57484i
            if (r1 == 0) goto Lf9
            f1.c r1 = r0.f9605b
            boolean r12 = r12.equals(r1)
            if (r12 != 0) goto Lf9
            r0.a()
            return
        Lf9:
            int r2 = r2 + 1
            goto Le1
        Lfc:
            return
    }

    @Override // p291o1.G0
    public final boolean X1() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p133g1.f
    public final boolean g1(android.view.KeyEvent r11) {
            r10 = this;
            r10.B2()
            long r0 = p133g1.c.i(r11)
            boolean r2 = r10.f9588X
            r3 = 3
            r4 = 0
            F.E<Q.m$b> r5 = r10.f9596f0
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4a
            int r2 = p133g1.c.j(r11)
            r8 = 2
            if (r2 != r8) goto L4a
            boolean r2 = K.U.f(r11)
            if (r2 == 0) goto L4a
            boolean r2 = r5.a(r0)
            if (r2 != 0) goto L40
            Q.m$b r2 = new Q.m$b
            long r8 = r10.f9597g0
            r2.<init>(r8)
            r5.g(r0, r2)
            Q.k r0 = r10.f9583Q
            if (r0 == 0) goto L3e
            Nj.G r0 = r10.f2()
            K.c$i r1 = new K.c$i
            r1.<init>(r10, r2, r4)
            Nj.C1699g.c(r0, r4, r4, r1, r3)
        L3e:
            r0 = r6
            goto L41
        L40:
            r0 = r7
        L41:
            boolean r10 = r10.D2(r11)
            if (r10 != 0) goto L77
            if (r0 == 0) goto L78
            goto L77
        L4a:
            boolean r2 = r10.f9588X
            if (r2 == 0) goto L78
            int r2 = p133g1.c.j(r11)
            if (r2 != r6) goto L78
            boolean r2 = K.U.f(r11)
            if (r2 == 0) goto L78
            java.lang.Object r0 = r5.f(r0)
            Q.m$b r0 = (Q.m.b) r0
            if (r0 == 0) goto L75
            Q.k r1 = r10.f9583Q
            if (r1 == 0) goto L72
            Nj.G r1 = r10.f2()
            K.c$j r2 = new K.c$j
            r2.<init>(r10, r0, r4)
            Nj.C1699g.c(r1, r4, r4, r2, r3)
        L72:
            r10.E2(r11)
        L75:
            if (r0 == 0) goto L78
        L77:
            return r6
        L78:
            return r7
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // O0.i.c
    public final void j2() {
            r1 = this;
            r1.u0()
            boolean r0 = r1.f9600j0
            if (r0 != 0) goto La
            r1.B2()
        La:
            boolean r0 = r1.f9588X
            if (r0 == 0) goto L13
            K.l0 r0 = r1.f9590Z
            r1.r2(r0)
        L13:
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r2 = this;
            r2.x2()
            Q.k r0 = r2.f9599i0
            r1 = 0
            if (r0 != 0) goto La
            r2.f9583Q = r1
        La:
            o1.j r0 = r2.f9593c0
            if (r0 == 0) goto L11
            r2.s2(r0)
        L11:
            r2.f9593c0 = r1
            return
    }

    public void m1() {
            r3 = this;
            Q.k r0 = r3.f9583Q
            if (r0 == 0) goto L10
            Q.g r1 = r3.f9595e0
            if (r1 == 0) goto L10
            Q.h r2 = new Q.h
            r2.<init>(r1)
            r0.a(r2)
        L10:
            r0 = 0
            r3.f9595e0 = r0
            i1.O r3 = r3.f9592b0
            if (r3 == 0) goto L1a
            r3.m1()
        L1a:
            return
    }

    public void p0(p173i1.C5058o r9, p173i1.EnumC5059p r10, long r11) {
            r8 = this;
            r0 = 33
            long r1 = r11 >> r0
            r3 = 32
            long r1 = r1 << r3
            long r4 = r11 << r3
            long r4 = r4 >> r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            long r0 = r1 | r4
            long r4 = r0 >> r3
            int r2 = (int) r4
            float r2 = (float) r2
            long r0 = r0 & r6
            int r0 = (int) r0
            float r0 = (float) r0
            int r1 = java.lang.Float.floatToRawIntBits(r2)
            long r1 = (long) r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r4 = (long) r0
            long r0 = r1 << r3
            long r2 = r4 & r6
            long r0 = r0 | r2
            r8.f9597g0 = r0
            r8.B2()
            boolean r0 = r8.f9588X
            if (r0 == 0) goto L58
            i1.p r0 = p173i1.EnumC5059p.Main
            if (r10 != r0) goto L58
            int r0 = r9.f59523f
            r1 = 4
            r2 = 3
            r3 = 0
            if (r0 != r1) goto L49
            Nj.G r0 = r8.f2()
            K.c$k r1 = new K.c$k
            r1.<init>(r8, r3)
            Nj.C1699g.c(r0, r3, r3, r1, r2)
            goto L58
        L49:
            r1 = 5
            if (r0 != r1) goto L58
            Nj.G r0 = r8.f2()
            K.c$l r1 = new K.c$l
            r1.<init>(r8, r3)
            Nj.C1699g.c(r0, r3, r3, r1, r2)
        L58:
            i1.O r0 = r8.f9592b0
            if (r0 != 0) goto L67
            i1.T r0 = r8.v2()
            if (r0 == 0) goto L67
            r8.r2(r0)
            r8.f9592b0 = r0
        L67:
            i1.O r8 = r8.f9592b0
            if (r8 == 0) goto L6e
            r8.p0(r9, r10, r11)
        L6e:
            return
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r2 = this;
            boolean r0 = r2.f9585U
            if (r0 == 0) goto Ld
            Ck.C r0 = new Ck.C
            r1 = 1
            r0.<init>(r2, r1)
            p291o1.C5574l0.a(r2, r0)
        Ld:
            return
    }

    public void u2(p447w1.L r1) {
            r0 = this;
            return
    }

    public abstract p173i1.T v2();

    public final boolean w2() {
            r4 = this;
            r0 = 0
            kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
            r1.<init>()
            O.P0$a r2 = O.P0.f13831Q
            K.P r3 = new K.P
            r3.<init>(r1, r0)
            R6.b.i(r4, r2, r3)
            boolean r1 = r1.f62965a
            if (r1 != 0) goto L33
            int r1 = K.W.f9556b
            android.view.View r4 = p291o1.C5573l.a(r4)
            android.view.ViewParent r4 = r4.getParent()
        L1e:
            if (r4 == 0) goto L32
            boolean r1 = r4 instanceof android.view.ViewGroup
            if (r1 == 0) goto L32
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            boolean r1 = r4.shouldDelayChildPressedState()
            if (r1 == 0) goto L2d
            goto L33
        L2d:
            android.view.ViewParent r4 = r4.getParent()
            goto L1e
        L32:
            return r0
        L33:
            r4 = 1
            return r4
    }

    @Override // p291o1.L0
    public final java.lang.Object x() {
            r0 = this;
            K.c$b r0 = r0.f9603m0
            return r0
    }

    public final void x2() {
            r17 = this;
            r0 = r17
            Q.k r1 = r0.f9583Q
            F.E<Q.m$b> r2 = r0.f9596f0
            if (r1 == 0) goto L76
            Q.m$b r3 = r0.f9594d0
            if (r3 == 0) goto L14
            Q.m$a r4 = new Q.m$a
            r4.<init>(r3)
            r1.a(r4)
        L14:
            Q.m$b r3 = r0.f9598h0
            if (r3 == 0) goto L20
            Q.m$a r4 = new Q.m$a
            r4.<init>(r3)
            r1.a(r4)
        L20:
            Q.g r3 = r0.f9595e0
            if (r3 == 0) goto L2c
            Q.h r4 = new Q.h
            r4.<init>(r3)
            r1.a(r4)
        L2c:
            java.lang.Object[] r3 = r2.f3665c
            long[] r4 = r2.f3663a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L76
            r6 = 0
            r7 = r6
        L37:
            r8 = r4[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L71
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L51:
            if (r12 >= r10) goto L6f
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L6b
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            Q.m$b r13 = (Q.m.b) r13
            Q.m$a r14 = new Q.m$a
            r14.<init>(r13)
            r1.a(r14)
        L6b:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L51
        L6f:
            if (r10 != r11) goto L76
        L71:
            if (r7 == r5) goto L76
            int r7 = r7 + 1
            goto L37
        L76:
            r1 = 0
            r0.f9594d0 = r1
            r0.f9598h0 = r1
            r0.f9595e0 = r1
            r2.c()
            return
    }

    public final void y2(boolean r7) {
            r6 = this;
            Q.k r0 = r6.f9583Q
            if (r0 == 0) goto L58
            Nj.J0 r1 = r6.f9602l0
            r2 = 0
            if (r1 == 0) goto L18
            boolean r1 = r1.isActive()
            r3 = 1
            if (r1 != r3) goto L18
            Nj.J0 r0 = r6.f9602l0
            if (r0 == 0) goto L51
            r0.a(r2)
            goto L51
        L18:
            if (r7 == 0) goto L1d
            Q.m$b r1 = r6.f9598h0
            goto L1f
        L1d:
            Q.m$b r1 = r6.f9594d0
        L1f:
            if (r1 == 0) goto L51
            Q.m$a r3 = new Q.m$a
            r3.<init>(r1)
            Nj.G r1 = r6.f2()
            Uj.d r1 = (Uj.C2505d) r1
            Nj.r0$a r4 = Nj.InterfaceC1721r0.a.f13653a
            ei.e r1 = r1.f22923a
            ei.e$a r1 = r1.get(r4)
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            if (r1 == 0) goto L43
            K.a r4 = new K.a
            r5 = 0
            r4.<init>(r0, r5, r3)
            Nj.a0 r1 = r1.G(r4)
            goto L44
        L43:
            r1 = r2
        L44:
            Nj.G r4 = r6.f2()
            K.c$d r5 = new K.c$d
            r5.<init>(r0, r3, r1, r2)
            r0 = 3
            Nj.C1699g.c(r4, r2, r2, r5, r0)
        L51:
            if (r7 == 0) goto L56
            r6.f9598h0 = r2
            return
        L56:
            r6.f9594d0 = r2
        L58:
            return
    }

    public final void z2(long r10, boolean r12) {
            r9 = this;
            Q.k r4 = r9.f9583Q
            if (r4 == 0) goto L3f
            Nj.J0 r1 = r9.f9602l0
            r6 = 3
            r7 = 0
            if (r1 == 0) goto L23
            boolean r0 = r1.isActive()
            r2 = 1
            if (r0 != r2) goto L23
            r1.a(r7)
            Nj.G r8 = r9.f2()
            K.c$e r0 = new K.c$e
            r5 = 0
            r2 = r10
            r0.<init>(r1, r2, r4, r5)
            Nj.C1699g.c(r8, r7, r7, r0, r6)
            goto L38
        L23:
            if (r12 == 0) goto L28
            Q.m$b r10 = r9.f9598h0
            goto L2a
        L28:
            Q.m$b r10 = r9.f9594d0
        L2a:
            if (r10 == 0) goto L38
            Nj.G r11 = r9.f2()
            K.c$f r0 = new K.c$f
            r0.<init>(r4, r10, r7)
            Nj.C1699g.c(r11, r7, r7, r0, r6)
        L38:
            if (r12 == 0) goto L3d
            r9.f9598h0 = r7
            return
        L3d:
            r9.f9594d0 = r7
        L3f:
            return
    }
}
