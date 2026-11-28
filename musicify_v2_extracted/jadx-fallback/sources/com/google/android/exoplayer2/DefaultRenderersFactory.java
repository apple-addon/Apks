package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultRenderersFactory implements com.google.android.exoplayer2.RenderersFactory {
    public static final long DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS = 5000;
    public static final int EXTENSION_RENDERER_MODE_OFF = 0;
    public static final int EXTENSION_RENDERER_MODE_ON = 1;
    public static final int EXTENSION_RENDERER_MODE_PREFER = 2;
    protected static final int MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY = 50;
    private static final java.lang.String TAG = "DefaultRenderersFactory";
    private long allowedVideoJoiningTimeMs;
    private final android.content.Context context;
    private com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> drmSessionManager;
    private boolean enableDecoderFallback;
    private int extensionRendererMode;
    private com.google.android.exoplayer2.mediacodec.MediaCodecSelector mediaCodecSelector;
    private boolean playClearSamplesWithoutKeys;
    private boolean shouldSuppressDrc;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ExtensionRendererMode {
    }

    public DefaultRenderersFactory(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            r2.context = r3
            r3 = 0
            r2.extensionRendererMode = r3
            r0 = 5000(0x1388, double:2.4703E-320)
            r2.allowedVideoJoiningTimeMs = r0
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r3 = com.google.android.exoplayer2.mediacodec.MediaCodecSelector.DEFAULT
            r2.mediaCodecSelector = r3
            return
    }

    @java.lang.Deprecated
    public DefaultRenderersFactory(android.content.Context r3, int r4) {
            r2 = this;
            r0 = 5000(0x1388, double:2.4703E-320)
            r2.<init>(r3, r4, r0)
            return
    }

    @java.lang.Deprecated
    public DefaultRenderersFactory(android.content.Context r7, int r8, long r9) {
            r6 = this;
            r2 = 0
            r0 = r6
            r1 = r7
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4)
            return
    }

    @java.lang.Deprecated
    public DefaultRenderersFactory(android.content.Context r2, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    @java.lang.Deprecated
    public DefaultRenderersFactory(android.content.Context r7, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r8, int r9) {
            r6 = this;
            r4 = 5000(0x1388, double:2.4703E-320)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4)
            return
    }

    @java.lang.Deprecated
    public DefaultRenderersFactory(android.content.Context r1, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2, int r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.context = r1
            r0.extensionRendererMode = r3
            r0.allowedVideoJoiningTimeMs = r4
            r0.drmSessionManager = r2
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r1 = com.google.android.exoplayer2.mediacodec.MediaCodecSelector.DEFAULT
            r0.mediaCodecSelector = r1
            return
    }

    public DefaultRenderersFactory(android.content.Context r1, boolean r2) {
            r0 = this;
            r0.<init>(r1)
            r0.shouldSuppressDrc = r2
            return
    }

    public com.google.android.exoplayer2.audio.AudioProcessor[] buildAudioProcessors() {
            r0 = this;
            r0 = 0
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = new com.google.android.exoplayer2.audio.AudioProcessor[r0]
            return r0
    }

    public void buildAudioRenderers(android.content.Context r17, int r18, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r19, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r20, boolean r21, boolean r22, boolean r23, com.google.android.exoplayer2.audio.AudioProcessor[] r24, android.os.Handler r25, com.google.android.exoplayer2.audio.AudioRendererEventListener r26, java.util.ArrayList<com.google.android.exoplayer2.Renderer> r27) {
            r16 = this;
            r0 = r18
            r1 = r24
            r12 = r27
            java.lang.String r13 = "DefaultRenderersFactory"
            java.lang.Class<com.google.android.exoplayer2.audio.AudioProcessor[]> r14 = com.google.android.exoplayer2.audio.AudioProcessor[].class
            java.lang.Class<com.google.android.exoplayer2.audio.AudioRendererEventListener> r15 = com.google.android.exoplayer2.audio.AudioRendererEventListener.class
            java.lang.Class<android.os.Handler> r2 = android.os.Handler.class
            r3 = r2
            com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r2 = new com.google.android.exoplayer2.audio.MediaCodecAudioRenderer
            com.google.android.exoplayer2.audio.DefaultAudioSink r10 = new com.google.android.exoplayer2.audio.DefaultAudioSink
            com.google.android.exoplayer2.audio.AudioCapabilities r4 = com.google.android.exoplayer2.audio.AudioCapabilities.getCapabilities(r17)
            r10.<init>(r4, r1)
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r11 = r23
            r8 = r25
            r9 = r26
            r16 = r13
            r13 = r3
            r3 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.add(r2)
            if (r0 != 0) goto L37
            goto Ld0
        L37:
            int r2 = r12.size()
            r3 = 2
            if (r0 != r3) goto L40
            int r2 = r2 + (-1)
        L40:
            java.lang.String r0 = "com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.ClassNotFoundException -> L6a java.lang.Exception -> L6d
            java.lang.Class[] r3 = new java.lang.Class[]{r13, r15, r14}     // Catch: java.lang.ClassNotFoundException -> L6a java.lang.Exception -> L6d
            java.lang.reflect.Constructor r0 = r0.getConstructor(r3)     // Catch: java.lang.ClassNotFoundException -> L6a java.lang.Exception -> L6d
            java.lang.Object[] r3 = new java.lang.Object[]{r8, r9, r1}     // Catch: java.lang.ClassNotFoundException -> L6a java.lang.Exception -> L6d
            java.lang.Object r0 = r0.newInstance(r3)     // Catch: java.lang.ClassNotFoundException -> L6a java.lang.Exception -> L6d
            com.google.android.exoplayer2.Renderer r0 = (com.google.android.exoplayer2.Renderer) r0     // Catch: java.lang.ClassNotFoundException -> L6a java.lang.Exception -> L6d
            int r3 = r2 + 1
            r12.add(r2, r0)     // Catch: java.lang.ClassNotFoundException -> L67 java.lang.Exception -> L6d
            java.lang.String r0 = "Loaded LibopusAudioRenderer."
            r4 = r16
            com.google.android.exoplayer2.util.Log.i(r4, r0)     // Catch: java.lang.ClassNotFoundException -> L65 java.lang.Exception -> L6d
            goto L77
        L65:
            r2 = r3
            goto L76
        L67:
            r4 = r16
            goto L65
        L6a:
            r4 = r16
            goto L76
        L6d:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating Opus extension"
            r1.<init>(r2, r0)
            throw r1
        L76:
            r3 = r2
        L77:
            java.lang.String r0 = "com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L9c java.lang.ClassNotFoundException -> La5
            java.lang.Class[] r2 = new java.lang.Class[]{r13, r15, r14}     // Catch: java.lang.Exception -> L9c java.lang.ClassNotFoundException -> La5
            java.lang.reflect.Constructor r0 = r0.getConstructor(r2)     // Catch: java.lang.Exception -> L9c java.lang.ClassNotFoundException -> La5
            java.lang.Object[] r2 = new java.lang.Object[]{r8, r9, r1}     // Catch: java.lang.Exception -> L9c java.lang.ClassNotFoundException -> La5
            java.lang.Object r0 = r0.newInstance(r2)     // Catch: java.lang.Exception -> L9c java.lang.ClassNotFoundException -> La5
            com.google.android.exoplayer2.Renderer r0 = (com.google.android.exoplayer2.Renderer) r0     // Catch: java.lang.Exception -> L9c java.lang.ClassNotFoundException -> La5
            int r2 = r3 + 1
            r12.add(r3, r0)     // Catch: java.lang.ClassNotFoundException -> L9a java.lang.Exception -> L9c
            java.lang.String r0 = "Loaded LibflacAudioRenderer."
            com.google.android.exoplayer2.util.Log.i(r4, r0)     // Catch: java.lang.ClassNotFoundException -> L9a java.lang.Exception -> L9c
            goto La6
        L9a:
            r3 = r2
            goto La5
        L9c:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating FLAC extension"
            r1.<init>(r2, r0)
            throw r1
        La5:
            r2 = r3
        La6:
            java.lang.String r0 = "com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> Lc7 java.lang.ClassNotFoundException -> Ld0
            java.lang.Class[] r3 = new java.lang.Class[]{r13, r15, r14}     // Catch: java.lang.Exception -> Lc7 java.lang.ClassNotFoundException -> Ld0
            java.lang.reflect.Constructor r0 = r0.getConstructor(r3)     // Catch: java.lang.Exception -> Lc7 java.lang.ClassNotFoundException -> Ld0
            java.lang.Object[] r1 = new java.lang.Object[]{r8, r9, r1}     // Catch: java.lang.Exception -> Lc7 java.lang.ClassNotFoundException -> Ld0
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Exception -> Lc7 java.lang.ClassNotFoundException -> Ld0
            com.google.android.exoplayer2.Renderer r0 = (com.google.android.exoplayer2.Renderer) r0     // Catch: java.lang.Exception -> Lc7 java.lang.ClassNotFoundException -> Ld0
            r12.add(r2, r0)     // Catch: java.lang.Exception -> Lc7 java.lang.ClassNotFoundException -> Ld0
            java.lang.String r0 = "Loaded FfmpegAudioRenderer."
            com.google.android.exoplayer2.util.Log.i(r4, r0)     // Catch: java.lang.Exception -> Lc7 java.lang.ClassNotFoundException -> Ld0
            goto Ld0
        Lc7:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating FFmpeg extension"
            r1.<init>(r2, r0)
            throw r1
        Ld0:
            return
    }

    public void buildCameraMotionRenderers(android.content.Context r1, int r2, java.util.ArrayList<com.google.android.exoplayer2.Renderer> r3) {
            r0 = this;
            com.google.android.exoplayer2.video.spherical.CameraMotionRenderer r0 = new com.google.android.exoplayer2.video.spherical.CameraMotionRenderer
            r0.<init>()
            r3.add(r0)
            return
    }

    public void buildMetadataRenderers(android.content.Context r1, com.google.android.exoplayer2.metadata.MetadataOutput r2, android.os.Looper r3, int r4, java.util.ArrayList<com.google.android.exoplayer2.Renderer> r5) {
            r0 = this;
            com.google.android.exoplayer2.metadata.MetadataRenderer r0 = new com.google.android.exoplayer2.metadata.MetadataRenderer
            r0.<init>(r2, r3)
            r5.add(r0)
            return
    }

    public void buildMiscellaneousRenderers(android.content.Context r1, android.os.Handler r2, int r3, java.util.ArrayList<com.google.android.exoplayer2.Renderer> r4) {
            r0 = this;
            return
    }

    public void buildTextRenderers(android.content.Context r1, com.google.android.exoplayer2.text.TextOutput r2, android.os.Looper r3, int r4, java.util.ArrayList<com.google.android.exoplayer2.Renderer> r5) {
            r0 = this;
            com.google.android.exoplayer2.text.TextRenderer r0 = new com.google.android.exoplayer2.text.TextRenderer
            r0.<init>(r2, r3)
            r5.add(r0)
            return
    }

    public void buildVideoRenderers(android.content.Context r18, int r19, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r20, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r21, boolean r22, boolean r23, android.os.Handler r24, com.google.android.exoplayer2.video.VideoRendererEventListener r25, long r26, java.util.ArrayList<com.google.android.exoplayer2.Renderer> r28) {
            r17 = this;
            r0 = r19
            r12 = r28
            java.lang.String r13 = "DefaultRenderersFactory"
            java.lang.Class r14 = java.lang.Integer.TYPE
            java.lang.Class<com.google.android.exoplayer2.video.VideoRendererEventListener> r15 = com.google.android.exoplayer2.video.VideoRendererEventListener.class
            java.lang.Class<android.os.Handler> r1 = android.os.Handler.class
            java.lang.Class r2 = java.lang.Long.TYPE
            r3 = r1
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer r1 = new com.google.android.exoplayer2.video.MediaCodecVideoRenderer
            r11 = 50
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r4 = r26
            r16 = r2
            r17 = r13
            r2 = r18
            r13 = r3
            r3 = r20
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11)
            r12.add(r1)
            if (r0 != 0) goto L32
            goto Lb5
        L32:
            int r1 = r12.size()
            r2 = 2
            if (r0 != r2) goto L3b
            int r1 = r1 + (-1)
        L3b:
            r0 = 50
            java.lang.String r2 = "com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> L74 java.lang.Exception -> L79
            r3 = r16
            java.lang.Class[] r4 = new java.lang.Class[]{r3, r13, r15, r14}     // Catch: java.lang.ClassNotFoundException -> L71 java.lang.Exception -> L79
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.ClassNotFoundException -> L71 java.lang.Exception -> L79
            java.lang.Long r4 = java.lang.Long.valueOf(r26)     // Catch: java.lang.ClassNotFoundException -> L71 java.lang.Exception -> L79
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.ClassNotFoundException -> L71 java.lang.Exception -> L79
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r9, r10, r5}     // Catch: java.lang.ClassNotFoundException -> L71 java.lang.Exception -> L79
            java.lang.Object r2 = r2.newInstance(r4)     // Catch: java.lang.ClassNotFoundException -> L71 java.lang.Exception -> L79
            com.google.android.exoplayer2.Renderer r2 = (com.google.android.exoplayer2.Renderer) r2     // Catch: java.lang.ClassNotFoundException -> L71 java.lang.Exception -> L79
            int r4 = r1 + 1
            r12.add(r1, r2)     // Catch: java.lang.ClassNotFoundException -> L6e java.lang.Exception -> L79
            java.lang.String r1 = "Loaded LibvpxVideoRenderer."
            r2 = r17
            com.google.android.exoplayer2.util.Log.i(r2, r1)     // Catch: java.lang.ClassNotFoundException -> L6c java.lang.Exception -> L79
            goto L83
        L6c:
            r1 = r4
            goto L82
        L6e:
            r2 = r17
            goto L6c
        L71:
            r2 = r17
            goto L82
        L74:
            r2 = r17
            r3 = r16
            goto L82
        L79:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating VP9 extension"
            r1.<init>(r2, r0)
            throw r1
        L82:
            r4 = r1
        L83:
            java.lang.String r1 = "com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r13, r15, r14}     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            java.lang.reflect.Constructor r1 = r1.getConstructor(r3)     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            java.lang.Long r3 = java.lang.Long.valueOf(r26)     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r9, r10, r0}     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            java.lang.Object r0 = r1.newInstance(r0)     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            com.google.android.exoplayer2.Renderer r0 = (com.google.android.exoplayer2.Renderer) r0     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            r12.add(r4, r0)     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            java.lang.String r0 = "Loaded Libgav1VideoRenderer."
            com.google.android.exoplayer2.util.Log.i(r2, r0)     // Catch: java.lang.Exception -> Lac java.lang.ClassNotFoundException -> Lb5
            goto Lb5
        Lac:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating AV1 extension"
            r1.<init>(r2, r0)
            throw r1
        Lb5:
            return
    }

    @Override // com.google.android.exoplayer2.RenderersFactory
    public com.google.android.exoplayer2.Renderer[] createRenderers(android.os.Handler r13, com.google.android.exoplayer2.video.VideoRendererEventListener r14, com.google.android.exoplayer2.audio.AudioRendererEventListener r15, com.google.android.exoplayer2.text.TextOutput r16, com.google.android.exoplayer2.metadata.MetadataOutput r17, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r18) {
            r12 = this;
            if (r18 != 0) goto L6
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r1 = r12.drmSessionManager
            r4 = r1
            goto L8
        L6:
            r4 = r18
        L8:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            android.content.Context r1 = r12.context
            int r2 = r12.extensionRendererMode
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r3 = r12.mediaCodecSelector
            boolean r5 = r12.playClearSamplesWithoutKeys
            boolean r6 = r12.enableDecoderFallback
            long r9 = r12.allowedVideoJoiningTimeMs
            r0 = r12
            r7 = r13
            r8 = r14
            r0.buildVideoRenderers(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11)
            android.content.Context r1 = r12.context
            int r2 = r12.extensionRendererMode
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r3 = r12.mediaCodecSelector
            boolean r5 = r12.playClearSamplesWithoutKeys
            boolean r6 = r12.enableDecoderFallback
            boolean r7 = r12.shouldSuppressDrc
            com.google.android.exoplayer2.audio.AudioProcessor[] r8 = r12.buildAudioProcessors()
            r9 = r13
            r10 = r15
            r0.buildAudioRenderers(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            android.content.Context r1 = r12.context
            android.os.Looper r3 = r13.getLooper()
            int r4 = r12.extensionRendererMode
            r2 = r16
            r5 = r11
            r0.buildTextRenderers(r1, r2, r3, r4, r5)
            android.content.Context r1 = r12.context
            android.os.Looper r3 = r13.getLooper()
            int r4 = r12.extensionRendererMode
            r2 = r17
            r0.buildMetadataRenderers(r1, r2, r3, r4, r5)
            android.content.Context r1 = r12.context
            int r2 = r12.extensionRendererMode
            r12.buildCameraMotionRenderers(r1, r2, r11)
            android.content.Context r1 = r12.context
            int r2 = r12.extensionRendererMode
            r12.buildMiscellaneousRenderers(r1, r13, r2, r11)
            r0 = 0
            com.google.android.exoplayer2.Renderer[] r0 = new com.google.android.exoplayer2.Renderer[r0]
            java.lang.Object[] r0 = r11.toArray(r0)
            com.google.android.exoplayer2.Renderer[] r0 = (com.google.android.exoplayer2.Renderer[]) r0
            return r0
    }

    public com.google.android.exoplayer2.DefaultRenderersFactory setAllowedVideoJoiningTimeMs(long r1) {
            r0 = this;
            r0.allowedVideoJoiningTimeMs = r1
            return r0
    }

    public com.google.android.exoplayer2.DefaultRenderersFactory setEnableDecoderFallback(boolean r1) {
            r0 = this;
            r0.enableDecoderFallback = r1
            return r0
    }

    public com.google.android.exoplayer2.DefaultRenderersFactory setExtensionRendererMode(int r1) {
            r0 = this;
            r0.extensionRendererMode = r1
            return r0
    }

    public com.google.android.exoplayer2.DefaultRenderersFactory setMediaCodecSelector(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r1) {
            r0 = this;
            r0.mediaCodecSelector = r1
            return r0
    }

    public com.google.android.exoplayer2.DefaultRenderersFactory setPlayClearSamplesWithoutKeys(boolean r1) {
            r0 = this;
            r0.playClearSamplesWithoutKeys = r1
            return r0
    }
}
