package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface AudioFadeControl {
    public static final long DEFAULT_DURATION = 12000000;
    public static final double DEFAULT_LOGBASE = 2.0d;
    public static final double DEFAULT_POWBASE = 10.0d;
    public static final double DEFAULT_SIGMOID = 10.0d;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.AudioFadeControl$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$exoplayer2$AudioFadeControl$FadeEffectType = null;

        static {
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType[] r0 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.android.exoplayer2.AudioFadeControl.AnonymousClass1.$SwitchMap$com$google$android$exoplayer2$AudioFadeControl$FadeEffectType = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.EXPONENTIAL     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.google.android.exoplayer2.AudioFadeControl.AnonymousClass1.$SwitchMap$com$google$android$exoplayer2$AudioFadeControl$FadeEffectType     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.LOGARITHMIC     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.google.android.exoplayer2.AudioFadeControl.AnonymousClass1.$SwitchMap$com$google$android$exoplayer2$AudioFadeControl$FadeEffectType     // Catch: java.lang.NoSuchFieldError -> L28
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.SIGMOID     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class AudioFadeTransition {
        private double coefficient;
        private long durationUs;
        private com.google.android.exoplayer2.AudioFadeControl.FadeEffectType effectType;
        private long startUs;

        public AudioFadeTransition() {
                r6 = this;
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.NONE
                r2 = 12000000(0xb71b00, double:5.9287878E-317)
                r4 = 0
                r0 = r6
                r0.<init>(r1, r2, r4)
                return
        }

        public AudioFadeTransition(com.google.android.exoplayer2.AudioFadeControl.FadeEffectType r4) {
                r3 = this;
                r3.<init>()
                r3.effectType = r4
                r0 = 12000000(0xb71b00, double:5.9287878E-317)
                r3.durationUs = r0
                int[] r0 = com.google.android.exoplayer2.AudioFadeControl.AnonymousClass1.$SwitchMap$com$google$android$exoplayer2$AudioFadeControl$FadeEffectType
                int r4 = r4.ordinal()
                r4 = r0[r4]
                r0 = 1
                r1 = 4621819117588971520(0x4024000000000000, double:10.0)
                if (r4 == r0) goto L2a
                r0 = 2
                if (r4 == r0) goto L25
                r0 = 3
                if (r4 == r0) goto L22
                r0 = 0
                r3.coefficient = r0
                return
            L22:
                r3.coefficient = r1
                return
            L25:
                r0 = 4611686018427387904(0x4000000000000000, double:2.0)
                r3.coefficient = r0
                return
            L2a:
                r3.coefficient = r1
                return
        }

        public AudioFadeTransition(com.google.android.exoplayer2.AudioFadeControl.FadeEffectType r1, long r2, double r4) {
                r0 = this;
                r0.<init>()
                r0.effectType = r1
                r0.durationUs = r2
                r0.coefficient = r4
                return
        }

        public AudioFadeTransition(com.google.android.exoplayer2.AudioFadeControl.FadeEffectType r1, long r2, long r4) {
                r0 = this;
                r0.<init>()
                r0.effectType = r1
                r0.startUs = r2
                r0.durationUs = r4
                int[] r2 = com.google.android.exoplayer2.AudioFadeControl.AnonymousClass1.$SwitchMap$com$google$android$exoplayer2$AudioFadeControl$FadeEffectType
                int r1 = r1.ordinal()
                r1 = r2[r1]
                r2 = 1
                r3 = 4621819117588971520(0x4024000000000000, double:10.0)
                if (r1 == r2) goto L29
                r2 = 2
                if (r1 == r2) goto L24
                r2 = 3
                if (r1 == r2) goto L21
                r1 = 0
                r0.coefficient = r1
                return
            L21:
                r0.coefficient = r3
                return
            L24:
                r1 = 4611686018427387904(0x4000000000000000, double:2.0)
                r0.coefficient = r1
                return
            L29:
                r0.coefficient = r3
                return
        }

        public double getCoefficient() {
                r2 = this;
                double r0 = r2.coefficient
                return r0
        }

        public long getDurationUs() {
                r2 = this;
                long r0 = r2.durationUs
                return r0
        }

        public com.google.android.exoplayer2.AudioFadeControl.FadeEffectType getEffectType() {
                r0 = this;
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = r0.effectType
                return r0
        }

        public long getStartUs() {
                r2 = this;
                long r0 = r2.startUs
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum FadeEffectType extends java.lang.Enum<com.google.android.exoplayer2.AudioFadeControl.FadeEffectType> {
        private static final /* synthetic */ com.google.android.exoplayer2.AudioFadeControl.FadeEffectType[] $VALUES = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadeEffectType CONSTANT_POWER = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadeEffectType CUBIC = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadeEffectType EXPONENTIAL = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadeEffectType LINEAR = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadeEffectType LOGARITHMIC = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadeEffectType NONE = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadeEffectType SIGMOID = null;

        private static /* synthetic */ com.google.android.exoplayer2.AudioFadeControl.FadeEffectType[] $values() {
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.NONE
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.LINEAR
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r2 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.CUBIC
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r3 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.EXPONENTIAL
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r4 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.LOGARITHMIC
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r5 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.CONSTANT_POWER
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r6 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.SIGMOID
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType[] r0 = new com.google.android.exoplayer2.AudioFadeControl.FadeEffectType[]{r0, r1, r2, r3, r4, r5, r6}
                return r0
        }

        static {
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = new com.google.android.exoplayer2.AudioFadeControl$FadeEffectType
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.NONE = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = new com.google.android.exoplayer2.AudioFadeControl$FadeEffectType
                java.lang.String r1 = "LINEAR"
                r2 = 1
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.LINEAR = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = new com.google.android.exoplayer2.AudioFadeControl$FadeEffectType
                java.lang.String r1 = "CUBIC"
                r2 = 2
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.CUBIC = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = new com.google.android.exoplayer2.AudioFadeControl$FadeEffectType
                java.lang.String r1 = "EXPONENTIAL"
                r2 = 3
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.EXPONENTIAL = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = new com.google.android.exoplayer2.AudioFadeControl$FadeEffectType
                java.lang.String r1 = "LOGARITHMIC"
                r2 = 4
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.LOGARITHMIC = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = new com.google.android.exoplayer2.AudioFadeControl$FadeEffectType
                java.lang.String r1 = "CONSTANT_POWER"
                r2 = 5
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.CONSTANT_POWER = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = new com.google.android.exoplayer2.AudioFadeControl$FadeEffectType
                java.lang.String r1 = "SIGMOID"
                r2 = 6
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.SIGMOID = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType[] r0 = $values()
                com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.$VALUES = r0
                return
        }

        private FadeEffectType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.google.android.exoplayer2.AudioFadeControl.FadeEffectType valueOf(java.lang.String r1) {
                java.lang.Class<com.google.android.exoplayer2.AudioFadeControl$FadeEffectType> r0 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r1 = (com.google.android.exoplayer2.AudioFadeControl.FadeEffectType) r1
                return r1
        }

        public static com.google.android.exoplayer2.AudioFadeControl.FadeEffectType[] values() {
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType[] r0 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.android.exoplayer2.AudioFadeControl$FadeEffectType[] r0 = (com.google.android.exoplayer2.AudioFadeControl.FadeEffectType[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum FadePhase extends java.lang.Enum<com.google.android.exoplayer2.AudioFadeControl.FadePhase> {
        private static final /* synthetic */ com.google.android.exoplayer2.AudioFadeControl.FadePhase[] $VALUES = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadePhase COMPLETED = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadePhase FADE_IN = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadePhase FADE_OUT = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadePhase IDLE = null;

        private static /* synthetic */ com.google.android.exoplayer2.AudioFadeControl.FadePhase[] $values() {
                com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE
                com.google.android.exoplayer2.AudioFadeControl$FadePhase r1 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_OUT
                com.google.android.exoplayer2.AudioFadeControl$FadePhase r2 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_IN
                com.google.android.exoplayer2.AudioFadeControl$FadePhase r3 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.COMPLETED
                com.google.android.exoplayer2.AudioFadeControl$FadePhase[] r0 = new com.google.android.exoplayer2.AudioFadeControl.FadePhase[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = new com.google.android.exoplayer2.AudioFadeControl$FadePhase
                java.lang.String r1 = "IDLE"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadePhase.IDLE = r0
                com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = new com.google.android.exoplayer2.AudioFadeControl$FadePhase
                java.lang.String r1 = "FADE_OUT"
                r2 = 1
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_OUT = r0
                com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = new com.google.android.exoplayer2.AudioFadeControl$FadePhase
                java.lang.String r1 = "FADE_IN"
                r2 = 2
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_IN = r0
                com.google.android.exoplayer2.AudioFadeControl$FadePhase r0 = new com.google.android.exoplayer2.AudioFadeControl$FadePhase
                java.lang.String r1 = "COMPLETED"
                r2 = 3
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadePhase.COMPLETED = r0
                com.google.android.exoplayer2.AudioFadeControl$FadePhase[] r0 = $values()
                com.google.android.exoplayer2.AudioFadeControl.FadePhase.$VALUES = r0
                return
        }

        private FadePhase(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.google.android.exoplayer2.AudioFadeControl.FadePhase valueOf(java.lang.String r1) {
                java.lang.Class<com.google.android.exoplayer2.AudioFadeControl$FadePhase> r0 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.android.exoplayer2.AudioFadeControl$FadePhase r1 = (com.google.android.exoplayer2.AudioFadeControl.FadePhase) r1
                return r1
        }

        public static com.google.android.exoplayer2.AudioFadeControl.FadePhase[] values() {
                com.google.android.exoplayer2.AudioFadeControl$FadePhase[] r0 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.android.exoplayer2.AudioFadeControl$FadePhase[] r0 = (com.google.android.exoplayer2.AudioFadeControl.FadePhase[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum FadeType extends java.lang.Enum<com.google.android.exoplayer2.AudioFadeControl.FadeType> {
        private static final /* synthetic */ com.google.android.exoplayer2.AudioFadeControl.FadeType[] $VALUES = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadeType FADE_IN = null;
        public static final com.google.android.exoplayer2.AudioFadeControl.FadeType FADE_OUT = null;

        private static /* synthetic */ com.google.android.exoplayer2.AudioFadeControl.FadeType[] $values() {
                com.google.android.exoplayer2.AudioFadeControl$FadeType r0 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN
                com.google.android.exoplayer2.AudioFadeControl$FadeType r1 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT
                com.google.android.exoplayer2.AudioFadeControl$FadeType[] r0 = new com.google.android.exoplayer2.AudioFadeControl.FadeType[]{r0, r1}
                return r0
        }

        static {
                com.google.android.exoplayer2.AudioFadeControl$FadeType r0 = new com.google.android.exoplayer2.AudioFadeControl$FadeType
                java.lang.String r1 = "FADE_IN"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeType r0 = new com.google.android.exoplayer2.AudioFadeControl$FadeType
                java.lang.String r1 = "FADE_OUT"
                r2 = 1
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT = r0
                com.google.android.exoplayer2.AudioFadeControl$FadeType[] r0 = $values()
                com.google.android.exoplayer2.AudioFadeControl.FadeType.$VALUES = r0
                return
        }

        private FadeType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.google.android.exoplayer2.AudioFadeControl.FadeType valueOf(java.lang.String r1) {
                java.lang.Class<com.google.android.exoplayer2.AudioFadeControl$FadeType> r0 = com.google.android.exoplayer2.AudioFadeControl.FadeType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.android.exoplayer2.AudioFadeControl$FadeType r1 = (com.google.android.exoplayer2.AudioFadeControl.FadeType) r1
                return r1
        }

        public static com.google.android.exoplayer2.AudioFadeControl.FadeType[] values() {
                com.google.android.exoplayer2.AudioFadeControl$FadeType[] r0 = com.google.android.exoplayer2.AudioFadeControl.FadeType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.android.exoplayer2.AudioFadeControl$FadeType[] r0 = (com.google.android.exoplayer2.AudioFadeControl.FadeType[]) r0
                return r0
        }
    }

    boolean canFadeBetweenPeriods(com.google.android.exoplayer2.MediaPeriodHolder r1, com.google.android.exoplayer2.MediaPeriodHolder r2);

    void doCrossFade(com.google.android.exoplayer2.MediaPeriodHolder r1, com.google.android.exoplayer2.MediaPeriodHolder r2, long r3) throws com.google.android.exoplayer2.ExoPlaybackException;

    int getCrossFadeDuration();

    com.google.android.exoplayer2.AudioFadeControl.FadePhase getCrossFadePhase();

    int getCrossFadeState();

    int getFadeInRendererIndex();

    int getFadeOutRendererIndex();

    boolean isCrossFadeEnabled();

    boolean isCrossFadeInProgress();

    void maybeDoFadeOut(com.google.android.exoplayer2.MediaPeriodHolder r1, long r2) throws com.google.android.exoplayer2.ExoPlaybackException;

    boolean maybeStartCrossFading(com.google.android.exoplayer2.MediaPeriodHolder r1, com.google.android.exoplayer2.MediaPeriodHolder r2, long r3);

    void pauseFadeOut() throws com.google.android.exoplayer2.ExoPlaybackException;

    void prepareForCrossFade(com.google.android.exoplayer2.MediaPeriodHolder r1, com.google.android.exoplayer2.MediaPeriodHolder r2) throws com.google.android.exoplayer2.ExoPlaybackException;

    void reset() throws com.google.android.exoplayer2.ExoPlaybackException;

    void resumeFadeOut() throws com.google.android.exoplayer2.ExoPlaybackException;

    void setCrossFadeDuration(int r1);

    void setCrossFadeState(int r1);

    void setFadeAudioEffect(com.google.android.exoplayer2.AudioFadeControl.FadeType r1, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition r2);
}
