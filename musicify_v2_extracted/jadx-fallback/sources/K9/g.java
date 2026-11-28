package K9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f10717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f10718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f10719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Long f10720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f10721e;

    public g(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Long r5, com.apple.android.music.mediaapi.models.MediaEntity r6) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f10717a = r2
            r1.f10718b = r3
            r1.f10719c = r4
            r1.f10720d = r5
            r1.f10721e = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof K9.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K9.g r5 = (K9.g) r5
            java.lang.String r1 = r5.f10717a
            java.lang.String r3 = r4.f10717a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f10718b
            java.lang.String r3 = r5.f10718b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f10719c
            java.lang.String r3 = r5.f10719c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Long r1 = r4.f10720d
            java.lang.Long r3 = r5.f10720d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f10721e
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f10721e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f10717a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f10718b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f10719c
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.Long r2 = r3.f10720d
            if (r2 != 0) goto L1b
            r2 = 0
            goto L1f
        L1b:
            int r2 = r2.hashCode()
        L1f:
            int r0 = r0 + r2
            int r0 = r0 * r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f10721e
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlaylistEditItem(itemUUID="
            r0.<init>(r1)
            java.lang.String r1 = r2.f10717a
            r0.append(r1)
            java.lang.String r1 = ", positionUUID="
            r0.append(r1)
            java.lang.String r1 = r2.f10718b
            r0.append(r1)
            java.lang.String r1 = ", mediaId="
            r0.append(r1)
            java.lang.String r1 = r2.f10719c
            r0.append(r1)
            java.lang.String r1 = ", persistentId="
            r0.append(r1)
            java.lang.Long r1 = r2.f10720d
            r0.append(r1)
            java.lang.String r1 = ", mediaEntity="
            r0.append(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f10721e
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
