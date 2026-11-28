package B7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f948e;

    public f(java.lang.String r1, java.lang.String r2, boolean r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f944a = r1
            r0.f945b = r2
            r0.f946c = r3
            r0.f947d = r4
            r0.f948e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof B7.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            B7.f r5 = (B7.f) r5
            java.lang.String r1 = r5.f944a
            java.lang.String r3 = r4.f944a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f945b
            java.lang.String r3 = r5.f945b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r4.f946c
            boolean r3 = r5.f946c
            if (r1 == r3) goto L29
            return r2
        L29:
            boolean r1 = r4.f947d
            boolean r3 = r5.f947d
            if (r1 == r3) goto L30
            return r2
        L30:
            boolean r4 = r4.f948e
            boolean r5 = r5.f948e
            if (r4 == r5) goto L37
            return r2
        L37:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f944a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f945b
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r3.f946c
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.f947d
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f948e
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CollectionMetadataUiState(title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f944a
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f945b
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f946c
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f947d
            r0.append(r1)
            java.lang.String r1 = ", titleInImage="
            r0.append(r1)
            boolean r2 = r2.f948e
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
