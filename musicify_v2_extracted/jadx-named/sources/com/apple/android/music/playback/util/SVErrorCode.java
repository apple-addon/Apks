package com.apple.android.music.playback.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface SVErrorCode {
    public static final int DRM_NETWORK_SESSION_CKC_REQUEST_ERROR = -82;
    public static final int DRM_NETWORK_SESSION_CKC_RESPONSE_ERROR = -83;
    public static final int DRM_NETWORK_SESSION_CKC_RESPONSE_SLOT_ERROR = -84;
    public static final int DRM_NETWORK_SESSION_FPS_REQUEST_ERROR = -80;
    public static final int DRM_NETWORK_SESSION_FPS_RESPONSE_ERROR = -81;
    public static final int DecoderConfigError = -40;
    public static final int DecoderSampleError = -41;
    public static final int DecryptSampleError = -28;
    public static final int ErrorFairPlay = -20;
    public static final int ErrorGeneratingMovieId = -22;
    public static final int ErrorGeneratingSPC = -23;
    public static final int ErrorInvalidCKC = -26;
    public static final int ErrorInvalidFPSCert = -21;
    public static final int ErrorInvalidKDContext = -27;
    public static final int ErrorInvalidKDExchange = -25;
    public static final int ErrorInvalidSPC = -24;
    public static final int InvalidAudioConfig = -5;
    public static final int InvalidAudioSample = -6;
    public static final int InvalidDecoder = -3;
    public static final int InvalidOpenSLES = -4;
    public static final int InvalidOutputBuffer = -7;
    public static final int InvalidState = -2;
    public static final int LEASE_NETWORK_SESSION_REQUEST_ERROR = -85;
    public static final int LEASE_NETWORK_SESSION_RESPONSE_ERROR = -86;
    public static final int NoError = 0;
    public static final int NoInternetConnection = -100;
    public static final int OpenSLESBufferError = -62;
    public static final int OpenSLESConfigError = -61;
    public static final int OpenSLESError = -60;
    public static final int OutputBufferIsFull = -8;
    public static final int Unknown = -1;
}
