package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;", "", "mediaAssetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "audioQuality", "Lcom/apple/android/music/playback/model/AudioQuality;", "cached", "", "<init>", "(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;Z)V", "getMediaAssetInfo", "()Lcom/apple/android/music/playback/model/MediaAssetInfo;", "getAudioQuality", "()Lcom/apple/android/music/playback/model/AudioQuality;", "getCached", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaAssetCacheInfo {
    private final com.apple.android.music.playback.model.AudioQuality audioQuality;
    private final boolean cached;
    private final com.apple.android.music.playback.model.MediaAssetInfo mediaAssetInfo;

    public MediaAssetCacheInfo(com.apple.android.music.playback.model.MediaAssetInfo r2, com.apple.android.music.playback.model.AudioQuality r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "mediaAssetInfo"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "audioQuality"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.mediaAssetInfo = r2
            r1.audioQuality = r3
            r1.cached = r4
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.model.MediaAssetCacheInfo copy$default(com.apple.android.music.playback.model.MediaAssetCacheInfo r0, com.apple.android.music.playback.model.MediaAssetInfo r1, com.apple.android.music.playback.model.AudioQuality r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r0.mediaAssetInfo
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            com.apple.android.music.playback.model.AudioQuality r2 = r0.audioQuality
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            boolean r3 = r0.cached
        L12:
            com.apple.android.music.playback.model.MediaAssetCacheInfo r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final com.apple.android.music.playback.model.MediaAssetInfo component1() {
            r0 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r0.mediaAssetInfo
            return r0
    }

    public final com.apple.android.music.playback.model.AudioQuality component2() {
            r0 = this;
            com.apple.android.music.playback.model.AudioQuality r0 = r0.audioQuality
            return r0
    }

    public final boolean component3() {
            r0 = this;
            boolean r0 = r0.cached
            return r0
    }

    public final com.apple.android.music.playback.model.MediaAssetCacheInfo copy(com.apple.android.music.playback.model.MediaAssetInfo r1, com.apple.android.music.playback.model.AudioQuality r2, boolean r3) {
            r0 = this;
            java.lang.String r0 = "mediaAssetInfo"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "audioQuality"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.model.MediaAssetCacheInfo r0 = new com.apple.android.music.playback.model.MediaAssetCacheInfo
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.model.MediaAssetCacheInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.model.MediaAssetCacheInfo r5 = (com.apple.android.music.playback.model.MediaAssetCacheInfo) r5
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r4.mediaAssetInfo
            com.apple.android.music.playback.model.MediaAssetInfo r3 = r5.mediaAssetInfo
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.android.music.playback.model.AudioQuality r1 = r4.audioQuality
            com.apple.android.music.playback.model.AudioQuality r3 = r5.audioQuality
            if (r1 == r3) goto L1e
            return r2
        L1e:
            boolean r4 = r4.cached
            boolean r5 = r5.cached
            if (r4 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final com.apple.android.music.playback.model.AudioQuality getAudioQuality() {
            r0 = this;
            com.apple.android.music.playback.model.AudioQuality r0 = r0.audioQuality
            return r0
    }

    public final boolean getCached() {
            r0 = this;
            boolean r0 = r0.cached
            return r0
    }

    public final com.apple.android.music.playback.model.MediaAssetInfo getMediaAssetInfo() {
            r0 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r0.mediaAssetInfo
            return r0
    }

    public int hashCode() {
            r2 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r2.mediaAssetInfo
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.playback.model.AudioQuality r1 = r2.audioQuality
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r2 = r2.cached
            int r2 = java.lang.Boolean.hashCode(r2)
            int r2 = r2 + r1
            return r2
    }

    public java.lang.String toString() {
            r4 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r4.mediaAssetInfo
            com.apple.android.music.playback.model.AudioQuality r1 = r4.audioQuality
            boolean r4 = r4.cached
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "MediaAssetCacheInfo(mediaAssetInfo="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", audioQuality="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", cached="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.C1340h.b(r2, r4, r0)
            return r4
    }
}
