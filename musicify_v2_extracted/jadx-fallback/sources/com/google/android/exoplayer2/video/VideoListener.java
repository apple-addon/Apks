package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface VideoListener {
    default void onRenderedFirstFrame() {
            r0 = this;
            return
    }

    default void onSurfaceSizeChanged(int r1, int r2) {
            r0 = this;
            return
    }

    default void onVideoSizeChanged(int r1, int r2, int r3, float r4) {
            r0 = this;
            return
    }
}
