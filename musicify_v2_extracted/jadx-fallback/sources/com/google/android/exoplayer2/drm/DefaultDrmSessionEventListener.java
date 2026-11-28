package com.google.android.exoplayer2.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DefaultDrmSessionEventListener {
    default void onDrmKeysLoaded() {
            r0 = this;
            return
    }

    default void onDrmKeysRemoved() {
            r0 = this;
            return
    }

    default void onDrmKeysRestored() {
            r0 = this;
            return
    }

    default void onDrmSessionAcquired() {
            r0 = this;
            return
    }

    default void onDrmSessionManagerError(java.lang.Exception r1) {
            r0 = this;
            return
    }

    default void onDrmSessionReleased() {
            r0 = this;
            return
    }
}
