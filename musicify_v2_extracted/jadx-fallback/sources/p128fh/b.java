package p128fh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements java.lang.Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f58163d;

    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r3 = this;
            fh.b r0 = new fh.b
            int[] r1 = r3.f58163d
            java.lang.Object r1 = r1.clone()
            int[] r1 = (int[]) r1
            r0.<init>()
            int r2 = r3.f58160a
            r0.f58160a = r2
            int r2 = r3.f58161b
            r0.f58161b = r2
            int r3 = r3.f58162c
            r0.f58162c = r3
            r0.f58163d = r1
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p128fh.b
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            fh.b r4 = (p128fh.b) r4
            int r0 = r4.f58160a
            int r2 = r3.f58160a
            if (r2 != r0) goto L26
            int r0 = r3.f58161b
            int r2 = r4.f58161b
            if (r0 != r2) goto L26
            int r0 = r3.f58162c
            int r2 = r4.f58162c
            if (r0 != r2) goto L26
            int[] r3 = r3.f58163d
            int[] r4 = r4.f58163d
            boolean r3 = java.util.Arrays.equals(r3, r4)
            if (r3 == 0) goto L26
            r3 = 1
            return r3
        L26:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 31
            int r1 = r3.f58160a
            r2 = 31
            int r0 = H4.b.a(r1, r0, r1, r2)
            int r1 = r3.f58161b
            int r0 = r0 + r1
            int r0 = r0 * r2
            int r1 = r3.f58162c
            int r0 = r0 + r1
            int r0 = r0 * r2
            int[] r3 = r3.f58163d
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r8.f58160a
            int r2 = r1 + 1
            int r3 = r8.f58161b
            int r2 = r2 * r3
            r0.<init>(r2)
            r2 = 0
            r4 = r2
        Le:
            if (r4 >= r3) goto L37
            r5 = r2
        L11:
            if (r5 >= r1) goto L2f
            int r6 = r8.f58162c
            int r6 = r6 * r4
            int r7 = r5 / 32
            int r7 = r7 + r6
            int[] r6 = r8.f58163d
            r6 = r6[r7]
            r7 = r5 & 31
            int r6 = r6 >>> r7
            r6 = r6 & 1
            if (r6 == 0) goto L27
            java.lang.String r6 = "X "
            goto L29
        L27:
            java.lang.String r6 = "  "
        L29:
            r0.append(r6)
            int r5 = r5 + 1
            goto L11
        L2f:
            java.lang.String r5 = "\n"
            r0.append(r5)
            int r4 = r4 + 1
            goto Le
        L37:
            java.lang.String r8 = r0.toString()
            return r8
    }
}
