package com.google.android.exoplayer2.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface MediaDrmCallback {
    byte[] executeKeyRequest(java.util.UUID r1, com.google.android.exoplayer2.drm.ExoMediaDrm.KeyRequest r2) throws java.lang.Exception;

    byte[] executeProvisionRequest(java.util.UUID r1, com.google.android.exoplayer2.drm.ExoMediaDrm.ProvisionRequest r2) throws java.lang.Exception;
}
