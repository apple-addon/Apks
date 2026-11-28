package Qj;

/* JADX INFO: renamed from: Qj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1825c<T> extends Rj.g<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f16078f = null;
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pj.v<T> f16079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f16080e;

    static {
            java.lang.Class<Qj.c> r0 = Qj.C1825c.class
            java.lang.String r1 = "consumed$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            Qj.C1825c.f16078f = r0
            return
    }

    public /* synthetic */ C1825c(Pj.v r7, boolean r8) {
            r6 = this;
            ei.f r3 = p108ei.f.f57341a
            Pj.a r5 = Pj.a.SUSPEND
            r4 = -3
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public C1825c(Pj.v<? extends T> r1, boolean r2, p108ei.e r3, int r4, Pj.a r5) {
            r0 = this;
            r0.<init>(r3, r4, r5)
            r0.f16079d = r1
            r0.f16080e = r2
            return
    }

    @Override // Rj.g, Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            int r0 = r3.f18475b
            r1 = -3
            if (r0 != r1) goto L29
            boolean r0 = r3.f16080e
            if (r0 == 0) goto L1b
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Qj.C1825c.f16078f
            r2 = 1
            int r1 = r1.getAndSet(r3, r2)
            if (r1 == r2) goto L13
            goto L1b
        L13:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "ReceiveChannel.consumeAsFlow can be collected just once"
            r3.<init>(r4)
            throw r3
        L1b:
            Pj.v<T> r3 = r3.f16079d
            java.lang.Object r3 = Qj.C1836k.a(r4, r3, r0, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L26
            return r3
        L26:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L29:
            java.lang.Object r3 = super.collect(r4, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L32
            return r3
        L32:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // Rj.g
    public final java.lang.String e() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "channel="
            r0.<init>(r1)
            Pj.v<T> r2 = r2.f16079d
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Rj.g
    public final java.lang.Object f(Pj.t<? super T> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            Rj.y r0 = new Rj.y
            r0.<init>(r2)
            Pj.v<T> r2 = r1.f16079d
            boolean r1 = r1.f16080e
            java.lang.Object r1 = Qj.C1836k.a(r0, r2, r1, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L12
            return r1
        L12:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @Override // Rj.g
    public final Rj.g<T> g(p108ei.e r7, int r8, Pj.a r9) {
            r6 = this;
            Qj.c r0 = new Qj.c
            Pj.v<T> r1 = r6.f16079d
            boolean r2 = r6.f16080e
            r3 = r7
            r4 = r8
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // Rj.g
    public final Qj.InterfaceC1832g<T> i() {
            r2 = this;
            Qj.c r0 = new Qj.c
            Pj.v<T> r1 = r2.f16079d
            boolean r2 = r2.f16080e
            r0.<init>(r1, r2)
            return r0
    }

    @Override // Rj.g
    public final Pj.v<T> j(Nj.G r3) {
            r2 = this;
            boolean r0 = r2.f16080e
            if (r0 == 0) goto L16
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Qj.C1825c.f16078f
            r1 = 1
            int r0 = r0.getAndSet(r2, r1)
            if (r0 == r1) goto Le
            goto L16
        Le:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "ReceiveChannel.consumeAsFlow can be collected just once"
            r2.<init>(r3)
            throw r2
        L16:
            int r0 = r2.f18475b
            r1 = -3
            if (r0 != r1) goto L1e
            Pj.v<T> r2 = r2.f16079d
            return r2
        L1e:
            Pj.v r2 = super.j(r3)
            return r2
    }
}
