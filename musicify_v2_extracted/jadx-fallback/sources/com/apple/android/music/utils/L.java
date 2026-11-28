package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L implements com.apple.android.music.utils.V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type f51147a;

    public L(com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r2) {
            r1 = this;
            java.lang.String r0 = "idMSAuthType"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f51147a = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.utils.L
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.utils.L r4 = (com.apple.android.music.utils.L) r4
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r3 = r3.f51147a
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r4 = r4.f51147a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r0 = r0.f51147a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Show(idMSAuthType="
            r0.<init>(r1)
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r2 = r2.f51147a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
