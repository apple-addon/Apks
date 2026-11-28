package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class P<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object[] f3526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3527b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<E, java.lang.CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F.P<E> f3528a;

        public a(F.P<E> r1) {
                r0 = this;
                r0.f3528a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.CharSequence invoke(java.lang.Object r1) {
                r0 = this;
                F.P<E> r0 = r0.f3528a
                if (r1 != r0) goto L7
                java.lang.String r0 = "(this)"
                return r0
            L7:
                java.lang.String r0 = java.lang.String.valueOf(r1)
                return r0
        }
    }

    public final E a() {
            r1 = this;
            boolean r0 = r1.d()
            if (r0 != 0) goto Lc
            java.lang.Object[] r1 = r1.f3526a
            r0 = 0
            r1 = r1[r0]
            return r1
        Lc:
            java.lang.String r1 = "ObjectList is empty."
            E.a.n(r1)
            r1 = 0
            throw r1
    }

    public final E b(int r2) {
            r1 = this;
            if (r2 < 0) goto Lb
            int r0 = r1.f3527b
            if (r2 >= r0) goto Lb
            java.lang.Object[] r1 = r1.f3526a
            r1 = r1[r2]
            return r1
        Lb:
            r1.f(r2)
            r1 = 0
            throw r1
    }

    public final int c(E r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L11
            java.lang.Object[] r4 = r3.f3526a
            int r3 = r3.f3527b
        L7:
            if (r0 >= r3) goto L23
            r1 = r4[r0]
            if (r1 != 0) goto Le
            return r0
        Le:
            int r0 = r0 + 1
            goto L7
        L11:
            java.lang.Object[] r1 = r3.f3526a
            int r3 = r3.f3527b
        L15:
            if (r0 >= r3) goto L23
            r2 = r1[r0]
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L20
            return r0
        L20:
            int r0 = r0 + 1
            goto L15
        L23:
            r3 = -1
            return r3
    }

    public final boolean d() {
            r0 = this;
            int r0 = r0.f3527b
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final boolean e() {
            r0 = this;
            int r0 = r0.f3527b
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r6 instanceof F.P
            r1 = 0
            if (r0 == 0) goto L2e
            F.P r6 = (F.P) r6
            int r0 = r6.f3527b
            int r2 = r5.f3527b
            if (r0 == r2) goto Le
            goto L2e
        Le:
            java.lang.Object[] r5 = r5.f3526a
            java.lang.Object[] r6 = r6.f3526a
            ui.f r0 = p425ui.j.n(r1, r2)
            int r2 = r0.f76976a
            int r0 = r0.f76977b
            if (r2 > r0) goto L2c
        L1c:
            r3 = r5[r2]
            r4 = r6[r2]
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L27
            return r1
        L27:
            if (r2 == r0) goto L2c
            int r2 = r2 + 1
            goto L1c
        L2c:
            r5 = 1
            return r5
        L2e:
            return r1
    }

    public final void f(int r3) {
            r2 = this;
            java.lang.String r0 = "Index "
            java.lang.String r1 = " must be in 0.."
            java.lang.StringBuilder r3 = J3.C1334e.c(r3, r0, r1)
            int r2 = r2.f3527b
            int r2 = r2 + (-1)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            E.a.m(r2)
            r2 = 0
            throw r2
    }

    public final int hashCode() {
            r5 = this;
            java.lang.Object[] r0 = r5.f3526a
            int r5 = r5.f3527b
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            if (r2 >= r5) goto L19
            r4 = r0[r2]
            if (r4 == 0) goto L12
            int r4 = r4.hashCode()
            goto L13
        L12:
            r4 = r1
        L13:
            int r4 = r4 * 31
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L7
        L19:
            return r3
    }

    public final java.lang.String toString() {
            r6 = this;
            F.P$a r0 = new F.P$a
            r0.<init>(r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "["
            r1.<init>(r2)
            java.lang.Object[] r2 = r6.f3526a
            int r6 = r6.f3527b
            r3 = 0
        L11:
            if (r3 >= r6) goto L31
            r4 = r2[r3]
            r5 = -1
            if (r3 != r5) goto L1e
            java.lang.String r6 = "..."
            r1.append(r6)
            goto L36
        L1e:
            if (r3 == 0) goto L25
            java.lang.String r5 = ", "
            r1.append(r5)
        L25:
            java.lang.Object r4 = r0.invoke(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r1.append(r4)
            int r3 = r3 + 1
            goto L11
        L31:
            java.lang.String r6 = "]"
            r1.append(r6)
        L36:
            java.lang.String r6 = r1.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            return r6
    }
}
