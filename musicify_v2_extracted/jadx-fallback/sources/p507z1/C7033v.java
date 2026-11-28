package p507z1;

/* JADX INFO: renamed from: z1.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7033v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H1.d f86417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86419c;

    public C7033v(H1.d r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f86417a = r1
            r0.f86418b = r2
            r0.f86419c = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L24
        L3:
            boolean r0 = r3 instanceof p507z1.C7033v
            if (r0 != 0) goto L8
            goto L22
        L8:
            z1.v r3 = (p507z1.C7033v) r3
            H1.d r0 = r3.f86417a
            H1.d r1 = r2.f86417a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L22
        L15:
            int r0 = r2.f86418b
            int r1 = r3.f86418b
            if (r0 == r1) goto L1c
            goto L22
        L1c:
            int r2 = r2.f86419c
            int r3 = r3.f86419c
            if (r2 == r3) goto L24
        L22:
            r2 = 0
            return r2
        L24:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            H1.d r0 = r3.f86417a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f86418b
            int r0 = I.W.a(r2, r0, r1)
            int r3 = r3.f86419c
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphIntrinsicInfo(intrinsics="
            r0.<init>(r1)
            H1.d r1 = r2.f86417a
            r0.append(r1)
            java.lang.String r1 = ", startIndex="
            r0.append(r1)
            int r1 = r2.f86418b
            r0.append(r1)
            java.lang.String r1 = ", endIndex="
            r0.append(r1)
            int r2 = r2.f86419c
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
