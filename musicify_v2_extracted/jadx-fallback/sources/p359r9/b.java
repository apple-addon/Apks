package p359r9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.Error f74873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Boolean f74874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p472x6.b f74875c;

    public b() {
            r2 = this;
            r0 = 7
            r1 = 0
            r2.<init>(r1, r1, r1, r0)
            return
    }

    public b(com.apple.android.music.mediaapi.models.Error r3, java.lang.Boolean r4, p472x6.b r5, int r6) {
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
            if (r6 == 0) goto L11
            x6.b r5 = p472x6.b.UKNOWN
        L11:
            java.lang.String r6 = "joinStatus"
            kotlin.jvm.internal.l.g(r5, r6)
            r2.<init>()
            r2.f74873a = r3
            r2.f74874b = r4
            r2.f74875c = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p359r9.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r9.b r5 = (p359r9.b) r5
            com.apple.android.music.mediaapi.models.Error r1 = r5.f74873a
            com.apple.android.music.mediaapi.models.Error r3 = r4.f74873a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Boolean r1 = r4.f74874b
            java.lang.Boolean r3 = r5.f74874b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            x6.b r4 = r4.f74875c
            x6.b r5 = r5.f74875c
            if (r4 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            com.apple.android.music.mediaapi.models.Error r1 = r3.f74873a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.Boolean r2 = r3.f74874b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            int r1 = r1 * 31
            x6.b r3 = r3.f74875c
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CanJoinCollaborationResponse(error="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Error r1 = r2.f74873a
            r0.append(r1)
            java.lang.String r1 = ", openInvitation="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f74874b
            r0.append(r1)
            java.lang.String r1 = ", joinStatus="
            r0.append(r1)
            x6.b r2 = r2.f74875c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
