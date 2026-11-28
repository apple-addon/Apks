package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U0<T> extends Uj.u<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.ThreadLocal<kotlin.Pair<p108ei.e, java.lang.Object>> f13589e;
    private volatile boolean threadLocalIsSet;

    public U0(kotlin.coroutines.Continuation r3, p108ei.e r4) {
            r2 = this;
            Nj.V0 r0 = Nj.V0.f13591a
            ei.e$a r1 = r4.get(r0)
            if (r1 != 0) goto Ld
            ei.e r0 = r4.plus(r0)
            goto Le
        Ld:
            r0 = r4
        Le:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f13589e = r0
            ei.e r3 = r3.getContext()
            ei.d$a r0 = ei.d.a.f57340a
            ei.e$a r3 = r3.get(r0)
            boolean r3 = r3 instanceof Nj.C
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Object r3 = Uj.C.c(r4, r3)
            Uj.C.a(r4, r3)
            r2.F0(r4, r3)
        L31:
            return
    }

    @Override // Uj.u
    public final void C0() {
            r0 = this;
            r0.E0()
            return
    }

    public final boolean D0() {
            r2 = this;
            boolean r0 = r2.threadLocalIsSet
            r1 = 1
            if (r0 == 0) goto Lf
            java.lang.ThreadLocal<kotlin.Pair<ei.e, java.lang.Object>> r0 = r2.f13589e
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto Lf
            r0 = r1
            goto L10
        Lf:
            r0 = 0
        L10:
            java.lang.ThreadLocal<kotlin.Pair<ei.e, java.lang.Object>> r2 = r2.f13589e
            r2.remove()
            r2 = r0 ^ 1
            return r2
    }

    public final void E0() {
            r2 = this;
            boolean r0 = r2.threadLocalIsSet
            if (r0 == 0) goto L20
            java.lang.ThreadLocal<kotlin.Pair<ei.e, java.lang.Object>> r0 = r2.f13589e
            java.lang.Object r0 = r0.get()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L1b
            java.lang.Object r1 = r0.component1()
            ei.e r1 = (p108ei.e) r1
            java.lang.Object r0 = r0.component2()
            Uj.C.a(r1, r0)
        L1b:
            java.lang.ThreadLocal<kotlin.Pair<ei.e, java.lang.Object>> r2 = r2.f13589e
            r2.remove()
        L20:
            return
    }

    public final void F0(p108ei.e r2, java.lang.Object r3) {
            r1 = this;
            r0 = 1
            r1.threadLocalIsSet = r0
            java.lang.ThreadLocal<kotlin.Pair<ei.e, java.lang.Object>> r1 = r1.f13589e
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r2, r3)
            r1.set(r0)
            return
    }

    @Override // Uj.u, Nj.C1733x0
    public final void M(java.lang.Object r5) {
            r4 = this;
            r4.E0()
            java.lang.Object r5 = Eg.b.f(r5)
            kotlin.coroutines.Continuation<T> r4 = r4.f22960d
            ei.e r0 = r4.getContext()
            r1 = 0
            java.lang.Object r2 = Uj.C.c(r0, r1)
            Uj.y r3 = Uj.C.f22905a
            if (r2 == r3) goto L1a
            Nj.U0 r1 = Nj.A.c(r4, r0, r2)
        L1a:
            r4.resumeWith(r5)     // Catch: java.lang.Throwable -> L2d
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L29
            boolean r4 = r1.D0()
            if (r4 == 0) goto L28
            goto L29
        L28:
            return
        L29:
            Uj.C.a(r0, r2)
            return
        L2d:
            r4 = move-exception
            if (r1 == 0) goto L36
            boolean r5 = r1.D0()
            if (r5 == 0) goto L39
        L36:
            Uj.C.a(r0, r2)
        L39:
            throw r4
    }
}
