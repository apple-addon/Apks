package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface RendererCapabilities {
    public static final int ADAPTIVE_NOT_SEAMLESS = 8;
    public static final int ADAPTIVE_NOT_SUPPORTED = 0;
    public static final int ADAPTIVE_SEAMLESS = 16;
    public static final int ADAPTIVE_SUPPORT_MASK = 24;
    public static final int FORMAT_EXCEEDS_CAPABILITIES = 3;
    public static final int FORMAT_HANDLED = 4;
    public static final int FORMAT_SUPPORT_MASK = 7;
    public static final int FORMAT_UNSUPPORTED_DRM = 2;
    public static final int FORMAT_UNSUPPORTED_SUBTYPE = 1;
    public static final int FORMAT_UNSUPPORTED_TYPE = 0;
    public static final int TUNNELING_NOT_SUPPORTED = 0;
    public static final int TUNNELING_SUPPORTED = 32;
    public static final int TUNNELING_SUPPORT_MASK = 32;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface AdaptiveSupport {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Capabilities {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface FormatSupport {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface TunnelingSupport {
    }

    static int create(int r1) {
            r0 = 0
            int r1 = create(r1, r0, r0)
            return r1
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    static int create(int r0, int r1, int r2) {
            r0 = r0 | r1
            r0 = r0 | r2
            return r0
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    static int getAdaptiveSupport(int r0) {
            r0 = r0 & 24
            return r0
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    static int getFormatSupport(int r0) {
            r0 = r0 & 7
            return r0
    }

    static java.lang.String getFormatSupportString(int r1) {
            if (r1 == 0) goto L20
            r0 = 1
            if (r1 == r0) goto L1d
            r0 = 2
            if (r1 == r0) goto L1a
            r0 = 3
            if (r1 == r0) goto L17
            r0 = 4
            if (r1 != r0) goto L11
            java.lang.String r1 = "YES"
            return r1
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L17:
            java.lang.String r1 = "NO_EXCEEDS_CAPABILITIES"
            return r1
        L1a:
            java.lang.String r1 = "NO_UNSUPPORTED_DRM"
            return r1
        L1d:
            java.lang.String r1 = "NO_UNSUPPORTED_TYPE"
            return r1
        L20:
            java.lang.String r1 = "NO"
            return r1
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    static int getTunnelingSupport(int r0) {
            r0 = r0 & 32
            return r0
    }

    int getTrackType();

    int supportsFormat(com.google.android.exoplayer2.Format r1) throws com.google.android.exoplayer2.ExoPlaybackException;

    int supportsMixedMimeTypeAdaptation() throws com.google.android.exoplayer2.ExoPlaybackException;
}
