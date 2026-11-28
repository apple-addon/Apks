package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f56691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f56692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f56693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<p079db.a> f56694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f56695f;

    public b(java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5, java.util.List<p079db.a> r6, boolean r7) {
            r1 = this;
            java.lang.String r0 = "playlists"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f56690a = r2
            r1.f56691b = r3
            r1.f56692c = r4
            r1.f56693d = r5
            r1.f56694e = r6
            r1.f56695f = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p079db.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            db.b r5 = (p079db.b) r5
            java.lang.String r1 = r5.f56690a
            java.lang.String r3 = r4.f56690a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f56691b
            java.lang.String r3 = r5.f56691b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f56692c
            java.lang.String r3 = r5.f56692c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            boolean r1 = r4.f56693d
            boolean r3 = r5.f56693d
            if (r1 == r3) goto L34
            return r2
        L34:
            java.util.List<db.a> r1 = r4.f56694e
            java.util.List<db.a> r3 = r5.f56694e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            boolean r4 = r4.f56695f
            boolean r5 = r5.f56695f
            if (r4 == r5) goto L46
            return r2
        L46:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f56690a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f56691b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f56692c
            if (r2 != 0) goto L15
            r2 = 0
            goto L19
        L15:
            int r2 = r2.hashCode()
        L19:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r3.f56693d
            int r0 = F9.j.b(r0, r1, r2)
            java.util.List<db.a> r2 = r3.f56694e
            int r0 = F9.i.d(r0, r1, r2)
            boolean r3 = r3.f56695f
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EditProfileData(name="
            r0.<init>(r1)
            java.lang.String r1 = r2.f56690a
            r0.append(r1)
            java.lang.String r1 = ", handle="
            r0.append(r1)
            java.lang.String r1 = r2.f56691b
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f56692c
            r0.append(r1)
            java.lang.String r1 = ", isPrivate="
            r0.append(r1)
            boolean r1 = r2.f56693d
            r0.append(r1)
            java.lang.String r1 = ", playlists="
            r0.append(r1)
            java.util.List<db.a> r1 = r2.f56694e
            r0.append(r1)
            java.lang.String r1 = ", showOnProfile="
            r0.append(r1)
            boolean r2 = r2.f56695f
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
