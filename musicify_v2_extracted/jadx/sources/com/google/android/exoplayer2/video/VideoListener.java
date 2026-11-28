package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface VideoListener {
    default void onRenderedFirstFrame() {
    }

    default void onSurfaceSizeChanged(int i10, int i11) {
    }

    default void onVideoSizeChanged(int i10, int i11, int i12, float f10) {
    }
}
