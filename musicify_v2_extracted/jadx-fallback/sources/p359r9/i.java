package p359r9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.Error f74886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f74887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Long f74888c;

    public i() {
            r2 = this;
            r0 = 7
            r1 = 0
            r2.<init>(r1, r1, r1, r0)
            return
    }

    public i(com.apple.android.music.mediaapi.models.Error r3, java.lang.String r4, java.lang.Long r5, int r6) {
            r2 = this;
            r0 = r6 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r6 & 2
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r6 = r6 & 4
            if (r6 == 0) goto L10
            r5 = r1
        L10:
            r2.<init>()
            r2.f74886a = r3
            r2.f74887b = r4
            r2.f74888c = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p359r9.i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r9.i r5 = (p359r9.i) r5
            com.apple.android.music.mediaapi.models.Error r1 = r5.f74886a
            com.apple.android.music.mediaapi.models.Error r3 = r4.f74886a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f74887b
            java.lang.String r3 = r5.f74887b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Long r4 = r4.f74888c
            java.lang.Long r5 = r5.f74888c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            com.apple.android.music.mediaapi.models.Error r1 = r3.f74886a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f74887b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Long r3 = r3.f74888c
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r0 = r3.hashCode()
        L23:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ResetInviteUrlCollaborationResponse(error="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Error r1 = r2.f74886a
            r0.append(r1)
            java.lang.String r1 = ", inviteUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f74887b
            r0.append(r1)
            java.lang.String r1 = ", inviteExpiryDate="
            r0.append(r1)
            java.lang.Long r2 = r2.f74888c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
