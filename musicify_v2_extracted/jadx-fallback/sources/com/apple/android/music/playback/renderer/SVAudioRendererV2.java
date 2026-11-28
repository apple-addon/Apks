package com.apple.android.music.playback.renderer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SVAudioRendererV2 extends com.google.android.exoplayer2.BaseRenderer implements com.google.android.exoplayer2.util.MediaClock, android.os.Handler.Callback, com.apple.android.music.playback.renderer.SVAudioConsumptionObserver, com.google.android.exoplayer2.audio.AudioSink.Listener, com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener {
    private static final boolean DEBUG = false;
    private static final java.lang.String TAG = "SVAudioRendererV2";
    private static final int TARGET_LOUDNESS_LUFS = 0;
    private static final int defaultEncoderDelay = 2112;
    private boolean allowPositionDiscontinuity;
    private com.google.android.exoplayer2.appleextersion.AppCryptoInfo appCryptoInfo;
    private com.google.android.exoplayer2.audio.AudioCapabilities audioCapabilities;
    private com.apple.android.music.playback.renderer.SVAudioCodec audioCodec;
    private com.google.android.exoplayer2.audio.AudioProcessor[] audioProcessors;
    private int audioRendererId;
    private int audioSessionId;
    private com.google.android.exoplayer2.audio.AudioSink audioSink;
    private java.nio.ByteBuffer audioSpecificInfo;
    private android.content.Context context;
    private com.apple.android.music.playback.foothill.FootHillContextProvider contextProvider;
    private long currentPosition;
    private com.google.android.exoplayer2.decoder.DecoderCounters decoderCounters;
    private java.util.ArrayList<com.apple.android.music.playback.renderer.SVAudioBuffer> decoderInputBuffers;
    private int decoderOutputBitRate;
    private int decoderOutputBitsPerChannel;
    private java.util.ArrayList<java.nio.ByteBuffer> decoderOutputBuffers;
    private java.lang.String decoderOutputCodec;
    private int decoderOutputFormat;
    private int decoderOutputFramesPerPacket;
    private java.lang.String decoderOutputMimeType;
    private int decoderOutputNumOfChannels;
    private int decoderOutputSampleRate;
    private final com.google.android.exoplayer2.drm.appledrm.DrmManager drmManager;
    private com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher eventDispatcher;
    private boolean filledFirstBuffer;
    private long filledFirstBufferStartTimestampMs;
    private final com.google.android.exoplayer2.decoder.DecoderInputBuffer flagsOnlyBuffer;
    private final com.google.android.exoplayer2.FormatHolder formatHolder;
    private android.os.Handler handler;
    private int inputBufferIdx;
    private com.google.android.exoplayer2.Format inputFormat;
    private boolean inputStreamReceivedEOS;
    private com.google.android.exoplayer2.ExoPlaybackException internalErrorException;
    private boolean internalErrorHandlingInProgress;
    private boolean isSoundCheckEnabled;
    private com.apple.android.music.playback.renderer.SVAudioRendererObserver observer;
    private com.google.android.exoplayer2.Format oldInputFormat;
    private int outputBufferIdx;
    private long outputBufferTs;
    private boolean outputStreamChanged;
    private boolean outputStreamReceivedEOS;
    private float pendingVolume;
    private boolean reconfigurationInProgress;
    private boolean reconfigureOutputBuffers;
    private boolean renderedFirstFrame;
    private long renderedFirstFrameStartTimestampMs;
    private com.apple.android.music.playback.processors.PremResampleAudioProcessor resamplingAudioProcessor;
    private float soundCheckGain;
    private int underrunCounter;
    private com.apple.android.music.playback.player.VocalAttenuationStateProvider vocalAttenuationStateProvider;
    private com.apple.android.music.playback.processors.VocalsAudioProcessor vocalsAudioProcessor;

    /* JADX INFO: compiled from: MusicApp */
    public static class SVAudioRendererException extends java.lang.Exception {
        public SVAudioRendererException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    static {
            lb.a r0 = Oc.c.h()
            java.lang.String r0 = r0.c()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "Rivian"
            java.lang.String r1 = r3.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 0
            boolean r0 = Gj.A.F(r0, r1, r2)
            if (r0 == 0) goto L26
            r0 = -16
            goto L28
        L26:
            r0 = -14
        L28:
            com.apple.android.music.playback.renderer.SVAudioRendererV2.TARGET_LOUDNESS_LUFS = r0
            return
    }

    public SVAudioRendererV2(android.content.Context r18, int r19, com.apple.android.music.playback.renderer.SVAudioRendererObserver r20, com.google.android.exoplayer2.audio.AudioCapabilities r21, android.os.Handler r22, com.google.android.exoplayer2.audio.AudioRendererEventListener r23, com.apple.android.music.playback.foothill.FootHillContextProvider r24, com.google.android.exoplayer2.drm.appledrm.DrmManager r25) {
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r25
            r5 = 1
            r0.<init>(r5)
            r6 = 1065353216(0x3f800000, float:1.0)
            r0.pendingVolume = r6
            android.content.Context r7 = r18.getApplicationContext()
            r0.context = r7
            r0.audioRendererId = r1
            r0.observer = r2
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r7 = new com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher
            r8 = r22
            r9 = r23
            r7.<init>(r8, r9)
            r0.eventDispatcher = r7
            r7 = 0
            r0.currentPosition = r7
            com.google.android.exoplayer2.FormatHolder r9 = new com.google.android.exoplayer2.FormatHolder
            r9.<init>()
            r0.formatHolder = r9
            r9 = r24
            r0.contextProvider = r9
            r9 = 64
            java.nio.ByteBuffer r9 = java.nio.ByteBuffer.allocateDirect(r9)
            r0.audioSpecificInfo = r9
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 5
            r9.<init>(r10)
            r0.decoderInputBuffers = r9
            r9 = 0
            r11 = r9
        L48:
            if (r11 >= r10) goto L58
            com.apple.android.music.playback.renderer.SVAudioBuffer r12 = new com.apple.android.music.playback.renderer.SVAudioBuffer
            r13 = 5760(0x1680, float:8.071E-42)
            r12.<init>(r13)
            java.util.ArrayList<com.apple.android.music.playback.renderer.SVAudioBuffer> r13 = r0.decoderInputBuffers
            r13.add(r11, r12)
            int r11 = r11 + r5
            goto L48
        L58:
            r0.inputBufferIdx = r9
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r10 = new com.google.android.exoplayer2.decoder.DecoderInputBuffer
            r10.<init>(r9)
            r0.flagsOnlyBuffer = r10
            com.google.android.exoplayer2.decoder.DecoderCounters r10 = new com.google.android.exoplayer2.decoder.DecoderCounters
            r10.<init>()
            r0.decoderCounters = r10
            r0.inputStreamReceivedEOS = r9
            r0.outputStreamReceivedEOS = r9
            r0.outputStreamChanged = r9
            r0.reconfigurationInProgress = r9
            r0.reconfigureOutputBuffers = r9
            ta.a r10 = new ta.a
            r10.<init>(r1)
            r0.audioCodec = r10
            r10.setObserver(r2)
            r1 = 0
            r0.appCryptoInfo = r1
            r2 = -1
            r0.audioSessionId = r2
            com.apple.android.music.util.AudioDeviceCapabilities r10 = com.apple.android.music.util.AudioDeviceCapabilities.f51055a
            java.lang.String r13 = "SM-G920"
            java.lang.String r14 = "SM-G925"
            java.lang.String r11 = "SM-A810"
            java.lang.String r12 = "SM-G890"
            java.lang.String r15 = "SM-G928"
            java.lang.String r16 = "SM-N920"
            java.lang.String[] r10 = new java.lang.String[]{r11, r12, r13, r14, r15, r16}
            r11 = r9
        L95:
            r12 = 6
            if (r11 >= r12) goto Lab
            r12 = r10[r11]
            java.lang.String r13 = android.os.Build.MODEL
            java.lang.String r14 = "MODEL"
            kotlin.jvm.internal.l.f(r13, r14)
            boolean r12 = Gj.A.F(r13, r12, r5)
            if (r12 == 0) goto La9
            r5 = r9
            goto Lab
        La9:
            int r11 = r11 + r5
            goto L95
        Lab:
            r0.tag()
            com.google.android.exoplayer2.audio.AudioProcessor[] r10 = r0.createAudioProcessors()
            r0.audioProcessors = r10
            com.google.android.exoplayer2.audio.DefaultAudioSink r11 = new com.google.android.exoplayer2.audio.DefaultAudioSink
            r11.<init>(r3, r10, r5, r9)
            r0.audioSink = r11
            r11.setListener(r0)
            r0.audioCapabilities = r3
            r0.internalErrorException = r1
            r0.internalErrorHandlingInProgress = r9
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 8
            r1.<init>(r3)
            r0.decoderOutputBuffers = r1
            r0.outputBufferIdx = r2
            r0.outputBufferTs = r7
            r0.allowPositionDiscontinuity = r9
            r0.decoderOutputSampleRate = r9
            r0.decoderOutputNumOfChannels = r9
            r0.decoderOutputFormat = r9
            r0.decoderOutputFramesPerPacket = r9
            r0.decoderOutputBitsPerChannel = r9
            java.lang.String r1 = ""
            r0.decoderOutputMimeType = r1
            r0.decoderOutputCodec = r1
            r0.decoderOutputBitRate = r9
            r0.soundCheckGain = r6
            r0.isSoundCheckEnabled = r9
            r0.drmManager = r4
            r4.addLicenseKeyListener(r0)
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.renderedFirstFrameStartTimestampMs = r1
            r0.filledFirstBufferStartTimestampMs = r1
            r0.underrunCounter = r9
            r0.tag()
            return
    }

    private void LOGD(java.lang.String r1) {
            r0 = this;
            return
    }

    private void broadcastAudioSessionId(int r3) {
            r2 = this;
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION"
            r0.<init>(r1)
            java.lang.String r1 = "android.media.extra.AUDIO_SESSION"
            r0.putExtra(r1, r3)
            android.content.Context r3 = r2.context
            java.lang.String r3 = r3.getPackageName()
            java.lang.String r1 = "android.media.extra.PACKAGE_NAME"
            r0.putExtra(r1, r3)
            android.content.Context r2 = r2.context
            r2.sendBroadcast(r0)
            return
    }

    private boolean changesDecoderOutput(com.google.android.exoplayer2.Format r6) {
            r5 = this;
            java.lang.String r0 = r6.sampleMimeType
            java.lang.String r1 = ""
            if (r0 == 0) goto L7
            goto L8
        L7:
            r0 = r1
        L8:
            java.lang.String r2 = r6.codecs
            if (r2 == 0) goto Ld
            r1 = r2
        Ld:
            int r2 = r6.sampleRate
            r3 = -1
            if (r2 == r3) goto L16
            int r4 = r5.decoderOutputSampleRate
            if (r2 != r4) goto L37
        L16:
            int r2 = r6.channelCount
            if (r2 == r3) goto L1e
            int r3 = r5.decoderOutputNumOfChannels
            if (r2 != r3) goto L37
        L1e:
            int r6 = r6.bitDepth
            int r2 = r5.decoderOutputBitsPerChannel
            if (r6 != r2) goto L37
            java.lang.String r6 = r5.decoderOutputMimeType
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L37
            java.lang.String r5 = r5.decoderOutputCodec
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L35
            goto L37
        L35:
            r5 = 0
            return r5
        L37:
            r5 = 1
            return r5
    }

    private java.lang.String composeAudioStreamInformationMessage() {
            r8 = this;
            com.google.android.exoplayer2.Format r0 = r8.inputFormat
            java.lang.String r1 = "inputFormat: "
            if (r0 == 0) goto L18
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            com.google.android.exoplayer2.Format r1 = r8.inputFormat
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = r0.toString()
        L18:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = " outputFormat: sampleRate[ "
            r0.<init>(r2)
            int r2 = r8.decoderOutputSampleRate
            r0.append(r2)
            java.lang.String r2 = " ] numOfChannels[ "
            r0.append(r2)
            int r2 = r8.decoderOutputNumOfChannels
            r0.append(r2)
            java.lang.String r2 = " ] framesPerPacket[ "
            r0.append(r2)
            int r2 = r8.decoderOutputFramesPerPacket
            r0.append(r2)
            java.lang.String r2 = " ] outputFormat[ "
            r0.append(r2)
            int r2 = r8.decoderOutputFormat
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r8.appCryptoInfo
            if (r2 == 0) goto Le8
            int r3 = r2.protectionType
            r4 = 3
            java.lang.String r5 = " hash: "
            r6 = 0
            if (r3 != r4) goto L87
            byte[] r2 = r2.data1
            if (r2 == 0) goto L58
            int r3 = r2.length
            goto L59
        L58:
            r3 = r6
        L59:
            if (r2 == 0) goto L60
            int r2 = r2.hashCode()
            goto L61
        L60:
            r2 = r6
        L61:
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r8 = r8.appCryptoInfo
            byte[] r8 = r8.data2
            if (r8 == 0) goto L69
            int r4 = r8.length
            goto L6a
        L69:
            r4 = r6
        L6a:
            if (r8 == 0) goto L70
            int r6 = r8.hashCode()
        L70:
            java.lang.String r8 = " encryption: PROTECTION_TYPE_SUBSCRIPTION sinf1 len: "
            java.lang.String r7 = " sinf2 len: "
            java.lang.StringBuilder r8 = A.e.d(r8, r3, r5, r2, r7)
            r8.append(r4)
            r8.append(r5)
            r8.append(r6)
            java.lang.String r8 = r8.toString()
            goto Lea
        L87:
            r8 = 2
            if (r3 != r8) goto L9e
            byte[] r8 = r2.data1
            if (r8 == 0) goto L90
            int r2 = r8.length
            goto L91
        L90:
            r2 = r6
        L91:
            if (r8 == 0) goto L97
            int r6 = r8.hashCode()
        L97:
            java.lang.String r8 = " encryption: PROTECTION_TYPE_PURCHASE_DP_INFO dpInfo len: "
            java.lang.String r8 = J3.r.d(r2, r6, r8, r5)
            goto Lea
        L9e:
            r8 = 6
            if (r3 != r8) goto Lb5
            byte[] r8 = r2.data1
            if (r8 == 0) goto La7
            int r2 = r8.length
            goto La8
        La7:
            r2 = r6
        La8:
            if (r8 == 0) goto Lae
            int r6 = r8.hashCode()
        Lae:
            java.lang.String r8 = " encryption: PROTECTION_TYPE_PURCHASE_SINF dpInfo len: "
            java.lang.String r8 = J3.r.d(r2, r6, r8, r5)
            goto Lea
        Lb5:
            r8 = 5
            java.lang.String r4 = " keyHash: "
            if (r3 != r8) goto Lce
            byte[] r8 = r2.data1
            if (r8 == 0) goto Lc0
            int r2 = r8.length
            goto Lc1
        Lc0:
            r2 = r6
        Lc1:
            if (r8 == 0) goto Lc7
            int r6 = r8.hashCode()
        Lc7:
            java.lang.String r8 = " encryption: PROTECTION_TYPE_PASTIS_TS keyLen: "
            java.lang.String r8 = J3.r.d(r2, r6, r8, r4)
            goto Lea
        Lce:
            r8 = 7
            if (r3 != r8) goto Le5
            byte[] r8 = r2.data1
            if (r8 == 0) goto Ld7
            int r2 = r8.length
            goto Ld8
        Ld7:
            r2 = r6
        Ld8:
            if (r8 == 0) goto Lde
            int r6 = r8.hashCode()
        Lde:
            java.lang.String r8 = " encryption: PROTECTION_TYPE_PASTIS_FMP4 keyLen: "
            java.lang.String r8 = J3.r.d(r2, r6, r8, r4)
            goto Lea
        Le5:
            java.lang.String r8 = " encryption: "
            goto Lea
        Le8:
            java.lang.String r8 = " encryption: NONE"
        Lea:
            java.lang.String r8 = J3.C1334e.a(r1, r0, r8)
            return r8
    }

    private boolean consumeDecoderOutputBuffers() {
            r9 = this;
            boolean r0 = r9.reconfigurationInProgress
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r9.reconfigureOutputBuffers
            if (r0 == 0) goto Ld
            r9.tag()
            return r1
        Ld:
            int r0 = r9.outputBufferIdx
            r2 = -1
            if (r0 == r2) goto L2d
            java.util.ArrayList<java.nio.ByteBuffer> r3 = r9.decoderOutputBuffers
            java.lang.Object r0 = r3.get(r0)
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            boolean r0 = r0.hasRemaining()
            if (r0 != 0) goto L21
            goto L2d
        L21:
            java.util.ArrayList<java.nio.ByteBuffer> r0 = r9.decoderOutputBuffers
            int r3 = r9.outputBufferIdx
            java.lang.Object r0 = r0.get(r3)
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
        L2b:
            r3 = r1
            goto L62
        L2d:
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r9.audioCodec
            com.apple.android.music.renderer.javanative.SVBuffer r0 = r0.bufferToBeRendered()
            if (r0 == 0) goto L60
            int r3 = r0.id()
            r9.outputBufferIdx = r3
            long r3 = r0.ts()
            r9.outputBufferTs = r3
            boolean r3 = r0.outputStreamChanged()
            r9.outputStreamChanged = r3
            boolean r3 = r0.isEOS()
            java.util.ArrayList<java.nio.ByteBuffer> r4 = r9.decoderOutputBuffers
            int r5 = r9.outputBufferIdx
            java.lang.Object r4 = r4.get(r5)
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            if (r4 == 0) goto L5e
            int r0 = r0.occupancy()
            r4.limit(r0)
        L5e:
            r0 = r4
            goto L62
        L60:
            r0 = 0
            goto L2b
        L62:
            java.lang.String r4 = "consumeDecoderOutputBuffers() id: "
            if (r0 != 0) goto L77
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            int r2 = r9.audioRendererId
            java.lang.String r3 = " no buffers to be consumed"
            java.lang.String r0 = G8.m.b(r2, r3, r0)
            r9.LOGD(r0)
            return r1
        L77:
            r5 = 1
            int r6 = r0.limit()     // Catch: java.lang.Throwable -> L133
            if (r6 <= 0) goto Lcf
            com.google.android.exoplayer2.audio.AudioSink r6 = r9.audioSink     // Catch: java.lang.Throwable -> L133
            long r7 = r9.outputBufferTs     // Catch: java.lang.Throwable -> L133
            boolean r6 = r6.handleBuffer(r0, r7)     // Catch: java.lang.Throwable -> L133
            if (r6 == 0) goto L9d
            r9.tag()     // Catch: java.lang.Throwable -> L133
            r0.position()     // Catch: java.lang.Throwable -> L133
            com.apple.android.music.playback.renderer.SVAudioCodec r4 = r9.audioCodec     // Catch: java.lang.Throwable -> L133
            int r6 = r9.outputBufferIdx     // Catch: java.lang.Throwable -> L133
            r4.bufferConsumed(r6)     // Catch: java.lang.Throwable -> L133
            r0.clear()     // Catch: java.lang.Throwable -> L133
            r9.maybeNotifyFirstDecodedBuffer()     // Catch: java.lang.Throwable -> L133
        L9b:
            r0 = r5
            goto Le3
        L9d:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L133
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L133
            int r4 = r9.audioRendererId     // Catch: java.lang.Throwable -> L133
            r6.append(r4)     // Catch: java.lang.Throwable -> L133
            java.lang.String r4 = " NOT FULLY CONSUMED bufferId: "
            r6.append(r4)     // Catch: java.lang.Throwable -> L133
            int r4 = r9.outputBufferIdx     // Catch: java.lang.Throwable -> L133
            r6.append(r4)     // Catch: java.lang.Throwable -> L133
            java.lang.String r4 = " ts: "
            r6.append(r4)     // Catch: java.lang.Throwable -> L133
            long r7 = r9.outputBufferTs     // Catch: java.lang.Throwable -> L133
            r6.append(r7)     // Catch: java.lang.Throwable -> L133
            java.lang.String r4 = " position: "
            r6.append(r4)     // Catch: java.lang.Throwable -> L133
            int r0 = r0.position()     // Catch: java.lang.Throwable -> L133
            r6.append(r0)     // Catch: java.lang.Throwable -> L133
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L133
            r9.LOGD(r0)     // Catch: java.lang.Throwable -> L133
            goto Le2
        Lcf:
            if (r3 == 0) goto Le2
            r9.tag()     // Catch: java.lang.Throwable -> L133
            r0.position()     // Catch: java.lang.Throwable -> L133
            com.apple.android.music.playback.renderer.SVAudioCodec r4 = r9.audioCodec     // Catch: java.lang.Throwable -> L133
            int r6 = r9.outputBufferIdx     // Catch: java.lang.Throwable -> L133
            r4.bufferConsumed(r6)     // Catch: java.lang.Throwable -> L133
            r0.clear()     // Catch: java.lang.Throwable -> L133
            goto L9b
        Le2:
            r0 = r1
        Le3:
            boolean r4 = r9.inputStreamReceivedEOS     // Catch: java.lang.Throwable -> L133
            if (r4 == 0) goto Led
            boolean r4 = r9.outputStreamChanged     // Catch: java.lang.Throwable -> L133
            if (r4 == 0) goto Led
            r4 = r5
            goto Lee
        Led:
            r4 = r1
        Lee:
            boolean r6 = r9.reconfigurationInProgress     // Catch: java.lang.Throwable -> L133
            if (r6 == 0) goto Lf7
            boolean r6 = r9.outputStreamChanged     // Catch: java.lang.Throwable -> L133
            if (r6 == 0) goto Lf7
            r1 = r5
        Lf7:
            if (r3 == 0) goto L110
            r9.tag()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L110 java.lang.Throwable -> L133 java.lang.Throwable -> L133
            com.google.android.exoplayer2.FormatHolder r3 = r9.formatHolder     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L110 java.lang.Throwable -> L133 java.lang.Throwable -> L133
            com.google.android.exoplayer2.Format r3 = r3.format     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L110 java.lang.Throwable -> L133 java.lang.Throwable -> L133
            com.google.android.exoplayer2.Format.toLogString(r3)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L110 java.lang.Throwable -> L133 java.lang.Throwable -> L133
            com.google.android.exoplayer2.FormatHolder r3 = r9.formatHolder     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L110 java.lang.Throwable -> L133 java.lang.Throwable -> L133
            com.google.android.exoplayer2.Format r3 = r3.format     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L110 java.lang.Throwable -> L133 java.lang.Throwable -> L133
            r9.initializeAudioSink(r3)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L110 java.lang.Throwable -> L133 java.lang.Throwable -> L133
            boolean r3 = r9.inputStreamReceivedEOS     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L110 java.lang.Throwable -> L133 java.lang.Throwable -> L133
            if (r3 == 0) goto L110
            r9.outputStreamReceivedEOS = r5     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L110 java.lang.Throwable -> L133 java.lang.Throwable -> L133
        L110:
            boolean r3 = r9.inputStreamReceivedEOS     // Catch: java.lang.Throwable -> L133 java.lang.Throwable -> L133
            if (r3 == 0) goto L11c
            boolean r3 = r9.outputStreamReceivedEOS     // Catch: java.lang.Throwable -> L133 java.lang.Throwable -> L133
            if (r3 == 0) goto L11c
            r9.tag()     // Catch: java.lang.Throwable -> L133 java.lang.Throwable -> L133
            r1 = r5
        L11c:
            if (r0 == 0) goto L131
            if (r4 != 0) goto L122
            if (r1 == 0) goto L131
        L122:
            r9.tag()     // Catch: java.lang.Throwable -> L133 java.lang.Throwable -> L133
            com.google.android.exoplayer2.audio.AudioSink r0 = r9.audioSink     // Catch: java.lang.Throwable -> L133 java.lang.Throwable -> L133
            r0.playToEndOfStream()     // Catch: java.lang.Throwable -> L133 java.lang.Throwable -> L133
            if (r1 == 0) goto L131
            r9.tag()     // Catch: java.lang.Throwable -> L133 java.lang.Throwable -> L133
            r9.reconfigureOutputBuffers = r5     // Catch: java.lang.Throwable -> L133 java.lang.Throwable -> L133
        L131:
            r9.outputBufferIdx = r2     // Catch: java.lang.Throwable -> L133 java.lang.Throwable -> L133
        L133:
            return r5
    }

    private void consumeFromInputStream() throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
        L0:
            r4.signalPendingInternalError()
            boolean r0 = r4.inputStreamReceivedEOS
            if (r0 == 0) goto Lb
            r4.tag()
            return
        Lb:
            boolean r0 = r4.reconfigurationInProgress
            if (r0 == 0) goto L13
            r4.tag()
            return
        L13:
            java.util.ArrayList<com.apple.android.music.playback.renderer.SVAudioBuffer> r0 = r4.decoderInputBuffers
            int r1 = r4.inputBufferIdx
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.playback.renderer.SVAudioBuffer r0 = (com.apple.android.music.playback.renderer.SVAudioBuffer) r0
            boolean r1 = r0.isWaitingToBeProcessed()
            java.lang.String r2 = "consumeFromInputStream() nextBufferIdx: "
            if (r1 == 0) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            int r1 = r4.inputBufferIdx
            java.lang.String r2 = " IS WAITING TO BE PROCESSED"
            java.lang.String r0 = G8.m.b(r1, r2, r0)
            r4.LOGD(r0)
            return
        L36:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            int r2 = r4.inputBufferIdx
            java.lang.String r3 = " IS AVAILABLE"
            java.lang.String r1 = G8.m.b(r2, r3, r1)
            r4.LOGD(r1)
            com.google.android.exoplayer2.FormatHolder r1 = r4.formatHolder
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r0.buffer()
            r3 = 0
            int r1 = r4.readSource(r1, r2, r3)
            r2 = -5
            if (r1 == r2) goto L70
            r2 = -4
            if (r1 == r2) goto L69
            r0 = -3
            if (r1 == r0) goto L65
            r0 = -1
            if (r1 == r0) goto L61
            r4.tag()
            goto L0
        L61:
            r4.tag()
            goto L0
        L65:
            r4.tag()
            return
        L69:
            r4.maybeNotifyRenderedFirstFrame(r0)
            r4.decodeAudioBuffer(r0)
            goto L0
        L70:
            r4.tag()
            com.google.android.exoplayer2.FormatHolder r0 = r4.formatHolder
            com.google.android.exoplayer2.Format r0 = r0.format
            com.google.android.exoplayer2.Format.toLogString(r0)
            com.google.android.exoplayer2.Format r0 = r4.inputFormat
            com.google.android.exoplayer2.FormatHolder r1 = r4.formatHolder
            com.google.android.exoplayer2.Format r1 = r1.format
            boolean r0 = com.apple.android.music.playback.util.AudioRendererUtil.equalsFormatForReconfiguration(r0, r1)
            if (r0 != 0) goto L0
            r4.tag()
            com.google.android.exoplayer2.Format r0 = r4.inputFormat
            java.util.Objects.toString(r0)
            com.google.android.exoplayer2.FormatHolder r0 = r4.formatHolder
            com.google.android.exoplayer2.Format r0 = r0.format
            java.util.Objects.toString(r0)
            com.google.android.exoplayer2.FormatHolder r0 = r4.formatHolder
            com.google.android.exoplayer2.Format r0 = r0.format
            r4.updateAudioSpecificInfo(r0)
            com.google.android.exoplayer2.FormatHolder r0 = r4.formatHolder
            com.google.android.exoplayer2.Format r0 = r0.format
            r4.setAudioFormat(r0)
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r4.audioCodec
            com.google.android.exoplayer2.Format r1 = r4.inputFormat
            java.nio.ByteBuffer r2 = r4.audioSpecificInfo
            r3 = 1
            r0.enqueueAudioConfigurationChange(r1, r3, r2)
            r4.reconfigurationInProgress = r3
            goto L0
    }

    private com.google.android.exoplayer2.audio.AudioProcessor[] createAudioProcessors() {
            r3 = this;
            r0 = 0
            com.apple.android.music.playback.player.VocalAttenuationStateProvider$Companion r1 = com.apple.android.music.playback.player.VocalAttenuationStateProvider.Companion
            boolean r1 = r1.isDeviceSupported()
            if (r1 == 0) goto L22
            com.apple.android.music.playback.processors.PremResampleAudioProcessor r1 = new com.apple.android.music.playback.processors.PremResampleAudioProcessor
            r1.<init>()
            r3.resamplingAudioProcessor = r1
            com.apple.android.music.playback.processors.VocalsAudioProcessor r1 = new com.apple.android.music.playback.processors.VocalsAudioProcessor
            r1.<init>()
            r3.vocalsAudioProcessor = r1
            com.apple.android.music.playback.processors.PremResampleAudioProcessor r3 = r3.resamplingAudioProcessor
            r2 = 2
            com.google.android.exoplayer2.audio.AudioProcessor[] r2 = new com.google.android.exoplayer2.audio.AudioProcessor[r2]
            r2[r0] = r3
            r3 = 1
            r2[r3] = r1
            return r2
        L22:
            com.google.android.exoplayer2.audio.AudioProcessor[] r3 = new com.google.android.exoplayer2.audio.AudioProcessor[r0]
            return r3
    }

    private java.nio.ByteBuffer[] createOutputBuffers(com.google.android.exoplayer2.Format r7) {
            r6 = this;
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r6.audioCodec
            int r0 = r0.framesPerPacket()
            r6.decoderOutputFramesPerPacket = r0
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r6.audioCodec
            int r0 = r0.samplingRate()
            r6.decoderOutputSampleRate = r0
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r6.audioCodec
            int r0 = r0.numberOfChannels()
            r6.decoderOutputNumOfChannels = r0
            r6.tag()
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r6.audioCodec
            int r0 = r0.outputFormat()
            r6.decoderOutputFormat = r0
            r6.tag()
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r6.audioCodec
            r0.bitsPerChannel()
            int r0 = r7.bitDepth
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r6.audioCodec
            int r0 = r0.bitsPerChannel()
            r6.decoderOutputBitsPerChannel = r0
            java.lang.String r0 = r7.sampleMimeType
            java.lang.String r1 = ""
            if (r0 == 0) goto L3c
            goto L3d
        L3c:
            r0 = r1
        L3d:
            r6.decoderOutputMimeType = r0
            java.lang.String r0 = r7.codecs
            if (r0 == 0) goto L44
            r1 = r0
        L44:
            r6.decoderOutputCodec = r1
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r6.audioCodec
            int r0 = r0.samplingRate()
            int r0 = r0 * 16
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r6.audioCodec
            int r1 = r1.numberOfChannels()
            int r1 = r1 * r0
            r6.decoderOutputBitRate = r1
            int r0 = r6.decoderOutputFramesPerPacket
            int r0 = r0 * 1000
            int r1 = r6.decoderOutputSampleRate
            int r0 = r0 / r1
            java.lang.String r1 = "audio/mp4a-latm"
            java.lang.String r2 = r7.sampleMimeType
            r1.equals(r2)
            java.lang.String r1 = "audio/alac"
            java.lang.String r7 = r7.sampleMimeType
            boolean r7 = r1.equals(r7)
            r1 = 8
            if (r7 == 0) goto L85
            r2 = 4632233691727265792(0x4049000000000000, double:50.0)
            double r4 = (double) r0
            double r2 = r2 / r4
            double r2 = java.lang.Math.ceil(r2)
            int r7 = (int) r2
            int r0 = r6.decoderOutputFramesPerPacket
            int r7 = r7 * r0
            int r0 = r6.decoderOutputNumOfChannels
            int r2 = r6.decoderOutputBitsPerChannel
            int r0 = r0 * r2
            int r0 = r0 / r1
            int r0 = r0 * r7
            goto L8e
        L85:
            int r7 = r6.decoderOutputNumOfChannels
            int r7 = r7 * 4
            int r0 = r6.decoderOutputFramesPerPacket
            int r7 = r7 * r0
            int r0 = r7 * 2
        L8e:
            r6.tag()
            java.nio.ByteBuffer[] r6 = new java.nio.ByteBuffer[r1]
            r7 = 0
        L94:
            if (r7 >= r1) goto L9f
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocateDirect(r0)
            r6[r7] = r2
            int r7 = r7 + 1
            goto L94
        L9f:
            return r6
    }

    private com.google.android.exoplayer2.ExoPlaybackException createRendererException(java.lang.String r2, int r3, int r4) {
            r1 = this;
            r0 = -41
            if (r3 == r0) goto L17
            r0 = -40
            if (r3 == r0) goto L17
            switch(r3) {
                case -28: goto L11;
                case -27: goto L11;
                case -26: goto L11;
                case -25: goto L11;
                case -24: goto L11;
                case -23: goto L11;
                case -22: goto L11;
                case -21: goto L11;
                case -20: goto L11;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.playback.model.AudioRendererException r0 = new com.apple.android.music.playback.model.AudioRendererException
            r0.<init>(r2, r3, r4)
            goto L24
        L11:
            com.apple.android.music.playback.model.DrmException r0 = new com.apple.android.music.playback.model.DrmException
            r0.<init>(r3, r4, r2)
            goto L24
        L17:
            java.lang.String r3 = r1.composeAudioStreamInformationMessage()
            java.lang.String r2 = A.c.d(r2, r3)
            com.apple.android.music.playback.model.AudioRendererDecoderException r0 = new com.apple.android.music.playback.model.AudioRendererDecoderException
            r0.<init>(r2)
        L24:
            int r1 = r1.getIndex()
            r2 = 0
            r3 = 4
            com.google.android.exoplayer2.ExoPlaybackException r1 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r0, r1, r2, r3)
            return r1
    }

    private void decodeAudioBuffer(com.apple.android.music.playback.renderer.SVAudioBuffer r17) {
            r16 = this;
            r0 = r16
            r1 = r17
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r1.buffer()
            boolean r2 = r2.isEndOfStream()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L1f
            r0.tag()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r1.buffer()
            java.nio.ByteBuffer r2 = r2.data
            r2.position()
            r0.inputStreamReceivedEOS = r4
            goto L4a
        L1f:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r1.buffer()
            boolean r2 = r2.isDecodeOnly()
            if (r2 == 0) goto L4a
            r0.tag()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r1.buffer()
            long r4 = r2.timeUs
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r0.decoderCounters
            int r0 = r0.inputBufferCount
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r1.buffer()
            java.nio.ByteBuffer r0 = r0.data
            r0.position()
            r1.setWaitingToBeProcessed(r3)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r1.buffer()
            r0.clear()
            return
        L4a:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r1.buffer()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r2.appCryptoInfo
            if (r2 == 0) goto L73
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r1.buffer()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r2.appCryptoInfo
            boolean r2 = r2.hasValidKeys()
            if (r2 != 0) goto L5f
            goto L73
        L5f:
            com.google.android.exoplayer2.drm.appledrm.DrmManager r2 = r0.drmManager
            java.lang.String r5 = new java.lang.String
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r6 = r1.buffer()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r6 = r6.appCryptoInfo
            byte[] r6 = r6.data1
            r5.<init>(r6)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r2.obtainNewLicense(r5)
            goto L74
        L73:
            r2 = 0
        L74:
            if (r2 == 0) goto L94
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r5 = r1.buffer()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r5 = r5.appCryptoInfo
            java.lang.String r6 = r2.getKey()
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r6 = r6.getBytes(r7)
            r5.data1 = r6
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r5 = r1.buffer()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r5 = r5.appCryptoInfo
            boolean r6 = r2.isOffline()
            r5.persistentKey = r6
        L94:
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r5 = r0.appCryptoInfo
            if (r5 == 0) goto La4
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r6 = r1.buffer()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r6 = r6.appCryptoInfo
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto Lc1
        La4:
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r5 = new com.google.android.exoplayer2.appleextersion.AppCryptoInfo
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r6 = r1.buffer()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r6 = r6.appCryptoInfo
            r5.<init>(r6)
            r0.appCryptoInfo = r5
            boolean r5 = r5.hasValidKeys()
            if (r5 == 0) goto Lc1
            r0.tag()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r5 = r0.appCryptoInfo
            int r6 = r5.protectionType
            r0.enqueueDecryptData(r5)
        Lc1:
            com.google.android.exoplayer2.decoder.DecoderCounters r5 = r0.decoderCounters
            int r6 = r5.inputBufferCount
            int r6 = r6 + r4
            r5.inputBufferCount = r6
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r5 = r1.buffer()
            long r5 = r5.timeUs
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r7
            com.google.android.exoplayer2.decoder.DecoderCounters r7 = r0.decoderCounters
            int r7 = r7.inputBufferCount
            long r12 = (long) r7
            r1.setWaitingToBeProcessed(r4)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "decodeAudioBuffer() id: "
            r7.<init>(r8)
            int r8 = r0.audioRendererId
            r7.append(r8)
            java.lang.String r8 = " bufferIdx: "
            r7.append(r8)
            int r8 = r0.inputBufferIdx
            r7.append(r8)
            java.lang.String r8 = " bufferTs: "
            r7.append(r8)
            r7.append(r5)
            java.lang.String r5 = " seqNum: "
            java.lang.String r6 = " size: "
            J3.B.c(r7, r5, r12, r6)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r8 = r1.buffer()
            java.nio.ByteBuffer r8 = r8.data
            int r8 = r8.position()
            r7.append(r8)
            java.lang.String r8 = " isEOS: "
            r7.append(r8)
            boolean r9 = r0.inputStreamReceivedEOS
            r7.append(r9)
            java.lang.String r9 = " replacedBufferKey: "
            r7.append(r9)
            if (r2 == 0) goto L11d
            r3 = r4
        L11d:
            r7.append(r3)
            java.lang.String r2 = r7.toString()
            r0.LOGD(r2)
            r2 = r8
            com.apple.android.music.playback.renderer.SVAudioCodec r8 = r0.audioCodec
            int r9 = r0.inputBufferIdx
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r3 = r1.buffer()
            long r10 = r3.timeUs
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r3 = r1.buffer()
            java.nio.ByteBuffer r14 = r3.data
            boolean r15 = r0.inputStreamReceivedEOS
            int r3 = r8.enqueueSample(r9, r10, r12, r14, r15)
            if (r3 == 0) goto L154
            r0.tag()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r1.buffer()
            java.nio.ByteBuffer r1 = r1.data
            r1.position()
            int r1 = r0.inputBufferIdx
            int r1 = r1 + r4
            int r1 = r1 % 5
            r0.inputBufferIdx = r1
            return
        L154:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "decodeAudioBuffer() SUCCESS pushing buffer bufferIdx: "
            r3.<init>(r7)
            int r7 = r0.inputBufferIdx
            r3.append(r7)
            java.lang.String r7 = " ts: "
            r3.append(r7)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r7 = r1.buffer()
            long r7 = r7.timeUs
            r3.append(r7)
            J3.B.c(r3, r5, r12, r6)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r1.buffer()
            java.nio.ByteBuffer r1 = r1.data
            int r1 = r1.position()
            r3.append(r1)
            r3.append(r2)
            boolean r1 = r0.inputStreamReceivedEOS
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r0.LOGD(r1)
            int r1 = r0.inputBufferIdx
            int r1 = r1 + r4
            int r1 = r1 % 5
            r0.inputBufferIdx = r1
            return
    }

    private void enqueueDecryptData(com.google.android.exoplayer2.appleextersion.AppCryptoInfo r8) {
            r7 = this;
            com.apple.android.music.playback.foothill.FootHillContextProvider r0 = r7.contextProvider
            int r6 = r0.contextIdentitifer()
            int r2 = r8.protectionType
            r0 = 3
            if (r2 != r0) goto L16
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r7.audioCodec
            byte[] r3 = r8.data1
            byte[] r4 = r8.data2
            r5 = 0
            r1.enqueueDecryptData(r2, r3, r4, r5, r6)
            return
        L16:
            r0 = 2
            if (r2 == r0) goto L48
            r0 = 6
            if (r2 != r0) goto L1d
            goto L48
        L1d:
            r0 = 5
            if (r2 == r0) goto L2d
            r0 = 7
            if (r2 != r0) goto L24
            goto L2d
        L24:
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r7.audioCodec
            r4 = 0
            r5 = 0
            r3 = 0
            r1.enqueueDecryptData(r2, r3, r4, r5, r6)
            return
        L2d:
            byte[] r0 = r8.data1
            if (r0 != 0) goto L35
            r7.tag()
            goto L3b
        L35:
            r7.tag()
            byte[] r0 = r8.data1
            int r0 = r0.length
        L3b:
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r7.audioCodec
            int r2 = r8.protectionType
            byte[] r3 = r8.data1
            r4 = 0
            boolean r5 = r8.persistentKey
            r1.enqueueDecryptData(r2, r3, r4, r5, r6)
            return
        L48:
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r7.audioCodec
            byte[] r3 = r8.data1
            r7 = 0
            byte[] r4 = new byte[r7]
            r5 = 0
            r1.enqueueDecryptData(r2, r3, r4, r5, r6)
            return
    }

    private void enqueueDecryptDataReplacement(com.google.android.exoplayer2.appleextersion.AppCryptoInfo r10, com.google.android.exoplayer2.appleextersion.AppCryptoInfo r11) {
            r9 = this;
            int r0 = r9.audioRendererId
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r9.audioCodec
            int r1 = r1.state()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "enqueueDecryptDataReplacement() for RendererId: %d, audioCodecState: %d"
            java.lang.String.format(r1, r0)
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r9.audioCodec
            int r0 = r0.state()
            if (r0 == 0) goto L91
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r9.audioCodec
            int r0 = r0.state()
            r1 = 1
            if (r0 != r1) goto L2b
            goto L91
        L2b:
            com.apple.android.music.playback.foothill.FootHillContextProvider r0 = r9.contextProvider
            int r8 = r0.contextIdentitifer()
            int r2 = r10.protectionType
            r0 = 3
            if (r2 != r0) goto L45
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r9.audioCodec
            byte[] r3 = r10.data1
            byte[] r4 = r10.data2
            byte[] r5 = r11.data1
            byte[] r6 = r11.data2
            r7 = 0
            r1.enqueueDecryptDataReplacement(r2, r3, r4, r5, r6, r7, r8)
            return
        L45:
            r0 = 2
            if (r2 == r0) goto L82
            r0 = 6
            if (r2 != r0) goto L4c
            goto L82
        L4c:
            r0 = 5
            if (r2 == r0) goto L62
            r0 = 7
            if (r2 != r0) goto L53
            goto L62
        L53:
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r9.audioCodec
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r9 = r9.appCryptoInfo
            int r2 = r9.protectionType
            r6 = 0
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1.enqueueDecryptDataReplacement(r2, r3, r4, r5, r6, r7, r8)
            return
        L62:
            byte[] r0 = r10.data1
            if (r0 != 0) goto L6a
            r9.tag()
            goto L72
        L6a:
            r9.tag()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r9.appCryptoInfo
            byte[] r0 = r0.data1
            int r0 = r0.length
        L72:
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r9.audioCodec
            int r2 = r10.protectionType
            byte[] r3 = r10.data1
            byte[] r5 = r11.data1
            r6 = 0
            boolean r7 = r10.persistentKey
            r4 = 0
            r1.enqueueDecryptDataReplacement(r2, r3, r4, r5, r6, r7, r8)
            return
        L82:
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r9.audioCodec
            byte[] r3 = r10.data1
            r9 = 0
            byte[] r4 = new byte[r9]
            byte[] r5 = r11.data1
            byte[] r6 = new byte[r9]
            r7 = 0
            r1.enqueueDecryptDataReplacement(r2, r3, r4, r5, r6, r7, r8)
        L91:
            return
    }

    private void initializeAudioCodec(com.google.android.exoplayer2.Format r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            if (r5 == 0) goto L1b
            int r0 = r5.maxInputSize
            r1 = 5760(0x1680, float:8.071E-42)
            if (r0 <= r1) goto L1b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Format max input size is over 5k "
            r0.<init>(r1)
            int r1 = r5.maxInputSize
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            p080dc.c.b(r0)
        L1b:
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r4.audioCodec
            int r0 = r0.state()
            if (r0 != 0) goto L71
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r4.audioCodec
            java.nio.ByteBuffer r1 = r4.audioSpecificInfo
            com.apple.android.music.renderer.javanative.SVError r0 = r0.init(r5, r1)
            if (r0 == 0) goto L33
            int r1 = r0.errorCode()
            if (r1 == 0) goto L55
        L33:
            com.apple.android.music.playback.model.AudioRendererException r1 = new com.apple.android.music.playback.model.AudioRendererException
            java.lang.String r2 = r0.errorDescription()
            int r3 = r0.errorCode()
            int r0 = r0.componentErrorCode()
            r1.<init>(r2, r3, r0)
            int r0 = r4.getIndex()
            int r2 = r4.supportsFormat(r5)
            com.google.android.exoplayer2.ExoPlaybackException r0 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r1, r0, r5, r2)
            r4.internalErrorException = r0
            r4.signalPendingInternalError()
        L55:
            boolean r0 = r4.requiresOutputBuffers()
            if (r0 == 0) goto L70
            java.nio.ByteBuffer[] r5 = r4.createOutputBuffers(r5)
            r4.registerOutputBuffers(r5)
            java.util.ArrayList<java.nio.ByteBuffer> r0 = r4.decoderOutputBuffers
            r0.clear()
            java.util.ArrayList<java.nio.ByteBuffer> r4 = r4.decoderOutputBuffers
            java.util.List r5 = java.util.Arrays.asList(r5)
            r4.addAll(r5)
        L70:
            return
        L71:
            boolean r0 = r4.changesDecoderOutput(r5)
            r1 = 1
            if (r0 == 0) goto L83
            r4.tag()
            int r0 = r5.sampleRate
            r5.toString()
            r4.reconfigurationInProgress = r1
            goto L89
        L83:
            r4.tag()
            java.util.Objects.toString(r5)
        L89:
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r4.audioCodec
            java.nio.ByteBuffer r4 = r4.audioSpecificInfo
            r0.enqueueAudioConfigurationChange(r5, r1, r4)
            return
    }

    private void initializeAudioSink(com.google.android.exoplayer2.Format r13) throws com.google.android.exoplayer2.ExoPlaybackException {
            r12 = this;
            r12.tag()
            com.google.android.exoplayer2.Format.toLogString(r13)
            r1 = 2
            int r0 = r13.encoderDelay     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            r2 = 0
            int r0 = java.lang.Math.max(r0, r2)     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            int r3 = r13.encoderPadding     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            int r11 = java.lang.Math.max(r3, r2)     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            if (r0 != 0) goto L22
            java.lang.String r2 = "audio/mp4a-latm"
            java.lang.String r3 = r13.sampleMimeType     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            boolean r2 = r2.equals(r3)     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            if (r2 == 0) goto L22
            r0 = 2112(0x840, float:2.96E-42)
        L22:
            r10 = r0
            goto L26
        L24:
            r0 = move-exception
            goto L56
        L26:
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r12.audioCodec     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            int r0 = r0.bitsPerChannel()     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            r2 = 16
            if (r0 == r2) goto L38
            r2 = 24
            if (r0 == r2) goto L3e
            r2 = 32
            if (r0 == r2) goto L3a
        L38:
            r5 = r1
            goto L41
        L3a:
            r0 = 805306368(0x30000000, float:4.656613E-10)
        L3c:
            r5 = r0
            goto L41
        L3e:
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            goto L3c
        L41:
            com.google.android.exoplayer2.audio.AudioSink r4 = r12.audioSink     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            int r6 = r12.decoderOutputNumOfChannels     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            int r7 = r12.decoderOutputSampleRate     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            r8 = 0
            r9 = 0
            r4.configure(r5, r6, r7, r8, r9, r10, r11)     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            int r0 = r12.audioSessionId     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            if (r0 <= 0) goto L73
            com.google.android.exoplayer2.audio.AudioSink r2 = r12.audioSink     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            r2.setAudioSessionId(r0)     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L24
            goto L73
        L56:
            com.google.android.exoplayer2.Format.toLogString(r13)
            com.apple.android.music.playback.model.AudioRendererDecoderException r2 = new com.apple.android.music.playback.model.AudioRendererDecoderException
            java.lang.String r0 = r0.getMessage()
            r2.<init>(r0)
            int r0 = r12.getIndex()
            int r3 = r12.supportsFormat(r13)
            com.google.android.exoplayer2.ExoPlaybackException r0 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r2, r0, r13, r3)
            r12.internalErrorException = r0
            r12.signalPendingInternalError()
        L73:
            boolean r0 = r12.isSoundCheckEnabled
            if (r0 == 0) goto L8f
            float r0 = r13.loudness
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r12.setVolumeNormalizationFactor(r0)
            r12.tag()
            com.google.android.exoplayer2.Format.toLogString(r13)
            float r13 = r12.pendingVolume
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            r12.handleMessage(r1, r13)
        L8f:
            return
    }

    private void maybeNotifyFirstDecodedBuffer() {
            r1 = this;
            boolean r0 = r1.filledFirstBuffer
            if (r0 != 0) goto Lc
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = r1.eventDispatcher
            r0.filledFirstDecodedBuffer()
            r0 = 1
            r1.filledFirstBuffer = r0
        Lc:
            return
    }

    private void maybeNotifyRenderedFirstFrame(com.apple.android.music.playback.renderer.SVAudioBuffer r3) {
            r2 = this;
            boolean r0 = r2.renderedFirstFrame
            if (r0 != 0) goto L18
            r2.tag()
            r2.tag()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r3 = r3.buffer()
            long r0 = r3.timeUs
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r3 = r2.eventDispatcher
            r3.renderedFirstFrame()
            r3 = 1
            r2.renderedFirstFrame = r3
        L18:
            return
    }

    private static void printBytes(byte[] r2, int r3, int r4) {
            int r0 = r2.length
            if (r0 <= r4) goto L17
        L3:
            if (r3 >= r4) goto L17
            r0 = r2[r3]
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "%02x"
            java.lang.String.format(r1, r0)
            int r3 = r3 + 1
            goto L3
        L17:
            return
    }

    private void registerOutputBuffers(java.nio.ByteBuffer... r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            int r0 = r2.length
            if (r0 <= 0) goto Lb
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r1.audioCodec
            r1.registerOutputBuffers(r2)
            return
        Lb:
            r1.tag()
            return
    }

    private void reportToCrashlytics(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.playback.renderer.SVAudioRendererV2$SVAudioRendererException r0 = new com.apple.android.music.playback.renderer.SVAudioRendererV2$SVAudioRendererException
            r0.<init>(r1)
            p080dc.c.c(r0)
            return
    }

    private boolean requiresOutputBuffers() {
            r5 = this;
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r5.audioCodec
            int r0 = r0.samplingRate()
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r5.audioCodec
            int r1 = r1.numberOfChannels()
            com.apple.android.music.playback.renderer.SVAudioCodec r2 = r5.audioCodec
            int r2 = r2.outputFormat()
            com.apple.android.music.playback.renderer.SVAudioCodec r3 = r5.audioCodec
            boolean r3 = r3.requiresOutputBuffers()
            if (r3 != 0) goto L28
            int r4 = r5.decoderOutputSampleRate
            if (r0 != r4) goto L28
            int r0 = r5.decoderOutputNumOfChannels
            if (r1 != r0) goto L28
            int r0 = r5.decoderOutputFormat
            if (r2 == r0) goto L27
            goto L28
        L27:
            return r3
        L28:
            r5.tag()
            r5 = 1
            return r5
    }

    private void setAudioFormat(com.google.android.exoplayer2.Format r3) {
            r2 = this;
            com.google.android.exoplayer2.Format r0 = r2.inputFormat
            r2.oldInputFormat = r0
            r2.inputFormat = r3
            r2.tag()
            com.google.android.exoplayer2.Format r3 = r2.inputFormat
            java.lang.String r0 = r3.f52480id
            java.lang.String r0 = r3.containerMimeType
            java.lang.String r0 = r3.sampleMimeType
            java.lang.String r0 = r3.codecs
            int r0 = r3.maxInputSize
            int r0 = r3.encoderDelay
            int r3 = r3.encoderPadding
            com.google.android.exoplayer2.source.SampleStream r3 = r2.getStream()
            boolean r0 = r3 instanceof com.apple.android.music.playback.player.mediasource.ProtectedSampleStream
            if (r0 == 0) goto L2c
            com.apple.android.music.playback.player.mediasource.ProtectedSampleStream r3 = (com.apple.android.music.playback.player.mediasource.ProtectedSampleStream) r3
            com.apple.android.music.playback.model.MediaAssetInfo r3 = r3.getAssetInfo()
            long r0 = r3.getPeriodId()
            goto L2e
        L2c:
            r0 = 0
        L2e:
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r3 = r2.eventDispatcher
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            com.google.android.exoplayer2.Format r2 = r2.inputFormat
            r3.inputFormatChanged(r0, r2)
            return
    }

    private void setVolumeNormalizationFactor(java.lang.Float r2) {
            r1 = this;
            float r0 = r2.floatValue()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L16
            float r2 = r2.floatValue()
            int r0 = com.apple.android.music.playback.renderer.SVAudioRendererV2.TARGET_LOUDNESS_LUFS
            float r0 = (float) r0
            float r2 = com.apple.android.music.playback.util.AudioRendererUtil.calculateVolumeFromLoudness(r2, r0)
            goto L18
        L16:
            r2 = 1065353216(0x3f800000, float:1.0)
        L18:
            r1.tag()
            r1.soundCheckGain = r2
            return
    }

    private void signalInternalErrorIfNeeded(com.apple.android.music.renderer.javanative.SVError r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            if (r4 == 0) goto L3f
            int r0 = r4.errorCode()
            if (r0 == 0) goto L3f
            int r0 = r4.errorCode()
            r1 = -2
            if (r0 != r1) goto L10
            goto L3f
        L10:
            boolean r0 = r3.internalErrorHandlingInProgress
            if (r0 != 0) goto L3f
            com.google.android.exoplayer2.ExoPlaybackException r0 = r3.internalErrorException
            if (r0 == 0) goto L19
            goto L3f
        L19:
            r0 = 1
            r3.internalErrorHandlingInProgress = r0
            com.apple.android.music.playback.model.AudioRendererException r0 = new com.apple.android.music.playback.model.AudioRendererException
            java.lang.String r1 = r4.errorDescription()
            int r2 = r4.errorCode()
            int r4 = r4.componentErrorCode()
            r0.<init>(r1, r2, r4)
            int r4 = r3.getIndex()
            r1 = 0
            r2 = 4
            com.google.android.exoplayer2.ExoPlaybackException r4 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r0, r4, r1, r2)
            r3.internalErrorException = r4
            p080dc.c.c(r4)
            com.google.android.exoplayer2.ExoPlaybackException r3 = r3.internalErrorException
            throw r3
        L3f:
            return
    }

    private void signalPendingInternalError() throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            boolean r0 = r2.internalErrorHandlingInProgress
            if (r0 != 0) goto L12
            com.google.android.exoplayer2.ExoPlaybackException r0 = r2.internalErrorException
            if (r0 != 0) goto L9
            goto L12
        L9:
            r1 = 1
            r2.internalErrorHandlingInProgress = r1
            p080dc.c.c(r0)
            com.google.android.exoplayer2.ExoPlaybackException r2 = r2.internalErrorException
            throw r2
        L12:
            return
    }

    private java.lang.String tag() {
            r5 = this;
            com.google.android.exoplayer2.Format r0 = r5.inputFormat
            java.lang.String r1 = " "
            java.lang.String r2 = ":"
            if (r0 == 0) goto L39
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            com.google.android.exoplayer2.Format r3 = r5.inputFormat
            int r3 = r3.sampleRate
            r0.append(r3)
            r0.append(r2)
            com.google.android.exoplayer2.Format r3 = r5.inputFormat
            int r3 = r3.bitDepth
            r0.append(r3)
            r0.append(r2)
            com.google.android.exoplayer2.Format r3 = r5.inputFormat
            int r3 = r3.channelCount
            r0.append(r3)
            r0.append(r2)
            java.nio.ByteBuffer r3 = r5.audioSpecificInfo
            int r3 = r3.position()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            goto L3b
        L39:
            java.lang.String r0 = ""
        L3b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = com.apple.android.music.playback.renderer.SVAudioRendererV2.TAG
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = r5.name()
            r3.append(r4)
            r3.append(r1)
            int r1 = r5.getIndex()
            r3.append(r1)
            r3.append(r2)
            int r5 = r5.audioRendererId
            java.lang.String r5 = G8.m.b(r5, r0, r3)
            return r5
    }

    private void updateAudioSpecificInfo(com.google.android.exoplayer2.Format r4) {
            r3 = this;
            java.nio.ByteBuffer r0 = r3.audioSpecificInfo
            r0.clear()
            java.util.List<byte[]> r4 = r4.initializationData
            java.util.Iterator r4 = r4.iterator()
        Lb:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r4.next()
            byte[] r0 = (byte[]) r0
            java.nio.ByteBuffer r1 = r3.audioSpecificInfo
            r1.put(r0)
            goto Lb
        L1d:
            java.nio.ByteBuffer r4 = r3.audioSpecificInfo
            int r4 = r4.position()
            r0 = 0
        L24:
            if (r0 >= r4) goto L3f
            r3.tag()
            java.nio.ByteBuffer r1 = r3.audioSpecificInfo
            byte r1 = r1.get(r0)
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "%02x"
            java.lang.String.format(r2, r1)
            int r0 = r0 + 1
            goto L24
        L3f:
            return
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioConsumptionObserver
    public void bufferToBeFilled(int r4) {
            r3 = this;
            android.os.Handler r0 = r3.handler
            r1 = 1
            r2 = 0
            android.os.Message r4 = r0.obtainMessage(r1, r4, r2)
            android.os.Handler r3 = r3.handler
            r3.sendMessage(r4)
            return
    }

    public void destroy() {
            r1 = this;
            r1.tag()
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r1.audioCodec
            if (r0 == 0) goto L12
            r0.stop()
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r1.audioCodec
            r0.destroy()
            r0 = 0
            r1.audioCodec = r0
        L12:
            return
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioConsumptionObserver
    public void endOfStream() {
            r0 = this;
            return
    }

    public com.google.android.exoplayer2.audio.AudioProcessor[] getAudioProcessors() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r0.audioProcessors
            return r0
    }

    public int getAudioRendererId() {
            r0 = this;
            int r0 = r0.audioRendererId
            return r0
    }

    public int getAudioSessionId() {
            r0 = this;
            int r0 = r0.audioSessionId
            return r0
    }

    public int getBitDepth() {
            r0 = this;
            int r0 = r0.decoderOutputBitsPerChannel
            return r0
    }

    public int getBitRate() {
            r0 = this;
            int r0 = r0.decoderOutputBitRate
            return r0
    }

    public java.lang.String getCodec() {
            r0 = this;
            java.lang.String r0 = r0.decoderOutputCodec
            return r0
    }

    public java.lang.String getCodecMimeType() {
            r0 = this;
            java.lang.String r0 = r0.decoderOutputMimeType
            return r0
    }

    public com.google.android.exoplayer2.Format getInputFormat() {
            r0 = this;
            com.google.android.exoplayer2.Format r0 = r0.inputFormat
            return r0
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    public com.google.android.exoplayer2.util.MediaClock getMediaClock() {
            r0 = this;
            return r0
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public com.google.android.exoplayer2.PlaybackParameters getPlaybackParameters() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            com.google.android.exoplayer2.PlaybackParameters r0 = r0.getPlaybackParameters()
            return r0
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
            r5 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r5.audioSink
            boolean r1 = r5.isEnded()
            long r0 = r0.getCurrentPositionUs(r1)
            java.lang.String r2 = "getPositionUs() audioSinkPosition: "
            java.lang.String r3 = " currentPosition: "
            java.lang.StringBuilder r2 = H.C1151a.g(r0, r2, r3)
            long r3 = r5.currentPosition
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r5.LOGD(r2)
            r2 = -9223372036854775808
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L34
            boolean r2 = r5.allowPositionDiscontinuity
            if (r2 == 0) goto L29
            goto L2f
        L29:
            long r2 = r5.currentPosition
            long r0 = java.lang.Math.max(r2, r0)
        L2f:
            r5.currentPosition = r0
            r0 = 0
            r5.allowPositionDiscontinuity = r0
        L34:
            long r0 = r5.currentPosition
            return r0
    }

    public int getSampleRate() {
            r0 = this;
            int r0 = r0.decoderOutputSampleRate
            return r0
    }

    public com.apple.android.music.playback.processors.VocalsAudioProcessor getVocalsAudioProcessor() {
            r0 = this;
            com.apple.android.music.playback.processors.VocalsAudioProcessor r0 = r0.vocalsAudioProcessor
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioConsumptionObserver
    public void handleErrorNotification(int r3, java.lang.String r4, int r5) {
            r2 = this;
            android.os.Handler r0 = r2.handler
            r1 = 3
            android.os.Message r3 = r0.obtainMessage(r1, r3, r5, r4)
            android.os.Handler r2 = r2.handler
            r2.sendMessage(r3)
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int r2, java.lang.Object r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            r1.tag()
            r0 = 2
            if (r2 == r0) goto L2a
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r2 == r0) goto Lb
            goto L44
        Lb:
            r1.tag()
            java.util.Objects.toString(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            r1.isSoundCheckEnabled = r2
            com.google.android.exoplayer2.Format r2 = r1.inputFormat
            if (r2 == 0) goto L20
            float r2 = r2.loudness
            goto L22
        L20:
            r2 = 2143289344(0x7fc00000, float:NaN)
        L22:
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r1.setVolumeNormalizationFactor(r2)
            goto L44
        L2a:
            r1.tag()
            java.util.Objects.toString(r3)
            java.lang.Float r3 = (java.lang.Float) r3
            float r2 = r3.floatValue()
            r1.pendingVolume = r2
            boolean r3 = r1.isSoundCheckEnabled
            if (r3 == 0) goto L3f
            float r3 = r1.soundCheckGain
            float r2 = r2 * r3
        L3f:
            com.google.android.exoplayer2.audio.AudioSink r3 = r1.audioSink
            r3.setVolume(r2)
        L44:
            r1.signalPendingInternalError()
            return
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r5) {
            r4 = this;
            int r0 = r5.what
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L19
            r3 = 3
            if (r0 == r3) goto La
            return r1
        La:
            java.lang.Object r0 = r5.obj
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r5.arg1
            int r5 = r5.arg2
            com.google.android.exoplayer2.ExoPlaybackException r5 = r4.createRendererException(r0, r1, r5)
            r4.internalErrorException = r5
            return r2
        L19:
            int r5 = r5.arg1
            java.util.ArrayList<com.apple.android.music.playback.renderer.SVAudioBuffer> r0 = r4.decoderInputBuffers
            java.lang.Object r5 = r0.get(r5)
            com.apple.android.music.playback.renderer.SVAudioBuffer r5 = (com.apple.android.music.playback.renderer.SVAudioBuffer) r5
            boolean r0 = r4.inputStreamReceivedEOS
            if (r0 == 0) goto L34
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r5.buffer()
            boolean r0 = r0.isEndOfStream()
            if (r0 == 0) goto L34
            r4.tag()
        L34:
            r5.setWaitingToBeProcessed(r1)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r5.buffer()
            r4.clear()
            return r2
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void invalidatePeriodId(com.google.android.exoplayer2.source.SampleStream r1, long r2) {
            r0 = this;
            r0.tag()
            boolean r0 = r1 instanceof com.apple.android.music.playback.player.mediasource.ProtectedSampleStream
            if (r0 == 0) goto L10
            com.apple.android.music.playback.player.mediasource.ProtectedSampleStream r1 = (com.apple.android.music.playback.player.mediasource.ProtectedSampleStream) r1
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r1.getAssetInfo()
            r0.setPeriodId(r2)
        L10:
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
            r1 = this;
            boolean r0 = r1.inputStreamReceivedEOS
            if (r0 == 0) goto L12
            boolean r0 = r1.outputStreamReceivedEOS
            if (r0 == 0) goto L12
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            boolean r1 = r1.hasPendingData()
            if (r1 != 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
            r7 = this;
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r7.audioCodec
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r0.hasPendingData()
            com.google.android.exoplayer2.audio.AudioSink r2 = r7.audioSink
            boolean r2 = r2.hasPendingData()
            com.google.android.exoplayer2.Format r3 = r7.inputFormat
            r4 = 1
            if (r3 == 0) goto L17
            r3 = r4
            goto L18
        L17:
            r3 = r1
        L18:
            boolean r5 = r7.isSourceReady()
            if (r0 != 0) goto L24
            if (r2 != 0) goto L24
            if (r3 == 0) goto L25
            if (r5 == 0) goto L25
        L24:
            r1 = r4
        L25:
            if (r1 != 0) goto L62
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "isReady() id: "
            r4.<init>(r6)
            int r6 = r7.audioRendererId
            r4.append(r6)
            java.lang.String r6 = " audioCodecHasData: "
            r4.append(r6)
            r4.append(r0)
            java.lang.String r0 = " audioSinkHasData: "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = " hasValidInputFormat: "
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = " sourceIsReady: "
            r4.append(r0)
            r4.append(r5)
            java.lang.String r0 = " isReady: "
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = r4.toString()
            r7.LOGD(r0)
        L62:
            return r1
    }

    public java.lang.String name() {
            r1 = this;
            com.apple.android.music.playback.renderer.SVAudioCodec r1 = r1.audioCodec
            java.lang.String r0 = "null"
            if (r1 != 0) goto L7
            return r0
        L7:
            java.lang.String r1 = r1.name()     // Catch: java.lang.Exception -> Lc
            return r1
        Lc:
            return r0
    }

    public void notifyStreamChanged() {
            r6 = this;
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = r6.eventDispatcher
            long r2 = android.os.SystemClock.elapsedRealtime()
            r4 = -1
            java.lang.String r1 = "SVAudioCodec"
            r0.decoderInitialized(r1, r2, r4)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
    public void onAudioSessionId(int r2) {
            r1 = this;
            r1.tag()
            if (r2 <= 0) goto Lf
            int r0 = r1.audioSessionId
            if (r0 == r2) goto Lf
            r1.tag()
            r1.broadcastAudioSessionId(r2)
        Lf:
            r1.audioSessionId = r2
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
    public void onDeviceWithLowerSampleRate(int r1, int r2) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = r0.eventDispatcher
            r0.onDeviceWithLowerSampleRate(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
            r5 = this;
            r5.tag()
            r0 = 0
            r5.renderedFirstFrame = r0
            r5.filledFirstBuffer = r0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.renderedFirstFrameStartTimestampMs = r1
            r5.filledFirstBufferStartTimestampMs = r1
            com.google.android.exoplayer2.decoder.DecoderCounters r1 = r5.decoderCounters
            r1.inputBufferCount = r0
            r1 = 0
            r5.appCryptoInfo = r1
            r5.internalErrorException = r1
            r5.internalErrorHandlingInProgress = r0
            com.apple.android.music.playback.renderer.SVAudioCodec r2 = r5.audioCodec
            r2.reset()
            com.google.android.exoplayer2.audio.AudioSink r2 = r5.audioSink
            r2.reset()
            r2 = r0
        L27:
            java.util.ArrayList<com.apple.android.music.playback.renderer.SVAudioBuffer> r3 = r5.decoderInputBuffers
            int r3 = r3.size()
            if (r2 >= r3) goto L3d
            java.util.ArrayList<com.apple.android.music.playback.renderer.SVAudioBuffer> r3 = r5.decoderInputBuffers
            java.lang.Object r3 = r3.get(r2)
            com.apple.android.music.playback.renderer.SVAudioBuffer r3 = (com.apple.android.music.playback.renderer.SVAudioBuffer) r3
            r3.reset()
            int r2 = r2 + 1
            goto L27
        L3d:
            r2 = r0
        L3e:
            java.util.ArrayList<java.nio.ByteBuffer> r3 = r5.decoderOutputBuffers
            int r3 = r3.size()
            if (r2 >= r3) goto L54
            java.util.ArrayList<java.nio.ByteBuffer> r3 = r5.decoderOutputBuffers
            java.lang.Object r3 = r3.get(r2)
            java.nio.ByteBuffer r3 = (java.nio.ByteBuffer) r3
            r3.clear()
            int r2 = r2 + 1
            goto L3e
        L54:
            r5.reconfigurationInProgress = r0
            r5.inputStreamReceivedEOS = r0
            r5.outputStreamReceivedEOS = r0
            r5.outputStreamChanged = r0
            r5.inputBufferIdx = r0
            android.os.Handler r2 = r5.handler
            if (r2 == 0) goto L65
            r2.removeCallbacksAndMessages(r1)
        L65:
            r5.handler = r1
            r2 = 0
            r5.currentPosition = r2
            r5.allowPositionDiscontinuity = r0
            r4 = -1
            r5.outputBufferIdx = r4
            r5.outputBufferTs = r2
            r5.inputFormat = r1
            r5.decoderOutputSampleRate = r0
            r5.decoderOutputNumOfChannels = r0
            r5.decoderOutputFormat = r0
            r5.decoderOutputFramesPerPacket = r0
            r5.decoderOutputBitRate = r0
            com.google.android.exoplayer2.FormatHolder r0 = r5.formatHolder
            r0.format = r1
            r0 = 1065353216(0x3f800000, float:1.0)
            r5.pendingVolume = r0
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onEnabled(boolean r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            r1.tag()
            r1.signalPendingInternalError()
            android.os.Handler r2 = r1.handler
            if (r2 != 0) goto L15
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.myLooper()
            r2.<init>(r0, r1)
            r1.handler = r2
        L15:
            int r2 = r1.audioSessionId
            if (r2 > 0) goto L2d
            android.content.Context r2 = r1.context
            int r2 = com.google.android.exoplayer2.C.generateAudioSessionIdV21(r2)
            r0 = -1
            if (r2 != r0) goto L23
            goto L2d
        L23:
            com.google.android.exoplayer2.audio.AudioSink r0 = r1.audioSink
            r0.setAudioSessionId(r2)
            r1.broadcastAudioSessionId(r2)
            r1.audioSessionId = r2
        L2d:
            com.apple.android.music.playback.renderer.SVAudioCodec r2 = r1.audioCodec
            if (r2 != 0) goto L42
            r1.tag()
            int r2 = r1.audioRendererId
            ta.a r0 = new ta.a
            r0.<init>(r2)
            r1.audioCodec = r0
            com.apple.android.music.playback.renderer.SVAudioRendererObserver r1 = r1.observer
            r0.setObserver(r1)
        L42:
            return
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener
    public void onKeyRefreshed(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r7) {
            r6 = this;
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r7.getPreviousLicenseKeyData()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r1 = r6.appCryptoInfo
            if (r1 == 0) goto L73
            if (r0 != 0) goto Lb
            goto L73
        Lb:
            byte[] r1 = r1.data1
            java.lang.String r2 = r0.getKey()
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r2 = r2.getBytes(r3)
            boolean r1 = java.util.Arrays.equals(r1, r2)
            int r2 = r6.audioRendererId
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r5 = r6.appCryptoInfo
            byte[] r5 = r5.data1
            int r5 = java.util.Arrays.hashCode(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r0 = r0.getKey()
            byte[] r0 = r0.getBytes()
            int r0 = java.util.Arrays.hashCode(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r4, r5, r0, r7}
            java.lang.String r2 = "onKeyRefreshed() for RendererId: %d, isKeyEqual: %b, with matchingHashCodes: oldKey=%d currentRendererKeyToBeReplaced=%d, keyData: %s"
            java.lang.String.format(r2, r0)
            if (r1 == 0) goto L73
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = new com.google.android.exoplayer2.appleextersion.AppCryptoInfo
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r1 = r6.appCryptoInfo
            r0.<init>(r1)
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r1 = new com.google.android.exoplayer2.appleextersion.AppCryptoInfo
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r6.appCryptoInfo
            r1.<init>(r2)
            java.lang.String r2 = r7.getKey()
            byte[] r2 = r2.getBytes(r3)
            r1.data1 = r2
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r6.appCryptoInfo
            java.lang.String r7 = r7.getKey()
            byte[] r7 = r7.getBytes(r3)
            r2.data1 = r7
            r6.enqueueDecryptDataReplacement(r0, r1)
        L73:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
    public void onPositionDiscontinuity() {
            r1 = this;
            r1.tag()
            boolean r0 = r1.reconfigurationInProgress
            if (r0 == 0) goto La
            r1.tag()
        La:
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long r3, boolean r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            r2.tag()
            r2.signalPendingInternalError()
            r5 = 0
            r2.renderedFirstFrame = r5
            r2.filledFirstBuffer = r5
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.renderedFirstFrameStartTimestampMs = r0
            r2.filledFirstBufferStartTimestampMs = r0
            r2.currentPosition = r3
            r3 = 1
            r2.allowPositionDiscontinuity = r3
            r3 = -1
            r2.outputBufferIdx = r3
            r3 = 0
            r2.outputBufferTs = r3
            com.google.android.exoplayer2.audio.AudioSink r3 = r2.audioSink
            r3.flush()
            com.apple.android.music.playback.renderer.SVAudioCodec r3 = r2.audioCodec
            com.apple.android.music.renderer.javanative.SVError r3 = r3.discardData()
            r4 = 0
            r2.appCryptoInfo = r4
            r2.signalInternalErrorIfNeeded(r3)
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onReset() {
            r1 = this;
            r1.tag()
            super.onReset()     // Catch: java.lang.Throwable -> Lc
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.reset()
            return
        Lc:
            r0 = move-exception
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.reset()
            throw r0
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStarted() throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            r2.tag()
            r2.signalPendingInternalError()
            r0 = 0
            r2.inputStreamReceivedEOS = r0
            r2.outputStreamReceivedEOS = r0
            r2.outputStreamChanged = r0
            com.google.android.exoplayer2.Format r0 = r2.inputFormat
            if (r0 != 0) goto L15
            r2.tag()
            return
        L15:
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r2.audioCodec
            com.apple.android.music.renderer.javanative.SVError r0 = r0.start()
            com.google.android.exoplayer2.audio.AudioSink r1 = r2.audioSink
            r1.play()
            r2.signalInternalErrorIfNeeded(r0)
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStopped() throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            r2.tag()
            r2.signalPendingInternalError()
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r2.audioCodec
            com.apple.android.music.renderer.javanative.SVError r0 = r0.pause()
            com.google.android.exoplayer2.audio.AudioSink r1 = r2.audioSink
            r1.pause()
            r2.signalInternalErrorIfNeeded(r0)
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStreamChanged(com.google.android.exoplayer2.Format[] r1, long r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            r0.tag()
            int r1 = r1.length
            r0.notifyStreamChanged()
            r1 = 0
            r0.renderedFirstFrame = r1
            r0.filledFirstBuffer = r1
            r0.signalPendingInternalError()
            int r2 = r0.underrunCounter
            if (r2 <= 0) goto L40
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Underrun count: "
            r2.<init>(r3)
            int r3 = r0.underrunCounter
            r2.append(r3)
            java.lang.String r3 = " format: "
            r2.append(r3)
            com.google.android.exoplayer2.Format r3 = r0.inputFormat
            if (r3 != 0) goto L2b
            java.lang.String r3 = "null"
            goto L2f
        L2b:
            java.lang.String r3 = r3.toString()
        L2f:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.apple.android.music.playback.renderer.SVAudioRendererV2$SVAudioRendererException r3 = new com.apple.android.music.playback.renderer.SVAudioRendererV2$SVAudioRendererException
            r3.<init>(r2)
            p080dc.c.c(r3)
            r0.underrunCounter = r1
        L40:
            r0.inputStreamReceivedEOS = r1
            r0.outputStreamReceivedEOS = r1
            r0.outputStreamChanged = r1
            r1 = 0
            r0.appCryptoInfo = r1
            r0.inputFormat = r1
            com.google.android.exoplayer2.FormatHolder r0 = r0.formatHolder
            r0.format = r1
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
    public void onUnderrun(int r1, long r2, long r4) {
            r0 = this;
            r0.tag()
            boolean r1 = r0.reconfigurationInProgress
            r2 = 1
            if (r1 == 0) goto Ld
            r0.tag()
            r0.reconfigureOutputBuffers = r2
        Ld:
            int r1 = r0.underrunCounter
            int r1 = r1 + r2
            r0.underrunCounter = r1
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long r5, long r7) throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "render() id: "
            r0.<init>(r1)
            int r2 = r4.audioRendererId
            r0.append(r2)
            java.lang.String r2 = " positionMs: "
            r0.append(r2)
            r2 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r2
            r0.append(r5)
            java.lang.String r5 = " elapsedRealtimeMs: "
            r0.append(r5)
            long r7 = r7 / r2
            r0.append(r7)
            java.lang.String r5 = r0.toString()
            r4.LOGD(r5)
            long r5 = r4.renderedFirstFrameStartTimestampMs
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L3c
            boolean r5 = r4.renderedFirstFrame
            if (r5 != 0) goto L3c
            long r5 = android.os.SystemClock.elapsedRealtime()
            r4.renderedFirstFrameStartTimestampMs = r5
        L3c:
            long r5 = r4.filledFirstBufferStartTimestampMs
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L4c
            boolean r5 = r4.filledFirstBuffer
            if (r5 != 0) goto L4c
            long r5 = android.os.SystemClock.elapsedRealtime()
            r4.filledFirstBufferStartTimestampMs = r5
        L4c:
            com.google.android.exoplayer2.Format r5 = r4.inputFormat
            r6 = 2
            r7 = 1
            if (r5 != 0) goto Lc6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r1)
            int r8 = r4.audioRendererId
            java.lang.String r0 = " read from sample source until we get a audioStream format"
            java.lang.String r5 = G8.m.b(r8, r0, r5)
            r4.LOGD(r5)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r5 = r4.flagsOnlyBuffer
            r5.clear()
            com.google.android.exoplayer2.FormatHolder r5 = r4.formatHolder
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r8 = r4.flagsOnlyBuffer
            int r5 = r4.readSource(r5, r8, r7)
            r8 = -5
            if (r5 != r8) goto Lae
            com.google.android.exoplayer2.FormatHolder r5 = r4.formatHolder
            com.google.android.exoplayer2.Format r5 = r5.format
            r4.tag()
            com.google.android.exoplayer2.Format.toLogString(r5)
            r4.updateAudioSpecificInfo(r5)
            com.apple.android.music.playback.renderer.SVAudioCodec r8 = r4.audioCodec
            if (r8 == 0) goto L86
            r4.initializeAudioCodec(r5)
        L86:
            com.google.android.exoplayer2.audio.AudioSink r8 = r4.audioSink
            if (r8 == 0) goto L96
            r4.initializeAudioSink(r5)
            com.google.android.exoplayer2.audio.AudioSink r8 = r4.audioSink
            int r0 = r4.getAudioSessionId()
            r8.setAudioSessionId(r0)
        L96:
            r4.setAudioFormat(r5)
            int r5 = r4.getState()
            if (r5 != r6) goto Lc6
            com.apple.android.music.playback.renderer.SVAudioCodec r5 = r4.audioCodec
            com.apple.android.music.renderer.javanative.SVError r5 = r5.start()
            com.google.android.exoplayer2.audio.AudioSink r8 = r4.audioSink
            r8.play()
            r4.signalInternalErrorIfNeeded(r5)
            goto Lc6
        Lae:
            r6 = -4
            if (r5 != r6) goto Lc2
            java.lang.String r5 = "render() RESULT_BUFFER_READ"
            r4.LOGD(r5)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r5 = r4.flagsOnlyBuffer
            boolean r5 = r5.isEndOfStream()
            com.google.android.exoplayer2.util.Assertions.checkState(r5)
            r4.inputStreamReceivedEOS = r7
            return
        Lc2:
            r4.tag()
            return
        Lc6:
            boolean r5 = r4.reconfigurationInProgress
            r8 = 0
            if (r5 == 0) goto L13b
            boolean r5 = r4.reconfigureOutputBuffers
            if (r5 == 0) goto L13b
            com.google.android.exoplayer2.audio.AudioSink r5 = r4.audioSink
            boolean r5 = r5.hasPendingData()
            if (r5 != 0) goto L13b
            r4.tag()
            com.apple.android.music.playback.renderer.SVAudioCodec r5 = r4.audioCodec
            int r5 = r5.state()
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r4.audioCodec
            r0.stop()
            com.apple.android.music.playback.renderer.SVAudioCodec r0 = r4.audioCodec
            r0.clearOutputBuffers()
            com.google.android.exoplayer2.audio.AudioSink r0 = r4.audioSink
            r0.reset()
            com.google.android.exoplayer2.Format r0 = r4.inputFormat
            r4.initializeAudioCodec(r0)
            boolean r0 = r4.requiresOutputBuffers()
            if (r0 == 0) goto L111
            com.google.android.exoplayer2.Format r0 = r4.inputFormat
            java.nio.ByteBuffer[] r0 = r4.createOutputBuffers(r0)
            r4.registerOutputBuffers(r0)
            java.util.ArrayList<java.nio.ByteBuffer> r1 = r4.decoderOutputBuffers
            r1.clear()
            java.util.ArrayList<java.nio.ByteBuffer> r1 = r4.decoderOutputBuffers
            java.util.List r0 = java.util.Arrays.asList(r0)
            r1.addAll(r0)
        L111:
            com.google.android.exoplayer2.Format r0 = r4.inputFormat
            r4.initializeAudioSink(r0)
            if (r5 != r6) goto L126
            com.apple.android.music.playback.renderer.SVAudioCodec r5 = r4.audioCodec
            com.apple.android.music.renderer.javanative.SVError r5 = r5.start()
            r4.signalInternalErrorIfNeeded(r5)
            com.google.android.exoplayer2.audio.AudioSink r5 = r4.audioSink
            r5.play()
        L126:
            r4.reconfigurationInProgress = r8
            r4.reconfigureOutputBuffers = r8
            r4.tag()
            r4.getPositionUs()
            boolean r5 = r4.renderedFirstFrame
            if (r5 == 0) goto L139
            boolean r5 = r4.filledFirstBuffer
            if (r5 == 0) goto L139
            goto L13a
        L139:
            r7 = r8
        L13a:
            r8 = r7
        L13b:
            r4.consumeDecoderOutputBuffers()
            r4.consumeFromInputStream()
            if (r8 == 0) goto L165
            java.lang.Exception r5 = new java.lang.Exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Reconfigure from format: "
            r6.<init>(r7)
            com.google.android.exoplayer2.Format r7 = r4.oldInputFormat
            r6.append(r7)
            java.lang.String r7 = " to format: "
            r6.append(r7)
            com.google.android.exoplayer2.Format r4 = r4.inputFormat
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            p080dc.c.c(r5)
        L165:
            return
    }

    public void resetEventDispatcher(android.os.Handler r2, com.google.android.exoplayer2.audio.AudioRendererEventListener r3) {
            r1 = this;
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = new com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher
            r0.<init>(r2, r3)
            r1.eventDispatcher = r0
            return
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            r0.setPlaybackParameters(r1)
            return
    }

    public void setVocalAttenuationStateProvider(com.apple.android.music.playback.player.VocalAttenuationStateProvider r2) {
            r1 = this;
            r1.vocalAttenuationStateProvider = r2
            com.apple.android.music.playback.player.VocalAttenuationStateProvider$Companion r0 = com.apple.android.music.playback.player.VocalAttenuationStateProvider.Companion
            boolean r0 = r0.isDeviceSupported()
            if (r0 == 0) goto L14
            com.apple.android.music.playback.processors.PremResampleAudioProcessor r0 = r1.resamplingAudioProcessor
            r0.setVocalAttenuationStateProvider(r2)
            com.apple.android.music.playback.processors.VocalsAudioProcessor r1 = r1.vocalsAudioProcessor
            r1.setVocalAttenuationStateProvider(r2)
        L14:
            return
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int supportsFormat(com.google.android.exoplayer2.Format r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            java.lang.String r0 = r4.sampleMimeType
            r3.tag()
            r3.signalPendingInternalError()
            boolean r0 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r0)
            java.lang.String r1 = "audio/mp4a-latm"
            java.lang.String r2 = r4.sampleMimeType
            boolean r1 = r1.equals(r2)
            java.lang.String r2 = "audio/alac"
            java.lang.String r4 = r4.sampleMimeType
            boolean r4 = r2.equals(r4)
            r2 = 0
            if (r0 == 0) goto L25
            if (r1 != 0) goto L23
            if (r4 == 0) goto L25
        L23:
            r4 = 4
            goto L26
        L25:
            r4 = r2
        L26:
            int r0 = com.google.android.exoplayer2.RendererCapabilities.create(r4, r2, r2)
            r3.tag()
            java.lang.Integer.toBinaryString(r4)
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioConsumptionObserver
    public void updatePlaybackPosition(long r1) {
            r0 = this;
            return
    }
}
