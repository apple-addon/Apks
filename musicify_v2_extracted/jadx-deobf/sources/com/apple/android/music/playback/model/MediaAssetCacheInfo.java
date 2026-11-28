package com.apple.android.music.playback.model;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p195J3.C2501h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;", "", "mediaAssetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "audioQuality", "Lcom/apple/android/music/playback/model/AudioQuality;", PlaybackSource.CACHED, "", "<init>", "(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;Z)V", "getMediaAssetInfo", "()Lcom/apple/android/music/playback/model/MediaAssetInfo;", "getAudioQuality", "()Lcom/apple/android/music/playback/model/AudioQuality;", "getCached", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class MediaAssetCacheInfo {
    private final AudioQuality audioQuality;
    private final boolean cached;
    private final MediaAssetInfo mediaAssetInfo;

    public MediaAssetCacheInfo(MediaAssetInfo mediaAssetInfo, AudioQuality audioQuality, boolean z10) {
        C19981l.m26525g(mediaAssetInfo, "mediaAssetInfo");
        C19981l.m26525g(audioQuality, "audioQuality");
        this.mediaAssetInfo = mediaAssetInfo;
        this.audioQuality = audioQuality;
        this.cached = z10;
    }

    public static /* synthetic */ MediaAssetCacheInfo copy$default(MediaAssetCacheInfo mediaAssetCacheInfo, MediaAssetInfo mediaAssetInfo, AudioQuality audioQuality, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mediaAssetInfo = mediaAssetCacheInfo.mediaAssetInfo;
        }
        if ((i10 & 2) != 0) {
            audioQuality = mediaAssetCacheInfo.audioQuality;
        }
        if ((i10 & 4) != 0) {
            z10 = mediaAssetCacheInfo.cached;
        }
        return mediaAssetCacheInfo.copy(mediaAssetInfo, audioQuality, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaAssetInfo getMediaAssetInfo() {
        return this.mediaAssetInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AudioQuality getAudioQuality() {
        return this.audioQuality;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getCached() {
        return this.cached;
    }

    public final MediaAssetCacheInfo copy(MediaAssetInfo mediaAssetInfo, AudioQuality audioQuality, boolean cached) {
        C19981l.m26525g(mediaAssetInfo, "mediaAssetInfo");
        C19981l.m26525g(audioQuality, "audioQuality");
        return new MediaAssetCacheInfo(mediaAssetInfo, audioQuality, cached);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaAssetCacheInfo)) {
            return false;
        }
        MediaAssetCacheInfo mediaAssetCacheInfo = (MediaAssetCacheInfo) other;
        return C19981l.m26521c(this.mediaAssetInfo, mediaAssetCacheInfo.mediaAssetInfo) && this.audioQuality == mediaAssetCacheInfo.audioQuality && this.cached == mediaAssetCacheInfo.cached;
    }

    public final AudioQuality getAudioQuality() {
        return this.audioQuality;
    }

    public final boolean getCached() {
        return this.cached;
    }

    public final MediaAssetInfo getMediaAssetInfo() {
        return this.mediaAssetInfo;
    }

    public int hashCode() {
        return Boolean.hashCode(this.cached) + ((this.audioQuality.hashCode() + (this.mediaAssetInfo.hashCode() * 31)) * 31);
    }

    public String toString() {
        MediaAssetInfo mediaAssetInfo = this.mediaAssetInfo;
        AudioQuality audioQuality = this.audioQuality;
        boolean z10 = this.cached;
        StringBuilder sb2 = new StringBuilder("MediaAssetCacheInfo(mediaAssetInfo=");
        sb2.append(mediaAssetInfo);
        sb2.append(", audioQuality=");
        sb2.append(audioQuality);
        sb2.append(", cached=");
        return C2501h.m3991b(sb2, z10, ")");
    }
}
