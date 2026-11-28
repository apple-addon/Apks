package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Intent f45572b;

    public D(int r1, android.content.Intent r2) {
            r0 = this;
            r0.<init>()
            r0.f45571a = r1
            r0.f45572b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.navigation.deeplink.D
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.navigation.deeplink.D r5 = (com.apple.android.music.navigation.deeplink.D) r5
            int r1 = r5.f45571a
            int r3 = r4.f45571a
            if (r3 == r1) goto L13
            return r2
        L13:
            android.content.Intent r4 = r4.f45572b
            android.content.Intent r5 = r5.f45572b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f45571a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            android.content.Intent r1 = r1.f45572b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SdkAuthResult(resultCode="
            r0.<init>(r1)
            int r1 = r2.f45571a
            r0.append(r1)
            java.lang.String r1 = ", data="
            r0.append(r1)
            android.content.Intent r2 = r2.f45572b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
