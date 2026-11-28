package Yf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.io.Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Yf.a f26975c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f26976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26977b;

    static {
            Yf.a r0 = new Yf.a
            r1 = 0
            int[] r1 = new int[r1]
            r0.<init>(r1)
            Yf.a.f26975c = r0
            return
    }

    public a(int[] r2) {
            r1 = this;
            int r0 = r2.length
            r1.<init>()
            r1.f26976a = r2
            r1.f26977b = r0
            return
    }

    public final int a(int r2) {
            r1 = this;
            int r0 = r1.f26977b
            F3.m.s(r2, r0)
            int[] r1 = r1.f26976a
            r1 = r1[r2]
            return r1
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            if (r6 != r5) goto L3
            goto L23
        L3:
            boolean r0 = r6 instanceof Yf.a
            r1 = 0
            if (r0 != 0) goto L9
            goto L1f
        L9:
            Yf.a r6 = (Yf.a) r6
            int r0 = r6.f26977b
            int r2 = r5.f26977b
            if (r2 == r0) goto L12
            goto L1f
        L12:
            r0 = r1
        L13:
            if (r0 >= r2) goto L23
            int r3 = r5.a(r0)
            int r4 = r6.a(r0)
            if (r3 == r4) goto L20
        L1f:
            return r1
        L20:
            int r0 = r0 + 1
            goto L13
        L23:
            r5 = 1
            return r5
    }

    public final int hashCode() {
            r3 = this;
            r0 = 1
            r1 = 0
        L2:
            int r2 = r3.f26977b
            if (r1 >= r2) goto L10
            int r0 = r0 * 31
            int[] r2 = r3.f26976a
            r2 = r2[r1]
            int r0 = r0 + r2
            int r1 = r1 + 1
            goto L2
        L10:
            return r0
    }

    public java.lang.Object readResolve() {
            r1 = this;
            int r0 = r1.f26977b
            if (r0 != 0) goto L6
            Yf.a r1 = Yf.a.f26975c
        L6:
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            int r0 = r4.f26977b
            if (r0 != 0) goto L7
            java.lang.String r4 = "[]"
            return r4
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r2 = r0 * 5
            r1.<init>(r2)
            r2 = 91
            r1.append(r2)
            r2 = 0
            int[] r4 = r4.f26976a
            r2 = r4[r2]
            r1.append(r2)
            r2 = 1
        L1c:
            if (r2 >= r0) goto L2b
            java.lang.String r3 = ", "
            r1.append(r3)
            r3 = r4[r2]
            r1.append(r3)
            int r2 = r2 + 1
            goto L1c
        L2b:
            r4 = 93
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            return r4
    }

    public java.lang.Object writeReplace() {
            r3 = this;
            int[] r0 = r3.f26976a
            int r1 = r0.length
            int r2 = r3.f26977b
            if (r2 >= r1) goto L11
            Yf.a r3 = new Yf.a
            r1 = 0
            int[] r0 = java.util.Arrays.copyOfRange(r0, r1, r2)
            r3.<init>(r0)
        L11:
            return r3
    }
}
