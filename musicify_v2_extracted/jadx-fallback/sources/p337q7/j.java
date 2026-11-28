package p337q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f69507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qj.j0 f69508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f69509c;

    public j(p308oi.l r2, Qj.j0 r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r1 = this;
            java.lang.String r0 = "startAudioPreview"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "previewStateFlow"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f69507a = r2
            r1.f69508b = r3
            r1.f69509c = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L2c
        L3:
            boolean r0 = r3 instanceof p337q7.j
            if (r0 != 0) goto L8
            goto L2a
        L8:
            q7.j r3 = (p337q7.j) r3
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r0 = r3.f69507a
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r1 = r2.f69507a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            Qj.j0 r0 = r2.f69508b
            Qj.j0 r1 = r3.f69508b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f69509c
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f69509c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2c
        L2a:
            r2 = 0
            return r2
        L2c:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r0 = r2.f69507a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Qj.j0 r1 = r2.f69508b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f69509c
            if (r2 != 0) goto L17
            r2 = 0
            goto L1b
        L17:
            int r2 = r2.hashCode()
        L1b:
            int r1 = r1 + r2
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlaylistAudioPreviewState(startAudioPreview="
            r0.<init>(r1)
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r1 = r2.f69507a
            r0.append(r1)
            java.lang.String r1 = ", previewStateFlow="
            r0.append(r1)
            Qj.j0 r1 = r2.f69508b
            r0.append(r1)
            java.lang.String r1 = ", itemPreviewed="
            r0.append(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f69509c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
