package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExoPlaybackException extends java.lang.Exception {
    public static final int TIMEOUT_OPERATION_DETACH_SURFACE = 3;
    public static final int TIMEOUT_OPERATION_RELEASE = 1;
    public static final int TIMEOUT_OPERATION_SET_FOREGROUND_MODE = 2;
    public static final int TIMEOUT_OPERATION_UNDEFINED = 0;
    public static final int TYPE_OUT_OF_MEMORY = 4;
    public static final int TYPE_REMOTE = 3;
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_TIMEOUT = 5;
    public static final int TYPE_UNEXPECTED = 2;
    private final java.lang.Throwable cause;
    public final com.google.android.exoplayer2.Format rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;
    public final long timestampMs;
    public final int type;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface TimeoutOperation {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Type {
    }

    private ExoPlaybackException(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>(r2)
            r0.type = r1
            r1 = -1
            r0.rendererIndex = r1
            r1 = 0
            r0.rendererFormat = r1
            r2 = 0
            r0.rendererFormatSupport = r2
            r0.cause = r1
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.timestampMs = r1
            return
    }

    private ExoPlaybackException(int r7, java.lang.Throwable r8) {
            r6 = this;
            r4 = 0
            r5 = 4
            r3 = -1
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    private ExoPlaybackException(int r1, java.lang.Throwable r2, int r3, com.google.android.exoplayer2.Format r4, int r5) {
            r0 = this;
            r0.<init>(r2)
            r0.type = r1
            r0.cause = r2
            r0.rendererIndex = r3
            r0.rendererFormat = r4
            r0.rendererFormatSupport = r5
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.timestampMs = r1
            return
    }

    public static com.google.android.exoplayer2.ExoPlaybackException createForOutOfMemoryError(java.lang.OutOfMemoryError r2) {
            com.google.android.exoplayer2.ExoPlaybackException r0 = new com.google.android.exoplayer2.ExoPlaybackException
            r1 = 4
            r0.<init>(r1, r2)
            return r0
    }

    public static com.google.android.exoplayer2.ExoPlaybackException createForRemote(java.lang.String r2) {
            com.google.android.exoplayer2.ExoPlaybackException r0 = new com.google.android.exoplayer2.ExoPlaybackException
            r1 = 3
            r0.<init>(r1, r2)
            return r0
    }

    public static com.google.android.exoplayer2.ExoPlaybackException createForRenderer(java.lang.Exception r6, int r7, com.google.android.exoplayer2.Format r8, int r9) {
            com.google.android.exoplayer2.ExoPlaybackException r0 = new com.google.android.exoplayer2.ExoPlaybackException
            if (r8 != 0) goto L5
            r9 = 4
        L5:
            r5 = r9
            r1 = 1
            r2 = r6
            r3 = r7
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public static com.google.android.exoplayer2.ExoPlaybackException createForSource(java.io.IOException r2) {
            com.google.android.exoplayer2.ExoPlaybackException r0 = new com.google.android.exoplayer2.ExoPlaybackException
            r1 = 0
            r0.<init>(r1, r2)
            return r0
    }

    public static com.google.android.exoplayer2.ExoPlaybackException createForTimeout(java.util.concurrent.TimeoutException r6, int r7) {
            com.google.android.exoplayer2.ExoPlaybackException r0 = new com.google.android.exoplayer2.ExoPlaybackException
            r4 = 0
            r5 = 4
            r1 = 5
            r3 = -1
            r2 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public static com.google.android.exoplayer2.ExoPlaybackException createForUnexpected(java.lang.RuntimeException r2) {
            com.google.android.exoplayer2.ExoPlaybackException r0 = new com.google.android.exoplayer2.ExoPlaybackException
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    public java.lang.OutOfMemoryError getOutOfMemoryError() {
            r2 = this;
            int r0 = r2.type
            r1 = 4
            if (r0 != r1) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            java.lang.Throwable r2 = r2.cause
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            java.lang.OutOfMemoryError r2 = (java.lang.OutOfMemoryError) r2
            return r2
    }

    public java.lang.Exception getRendererException() {
            r2 = this;
            int r0 = r2.type
            r1 = 1
            if (r0 != r1) goto L6
            goto L7
        L6:
            r1 = 0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkState(r1)
            java.lang.Throwable r2 = r2.cause
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            java.lang.Exception r2 = (java.lang.Exception) r2
            return r2
    }

    public java.io.IOException getSourceException() {
            r1 = this;
            int r0 = r1.type
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            java.lang.Throwable r1 = r1.cause
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            java.io.IOException r1 = (java.io.IOException) r1
            return r1
    }

    public java.lang.RuntimeException getUnexpectedException() {
            r2 = this;
            int r0 = r2.type
            r1 = 2
            if (r0 != r1) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            java.lang.Throwable r2 = r2.cause
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            java.lang.RuntimeException r2 = (java.lang.RuntimeException) r2
            return r2
    }
}
