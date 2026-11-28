package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3643a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f44234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Float f44235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f44236c;

    public C3643a(java.lang.String r1, java.lang.Float r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f44234a = r1
            r0.f44235b = r2
            r0.f44236c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.library2.C3643a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.library2.a r5 = (com.apple.android.music.library2.C3643a) r5
            java.lang.String r1 = r5.f44234a
            java.lang.String r3 = r4.f44234a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Float r1 = r4.f44235b
            java.lang.Float r3 = r5.f44235b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.f44236c
            java.lang.String r5 = r5.f44236c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f44234a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            r1 = 0
            java.lang.Float r2 = r3.f44235b
            if (r2 != 0) goto Lf
            r2 = r1
            goto L13
        Lf:
            int r2 = r2.hashCode()
        L13:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.f44236c
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            int r1 = r3.hashCode()
        L1f:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BannerProgress(statusMessage="
            r0.<init>(r1)
            java.lang.String r1 = r2.f44234a
            r0.append(r1)
            java.lang.String r1 = ", progress="
            r0.append(r1)
            java.lang.Float r1 = r2.f44235b
            r0.append(r1)
            java.lang.String r1 = ", errorButtonMessage="
            r0.append(r1)
            java.lang.String r2 = r2.f44236c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
