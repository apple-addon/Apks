package Uj;

/* JADX INFO: renamed from: Uj.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2508g<T> extends Nj.W<T> implements p150gi.d, kotlin.coroutines.Continuation<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f22926h = null;
    private volatile /* synthetic */ java.lang.Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.C f22927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p150gi.c f22928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Object f22929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Object f22930g;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "_reusableCancellableContinuation$volatile"
            java.lang.Class<Uj.g> r2 = Uj.C2508g.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            Uj.C2508g.f22926h = r0
            return
    }

    public C2508g(Nj.C r2, p150gi.c r3) {
            r1 = this;
            r0 = -1
            r1.<init>(r0)
            r1.f22927d = r2
            r1.f22928e = r3
            Uj.y r2 = Uj.C2509h.f22931a
            r1.f22929f = r2
            ei.e r2 = r3.getContext()
            java.lang.Object r2 = Uj.C.b(r2)
            r1.f22930g = r2
            return
    }

    @Override // Nj.W
    public final kotlin.coroutines.Continuation<T> b() {
            r0 = this;
            return r0
    }

    @Override // p150gi.d
    public final p150gi.d getCallerFrame() {
            r0 = this;
            gi.c r0 = r0.f22928e
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 0
            return r0
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            gi.c r0 = r0.f22928e
            ei.e r0 = r0.getContext()
            return r0
    }

    @Override // Nj.W
    public final java.lang.Object j() {
            r2 = this;
            java.lang.Object r0 = r2.f22929f
            Uj.y r1 = Uj.C2509h.f22931a
            r2.f22929f = r1
            return r0
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r9) {
            r8 = this;
            java.lang.Throwable r0 = p020ai.q.a(r9)
            r1 = 0
            if (r0 != 0) goto L9
            r2 = r9
            goto Le
        L9:
            Nj.u r2 = new Nj.u
            r2.<init>(r0, r1)
        Le:
            gi.c r0 = r8.f22928e
            ei.e r3 = r0.getContext()
            Nj.C r4 = r8.f22927d
            boolean r3 = Uj.C2509h.c(r4, r3)
            if (r3 == 0) goto L28
            r8.f22929f = r2
            r8.f13592c = r1
            ei.e r9 = r0.getContext()
            Uj.C2509h.b(r4, r9, r8)
            return
        L28:
            Nj.e0 r3 = Nj.N0.a()
            long r4 = r3.f13617b
            r6 = 4294967296(0x100000000, double:2.121995791E-314)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L3f
            r8.f22929f = r2
            r8.f13592c = r1
            r3.A0(r8)
            return
        L3f:
            r1 = 1
            r3.D0(r1)
            ei.e r2 = r0.getContext()     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r4 = r8.f22930g     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r4 = Uj.C.c(r2, r4)     // Catch: java.lang.Throwable -> L5f
            r0.resumeWith(r9)     // Catch: java.lang.Throwable -> L61
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L61
            Uj.C.a(r2, r4)     // Catch: java.lang.Throwable -> L5f
        L55:
            boolean r9 = r3.M0()     // Catch: java.lang.Throwable -> L5f
            if (r9 != 0) goto L55
        L5b:
            r3.z0(r1)
            goto L6a
        L5f:
            r9 = move-exception
            goto L66
        L61:
            r9 = move-exception
            Uj.C.a(r2, r4)     // Catch: java.lang.Throwable -> L5f
            throw r9     // Catch: java.lang.Throwable -> L5f
        L66:
            r8.i(r9)     // Catch: java.lang.Throwable -> L6b
            goto L5b
        L6a:
            return
        L6b:
            r8 = move-exception
            r3.z0(r1)
            throw r8
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DispatchedContinuation["
            r0.<init>(r1)
            Nj.C r1 = r2.f22927d
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            gi.c r2 = r2.f22928e
            java.lang.String r2 = Nj.K.l(r2)
            r0.append(r2)
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
