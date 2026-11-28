package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f75616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f75617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f75618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f75619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Integer f75620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Integer f75621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f75622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f75623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f75624i;

    public k(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Integer r5, java.lang.Integer r6, boolean r7, boolean r8, int r9) {
            r0 = this;
            r0.<init>()
            r0.f75616a = r1
            r0.f75617b = r2
            r0.f75618c = r3
            r0.f75619d = r4
            r0.f75620e = r5
            r0.f75621f = r6
            r0.f75622g = r7
            r0.f75623h = r8
            r0.f75624i = r9
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p383sc.k
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            sc.k r5 = (p383sc.k) r5
            java.lang.String r1 = r5.f75616a
            java.lang.String r3 = r4.f75616a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f75617b
            java.lang.String r3 = r5.f75617b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f75618c
            java.lang.String r3 = r5.f75618c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f75619d
            java.lang.String r3 = r5.f75619d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Integer r1 = r4.f75620e
            java.lang.Integer r3 = r5.f75620e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.Integer r1 = r4.f75621f
            java.lang.Integer r3 = r5.f75621f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            boolean r1 = r4.f75622g
            boolean r3 = r5.f75622g
            if (r1 == r3) goto L55
            return r2
        L55:
            boolean r1 = r4.f75623h
            boolean r3 = r5.f75623h
            if (r1 == r3) goto L5c
            return r2
        L5c:
            int r4 = r4.f75624i
            int r5 = r5.f75624i
            if (r4 == r5) goto L63
            return r2
        L63:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f75616a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            java.lang.String r3 = r4.f75617b
            if (r3 != 0) goto L14
            r3 = r0
            goto L18
        L14:
            int r3 = r3.hashCode()
        L18:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.String r3 = r4.f75618c
            if (r3 != 0) goto L20
            r3 = r0
            goto L24
        L20:
            int r3 = r3.hashCode()
        L24:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.String r3 = r4.f75619d
            if (r3 != 0) goto L2c
            r3 = r0
            goto L30
        L2c:
            int r3 = r3.hashCode()
        L30:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.Integer r3 = r4.f75620e
            if (r3 != 0) goto L38
            r3 = r0
            goto L3c
        L38:
            int r3 = r3.hashCode()
        L3c:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.Integer r3 = r4.f75621f
            if (r3 != 0) goto L43
            goto L47
        L43:
            int r0 = r3.hashCode()
        L47:
            int r1 = r1 + r0
            int r1 = r1 * r2
            boolean r0 = r4.f75622g
            int r0 = F9.j.b(r1, r2, r0)
            boolean r1 = r4.f75623h
            int r0 = F9.j.b(r0, r2, r1)
            int r4 = r4.f75624i
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PreviewItem(title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f75616a
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f75617b
            r0.append(r1)
            java.lang.String r1 = ", caption="
            r0.append(r1)
            java.lang.String r1 = r2.f75618c
            r0.append(r1)
            java.lang.String r1 = ", artworkUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f75619d
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            java.lang.Integer r1 = r2.f75620e
            r0.append(r1)
            java.lang.String r1 = ", actionIconRes="
            r0.append(r1)
            java.lang.Integer r1 = r2.f75621f
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f75622g
            r0.append(r1)
            java.lang.String r1 = ", circleCropArtwork="
            r0.append(r1)
            boolean r1 = r2.f75623h
            r0.append(r1)
            java.lang.String r1 = ", placeholderRes="
            r0.append(r1)
            int r2 = r2.f75624i
            java.lang.String r1 = ")"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
