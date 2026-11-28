package p359r9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.Error f74878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Long f74879b;

    public d() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1)
            return
    }

    public d(com.apple.android.music.mediaapi.models.Error r3, java.lang.Long r4, int r5) {
            r2 = this;
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r4 = r1
        Lb:
            r2.<init>()
            r2.f74878a = r3
            r2.f74879b = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p359r9.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r9.d r5 = (p359r9.d) r5
            com.apple.android.music.mediaapi.models.Error r1 = r5.f74878a
            com.apple.android.music.mediaapi.models.Error r3 = r4.f74878a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Long r4 = r4.f74879b
            java.lang.Long r5 = r5.f74879b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            com.apple.android.music.mediaapi.models.Error r1 = r2.f74878a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.Long r2 = r2.f74879b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EndCollaborationResponse(error="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Error r1 = r2.f74878a
            r0.append(r1)
            java.lang.String r1 = ", persistentId="
            r0.append(r1)
            java.lang.Long r2 = r2.f74879b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
