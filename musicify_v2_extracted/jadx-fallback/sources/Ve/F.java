package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F<TResult> extends Ve.k<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f24179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ve.C f24180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f24182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Object f24183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Exception f24184f;

    public F() {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f24179a = r0
            Ve.C r0 = new Ve.C
            r0.<init>()
            r1.f24180b = r0
            return
    }

    @Override // Ve.k
    public final void a(java.util.concurrent.Executor r2, Ve.InterfaceC2601d r3) {
            r1 = this;
            Ve.u r0 = new Ve.u
            r0.<init>(r2, r3)
            Ve.C r2 = r1.f24180b
            r2.a(r0)
            r1.w()
            return
    }

    @Override // Ve.k
    public final void b(Ve.InterfaceC2602e r3) {
            r2 = this;
            Ve.E r0 = Ve.m.f24188a
            Ve.v r1 = new Ve.v
            r1.<init>(r0, r3)
            Ve.C r3 = r2.f24180b
            r3.a(r1)
            r2.w()
            return
    }

    @Override // Ve.k
    public final void c(java.util.concurrent.Executor r2, Ve.InterfaceC2602e r3) {
            r1 = this;
            Ve.v r0 = new Ve.v
            r0.<init>(r2, r3)
            Ve.C r2 = r1.f24180b
            r2.a(r0)
            r1.w()
            return
    }

    @Override // Ve.k
    public final Ve.F d(Ve.InterfaceC2603f r2) {
            r1 = this;
            Ve.E r0 = Ve.m.f24188a
            r1.e(r0, r2)
            return r1
    }

    @Override // Ve.k
    public final Ve.F e(java.util.concurrent.Executor r2, Ve.InterfaceC2603f r3) {
            r1 = this;
            Ve.x r0 = new Ve.x
            r0.<init>(r2, r3)
            Ve.C r2 = r1.f24180b
            r2.a(r0)
            r1.w()
            return r1
    }

    @Override // Ve.k
    public final Ve.F f(Ve.g r2) {
            r1 = this;
            Ve.E r0 = Ve.m.f24188a
            r1.g(r0, r2)
            return r1
    }

    @Override // Ve.k
    public final Ve.F g(java.util.concurrent.Executor r2, Ve.g r3) {
            r1 = this;
            Ve.z r0 = new Ve.z
            r0.<init>(r2, r3)
            Ve.C r2 = r1.f24180b
            r2.a(r0)
            r1.w()
            return r1
    }

    @Override // Ve.k
    public final <TContinuationResult> Ve.k<TContinuationResult> h(java.util.concurrent.Executor r3, Ve.InterfaceC2599b<TResult, TContinuationResult> r4) {
            r2 = this;
            Ve.F r0 = new Ve.F
            r0.<init>()
            Ve.q r1 = new Ve.q
            r1.<init>(r3, r4, r0)
            Ve.C r3 = r2.f24180b
            r3.a(r1)
            r2.w()
            return r0
    }

    @Override // Ve.k
    public final <TContinuationResult> Ve.k<TContinuationResult> i(java.util.concurrent.Executor r3, Ve.InterfaceC2599b<TResult, Ve.k<TContinuationResult>> r4) {
            r2 = this;
            Ve.F r0 = new Ve.F
            r0.<init>()
            Ve.s r1 = new Ve.s
            r1.<init>(r3, r4, r0)
            Ve.C r3 = r2.f24180b
            r3.a(r1)
            r2.w()
            return r0
    }

    @Override // Ve.k
    public final java.lang.Exception j() {
            r1 = this;
            java.lang.Object r0 = r1.f24179a
            monitor-enter(r0)
            java.lang.Exception r1 = r1.f24184f     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            throw r1
    }

    @Override // Ve.k
    public final TResult k() {
            r3 = this;
            java.lang.Object r0 = r3.f24179a
            monitor-enter(r0)
            boolean r1 = r3.f24181c     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = "Task is not yet complete"
            p283ne.C5538m.j(r2, r1)     // Catch: java.lang.Throwable -> L16
            boolean r1 = r3.f24182d     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L1e
            java.lang.Exception r1 = r3.f24184f     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L18
            java.lang.Object r3 = r3.f24183e     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return r3
        L16:
            r3 = move-exception
            goto L26
        L18:
            Ve.i r3 = new Ve.i     // Catch: java.lang.Throwable -> L16
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L16
            throw r3     // Catch: java.lang.Throwable -> L16
        L1e:
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = "Task is already canceled."
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L16
            throw r3     // Catch: java.lang.Throwable -> L16
        L26:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r3
    }

    @Override // Ve.k
    public final java.lang.Object l() throws java.lang.Throwable {
            r4 = this;
            java.lang.Class<java.io.IOException> r0 = java.io.IOException.class
            java.lang.Object r1 = r4.f24179a
            monitor-enter(r1)
            boolean r2 = r4.f24181c     // Catch: java.lang.Throwable -> L20
            java.lang.String r3 = "Task is not yet complete"
            p283ne.C5538m.j(r3, r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = r4.f24182d     // Catch: java.lang.Throwable -> L20
            if (r2 != 0) goto L31
            java.lang.Exception r2 = r4.f24184f     // Catch: java.lang.Throwable -> L20
            boolean r2 = r0.isInstance(r2)     // Catch: java.lang.Throwable -> L20
            if (r2 != 0) goto L28
            java.lang.Exception r0 = r4.f24184f     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L22
            java.lang.Object r4 = r4.f24183e     // Catch: java.lang.Throwable -> L20
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            return r4
        L20:
            r4 = move-exception
            goto L39
        L22:
            Ve.i r4 = new Ve.i     // Catch: java.lang.Throwable -> L20
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L20
            throw r4     // Catch: java.lang.Throwable -> L20
        L28:
            java.lang.Exception r4 = r4.f24184f     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r0.cast(r4)     // Catch: java.lang.Throwable -> L20
            java.lang.Throwable r4 = (java.lang.Throwable) r4     // Catch: java.lang.Throwable -> L20
            throw r4     // Catch: java.lang.Throwable -> L20
        L31:
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L20
            java.lang.String r0 = "Task is already canceled."
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L20
            throw r4     // Catch: java.lang.Throwable -> L20
        L39:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r4
    }

    @Override // Ve.k
    public final boolean m() {
            r0 = this;
            boolean r0 = r0.f24182d
            return r0
    }

    @Override // Ve.k
    public final boolean n() {
            r1 = this;
            java.lang.Object r0 = r1.f24179a
            monitor-enter(r0)
            boolean r1 = r1.f24181c     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            throw r1
    }

    @Override // Ve.k
    public final boolean o() {
            r3 = this;
            java.lang.Object r0 = r3.f24179a
            monitor-enter(r0)
            boolean r1 = r3.f24181c     // Catch: java.lang.Throwable -> L12
            r2 = 0
            if (r1 == 0) goto L14
            boolean r1 = r3.f24182d     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L14
            java.lang.Exception r3 = r3.f24184f     // Catch: java.lang.Throwable -> L12
            if (r3 != 0) goto L14
            r2 = 1
            goto L14
        L12:
            r3 = move-exception
            goto L16
        L14:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return r2
        L16:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r3
    }

    @Override // Ve.k
    public final <TContinuationResult> Ve.k<TContinuationResult> p(Ve.j<TResult, TContinuationResult> r4) {
            r3 = this;
            Ve.E r0 = Ve.m.f24188a
            Ve.F r1 = new Ve.F
            r1.<init>()
            Ve.A r2 = new Ve.A
            r2.<init>(r0, r4, r1)
            Ve.C r4 = r3.f24180b
            r4.a(r2)
            r3.w()
            return r1
    }

    @Override // Ve.k
    public final <TContinuationResult> Ve.k<TContinuationResult> q(java.util.concurrent.Executor r3, Ve.j<TResult, TContinuationResult> r4) {
            r2 = this;
            Ve.F r0 = new Ve.F
            r0.<init>()
            Ve.A r1 = new Ve.A
            r1.<init>(r3, r4, r0)
            Ve.C r3 = r2.f24180b
            r3.a(r1)
            r2.w()
            return r0
    }

    public final void r(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f24179a
            monitor-enter(r0)
            r2.v()     // Catch: java.lang.Throwable -> L12
            r1 = 1
            r2.f24181c = r1     // Catch: java.lang.Throwable -> L12
            r2.f24183e = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            Ve.C r3 = r2.f24180b
            r3.b(r2)
            return
        L12:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r2
    }

    public final boolean s(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f24179a
            monitor-enter(r0)
            boolean r1 = r2.f24181c     // Catch: java.lang.Throwable -> La
            if (r1 == 0) goto Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            r2 = 0
            return r2
        La:
            r2 = move-exception
            goto L18
        Lc:
            r1 = 1
            r2.f24181c = r1     // Catch: java.lang.Throwable -> La
            r2.f24183e = r3     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            Ve.C r3 = r2.f24180b
            r3.b(r2)
            return r1
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            throw r2
    }

    public final void t(java.lang.Exception r3) {
            r2 = this;
            java.lang.String r0 = "Exception must not be null"
            p283ne.C5538m.i(r3, r0)
            java.lang.Object r0 = r2.f24179a
            monitor-enter(r0)
            r2.v()     // Catch: java.lang.Throwable -> L17
            r1 = 1
            r2.f24181c = r1     // Catch: java.lang.Throwable -> L17
            r2.f24184f = r3     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            Ve.C r3 = r2.f24180b
            r3.b(r2)
            return
        L17:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r2
    }

    public final void u() {
            r2 = this;
            java.lang.Object r0 = r2.f24179a
            monitor-enter(r0)
            boolean r1 = r2.f24181c     // Catch: java.lang.Throwable -> L9
            if (r1 == 0) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r2 = move-exception
            goto L17
        Lb:
            r1 = 1
            r2.f24181c = r1     // Catch: java.lang.Throwable -> L9
            r2.f24182d = r1     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            Ve.C r0 = r2.f24180b
            r0.b(r2)
            return
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    public final void v() {
            r3 = this;
            boolean r0 = r3.f24181c
            if (r0 == 0) goto L47
            int r0 = Ve.C2600c.f24186a
            boolean r0 = r3.n()
            if (r0 == 0) goto L3f
            java.lang.Exception r0 = r3.j()
            if (r0 != 0) goto L31
            boolean r1 = r3.o()
            if (r1 != 0) goto L22
            boolean r3 = r3.f24182d
            if (r3 == 0) goto L1f
            java.lang.String r3 = "cancellation"
            goto L33
        L1f:
            java.lang.String r3 = "unknown issue"
            goto L33
        L22:
            java.lang.Object r3 = r3.k()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r1 = "result "
            java.lang.String r3 = r1.concat(r3)
            goto L33
        L31:
            java.lang.String r3 = "failure"
        L33:
            Ve.c r1 = new Ve.c
            java.lang.String r2 = "Complete with: "
            java.lang.String r3 = r2.concat(r3)
            r1.<init>(r3, r0)
            goto L46
        L3f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r3 = "DuplicateTaskCompletionException can only be created from completed Task."
            r1.<init>(r3)
        L46:
            throw r1
        L47:
            return
    }

    public final void w() {
            r2 = this;
            java.lang.Object r0 = r2.f24179a
            monitor-enter(r0)
            boolean r1 = r2.f24181c     // Catch: java.lang.Throwable -> L9
            if (r1 != 0) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r2 = move-exception
            goto L12
        Lb:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            Ve.C r0 = r2.f24180b
            r0.b(r2)
            return
        L12:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r2
    }
}
