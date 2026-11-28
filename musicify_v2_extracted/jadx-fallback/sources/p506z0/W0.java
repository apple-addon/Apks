package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", l = {1173}, m = "invokeSuspend", v = 1)
public final class W0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J4.C1443o3 f85956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f85957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f85958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.U0 f85959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.Y0 f85960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6983k0 f85961f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$2", f = "Recomposer.kt", l = {1173}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f85962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f85963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.Y0 f85964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6983k0 f85965d;

        public a(p506z0.Y0 r1, p506z0.InterfaceC6983k0 r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f85964c = r1
                r0.f85965d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                z0.W0$a r0 = new z0.W0$a
                z0.Y0 r1 = r2.f85964c
                z0.k0 r2 = r2.f85965d
                r0.<init>(r1, r2, r4)
                r0.f85963b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                z0.W0$a r0 = (z0.W0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f85962a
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
                java.lang.Object r4 = r3.f85963b
                Nj.G r4 = (Nj.G) r4
                r3.f85962a = r2
                z0.Y0 r1 = r3.f85964c
                z0.k0 r2 = r3.f85965d
                java.lang.Object r3 = r1.invoke(r4, r2, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public W0(p506z0.U0 r1, p506z0.Y0 r2, p506z0.InterfaceC6983k0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f85959d = r1
            r0.f85960e = r2
            r0.f85961f = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            z0.W0 r0 = new z0.W0
            z0.Y0 r1 = r3.f85960e
            z0.k0 r2 = r3.f85961f
            z0.U0 r3 = r3.f85959d
            r0.<init>(r3, r1, r2, r5)
            r0.f85958c = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            z0.W0 r0 = (p506z0.W0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r8.f85957b
            r3 = 0
            if (r2 == 0) goto L20
            if (r2 != r0) goto L18
            J4.o3 r0 = r8.f85956a
            java.lang.Object r1 = r8.f85958c
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L15
            goto Lca
        L15:
            r9 = move-exception
            goto L101
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L20:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f85958c
            Nj.G r9 = (Nj.G) r9
            ei.e r9 = r9.getCoroutineContext()
            Nj.r0 r9 = Nj.C1727u0.k(r9)
            z0.U0 r2 = r8.f85959d
            java.lang.Object r4 = r2.f85932d
            monitor-enter(r4)
            java.lang.Throwable r5 = r2.f85934f     // Catch: java.lang.Throwable -> L137
            if (r5 != 0) goto L149
            Qj.y0 r5 = r2.f85949v     // Catch: java.lang.Throwable -> L137
            java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L137
            z0.U0$d r5 = (z0.U0.d) r5     // Catch: java.lang.Throwable -> L137
            z0.U0$d r6 = z0.U0.d.ShuttingDown     // Catch: java.lang.Throwable -> L137
            int r5 = r5.compareTo(r6)     // Catch: java.lang.Throwable -> L137
            if (r5 <= 0) goto L141
            Nj.r0 r5 = r2.f85933e     // Catch: java.lang.Throwable -> L137
            if (r5 != 0) goto L139
            r2.f85933e = r9     // Catch: java.lang.Throwable -> L137
            r2.B()     // Catch: java.lang.Throwable -> L137
            monitor-exit(r4)
            z0.U0 r2 = r8.f85959d
            Sb.n r4 = new Sb.n
            r5 = 4
            r4.<init>(r2, r5)
            Ck.J r2 = M0.n.f11906a
            M0.n.e(r2)
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            java.lang.Object r5 = M0.n.f11913h     // Catch: java.lang.Throwable -> L134
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L134
            java.util.ArrayList r5 = p042bi.v.v0(r4, r5)     // Catch: java.lang.Throwable -> L134
            M0.n.f11913h = r5     // Catch: java.lang.Throwable -> L134
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L134
            monitor-exit(r2)
            J4.o3 r2 = new J4.o3
            r2.<init>(r4, r0)
            Qj.y0 r4 = p506z0.U0.f85927A
            z0.U0 r4 = r8.f85959d
            z0.U0$c r4 = r4.f85952z
        L7a:
            Qj.y0 r5 = p506z0.U0.f85927A
            java.lang.Object r6 = r5.getValue()
            C0.b r6 = (C0.b) r6
            F0.b r7 = r6.add(r4)
            if (r6 == r7) goto L8e
            boolean r5 = r5.compareAndSet(r6, r7)
            if (r5 == 0) goto L7a
        L8e:
            z0.U0 r4 = r8.f85959d     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r5 = r4.f85932d     // Catch: java.lang.Throwable -> Lad
            monitor-enter(r5)     // Catch: java.lang.Throwable -> Lad
            java.util.List r4 = r4.G()     // Catch: java.lang.Throwable -> Lfe
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lad
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> Lad
            int r5 = r5.size()     // Catch: java.lang.Throwable -> Lad
            r6 = 0
        La0:
            if (r6 >= r5) goto Lb2
            java.lang.Object r7 = r4.get(r6)     // Catch: java.lang.Throwable -> Lad
            z0.L r7 = (p506z0.L) r7     // Catch: java.lang.Throwable -> Lad
            r7.A()     // Catch: java.lang.Throwable -> Lad
            int r6 = r6 + r0
            goto La0
        Lad:
            r0 = move-exception
            r1 = r9
            r9 = r0
            r0 = r2
            goto L101
        Lb2:
            z0.W0$a r4 = new z0.W0$a     // Catch: java.lang.Throwable -> Lad
            z0.Y0 r5 = r8.f85960e     // Catch: java.lang.Throwable -> Lad
            z0.k0 r6 = r8.f85961f     // Catch: java.lang.Throwable -> Lad
            r4.<init>(r5, r6, r3)     // Catch: java.lang.Throwable -> Lad
            r8.f85958c = r9     // Catch: java.lang.Throwable -> Lad
            r8.f85956a = r2     // Catch: java.lang.Throwable -> Lad
            r8.f85957b = r0     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = Nj.H.e(r4, r8)     // Catch: java.lang.Throwable -> Lad
            if (r0 != r1) goto Lc8
            return r1
        Lc8:
            r1 = r9
            r0 = r2
        Lca:
            r0.dispose()
            z0.U0 r9 = r8.f85959d
            java.lang.Object r0 = r9.f85932d
            monitor-enter(r0)
            Nj.r0 r2 = r9.f85933e     // Catch: java.lang.Throwable -> Ld9
            if (r2 != r1) goto Ldb
            r9.f85933e = r3     // Catch: java.lang.Throwable -> Ld9
            goto Ldb
        Ld9:
            r8 = move-exception
            goto Lfc
        Ldb:
            r9.B()     // Catch: java.lang.Throwable -> Ld9
            monitor-exit(r0)
            Qj.y0 r9 = p506z0.U0.f85927A
            z0.U0 r8 = r8.f85959d
            z0.U0$c r8 = r8.f85952z
        Le5:
            Qj.y0 r9 = p506z0.U0.f85927A
            java.lang.Object r0 = r9.getValue()
            C0.b r0 = (C0.b) r0
            F0.b r1 = r0.o0(r8)
            if (r0 == r1) goto Lf9
            boolean r9 = r9.compareAndSet(r0, r1)
            if (r9 == 0) goto Le5
        Lf9:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lfc:
            monitor-exit(r0)
            throw r8
        Lfe:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lad
            throw r0     // Catch: java.lang.Throwable -> Lad
        L101:
            r0.dispose()
            z0.U0 r0 = r8.f85959d
            java.lang.Object r2 = r0.f85932d
            monitor-enter(r2)
            Nj.r0 r4 = r0.f85933e     // Catch: java.lang.Throwable -> L110
            if (r4 != r1) goto L112
            r0.f85933e = r3     // Catch: java.lang.Throwable -> L110
            goto L112
        L110:
            r8 = move-exception
            goto L132
        L112:
            r0.B()     // Catch: java.lang.Throwable -> L110
            monitor-exit(r2)
            Qj.y0 r0 = p506z0.U0.f85927A
            z0.U0 r8 = r8.f85959d
            z0.U0$c r8 = r8.f85952z
        L11c:
            Qj.y0 r0 = p506z0.U0.f85927A
            java.lang.Object r1 = r0.getValue()
            C0.b r1 = (C0.b) r1
            F0.b r2 = r1.o0(r8)
            if (r1 == r2) goto L131
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 != 0) goto L131
            goto L11c
        L131:
            throw r9
        L132:
            monitor-exit(r2)
            throw r8
        L134:
            r8 = move-exception
            monitor-exit(r2)
            throw r8
        L137:
            r8 = move-exception
            goto L14a
        L139:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L137
            java.lang.String r9 = "Recomposer already running"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L137
            throw r8     // Catch: java.lang.Throwable -> L137
        L141:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L137
            java.lang.String r9 = "Recomposer shut down"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L137
            throw r8     // Catch: java.lang.Throwable -> L137
        L149:
            throw r5     // Catch: java.lang.Throwable -> L137
        L14a:
            monitor-exit(r4)
            throw r8
    }
}
