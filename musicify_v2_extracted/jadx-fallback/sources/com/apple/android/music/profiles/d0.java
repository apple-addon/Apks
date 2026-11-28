package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f47712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f47713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f47714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f47715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f47716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f47717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f47718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f47719h;

    public d0(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6, java.lang.String r7, boolean r8) {
            r0 = this;
            r0.<init>()
            r0.f47712a = r1
            r0.f47713b = r2
            r0.f47714c = r3
            r0.f47715d = r4
            r0.f47716e = r5
            r0.f47717f = r6
            r0.f47718g = r7
            r0.f47719h = r8
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L5b
        L3:
            boolean r0 = r3 instanceof com.apple.android.music.profiles.d0
            if (r0 != 0) goto L8
            goto L59
        L8:
            com.apple.android.music.profiles.d0 r3 = (com.apple.android.music.profiles.d0) r3
            java.lang.String r0 = r3.f47712a
            java.lang.String r1 = r2.f47712a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L59
        L15:
            java.lang.String r0 = r2.f47713b
            java.lang.String r1 = r3.f47713b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L59
        L20:
            java.lang.String r0 = r2.f47714c
            java.lang.String r1 = r3.f47714c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L59
        L2b:
            java.lang.String r0 = r2.f47715d
            java.lang.String r1 = r3.f47715d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L36
            goto L59
        L36:
            java.lang.String r0 = r2.f47716e
            java.lang.String r1 = r3.f47716e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L41
            goto L59
        L41:
            boolean r0 = r2.f47717f
            boolean r1 = r3.f47717f
            if (r0 == r1) goto L48
            goto L59
        L48:
            java.lang.String r0 = r2.f47718g
            java.lang.String r1 = r3.f47718g
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L53
            goto L59
        L53:
            boolean r2 = r2.f47719h
            boolean r3 = r3.f47719h
            if (r2 == r3) goto L5b
        L59:
            r2 = 0
            return r2
        L5b:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f47712a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r4.f47713b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            r2 = 961(0x3c1, float:1.347E-42)
            int r1 = r1 * r2
            java.lang.String r3 = r4.f47714c
            if (r3 != 0) goto L21
            r3 = r0
            goto L25
        L21:
            int r3 = r3.hashCode()
        L25:
            int r1 = r1 + r3
            int r1 = r1 * 31
            java.lang.String r3 = r4.f47715d
            if (r3 != 0) goto L2e
            r3 = r0
            goto L32
        L2e:
            int r3 = r3.hashCode()
        L32:
            int r1 = r1 + r3
            int r1 = r1 * 31
            java.lang.String r3 = r4.f47716e
            if (r3 != 0) goto L3b
            r3 = r0
            goto L3f
        L3b:
            int r3 = r3.hashCode()
        L3f:
            int r1 = r1 + r3
            int r1 = r1 * 31
            boolean r3 = r4.f47717f
            int r1 = F9.j.b(r1, r2, r3)
            java.lang.String r2 = r4.f47718g
            if (r2 != 0) goto L4d
            goto L51
        L4d:
            int r0 = r2.hashCode()
        L51:
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r4 = r4.f47719h
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r1
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProfileHeaderData(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f47712a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f47713b
            r0.append(r1)
            java.lang.String r1 = ", subtitle=null, description="
            r0.append(r1)
            java.lang.String r1 = r2.f47714c
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f47715d
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f47716e
            r0.append(r1)
            java.lang.String r1 = ", hasUberHeader="
            r0.append(r1)
            boolean r1 = r2.f47717f
            r0.append(r1)
            java.lang.String r1 = ", motionVideoUrl=null, brandLogoUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f47718g
            r0.append(r1)
            java.lang.String r1 = ", isHeroImageDark="
            r0.append(r1)
            boolean r2 = r2.f47719h
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
