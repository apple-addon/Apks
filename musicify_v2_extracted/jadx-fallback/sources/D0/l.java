package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l<E> extends D0.c<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D0.l f2486b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object[] f2487a;

    static {
            D0.l r0 = new D0.l
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.<init>(r1)
            D0.l.f2486b = r0
            return
    }

    public l(java.lang.Object[] r1) {
            r0 = this;
            r0.<init>()
            r0.f2487a = r1
            return
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            java.lang.Object[] r0 = r0.f2487a
            int r0 = r0.length
            return r0
    }

    @Override // D0.c
    public final D0.c e(int r6, E r7) {
            r5 = this;
            java.lang.Object[] r0 = r5.f2487a
            int r1 = r0.length
            p423ue.a.e(r6, r1)
            int r1 = r0.length
            if (r6 != r1) goto Le
            D0.c r5 = r5.f(r7)
            return r5
        Le:
            int r5 = r0.length
            r1 = 32
            r2 = 0
            if (r5 >= r1) goto L2b
            int r5 = r0.length
            int r5 = r5 + 1
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r1 = 6
            p242la.C5335f0.l(r2, r6, r1, r0, r5)
            int r1 = r6 + 1
            int r2 = r0.length
            p242la.C5335f0.g(r1, r6, r2, r0, r5)
            r5[r6] = r7
            D0.l r6 = new D0.l
            r6.<init>(r5)
            return r6
        L2b:
            int r5 = r0.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r0, r5)
            java.lang.String r3 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r5, r3)
            int r3 = r6 + 1
            int r4 = r0.length
            int r4 = r4 + (-1)
            p242la.C5335f0.g(r3, r6, r4, r0, r5)
            r5[r6] = r7
            r6 = 31
            r6 = r0[r6]
            java.lang.Object[] r7 = new java.lang.Object[r1]
            r7[r2] = r6
            D0.f r6 = new D0.f
            int r0 = r0.length
            int r0 = r0 + 1
            r6.<init>(r5, r7, r0, r2)
            return r6
    }

    @Override // D0.c
    public final D0.c f(E r4) {
            r3 = this;
            java.lang.Object[] r3 = r3.f2487a
            int r0 = r3.length
            r1 = 32
            if (r0 >= r1) goto L1c
            int r0 = r3.length
            int r0 = r0 + 1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            int r3 = r3.length
            r0[r3] = r4
            D0.l r3 = new D0.l
            r3.<init>(r0)
            return r3
        L1c:
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r1 = 0
            r0[r1] = r4
            D0.f r4 = new D0.f
            int r2 = r3.length
            int r2 = r2 + 1
            r4.<init>(r3, r0, r2, r1)
            return r4
    }

    @Override // D0.c
    public final D0.c g(java.util.Collection<? extends E> r4) {
            r3 = this;
            java.lang.Object[] r0 = r3.f2487a
            int r1 = r0.length
            int r2 = r4.size()
            int r2 = r2 + r1
            r1 = 32
            if (r2 > r1) goto L36
            int r3 = r0.length
            int r1 = r4.size()
            int r1 = r1 + r3
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            int r0 = r0.length
            java.util.Iterator r4 = r4.iterator()
        L20:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r4.next()
            int r2 = r0 + 1
            r3[r0] = r1
            r0 = r2
            goto L20
        L30:
            D0.l r4 = new D0.l
            r4.<init>(r3)
            return r4
        L36:
            D0.h r3 = r3.q()
            r3.addAll(r4)
            D0.c r3 = r3.f()
            return r3
    }

    @Override // java.util.List
    public final E get(int r2) {
            r1 = this;
            int r0 = r1.d()
            p423ue.a.c(r2, r0)
            java.lang.Object[] r1 = r1.f2487a
            r1 = r1[r2]
            return r1
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int indexOf(java.lang.Object r1) {
            r0 = this;
            java.lang.Object[] r0 = r0.f2487a
            int r0 = p042bi.n.Y(r0, r1)
            return r0
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int lastIndexOf(java.lang.Object r5) {
            r4 = this;
            java.lang.String r0 = "<this>"
            java.lang.Object[] r4 = r4.f2487a
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = -1
            if (r5 != 0) goto L1a
            int r5 = r4.length
            int r5 = r5 + r0
            if (r5 < 0) goto L2e
        Le:
            int r1 = r5 + (-1)
            r2 = r4[r5]
            if (r2 != 0) goto L15
            return r5
        L15:
            if (r1 >= 0) goto L18
            goto L2e
        L18:
            r5 = r1
            goto Le
        L1a:
            int r1 = r4.length
            int r1 = r1 + r0
            if (r1 < 0) goto L2e
        L1e:
            int r2 = r1 + (-1)
            r3 = r4[r1]
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L29
            return r1
        L29:
            if (r2 >= 0) goto L2c
            goto L2e
        L2c:
            r1 = r2
            goto L1e
        L2e:
            return r0
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final java.util.ListIterator<E> listIterator(int r3) {
            r2 = this;
            java.lang.Object[] r2 = r2.f2487a
            int r0 = r2.length
            p423ue.a.e(r3, r0)
            D0.d r0 = new D0.d
            int r1 = r2.length
            r0.<init>(r2, r3, r1)
            return r0
    }

    @Override // D0.c
    public final D0.h q() {
            r4 = this;
            D0.h r0 = new D0.h
            java.lang.Object[] r1 = r4.f2487a
            r2 = 0
            r3 = 0
            r0.<init>(r4, r3, r1, r2)
            return r0
    }

    @Override // D0.c
    public final D0.c s(D0.b r10) {
            r9 = this;
            java.lang.Object[] r0 = r9.f2487a
            int r1 = r0.length
            int r2 = r0.length
            r3 = 0
            r6 = r0
            r4 = r3
            r5 = r4
        L8:
            if (r4 >= r2) goto L31
            r7 = r0[r4]
            java.lang.Object r8 = r10.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L27
            if (r5 != 0) goto L2e
            int r1 = r0.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r6, r1)
            r5 = 1
            r1 = r4
            goto L2e
        L27:
            if (r5 == 0) goto L2e
            int r8 = r1 + 1
            r6[r1] = r7
            r1 = r8
        L2e:
            int r4 = r4 + 1
            goto L8
        L31:
            int r10 = r0.length
            if (r1 != r10) goto L35
            return r9
        L35:
            if (r1 != 0) goto L3a
            D0.l r9 = D0.l.f2486b
            return r9
        L3a:
            D0.l r9 = new D0.l
            java.lang.Object[] r10 = p242la.C5335f0.n(r6, r3, r1)
            r9.<init>(r10)
            return r9
    }

    @Override // D0.c
    public final D0.c u(int r4) {
            r3 = this;
            java.lang.Object[] r3 = r3.f2487a
            int r0 = r3.length
            p423ue.a.c(r4, r0)
            int r0 = r3.length
            r1 = 1
            if (r0 != r1) goto Ld
            D0.l r3 = D0.l.f2486b
            return r3
        Ld:
            int r0 = r3.length
            int r0 = r0 - r1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            int r1 = r4 + 1
            int r2 = r3.length
            p242la.C5335f0.g(r4, r1, r2, r3, r0)
            D0.l r3 = new D0.l
            r3.<init>(r0)
            return r3
    }

    @Override // D0.c
    public final D0.c y(int r2, E r3) {
            r1 = this;
            java.lang.Object[] r1 = r1.f2487a
            int r0 = r1.length
            p423ue.a.c(r2, r0)
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            r1[r2] = r3
            D0.l r2 = new D0.l
            r2.<init>(r1)
            return r2
    }
}
