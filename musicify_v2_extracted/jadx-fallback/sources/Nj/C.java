package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C extends p108ei.a implements p108ei.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Nj.C.a f13559a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.b<p108ei.d, Nj.C> {
    }

    static {
            Nj.C$a r0 = new Nj.C$a
            ei.d$a r1 = ei.d.a.f57340a
            Nj.B r2 = new Nj.B
            r3 = 0
            r2.<init>(r3)
            r0.<init>(r1, r2)
            Nj.C.f13559a = r0
            return
    }

    public C() {
            r1 = this;
            ei.d$a r0 = ei.d.a.f57340a
            r1.<init>(r0)
            return
    }

    @Override // p108ei.d
    public final void b(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>"
            kotlin.jvm.internal.l.e(r3, r2)
            Uj.g r3 = (Uj.C2508g) r3
        L7:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Uj.C2508g.f22926h
            java.lang.Object r0 = r2.get(r3)
            Uj.y r1 = Uj.C2509h.f22932b
            if (r0 == r1) goto L7
            java.lang.Object r2 = r2.get(r3)
            boolean r3 = r2 instanceof Nj.C1709l
            if (r3 == 0) goto L1c
            Nj.l r2 = (Nj.C1709l) r2
            goto L1d
        L1c:
            r2 = 0
        L1d:
            if (r2 == 0) goto L22
            r2.n()
        L22:
            return
    }

    public abstract void c0(p108ei.e r1, java.lang.Runnable r2);

    @Override // p108ei.a, p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r3) {
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r1 = r3 instanceof p108ei.b
            if (r1 == 0) goto L23
            ei.b r3 = (p108ei.b) r3
            ei.e$b r1 = r2.getKey()
            kotlin.jvm.internal.l.g(r1, r0)
            if (r1 == r3) goto L18
            ei.e$b<?> r0 = r3.f57336b
            if (r0 != r1) goto L28
        L18:
            oi.l<ei.e$a, E extends B> r3 = r3.f57335a
            java.lang.Object r2 = r3.invoke(r2)
            ei.e$a r2 = (ei.e.a) r2
            if (r2 == 0) goto L28
            return r2
        L23:
            ei.d$a r0 = ei.d.a.f57340a
            if (r0 != r3) goto L28
            return r2
        L28:
            r2 = 0
            return r2
    }

    public void l0(p108ei.e r1, java.lang.Runnable r2) {
            r0 = this;
            Uj.C2509h.b(r0, r1, r2)
            return
    }

    @Override // p108ei.a, p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r4) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r1 = r4 instanceof p108ei.b
            ei.f r2 = p108ei.f.f57341a
            if (r1 == 0) goto L27
            ei.b r4 = (p108ei.b) r4
            ei.e$b r1 = r3.getKey()
            kotlin.jvm.internal.l.g(r1, r0)
            if (r1 == r4) goto L1c
            ei.e$b<?> r0 = r4.f57336b
            if (r0 != r1) goto L1b
            goto L1c
        L1b:
            return r3
        L1c:
            oi.l<ei.e$a, E extends B> r4 = r4.f57335a
            java.lang.Object r4 = r4.invoke(r3)
            ei.e$a r4 = (ei.e.a) r4
            if (r4 == 0) goto L2c
            goto L2b
        L27:
            ei.d$a r0 = ei.d.a.f57340a
            if (r0 != r4) goto L2c
        L2b:
            return r2
        L2c:
            return r3
    }

    public boolean o0(p108ei.e r1) {
            r0 = this;
            boolean r0 = r0 instanceof Nj.T0
            r0 = r0 ^ 1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            java.lang.String r2 = Nj.K.e(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public Nj.C v0(int r2, java.lang.String r3) {
            r1 = this;
            G.b.f(r2)
            Uj.j r0 = new Uj.j
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p108ei.d
    public final Uj.C2508g x(p150gi.c r2) {
            r1 = this;
            Uj.g r0 = new Uj.g
            r0.<init>(r1, r2)
            return r0
    }
}
