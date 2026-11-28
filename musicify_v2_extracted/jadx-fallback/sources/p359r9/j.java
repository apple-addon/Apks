package p359r9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.Error f74889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f74890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Long f74891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Boolean f74892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Long f74893e;

    public j() {
            r6 = this;
            r3 = 0
            r4 = 0
            r1 = 0
            r2 = 0
            r5 = 31
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public j(com.apple.android.music.mediaapi.models.Error r4, java.lang.String r5, java.lang.Long r6, java.lang.Long r7, int r8) {
            r3 = this;
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = r8 & 1
            r2 = 0
            if (r1 == 0) goto L8
            r4 = r2
        L8:
            r1 = r8 & 2
            if (r1 == 0) goto Ld
            r5 = r2
        Ld:
            r1 = r8 & 4
            if (r1 == 0) goto L12
            r6 = r2
        L12:
            r1 = r8 & 8
            if (r1 == 0) goto L17
            r0 = r2
        L17:
            r8 = r8 & 16
            if (r8 == 0) goto L1c
            r7 = r2
        L1c:
            r3.<init>()
            r3.f74889a = r4
            r3.f74890b = r5
            r3.f74891c = r6
            r3.f74892d = r0
            r3.f74893e = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p359r9.j
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r9.j r5 = (p359r9.j) r5
            com.apple.android.music.mediaapi.models.Error r1 = r5.f74889a
            com.apple.android.music.mediaapi.models.Error r3 = r4.f74889a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f74890b
            java.lang.String r3 = r5.f74890b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Long r1 = r4.f74891c
            java.lang.Long r3 = r5.f74891c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Boolean r1 = r4.f74892d
            java.lang.Boolean r3 = r5.f74892d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Long r4 = r4.f74893e
            java.lang.Long r5 = r5.f74893e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            com.apple.android.music.mediaapi.models.Error r1 = r3.f74889a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f74890b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Long r2 = r3.f74891c
            if (r2 != 0) goto L20
            r2 = r0
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Boolean r2 = r3.f74892d
            if (r2 != 0) goto L2d
            r2 = r0
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Long r3 = r3.f74893e
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r0 = r3.hashCode()
        L3d:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StartCollaborationResponse(error="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Error r1 = r2.f74889a
            r0.append(r1)
            java.lang.String r1 = ", inviteUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f74890b
            r0.append(r1)
            java.lang.String r1 = ", inviteExpiryDate="
            r0.append(r1)
            java.lang.Long r1 = r2.f74891c
            r0.append(r1)
            java.lang.String r1 = ", isInvitationTypeOpen="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f74892d
            r0.append(r1)
            java.lang.String r1 = ", persistentId="
            r0.append(r1)
            java.lang.Long r2 = r2.f74893e
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
