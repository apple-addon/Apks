package Nj;

/* JADX INFO: renamed from: Nj.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1715o extends Nj.AbstractC1731w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nj.C1709l<?> f13646e;

    public C1715o(Nj.C1709l<?> r1) {
            r0 = this;
            r0.<init>()
            r0.f13646e = r1
            return
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Nj.AbstractC1731w0
    public final void j(java.lang.Throwable r6) {
            r5 = this;
            Nj.x0 r6 = r5.h()
            Nj.l<?> r5 = r5.f13646e
            java.lang.Throwable r6 = r5.p(r6)
            boolean r0 = r5.x()
            if (r0 != 0) goto L11
            goto L42
        L11:
            kotlin.coroutines.Continuation<T> r0 = r5.f13640d
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>"
            kotlin.jvm.internal.l.e(r0, r1)
            Uj.g r0 = (Uj.C2508g) r0
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.C2508g.f22926h
            java.lang.Object r2 = r1.get(r0)
            Uj.y r3 = Uj.C2509h.f22932b
            boolean r4 = kotlin.jvm.internal.l.c(r2, r3)
            if (r4 == 0) goto L36
        L28:
            boolean r2 = r1.compareAndSet(r0, r3, r6)
            if (r2 == 0) goto L2f
            goto L4e
        L2f:
            java.lang.Object r2 = r1.get(r0)
            if (r2 == r3) goto L28
            goto L1a
        L36:
            boolean r3 = r2 instanceof java.lang.Throwable
            if (r3 == 0) goto L3b
            goto L4e
        L3b:
            r3 = 0
            boolean r3 = r1.compareAndSet(r0, r2, r3)
            if (r3 == 0) goto L4f
        L42:
            r5.q(r6)
            boolean r6 = r5.x()
            if (r6 != 0) goto L4e
            r5.n()
        L4e:
            return
        L4f:
            java.lang.Object r3 = r1.get(r0)
            if (r3 == r2) goto L3b
            goto L1a
    }
}
