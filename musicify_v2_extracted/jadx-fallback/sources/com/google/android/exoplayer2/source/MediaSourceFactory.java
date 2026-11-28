package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface MediaSourceFactory {
    com.google.android.exoplayer2.source.MediaSource createMediaSource(android.net.Uri r1);

    int[] getSupportedTypes();

    com.google.android.exoplayer2.source.MediaSourceFactory setDrmSessionManager(com.google.android.exoplayer2.drm.DrmSessionManager<?> r1);

    default com.google.android.exoplayer2.source.MediaSourceFactory setStreamKeys(java.util.List<com.google.android.exoplayer2.offline.StreamKey> r1) {
            r0 = this;
            return r0
    }
}
