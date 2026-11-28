package p359r9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.Error f74880a;

    public e() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public e(com.apple.android.music.mediaapi.models.Error r1) {
            r0 = this;
            r0.<init>()
            r0.f74880a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p359r9.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r9.e r4 = (p359r9.e) r4
            com.apple.android.music.mediaapi.models.Error r3 = r3.f74880a
            com.apple.android.music.mediaapi.models.Error r4 = r4.f74880a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Error r0 = r0.f74880a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InviteTypeCollaborationResponse(error="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Error r2 = r2.f74880a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
