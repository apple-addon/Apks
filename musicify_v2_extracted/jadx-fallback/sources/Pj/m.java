package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<E> extends Uj.v<Pj.m<E>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pj.c<E> f15548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceArray f15549f;

    public m(long r1, Pj.m<E> r3, Pj.c<E> r4, int r5) {
            r0 = this;
            r0.<init>(r1, r3, r5)
            r0.f15548e = r4
            java.util.concurrent.atomic.AtomicReferenceArray r1 = new java.util.concurrent.atomic.AtomicReferenceArray
            int r2 = Pj.g.f15524b
            int r2 = r2 * 2
            r1.<init>(r2)
            r0.f15549f = r1
            return
    }

    @Override // Uj.v
    public final int g() {
            r0 = this;
            int r0 = Pj.g.f15524b
            return r0
    }

    @Override // Uj.v
    public final void h(int r5, p108ei.e r6) {
            r4 = this;
            int r6 = Pj.g.f15524b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            java.util.concurrent.atomic.AtomicReferenceArray r6 = r4.f15549f
            int r1 = r5 * 2
            r6.get(r1)
        L11:
            java.lang.Object r6 = r4.l(r5)
            boolean r1 = r6 instanceof Nj.W0
            Pj.c<E> r2 = r4.f15548e
            r3 = 0
            if (r1 != 0) goto L62
            boolean r1 = r6 instanceof Pj.x
            if (r1 == 0) goto L21
            goto L62
        L21:
            Uj.y r1 = Pj.g.f15532j
            if (r6 == r1) goto L59
            Uj.y r1 = Pj.g.f15533k
            if (r6 != r1) goto L2a
            goto L59
        L2a:
            Uj.y r1 = Pj.g.f15529g
            if (r6 == r1) goto L11
            Uj.y r1 = Pj.g.f15528f
            if (r6 != r1) goto L33
            goto L11
        L33:
            Uj.y r4 = Pj.g.f15531i
            if (r6 == r4) goto L7c
            Uj.y r4 = Pj.g.f15526d
            if (r6 != r4) goto L3c
            goto L7c
        L3c:
            Uj.y r4 = Pj.g.l
            if (r6 != r4) goto L41
            goto L7c
        L41:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r5.<init>(r0)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L59:
            r4.n(r5, r3)
            if (r0 == 0) goto L7c
            kotlin.jvm.internal.l.d(r2)
            return
        L62:
            if (r0 == 0) goto L67
            Uj.y r1 = Pj.g.f15532j
            goto L69
        L67:
            Uj.y r1 = Pj.g.f15533k
        L69:
            boolean r6 = r4.k(r6, r5, r1)
            if (r6 == 0) goto L11
            r4.n(r5, r3)
            r6 = r0 ^ 1
            r4.m(r5, r6)
            if (r0 == 0) goto L7c
            kotlin.jvm.internal.l.d(r2)
        L7c:
            return
    }

    public final boolean k(java.lang.Object r3, int r4, java.lang.Object r5) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r2.f15549f
            int r4 = r4 * 2
            r0 = 1
            int r4 = r4 + r0
        L6:
            boolean r1 = r2.compareAndSet(r4, r3, r5)
            if (r1 == 0) goto Ld
            return r0
        Ld:
            java.lang.Object r1 = r2.get(r4)
            if (r1 == r3) goto L6
            r2 = 0
            return r2
    }

    public final java.lang.Object l(int r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r0.f15549f
            int r1 = r1 * 2
            int r1 = r1 + 1
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    public final void m(int r5, boolean r6) {
            r4 = this;
            if (r6 == 0) goto L12
            Pj.c<E> r6 = r4.f15548e
            kotlin.jvm.internal.l.d(r6)
            int r0 = Pj.g.f15524b
            long r0 = (long) r0
            long r2 = r4.f22962c
            long r2 = r2 * r0
            long r0 = (long) r5
            long r2 = r2 + r0
            r6.O(r2)
        L12:
            r4.i()
            return
    }

    public final void n(int r1, java.lang.Object r2) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r0.f15549f
            int r1 = r1 * 2
            r0.set(r1, r2)
            return
    }

    public final void o(int r1, Uj.y r2) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r0.f15549f
            int r1 = r1 * 2
            int r1 = r1 + 1
            r0.set(r1, r2)
            return
    }
}
