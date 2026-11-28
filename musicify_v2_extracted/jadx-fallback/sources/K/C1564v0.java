package K;

/* JADX INFO: renamed from: K.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1564v0 extends O0.i.c implements p291o1.D0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Q.k f9816L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Q.g f9817M;

    /* JADX INFO: renamed from: K.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$1", f = "Hoverable.kt", l = {89}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K.C1564v0 f9819b;

        public a(K.C1564v0 r1, kotlin.coroutines.Continuation<? super K.C1564v0.a> r2) {
                r0 = this;
                r0.f9819b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                K.v0$a r1 = new K.v0$a
                K.v0 r0 = r0.f9819b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.v0$a r0 = (K.C1564v0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f9818a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f9818a = r2
                K.v0 r4 = r3.f9819b
                java.lang.Object r3 = K.C1564v0.r2(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: K.v0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$2", f = "Hoverable.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K.C1564v0 f9821b;

        public b(K.C1564v0 r1, kotlin.coroutines.Continuation<? super K.C1564v0.b> r2) {
                r0 = this;
                r0.f9821b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                K.v0$b r1 = new K.v0$b
                K.v0 r0 = r0.f9821b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.v0$b r0 = (K.C1564v0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f9820a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f9820a = r2
                K.v0 r4 = r3.f9821b
                java.lang.Object r3 = K.C1564v0.s2(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public static final java.lang.Object r2(K.C1564v0 r4, p150gi.c r5) {
            r4.getClass()
            boolean r0 = r5 instanceof K.C1560t0
            if (r0 == 0) goto L16
            r0 = r5
            K.t0 r0 = (K.C1560t0) r0
            int r1 = r0.f9803d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f9803d = r1
            goto L1b
        L16:
            K.t0 r0 = new K.t0
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f9801b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9803d
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            Q.g r0 = r0.f9800a
            p020ai.r.b(r5)
            goto L4e
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            p020ai.r.b(r5)
            Q.g r5 = r4.f9817M
            if (r5 != 0) goto L50
            Q.g r5 = new Q.g
            r5.<init>()
            Q.k r2 = r4.f9816L
            r0.f9800a = r5
            r0.f9803d = r3
            java.lang.Object r0 = r2.b(r5, r0)
            if (r0 != r1) goto L4d
            return r1
        L4d:
            r0 = r5
        L4e:
            r4.f9817M = r0
        L50:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final java.lang.Object s2(K.C1564v0 r4, p150gi.c r5) {
            r4.getClass()
            boolean r0 = r5 instanceof K.C1562u0
            if (r0 == 0) goto L16
            r0 = r5
            K.u0 r0 = (K.C1562u0) r0
            int r1 = r0.f9808c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f9808c = r1
            goto L1b
        L16:
            K.u0 r0 = new K.u0
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f9806a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9808c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r5)
            goto L49
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            p020ai.r.b(r5)
            Q.g r5 = r4.f9817M
            if (r5 == 0) goto L4c
            Q.h r2 = new Q.h
            r2.<init>(r5)
            Q.k r5 = r4.f9816L
            r0.f9808c = r3
            java.lang.Object r5 = r5.b(r2, r0)
            if (r5 != r1) goto L49
            return r1
        L49:
            r5 = 0
            r4.f9817M = r5
        L4c:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    @Override // O0.i.c
    public final void k2() {
            r0 = this;
            r0.t2()
            return
    }

    @Override // p291o1.D0
    public final void m1() {
            r0 = this;
            r0.t2()
            return
    }

    @Override // p291o1.D0
    public final void p0(p173i1.C5058o r1, p173i1.EnumC5059p r2, long r3) {
            r0 = this;
            i1.p r3 = p173i1.EnumC5059p.Main
            if (r2 != r3) goto L27
            int r1 = r1.f59523f
            r2 = 4
            r3 = 3
            r4 = 0
            if (r1 != r2) goto L18
            Nj.G r1 = r0.f2()
            K.v0$a r2 = new K.v0$a
            r2.<init>(r0, r4)
            Nj.C1699g.c(r1, r4, r4, r2, r3)
            return
        L18:
            r2 = 5
            if (r1 != r2) goto L27
            Nj.G r1 = r0.f2()
            K.v0$b r2 = new K.v0$b
            r2.<init>(r0, r4)
            Nj.C1699g.c(r1, r4, r4, r2, r3)
        L27:
            return
    }

    public final void t2() {
            r2 = this;
            Q.g r0 = r2.f9817M
            if (r0 == 0) goto L11
            Q.h r1 = new Q.h
            r1.<init>(r0)
            Q.k r0 = r2.f9816L
            r0.a(r1)
            r0 = 0
            r2.f9817M = r0
        L11:
            return
    }
}
