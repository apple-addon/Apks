package F;

/* JADX INFO: renamed from: F.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1101i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3637b;

    public static int a(F.A r4, int r5) {
            int r0 = r4.f3637b
            r4.getClass()
            if (r0 <= 0) goto L27
            int r1 = r4.f3637b
            if (r0 > r1) goto L27
            int r0 = r0 + (-1)
            r1 = 0
        Le:
            if (r1 > r0) goto L23
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            int[] r3 = r4.f3636a
            r3 = r3[r2]
            if (r3 >= r5) goto L1d
            int r1 = r2 + 1
            goto Le
        L1d:
            if (r3 <= r5) goto L22
            int r0 = r2 + (-1)
            goto Le
        L22:
            return r2
        L23:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
        L27:
            java.lang.String r4 = ""
            E.a.m(r4)
            r4 = 0
            throw r4
    }

    public final int b(int r2) {
            r1 = this;
            if (r2 < 0) goto Lb
            int r0 = r1.f3637b
            if (r2 >= r0) goto Lb
            int[] r1 = r1.f3636a
            r1 = r1[r2]
            return r1
        Lb:
            java.lang.String r1 = "Index must be between 0 and size"
            E.a.m(r1)
            r1 = 0
            throw r1
    }

    public final int c() {
            r1 = this;
            int r0 = r1.f3637b
            if (r0 == 0) goto Lb
            int[] r1 = r1.f3636a
            int r0 = r0 + (-1)
            r1 = r1[r0]
            return r1
        Lb:
            java.lang.String r1 = "IntList is empty."
            E.a.n(r1)
            r1 = 0
            throw r1
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r6 instanceof F.AbstractC1101i
            r1 = 0
            if (r0 == 0) goto L2a
            F.i r6 = (F.AbstractC1101i) r6
            int r0 = r6.f3637b
            int r2 = r5.f3637b
            if (r0 == r2) goto Le
            goto L2a
        Le:
            int[] r5 = r5.f3636a
            int[] r6 = r6.f3636a
            ui.f r0 = p425ui.j.n(r1, r2)
            int r2 = r0.f76976a
            int r0 = r0.f76977b
            if (r2 > r0) goto L28
        L1c:
            r3 = r5[r2]
            r4 = r6[r2]
            if (r3 == r4) goto L23
            return r1
        L23:
            if (r2 == r0) goto L28
            int r2 = r2 + 1
            goto L1c
        L28:
            r5 = 1
            return r5
        L2a:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int[] r0 = r4.f3636a
            int r4 = r4.f3637b
            r1 = 0
            r2 = r1
        L6:
            if (r1 >= r4) goto L14
            r3 = r0[r1]
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 * 31
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L6
        L14:
            return r2
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "["
            r0.append(r1)
            int[] r1 = r5.f3636a
            int r5 = r5.f3637b
            r2 = 0
        Lf:
            if (r2 >= r5) goto L29
            r3 = r1[r2]
            r4 = -1
            if (r2 != r4) goto L1c
            java.lang.String r5 = "..."
            r0.append(r5)
            goto L2e
        L1c:
            if (r2 == 0) goto L23
            java.lang.String r4 = ", "
            r0.append(r4)
        L23:
            r0.append(r3)
            int r2 = r2 + 1
            goto Lf
        L29:
            java.lang.String r5 = "]"
            r0.append(r5)
        L2e:
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
    }
}
