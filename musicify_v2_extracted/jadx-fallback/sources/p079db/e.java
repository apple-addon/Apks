package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.model.SocialProfileStatus f56710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f56711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56712c;

    public e(com.apple.android.music.model.SocialProfileStatus r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f56710a = r1
            r0.f56711b = r2
            r0.f56712c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p079db.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            db.e r5 = (p079db.e) r5
            com.apple.android.music.model.SocialProfileStatus r1 = r5.f56710a
            com.apple.android.music.model.SocialProfileStatus r3 = r4.f56710a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f56711b
            boolean r3 = r5.f56711b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r4 = r4.f56712c
            boolean r5 = r5.f56712c
            if (r4 == r5) goto L21
            return r2
        L21:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            com.apple.android.music.model.SocialProfileStatus r0 = r3.f56710a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f56711b
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f56712c
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProfileMetricsData(followState="
            r0.<init>(r1)
            com.apple.android.music.model.SocialProfileStatus r1 = r2.f56710a
            r0.append(r1)
            java.lang.String r1 = ", isVerified="
            r0.append(r1)
            boolean r1 = r2.f56711b
            r0.append(r1)
            java.lang.String r1 = ", isPrivate="
            r0.append(r1)
            boolean r2 = r2.f56712c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
