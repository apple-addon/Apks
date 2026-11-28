package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f56707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f56708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f56709d;

    public d(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f56706a = r2
            r1.f56707b = r3
            r1.f56708c = r4
            r1.f56709d = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p079db.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            db.d r5 = (p079db.d) r5
            java.lang.String r1 = r5.f56706a
            java.lang.String r3 = r4.f56706a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f56707b
            java.lang.String r3 = r5.f56707b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f56708c
            java.lang.String r3 = r5.f56708c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r4 = r4.f56709d
            java.lang.String r5 = r5.f56709d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f56706a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f56707b
            int r0 = J3.C.a(r0, r1, r2)
            r2 = 0
            java.lang.String r3 = r4.f56708c
            if (r3 != 0) goto L16
            r3 = r2
            goto L1a
        L16:
            int r3 = r3.hashCode()
        L1a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r4 = r4.f56709d
            if (r4 != 0) goto L21
            goto L25
        L21:
            int r2 = r4.hashCode()
        L25:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FollowRequestItem(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f56706a
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r1 = r2.f56707b
            r0.append(r1)
            java.lang.String r1 = ", handle="
            r0.append(r1)
            java.lang.String r1 = r2.f56708c
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r2 = r2.f56709d
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
