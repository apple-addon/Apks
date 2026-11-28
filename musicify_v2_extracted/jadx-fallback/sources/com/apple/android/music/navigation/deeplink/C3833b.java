package com.apple.android.music.navigation.deeplink;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3833b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Bundle f45602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.common.EnumC3570z f45603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O4.L f45604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f45605e;

    public C3833b(int r3, android.os.Bundle r4, com.apple.android.music.common.EnumC3570z r5, O4.L r6, boolean r7, int r8) {
            r2 = this;
            r0 = r8 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r0 = r8 & 4
            if (r0 == 0) goto Lb
            r5 = r1
        Lb:
            r0 = r8 & 8
            if (r0 == 0) goto L10
            r6 = r1
        L10:
            r8 = r8 & 16
            if (r8 == 0) goto L15
            r7 = 0
        L15:
            r2.<init>()
            r2.f45601a = r3
            r2.f45602b = r4
            r2.f45603c = r5
            r2.f45604d = r6
            r2.f45605e = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.navigation.deeplink.C3833b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.navigation.deeplink.b r5 = (com.apple.android.music.navigation.deeplink.C3833b) r5
            int r1 = r5.f45601a
            int r3 = r4.f45601a
            if (r3 == r1) goto L13
            return r2
        L13:
            android.os.Bundle r1 = r4.f45602b
            android.os.Bundle r3 = r5.f45602b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            com.apple.android.music.common.z r1 = r4.f45603c
            com.apple.android.music.common.z r3 = r5.f45603c
            if (r1 == r3) goto L25
            return r2
        L25:
            O4.L r1 = r4.f45604d
            O4.L r3 = r5.f45604d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            boolean r4 = r4.f45605e
            boolean r5 = r5.f45605e
            if (r4 == r5) goto L37
            return r2
        L37:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f45601a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            r1 = 0
            android.os.Bundle r2 = r3.f45602b
            if (r2 != 0) goto Lf
            r2 = r1
            goto L13
        Lf:
            int r2 = r2.hashCode()
        L13:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.common.z r2 = r3.f45603c
            if (r2 != 0) goto L1c
            r2 = r1
            goto L20
        L1c:
            int r2 = r2.hashCode()
        L20:
            int r0 = r0 + r2
            int r0 = r0 * 31
            O4.L r2 = r3.f45604d
            if (r2 != 0) goto L28
            goto L2c
        L28:
            int r1 = r2.hashCode()
        L2c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r3 = r3.f45605e
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            int r0 = r3.f45601a
            if (r0 == 0) goto L16
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r0 = r1.getResourceName(r0)
            kotlin.jvm.internal.l.d(r0)
            goto L18
        L16:
            java.lang.String r0 = ""
        L18:
            java.lang.String r1 = "DeepLink(destinationId="
            java.lang.String r2 = ", selectBottomTab="
            java.lang.StringBuilder r0 = H.C1151a.h(r1, r0, r2)
            com.apple.android.music.common.z r1 = r3.f45603c
            r0.append(r1)
            java.lang.String r1 = ", args="
            r0.append(r1)
            android.os.Bundle r1 = r3.f45602b
            r0.append(r1)
            java.lang.String r1 = ", isActivityLevelNavigate="
            r0.append(r1)
            boolean r3 = r3.f45605e
            java.lang.String r1 = ")"
            java.lang.String r3 = J3.C1340h.b(r0, r3, r1)
            return r3
    }
}
