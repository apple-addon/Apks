package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultTrackSelector extends com.google.android.exoplayer2.trackselection.MappingTrackSelector {
    private static final float FRACTION_TO_CONSIDER_FULLSCREEN = 0.98f;
    private static final int[] NO_TRACKS = null;
    private static final int WITHIN_RENDERER_CAPABILITIES_BONUS = 1000;
    private boolean allowMultipleAdaptiveSelections;
    private final java.util.concurrent.atomic.AtomicReference<com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters> parametersReference;
    private final com.google.android.exoplayer2.trackselection.TrackSelection.Factory trackSelectionFactory;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.trackselection.DefaultTrackSelector$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class AudioConfigurationTuple {
        public final int channelCount;
        public final java.lang.String mimeType;
        public final int sampleRate;

        public AudioConfigurationTuple(int r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.channelCount = r1
                r0.sampleRate = r2
                r0.mimeType = r3
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L29
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioConfigurationTuple> r3 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioConfigurationTuple.class
                if (r3 == r2) goto L10
                goto L29
            L10:
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioConfigurationTuple r5 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioConfigurationTuple) r5
                int r2 = r4.channelCount
                int r3 = r5.channelCount
                if (r2 != r3) goto L29
                int r2 = r4.sampleRate
                int r3 = r5.sampleRate
                if (r2 != r3) goto L29
                java.lang.String r4 = r4.mimeType
                java.lang.String r5 = r5.mimeType
                boolean r4 = android.text.TextUtils.equals(r4, r5)
                if (r4 == 0) goto L29
                return r0
            L29:
                return r1
        }

        public int hashCode() {
                r2 = this;
                int r0 = r2.channelCount
                int r0 = r0 * 31
                int r1 = r2.sampleRate
                int r0 = r0 + r1
                int r0 = r0 * 31
                java.lang.String r2 = r2.mimeType
                if (r2 == 0) goto L12
                int r2 = r2.hashCode()
                goto L13
            L12:
                r2 = 0
            L13:
                int r0 = r0 + r2
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class AudioTrackScore implements java.lang.Comparable<com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore> {
        private final int bitrate;
        private final int channelCount;
        private final boolean isDefaultSelectionFlag;
        public final boolean isWithinConstraints;
        private final boolean isWithinRendererCapabilities;
        private final java.lang.String language;
        private final int localeLanguageMatchIndex;
        private final int localeLanguageScore;
        private final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters parameters;
        private final int preferredLanguageScore;
        private final int sampleRate;

        public AudioTrackScore(com.google.android.exoplayer2.Format r6, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r7, int r8) {
                r5 = this;
                r5.<init>()
                r5.parameters = r7
                java.lang.String r0 = r6.language
                java.lang.String r0 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.normalizeUndeterminedLanguageToNull(r0)
                r5.language = r0
                r0 = 0
                boolean r8 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.isSupported(r8, r0)
                r5.isWithinRendererCapabilities = r8
                java.lang.String r8 = r7.preferredAudioLanguage
                int r8 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.getFormatLanguageScore(r6, r8, r0)
                r5.preferredLanguageScore = r8
                int r8 = r6.selectionFlags
                r1 = 1
                r8 = r8 & r1
                if (r8 == 0) goto L24
                r8 = r1
                goto L25
            L24:
                r8 = r0
            L25:
                r5.isDefaultSelectionFlag = r8
                int r8 = r6.channelCount
                r5.channelCount = r8
                int r2 = r6.sampleRate
                r5.sampleRate = r2
                int r2 = r6.bitrate
                r5.bitrate = r2
                r3 = -1
                if (r2 == r3) goto L3a
                int r4 = r7.maxAudioBitrate
                if (r2 > r4) goto L41
            L3a:
                if (r8 == r3) goto L42
                int r7 = r7.maxAudioChannelCount
                if (r8 > r7) goto L41
                goto L42
            L41:
                r1 = r0
            L42:
                r5.isWithinConstraints = r1
                java.lang.String[] r7 = com.google.android.exoplayer2.util.Util.getSystemLanguageCodes()
                r8 = r0
            L49:
                int r1 = r7.length
                if (r8 >= r1) goto L59
                r1 = r7[r8]
                int r1 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.getFormatLanguageScore(r6, r1, r0)
                if (r1 <= 0) goto L56
                r0 = r1
                goto L5c
            L56:
                int r8 = r8 + 1
                goto L49
            L59:
                r8 = 2147483647(0x7fffffff, float:NaN)
            L5c:
                r5.localeLanguageMatchIndex = r8
                r5.localeLanguageScore = r0
                return
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore r5) {
                r4 = this;
                boolean r0 = r4.isWithinRendererCapabilities
                boolean r1 = r5.isWithinRendererCapabilities
                r2 = -1
                r3 = 1
                if (r0 == r1) goto Lc
                if (r0 == 0) goto Lb
                return r3
            Lb:
                return r2
            Lc:
                int r0 = r4.preferredLanguageScore
                int r1 = r5.preferredLanguageScore
                if (r0 == r1) goto L17
                int r4 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$300(r0, r1)
                return r4
            L17:
                boolean r0 = r4.isWithinConstraints
                boolean r1 = r5.isWithinConstraints
                if (r0 == r1) goto L21
                if (r0 == 0) goto L20
                return r3
            L20:
                return r2
            L21:
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = r4.parameters
                boolean r0 = r0.forceLowestBitrate
                if (r0 == 0) goto L35
                int r0 = r4.bitrate
                int r1 = r5.bitrate
                int r0 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$400(r0, r1)
                if (r0 == 0) goto L35
                if (r0 <= 0) goto L34
                return r2
            L34:
                return r3
            L35:
                boolean r0 = r4.isDefaultSelectionFlag
                boolean r1 = r5.isDefaultSelectionFlag
                if (r0 == r1) goto L3f
                if (r0 == 0) goto L3e
                return r3
            L3e:
                return r2
            L3f:
                int r0 = r4.localeLanguageMatchIndex
                int r1 = r5.localeLanguageMatchIndex
                if (r0 == r1) goto L4b
                int r4 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$300(r0, r1)
                int r4 = -r4
                return r4
            L4b:
                int r0 = r4.localeLanguageScore
                int r1 = r5.localeLanguageScore
                if (r0 == r1) goto L56
                int r4 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$300(r0, r1)
                return r4
            L56:
                boolean r0 = r4.isWithinConstraints
                if (r0 == 0) goto L5f
                boolean r0 = r4.isWithinRendererCapabilities
                if (r0 == 0) goto L5f
                r2 = r3
            L5f:
                int r0 = r4.channelCount
                int r1 = r5.channelCount
                if (r0 == r1) goto L6b
                int r4 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$300(r0, r1)
                int r4 = r4 * r2
                return r4
            L6b:
                int r0 = r4.sampleRate
                int r1 = r5.sampleRate
                if (r0 == r1) goto L77
                int r4 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$300(r0, r1)
                int r4 = r4 * r2
                return r4
            L77:
                java.lang.String r0 = r4.language
                java.lang.String r1 = r5.language
                boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r1)
                if (r0 == 0) goto L8b
                int r4 = r4.bitrate
                int r5 = r5.bitrate
                int r4 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$300(r4, r5)
                int r4 = r4 * r2
                return r4
            L8b:
                r4 = 0
                return r4
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore r1) {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore r1 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore) r1
                int r0 = r0.compareTo2(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Parameters extends com.google.android.exoplayer2.trackselection.TrackSelectionParameters {
        public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters> CREATOR = null;

        @java.lang.Deprecated
        public static final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters DEFAULT = null;
        public static final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters DEFAULT_WITHOUT_CONTEXT = null;

        @java.lang.Deprecated
        public static final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters DEFAULT_WITHOUT_VIEWPORT = null;
        public final boolean allowAudioMixedChannelCountAdaptiveness;
        public final boolean allowAudioMixedMimeTypeAdaptiveness;
        public final boolean allowAudioMixedSampleRateAdaptiveness;

        @java.lang.Deprecated
        public final boolean allowMixedMimeAdaptiveness;

        @java.lang.Deprecated
        public final boolean allowNonSeamlessAdaptiveness;
        public final boolean allowVideoMixedMimeTypeAdaptiveness;
        public final boolean allowVideoNonSeamlessAdaptiveness;
        public final boolean exceedAudioConstraintsIfNecessary;
        public final boolean exceedRendererCapabilitiesIfNecessary;
        public final boolean exceedVideoConstraintsIfNecessary;
        public final boolean forceHighestSupportedBitrate;
        public final boolean forceLowestBitrate;
        public final int maxAudioBitrate;
        public final int maxAudioChannelCount;
        public final int maxVideoBitrate;
        public final int maxVideoFrameRate;
        public final int maxVideoHeight;
        public final int maxVideoWidth;
        private final android.util.SparseBooleanArray rendererDisabledFlags;
        private final android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride>> selectionOverrides;
        public final int tunnelingAudioSessionId;
        public final int viewportHeight;
        public final boolean viewportOrientationMayChange;
        public final int viewportWidth;


        static {
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder
                r0.<init>()
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = r0.build()
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_CONTEXT = r0
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_VIEWPORT = r0
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.DEFAULT = r0
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters$1 r0 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters$1
                r0.<init>()
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.CREATOR = r0
                return
        }

        public Parameters(int r7, int r8, int r9, int r10, boolean r11, boolean r12, boolean r13, int r14, int r15, boolean r16, java.lang.String r17, int r18, int r19, boolean r20, boolean r21, boolean r22, boolean r23, java.lang.String r24, int r25, boolean r26, int r27, boolean r28, boolean r29, boolean r30, int r31, android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride>> r32, android.util.SparseBooleanArray r33) {
                r6 = this;
                r0 = r6
                r1 = r17
                r2 = r24
                r3 = r25
                r4 = r26
                r5 = r27
                r0.<init>(r1, r2, r3, r4, r5)
                r6.maxVideoWidth = r7
                r6.maxVideoHeight = r8
                r6.maxVideoFrameRate = r9
                r6.maxVideoBitrate = r10
                r6.exceedVideoConstraintsIfNecessary = r11
                r6.allowVideoMixedMimeTypeAdaptiveness = r12
                r6.allowVideoNonSeamlessAdaptiveness = r13
                r6.viewportWidth = r14
                r6.viewportHeight = r15
                r7 = r16
                r6.viewportOrientationMayChange = r7
                r7 = r18
                r6.maxAudioChannelCount = r7
                r7 = r19
                r6.maxAudioBitrate = r7
                r7 = r20
                r6.exceedAudioConstraintsIfNecessary = r7
                r7 = r21
                r6.allowAudioMixedMimeTypeAdaptiveness = r7
                r7 = r22
                r6.allowAudioMixedSampleRateAdaptiveness = r7
                r7 = r23
                r6.allowAudioMixedChannelCountAdaptiveness = r7
                r7 = r28
                r6.forceLowestBitrate = r7
                r7 = r29
                r6.forceHighestSupportedBitrate = r7
                r7 = r30
                r6.exceedRendererCapabilitiesIfNecessary = r7
                r7 = r31
                r6.tunnelingAudioSessionId = r7
                r6.allowMixedMimeAdaptiveness = r12
                r6.allowNonSeamlessAdaptiveness = r13
                r7 = r32
                r6.selectionOverrides = r7
                r7 = r33
                r6.rendererDisabledFlags = r7
                return
        }

        public Parameters(android.os.Parcel r4) {
                r3 = this;
                r3.<init>(r4)
                int r0 = r4.readInt()
                r3.maxVideoWidth = r0
                int r0 = r4.readInt()
                r3.maxVideoHeight = r0
                int r0 = r4.readInt()
                r3.maxVideoFrameRate = r0
                int r0 = r4.readInt()
                r3.maxVideoBitrate = r0
                boolean r0 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.exceedVideoConstraintsIfNecessary = r0
                boolean r0 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.allowVideoMixedMimeTypeAdaptiveness = r0
                boolean r1 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.allowVideoNonSeamlessAdaptiveness = r1
                int r2 = r4.readInt()
                r3.viewportWidth = r2
                int r2 = r4.readInt()
                r3.viewportHeight = r2
                boolean r2 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.viewportOrientationMayChange = r2
                int r2 = r4.readInt()
                r3.maxAudioChannelCount = r2
                int r2 = r4.readInt()
                r3.maxAudioBitrate = r2
                boolean r2 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.exceedAudioConstraintsIfNecessary = r2
                boolean r2 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.allowAudioMixedMimeTypeAdaptiveness = r2
                boolean r2 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.allowAudioMixedSampleRateAdaptiveness = r2
                boolean r2 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.allowAudioMixedChannelCountAdaptiveness = r2
                boolean r2 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.forceLowestBitrate = r2
                boolean r2 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.forceHighestSupportedBitrate = r2
                boolean r2 = com.google.android.exoplayer2.util.Util.readBoolean(r4)
                r3.exceedRendererCapabilitiesIfNecessary = r2
                int r2 = r4.readInt()
                r3.tunnelingAudioSessionId = r2
                android.util.SparseArray r2 = readSelectionOverrides(r4)
                r3.selectionOverrides = r2
                android.util.SparseBooleanArray r4 = r4.readSparseBooleanArray()
                java.lang.Object r4 = com.google.android.exoplayer2.util.Util.castNonNull(r4)
                android.util.SparseBooleanArray r4 = (android.util.SparseBooleanArray) r4
                r3.rendererDisabledFlags = r4
                r3.allowMixedMimeAdaptiveness = r0
                r3.allowNonSeamlessAdaptiveness = r1
                return
        }

        public static /* synthetic */ android.util.SparseArray access$000(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r0) {
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r0 = r0.selectionOverrides
                return r0
        }

        public static /* synthetic */ android.util.SparseBooleanArray access$100(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r0) {
                android.util.SparseBooleanArray r0 = r0.rendererDisabledFlags
                return r0
        }

        private static boolean areRendererDisabledFlagsEqual(android.util.SparseBooleanArray r4, android.util.SparseBooleanArray r5) {
                int r0 = r4.size()
                int r1 = r5.size()
                r2 = 0
                if (r1 == r0) goto Lc
                return r2
            Lc:
                r1 = r2
            Ld:
                if (r1 >= r0) goto L1d
                int r3 = r4.keyAt(r1)
                int r3 = r5.indexOfKey(r3)
                if (r3 >= 0) goto L1a
                return r2
            L1a:
                int r1 = r1 + 1
                goto Ld
            L1d:
                r4 = 1
                return r4
        }

        private static boolean areSelectionOverridesEqual(android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride>> r5, android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride>> r6) {
                int r0 = r5.size()
                int r1 = r6.size()
                r2 = 0
                if (r1 == r0) goto Lc
                return r2
            Lc:
                r1 = r2
            Ld:
                if (r1 >= r0) goto L30
                int r3 = r5.keyAt(r1)
                int r3 = r6.indexOfKey(r3)
                if (r3 < 0) goto L2f
                java.lang.Object r4 = r5.valueAt(r1)
                java.util.Map r4 = (java.util.Map) r4
                java.lang.Object r3 = r6.valueAt(r3)
                java.util.Map r3 = (java.util.Map) r3
                boolean r3 = areSelectionOverridesEqual(r4, r3)
                if (r3 != 0) goto L2c
                goto L2f
            L2c:
                int r1 = r1 + 1
                goto Ld
            L2f:
                return r2
            L30:
                r5 = 1
                return r5
        }

        private static boolean areSelectionOverridesEqual(java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r4, java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r5) {
                int r0 = r4.size()
                int r1 = r5.size()
                r2 = 0
                if (r1 == r0) goto Lc
                return r2
            Lc:
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            L14:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L3b
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                com.google.android.exoplayer2.source.TrackGroupArray r1 = (com.google.android.exoplayer2.source.TrackGroupArray) r1
                boolean r3 = r5.containsKey(r1)
                if (r3 == 0) goto L3a
                java.lang.Object r0 = r0.getValue()
                java.lang.Object r1 = r5.get(r1)
                boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r1)
                if (r0 != 0) goto L14
            L3a:
                return r2
            L3b:
                r4 = 1
                return r4
        }

        public static com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters getDefaults(android.content.Context r1) {
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder
                r0.<init>(r1)
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = r0.build()
                return r1
        }

        private static android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride>> readSelectionOverrides(android.os.Parcel r10) {
                int r0 = r10.readInt()
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>(r0)
                r2 = 0
                r3 = r2
            Lb:
                if (r3 >= r0) goto L47
                int r4 = r10.readInt()
                int r5 = r10.readInt()
                java.util.HashMap r6 = new java.util.HashMap
                r6.<init>(r5)
                r7 = r2
            L1b:
                if (r7 >= r5) goto L41
                java.lang.Class<com.google.android.exoplayer2.source.TrackGroupArray> r8 = com.google.android.exoplayer2.source.TrackGroupArray.class
                java.lang.ClassLoader r8 = r8.getClassLoader()
                android.os.Parcelable r8 = r10.readParcelable(r8)
                com.google.android.exoplayer2.source.TrackGroupArray r8 = (com.google.android.exoplayer2.source.TrackGroupArray) r8
                java.lang.Object r8 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r8)
                com.google.android.exoplayer2.source.TrackGroupArray r8 = (com.google.android.exoplayer2.source.TrackGroupArray) r8
                java.lang.Class<com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride> r9 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride.class
                java.lang.ClassLoader r9 = r9.getClassLoader()
                android.os.Parcelable r9 = r10.readParcelable(r9)
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride r9 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride) r9
                r6.put(r8, r9)
                int r7 = r7 + 1
                goto L1b
            L41:
                r1.put(r4, r6)
                int r3 = r3 + 1
                goto Lb
            L47:
                return r1
        }

        private static void writeSelectionOverridesToParcel(android.os.Parcel r6, android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride>> r7) {
                int r0 = r7.size()
                r6.writeInt(r0)
                r1 = 0
                r2 = r1
            L9:
                if (r2 >= r0) goto L49
                int r3 = r7.keyAt(r2)
                java.lang.Object r4 = r7.valueAt(r2)
                java.util.Map r4 = (java.util.Map) r4
                int r5 = r4.size()
                r6.writeInt(r3)
                r6.writeInt(r5)
                java.util.Set r3 = r4.entrySet()
                java.util.Iterator r3 = r3.iterator()
            L27:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L46
                java.lang.Object r4 = r3.next()
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.Object r5 = r4.getKey()
                android.os.Parcelable r5 = (android.os.Parcelable) r5
                r6.writeParcelable(r5, r1)
                java.lang.Object r4 = r4.getValue()
                android.os.Parcelable r4 = (android.os.Parcelable) r4
                r6.writeParcelable(r4, r1)
                goto L27
            L46:
                int r2 = r2 + 1
                goto L9
            L49:
                return
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder buildUpon() {
                r2 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder buildUpon() {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.buildUpon()
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, android.os.Parcelable
        public int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto La7
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters> r3 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.class
                if (r3 == r2) goto L11
                goto La7
            L11:
                r2 = r5
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r2 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters) r2
                boolean r5 = super.equals(r5)
                if (r5 == 0) goto La7
                int r5 = r4.maxVideoWidth
                int r3 = r2.maxVideoWidth
                if (r5 != r3) goto La7
                int r5 = r4.maxVideoHeight
                int r3 = r2.maxVideoHeight
                if (r5 != r3) goto La7
                int r5 = r4.maxVideoFrameRate
                int r3 = r2.maxVideoFrameRate
                if (r5 != r3) goto La7
                int r5 = r4.maxVideoBitrate
                int r3 = r2.maxVideoBitrate
                if (r5 != r3) goto La7
                boolean r5 = r4.exceedVideoConstraintsIfNecessary
                boolean r3 = r2.exceedVideoConstraintsIfNecessary
                if (r5 != r3) goto La7
                boolean r5 = r4.allowVideoMixedMimeTypeAdaptiveness
                boolean r3 = r2.allowVideoMixedMimeTypeAdaptiveness
                if (r5 != r3) goto La7
                boolean r5 = r4.allowVideoNonSeamlessAdaptiveness
                boolean r3 = r2.allowVideoNonSeamlessAdaptiveness
                if (r5 != r3) goto La7
                boolean r5 = r4.viewportOrientationMayChange
                boolean r3 = r2.viewportOrientationMayChange
                if (r5 != r3) goto La7
                int r5 = r4.viewportWidth
                int r3 = r2.viewportWidth
                if (r5 != r3) goto La7
                int r5 = r4.viewportHeight
                int r3 = r2.viewportHeight
                if (r5 != r3) goto La7
                int r5 = r4.maxAudioChannelCount
                int r3 = r2.maxAudioChannelCount
                if (r5 != r3) goto La7
                int r5 = r4.maxAudioBitrate
                int r3 = r2.maxAudioBitrate
                if (r5 != r3) goto La7
                boolean r5 = r4.exceedAudioConstraintsIfNecessary
                boolean r3 = r2.exceedAudioConstraintsIfNecessary
                if (r5 != r3) goto La7
                boolean r5 = r4.allowAudioMixedMimeTypeAdaptiveness
                boolean r3 = r2.allowAudioMixedMimeTypeAdaptiveness
                if (r5 != r3) goto La7
                boolean r5 = r4.allowAudioMixedSampleRateAdaptiveness
                boolean r3 = r2.allowAudioMixedSampleRateAdaptiveness
                if (r5 != r3) goto La7
                boolean r5 = r4.allowAudioMixedChannelCountAdaptiveness
                boolean r3 = r2.allowAudioMixedChannelCountAdaptiveness
                if (r5 != r3) goto La7
                boolean r5 = r4.forceLowestBitrate
                boolean r3 = r2.forceLowestBitrate
                if (r5 != r3) goto La7
                boolean r5 = r4.forceHighestSupportedBitrate
                boolean r3 = r2.forceHighestSupportedBitrate
                if (r5 != r3) goto La7
                boolean r5 = r4.exceedRendererCapabilitiesIfNecessary
                boolean r3 = r2.exceedRendererCapabilitiesIfNecessary
                if (r5 != r3) goto La7
                int r5 = r4.tunnelingAudioSessionId
                int r3 = r2.tunnelingAudioSessionId
                if (r5 != r3) goto La7
                android.util.SparseBooleanArray r5 = r4.rendererDisabledFlags
                android.util.SparseBooleanArray r3 = r2.rendererDisabledFlags
                boolean r5 = areRendererDisabledFlagsEqual(r5, r3)
                if (r5 == 0) goto La7
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r4 = r4.selectionOverrides
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r5 = r2.selectionOverrides
                boolean r4 = areSelectionOverridesEqual(r4, r5)
                if (r4 == 0) goto La7
                return r0
            La7:
                return r1
        }

        public final boolean getRendererDisabled(int r1) {
                r0 = this;
                android.util.SparseBooleanArray r0 = r0.rendererDisabledFlags
                boolean r0 = r0.get(r1)
                return r0
        }

        public final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride getSelectionOverride(int r1, com.google.android.exoplayer2.source.TrackGroupArray r2) {
                r0 = this;
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r0 = r0.selectionOverrides
                java.lang.Object r0 = r0.get(r1)
                java.util.Map r0 = (java.util.Map) r0
                if (r0 == 0) goto L11
                java.lang.Object r0 = r0.get(r2)
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride r0 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride) r0
                return r0
            L11:
                r0 = 0
                return r0
        }

        public final boolean hasSelectionOverride(int r1, com.google.android.exoplayer2.source.TrackGroupArray r2) {
                r0 = this;
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r0 = r0.selectionOverrides
                java.lang.Object r0 = r0.get(r1)
                java.util.Map r0 = (java.util.Map) r0
                if (r0 == 0) goto L12
                boolean r0 = r0.containsKey(r2)
                if (r0 == 0) goto L12
                r0 = 1
                return r0
            L12:
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public int hashCode() {
                r2 = this;
                int r0 = super.hashCode()
                int r0 = r0 * 31
                int r1 = r2.maxVideoWidth
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.maxVideoHeight
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.maxVideoFrameRate
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.maxVideoBitrate
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.exceedVideoConstraintsIfNecessary
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.allowVideoMixedMimeTypeAdaptiveness
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.allowVideoNonSeamlessAdaptiveness
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.viewportOrientationMayChange
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.viewportWidth
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.viewportHeight
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.maxAudioChannelCount
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.maxAudioBitrate
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.exceedAudioConstraintsIfNecessary
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.allowAudioMixedMimeTypeAdaptiveness
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.allowAudioMixedSampleRateAdaptiveness
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.allowAudioMixedChannelCountAdaptiveness
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.forceLowestBitrate
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.forceHighestSupportedBitrate
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.exceedRendererCapabilitiesIfNecessary
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r2 = r2.tunnelingAudioSessionId
                int r0 = r0 + r2
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, android.os.Parcelable
        public void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r2 = r0.maxVideoWidth
                r1.writeInt(r2)
                int r2 = r0.maxVideoHeight
                r1.writeInt(r2)
                int r2 = r0.maxVideoFrameRate
                r1.writeInt(r2)
                int r2 = r0.maxVideoBitrate
                r1.writeInt(r2)
                boolean r2 = r0.exceedVideoConstraintsIfNecessary
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                boolean r2 = r0.allowVideoMixedMimeTypeAdaptiveness
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                boolean r2 = r0.allowVideoNonSeamlessAdaptiveness
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                int r2 = r0.viewportWidth
                r1.writeInt(r2)
                int r2 = r0.viewportHeight
                r1.writeInt(r2)
                boolean r2 = r0.viewportOrientationMayChange
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                int r2 = r0.maxAudioChannelCount
                r1.writeInt(r2)
                int r2 = r0.maxAudioBitrate
                r1.writeInt(r2)
                boolean r2 = r0.exceedAudioConstraintsIfNecessary
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                boolean r2 = r0.allowAudioMixedMimeTypeAdaptiveness
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                boolean r2 = r0.allowAudioMixedSampleRateAdaptiveness
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                boolean r2 = r0.allowAudioMixedChannelCountAdaptiveness
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                boolean r2 = r0.forceLowestBitrate
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                boolean r2 = r0.forceHighestSupportedBitrate
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                boolean r2 = r0.exceedRendererCapabilitiesIfNecessary
                com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
                int r2 = r0.tunnelingAudioSessionId
                r1.writeInt(r2)
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r2 = r0.selectionOverrides
                writeSelectionOverridesToParcel(r1, r2)
                android.util.SparseBooleanArray r0 = r0.rendererDisabledFlags
                r1.writeSparseBooleanArray(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ParametersBuilder extends com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder {
        private boolean allowAudioMixedChannelCountAdaptiveness;
        private boolean allowAudioMixedMimeTypeAdaptiveness;
        private boolean allowAudioMixedSampleRateAdaptiveness;
        private boolean allowVideoMixedMimeTypeAdaptiveness;
        private boolean allowVideoNonSeamlessAdaptiveness;
        private boolean exceedAudioConstraintsIfNecessary;
        private boolean exceedRendererCapabilitiesIfNecessary;
        private boolean exceedVideoConstraintsIfNecessary;
        private boolean forceHighestSupportedBitrate;
        private boolean forceLowestBitrate;
        private int maxAudioBitrate;
        private int maxAudioChannelCount;
        private int maxVideoBitrate;
        private int maxVideoFrameRate;
        private int maxVideoHeight;
        private int maxVideoWidth;
        private final android.util.SparseBooleanArray rendererDisabledFlags;
        private final android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride>> selectionOverrides;
        private int tunnelingAudioSessionId;
        private int viewportHeight;
        private boolean viewportOrientationMayChange;
        private int viewportWidth;

        @java.lang.Deprecated
        public ParametersBuilder() {
                r1 = this;
                r1.<init>()
                r1.setInitialValuesWithoutContext()
                android.util.SparseArray r0 = new android.util.SparseArray
                r0.<init>()
                r1.selectionOverrides = r0
                android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
                r0.<init>()
                r1.rendererDisabledFlags = r0
                return
        }

        public ParametersBuilder(android.content.Context r2) {
                r1 = this;
                r1.<init>(r2)
                r1.setInitialValuesWithoutContext()
                android.util.SparseArray r0 = new android.util.SparseArray
                r0.<init>()
                r1.selectionOverrides = r0
                android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
                r0.<init>()
                r1.rendererDisabledFlags = r0
                r0 = 1
                r1.setViewportSizeToPhysicalDisplaySize(r2, r0)
                return
        }

        private ParametersBuilder(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r2) {
                r1 = this;
                r1.<init>(r2)
                int r0 = r2.maxVideoWidth
                r1.maxVideoWidth = r0
                int r0 = r2.maxVideoHeight
                r1.maxVideoHeight = r0
                int r0 = r2.maxVideoFrameRate
                r1.maxVideoFrameRate = r0
                int r0 = r2.maxVideoBitrate
                r1.maxVideoBitrate = r0
                boolean r0 = r2.exceedVideoConstraintsIfNecessary
                r1.exceedVideoConstraintsIfNecessary = r0
                boolean r0 = r2.allowVideoMixedMimeTypeAdaptiveness
                r1.allowVideoMixedMimeTypeAdaptiveness = r0
                boolean r0 = r2.allowVideoNonSeamlessAdaptiveness
                r1.allowVideoNonSeamlessAdaptiveness = r0
                int r0 = r2.viewportWidth
                r1.viewportWidth = r0
                int r0 = r2.viewportHeight
                r1.viewportHeight = r0
                boolean r0 = r2.viewportOrientationMayChange
                r1.viewportOrientationMayChange = r0
                int r0 = r2.maxAudioChannelCount
                r1.maxAudioChannelCount = r0
                int r0 = r2.maxAudioBitrate
                r1.maxAudioBitrate = r0
                boolean r0 = r2.exceedAudioConstraintsIfNecessary
                r1.exceedAudioConstraintsIfNecessary = r0
                boolean r0 = r2.allowAudioMixedMimeTypeAdaptiveness
                r1.allowAudioMixedMimeTypeAdaptiveness = r0
                boolean r0 = r2.allowAudioMixedSampleRateAdaptiveness
                r1.allowAudioMixedSampleRateAdaptiveness = r0
                boolean r0 = r2.allowAudioMixedChannelCountAdaptiveness
                r1.allowAudioMixedChannelCountAdaptiveness = r0
                boolean r0 = r2.forceLowestBitrate
                r1.forceLowestBitrate = r0
                boolean r0 = r2.forceHighestSupportedBitrate
                r1.forceHighestSupportedBitrate = r0
                boolean r0 = r2.exceedRendererCapabilitiesIfNecessary
                r1.exceedRendererCapabilitiesIfNecessary = r0
                int r0 = r2.tunnelingAudioSessionId
                r1.tunnelingAudioSessionId = r0
                android.util.SparseArray r0 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.access$000(r2)
                android.util.SparseArray r0 = cloneSelectionOverrides(r0)
                r1.selectionOverrides = r0
                android.util.SparseBooleanArray r2 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.access$100(r2)
                android.util.SparseBooleanArray r2 = r2.clone()
                r1.rendererDisabledFlags = r2
                return
        }

        public /* synthetic */ ParametersBuilder(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r1, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private static android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride>> cloneSelectionOverrides(android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride>> r5) {
                android.util.SparseArray r0 = new android.util.SparseArray
                r0.<init>()
                r1 = 0
            L6:
                int r2 = r5.size()
                if (r1 >= r2) goto L21
                int r2 = r5.keyAt(r1)
                java.util.HashMap r3 = new java.util.HashMap
                java.lang.Object r4 = r5.valueAt(r1)
                java.util.Map r4 = (java.util.Map) r4
                r3.<init>(r4)
                r0.put(r2, r3)
                int r1 = r1 + 1
                goto L6
            L21:
                return r0
        }

        private void setInitialValuesWithoutContext() {
                r3 = this;
                r0 = 2147483647(0x7fffffff, float:NaN)
                r3.maxVideoWidth = r0
                r3.maxVideoHeight = r0
                r3.maxVideoFrameRate = r0
                r3.maxVideoBitrate = r0
                r1 = 1
                r3.exceedVideoConstraintsIfNecessary = r1
                r2 = 0
                r3.allowVideoMixedMimeTypeAdaptiveness = r2
                r3.allowVideoNonSeamlessAdaptiveness = r1
                r3.viewportWidth = r0
                r3.viewportHeight = r0
                r3.viewportOrientationMayChange = r1
                r3.maxAudioChannelCount = r0
                r3.maxAudioBitrate = r0
                r3.exceedAudioConstraintsIfNecessary = r1
                r3.allowAudioMixedMimeTypeAdaptiveness = r2
                r3.allowAudioMixedSampleRateAdaptiveness = r2
                r3.allowAudioMixedChannelCountAdaptiveness = r2
                r3.forceLowestBitrate = r2
                r3.forceHighestSupportedBitrate = r2
                r3.exceedRendererCapabilitiesIfNecessary = r1
                r3.tunnelingAudioSessionId = r2
                return
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters build() {
                r29 = this;
                r0 = r29
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters
                r2 = r1
                int r1 = r0.maxVideoWidth
                r3 = r2
                int r2 = r0.maxVideoHeight
                r4 = r3
                int r3 = r0.maxVideoFrameRate
                r5 = r4
                int r4 = r0.maxVideoBitrate
                r6 = r5
                boolean r5 = r0.exceedVideoConstraintsIfNecessary
                r7 = r6
                boolean r6 = r0.allowVideoMixedMimeTypeAdaptiveness
                r8 = r7
                boolean r7 = r0.allowVideoNonSeamlessAdaptiveness
                r9 = r8
                int r8 = r0.viewportWidth
                r10 = r9
                int r9 = r0.viewportHeight
                r11 = r10
                boolean r10 = r0.viewportOrientationMayChange
                r12 = r11
                java.lang.String r11 = r0.preferredAudioLanguage
                r13 = r12
                int r12 = r0.maxAudioChannelCount
                r14 = r13
                int r13 = r0.maxAudioBitrate
                r15 = r14
                boolean r14 = r0.exceedAudioConstraintsIfNecessary
                r16 = r15
                boolean r15 = r0.allowAudioMixedMimeTypeAdaptiveness
                r17 = r1
                boolean r1 = r0.allowAudioMixedSampleRateAdaptiveness
                r18 = r1
                boolean r1 = r0.allowAudioMixedChannelCountAdaptiveness
                r19 = r1
                java.lang.String r1 = r0.preferredTextLanguage
                r20 = r1
                int r1 = r0.preferredTextRoleFlags
                r21 = r1
                boolean r1 = r0.selectUndeterminedTextLanguage
                r22 = r1
                int r1 = r0.disabledTextTrackSelectionFlags
                r23 = r1
                boolean r1 = r0.forceLowestBitrate
                r24 = r1
                boolean r1 = r0.forceHighestSupportedBitrate
                r25 = r1
                boolean r1 = r0.exceedRendererCapabilitiesIfNecessary
                r26 = r1
                int r1 = r0.tunnelingAudioSessionId
                r27 = r1
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r1 = r0.selectionOverrides
                android.util.SparseBooleanArray r0 = r0.rendererDisabledFlags
                r28 = r27
                r27 = r0
                r0 = r16
                r16 = r18
                r18 = r20
                r20 = r22
                r22 = r24
                r24 = r26
                r26 = r1
                r1 = r17
                r17 = r19
                r19 = r21
                r21 = r23
                r23 = r25
                r25 = r28
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelectionParameters build() {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = r0.build()
                return r0
        }

        public final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder clearSelectionOverride(int r3, com.google.android.exoplayer2.source.TrackGroupArray r4) {
                r2 = this;
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r0 = r2.selectionOverrides
                java.lang.Object r0 = r0.get(r3)
                java.util.Map r0 = (java.util.Map) r0
                if (r0 == 0) goto L1f
                boolean r1 = r0.containsKey(r4)
                if (r1 != 0) goto L11
                goto L1f
            L11:
                r0.remove(r4)
                boolean r4 = r0.isEmpty()
                if (r4 == 0) goto L1f
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r4 = r2.selectionOverrides
                r4.remove(r3)
            L1f:
                return r2
        }

        public final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder clearSelectionOverrides() {
                r1 = this;
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r0 = r1.selectionOverrides
                int r0 = r0.size()
                if (r0 != 0) goto L9
                return r1
            L9:
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r0 = r1.selectionOverrides
                r0.clear()
                return r1
        }

        public final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder clearSelectionOverrides(int r2) {
                r1 = this;
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r0 = r1.selectionOverrides
                java.lang.Object r0 = r0.get(r2)
                java.util.Map r0 = (java.util.Map) r0
                if (r0 == 0) goto L16
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L11
                goto L16
            L11:
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r0 = r1.selectionOverrides
                r0.remove(r2)
            L16:
                return r1
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder clearVideoSizeConstraints() {
                r1 = this;
                r0 = 2147483647(0x7fffffff, float:NaN)
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r1 = r1.setMaxVideoSize(r0, r0)
                return r1
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder clearViewportSizeConstraints() {
                r2 = this;
                r0 = 2147483647(0x7fffffff, float:NaN)
                r1 = 1
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r2 = r2.setViewportSize(r0, r0, r1)
                return r2
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setAllowAudioMixedChannelCountAdaptiveness(boolean r1) {
                r0 = this;
                r0.allowAudioMixedChannelCountAdaptiveness = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setAllowAudioMixedMimeTypeAdaptiveness(boolean r1) {
                r0 = this;
                r0.allowAudioMixedMimeTypeAdaptiveness = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setAllowAudioMixedSampleRateAdaptiveness(boolean r1) {
                r0 = this;
                r0.allowAudioMixedSampleRateAdaptiveness = r1
                return r0
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setAllowMixedMimeAdaptiveness(boolean r1) {
                r0 = this;
                r0.setAllowAudioMixedMimeTypeAdaptiveness(r1)
                r0.setAllowVideoMixedMimeTypeAdaptiveness(r1)
                return r0
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setAllowNonSeamlessAdaptiveness(boolean r1) {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.setAllowVideoNonSeamlessAdaptiveness(r1)
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setAllowVideoMixedMimeTypeAdaptiveness(boolean r1) {
                r0 = this;
                r0.allowVideoMixedMimeTypeAdaptiveness = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setAllowVideoNonSeamlessAdaptiveness(boolean r1) {
                r0 = this;
                r0.allowVideoNonSeamlessAdaptiveness = r1
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setDisabledTextTrackSelectionFlags(int r1) {
                r0 = this;
                super.setDisabledTextTrackSelectionFlags(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setDisabledTextTrackSelectionFlags(int r1) {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.setDisabledTextTrackSelectionFlags(r1)
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setExceedAudioConstraintsIfNecessary(boolean r1) {
                r0 = this;
                r0.exceedAudioConstraintsIfNecessary = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setExceedRendererCapabilitiesIfNecessary(boolean r1) {
                r0 = this;
                r0.exceedRendererCapabilitiesIfNecessary = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setExceedVideoConstraintsIfNecessary(boolean r1) {
                r0 = this;
                r0.exceedVideoConstraintsIfNecessary = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setForceHighestSupportedBitrate(boolean r1) {
                r0 = this;
                r0.forceHighestSupportedBitrate = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setForceLowestBitrate(boolean r1) {
                r0 = this;
                r0.forceLowestBitrate = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setMaxAudioBitrate(int r1) {
                r0 = this;
                r0.maxAudioBitrate = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setMaxAudioChannelCount(int r1) {
                r0 = this;
                r0.maxAudioChannelCount = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setMaxVideoBitrate(int r1) {
                r0 = this;
                r0.maxVideoBitrate = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setMaxVideoFrameRate(int r1) {
                r0 = this;
                r0.maxVideoFrameRate = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setMaxVideoSize(int r1, int r2) {
                r0 = this;
                r0.maxVideoWidth = r1
                r0.maxVideoHeight = r2
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setMaxVideoSizeSd() {
                r2 = this;
                r0 = 1279(0x4ff, float:1.792E-42)
                r1 = 719(0x2cf, float:1.008E-42)
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r2 = r2.setMaxVideoSize(r0, r1)
                return r2
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setPreferredAudioLanguage(java.lang.String r1) {
                r0 = this;
                super.setPreferredAudioLanguage(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setPreferredAudioLanguage(java.lang.String r1) {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.setPreferredAudioLanguage(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setPreferredTextLanguage(java.lang.String r1) {
                r0 = this;
                super.setPreferredTextLanguage(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setPreferredTextLanguage(java.lang.String r1) {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.setPreferredTextLanguage(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(android.content.Context r1) {
                r0 = this;
                super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(android.content.Context r1) {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setPreferredTextRoleFlags(int r1) {
                r0 = this;
                super.setPreferredTextRoleFlags(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setPreferredTextRoleFlags(int r1) {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.setPreferredTextRoleFlags(r1)
                return r0
        }

        public final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setRendererDisabled(int r2, boolean r3) {
                r1 = this;
                android.util.SparseBooleanArray r0 = r1.rendererDisabledFlags
                boolean r0 = r0.get(r2)
                if (r0 != r3) goto L9
                return r1
            L9:
                if (r3 == 0) goto L12
                android.util.SparseBooleanArray r3 = r1.rendererDisabledFlags
                r0 = 1
                r3.put(r2, r0)
                return r1
            L12:
                android.util.SparseBooleanArray r3 = r1.rendererDisabledFlags
                r3.delete(r2)
                return r1
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setSelectUndeterminedTextLanguage(boolean r1) {
                r0 = this;
                super.setSelectUndeterminedTextLanguage(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setSelectUndeterminedTextLanguage(boolean r1) {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.setSelectUndeterminedTextLanguage(r1)
                return r0
        }

        public final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setSelectionOverride(int r3, com.google.android.exoplayer2.source.TrackGroupArray r4, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride r5) {
                r2 = this;
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r0 = r2.selectionOverrides
                java.lang.Object r0 = r0.get(r3)
                java.util.Map r0 = (java.util.Map) r0
                if (r0 != 0) goto L14
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                android.util.SparseArray<java.util.Map<com.google.android.exoplayer2.source.TrackGroupArray, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride>> r1 = r2.selectionOverrides
                r1.put(r3, r0)
            L14:
                boolean r3 = r0.containsKey(r4)
                if (r3 == 0) goto L25
                java.lang.Object r3 = r0.get(r4)
                boolean r3 = com.google.android.exoplayer2.util.Util.areEqual(r3, r5)
                if (r3 == 0) goto L25
                return r2
            L25:
                r0.put(r4, r5)
                return r2
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setTunnelingAudioSessionId(int r1) {
                r0 = this;
                r0.tunnelingAudioSessionId = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setViewportSize(int r1, int r2, boolean r3) {
                r0 = this;
                r0.viewportWidth = r1
                r0.viewportHeight = r2
                r0.viewportOrientationMayChange = r3
                return r0
        }

        public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder setViewportSizeToPhysicalDisplaySize(android.content.Context r2, boolean r3) {
                r1 = this;
                android.graphics.Point r2 = com.google.android.exoplayer2.util.Util.getCurrentDisplayModeSize(r2)
                int r0 = r2.x
                int r2 = r2.y
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r1 = r1.setViewportSize(r0, r2, r3)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SelectionOverride implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> CREATOR = null;
        public final int data;
        public final int groupIndex;
        public final int length;
        public final int reason;
        public final int[] tracks;


        static {
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride$1 r0 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride$1
                r0.<init>()
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride.CREATOR = r0
                return
        }

        public SelectionOverride(int r3, int... r4) {
                r2 = this;
                r0 = 2
                r1 = 0
                r2.<init>(r3, r4, r0, r1)
                return
        }

        public SelectionOverride(int r1, int[] r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.groupIndex = r1
                int r1 = r2.length
                int[] r1 = java.util.Arrays.copyOf(r2, r1)
                r0.tracks = r1
                int r2 = r2.length
                r0.length = r2
                r0.reason = r3
                r0.data = r4
                java.util.Arrays.sort(r1)
                return
        }

        public SelectionOverride(android.os.Parcel r2) {
                r1 = this;
                r1.<init>()
                int r0 = r2.readInt()
                r1.groupIndex = r0
                byte r0 = r2.readByte()
                r1.length = r0
                int[] r0 = new int[r0]
                r1.tracks = r0
                r2.readIntArray(r0)
                int r0 = r2.readInt()
                r1.reason = r0
                int r2 = r2.readInt()
                r1.data = r2
                return
        }

        public boolean containsTrack(int r5) {
                r4 = this;
                int[] r4 = r4.tracks
                int r0 = r4.length
                r1 = 0
                r2 = r1
            L5:
                if (r2 >= r0) goto L10
                r3 = r4[r2]
                if (r3 != r5) goto Ld
                r4 = 1
                return r4
            Ld:
                int r2 = r2 + 1
                goto L5
            L10:
                return r1
        }

        @Override // android.os.Parcelable
        public int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L2f
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride> r3 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride.class
                if (r3 == r2) goto L10
                goto L2f
            L10:
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride r5 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride) r5
                int r2 = r4.groupIndex
                int r3 = r5.groupIndex
                if (r2 != r3) goto L2f
                int[] r2 = r4.tracks
                int[] r3 = r5.tracks
                boolean r2 = java.util.Arrays.equals(r2, r3)
                if (r2 == 0) goto L2f
                int r2 = r4.reason
                int r3 = r5.reason
                if (r2 != r3) goto L2f
                int r4 = r4.data
                int r5 = r5.data
                if (r4 != r5) goto L2f
                return r0
            L2f:
                return r1
        }

        public int hashCode() {
                r2 = this;
                int r0 = r2.groupIndex
                int r0 = r0 * 31
                int[] r1 = r2.tracks
                int r1 = java.util.Arrays.hashCode(r1)
                int r1 = r1 + r0
                int r1 = r1 * 31
                int r0 = r2.reason
                int r1 = r1 + r0
                int r1 = r1 * 31
                int r2 = r2.data
                int r1 = r1 + r2
                return r1
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                int r2 = r0.groupIndex
                r1.writeInt(r2)
                int[] r2 = r0.tracks
                int r2 = r2.length
                r1.writeInt(r2)
                int[] r2 = r0.tracks
                r1.writeIntArray(r2)
                int r2 = r0.reason
                r1.writeInt(r2)
                int r0 = r0.data
                r1.writeInt(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class TextTrackScore implements java.lang.Comparable<com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TextTrackScore> {
        private final boolean hasCaptionRoleFlags;
        private final boolean hasPreferredIsForcedFlag;
        private final boolean isDefault;
        public final boolean isWithinConstraints;
        private final boolean isWithinRendererCapabilities;
        private final int preferredLanguageScore;
        private final int preferredRoleFlagsScore;
        private final int selectedAudioLanguageScore;

        public TextTrackScore(com.google.android.exoplayer2.Format r7, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r8, int r9, java.lang.String r10) {
                r6 = this;
                r6.<init>()
                r0 = 0
                boolean r9 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.isSupported(r9, r0)
                r6.isWithinRendererCapabilities = r9
                int r9 = r7.selectionFlags
                int r1 = r8.disabledTextTrackSelectionFlags
                int r1 = ~r1
                r9 = r9 & r1
                r1 = r9 & 1
                r2 = 1
                if (r1 == 0) goto L17
                r1 = r2
                goto L18
            L17:
                r1 = r0
            L18:
                r6.isDefault = r1
                r9 = r9 & 2
                if (r9 == 0) goto L20
                r9 = r2
                goto L21
            L20:
                r9 = r0
            L21:
                java.lang.String r3 = r8.preferredTextLanguage
                boolean r4 = r8.selectUndeterminedTextLanguage
                int r3 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.getFormatLanguageScore(r7, r3, r4)
                r6.preferredLanguageScore = r3
                int r4 = r7.roleFlags
                int r5 = r8.preferredTextRoleFlags
                r4 = r4 & r5
                int r4 = java.lang.Integer.bitCount(r4)
                r6.preferredRoleFlagsScore = r4
                int r5 = r7.roleFlags
                r5 = r5 & 1088(0x440, float:1.525E-42)
                if (r5 == 0) goto L3e
                r5 = r2
                goto L3f
            L3e:
                r5 = r0
            L3f:
                r6.hasCaptionRoleFlags = r5
                if (r3 <= 0) goto L45
                if (r9 == 0) goto L49
            L45:
                if (r3 != 0) goto L4b
                if (r9 == 0) goto L4b
            L49:
                r5 = r2
                goto L4c
            L4b:
                r5 = r0
            L4c:
                r6.hasPreferredIsForcedFlag = r5
                java.lang.String r5 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.normalizeUndeterminedLanguageToNull(r10)
                if (r5 != 0) goto L56
                r5 = r2
                goto L57
            L56:
                r5 = r0
            L57:
                int r7 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.getFormatLanguageScore(r7, r10, r5)
                r6.selectedAudioLanguageScore = r7
                if (r3 > 0) goto L6b
                java.lang.String r8 = r8.preferredTextLanguage
                if (r8 != 0) goto L65
                if (r4 > 0) goto L6b
            L65:
                if (r1 != 0) goto L6b
                if (r9 == 0) goto L6c
                if (r7 <= 0) goto L6c
            L6b:
                r0 = r2
            L6c:
                r6.isWithinConstraints = r0
                return
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TextTrackScore r6) {
                r5 = this;
                boolean r0 = r5.isWithinRendererCapabilities
                boolean r1 = r6.isWithinRendererCapabilities
                r2 = -1
                r3 = 1
                if (r0 == r1) goto Lc
                if (r0 == 0) goto Lb
                return r3
            Lb:
                return r2
            Lc:
                int r0 = r5.preferredLanguageScore
                int r1 = r6.preferredLanguageScore
                if (r0 == r1) goto L17
                int r5 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$300(r0, r1)
                return r5
            L17:
                int r0 = r5.preferredRoleFlagsScore
                int r1 = r6.preferredRoleFlagsScore
                if (r0 == r1) goto L22
                int r5 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$300(r0, r1)
                return r5
            L22:
                boolean r1 = r5.isDefault
                boolean r4 = r6.isDefault
                if (r1 == r4) goto L2c
                if (r1 == 0) goto L2b
                return r3
            L2b:
                return r2
            L2c:
                boolean r1 = r5.hasPreferredIsForcedFlag
                boolean r4 = r6.hasPreferredIsForcedFlag
                if (r1 == r4) goto L36
                if (r1 == 0) goto L35
                return r3
            L35:
                return r2
            L36:
                int r1 = r5.selectedAudioLanguageScore
                int r4 = r6.selectedAudioLanguageScore
                if (r1 == r4) goto L41
                int r5 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.access$300(r1, r4)
                return r5
            L41:
                if (r0 != 0) goto L4d
                boolean r5 = r5.hasCaptionRoleFlags
                boolean r6 = r6.hasCaptionRoleFlags
                if (r5 == r6) goto L4d
                if (r5 == 0) goto L4c
                return r2
            L4c:
                return r3
            L4d:
                r5 = 0
                return r5
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TextTrackScore r1) {
                r0 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector$TextTrackScore r1 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TextTrackScore) r1
                int r0 = r0.compareTo2(r1)
                return r0
        }
    }

    static {
            r0 = 0
            int[] r0 = new int[r0]
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector.NO_TRACKS = r0
            return
    }

    @java.lang.Deprecated
    public DefaultTrackSelector() {
            r1 = this;
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$Factory r0 = new com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$Factory
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public DefaultTrackSelector(android.content.Context r2) {
            r1 = this;
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$Factory r0 = new com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$Factory
            r0.<init>()
            r1.<init>(r2, r0)
            return
    }

    public DefaultTrackSelector(android.content.Context r1, com.google.android.exoplayer2.trackselection.TrackSelection.Factory r2) {
            r0 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.getDefaults(r1)
            r0.<init>(r1, r2)
            return
    }

    public DefaultTrackSelector(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r1, com.google.android.exoplayer2.trackselection.TrackSelection.Factory r2) {
            r0 = this;
            r0.<init>()
            r0.trackSelectionFactory = r2
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r2.<init>(r1)
            r0.parametersReference = r2
            return
    }

    @java.lang.Deprecated
    public DefaultTrackSelector(com.google.android.exoplayer2.trackselection.TrackSelection.Factory r2) {
            r1 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_CONTEXT
            r1.<init>(r0, r2)
            return
    }

    @java.lang.Deprecated
    public DefaultTrackSelector(com.google.android.exoplayer2.upstream.BandwidthMeter r2) {
            r1 = this;
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$Factory r0 = new com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$Factory
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public static /* synthetic */ int access$300(int r0, int r1) {
            int r0 = compareInts(r0, r1)
            return r0
    }

    public static /* synthetic */ int access$400(int r0, int r1) {
            int r0 = compareFormatValues(r0, r1)
            return r0
    }

    private static int compareFormatValues(int r1, int r2) {
            r0 = -1
            if (r1 != r0) goto L8
            if (r2 != r0) goto L7
            r1 = 0
            return r1
        L7:
            return r0
        L8:
            if (r2 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            int r1 = r1 - r2
            return r1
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

    private static void filterAdaptiveVideoTrackCountForMimeType(com.google.android.exoplayer2.source.TrackGroup r11, int[] r12, int r13, java.lang.String r14, int r15, int r16, int r17, int r18, java.util.List<java.lang.Integer> r19) {
            r0 = r19
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L8:
            if (r1 < 0) goto L2f
            java.lang.Object r2 = r0.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            com.google.android.exoplayer2.Format r3 = r11.getFormat(r2)
            r5 = r12[r2]
            r6 = r13
            r4 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r10 = r18
            boolean r2 = isSupportedAdaptiveVideoTrack(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r2 != 0) goto L2c
            r0.remove(r1)
        L2c:
            int r1 = r1 + (-1)
            goto L8
        L2f:
            return
    }

    private static int getAdaptiveAudioTrackCount(com.google.android.exoplayer2.source.TrackGroup r10, int[] r11, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioConfigurationTuple r12, int r13, boolean r14, boolean r15, boolean r16) {
            r0 = 0
            r1 = r0
        L2:
            int r2 = r10.length
            if (r0 >= r2) goto L1d
            com.google.android.exoplayer2.Format r3 = r10.getFormat(r0)
            r4 = r11[r0]
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r9 = r16
            boolean r2 = isSupportedAdaptiveAudioTrack(r3, r4, r5, r6, r7, r8, r9)
            if (r2 == 0) goto L1a
            int r1 = r1 + 1
        L1a:
            int r0 = r0 + 1
            goto L2
        L1d:
            return r1
    }

    private static int[] getAdaptiveAudioTracks(com.google.android.exoplayer2.source.TrackGroup r16, int[] r17, int r18, boolean r19, boolean r20, boolean r21) {
            r0 = r16
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
            r8 = 0
            r1 = 0
            r11 = r1
            r9 = r8
            r10 = r9
        Lc:
            int r1 = r0.length
            if (r9 >= r1) goto L3a
            com.google.android.exoplayer2.Format r1 = r0.getFormat(r9)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioConfigurationTuple r2 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioConfigurationTuple
            int r3 = r1.channelCount
            int r4 = r1.sampleRate
            java.lang.String r1 = r1.sampleMimeType
            r2.<init>(r3, r4, r1)
            boolean r1 = r7.add(r2)
            if (r1 == 0) goto L37
            r1 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            int r12 = getAdaptiveAudioTrackCount(r0, r1, r2, r3, r4, r5, r6)
            if (r12 <= r10) goto L37
            r11 = r2
            r10 = r12
        L37:
            int r9 = r9 + 1
            goto Lc
        L3a:
            r1 = 1
            if (r10 <= r1) goto L64
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r11)
            int[] r1 = new int[r10]
            r2 = r8
        L43:
            int r3 = r0.length
            if (r8 >= r3) goto L63
            com.google.android.exoplayer2.Format r9 = r0.getFormat(r8)
            r10 = r17[r8]
            r12 = r18
            r13 = r19
            r14 = r20
            r15 = r21
            boolean r3 = isSupportedAdaptiveAudioTrack(r9, r10, r11, r12, r13, r14, r15)
            if (r3 == 0) goto L60
            int r3 = r2 + 1
            r1[r2] = r8
            r2 = r3
        L60:
            int r8 = r8 + 1
            goto L43
        L63:
            return r1
        L64:
            int[] r0 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.NO_TRACKS
            return r0
    }

    private static int getAdaptiveVideoTrackCountForMimeType(com.google.android.exoplayer2.source.TrackGroup r12, int[] r13, int r14, java.lang.String r15, int r16, int r17, int r18, int r19, java.util.List<java.lang.Integer> r20) {
            r0 = 0
            r1 = r0
        L2:
            int r2 = r20.size()
            if (r0 >= r2) goto L2f
            r2 = r20
            java.lang.Object r3 = r2.get(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            com.google.android.exoplayer2.Format r4 = r12.getFormat(r3)
            r6 = r13[r3]
            r7 = r14
            r5 = r15
            r8 = r16
            r9 = r17
            r10 = r18
            r11 = r19
            boolean r3 = isSupportedAdaptiveVideoTrack(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r3 == 0) goto L2c
            int r1 = r1 + 1
        L2c:
            int r0 = r0 + 1
            goto L2
        L2f:
            return r1
    }

    private static int[] getAdaptiveVideoTracksForGroup(com.google.android.exoplayer2.source.TrackGroup r5, int[] r6, boolean r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, boolean r15) {
            int r0 = r5.length
            r1 = 2
            if (r0 >= r1) goto L8
            int[] r5 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.NO_TRACKS
            return r5
        L8:
            java.util.List r14 = getViewportFilteredTrackIndices(r5, r13, r14, r15)
            int r13 = r14.size()
            if (r13 >= r1) goto L15
            int[] r5 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.NO_TRACKS
            return r5
        L15:
            r13 = 0
            if (r7 != 0) goto L6b
            java.util.HashSet r15 = new java.util.HashSet
            r15.<init>()
            r7 = 0
            r0 = r7
            r2 = r0
            r3 = r13
        L21:
            int r7 = r14.size()
            if (r0 >= r7) goto L61
            java.lang.Object r7 = r14.get(r0)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            com.google.android.exoplayer2.Format r7 = r5.getFormat(r7)
            java.lang.String r7 = r7.sampleMimeType
            boolean r13 = r15.add(r7)
            if (r13 == 0) goto L50
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r7
            r7 = r6
            r6 = r5
            int r5 = getAdaptiveVideoTrackCountForMimeType(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r4 = r13
            r13 = r9
            r9 = r4
            if (r5 <= r2) goto L57
            r2 = r5
            r3 = r13
            goto L57
        L50:
            r7 = r10
            r10 = r9
            r9 = r12
            r12 = r11
            r11 = r7
            r7 = r6
            r6 = r5
        L57:
            int r0 = r0 + 1
            r5 = r12
            r12 = r9
            r9 = r10
            r10 = r11
            r11 = r5
            r5 = r6
            r6 = r7
            goto L21
        L61:
            r4 = r10
            r10 = r9
            r9 = r12
            r13 = r9
            r9 = r3
        L66:
            r12 = r11
            r11 = r4
            r7 = r6
            r6 = r5
            goto L72
        L6b:
            r4 = r10
            r10 = r9
            r9 = r12
            r7 = r13
            r13 = r9
            r9 = r7
            goto L66
        L72:
            filterAdaptiveVideoTrackCountForMimeType(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            int r5 = r14.size()
            if (r5 >= r1) goto L7e
            int[] r5 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.NO_TRACKS
            return r5
        L7e:
            int[] r5 = com.google.android.exoplayer2.util.Util.toArray(r14)
            return r5
    }

    public static int getFormatLanguageScore(com.google.android.exoplayer2.Format r1, java.lang.String r2, boolean r3) {
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L10
            java.lang.String r0 = r1.language
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L10
            r1 = 4
            return r1
        L10:
            java.lang.String r2 = normalizeUndeterminedLanguageToNull(r2)
            java.lang.String r1 = r1.language
            java.lang.String r1 = normalizeUndeterminedLanguageToNull(r1)
            r0 = 0
            if (r1 == 0) goto L46
            if (r2 != 0) goto L20
            goto L46
        L20:
            boolean r3 = r1.startsWith(r2)
            if (r3 != 0) goto L44
            boolean r3 = r2.startsWith(r1)
            if (r3 == 0) goto L2d
            goto L44
        L2d:
            java.lang.String r3 = "-"
            java.lang.String[] r1 = com.google.android.exoplayer2.util.Util.splitAtFirst(r1, r3)
            r1 = r1[r0]
            java.lang.String[] r2 = com.google.android.exoplayer2.util.Util.splitAtFirst(r2, r3)
            r2 = r2[r0]
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L43
            r1 = 2
            return r1
        L43:
            return r0
        L44:
            r1 = 3
            return r1
        L46:
            if (r3 == 0) goto L4c
            if (r1 != 0) goto L4c
            r1 = 1
            return r1
        L4c:
            return r0
    }

    private static android.graphics.Point getMaxVideoSizeInViewport(boolean r3, int r4, int r5, int r6, int r7) {
            if (r3 == 0) goto Lf
            r3 = 0
            r0 = 1
            if (r6 <= r7) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r3
        L9:
            if (r4 <= r5) goto Lc
            r3 = r0
        Lc:
            if (r1 == r3) goto Lf
            goto L12
        Lf:
            r2 = r5
            r5 = r4
            r4 = r2
        L12:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L22
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = com.google.android.exoplayer2.util.Util.ceilDivide(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L22:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.google.android.exoplayer2.util.Util.ceilDivide(r3, r7)
            r5.<init>(r3, r4)
            return r5
    }

    private static java.util.List<java.lang.Integer> getViewportFilteredTrackIndices(com.google.android.exoplayer2.source.TrackGroup r10, int r11, int r12, boolean r13) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.length
            r0.<init>(r1)
            r1 = 0
            r2 = r1
        L9:
            int r3 = r10.length
            if (r2 >= r3) goto L17
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.add(r3)
            int r2 = r2 + 1
            goto L9
        L17:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r11 == r2) goto L78
            if (r12 != r2) goto L1f
            goto L78
        L1f:
            r3 = r2
        L20:
            int r4 = r10.length
            if (r1 >= r4) goto L51
            com.google.android.exoplayer2.Format r4 = r10.getFormat(r1)
            int r5 = r4.width
            if (r5 <= 0) goto L4e
            int r6 = r4.height
            if (r6 <= 0) goto L4e
            android.graphics.Point r5 = getMaxVideoSizeInViewport(r13, r11, r12, r5, r6)
            int r6 = r4.width
            int r4 = r4.height
            int r7 = r6 * r4
            int r8 = r5.x
            float r8 = (float) r8
            r9 = 1065017672(0x3f7ae148, float:0.98)
            float r8 = r8 * r9
            int r8 = (int) r8
            if (r6 < r8) goto L4e
            int r5 = r5.y
            float r5 = (float) r5
            float r5 = r5 * r9
            int r5 = (int) r5
            if (r4 < r5) goto L4e
            if (r7 >= r3) goto L4e
            r3 = r7
        L4e:
            int r1 = r1 + 1
            goto L20
        L51:
            if (r3 == r2) goto L78
            int r11 = r0.size()
            int r11 = r11 + (-1)
        L59:
            if (r11 < 0) goto L78
            java.lang.Object r12 = r0.get(r11)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            com.google.android.exoplayer2.Format r12 = r10.getFormat(r12)
            int r12 = r12.getPixelCount()
            r13 = -1
            if (r12 == r13) goto L72
            if (r12 <= r3) goto L75
        L72:
            r0.remove(r11)
        L75:
            int r11 = r11 + (-1)
            goto L59
        L78:
            return r0
    }

    public static boolean isSupported(int r1, boolean r2) {
            int r1 = com.google.android.exoplayer2.RendererCapabilities.getFormatSupport(r1)
            r0 = 4
            if (r1 == r0) goto Lf
            if (r2 == 0) goto Ld
            r2 = 3
            if (r1 != r2) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    private static boolean isSupportedAdaptiveAudioTrack(com.google.android.exoplayer2.Format r2, int r3, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioConfigurationTuple r4, int r5, boolean r6, boolean r7, boolean r8) {
            r0 = 0
            boolean r3 = isSupported(r3, r0)
            if (r3 == 0) goto L32
            int r3 = r2.bitrate
            r1 = -1
            if (r3 == r1) goto Le
            if (r3 > r5) goto L32
        Le:
            if (r8 != 0) goto L18
            int r3 = r2.channelCount
            if (r3 == r1) goto L32
            int r5 = r4.channelCount
            if (r3 != r5) goto L32
        L18:
            if (r6 != 0) goto L26
            java.lang.String r3 = r2.sampleMimeType
            if (r3 == 0) goto L32
            java.lang.String r5 = r4.mimeType
            boolean r3 = android.text.TextUtils.equals(r3, r5)
            if (r3 == 0) goto L32
        L26:
            if (r7 != 0) goto L30
            int r2 = r2.sampleRate
            if (r2 == r1) goto L32
            int r3 = r4.sampleRate
            if (r2 != r3) goto L32
        L30:
            r2 = 1
            return r2
        L32:
            return r0
    }

    private static boolean isSupportedAdaptiveVideoTrack(com.google.android.exoplayer2.Format r2, java.lang.String r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = 0
            boolean r1 = isSupported(r4, r0)
            if (r1 == 0) goto L36
            r4 = r4 & r5
            if (r4 == 0) goto L36
            if (r3 == 0) goto L14
            java.lang.String r4 = r2.sampleMimeType
            boolean r3 = com.google.android.exoplayer2.util.Util.areEqual(r4, r3)
            if (r3 == 0) goto L36
        L14:
            int r3 = r2.width
            r4 = -1
            if (r3 == r4) goto L1b
            if (r3 > r6) goto L36
        L1b:
            int r3 = r2.height
            if (r3 == r4) goto L21
            if (r3 > r7) goto L36
        L21:
            float r3 = r2.frameRate
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L2e
            float r5 = (float) r8
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L36
        L2e:
            int r2 = r2.bitrate
            if (r2 == r4) goto L34
            if (r2 > r9) goto L36
        L34:
            r2 = 1
            return r2
        L36:
            return r0
    }

    private static void maybeConfigureRenderersForTunneling(com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo r10, int[][][] r11, com.google.android.exoplayer2.RendererConfiguration[] r12, com.google.android.exoplayer2.trackselection.TrackSelection[] r13, int r14) {
            if (r14 != 0) goto L3
            goto L49
        L3:
            r0 = 0
            r1 = -1
            r2 = r0
            r3 = r1
            r4 = r3
        L8:
            int r5 = r10.getRendererCount()
            r6 = 1
            if (r2 >= r5) goto L37
            int r5 = r10.getRendererType(r2)
            r7 = r13[r2]
            if (r5 == r6) goto L1a
            r8 = 2
            if (r5 != r8) goto L34
        L1a:
            if (r7 == 0) goto L34
            r8 = r11[r2]
            com.google.android.exoplayer2.source.TrackGroupArray r9 = r10.getTrackGroups(r2)
            boolean r7 = rendererSupportsTunneling(r8, r9, r7)
            if (r7 == 0) goto L34
            if (r5 != r6) goto L30
            if (r4 == r1) goto L2e
        L2c:
            r10 = r0
            goto L38
        L2e:
            r4 = r2
            goto L34
        L30:
            if (r3 == r1) goto L33
            goto L2c
        L33:
            r3 = r2
        L34:
            int r2 = r2 + 1
            goto L8
        L37:
            r10 = r6
        L38:
            if (r4 == r1) goto L3d
            if (r3 == r1) goto L3d
            r0 = r6
        L3d:
            r10 = r10 & r0
            if (r10 == 0) goto L49
            com.google.android.exoplayer2.RendererConfiguration r10 = new com.google.android.exoplayer2.RendererConfiguration
            r10.<init>(r14)
            r12[r4] = r10
            r12[r3] = r10
        L49:
            return
    }

    public static java.lang.String normalizeUndeterminedLanguageToNull(java.lang.String r1) {
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L10
            java.lang.String r0 = "und"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Lf
            goto L10
        Lf:
            return r1
        L10:
            r1 = 0
            return r1
    }

    private static boolean rendererSupportsTunneling(int[][] r4, com.google.android.exoplayer2.source.TrackGroupArray r5, com.google.android.exoplayer2.trackselection.TrackSelection r6) {
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            com.google.android.exoplayer2.source.TrackGroup r1 = r6.getTrackGroup()
            int r5 = r5.indexOf(r1)
            r1 = r0
        Ld:
            int r2 = r6.length()
            if (r1 >= r2) goto L27
            r2 = r4[r5]
            int r3 = r6.getIndexInTrackGroup(r1)
            r2 = r2[r3]
            int r2 = com.google.android.exoplayer2.RendererCapabilities.getTunnelingSupport(r2)
            r3 = 32
            if (r2 == r3) goto L24
            return r0
        L24:
            int r1 = r1 + 1
            goto Ld
        L27:
            r4 = 1
            return r4
    }

    private static com.google.android.exoplayer2.trackselection.TrackSelection.Definition selectAdaptiveVideoTrack(com.google.android.exoplayer2.source.TrackGroupArray r12, int[][] r13, int r14, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r15) {
            boolean r0 = r15.allowVideoNonSeamlessAdaptiveness
            if (r0 == 0) goto L8
            r0 = 24
        L6:
            r4 = r0
            goto Lb
        L8:
            r0 = 16
            goto L6
        Lb:
            boolean r0 = r15.allowVideoMixedMimeTypeAdaptiveness
            r1 = 0
            if (r0 == 0) goto L16
            r14 = r14 & r4
            if (r14 == 0) goto L16
            r14 = 1
            r3 = r14
            goto L17
        L16:
            r3 = r1
        L17:
            r14 = r1
        L18:
            int r0 = r12.length
            if (r14 >= r0) goto L40
            com.google.android.exoplayer2.source.TrackGroup r1 = r12.get(r14)
            r2 = r13[r14]
            int r5 = r15.maxVideoWidth
            int r6 = r15.maxVideoHeight
            int r7 = r15.maxVideoFrameRate
            int r8 = r15.maxVideoBitrate
            int r9 = r15.viewportWidth
            int r10 = r15.viewportHeight
            boolean r11 = r15.viewportOrientationMayChange
            int[] r0 = getAdaptiveVideoTracksForGroup(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            int r2 = r0.length
            if (r2 <= 0) goto L3d
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r12 = new com.google.android.exoplayer2.trackselection.TrackSelection$Definition
            r12.<init>(r1, r0)
            return r12
        L3d:
            int r14 = r14 + 1
            goto L18
        L40:
            r12 = 0
            return r12
    }

    private static com.google.android.exoplayer2.trackselection.TrackSelection.Definition selectFixedVideoTrack(com.google.android.exoplayer2.source.TrackGroupArray r19, int[][] r20, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r21) {
            r0 = r19
            r1 = r21
            r4 = -1
            r9 = r4
            r10 = r9
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
        Lb:
            int r11 = r0.length
            if (r5 >= r11) goto Ldb
            com.google.android.exoplayer2.source.TrackGroup r11 = r0.get(r5)
            int r12 = r1.viewportWidth
            int r13 = r1.viewportHeight
            boolean r14 = r1.viewportOrientationMayChange
            java.util.List r12 = getViewportFilteredTrackIndices(r11, r12, r13, r14)
            r13 = r20[r5]
            r14 = 0
        L20:
            int r15 = r11.length
            if (r14 >= r15) goto Ld2
            r15 = r13[r14]
            r16 = 0
            boolean r2 = r1.exceedRendererCapabilitiesIfNecessary
            boolean r2 = isSupported(r15, r2)
            if (r2 == 0) goto Lcb
            com.google.android.exoplayer2.Format r2 = r11.getFormat(r14)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            boolean r15 = r12.contains(r15)
            r17 = 1
            if (r15 == 0) goto L6a
            int r15 = r2.width
            if (r15 == r4) goto L48
            int r3 = r1.maxVideoWidth
            if (r15 > r3) goto L6a
        L48:
            int r3 = r2.height
            if (r3 == r4) goto L50
            int r15 = r1.maxVideoHeight
            if (r3 > r15) goto L6a
        L50:
            float r3 = r2.frameRate
            r15 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r15 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r15 == 0) goto L5f
            int r15 = r1.maxVideoFrameRate
            float r15 = (float) r15
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r3 > 0) goto L6a
        L5f:
            int r3 = r2.bitrate
            if (r3 == r4) goto L67
            int r15 = r1.maxVideoBitrate
            if (r3 > r15) goto L6a
        L67:
            r3 = r17
            goto L6b
        L6a:
            r3 = 0
        L6b:
            if (r3 != 0) goto L73
            boolean r15 = r1.exceedVideoConstraintsIfNecessary
            if (r15 != 0) goto L73
            goto Lcb
        L73:
            if (r3 == 0) goto L77
            r15 = 2
            goto L79
        L77:
            r15 = r17
        L79:
            r4 = r13[r14]
            r0 = 0
            boolean r4 = isSupported(r4, r0)
            if (r4 == 0) goto L84
            int r15 = r15 + 1000
        L84:
            if (r15 <= r8) goto L89
            r18 = r17
            goto L8b
        L89:
            r18 = r0
        L8b:
            if (r15 != r8) goto Lbe
            int r0 = r2.bitrate
            int r0 = compareFormatValues(r0, r9)
            r18 = r0
            boolean r0 = r1.forceLowestBitrate
            if (r0 == 0) goto La3
            if (r18 == 0) goto La3
            if (r18 >= 0) goto L9e
            goto La0
        L9e:
            r17 = 0
        La0:
            r18 = r17
            goto Lbe
        La3:
            int r0 = r2.getPixelCount()
            if (r0 == r10) goto Lae
            int r0 = compareFormatValues(r0, r10)
            goto Lb4
        Lae:
            int r0 = r2.bitrate
            int r0 = compareFormatValues(r0, r9)
        Lb4:
            if (r4 == 0) goto Lbb
            if (r3 == 0) goto Lbb
            if (r0 <= 0) goto L9e
            goto La0
        Lbb:
            if (r0 >= 0) goto L9e
            goto La0
        Lbe:
            if (r18 == 0) goto Lcb
            int r0 = r2.bitrate
            int r2 = r2.getPixelCount()
            r9 = r0
            r10 = r2
            r6 = r11
            r7 = r14
            r8 = r15
        Lcb:
            int r14 = r14 + 1
            r0 = r19
            r4 = -1
            goto L20
        Ld2:
            r16 = 0
            int r5 = r5 + 1
            r0 = r19
            r4 = -1
            goto Lb
        Ldb:
            r16 = 0
            if (r6 != 0) goto Le0
            return r16
        Le0:
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r0 = new com.google.android.exoplayer2.trackselection.TrackSelection$Definition
            int[] r1 = new int[]{r7}
            r0.<init>(r6, r1)
            return r0
    }

    public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder buildUponParameters() {
            r0 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = r0.getParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.buildUpon()
            return r0
    }

    @java.lang.Deprecated
    public final void clearSelectionOverride(int r2, com.google.android.exoplayer2.source.TrackGroupArray r3) {
            r1 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r1.buildUponParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r2 = r0.clearSelectionOverride(r2, r3)
            r1.setParameters(r2)
            return
    }

    @java.lang.Deprecated
    public final void clearSelectionOverrides() {
            r1 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r1.buildUponParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.clearSelectionOverrides()
            r1.setParameters(r0)
            return
    }

    @java.lang.Deprecated
    public final void clearSelectionOverrides(int r2) {
            r1 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r1.buildUponParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r2 = r0.clearSelectionOverrides(r2)
            r1.setParameters(r2)
            return
    }

    public void experimental_allowMultipleAdaptiveSelections() {
            r1 = this;
            r0 = 1
            r1.allowMultipleAdaptiveSelections = r0
            return
    }

    public com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters getParameters() {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters> r0 = r0.parametersReference
            java.lang.Object r0 = r0.get()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters) r0
            return r0
    }

    @java.lang.Deprecated
    public final boolean getRendererDisabled(int r1) {
            r0 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = r0.getParameters()
            boolean r0 = r0.getRendererDisabled(r1)
            return r0
    }

    @java.lang.Deprecated
    public final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride getSelectionOverride(int r1, com.google.android.exoplayer2.source.TrackGroupArray r2) {
            r0 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = r0.getParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride r0 = r0.getSelectionOverride(r1, r2)
            return r0
    }

    @java.lang.Deprecated
    public final boolean hasSelectionOverride(int r1, com.google.android.exoplayer2.source.TrackGroupArray r2) {
            r0 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = r0.getParameters()
            boolean r0 = r0.hasSelectionOverride(r1, r2)
            return r0
    }

    public com.google.android.exoplayer2.trackselection.TrackSelection.Definition[] selectAllTracks(com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo r20, int[][][] r21, int[] r22, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r23, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r24) throws com.google.android.exoplayer2.ExoPlaybackException {
            r19 = this;
            r7 = r20
            int r8 = r7.getRendererCount()
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition[] r9 = new com.google.android.exoplayer2.trackselection.TrackSelection.Definition[r8]
            r0 = 0
            r6 = 0
            r11 = 0
        Lb:
            r12 = 2
            r13 = 1
            if (r6 >= r8) goto L44
            int r1 = r7.getRendererType(r6)
            if (r12 != r1) goto L3f
            if (r0 != 0) goto L31
            com.google.android.exoplayer2.source.TrackGroupArray r1 = r7.getTrackGroups(r6)
            r2 = r21[r6]
            r3 = r22[r6]
            r5 = 1
            r0 = r19
            r4 = r23
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r1 = r0.selectVideoTrack(r1, r2, r3, r4, r5)
            r2 = r0
            r9[r6] = r1
            if (r1 == 0) goto L2f
            r0 = r13
            goto L33
        L2f:
            r0 = 0
            goto L33
        L31:
            r2 = r19
        L33:
            com.google.android.exoplayer2.source.TrackGroupArray r1 = r7.getTrackGroups(r6)
            int r1 = r1.length
            if (r1 <= 0) goto L3c
            goto L3d
        L3c:
            r13 = 0
        L3d:
            r11 = r11 | r13
            goto L41
        L3f:
            r2 = r19
        L41:
            int r6 = r6 + 1
            goto Lb
        L44:
            r2 = r19
            r14 = -1
            r4 = r14
            r0 = 0
            r1 = 0
            r3 = 0
        L4b:
            if (r0 >= r8) goto Lc0
            int r5 = r7.getRendererType(r0)
            if (r13 != r5) goto Laa
            boolean r5 = r2.allowMultipleAdaptiveSelections
            if (r5 != 0) goto L5d
            if (r11 != 0) goto L5a
            goto L5d
        L5a:
            r5 = 0
        L5b:
            r6 = r1
            goto L5f
        L5d:
            r5 = r13
            goto L5b
        L5f:
            com.google.android.exoplayer2.source.TrackGroupArray r1 = r7.getTrackGroups(r0)
            r2 = r21[r0]
            r16 = r3
            r3 = r22[r0]
            r12 = r4
            r10 = r6
            r15 = r16
            r17 = 0
            r18 = 0
            r4 = r23
            r6 = r24
            r16 = r0
            r0 = r19
            android.util.Pair r1 = r0.selectAudioTrack(r1, r2, r3, r4, r5, r6)
            if (r1 == 0) goto Lb6
            if (r15 == 0) goto L8b
            java.lang.Object r2 = r1.second
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore r2 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore) r2
            int r2 = r2.compareTo2(r15)
            if (r2 <= 0) goto Lb6
        L8b:
            if (r12 == r14) goto L8f
            r9[r12] = r18
        L8f:
            java.lang.Object r2 = r1.first
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r2 = (com.google.android.exoplayer2.trackselection.TrackSelection.Definition) r2
            r9[r16] = r2
            com.google.android.exoplayer2.source.TrackGroup r3 = r2.group
            int[] r2 = r2.tracks
            r2 = r2[r17]
            com.google.android.exoplayer2.Format r2 = r3.getFormat(r2)
            java.lang.String r2 = r2.language
            java.lang.Object r1 = r1.second
            r3 = r1
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore r3 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore) r3
            r1 = r2
            r12 = r16
            goto Lb8
        Laa:
            r16 = r0
            r10 = r1
            r0 = r2
            r15 = r3
            r12 = r4
            r17 = 0
            r18 = 0
            r4 = r23
        Lb6:
            r1 = r10
            r3 = r15
        Lb8:
            int r2 = r16 + 1
            r4 = r2
            r2 = r0
            r0 = r4
            r4 = r12
            r12 = 2
            goto L4b
        Lc0:
            r4 = r23
            r10 = r1
            r0 = r2
            r17 = 0
            r18 = 0
            r3 = r14
            r1 = r17
            r2 = r18
        Lcd:
            if (r1 >= r8) goto L112
            int r5 = r7.getRendererType(r1)
            r6 = 2
            if (r5 == r13) goto L10f
            if (r5 == r6) goto L10f
            r11 = 3
            if (r5 == r11) goto Le8
            com.google.android.exoplayer2.source.TrackGroupArray r11 = r7.getTrackGroups(r1)
            r12 = r21[r1]
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r5 = r0.selectOtherTrack(r5, r11, r12, r4)
            r9[r1] = r5
            goto L10f
        Le8:
            com.google.android.exoplayer2.source.TrackGroupArray r5 = r7.getTrackGroups(r1)
            r11 = r21[r1]
            android.util.Pair r5 = r0.selectTextTrack(r5, r11, r4, r10)
            if (r5 == 0) goto L10f
            if (r2 == 0) goto L100
            java.lang.Object r11 = r5.second
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$TextTrackScore r11 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TextTrackScore) r11
            int r11 = r11.compareTo2(r2)
            if (r11 <= 0) goto L10f
        L100:
            if (r3 == r14) goto L104
            r9[r3] = r18
        L104:
            java.lang.Object r2 = r5.first
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r2 = (com.google.android.exoplayer2.trackselection.TrackSelection.Definition) r2
            r9[r1] = r2
            java.lang.Object r2 = r5.second
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$TextTrackScore r2 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TextTrackScore) r2
            r3 = r1
        L10f:
            int r1 = r1 + 1
            goto Lcd
        L112:
            return r9
    }

    public android.util.Pair<com.google.android.exoplayer2.trackselection.TrackSelection.Definition, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore> selectAudioTrack(com.google.android.exoplayer2.source.TrackGroupArray r15, int[][] r16, int r17, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r18, boolean r19, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r20) throws com.google.android.exoplayer2.ExoPlaybackException {
            r14 = this;
            r0 = r18
            r1 = -1
            r2 = 0
            r3 = 0
            r5 = r1
            r6 = r5
            r7 = r2
            r4 = r3
        L9:
            int r8 = r15.length
            if (r4 >= r8) goto L47
            com.google.android.exoplayer2.source.TrackGroup r8 = r15.get(r4)
            r9 = r16[r4]
            r10 = r3
        L14:
            int r11 = r8.length
            if (r10 >= r11) goto L44
            r11 = r9[r10]
            boolean r12 = r0.exceedRendererCapabilitiesIfNecessary
            boolean r11 = isSupported(r11, r12)
            if (r11 == 0) goto L41
            com.google.android.exoplayer2.Format r11 = r8.getFormat(r10)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore r12 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore
            r13 = r9[r10]
            r12.<init>(r11, r0, r13)
            boolean r11 = r12.isWithinConstraints
            if (r11 != 0) goto L36
            boolean r11 = r0.exceedAudioConstraintsIfNecessary
            if (r11 != 0) goto L36
            goto L41
        L36:
            if (r7 == 0) goto L3e
            int r11 = r12.compareTo2(r7)
            if (r11 <= 0) goto L41
        L3e:
            r5 = r4
            r6 = r10
            r7 = r12
        L41:
            int r10 = r10 + 1
            goto L14
        L44:
            int r4 = r4 + 1
            goto L9
        L47:
            if (r5 != r1) goto L4a
            return r2
        L4a:
            com.google.android.exoplayer2.source.TrackGroup r14 = r15.get(r5)
            boolean r1 = r0.forceHighestSupportedBitrate
            if (r1 != 0) goto L77
            boolean r1 = r0.forceLowestBitrate
            if (r1 != 0) goto L77
            if (r19 == 0) goto L77
            r1 = r16[r5]
            int r3 = r0.maxAudioBitrate
            boolean r4 = r0.allowAudioMixedMimeTypeAdaptiveness
            boolean r5 = r0.allowAudioMixedSampleRateAdaptiveness
            boolean r0 = r0.allowAudioMixedChannelCountAdaptiveness
            r19 = r0
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            int[] r0 = getAdaptiveAudioTracks(r14, r15, r16, r17, r18, r19)
            int r1 = r0.length
            if (r1 <= 0) goto L77
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r2 = new com.google.android.exoplayer2.trackselection.TrackSelection$Definition
            r2.<init>(r14, r0)
        L77:
            if (r2 != 0) goto L82
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r2 = new com.google.android.exoplayer2.trackselection.TrackSelection$Definition
            int[] r0 = new int[]{r6}
            r2.<init>(r14, r0)
        L82:
            java.lang.Object r14 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r7)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$AudioTrackScore r14 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.AudioTrackScore) r14
            android.util.Pair r14 = android.util.Pair.create(r2, r14)
            return r14
    }

    public com.google.android.exoplayer2.trackselection.TrackSelection.Definition selectOtherTrack(int r10, com.google.android.exoplayer2.source.TrackGroupArray r11, int[][] r12, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r13) throws com.google.android.exoplayer2.ExoPlaybackException {
            r9 = this;
            r9 = 0
            r10 = 0
            r1 = r9
            r0 = r10
            r2 = r0
            r3 = r2
        L6:
            int r4 = r11.length
            if (r0 >= r4) goto L3f
            com.google.android.exoplayer2.source.TrackGroup r4 = r11.get(r0)
            r5 = r12[r0]
            r6 = r10
        L11:
            int r7 = r4.length
            if (r6 >= r7) goto L3c
            r7 = r5[r6]
            boolean r8 = r13.exceedRendererCapabilitiesIfNecessary
            boolean r7 = isSupported(r7, r8)
            if (r7 == 0) goto L39
            com.google.android.exoplayer2.Format r7 = r4.getFormat(r6)
            int r7 = r7.selectionFlags
            r8 = 1
            r7 = r7 & r8
            if (r7 == 0) goto L2a
            r8 = 2
        L2a:
            r7 = r5[r6]
            boolean r7 = isSupported(r7, r10)
            if (r7 == 0) goto L34
            int r8 = r8 + 1000
        L34:
            if (r8 <= r3) goto L39
            r1 = r4
            r2 = r6
            r3 = r8
        L39:
            int r6 = r6 + 1
            goto L11
        L3c:
            int r0 = r0 + 1
            goto L6
        L3f:
            if (r1 != 0) goto L42
            return r9
        L42:
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r9 = new com.google.android.exoplayer2.trackselection.TrackSelection$Definition
            int[] r10 = new int[]{r2}
            r9.<init>(r1, r10)
            return r9
    }

    public android.util.Pair<com.google.android.exoplayer2.trackselection.TrackSelection.Definition, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TextTrackScore> selectTextTrack(com.google.android.exoplayer2.source.TrackGroupArray r12, int[][] r13, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r14, java.lang.String r15) throws com.google.android.exoplayer2.ExoPlaybackException {
            r11 = this;
            r11 = 0
            r0 = -1
            r1 = 0
            r3 = r11
            r4 = r3
            r2 = r1
        L6:
            int r5 = r12.length
            if (r2 >= r5) goto L3f
            com.google.android.exoplayer2.source.TrackGroup r5 = r12.get(r2)
            r6 = r13[r2]
            r7 = r1
        L11:
            int r8 = r5.length
            if (r7 >= r8) goto L3c
            r8 = r6[r7]
            boolean r9 = r14.exceedRendererCapabilitiesIfNecessary
            boolean r8 = isSupported(r8, r9)
            if (r8 == 0) goto L39
            com.google.android.exoplayer2.Format r8 = r5.getFormat(r7)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$TextTrackScore r9 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$TextTrackScore
            r10 = r6[r7]
            r9.<init>(r8, r14, r10, r15)
            boolean r8 = r9.isWithinConstraints
            if (r8 == 0) goto L39
            if (r4 == 0) goto L36
            int r8 = r9.compareTo2(r4)
            if (r8 <= 0) goto L39
        L36:
            r3 = r5
            r0 = r7
            r4 = r9
        L39:
            int r7 = r7 + 1
            goto L11
        L3c:
            int r2 = r2 + 1
            goto L6
        L3f:
            if (r3 != 0) goto L42
            return r11
        L42:
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r11 = new com.google.android.exoplayer2.trackselection.TrackSelection$Definition
            int[] r12 = new int[]{r0}
            r11.<init>(r3, r12)
            java.lang.Object r12 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$TextTrackScore r12 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TextTrackScore) r12
            android.util.Pair r11 = android.util.Pair.create(r11, r12)
            return r11
    }

    @Override // com.google.android.exoplayer2.trackselection.MappingTrackSelector
    public final android.util.Pair<com.google.android.exoplayer2.RendererConfiguration[], com.google.android.exoplayer2.trackselection.TrackSelection[]> selectTracks(com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo r9, int[][][] r10, int[] r11, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r12) throws com.google.android.exoplayer2.ExoPlaybackException {
            r8 = this;
            java.util.concurrent.atomic.AtomicReference<com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters> r0 = r8.parametersReference
            java.lang.Object r0 = r0.get()
            r5 = r0
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r5 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters) r5
            int r0 = r9.getRendererCount()
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r12
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition[] r8 = r1.selectAllTracks(r2, r3, r4, r5, r6)
            r9 = 0
            r10 = r9
        L18:
            r11 = 0
            if (r10 >= r0) goto L4f
            boolean r12 = r5.getRendererDisabled(r10)
            if (r12 == 0) goto L24
            r8[r10] = r11
            goto L4c
        L24:
            com.google.android.exoplayer2.source.TrackGroupArray r12 = r2.getTrackGroups(r10)
            boolean r4 = r5.hasSelectionOverride(r10, r12)
            if (r4 == 0) goto L4c
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride r4 = r5.getSelectionOverride(r10, r12)
            if (r4 != 0) goto L35
            goto L4a
        L35:
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r11 = new com.google.android.exoplayer2.trackselection.TrackSelection$Definition
            int r6 = r4.groupIndex
            com.google.android.exoplayer2.source.TrackGroup r12 = r12.get(r6)
            int[] r6 = r4.tracks
            int r7 = r4.reason
            int r4 = r4.data
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r11.<init>(r12, r6, r7, r4)
        L4a:
            r8[r10] = r11
        L4c:
            int r10 = r10 + 1
            goto L18
        L4f:
            com.google.android.exoplayer2.trackselection.TrackSelection$Factory r10 = r1.trackSelectionFactory
            com.google.android.exoplayer2.upstream.BandwidthMeter r12 = r1.getBandwidthMeter()
            com.google.android.exoplayer2.trackselection.TrackSelection[] r8 = r10.createTrackSelections(r8, r12)
            com.google.android.exoplayer2.RendererConfiguration[] r10 = new com.google.android.exoplayer2.RendererConfiguration[r0]
        L5b:
            if (r9 >= r0) goto L77
            boolean r12 = r5.getRendererDisabled(r9)
            if (r12 != 0) goto L71
            int r12 = r2.getRendererType(r9)
            r1 = 6
            if (r12 == r1) goto L6e
            r12 = r8[r9]
            if (r12 == 0) goto L71
        L6e:
            com.google.android.exoplayer2.RendererConfiguration r12 = com.google.android.exoplayer2.RendererConfiguration.DEFAULT
            goto L72
        L71:
            r12 = r11
        L72:
            r10[r9] = r12
            int r9 = r9 + 1
            goto L5b
        L77:
            int r9 = r5.tunnelingAudioSessionId
            maybeConfigureRenderersForTunneling(r2, r3, r10, r8, r9)
            android.util.Pair r8 = android.util.Pair.create(r10, r8)
            return r8
    }

    public com.google.android.exoplayer2.trackselection.TrackSelection.Definition selectVideoTrack(com.google.android.exoplayer2.source.TrackGroupArray r1, int[][] r2, int r3, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r4, boolean r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            boolean r0 = r4.forceHighestSupportedBitrate
            if (r0 != 0) goto Lf
            boolean r0 = r4.forceLowestBitrate
            if (r0 != 0) goto Lf
            if (r5 == 0) goto Lf
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r0 = selectAdaptiveVideoTrack(r1, r2, r3, r4)
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 != 0) goto L16
            com.google.android.exoplayer2.trackselection.TrackSelection$Definition r0 = selectFixedVideoTrack(r1, r2, r4)
        L16:
            return r0
    }

    public void setParameters(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r2) {
            r1 = this;
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            java.util.concurrent.atomic.AtomicReference<com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters> r0 = r1.parametersReference
            java.lang.Object r0 = r0.getAndSet(r2)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters) r0
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L14
            r1.invalidate()
        L14:
            return
    }

    public void setParameters(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder r1) {
            r0 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = r1.build()
            r0.setParameters(r1)
            return
    }

    @java.lang.Deprecated
    public final void setRendererDisabled(int r2, boolean r3) {
            r1 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r1.buildUponParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r2 = r0.setRendererDisabled(r2, r3)
            r1.setParameters(r2)
            return
    }

    @java.lang.Deprecated
    public final void setSelectionOverride(int r2, com.google.android.exoplayer2.source.TrackGroupArray r3, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride r4) {
            r1 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r1.buildUponParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r2 = r0.setSelectionOverride(r2, r3, r4)
            r1.setParameters(r2)
            return
    }

    @java.lang.Deprecated
    public void setTunnelingAudioSessionId(int r2) {
            r1 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r1.buildUponParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r2 = r0.setTunnelingAudioSessionId(r2)
            r1.setParameters(r2)
            return
    }
}
