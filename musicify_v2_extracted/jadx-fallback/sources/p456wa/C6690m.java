package p456wa;

/* JADX INFO: renamed from: wa.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6690m implements p456wa.B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f82106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f82107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f82108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f82109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f82110g;

    public C6690m(java.lang.String r1, int r2, boolean r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.String r7) {
            r0 = this;
            r0.<init>()
            r0.f82104a = r1
            r0.f82105b = r2
            r0.f82106c = r3
            r0.f82107d = r4
            r0.f82108e = r5
            r0.f82109f = r6
            r0.f82110g = r7
            return
    }

    @Override // p456wa.B0
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f82108e
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p456wa.C6690m
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            wa.m r5 = (p456wa.C6690m) r5
            java.lang.String r1 = r5.f82104a
            java.lang.String r3 = r4.f82104a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f82105b
            int r3 = r5.f82105b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            boolean r1 = r4.f82106c
            boolean r3 = r5.f82106c
            if (r1 == r3) goto L25
            return r2
        L25:
            java.lang.String r1 = r4.f82107d
            java.lang.String r3 = r5.f82107d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            java.lang.String r1 = r4.f82108e
            java.lang.String r3 = r5.f82108e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3b
            return r2
        L3b:
            int r1 = r4.f82109f
            int r3 = r5.f82109f
            if (r1 == r3) goto L42
            return r2
        L42:
            java.lang.String r4 = r4.f82110g
            java.lang.String r5 = r5.f82110g
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4d
            return r2
        L4d:
            return r0
    }

    @Override // p456wa.B0
    public final java.lang.String getDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.f82107d
            return r0
    }

    @Override // p456wa.B0
    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f82104a
            return r0
    }

    @Override // p456wa.B0
    public final int getYear() {
            r0 = this;
            int r0 = r0.f82105b
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f82104a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f82105b
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r3.f82106c
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r2 = r3.f82107d
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f82108e
            int r0 = J3.C.a(r0, r1, r2)
            int r2 = r3.f82109f
            int r0 = I.W.a(r2, r0, r1)
            java.lang.String r3 = r3.f82110g
            if (r3 != 0) goto L2d
            r3 = 0
            goto L31
        L2d:
            int r3 = r3.hashCode()
        L31:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MonthTab(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f82104a
            r0.append(r1)
            java.lang.String r1 = ", year="
            r0.append(r1)
            int r1 = r2.f82105b
            r0.append(r1)
            java.lang.String r1 = ", isLatestYear="
            r0.append(r1)
            boolean r1 = r2.f82106c
            r0.append(r1)
            java.lang.String r1 = ", displayName="
            r0.append(r1)
            java.lang.String r1 = r2.f82107d
            r0.append(r1)
            java.lang.String r1 = ", contextDescription="
            r0.append(r1)
            java.lang.String r1 = r2.f82108e
            r0.append(r1)
            java.lang.String r1 = ", month="
            r0.append(r1)
            int r1 = r2.f82109f
            r0.append(r1)
            java.lang.String r1 = ", emptyMessage="
            r0.append(r1)
            java.lang.String r2 = r2.f82110g
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
