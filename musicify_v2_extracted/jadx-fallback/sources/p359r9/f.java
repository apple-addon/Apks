package p359r9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.Error f74881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p472x6.b f74882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Long f74883c;

    public f() {
            r2 = this;
            r0 = 7
            r1 = 0
            r2.<init>(r1, r1, r1, r0)
            return
    }

    public f(com.apple.android.music.mediaapi.models.Error r3, p472x6.b r4, java.lang.Long r5, int r6) {
            r2 = this;
            r0 = r6 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r6 & 2
            if (r0 == 0) goto Lc
            x6.b r4 = p472x6.b.NOT_JOINED
        Lc:
            r6 = r6 & 4
            if (r6 == 0) goto L11
            r5 = r1
        L11:
            java.lang.String r6 = "joinStatus"
            kotlin.jvm.internal.l.g(r4, r6)
            r2.<init>()
            r2.f74881a = r3
            r2.f74882b = r4
            r2.f74883c = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p359r9.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r9.f r5 = (p359r9.f) r5
            com.apple.android.music.mediaapi.models.Error r1 = r5.f74881a
            com.apple.android.music.mediaapi.models.Error r3 = r4.f74881a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            x6.b r1 = r4.f74882b
            x6.b r3 = r5.f74882b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.Long r4 = r4.f74883c
            java.lang.Long r5 = r5.f74883c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            com.apple.android.music.mediaapi.models.Error r1 = r3.f74881a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            x6.b r2 = r3.f74882b
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.Long r3 = r3.f74883c
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            int r0 = r3.hashCode()
        L1f:
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JoinCollaborationResponse(error="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Error r1 = r2.f74881a
            r0.append(r1)
            java.lang.String r1 = ", joinStatus="
            r0.append(r1)
            x6.b r1 = r2.f74882b
            r0.append(r1)
            java.lang.String r1 = ", persistentId="
            r0.append(r1)
            java.lang.Long r2 = r2.f74883c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
