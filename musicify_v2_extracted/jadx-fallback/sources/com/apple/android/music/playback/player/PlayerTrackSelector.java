package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerTrackSelector extends com.google.android.exoplayer2.trackselection.DefaultTrackSelector {
    private static final int FORMAT_HIGH_BITRATE_LIMIT = 600000;
    private static final int FORMAT_SUPPORT_MASK = 7;
    public static final java.lang.String SECURITY_LEVEL_PROPERTY_KEY = "securityLevel";
    private static final java.lang.String TAG = "PlayerTrackSelector";
    public static final java.lang.String WIDEVINE_L3 = "L3";
    private final com.google.android.exoplayer2.audio.AudioCapabilities audioCapabilities;
    private final com.google.android.exoplayer2.AudioFadeControl fadeControl;
    private com.apple.android.music.playback.player.MediaPlayer player;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private com.apple.android.music.playback.queue.PlaybackQueueManager queueManager;
    private final com.google.android.exoplayer2.Renderer[] renderers;
    private java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> targetedTrackFormat;

    /* JADX INFO: compiled from: MusicApp */
    public static final class FormatScore implements java.lang.Comparable<com.apple.android.music.playback.player.PlayerTrackSelector.FormatScore> {
        private static final int CODEC_AAC = 1;
        private static final int CODEC_ALAC = 2;
        private static final int CODEC_EAC3_JOC = 3;
        private static final int CODEC_UNKNOWN = 0;
        private final int bitDepth;
        private final int bitrate;
        private final int channelCount;
        private final int codecScore;
        private final int sampleRate;

        public FormatScore(com.google.android.exoplayer2.Format r2) {
                r1 = this;
                r1.<init>()
                boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.k(r2)
                if (r0 == 0) goto Ld
                r0 = 1
                r1.codecScore = r0
                goto L24
            Ld:
                boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.l(r2)
                if (r0 == 0) goto L17
                r0 = 2
                r1.codecScore = r0
                goto L24
            L17:
                boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.m(r2)
                if (r0 == 0) goto L21
                r0 = 3
                r1.codecScore = r0
                goto L24
            L21:
                r0 = 0
                r1.codecScore = r0
            L24:
                int r0 = r2.channelCount
                r1.channelCount = r0
                int r0 = r2.sampleRate
                r1.sampleRate = r0
                int r0 = r2.bitrate
                r1.bitrate = r0
                int r2 = r2.bitDepth
                r1.bitDepth = r2
                return
        }

        private static int compareInts(int r0, int r1) {
                if (r0 <= r1) goto L4
                r0 = 1
                return r0
            L4:
                if (r1 <= r0) goto L8
                r0 = -1
                return r0
            L8:
                r0 = 0
                return r0
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(com.apple.android.music.playback.player.PlayerTrackSelector.FormatScore r3) {
                r2 = this;
                int r0 = r2.codecScore
                int r1 = r3.codecScore
                if (r0 == r1) goto Lb
                int r2 = compareInts(r0, r1)
                return r2
            Lb:
                int r0 = r2.channelCount
                int r1 = r3.channelCount
                if (r0 == r1) goto L16
                int r2 = compareInts(r0, r1)
                return r2
            L16:
                int r0 = r2.sampleRate
                int r1 = r3.sampleRate
                if (r0 == r1) goto L21
                int r2 = compareInts(r0, r1)
                return r2
            L21:
                int r0 = r2.bitrate
                int r1 = r3.bitrate
                if (r0 == r1) goto L2c
                int r2 = compareInts(r0, r1)
                return r2
            L2c:
                int r2 = r2.bitDepth
                int r3 = r3.bitDepth
                if (r2 == r3) goto L37
                int r2 = compareInts(r2, r3)
                return r2
            L37:
                r2 = 0
                return r2
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(com.apple.android.music.playback.player.PlayerTrackSelector.FormatScore r1) {
                r0 = this;
                com.apple.android.music.playback.player.PlayerTrackSelector$FormatScore r1 = (com.apple.android.music.playback.player.PlayerTrackSelector.FormatScore) r1
                int r0 = r0.compareTo2(r1)
                return r0
        }
    }

    public PlayerTrackSelector(com.apple.android.music.playback.player.MediaPlayerContext r3, com.google.android.exoplayer2.AudioFadeControl r4, com.google.android.exoplayer2.Renderer[] r5, com.google.android.exoplayer2.audio.AudioCapabilities r6) {
            r2 = this;
            android.content.Context r0 = r3.getApplicationContext()
            com.google.android.exoplayer2.trackselection.TrackSelection$Factory r1 = buildAdaptiveTrackSelectionFactory(r3)
            r2.<init>(r0, r1)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.targetedTrackFormat = r0
            r2.playerContext = r3
            r2.fadeControl = r4
            r2.renderers = r5
            r3 = 0
            r2.player = r3
            r2.queueManager = r3
            r2.audioCapabilities = r6
            return
    }

    public static /* synthetic */ boolean a(com.apple.android.music.playback.player.PlayerTrackSelector r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = r0.isDolbyAtmosStream(r1)
            return r0
    }

    public static /* synthetic */ boolean b(com.google.android.exoplayer2.util.Predicate r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = lambda$getSpatialAudioAdaptiveTracks$1(r0, r1)
            return r0
    }

    private static com.google.android.exoplayer2.trackselection.TrackSelection.Factory buildAdaptiveTrackSelectionFactory(com.apple.android.music.playback.player.MediaPlayerContext r0) {
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.isAdaptiveVariantSelectionEnabled()
            if (r0 == 0) goto L10
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$Factory r0 = new com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$Factory
            r0.<init>()
            return r0
        L10:
            com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory r0 = new com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory
            r0.<init>()
            return r0
    }

    public static /* synthetic */ boolean c(com.google.android.exoplayer2.Format r0) {
            boolean r0 = isAac(r0)
            return r0
    }

    private boolean containsVariant(com.google.android.exoplayer2.source.TrackGroup r3, com.google.android.exoplayer2.util.Predicate<com.google.android.exoplayer2.Format> r4) {
            r2 = this;
            r2 = 0
            r0 = r2
        L2:
            int r1 = r3.length
            if (r0 >= r1) goto L15
            com.google.android.exoplayer2.Format r1 = r3.getFormat(r0)
            boolean r1 = r4.evaluate(r1)
            if (r1 == 0) goto L12
            r2 = 1
            return r2
        L12:
            int r0 = r0 + 1
            goto L2
        L15:
            return r2
    }

    public static /* synthetic */ boolean d(boolean r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = lambda$getLosslessAdaptiveVariants$3(r0, r1)
            return r0
    }

    public static /* synthetic */ boolean e(com.apple.android.music.playback.player.PlayerTrackSelector r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = r0.lambda$getDolbyAudioPredicate$2(r1)
            return r0
    }

    public static /* synthetic */ boolean f(java.util.Set r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = lambda$getForcedVariantSelections$6(r0, r1)
            return r0
    }

    public static /* synthetic */ boolean g(com.apple.android.music.playback.player.PlayerTrackSelector r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = r0.isDolbyAudioStream(r1)
            return r0
    }

    private java.util.ArrayList<java.lang.Integer> getAacAdaptiveVariants(com.google.android.exoplayer2.source.TrackGroup r6, int[] r7, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r8) {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            H4.a r1 = new H4.a
            r1.<init>()
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r5.playerContext
            r3 = 0
            int r2 = r2.getPreferredVariant(r3)
            r4 = 1
            if (r2 < r4) goto L15
            r3 = r4
        L15:
            J4.C3 r2 = new J4.C3
            r2.<init>(r3)
            boolean r1 = r5.containsVariant(r6, r1)
            if (r1 == 0) goto L24
            java.util.ArrayList r0 = r5.selectVariants(r6, r7, r8, r2)
        L24:
            r0.size()
            return r0
    }

    private com.apple.android.music.playback.model.PlayerMediaItem getCurrentItem(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r4) {
            r3 = this;
            java.lang.Object r4 = r4.periodUid
            r0 = 0
            if (r4 != 0) goto L6
            return r0
        L6:
            java.lang.Long r4 = (java.lang.Long) r4     // Catch: java.lang.Exception -> L2c
            long r1 = r4.longValue()     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.playback.queue.PlaybackQueueManager r4 = r3.queueManager
            int r4 = r4.indexOfId(r1)
            if (r4 < 0) goto L2b
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r3.queueManager
            int r1 = r1.getItemCount()
            if (r4 < r1) goto L1d
            goto L2b
        L1d:
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r3.queueManager
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r3.getItemAtIndex(r4)
            if (r3 != 0) goto L26
            return r0
        L26:
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r3.getItem()
            return r3
        L2b:
            return r0
        L2c:
            r3 = move-exception
            r3.toString()
            return r0
    }

    private com.google.android.exoplayer2.util.Predicate<com.google.android.exoplayer2.Format> getDolbyAudioPredicate(com.google.android.exoplayer2.source.TrackGroup r4) {
            r3 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r3.playerContext
            boolean r0 = r0.isHighBitrateAtmosEnabled()
            G8.i r1 = new G8.i
            r2 = 5
            r1.<init>(r3, r2)
            boolean r1 = r3.containsVariant(r4, r1)
            J4.U r2 = new J4.U
            r2.<init>(r3)
            boolean r4 = r3.containsVariant(r4, r2)
            boolean r2 = r3.isDolbyAtmosEnabled()
            if (r2 == 0) goto L30
            if (r1 == 0) goto L30
            if (r0 == 0) goto L2a
            G8.i r4 = new G8.i
            r0 = 5
            r4.<init>(r3, r0)
            return r4
        L2a:
            G8.k r4 = new G8.k
            r4.<init>(r3)
            return r4
        L30:
            boolean r0 = r3.isDolbyAudioEnabled()
            if (r0 == 0) goto L3e
            if (r4 == 0) goto L3e
            J4.U r4 = new J4.U
            r4.<init>(r3)
            return r4
        L3e:
            r3 = 0
            return r3
    }

    private java.util.ArrayList<java.lang.Integer> getDownloadedAdaptiveVariants(com.google.android.exoplayer2.source.TrackGroup r2, int[] r3, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r4) {
            r1 = this;
            com.apple.android.music.playback.player.u r0 = new com.apple.android.music.playback.player.u
            r0.<init>(r1, r2, r3, r4)
            java.util.ArrayList r1 = r1.selectVariants(r2, r3, r4, r0)
            r1.size()
            return r1
    }

    private java.util.ArrayList<java.lang.Integer> getForcedVariantSelections(com.google.android.exoplayer2.source.TrackGroup r4, int[] r5, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r6) {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r3.playerContext
            java.util.Set r1 = r1.getForceSelectedTrackVariants()
            java.lang.String r2 = ", "
            java.lang.String.join(r2, r1)
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r3.playerContext
            boolean r2 = r2.isForceTrackSelectionEnabled()
            if (r2 == 0) goto L2e
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L1f
            goto L2e
        L1f:
            J4.N0 r0 = new J4.N0
            r2 = 9
            r0.<init>(r1, r2)
            java.util.ArrayList r3 = r3.selectVariants(r4, r5, r6, r0)
            r3.size()
            return r3
        L2e:
            return r0
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    public static int getFormatSupport(int r0) {
            r0 = r0 & 7
            return r0
    }

    private java.util.ArrayList<java.lang.Integer> getLosslessAdaptiveVariants(com.google.android.exoplayer2.source.TrackGroup r7, int[] r8, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r9) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r6.playerContext
            r2 = 0
            int r1 = r1.getPreferredVariant(r2)
            r3 = 2
            r4 = 1
            r5 = 3
            if (r1 == r3) goto L16
            if (r1 != r5) goto L14
            goto L16
        L14:
            r3 = r2
            goto L17
        L16:
            r3 = r4
        L17:
            if (r1 != r5) goto L1a
            r2 = r4
        L1a:
            if (r3 != 0) goto L1d
            return r0
        L1d:
            com.apple.android.music.playback.player.v r1 = new com.apple.android.music.playback.player.v
            r1.<init>(r2)
            boolean r2 = r6.containsVariant(r7, r1)
            if (r2 == 0) goto L32
            J4.Z r0 = new J4.Z
            r2 = 6
            r0.<init>(r1, r2)
            java.util.ArrayList r0 = r6.selectVariants(r7, r8, r9, r0)
        L32:
            r0.size()
            return r0
    }

    private java.util.ArrayList<java.lang.Integer> getSpatialAudioAdaptiveTracks(com.google.android.exoplayer2.source.TrackGroup r4, int[] r5, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r6) {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.exoplayer2.util.Predicate r1 = r3.getDolbyAudioPredicate(r4)
            if (r1 == 0) goto L15
            G8.l r0 = new G8.l
            r2 = 5
            r0.<init>(r1, r2)
            java.util.ArrayList r0 = r3.selectVariants(r4, r5, r6, r0)
        L15:
            r0.size()
            return r0
    }

    private int getTargetTrackIndex(com.google.android.exoplayer2.source.TrackGroup r5, java.util.ArrayList<java.lang.Integer> r6) {
            r4 = this;
            java.util.Iterator r4 = r6.iterator()
            r6 = 0
            r0 = -1
        L6:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r4.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.google.android.exoplayer2.Format r2 = r5.getFormat(r1)
            com.apple.android.music.playback.player.PlayerTrackSelector$FormatScore r3 = new com.apple.android.music.playback.player.PlayerTrackSelector$FormatScore
            r3.<init>(r2)
            if (r6 == 0) goto L27
            int r2 = r3.compareTo2(r6)
            if (r2 <= 0) goto L6
        L27:
            r0 = r1
            r6 = r3
            goto L6
        L2a:
            return r0
    }

    public static /* synthetic */ boolean h(com.apple.android.music.playback.player.v r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = lambda$getLosslessAdaptiveVariants$4(r0, r1)
            return r0
    }

    public static /* synthetic */ boolean i(com.apple.android.music.playback.player.PlayerTrackSelector r0, com.google.android.exoplayer2.source.TrackGroup r1, int[] r2, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r3, com.google.android.exoplayer2.Format r4) {
            boolean r0 = r0.lambda$getDownloadedAdaptiveVariants$0(r1, r2, r3, r4)
            return r0
    }

    private static boolean isAac(com.google.android.exoplayer2.Format r3) {
            java.lang.String r0 = com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r3)
            r1 = 0
            if (r0 == 0) goto L18
            java.lang.String r2 = "downmix"
            boolean r2 = r0.contains(r2)
            if (r2 != 0) goto L17
            java.lang.String r2 = "binaural"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L18
        L17:
            return r1
        L18:
            java.lang.String r0 = r3.codecs
            java.lang.String r2 = "mp4a.40.2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L38
            java.lang.String r0 = "mp4a.40.5"
            java.lang.String r2 = r3.codecs
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L38
            java.lang.String r0 = "audio/mp4a-latm"
            java.lang.String r3 = r3.sampleMimeType
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L37
            goto L38
        L37:
            return r1
        L38:
            r3 = 1
            return r3
    }

    private static boolean isAlac(com.google.android.exoplayer2.Format r1) {
            java.lang.String r0 = "alac"
            java.lang.String r1 = r1.codecs
            boolean r1 = r0.equals(r1)
            return r1
    }

    private static boolean isBinaural(com.google.android.exoplayer2.Format r1) {
            java.lang.String r1 = com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r1)
            if (r1 != 0) goto L8
            r1 = 0
            return r1
        L8:
            java.lang.String r0 = "binaural"
            boolean r1 = r1.contains(r0)
            return r1
    }

    private boolean isDolbyAtmosEnabled() {
            r1 = this;
            com.google.android.exoplayer2.audio.AudioCapabilities r0 = r1.audioCapabilities
            boolean r0 = com.apple.android.music.util.AudioDeviceCapabilities.isDolbyAtmosAvailable(r0)
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            boolean r1 = r1.isSpatialAudioSettingEnabled()
            return r1
    }

    private boolean isDolbyAtmosStream(com.google.android.exoplayer2.Format r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            java.lang.String r0 = "audio/eac3-joc"
            java.lang.String r1 = r1.sampleMimeType
            boolean r0 = r0.equals(r1)
            return r0
    }

    private boolean isDolbyAudioEnabled() {
            r3 = this;
            com.google.android.exoplayer2.audio.AudioCapabilities r0 = r3.audioCapabilities
            java.lang.String r1 = "audio/eac3"
            boolean r1 = com.apple.android.music.util.AudioDeviceCapabilities.b(r1, r0)
            java.lang.String r2 = "audio/ac3"
            boolean r0 = com.apple.android.music.util.AudioDeviceCapabilities.b(r2, r0)
            if (r0 == 0) goto L17
            if (r1 == 0) goto L17
            boolean r3 = r3.isSpatialAudioSettingEnabled()
            return r3
        L17:
            r3 = 0
            return r3
    }

    private boolean isDolbyAudioStream(com.google.android.exoplayer2.Format r3) {
            r2 = this;
            r2 = 0
            if (r3 != 0) goto L4
            return r2
        L4:
            java.lang.String r0 = "audio/ac3"
            java.lang.String r1 = r3.sampleMimeType
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1a
            java.lang.String r0 = "audio/eac3"
            java.lang.String r3 = r3.sampleMimeType
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L19
            goto L1a
        L19:
            return r2
        L1a:
            r2 = 1
            return r2
    }

    private static boolean isDownmix(com.google.android.exoplayer2.Format r1) {
            java.lang.String r1 = com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r1)
            if (r1 != 0) goto L8
            r1 = 0
            return r1
        L8:
            java.lang.String r0 = "downmix"
            boolean r1 = r1.contains(r0)
            return r1
    }

    private static boolean isEac3joc(com.google.android.exoplayer2.Format r1) {
            java.lang.String r0 = "ec+3"
            java.lang.String r1 = r1.codecs
            boolean r1 = r0.equals(r1)
            return r1
    }

    private boolean isSpatialAudioSettingEnabled() {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r1.playerContext
            com.apple.android.music.playback.model.DolbyAtmosState r1 = r1.getDolbyAtmosState()
            java.util.Objects.toString(r1)
            com.apple.android.music.playback.model.DolbyAtmosState r0 = com.apple.android.music.playback.model.DolbyAtmosState.ALWAYS_ON
            if (r0 == r1) goto L14
            com.apple.android.music.playback.model.DolbyAtmosState r0 = com.apple.android.music.playback.model.DolbyAtmosState.AUTOMATIC
            if (r0 != r1) goto L12
            goto L14
        L12:
            r1 = 0
            return r1
        L14:
            r1 = 1
            return r1
    }

    public static /* synthetic */ boolean j(boolean r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = lambda$getAacAdaptiveVariants$5(r0, r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean k(com.google.android.exoplayer2.Format r0) {
            boolean r0 = isAac(r0)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean l(com.google.android.exoplayer2.Format r0) {
            boolean r0 = isAlac(r0)
            return r0
    }

    private static /* synthetic */ boolean lambda$getAacAdaptiveVariants$5(boolean r1, com.google.android.exoplayer2.Format r2) {
            boolean r0 = isAac(r2)
            if (r0 == 0) goto L10
            int r2 = r2.bitrate
            r0 = 256000(0x3e800, float:3.58732E-40)
            if (r2 < r0) goto Le
            return r1
        Le:
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    private /* synthetic */ boolean lambda$getDolbyAudioPredicate$2(com.google.android.exoplayer2.Format r1) {
            r0 = this;
            boolean r0 = r0.isDolbyAtmosStream(r1)
            if (r0 == 0) goto Lf
            int r0 = r1.bitrate
            r1 = 600000(0x927c0, float:8.40779E-40)
            if (r0 >= r1) goto Lf
            r0 = 1
            return r0
        Lf:
            r0 = 0
            return r0
    }

    private /* synthetic */ boolean lambda$getDownloadedAdaptiveVariants$0(com.google.android.exoplayer2.source.TrackGroup r1, int[] r2, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r3, com.google.android.exoplayer2.Format r4) {
            r0 = this;
            java.util.ArrayList r1 = r0.getSpatialAudioAdaptiveTracks(r1, r2, r3)
            boolean r1 = r1.isEmpty()
            boolean r2 = r0.isDolbyAtmosStream(r4)
            if (r2 == 0) goto L16
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r0.playerContext
            boolean r2 = r2.isAtmosEnabled()
            if (r2 != 0) goto L2c
        L16:
            boolean r2 = isAlac(r4)
            if (r2 == 0) goto L26
            if (r1 == 0) goto L26
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.playerContext
            boolean r0 = r0.isLosslessEnabled()
            if (r0 != 0) goto L2c
        L26:
            boolean r0 = isAac(r4)
            if (r0 == 0) goto L2e
        L2c:
            r0 = 1
            goto L2f
        L2e:
            r0 = 0
        L2f:
            java.util.Objects.toString(r4)
            return r0
    }

    private static /* synthetic */ boolean lambda$getForcedVariantSelections$6(java.util.Set r2, com.google.android.exoplayer2.Format r3) {
            java.util.Iterator r2 = r2.iterator()
        L4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r3)
            if (r1 == 0) goto L4
            boolean r0 = r1.endsWith(r0)
            if (r0 == 0) goto L4
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
    }

    private static /* synthetic */ boolean lambda$getLosslessAdaptiveVariants$3(boolean r1, com.google.android.exoplayer2.Format r2) {
            boolean r0 = isAlac(r2)
            if (r0 == 0) goto L10
            int r2 = r2.sampleRate
            r0 = 48000(0xbb80, float:6.7262E-41)
            if (r2 <= r0) goto Le
            return r1
        Le:
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    private static /* synthetic */ boolean lambda$getLosslessAdaptiveVariants$4(com.google.android.exoplayer2.util.Predicate r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = r0.evaluate(r1)
            if (r0 != 0) goto Lf
            boolean r0 = isAac(r1)
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            return r0
        Lf:
            r0 = 1
            return r0
    }

    private static /* synthetic */ boolean lambda$getSpatialAudioAdaptiveTracks$1(com.google.android.exoplayer2.util.Predicate r0, com.google.android.exoplayer2.Format r1) {
            boolean r0 = r0.evaluate(r1)
            if (r0 != 0) goto Lf
            boolean r0 = isDownmix(r1)
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            return r0
        Lf:
            r0 = 1
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean m(com.google.android.exoplayer2.Format r0) {
            boolean r0 = isEac3joc(r0)
            return r0
    }

    private android.util.Pair<com.google.android.exoplayer2.trackselection.TrackSelection.Definition, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore> selectAudioTrackWithSettings(com.google.android.exoplayer2.source.TrackGroupArray r10, int[][] r11, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r12, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r13) {
            r9 = this;
            int r0 = r10.length
            if (r13 != 0) goto L7
            java.lang.String r0 = "null"
            goto L9
        L7:
            java.lang.Object r0 = r13.periodUid
        L9:
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.model.PlayerMediaItem r13 = r9.getCurrentItem(r13)
            r0 = 0
            if (r13 == 0) goto Lef
            int r1 = r13.getType()
            r2 = 1
            if (r1 == r2) goto L1c
            goto Lef
        L1c:
            r13.getPlaybackStoreId()
            r13.getTitle()
            r13.getArtistName()
            int r1 = r13.getDownloadMediaAssetType()
            r3 = 2
            r4 = 0
            if (r1 != r3) goto L2e
            goto L2f
        L2e:
            r2 = r4
        L2f:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3 = r4
        L35:
            int r5 = r10.length
            if (r3 >= r5) goto Lef
            com.google.android.exoplayer2.source.TrackGroup r5 = r10.get(r3)
            r6 = r11[r3]
            int r7 = r5.length
            if (r2 == 0) goto L47
            java.util.ArrayList r1 = r9.getDownloadedAdaptiveVariants(r5, r6, r12)
        L47:
            boolean r7 = r1.isEmpty()
            if (r7 == 0) goto L59
            com.apple.android.music.playback.player.MediaPlayerContext r7 = r9.playerContext
            boolean r7 = r7.isAtmosEnabled()
            if (r7 == 0) goto L59
            java.util.ArrayList r1 = r9.getSpatialAudioAdaptiveTracks(r5, r6, r12)
        L59:
            boolean r7 = r1.isEmpty()
            if (r7 == 0) goto L6b
            com.apple.android.music.playback.player.MediaPlayerContext r7 = r9.playerContext
            boolean r7 = r7.isLosslessEnabled()
            if (r7 == 0) goto L6b
            java.util.ArrayList r1 = r9.getLosslessAdaptiveVariants(r5, r6, r12)
        L6b:
            boolean r7 = r1.isEmpty()
            if (r7 == 0) goto L75
            java.util.ArrayList r1 = r9.getAacAdaptiveVariants(r5, r6, r12)
        L75:
            boolean r7 = r1.isEmpty()
            if (r7 != 0) goto Leb
            int r11 = r9.getTargetTrackIndex(r5, r1)
            com.google.android.exoplayer2.Format r0 = r5.getFormat(r11)
            java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> r2 = r9.targetedTrackFormat
            java.lang.String r5 = r13.getSubscriptionStoreId()
            long r7 = r9.parseLong(r5)
            java.lang.Long r5 = java.lang.Long.valueOf(r7)
            r2.put(r5, r0)
            r13.getSubscriptionStoreId()
            r13.getTitle()
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r0)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore r13 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore
            r2 = r6[r11]
            r13.<init>(r0, r12, r2)
            com.apple.android.music.playback.player.MediaPlayerContext r9 = r9.playerContext
            boolean r9 = r9.isBitStreamSwitchingEnabled()
            if (r9 != 0) goto Lb9
            r1.clear()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            r1.add(r9)
        Lb9:
            int r9 = r1.size()
            int[] r9 = new int[r9]
        Lbf:
            int r11 = r1.size()
            if (r4 >= r11) goto Ld4
            java.lang.Object r11 = r1.get(r4)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            r9[r4] = r11
            int r4 = r4 + 1
            goto Lbf
        Ld4:
            java.util.Objects.toString(r0)
            com.google.android.exoplayer2.source.TrackGroup r10 = r10.get(r3)
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r11 = new com.google.android.exoplayer2.trackselection.TrackSelection$Definition
            r11.<init>(r10, r9)
            java.lang.Object r9 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r13)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore r9 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore) r9
            android.util.Pair r9 = android.util.Pair.create(r11, r9)
            return r9
        Leb:
            int r3 = r3 + 1
            goto L35
        Lef:
            return r0
    }

    private java.util.ArrayList<java.lang.Integer> selectVariants(com.google.android.exoplayer2.source.TrackGroup r5, int[] r6, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r7, com.google.android.exoplayer2.util.Predicate<com.google.android.exoplayer2.Format> r8) {
            r4 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L42
            r1 = r6[r0]
            boolean r2 = r7.exceedRendererCapabilitiesIfNecessary
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector.isSupported(r1, r2)
            com.google.android.exoplayer2.Format r1 = r5.getFormat(r0)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore r2 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore
            r3 = r6[r0]
            r2.<init>(r1, r7, r3)
            boolean r2 = r2.isWithinConstraints
            if (r2 != 0) goto L25
            boolean r2 = r7.exceedAudioConstraintsIfNecessary
            if (r2 != 0) goto L25
            goto L3f
        L25:
            if (r8 == 0) goto L38
            boolean r2 = r8.evaluate(r1)
            if (r2 == 0) goto L3f
            java.util.Objects.toString(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r4.add(r1)
            goto L3f
        L38:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r4.add(r1)
        L3f:
            int r0 = r0 + 1
            goto L6
        L42:
            return r4
    }

    private boolean shouldCrossFadeToNextItem() {
            r6 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r6.player
            r0.getPlaybackState()
            com.apple.android.music.playback.player.MediaPlayer r0 = r6.player
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r6.queueManager
            if (r2 != 0) goto L10
            return r1
        L10:
            int r0 = r0.getRepeatMode()
            r2 = 1
            if (r0 == r2) goto L6e
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r6.queueManager
            int r3 = r3.getItemCount()
            if (r3 != r2) goto L23
            r3 = 2
            if (r0 != r3) goto L23
            goto L6e
        L23:
            com.apple.android.music.playback.player.MediaPlayer r0 = r6.player
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getCurrentItem()
            if (r0 != 0) goto L2c
            return r1
        L2c:
            r0.getItem()
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r6.queueManager
            long r4 = r0.getPlaybackQueueId()
            int r3 = r3.indexOfId(r4)
            r4 = -1
            if (r3 != r4) goto L3d
            return r1
        L3d:
            com.apple.android.music.playback.queue.PlaybackQueueManager r4 = r6.queueManager
            int r3 = r4.nextItemIndexForIndex(r3)
            com.apple.android.music.playback.queue.PlaybackQueueManager r6 = r6.queueManager
            com.apple.android.music.playback.model.PlayerQueueItem r6 = r6.getItemAtIndex(r3)
            if (r6 != 0) goto L4c
            return r1
        L4c:
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()
            int r3 = r0.getType()
            if (r3 == r2) goto L5a
            r0.getType()
            return r1
        L5a:
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r6.getItem()
            int r3 = r6.getType()
            if (r3 == r2) goto L68
            r6.getType()
            return r1
        L68:
            boolean r6 = com.apple.android.music.playback.player.PlayerAudioFadeControl.areSequentialItems(r0, r6)
            r6 = r6 ^ r2
            return r6
        L6e:
            return r1
    }

    @Override // com.google.android.exoplayer2.trackselection.MappingTrackSelector
    public int findRenderer(com.google.android.exoplayer2.RendererCapabilities[] r18, com.google.android.exoplayer2.source.TrackGroup r19, int[] r20, boolean r21) throws com.google.android.exoplayer2.ExoPlaybackException {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            int r3 = r1.length
            com.google.android.exoplayer2.AudioFadeControl r4 = r0.fadeControl
            boolean r4 = r4.isCrossFadeEnabled()
            if (r4 == 0) goto L14
            boolean r4 = r0.shouldCrossFadeToNextItem()
            goto L15
        L14:
            r4 = 0
        L15:
            boolean r6 = r0.isDolbyAtmosEnabled()
            boolean r7 = r0.isDolbyAudioEnabled()
            com.google.android.exoplayer2.AudioFadeControl r8 = r0.fadeControl
            r8.isCrossFadeEnabled()
            com.google.android.exoplayer2.AudioFadeControl r8 = r0.fadeControl
            r8.getCrossFadeState()
            r9 = 0
            r10 = 0
            r11 = 1
        L2a:
            int r12 = r1.length
            if (r9 >= r12) goto La7
            r12 = r1[r9]
            com.google.android.exoplayer2.Renderer[] r13 = r0.renderers
            r13 = r13[r9]
            r12.getClass()
            boolean r14 = r13 instanceof com.apple.android.music.playback.renderer.SVAudioRendererV2
            if (r14 == 0) goto L40
            r14 = r13
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r14 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r14
            r14.name()
        L40:
            r13.getState()
            r14 = 0
            r15 = 0
        L45:
            int r5 = r2.length
            if (r14 >= r5) goto L82
            com.google.android.exoplayer2.Format r5 = r2.getFormat(r14)
            com.google.android.exoplayer2.Format r8 = r2.getFormat(r14)
            int r8 = r12.supportsFormat(r8)
            int r8 = getFormatSupport(r8)
            if (r6 == 0) goto L61
            boolean r16 = r0.isDolbyAtmosStream(r5)
            if (r16 != 0) goto L69
        L61:
            if (r7 == 0) goto L6e
            boolean r5 = r0.isDolbyAudioStream(r5)
            if (r5 == 0) goto L6e
        L69:
            r5 = 4
            if (r8 != r5) goto L6e
            int r8 = r8 + 1
        L6e:
            int r15 = java.lang.Math.max(r15, r8)
            com.google.android.exoplayer2.Format r5 = r2.getFormat(r14)
            java.lang.String r5 = r5.sampleMimeType
            com.google.android.exoplayer2.Format r5 = r2.getFormat(r14)
            com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r5)
            int r14 = r14 + 1
            goto L45
        L82:
            r5 = r20[r9]
            if (r5 != 0) goto L88
            r5 = 1
            goto L89
        L88:
            r5 = 0
        L89:
            int r8 = r13.getState()
            if (r8 != 0) goto L91
            r8 = 1
            goto L92
        L91:
            r8 = 0
        L92:
            if (r15 > r10) goto L9c
            if (r15 != r10) goto La4
            if (r21 == 0) goto La4
            if (r11 != 0) goto La4
            if (r5 == 0) goto La4
        L9c:
            if (r4 == 0) goto La1
            if (r8 != 0) goto La1
            goto La4
        La1:
            r11 = r5
            r3 = r9
            r10 = r15
        La4:
            int r9 = r9 + 1
            goto L2a
        La7:
            return r3
    }

    public com.google.android.exoplayer2.Format getTargetTrackFormat(long r3) {
            r2 = this;
            java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> r0 = r2.targetedTrackFormat
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L19
            java.util.HashMap<java.lang.Long, com.google.android.exoplayer2.Format> r2 = r2.targetedTrackFormat
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            com.google.android.exoplayer2.Format r2 = (com.google.android.exoplayer2.Format) r2
            return r2
        L19:
            r2 = 0
            return r2
    }

    public long parseLong(java.lang.String r1) {
            r0 = this;
            long r0 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L5
            return r0
        L5:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector
    public android.util.Pair<com.google.android.exoplayer2.trackselection.TrackSelection.Definition, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore> selectAudioTrack(com.google.android.exoplayer2.source.TrackGroupArray r8, int[][] r9, int r10, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r11, boolean r12, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r13) throws com.google.android.exoplayer2.ExoPlaybackException {
            r7 = this;
            android.util.Pair r12 = r7.selectAudioTrackWithSettings(r8, r9, r11, r13)
            if (r12 == 0) goto L7
            return r12
        L7:
            r5 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r13
            android.util.Pair r7 = super.selectAudioTrack(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public void setMediaPlayer(com.apple.android.music.playback.player.MediaPlayer r1) {
            r0 = this;
            r0.player = r1
            return
    }

    public void setQueueManager(com.apple.android.music.playback.queue.PlaybackQueueManager r1) {
            r0 = this;
            r0.queueManager = r1
            return
    }
}
