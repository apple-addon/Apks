package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class VideoDecoderGLSurfaceView extends android.opengl.GLSurfaceView {
    private final com.google.android.exoplayer2.video.VideoDecoderRenderer renderer;

    public VideoDecoderGLSurfaceView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public VideoDecoderGLSurfaceView(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            com.google.android.exoplayer2.video.VideoDecoderRenderer r1 = new com.google.android.exoplayer2.video.VideoDecoderRenderer
            r1.<init>(r0)
            r0.renderer = r1
            r2 = 1
            r0.setPreserveEGLContextOnPause(r2)
            r2 = 2
            r0.setEGLContextClientVersion(r2)
            r0.setRenderer(r1)
            r1 = 0
            r0.setRenderMode(r1)
            return
    }

    public com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer getVideoDecoderOutputBufferRenderer() {
            r0 = this;
            com.google.android.exoplayer2.video.VideoDecoderRenderer r0 = r0.renderer
            return r0
    }
}
