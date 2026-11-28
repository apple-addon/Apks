package p013ab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f28943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f28944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f28945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f28946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.model.SocialProfileStatus f28947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28949g;

    public c(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.model.SocialProfileStatus r5, int r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.f28943a = r1
            r0.f28944b = r2
            r0.f28945c = r3
            r0.f28946d = r4
            r0.f28947e = r5
            r0.f28948f = r6
            r0.f28949g = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p013ab.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ab.c r5 = (p013ab.c) r5
            java.lang.String r1 = r5.f28943a
            java.lang.String r3 = r4.f28943a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f28944b
            java.lang.String r3 = r5.f28944b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f28945c
            java.lang.String r3 = r5.f28945c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f28946d
            java.lang.String r3 = r5.f28946d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            com.apple.android.music.model.SocialProfileStatus r1 = r4.f28947e
            com.apple.android.music.model.SocialProfileStatus r3 = r5.f28947e
            if (r1 == r3) goto L3f
            return r2
        L3f:
            int r1 = r4.f28948f
            int r3 = r5.f28948f
            if (r1 == r3) goto L46
            return r2
        L46:
            boolean r4 = r4.f28949g
            boolean r5 = r5.f28949g
            if (r4 == r5) goto L4d
            return r2
        L4d:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f28943a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f28944b
            int r0 = J3.C.a(r0, r1, r2)
            r2 = 0
            java.lang.String r3 = r4.f28945c
            if (r3 != 0) goto L16
            r3 = r2
            goto L1a
        L16:
            int r3 = r3.hashCode()
        L1a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f28946d
            if (r3 != 0) goto L21
            goto L25
        L21:
            int r2 = r3.hashCode()
        L25:
            int r0 = r0 + r2
            int r0 = r0 * r1
            com.apple.android.music.model.SocialProfileStatus r2 = r4.f28947e
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r4.f28948f
            int r0 = I.W.a(r0, r2, r1)
            boolean r4 = r4.f28949g
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProfileHeaderData(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f28943a
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r1 = r2.f28944b
            r0.append(r1)
            java.lang.String r1 = ", handle="
            r0.append(r1)
            java.lang.String r1 = r2.f28945c
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f28946d
            r0.append(r1)
            java.lang.String r1 = ", followState="
            r0.append(r1)
            com.apple.android.music.model.SocialProfileStatus r1 = r2.f28947e
            r0.append(r1)
            java.lang.String r1 = ", pendingFollowersCount="
            r0.append(r1)
            int r1 = r2.f28948f
            r0.append(r1)
            java.lang.String r1 = ", isPrivate="
            r0.append(r1)
            boolean r2 = r2.f28949g
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
