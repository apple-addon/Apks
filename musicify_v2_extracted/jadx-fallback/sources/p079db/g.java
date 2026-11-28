package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f56716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f56717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f56718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.music.model.SocialProfileStatus f56720f;

    public g(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5, com.apple.android.music.model.SocialProfileStatus r6) {
            r0 = this;
            r0.<init>()
            r0.f56715a = r1
            r0.f56716b = r2
            r0.f56717c = r3
            r0.f56718d = r4
            r0.f56719e = r5
            r0.f56720f = r6
            return
    }

    public static p079db.g a(p079db.g r7, com.apple.android.music.model.SocialProfileStatus r8) {
            java.lang.String r1 = r7.f56715a
            java.lang.String r2 = r7.f56716b
            java.lang.String r3 = r7.f56717c
            java.lang.String r4 = r7.f56718d
            boolean r5 = r7.f56719e
            r7.getClass()
            db.g r0 = new db.g
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p079db.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            db.g r5 = (p079db.g) r5
            java.lang.String r1 = r5.f56715a
            java.lang.String r3 = r4.f56715a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f56716b
            java.lang.String r3 = r5.f56716b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f56717c
            java.lang.String r3 = r5.f56717c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f56718d
            java.lang.String r3 = r5.f56718d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.f56719e
            boolean r3 = r5.f56719e
            if (r1 == r3) goto L3f
            return r2
        L3f:
            com.apple.android.music.model.SocialProfileStatus r4 = r4.f56720f
            com.apple.android.music.model.SocialProfileStatus r5 = r5.f56720f
            if (r4 == r5) goto L46
            return r2
        L46:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f56715a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f56716b
            int r0 = J3.C.a(r0, r1, r2)
            r2 = 0
            java.lang.String r3 = r4.f56717c
            if (r3 != 0) goto L16
            r3 = r2
            goto L1a
        L16:
            int r3 = r3.hashCode()
        L1a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f56718d
            if (r3 != 0) goto L22
            r3 = r2
            goto L26
        L22:
            int r3 = r3.hashCode()
        L26:
            int r0 = r0 + r3
            int r0 = r0 * r1
            boolean r3 = r4.f56719e
            int r0 = F9.j.b(r0, r1, r3)
            com.apple.android.music.model.SocialProfileStatus r4 = r4.f56720f
            if (r4 != 0) goto L33
            goto L37
        L33:
            int r2 = r4.hashCode()
        L37:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RoomPerson(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f56715a
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r1 = r2.f56716b
            r0.append(r1)
            java.lang.String r1 = ", handle="
            r0.append(r1)
            java.lang.String r1 = r2.f56717c
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f56718d
            r0.append(r1)
            java.lang.String r1 = ", isPrivate="
            r0.append(r1)
            boolean r1 = r2.f56719e
            r0.append(r1)
            java.lang.String r1 = ", followState="
            r0.append(r1)
            com.apple.android.music.model.SocialProfileStatus r2 = r2.f56720f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
