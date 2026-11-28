package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class d implements java.lang.Iterable<java.lang.Integer>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76978c;

    public d(int r2, int r3, int r4) {
            r1 = this;
            r1.<init>()
            if (r4 == 0) goto L1c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 == r0) goto L14
            r1.f76976a = r2
            int r2 = P0.o.k(r2, r3, r4)
            r1.f76977b = r2
            r1.f76978c = r4
            return
        L14:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Step must be greater than Int.MIN_VALUE to avoid overflow on negation."
            r1.<init>(r2)
            throw r1
        L1c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Step must be non-zero."
            r1.<init>(r2)
            throw r1
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p425ui.d
            if (r0 == 0) goto L29
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L13
            r0 = r3
            ui.d r0 = (p425ui.d) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L27
        L13:
            ui.d r3 = (p425ui.d) r3
            int r0 = r3.f76976a
            int r1 = r2.f76976a
            if (r1 != r0) goto L29
            int r0 = r2.f76977b
            int r1 = r3.f76977b
            if (r0 != r1) goto L29
            int r2 = r2.f76978c
            int r3 = r3.f76978c
            if (r2 != r3) goto L29
        L27:
            r2 = 1
            return r2
        L29:
            r2 = 0
            return r2
    }

    public int hashCode() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L8
            r2 = -1
            return r2
        L8:
            int r0 = r2.f76976a
            int r0 = r0 * 31
            int r1 = r2.f76977b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r2 = r2.f76978c
            int r0 = r0 + r2
            return r0
    }

    public boolean isEmpty() {
            r4 = this;
            int r0 = r4.f76978c
            r1 = 0
            r2 = 1
            int r3 = r4.f76977b
            int r4 = r4.f76976a
            if (r0 <= 0) goto Le
            if (r4 <= r3) goto Ld
            return r2
        Ld:
            return r1
        Le:
            if (r4 >= r3) goto L11
            return r2
        L11:
            return r1
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.lang.Integer> iterator() {
            r3 = this;
            ui.e r0 = new ui.e
            int r1 = r3.f76976a
            int r2 = r3.f76977b
            int r3 = r3.f76978c
            r0.<init>(r1, r2, r3)
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = " step "
            int r1 = r4.f76977b
            int r2 = r4.f76976a
            int r4 = r4.f76978c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            if (r4 <= 0) goto L25
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = ".."
            r3.append(r2)
            r3.append(r1)
            r3.append(r0)
        L1d:
            r3.append(r4)
            java.lang.String r4 = r3.toString()
            return r4
        L25:
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " downTo "
            r3.append(r2)
            r3.append(r1)
            r3.append(r0)
            int r4 = -r4
            goto L1d
    }
}
