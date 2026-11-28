package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioFormatProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder {
    public static final int AUDIOCHANNELLAYOUTDESCRIPTION_FIELD_NUMBER = 9;
    public static final int BITDEPTH_FIELD_NUMBER = 4;
    public static final int BITRATE_FIELD_NUMBER = 2;
    public static final int CHANNELLAYOUT_FIELD_NUMBER = 8;
    public static final int CODEC_FIELD_NUMBER = 5;
    private static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf DEFAULT_INSTANCE = null;
    public static final int GROUPID_FIELD_NUMBER = 10;
    public static final int MULTICHANNEL_FIELD_NUMBER = 7;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> PARSER = null;
    public static final int RENDERINGMODE_FIELD_NUMBER = 12;
    public static final int SAMPLERATE_FIELD_NUMBER = 3;
    public static final int SPATIALIZED_FIELD_NUMBER = 6;
    public static final int STABLEVARIANTID_FIELD_NUMBER = 11;
    public static final int TIER_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private volatile java.lang.Object audioChannelLayoutDescription_;
    private long bitDepth_;
    private int bitField0_;
    private long bitrate_;
    private int channelLayout_;
    private int codec_;
    private volatile java.lang.Object groupID_;
    private byte memoizedIsInitialized;
    private boolean multiChannel_;
    private int renderingMode_;
    private long sampleRate_;
    private boolean spatialized_;
    private volatile java.lang.Object stableVariantID_;
    private int tier_;


    /* JADX INFO: compiled from: MusicApp */
    public static final enum AudioFormatRenderingMode extends java.lang.Enum<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode DolbyAtmos = null;
        public static final int DolbyAtmos_VALUE = 5;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode DolbyAudio = null;
        public static final int DolbyAudio_VALUE = 4;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode MonoStereo = null;
        public static final int MonoStereo_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode SpatialAudio = null;
        public static final int SpatialAudio_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode Surround = null;
        public static final int Surround_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode Unknown = null;
        public static final int Unknown_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode[] $values() {
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.Unknown
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.MonoStereo
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r2 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.Surround
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r3 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.SpatialAudio
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r4 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.DolbyAudio
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r5 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.DolbyAtmos
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode[] r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.Unknown = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode
                java.lang.String r1 = "MonoStereo"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.MonoStereo = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode
                java.lang.String r1 = "Surround"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.Surround = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode
                java.lang.String r1 = "SpatialAudio"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.SpatialAudio = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode
                java.lang.String r1 = "DolbyAudio"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.DolbyAudio = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode
                java.lang.String r1 = "DolbyAtmos"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.DolbyAtmos = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode[] r0 = $values()
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.$VALUES = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode$1 r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode[] r0 = values()
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.VALUES = r0
                return
        }

        private AudioFormatRenderingMode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode forNumber(int r1) {
                if (r1 == 0) goto L22
                r0 = 1
                if (r1 == r0) goto L1f
                r0 = 2
                if (r1 == r0) goto L1c
                r0 = 3
                if (r1 == r0) goto L19
                r0 = 4
                if (r1 == r0) goto L16
                r0 = 5
                if (r1 == r0) goto L13
                r1 = 0
                return r1
            L13:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.DolbyAtmos
                return r1
            L16:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.DolbyAudio
                return r1
            L19:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.SpatialAudio
                return r1
            L1c:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.Surround
                return r1
            L1f:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.MonoStereo
                return r1
            L22:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.Unknown
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 1
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode[] r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode[] values() {
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode[] r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode[] r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum AudioFormatTier extends java.lang.Enum<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier HighQualityStereo = null;
        public static final int HighQualityStereo_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier HighResolutionLossless = null;
        public static final int HighResolutionLossless_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier Lossless = null;
        public static final int Lossless_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier LowBandwidthStereo = null;
        public static final int LowBandwidthStereo_VALUE = 0;
        public static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier Spatial = null;
        public static final int Spatial_VALUE = 4;
        private static final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier[] $values() {
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.LowBandwidthStereo
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.HighQualityStereo
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r2 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.Lossless
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r3 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.HighResolutionLossless
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r4 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.Spatial
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier[] r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier
                java.lang.String r1 = "LowBandwidthStereo"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.LowBandwidthStereo = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier
                java.lang.String r1 = "HighQualityStereo"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.HighQualityStereo = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier
                java.lang.String r1 = "Lossless"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.Lossless = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier
                java.lang.String r1 = "HighResolutionLossless"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.HighResolutionLossless = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier
                java.lang.String r1 = "Spatial"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.Spatial = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier[] r0 = $values()
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.$VALUES = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier$1 r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier[] r0 = values()
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.VALUES = r0
                return
        }

        private AudioFormatTier(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier forNumber(int r1) {
                if (r1 == 0) goto L1c
                r0 = 1
                if (r1 == r0) goto L19
                r0 = 2
                if (r1 == r0) goto L16
                r0 = 3
                if (r1 == r0) goto L13
                r0 = 4
                if (r1 == r0) goto L10
                r1 = 0
                return r1
            L10:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.Spatial
                return r1
            L13:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.HighResolutionLossless
                return r1
            L16:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.Lossless
                return r1
            L19:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.HighQualityStereo
                return r1
            L1c:
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.LowBandwidthStereo
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier[] r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier[] values() {
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier[] r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier[] r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder {
        private java.lang.Object audioChannelLayoutDescription_;
        private long bitDepth_;
        private int bitField0_;
        private long bitrate_;
        private int channelLayout_;
        private int codec_;
        private java.lang.Object groupID_;
        private boolean multiChannel_;
        private int renderingMode_;
        private long sampleRate_;
        private boolean spatialized_;
        private java.lang.Object stableVariantID_;
        private int tier_;

        private Builder() {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.tier_ = r0
                java.lang.String r1 = ""
                r2.audioChannelLayoutDescription_ = r1
                r2.groupID_ = r1
                r2.stableVariantID_ = r1
                r2.renderingMode_ = r0
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r2) {
                r1 = this;
                r1.<init>(r2)
                r2 = 0
                r1.tier_ = r2
                java.lang.String r0 = ""
                r1.audioChannelLayoutDescription_ = r0
                r1.groupID_ = r0
                r1.stableVariantID_ = r0
                r1.renderingMode_ = r2
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r5) {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r4.tier_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.q(r1, r5)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                long r2 = r4.bitrate_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.h(r5, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                long r2 = r4.sampleRate_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.n(r5, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                long r2 = r4.bitDepth_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.f(r5, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                int r2 = r4.codec_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.j(r2, r5)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                boolean r2 = r4.spatialized_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.o(r5, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                boolean r2 = r4.multiChannel_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.l(r5, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L5b
                int r2 = r4.channelLayout_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.i(r2, r5)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L5b:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L66
                java.lang.Object r2 = r4.audioChannelLayoutDescription_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.e(r5, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L66:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L71
                java.lang.Object r2 = r4.groupID_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.k(r5, r2)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L71:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L7c
                java.lang.Object r2 = r4.stableVariantID_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.p(r5, r2)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            L7c:
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L87
                int r4 = r4.renderingMode_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.m(r4, r5)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            L87:
                int r4 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.b(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.g(r4, r5)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioFormatProtobuf_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = r1.buildPartial()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                com.google.protobuf.K0 r1 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r1)
                throw r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf
                r0.<init>(r2)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lc
                r2.buildPartial0(r0)
            Lc:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                r3.tier_ = r0
                r1 = 0
                r3.bitrate_ = r1
                r3.sampleRate_ = r1
                r3.bitDepth_ = r1
                r3.codec_ = r0
                r3.spatialized_ = r0
                r3.multiChannel_ = r0
                r3.channelLayout_ = r0
                java.lang.String r1 = ""
                r3.audioChannelLayoutDescription_ = r1
                r3.groupID_ = r1
                r3.stableVariantID_ = r1
                r3.renderingMode_ = r0
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearAudioChannelLayoutDescription() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getAudioChannelLayoutDescription()
                r1.audioChannelLayoutDescription_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearBitDepth() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-9)
                r2.bitField0_ = r0
                r0 = 0
                r2.bitDepth_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearBitrate() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                r0 = 0
                r2.bitrate_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearChannelLayout() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.channelLayout_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearCodec() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r0 = 0
                r1.codec_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearGroupID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getGroupID()
                r1.groupID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearMultiChannel() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r0 = 0
                r1.multiChannel_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearRenderingMode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.renderingMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearSampleRate() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.sampleRate_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearSpatialized() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.spatialized_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearStableVariantID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getStableVariantID()
                r1.stableVariantID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clearTier() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.tier_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public java.lang.String getAudioChannelLayoutDescription() {
                r2 = this;
                java.lang.Object r0 = r2.audioChannelLayoutDescription_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.audioChannelLayoutDescription_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAudioChannelLayoutDescriptionBytes() {
                r2 = this;
                java.lang.Object r0 = r2.audioChannelLayoutDescription_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.audioChannelLayoutDescription_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public long getBitDepth() {
                r2 = this;
                long r0 = r2.bitDepth_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public long getBitrate() {
                r2 = this;
                long r0 = r2.bitrate_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public int getChannelLayout() {
                r0 = this;
                int r0 = r0.channelLayout_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public int getCodec() {
                r0 = this;
                int r0 = r0.codec_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioFormatProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public java.lang.String getGroupID() {
                r2 = this;
                java.lang.Object r0 = r2.groupID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.groupID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getGroupIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.groupID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.groupID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean getMultiChannel() {
                r0 = this;
                boolean r0 = r0.multiChannel_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode getRenderingMode() {
                r0 = this;
                int r0 = r0.renderingMode_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public long getSampleRate() {
                r2 = this;
                long r0 = r2.sampleRate_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean getSpatialized() {
                r0 = this;
                boolean r0 = r0.spatialized_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public java.lang.String getStableVariantID() {
                r2 = this;
                java.lang.Object r0 = r2.stableVariantID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.stableVariantID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getStableVariantIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.stableVariantID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.stableVariantID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier getTier() {
                r0 = this;
                int r0 = r0.tier_
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.LowBandwidthStereo
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasAudioChannelLayoutDescription() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasBitDepth() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasBitrate() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasChannelLayout() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasCodec() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasGroupID() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasMultiChannel() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasRenderingMode() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasSampleRate() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasSpatialized() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasStableVariantID() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasTier() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioFormatProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasTier()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = r3.getTier()
                r2.setTier(r0)
            L14:
                boolean r0 = r3.hasBitrate()
                if (r0 == 0) goto L21
                long r0 = r3.getBitrate()
                r2.setBitrate(r0)
            L21:
                boolean r0 = r3.hasSampleRate()
                if (r0 == 0) goto L2e
                long r0 = r3.getSampleRate()
                r2.setSampleRate(r0)
            L2e:
                boolean r0 = r3.hasBitDepth()
                if (r0 == 0) goto L3b
                long r0 = r3.getBitDepth()
                r2.setBitDepth(r0)
            L3b:
                boolean r0 = r3.hasCodec()
                if (r0 == 0) goto L48
                int r0 = r3.getCodec()
                r2.setCodec(r0)
            L48:
                boolean r0 = r3.hasSpatialized()
                if (r0 == 0) goto L55
                boolean r0 = r3.getSpatialized()
                r2.setSpatialized(r0)
            L55:
                boolean r0 = r3.hasMultiChannel()
                if (r0 == 0) goto L62
                boolean r0 = r3.getMultiChannel()
                r2.setMultiChannel(r0)
            L62:
                boolean r0 = r3.hasChannelLayout()
                if (r0 == 0) goto L6f
                int r0 = r3.getChannelLayout()
                r2.setChannelLayout(r0)
            L6f:
                boolean r0 = r3.hasAudioChannelLayoutDescription()
                if (r0 == 0) goto L84
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.a(r3)
                r2.audioChannelLayoutDescription_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r2.bitField0_ = r0
                r2.onChanged()
            L84:
                boolean r0 = r3.hasGroupID()
                if (r0 == 0) goto L99
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.c(r3)
                r2.groupID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 512(0x200, float:7.17E-43)
                r2.bitField0_ = r0
                r2.onChanged()
            L99:
                boolean r0 = r3.hasStableVariantID()
                if (r0 == 0) goto Lae
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.d(r3)
                r2.stableVariantID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1024(0x400, float:1.435E-42)
                r2.bitField0_ = r0
                r2.onChanged()
            Lae:
                boolean r0 = r3.hasRenderingMode()
                if (r0 == 0) goto Lbb
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = r3.getRenderingMode()
                r2.setRenderingMode(r0)
            Lbb:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.AudioFormatProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r2 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r2
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Ldc
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 1
                switch(r1) {
                    case 0: goto L14;
                    case 8: goto Lbb;
                    case 16: goto Lad;
                    case 24: goto L9f;
                    case 32: goto L91;
                    case 40: goto L83;
                    case 48: goto L76;
                    case 56: goto L69;
                    case 64: goto L5c;
                    case 74: goto L4f;
                    case 82: goto L42;
                    case 90: goto L35;
                    case 96: goto L1c;
                    default: goto Le;
                }     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
            Le:
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r1 != 0) goto L4
            L14:
                r0 = r2
                goto L4
            L16:
                r5 = move-exception
                goto Ld8
            L19:
                r5 = move-exception
                goto Ld3
            L1c:
                int r1 = r5.o()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r2 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.forNumber(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto L2c
                r2 = 12
                r4.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L2c:
                r4.renderingMode_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L35:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.stableVariantID_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L42:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.groupID_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 512(0x200, float:7.17E-43)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L4f:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.audioChannelLayoutDescription_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 256(0x100, float:3.59E-43)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L5c:
                int r1 = r5.G()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.channelLayout_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 128(0x80, float:1.8E-43)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L69:
                boolean r1 = r5.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.multiChannel_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 64
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L76:
                boolean r1 = r5.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.spatialized_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 32
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L83:
                int r1 = r5.G()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.codec_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L91:
                long r1 = r5.u()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.bitDepth_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L9f:
                long r1 = r5.u()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.sampleRate_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lad:
                long r1 = r5.u()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.bitrate_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lbb:
                int r1 = r5.o()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r3 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.forNumber(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r3 != 0) goto Lca
                r4.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lca:
                r4.tier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Ld3:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L16
                throw r5     // Catch: java.lang.Throwable -> L16
            Ld8:
                r4.onChanged()
                throw r5
            Ldc:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setAudioChannelLayoutDescription(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.audioChannelLayoutDescription_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setAudioChannelLayoutDescriptionBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.audioChannelLayoutDescription_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setBitDepth(long r1) {
                r0 = this;
                r0.bitDepth_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setBitrate(long r1) {
                r0 = this;
                r0.bitrate_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setChannelLayout(int r1) {
                r0 = this;
                r0.channelLayout_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setCodec(int r1) {
                r0 = this;
                r0.codec_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setGroupID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.groupID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setGroupIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.groupID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setMultiChannel(boolean r1) {
                r0 = this;
                r0.multiChannel_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setRenderingMode(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 2048(0x800, float:2.87E-42)
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.renderingMode_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setSampleRate(long r1) {
                r0 = this;
                r0.sampleRate_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setSpatialized(boolean r1) {
                r0 = this;
                r0.spatialized_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setStableVariantID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.stableVariantID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setStableVariantIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.stableVariantID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setTier(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.tier_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER = r0
            return
    }

    private AudioFormatProtobuf() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.tier_ = r0
            r1 = 0
            r3.bitrate_ = r1
            r3.sampleRate_ = r1
            r3.bitDepth_ = r1
            r3.codec_ = r0
            r3.spatialized_ = r0
            r3.multiChannel_ = r0
            r3.channelLayout_ = r0
            java.lang.String r1 = ""
            r3.audioChannelLayoutDescription_ = r1
            r3.groupID_ = r1
            r3.stableVariantID_ = r1
            r3.renderingMode_ = r0
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.tier_ = r0
            r3.audioChannelLayoutDescription_ = r1
            r3.groupID_ = r1
            r3.stableVariantID_ = r1
            r3.renderingMode_ = r0
            return
    }

    public /* synthetic */ AudioFormatProtobuf(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private AudioFormatProtobuf(com.google.protobuf.I.b<?> r3) {
            r2 = this;
            r2.<init>(r3)
            r3 = 0
            r2.tier_ = r3
            r0 = 0
            r2.bitrate_ = r0
            r2.sampleRate_ = r0
            r2.bitDepth_ = r0
            r2.codec_ = r3
            r2.spatialized_ = r3
            r2.multiChannel_ = r3
            r2.channelLayout_ = r3
            java.lang.String r0 = ""
            r2.audioChannelLayoutDescription_ = r0
            r2.groupID_ = r0
            r2.stableVariantID_ = r0
            r2.renderingMode_ = r3
            r3 = -1
            r2.memoizedIsInitialized = r3
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0) {
            java.lang.Object r0 = r0.audioChannelLayoutDescription_
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0) {
            java.lang.Object r0 = r0.groupID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0) {
            java.lang.Object r0 = r0.stableVariantID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0, java.lang.Object r1) {
            r0.audioChannelLayoutDescription_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0, long r1) {
            r0.bitDepth_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(int r0, com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1) {
            r1.bitField0_ = r0
            return
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioFormatProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0, long r1) {
            r0.bitrate_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(int r0, com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1) {
            r1.channelLayout_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void j(int r0, com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1) {
            r1.codec_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0, java.lang.Object r1) {
            r0.groupID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0, boolean r1) {
            r0.multiChannel_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(int r0, com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1) {
            r1.renderingMode_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0, long r1) {
            r0.sampleRate_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1) {
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0, boolean r1) {
            r0.spatialized_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void p(com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0, java.lang.Object r1) {
            r0.stableVariantID_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioFormatProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ void q(int r0, com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r1) {
            r1.tier_ = r0
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.AudioFormatProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r7 = (com.apple.android.music.remoteclient.generated.AudioFormatProtobuf) r7
            boolean r1 = r6.hasTier()
            boolean r2 = r7.hasTier()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasTier()
            if (r1 == 0) goto L28
            int r1 = r6.tier_
            int r2 = r7.tier_
            if (r1 == r2) goto L28
            return r3
        L28:
            boolean r1 = r6.hasBitrate()
            boolean r2 = r7.hasBitrate()
            if (r1 == r2) goto L33
            return r3
        L33:
            boolean r1 = r6.hasBitrate()
            if (r1 == 0) goto L46
            long r1 = r6.getBitrate()
            long r4 = r7.getBitrate()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L46
            return r3
        L46:
            boolean r1 = r6.hasSampleRate()
            boolean r2 = r7.hasSampleRate()
            if (r1 == r2) goto L51
            return r3
        L51:
            boolean r1 = r6.hasSampleRate()
            if (r1 == 0) goto L64
            long r1 = r6.getSampleRate()
            long r4 = r7.getSampleRate()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L64
            return r3
        L64:
            boolean r1 = r6.hasBitDepth()
            boolean r2 = r7.hasBitDepth()
            if (r1 == r2) goto L6f
            return r3
        L6f:
            boolean r1 = r6.hasBitDepth()
            if (r1 == 0) goto L82
            long r1 = r6.getBitDepth()
            long r4 = r7.getBitDepth()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L82
            return r3
        L82:
            boolean r1 = r6.hasCodec()
            boolean r2 = r7.hasCodec()
            if (r1 == r2) goto L8d
            return r3
        L8d:
            boolean r1 = r6.hasCodec()
            if (r1 == 0) goto L9e
            int r1 = r6.getCodec()
            int r2 = r7.getCodec()
            if (r1 == r2) goto L9e
            return r3
        L9e:
            boolean r1 = r6.hasSpatialized()
            boolean r2 = r7.hasSpatialized()
            if (r1 == r2) goto La9
            return r3
        La9:
            boolean r1 = r6.hasSpatialized()
            if (r1 == 0) goto Lba
            boolean r1 = r6.getSpatialized()
            boolean r2 = r7.getSpatialized()
            if (r1 == r2) goto Lba
            return r3
        Lba:
            boolean r1 = r6.hasMultiChannel()
            boolean r2 = r7.hasMultiChannel()
            if (r1 == r2) goto Lc5
            return r3
        Lc5:
            boolean r1 = r6.hasMultiChannel()
            if (r1 == 0) goto Ld6
            boolean r1 = r6.getMultiChannel()
            boolean r2 = r7.getMultiChannel()
            if (r1 == r2) goto Ld6
            return r3
        Ld6:
            boolean r1 = r6.hasChannelLayout()
            boolean r2 = r7.hasChannelLayout()
            if (r1 == r2) goto Le1
            return r3
        Le1:
            boolean r1 = r6.hasChannelLayout()
            if (r1 == 0) goto Lf2
            int r1 = r6.getChannelLayout()
            int r2 = r7.getChannelLayout()
            if (r1 == r2) goto Lf2
            return r3
        Lf2:
            boolean r1 = r6.hasAudioChannelLayoutDescription()
            boolean r2 = r7.hasAudioChannelLayoutDescription()
            if (r1 == r2) goto Lfd
            return r3
        Lfd:
            boolean r1 = r6.hasAudioChannelLayoutDescription()
            if (r1 == 0) goto L112
            java.lang.String r1 = r6.getAudioChannelLayoutDescription()
            java.lang.String r2 = r7.getAudioChannelLayoutDescription()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L112
            return r3
        L112:
            boolean r1 = r6.hasGroupID()
            boolean r2 = r7.hasGroupID()
            if (r1 == r2) goto L11d
            return r3
        L11d:
            boolean r1 = r6.hasGroupID()
            if (r1 == 0) goto L132
            java.lang.String r1 = r6.getGroupID()
            java.lang.String r2 = r7.getGroupID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L132
            return r3
        L132:
            boolean r1 = r6.hasStableVariantID()
            boolean r2 = r7.hasStableVariantID()
            if (r1 == r2) goto L13d
            return r3
        L13d:
            boolean r1 = r6.hasStableVariantID()
            if (r1 == 0) goto L152
            java.lang.String r1 = r6.getStableVariantID()
            java.lang.String r2 = r7.getStableVariantID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L152
            return r3
        L152:
            boolean r1 = r6.hasRenderingMode()
            boolean r2 = r7.hasRenderingMode()
            if (r1 == r2) goto L15d
            return r3
        L15d:
            boolean r1 = r6.hasRenderingMode()
            if (r1 == 0) goto L16a
            int r1 = r6.renderingMode_
            int r2 = r7.renderingMode_
            if (r1 == r2) goto L16a
            return r3
        L16a:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L179
            return r3
        L179:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public java.lang.String getAudioChannelLayoutDescription() {
            r2 = this;
            java.lang.Object r0 = r2.audioChannelLayoutDescription_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.audioChannelLayoutDescription_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAudioChannelLayoutDescriptionBytes() {
            r2 = this;
            java.lang.Object r0 = r2.audioChannelLayoutDescription_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.audioChannelLayoutDescription_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public long getBitDepth() {
            r2 = this;
            long r0 = r2.bitDepth_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public long getBitrate() {
            r2 = this;
            long r0 = r2.bitrate_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public int getChannelLayout() {
            r0 = this;
            int r0 = r0.channelLayout_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public int getCodec() {
            r0 = this;
            int r0 = r0.codec_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public java.lang.String getGroupID() {
            r2 = this;
            java.lang.Object r0 = r2.groupID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.groupID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getGroupIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.groupID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.groupID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean getMultiChannel() {
            r0 = this;
            boolean r0 = r0.multiChannel_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode getRenderingMode() {
            r0 = this;
            int r0 = r0.renderingMode_
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatRenderingMode r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public long getSampleRate() {
            r2 = this;
            long r0 = r2.sampleRate_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r6 = this;
            int r0 = r6.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r6.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L13
            int r0 = r6.tier_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r6.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            long r3 = r6.bitrate_
            int r1 = com.google.protobuf.AbstractC4896k.m(r2, r3)
            int r0 = r0 + r1
        L21:
            int r1 = r6.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L2f
            r1 = 3
            long r3 = r6.sampleRate_
            int r1 = com.google.protobuf.AbstractC4896k.m(r1, r3)
            int r0 = r0 + r1
        L2f:
            int r1 = r6.bitField0_
            r3 = 8
            r1 = r1 & r3
            if (r1 == 0) goto L3d
            long r4 = r6.bitDepth_
            int r1 = com.google.protobuf.AbstractC4896k.m(r2, r4)
            int r0 = r0 + r1
        L3d:
            int r1 = r6.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L4b
            r1 = 5
            int r2 = r6.codec_
            int r1 = com.google.protobuf.AbstractC4896k.r(r1, r2)
            int r0 = r0 + r1
        L4b:
            int r1 = r6.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L57
            r1 = 6
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L57:
            int r1 = r6.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L63
            r1 = 7
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L63:
            int r1 = r6.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L70
            int r1 = r6.channelLayout_
            int r1 = com.google.protobuf.AbstractC4896k.r(r3, r1)
            int r0 = r0 + r1
        L70:
            int r1 = r6.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L7f
            r1 = 9
            java.lang.Object r2 = r6.audioChannelLayoutDescription_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L7f:
            int r1 = r6.bitField0_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L8e
            r1 = 10
            java.lang.Object r2 = r6.groupID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L8e:
            int r1 = r6.bitField0_
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L9d
            r1 = 11
            java.lang.Object r2 = r6.stableVariantID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L9d:
            int r1 = r6.bitField0_
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto Lac
            r1 = 12
            int r2 = r6.renderingMode_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r2)
            int r0 = r0 + r1
        Lac:
            com.google.protobuf.M0 r1 = r6.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r6.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean getSpatialized() {
            r0 = this;
            boolean r0 = r0.spatialized_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public java.lang.String getStableVariantID() {
            r2 = this;
            java.lang.Object r0 = r2.stableVariantID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.stableVariantID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getStableVariantIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.stableVariantID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.stableVariantID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier getTier() {
            r0 = this;
            int r0 = r0.tier_
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$AudioFormatTier r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.LowBandwidthStereo
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasAudioChannelLayoutDescription() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasBitDepth() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasBitrate() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasChannelLayout() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasCodec() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasGroupID() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasMultiChannel() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasRenderingMode() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasSampleRate() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasSpatialized() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasStableVariantID() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasTier() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
            r5 = this;
            int r0 = r5.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r5.hasTier()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.tier_
            int r0 = r0 + r1
        L21:
            boolean r1 = r5.hasBitrate()
            if (r1 == 0) goto L37
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getBitrate()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L37:
            boolean r1 = r5.hasSampleRate()
            if (r1 == 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getSampleRate()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L4d:
            boolean r1 = r5.hasBitDepth()
            if (r1 == 0) goto L63
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getBitDepth()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L63:
            boolean r1 = r5.hasCodec()
            if (r1 == 0) goto L75
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getCodec()
            int r0 = r0 + r1
        L75:
            boolean r1 = r5.hasSpatialized()
            if (r1 == 0) goto L8b
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getSpatialized()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L8b:
            boolean r1 = r5.hasMultiChannel()
            if (r1 == 0) goto La1
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getMultiChannel()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        La1:
            boolean r1 = r5.hasChannelLayout()
            if (r1 == 0) goto Lb4
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getChannelLayout()
            int r0 = r0 + r1
        Lb4:
            boolean r1 = r5.hasAudioChannelLayoutDescription()
            if (r1 == 0) goto Lcb
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getAudioChannelLayoutDescription()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lcb:
            boolean r1 = r5.hasGroupID()
            if (r1 == 0) goto Le2
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getGroupID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Le2:
            boolean r1 = r5.hasStableVariantID()
            if (r1 == 0) goto Lf9
            r1 = 37
            r3 = 11
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getStableVariantID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lf9:
            boolean r1 = r5.hasRenderingMode()
            if (r1 == 0) goto L10a
            r1 = 37
            r3 = 12
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.renderingMode_
            int r0 = r0 + r1
        L10a:
            int r0 = r0 * 29
            com.google.protobuf.M0 r1 = r5.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r5.memoizedHashCode = r1
            return r1
    }

    @Override // com.google.protobuf.I
    public com.google.protobuf.I.f internalGetFieldAccessorTable() {
            r2 = this;
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioFormatProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r2 = this;
            byte r0 = r2.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r2.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioFormatProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r6) throws java.io.IOException {
            r5 = this;
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r5.tier_
            r6.H(r1, r0)
        Lb:
            int r0 = r5.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            long r2 = r5.bitrate_
            r6.T(r1, r2)
        L16:
            int r0 = r5.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            long r2 = r5.sampleRate_
            r0 = 3
            r6.T(r0, r2)
        L22:
            int r0 = r5.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L2e
            long r3 = r5.bitDepth_
            r6.T(r1, r3)
        L2e:
            int r0 = r5.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L3a
            r0 = 5
            int r1 = r5.codec_
            r6.R(r0, r1)
        L3a:
            int r0 = r5.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L46
            r0 = 6
            boolean r1 = r5.spatialized_
            r6.x(r0, r1)
        L46:
            int r0 = r5.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L52
            r0 = 7
            boolean r1 = r5.multiChannel_
            r6.x(r0, r1)
        L52:
            int r0 = r5.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L5d
            int r0 = r5.channelLayout_
            r6.R(r2, r0)
        L5d:
            int r0 = r5.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L6a
            r0 = 9
            java.lang.Object r1 = r5.audioChannelLayoutDescription_
            com.google.protobuf.I.writeString(r6, r0, r1)
        L6a:
            int r0 = r5.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L77
            r0 = 10
            java.lang.Object r1 = r5.groupID_
            com.google.protobuf.I.writeString(r6, r0, r1)
        L77:
            int r0 = r5.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L84
            r0 = 11
            java.lang.Object r1 = r5.stableVariantID_
            com.google.protobuf.I.writeString(r6, r0, r1)
        L84:
            int r0 = r5.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L91
            int r0 = r5.renderingMode_
            r1 = 12
            r6.H(r1, r0)
        L91:
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            r5.writeTo(r6)
            return
    }
}
