package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends K.AbstractC1526c {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f9566o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f9567p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final F.E<Nj.InterfaceC1721r0> f9568q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final F.E<K.Z.a> f9569r0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.CombinedClickableNode$onClickKeyDownEvent$1", f = "Clickable.kt", l = {1138}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K.Z f9571b;

        public b(K.Z r1, kotlin.coroutines.Continuation<? super K.Z.b> r2) {
                r0 = this;
                r0.f9571b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                K.Z$b r1 = new K.Z$b
                K.Z r0 = r0.f9571b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.Z$b r0 = (K.Z.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f9570a
                K.Z r2 = r6.f9571b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r7)
                goto L2f
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                z0.E1 r7 = p312p1.C5675o0.f67976s
                java.lang.Object r7 = p291o1.C5567i.a(r2, r7)
                p1.p1 r7 = (p312p1.p1) r7
                long r4 = r7.b()
                r6.f9570a = r3
                java.lang.Object r6 = Nj.S.b(r4, r6)
                if (r6 != r0) goto L2f
                return r0
            L2f:
                oi.a<kotlin.Unit> r6 = r2.f9566o0
                if (r6 == 0) goto L36
                r6.invoke()
            L36:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public Z() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public Z(p308oi.a r9, p308oi.a r10, boolean r11, Q.k r12, K.I0 r13, boolean r14, boolean r15) {
            r8 = this;
            r5 = 0
            r6 = 0
            r0 = r8
            r7 = r9
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.f9566o0 = r10
            r0.f9567p0 = r11
            int r8 = F.r.f3668a
            F.E r8 = new F.E
            r9 = 6
            r8.<init>(r9)
            r0.f9568q0 = r8
            F.E r8 = new F.E
            r8.<init>(r9)
            r0.f9569r0 = r8
            return
    }

    @Override // K.AbstractC1526c
    public final void C2() {
            r0 = this;
            r0.G2()
            return
    }

    @Override // K.AbstractC1526c
    public final boolean D2(android.view.KeyEvent r7) {
            r6 = this;
            long r0 = p133g1.c.i(r7)
            oi.a<kotlin.Unit> r7 = r6.f9566o0
            r2 = 0
            if (r7 == 0) goto L24
            F.E<Nj.r0> r7 = r6.f9568q0
            java.lang.Object r3 = r7.b(r0)
            if (r3 != 0) goto L24
            Nj.G r3 = r6.f2()
            K.Z$b r4 = new K.Z$b
            r4.<init>(r6, r2)
            r5 = 3
            Nj.J0 r2 = Nj.C1699g.c(r3, r2, r2, r4, r5)
            r7.g(r0, r2)
            r7 = 1
            goto L25
        L24:
            r7 = 0
        L25:
            F.E<K.Z$a> r6 = r6.f9569r0
            java.lang.Object r6 = r6.b(r0)
            K.Z$a r6 = (K.Z.a) r6
            if (r6 != 0) goto L30
            return r7
        L30:
            r6 = 0
            throw r6
    }

    @Override // K.AbstractC1526c
    public final void E2(android.view.KeyEvent r6) {
            r5 = this;
            long r0 = p133g1.c.i(r6)
            F.E<Nj.r0> r6 = r5.f9568q0
            java.lang.Object r2 = r6.b(r0)
            r3 = 0
            if (r2 == 0) goto L24
            java.lang.Object r2 = r6.b(r0)
            Nj.r0 r2 = (Nj.InterfaceC1721r0) r2
            if (r2 == 0) goto L21
            boolean r4 = r2.isActive()
            if (r4 == 0) goto L20
            r4 = 0
            r2.a(r4)
            goto L21
        L20:
            r3 = 1
        L21:
            r6.f(r0)
        L24:
            if (r3 != 0) goto L2b
            oi.a<kotlin.Unit> r5 = r5.f9589Y
            r5.invoke()
        L2b:
            return
    }

    public final void G2() {
            r22 = this;
            r0 = r22
            F.E<Nj.r0> r1 = r0.f9568q0
            java.lang.Object[] r2 = r1.f3665c
            long[] r3 = r1.f3663a
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 0
            r10 = 7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r13 = 8
            r14 = 0
            if (r4 < 0) goto L5c
            r15 = r14
            r16 = 128(0x80, double:6.3E-322)
        L1a:
            r6 = r3[r15]
            r18 = 255(0xff, double:1.26E-321)
            long r8 = ~r6
            long r8 = r8 << r10
            long r8 = r8 & r6
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L53
            int r8 = r15 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            int r8 = 8 - r8
            r9 = r14
        L2e:
            if (r9 >= r8) goto L4e
            long r20 = r6 & r18
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r20 >= 0) goto L46
            int r20 = r15 << 3
            int r20 = r20 + r9
            r20 = r2[r20]
            r21 = r10
            r10 = r20
            Nj.r0 r10 = (Nj.InterfaceC1721r0) r10
            r10.a(r5)
            goto L48
        L46:
            r21 = r10
        L48:
            long r6 = r6 >> r13
            int r9 = r9 + 1
            r10 = r21
            goto L2e
        L4e:
            r21 = r10
            if (r8 != r13) goto L62
            goto L55
        L53:
            r21 = r10
        L55:
            if (r15 == r4) goto L62
            int r15 = r15 + 1
            r10 = r21
            goto L1a
        L5c:
            r21 = r10
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
        L62:
            r1.c()
            F.E<K.Z$a> r0 = r0.f9569r0
            java.lang.Object[] r1 = r0.f3665c
            long[] r2 = r0.f3663a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto La3
            r4 = r14
        L71:
            r5 = r2[r4]
            long r7 = ~r5
            long r7 = r7 << r21
            long r7 = r7 & r5
            long r7 = r7 & r11
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 == 0) goto L9e
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            int r7 = 8 - r7
            r8 = r14
        L84:
            if (r8 >= r7) goto L9c
            long r9 = r5 & r18
            int r9 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r9 < 0) goto L90
            long r5 = r5 >> r13
            int r8 = r8 + 1
            goto L84
        L90:
            int r0 = r4 << 3
            int r0 = r0 + r8
            r0 = r1[r0]
            K.Z$a r0 = (K.Z.a) r0
            r0.getClass()
            r0 = 0
            throw r0
        L9c:
            if (r7 != r13) goto La3
        L9e:
            if (r4 == r3) goto La3
            int r4 = r4 + 1
            goto L71
        La3:
            r0.c()
            return
    }

    @Override // O0.i.c
    public final void l2() {
            r0 = this;
            r0.G2()
            return
    }

    @Override // K.AbstractC1526c
    public final void u2(p447w1.L r4) {
            r3 = this;
            oi.a<kotlin.Unit> r0 = r3.f9566o0
            if (r0 == 0) goto L17
            Fj.m r0 = new Fj.m
            r1 = 1
            r0.<init>(r3, r1)
            vi.l<java.lang.Object>[] r3 = p447w1.H.f80111a
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r3 = p447w1.C6561p.f80155c
            w1.a r1 = new w1.a
            r2 = 0
            r1.<init>(r2, r0)
            r4.d(r3, r1)
        L17:
            return
    }

    @Override // K.AbstractC1526c
    public final p173i1.T v2() {
            r1 = this;
            K.c0 r0 = new K.c0
            r0.<init>(r1)
            i1.T r1 = p173i1.M.a(r0)
            return r1
    }
}
