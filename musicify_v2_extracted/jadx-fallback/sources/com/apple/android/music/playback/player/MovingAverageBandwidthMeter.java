package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0003;<=B5\b\u0002\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0005J\b\u0010\"\u001a\u00020\u0006H\u0016J\n\u0010#\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0010H\u0016J\u0010\u0010(\u001a\u00020!2\u0006\u0010'\u001a\u00020\u0010H\u0016J \u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bH\u0016J \u0010/\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bH\u0016J(\u00100\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0005H\u0016J \u00102\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bH\u0016J\u0010\u00103\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u00020!H\u0002J \u00107\u001a\u00020!2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010:\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u0005X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u0005X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u001f\u0010\u0018¨\u0006>"}, d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;", "Lcom/google/android/exoplayer2/upstream/BandwidthMeter;", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "initialBitrateEstimates", "", "", "", "maxWeight", "clock", "Lcom/google/android/exoplayer2/util/Clock;", "resetOnNetworkTypeChange", "", "<init>", "(Ljava/util/Map;ILcom/google/android/exoplayer2/util/Clock;Z)V", "eventDispatcher", "Lcom/google/android/exoplayer2/util/EventDispatcher;", "Lcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;", "slidingPercentile", "Lcom/google/android/exoplayer2/util/SlidingPercentile;", "streamCount", "sampleStartTimeMs", "sampleBytesTransferred", "networkType", "getNetworkType$annotations", "()V", "totalElapsedTimeMs", "totalBytesTransferred", "bitrateEstimate", "lastReportedBitrateEstimate", "networkTypeOverrideSet", "networkTypeOverride", "getNetworkTypeOverride$annotations", "setNetworkTypeOverride", "", "getBitrateEstimate", "getTransferListener", "addEventListener", "eventHandler", "Landroid/os/Handler;", "eventListener", "removeEventListener", "onTransferInitializing", "source", "Lcom/google/android/exoplayer2/upstream/DataSource;", "dataSpec", "Lcom/google/android/exoplayer2/upstream/DataSpec;", "isNetwork", "onTransferStart", "onBytesTransferred", "bytes", "onTransferEnd", "updateBitrateEstimate", "tag", "", "onConnectivityAction", "maybeNotifyBandwidthSample", "elapsedMs", "bytesTransferred", "getInitialBitrateEstimateForNetworkType", "Builder", "ConnectivityActionReceiver", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MovingAverageBandwidthMeter implements com.google.android.exoplayer2.upstream.BandwidthMeter, com.google.android.exoplayer2.upstream.TransferListener {
    private static final int BYTES_TRANSFERRED_FOR_ESTIMATE = 524288;
    private static final int COUNTRY_GROUP_INDEX_2G = 1;
    private static final int COUNTRY_GROUP_INDEX_3G = 2;
    private static final int COUNTRY_GROUP_INDEX_4G = 3;
    private static final int COUNTRY_GROUP_INDEX_WIFI = 0;
    public static final com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Companion Companion = null;
    public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000;
    private static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = null;
    private static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = null;
    private static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = null;
    private static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = null;
    public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 5000;
    private static final int ELAPSED_MILLIS_FOR_ESTIMATE = 2000;
    private static final java.lang.String TAG = null;
    private static com.apple.android.music.playback.player.MovingAverageBandwidthMeter singletonInstance;
    private long bitrateEstimate;
    private final com.google.android.exoplayer2.util.Clock clock;
    private final com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener> eventDispatcher;
    private final java.util.Map<java.lang.Integer, java.lang.Long> initialBitrateEstimates;
    private long lastReportedBitrateEstimate;
    private int networkType;
    private int networkTypeOverride;
    private boolean networkTypeOverrideSet;
    private long sampleBytesTransferred;
    private long sampleStartTimeMs;
    private final com.google.android.exoplayer2.util.SlidingPercentile slidingPercentile;
    private int streamCount;
    private long totalBytesTransferred;
    private long totalElapsedTimeMs;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007J\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;", "", "<init>", "()V", "initialBitrateEstimates", "", "", "", "slidingWindowMaxWeight", "clock", "Lcom/google/android/exoplayer2/util/Clock;", "resetOnNetworkTypeChange", "", "setSlidingWindowMaxWeight", "setInitialBitrateEstimate", "initialBitrateEstimate", "networkType", "countryCode", "", "setClock", "setResetOnNetworkTypeChange", "build", "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public static final com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder.Companion Companion = null;
        private com.google.android.exoplayer2.util.Clock clock;
        private java.util.Map<java.lang.Integer, java.lang.Long> initialBitrateEstimates;
        private boolean resetOnNetworkTypeChange;
        private int slidingWindowMaxWeight;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;", "", "<init>", "()V", "getInitialBitrateEstimatesForCountry", "", "", "", "countryCode", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final java.util.Map<java.lang.Integer, java.lang.Long> getInitialBitrateEstimatesForCountry(java.lang.String r9) {
                    r8 = this;
                    java.lang.String r8 = "countryCode"
                    kotlin.jvm.internal.l.g(r9, r8)
                    com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Companion r8 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Companion
                    int[] r9 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Companion.access$getInitialBitrateCountryGroupAssignment(r8, r9)
                    java.util.HashMap r0 = new java.util.HashMap
                    r1 = 7
                    r0.<init>(r1)
                    r2 = 0
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
                    r4 = 1000000(0xf4240, double:4.940656E-318)
                    java.lang.Long r4 = java.lang.Long.valueOf(r4)
                    r0.put(r3, r4)
                    r3 = 2
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
                    long[] r5 = r8.getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI()
                    r6 = r9[r2]
                    r5 = r5[r6]
                    java.lang.Long r5 = java.lang.Long.valueOf(r5)
                    r0.put(r4, r5)
                    r4 = 3
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                    long[] r6 = r8.getDEFAULT_INITIAL_BITRATE_ESTIMATES_2G()
                    r7 = 1
                    r7 = r9[r7]
                    r6 = r6[r7]
                    java.lang.Long r6 = java.lang.Long.valueOf(r6)
                    r0.put(r5, r6)
                    r5 = 4
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                    long[] r6 = r8.getDEFAULT_INITIAL_BITRATE_ESTIMATES_3G()
                    r3 = r9[r3]
                    r6 = r6[r3]
                    java.lang.Long r3 = java.lang.Long.valueOf(r6)
                    r0.put(r5, r3)
                    r3 = 5
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                    long[] r5 = r8.getDEFAULT_INITIAL_BITRATE_ESTIMATES_4G()
                    r4 = r9[r4]
                    r4 = r5[r4]
                    java.lang.Long r4 = java.lang.Long.valueOf(r4)
                    r0.put(r3, r4)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    long[] r3 = r8.getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI()
                    r4 = r9[r2]
                    r3 = r3[r4]
                    java.lang.Long r3 = java.lang.Long.valueOf(r3)
                    r0.put(r1, r3)
                    r1 = 9
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    long[] r8 = r8.getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI()
                    r9 = r9[r2]
                    r8 = r8[r9]
                    java.lang.Long r8 = java.lang.Long.valueOf(r8)
                    r0.put(r1, r8)
                    return r0
            }
        }

        static {
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Builder$Companion r0 = new com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Builder$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder.Companion = r0
                return
        }

        public Builder() {
                r3 = this;
                r3.<init>()
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Builder$Companion r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder.Companion
                lb.a r1 = Oc.c.h()
                Ck.b0 r1 = r1.a()
                java.lang.Object r1 = r1.f2301a
                android.content.Context r1 = (android.content.Context) r1
                java.lang.String r1 = com.google.android.exoplayer2.util.Util.getCountryCode(r1)
                java.lang.String r2 = "getCountryCode(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.util.Map r0 = r0.getInitialBitrateEstimatesForCountry(r1)
                r3.initialBitrateEstimates = r0
                r0 = 5000(0x1388, float:7.006E-42)
                r3.slidingWindowMaxWeight = r0
                com.google.android.exoplayer2.util.Clock r0 = com.google.android.exoplayer2.util.Clock.DEFAULT
                r3.clock = r0
                r0 = 1
                r3.resetOnNetworkTypeChange = r0
                return
        }

        public final com.apple.android.music.playback.player.MovingAverageBandwidthMeter build() {
                r6 = this;
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter r0 = new com.apple.android.music.playback.player.MovingAverageBandwidthMeter
                java.util.Map<java.lang.Integer, java.lang.Long> r1 = r6.initialBitrateEstimates
                int r2 = r6.slidingWindowMaxWeight
                com.google.android.exoplayer2.util.Clock r3 = r6.clock
                boolean r4 = r6.resetOnNetworkTypeChange
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        public final com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder setClock(com.google.android.exoplayer2.util.Clock r2) {
                r1 = this;
                java.lang.String r0 = "clock"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.clock = r2
                return r1
        }

        public final com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder setInitialBitrateEstimate(int r2, long r3) {
                r1 = this;
                java.util.Map<java.lang.Integer, java.lang.Long> r0 = r1.initialBitrateEstimates
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                r0.put(r2, r3)
                return r1
        }

        public final com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder setInitialBitrateEstimate(long r3) {
                r2 = this;
                java.util.Map<java.lang.Integer, java.lang.Long> r0 = r2.initialBitrateEstimates
                java.util.Set r0 = r0.keySet()
                java.util.Iterator r0 = r0.iterator()
            La:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1e
                java.lang.Object r1 = r0.next()
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r2.setInitialBitrateEstimate(r1, r3)
                goto La
            L1e:
                return r2
        }

        public final com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder setInitialBitrateEstimate(java.lang.String r3) {
                r2 = this;
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Builder$Companion r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder.Companion
                if (r3 == 0) goto L10
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r3 = r3.toUpperCase(r1)
                java.lang.String r1 = "toUpperCase(...)"
                kotlin.jvm.internal.l.f(r3, r1)
                goto L12
            L10:
                java.lang.String r3 = ""
            L12:
                java.util.Map r3 = r0.getInitialBitrateEstimatesForCountry(r3)
                r2.initialBitrateEstimates = r3
                return r2
        }

        public final com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder setResetOnNetworkTypeChange(boolean r1) {
                r0 = this;
                r0.resetOnNetworkTypeChange = r1
                return r0
        }

        public final com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Builder setSlidingWindowMaxWeight(int r1) {
                r0 = this;
                r0.slidingWindowMaxWeight = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0005H\u0002R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI", "", "getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI", "()[J", "DEFAULT_INITIAL_BITRATE_ESTIMATES_2G", "getDEFAULT_INITIAL_BITRATE_ESTIMATES_2G", "DEFAULT_INITIAL_BITRATE_ESTIMATES_3G", "getDEFAULT_INITIAL_BITRATE_ESTIMATES_3G", "DEFAULT_INITIAL_BITRATE_ESTIMATES_4G", "getDEFAULT_INITIAL_BITRATE_ESTIMATES_4G", "DEFAULT_INITIAL_BITRATE_ESTIMATE", "", "COUNTRY_GROUP_INDEX_WIFI", "", "COUNTRY_GROUP_INDEX_2G", "COUNTRY_GROUP_INDEX_3G", "COUNTRY_GROUP_INDEX_4G", "DEFAULT_SLIDING_WINDOW_MAX_WEIGHT", "singletonInstance", "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;", "getSingletonInstance", "ELAPSED_MILLIS_FOR_ESTIMATE", "BYTES_TRANSFERRED_FOR_ESTIMATE", "getInitialBitrateCountryGroupAssignment", "", "country", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ int[] access$getInitialBitrateCountryGroupAssignment(com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Companion r0, java.lang.String r1) {
                int[] r0 = r0.getInitialBitrateCountryGroupAssignment(r1)
                return r0
        }

        private final int[] getInitialBitrateCountryGroupAssignment(java.lang.String r3) {
                r2 = this;
                r2 = 6
                int r0 = r3.hashCode()
                r1 = 2091(0x82b, float:2.93E-42)
                if (r0 == r1) goto Ld56
                r1 = 2092(0x82c, float:2.932E-42)
                if (r0 == r1) goto Ld47
                r1 = 2102(0x836, float:2.946E-42)
                if (r0 == r1) goto Ld38
                r1 = 2103(0x837, float:2.947E-42)
                if (r0 == r1) goto Ld29
                r1 = 2111(0x83f, float:2.958E-42)
                if (r0 == r1) goto Ld1a
                r1 = 2112(0x840, float:2.96E-42)
                if (r0 == r1) goto Ld0b
                r1 = 2135(0x857, float:2.992E-42)
                if (r0 == r1) goto Lcfc
                r1 = 2136(0x858, float:2.993E-42)
                if (r0 == r1) goto Lced
                switch(r0) {
                    case 2083: goto Lce3;
                    case 2084: goto Lcd3;
                    case 2085: goto Lcc3;
                    case 2086: goto Lcb3;
                    default: goto L28;
                }
            L28:
                switch(r0) {
                    case 2088: goto Lca9;
                    case 2094: goto Lc99;
                    case 2105: goto Lc89;
                    case 2114: goto Lc79;
                    case 2115: goto Lc69;
                    case 2116: goto Lc59;
                    case 2117: goto Lc49;
                    case 2118: goto Lc39;
                    case 2119: goto Lc29;
                    case 2120: goto Lc19;
                    case 2133: goto Lc09;
                    case 2142: goto Lbf9;
                    case 2145: goto Lbe9;
                    case 2152: goto Lbdf;
                    case 2153: goto Lbcf;
                    case 2154: goto Lbbf;
                    case 2155: goto Lbaf;
                    case 2156: goto Lb9f;
                    case 2159: goto Lb8f;
                    case 2162: goto Lb7f;
                    case 2163: goto Lb6f;
                    case 2164: goto Lb65;
                    case 2165: goto Lb5b;
                    case 2166: goto Lb4b;
                    case 2167: goto Lb3b;
                    case 2177: goto Lb2b;
                    case 2182: goto Lb21;
                    case 2183: goto Lb11;
                    case 2185: goto Lb07;
                    case 2187: goto Laf7;
                    case 2198: goto Lae7;
                    case 2206: goto Lad7;
                    case 2208: goto Lac7;
                    case 2210: goto Lab7;
                    case 2221: goto Laa7;
                    case 2222: goto La97;
                    case 2223: goto La87;
                    case 2243: goto La77;
                    case 2244: goto La67;
                    case 2245: goto La57;
                    case 2247: goto La47;
                    case 2249: goto La37;
                    case 2252: goto La27;
                    case 2266: goto La17;
                    case 2267: goto La07;
                    case 2269: goto L9f7;
                    case 2270: goto L9e7;
                    case 2271: goto L9d7;
                    case 2272: goto L9c7;
                    case 2273: goto L9b7;
                    case 2274: goto L9a7;
                    case 2277: goto L997;
                    case 2278: goto L987;
                    case 2279: goto L977;
                    case 2281: goto L967;
                    case 2282: goto L95d;
                    case 2283: goto L94d;
                    case 2285: goto L93d;
                    case 2286: goto L92d;
                    case 2288: goto L91d;
                    case 2290: goto L90d;
                    case 2307: goto L8fd;
                    case 2314: goto L8ed;
                    case 2316: goto L8e3;
                    case 2317: goto L8d9;
                    case 2331: goto L8c9;
                    case 2332: goto L8b9;
                    case 2339: goto L8a9;
                    case 2340: goto L89f;
                    case 2341: goto L88f;
                    case 2342: goto L87f;
                    case 2344: goto L86f;
                    case 2345: goto L85f;
                    case 2346: goto L855;
                    case 2347: goto L845;
                    case 2363: goto L83b;
                    case 2371: goto L82b;
                    case 2373: goto L821;
                    case 2374: goto L811;
                    case 2394: goto L801;
                    case 2396: goto L7f1;
                    case 2397: goto L7e1;
                    case 2398: goto L7d7;
                    case 2402: goto L7c7;
                    case 2403: goto L7bd;
                    case 2407: goto L7ad;
                    case 2412: goto L7a3;
                    case 2414: goto L799;
                    case 2415: goto L789;
                    case 2421: goto L779;
                    case 2422: goto L769;
                    case 2423: goto L759;
                    case 2429: goto L74f;
                    case 2431: goto L73f;
                    case 2438: goto L735;
                    case 2439: goto L725;
                    case 2440: goto L715;
                    case 2441: goto L705;
                    case 2442: goto L6fb;
                    case 2445: goto L6f1;
                    case 2452: goto L6e1;
                    case 2454: goto L6d7;
                    case 2455: goto L6c7;
                    case 2456: goto L6b7;
                    case 2457: goto L6a7;
                    case 2458: goto L69d;
                    case 2459: goto L68d;
                    case 2462: goto L67d;
                    case 2463: goto L673;
                    case 2464: goto L669;
                    case 2465: goto L659;
                    case 2466: goto L649;
                    case 2467: goto L639;
                    case 2468: goto L629;
                    case 2469: goto L61f;
                    case 2470: goto L615;
                    case 2471: goto L60b;
                    case 2472: goto L5fb;
                    case 2473: goto L5eb;
                    case 2474: goto L5db;
                    case 2475: goto L5cb;
                    case 2476: goto L5bb;
                    case 2477: goto L5ab;
                    case 2483: goto L59b;
                    case 2485: goto L58b;
                    case 2487: goto L581;
                    case 2488: goto L577;
                    case 2489: goto L567;
                    case 2491: goto L55d;
                    case 2494: goto L54d;
                    case 2497: goto L53d;
                    case 2498: goto L52d;
                    case 2500: goto L523;
                    case 2503: goto L519;
                    case 2508: goto L509;
                    case 2526: goto L4f9;
                    case 2545: goto L4ef;
                    case 2549: goto L4df;
                    case 2550: goto L4cf;
                    case 2551: goto L4c5;
                    case 2552: goto L4b5;
                    case 2555: goto L4a5;
                    case 2556: goto L495;
                    case 2557: goto L48b;
                    case 2562: goto L47b;
                    case 2563: goto L46b;
                    case 2564: goto L461;
                    case 2567: goto L451;
                    case 2569: goto L447;
                    case 2576: goto L437;
                    case 2611: goto L427;
                    case 2621: goto L417;
                    case 2625: goto L407;
                    case 2627: goto L3f7;
                    case 2629: goto L3e7;
                    case 2638: goto L3d7;
                    case 2639: goto L3c7;
                    case 2640: goto L3bd;
                    case 2641: goto L3b3;
                    case 2642: goto L3a9;
                    case 2644: goto L399;
                    case 2645: goto L38f;
                    case 2646: goto L385;
                    case 2647: goto L37b;
                    case 2648: goto L36b;
                    case 2649: goto L361;
                    case 2650: goto L357;
                    case 2651: goto L347;
                    case 2652: goto L337;
                    case 2655: goto L327;
                    case 2656: goto L31d;
                    case 2657: goto L30d;
                    case 2659: goto L2fd;
                    case 2661: goto L2f3;
                    case 2662: goto L2e9;
                    case 2663: goto L2df;
                    case 2671: goto L2cf;
                    case 2672: goto L2c5;
                    case 2675: goto L2b5;
                    case 2676: goto L2ab;
                    case 2678: goto L2a1;
                    case 2680: goto L297;
                    case 2681: goto L28d;
                    case 2682: goto L27d;
                    case 2683: goto L26d;
                    case 2686: goto L263;
                    case 2688: goto L253;
                    case 2690: goto L249;
                    case 2691: goto L239;
                    case 2694: goto L229;
                    case 2700: goto L21f;
                    case 2706: goto L20f;
                    case 2718: goto L1ff;
                    case 2724: goto L1ef;
                    case 2725: goto L1df;
                    case 2731: goto L1d5;
                    case 2733: goto L1cb;
                    case 2735: goto L1c1;
                    case 2737: goto L1b1;
                    case 2739: goto L1a1;
                    case 2744: goto L191;
                    case 2751: goto L187;
                    case 2767: goto L17d;
                    case 2780: goto L173;
                    case 2803: goto L163;
                    case 2828: goto L159;
                    case 2843: goto L14f;
                    case 2855: goto L13f;
                    case 2867: goto L12f;
                    case 2877: goto L125;
                    default: goto L2b;
                }
            L2b:
                switch(r0) {
                    case 2096: goto L11b;
                    case 2097: goto L10b;
                    case 2098: goto Lfb;
                    case 2099: goto Lf1;
                    case 2100: goto Le1;
                    default: goto L2e;
                }
            L2e:
                switch(r0) {
                    case 2122: goto Ld7;
                    case 2123: goto Lc7;
                    case 2124: goto Lb7;
                    case 2125: goto La7;
                    default: goto L31;
                }
            L31:
                switch(r0) {
                    case 2127: goto L9d;
                    case 2128: goto L8d;
                    case 2129: goto L7d;
                    case 2130: goto L6d;
                    default: goto L34;
                }
            L34:
                switch(r0) {
                    case 2147: goto L5d;
                    case 2148: goto L53;
                    case 2149: goto L43;
                    case 2150: goto L39;
                    default: goto L37;
                }
            L37:
                goto Ld5e
            L39:
                java.lang.String r0 = "CI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lcbd
                goto Ld5e
            L43:
                java.lang.String r0 = "CH"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L4d
                goto Ld5e
            L4d:
                int[] r2 = new int[r2]
                r2 = {x10f2: FILL_ARRAY_DATA , data: [0, 1, 0, 0, 0, 2} // fill-array
                return r2
            L53:
                java.lang.String r0 = "CG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lac1
                goto Ld5e
            L5d:
                java.lang.String r0 = "CF"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L67
                goto Ld5e
            L67:
                int[] r2 = new int[r2]
                r2 = {x1102: FILL_ARRAY_DATA , data: [4, 2, 4, 2, 2, 2} // fill-array
                return r2
            L6d:
                java.lang.String r0 = "BT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L77
                goto Ld5e
            L77:
                int[] r2 = new int[r2]
                r2 = {x1112: FILL_ARRAY_DATA , data: [3, 1, 2, 2, 3, 2} // fill-array
                return r2
            L7d:
                java.lang.String r0 = "BS"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L87
                goto Ld5e
            L87:
                int[] r2 = new int[r2]
                r2 = {x1122: FILL_ARRAY_DATA , data: [3, 2, 1, 1, 2, 2} // fill-array
                return r2
            L8d:
                java.lang.String r0 = "BR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L97
                goto Ld5e
            L97:
                int[] r2 = new int[r2]
                r2 = {x1132: FILL_ARRAY_DATA , data: [1, 1, 1, 1, 2, 4} // fill-array
                return r2
            L9d:
                java.lang.String r0 = "BQ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            La7:
                java.lang.String r0 = "BO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb1
                goto Ld5e
            Lb1:
                int[] r2 = new int[r2]
                r2 = {x1142: FILL_ARRAY_DATA , data: [1, 2, 4, 4, 2, 2} // fill-array
                return r2
            Lb7:
                java.lang.String r0 = "BN"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc1
                goto Ld5e
            Lc1:
                int[] r2 = new int[r2]
                r2 = {x1152: FILL_ARRAY_DATA , data: [3, 2, 0, 0, 2, 2} // fill-array
                return r2
            Lc7:
                java.lang.String r0 = "BM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld1
                goto Ld5e
            Ld1:
                int[] r2 = new int[r2]
                r2 = {x1162: FILL_ARRAY_DATA , data: [0, 2, 0, 0, 2, 2} // fill-array
                return r2
            Ld7:
                java.lang.String r0 = "BL"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L643
                goto Ld5e
            Le1:
                java.lang.String r0 = "AU"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Leb
                goto Ld5e
            Leb:
                int[] r2 = new int[r2]
                r2 = {x1172: FILL_ARRAY_DATA , data: [0, 3, 1, 1, 3, 0} // fill-array
                return r2
            Lf1:
                java.lang.String r0 = "AT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lad1
                goto Ld5e
            Lfb:
                java.lang.String r0 = "AS"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L105
                goto Ld5e
            L105:
                int[] r2 = new int[r2]
                r2 = {x1182: FILL_ARRAY_DATA , data: [2, 2, 3, 3, 2, 2} // fill-array
                return r2
            L10b:
                java.lang.String r0 = "AR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L115
                goto Ld5e
            L115:
                int[] r2 = new int[r2]
                r2 = {x1192: FILL_ARRAY_DATA , data: [2, 2, 2, 2, 1, 2} // fill-array
                return r2
            L11b:
                java.lang.String r0 = "AQ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lab1
                goto Ld5e
            L125:
                java.lang.String r0 = "ZW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L3d1
                goto Ld5e
            L12f:
                java.lang.String r0 = "ZM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L139
                goto Ld5e
            L139:
                int[] r2 = new int[r2]
                r2 = {x11a2: FILL_ARRAY_DATA , data: [4, 4, 4, 3, 2, 2} // fill-array
                return r2
            L13f:
                java.lang.String r0 = "ZA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L149
                goto Ld5e
            L149:
                int[] r2 = new int[r2]
                r2 = {x11b2: FILL_ARRAY_DATA , data: [2, 4, 2, 1, 1, 2} // fill-array
                return r2
            L14f:
                java.lang.String r0 = "YT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L595
                goto Ld5e
            L159:
                java.lang.String r0 = "YE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc33
                goto Ld5e
            L163:
                java.lang.String r0 = "XK"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L16d
                goto Ld5e
            L16d:
                int[] r2 = new int[r2]
                r2 = {x11c2: FILL_ARRAY_DATA , data: [1, 2, 1, 1, 2, 2} // fill-array
                return r2
            L173:
                java.lang.String r0 = "WS"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L5b5
                goto Ld5e
            L17d:
                java.lang.String r0 = "WF"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L697
                goto Ld5e
            L187:
                java.lang.String r0 = "VU"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L7d1
                goto Ld5e
            L191:
                java.lang.String r0 = "VN"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L19b
                goto Ld5e
            L19b:
                int[] r2 = new int[r2]
                r2 = {x11d2: FILL_ARRAY_DATA , data: [0, 0, 1, 2, 2, 2} // fill-array
                return r2
            L1a1:
                java.lang.String r0 = "VI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L1ab
                goto Ld5e
            L1ab:
                int[] r2 = new int[r2]
                r2 = {x11e2: FILL_ARRAY_DATA , data: [0, 2, 1, 2, 2, 2} // fill-array
                return r2
            L1b1:
                java.lang.String r0 = "VG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L1bb
                goto Ld5e
            L1bb:
                int[] r2 = new int[r2]
                r2 = {x11f2: FILL_ARRAY_DATA , data: [2, 2, 1, 1, 2, 4} // fill-array
                return r2
            L1c1:
                java.lang.String r0 = "VE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc33
                goto Ld5e
            L1cb:
                java.lang.String r0 = "VC"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            L1d5:
                java.lang.String r0 = "VA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld32
                goto Ld5e
            L1df:
                java.lang.String r0 = "UZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L1e9
                goto Ld5e
            L1e9:
                int[] r2 = new int[r2]
                r2 = {x1202: FILL_ARRAY_DATA , data: [1, 2, 3, 4, 3, 2} // fill-array
                return r2
            L1ef:
                java.lang.String r0 = "UY"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L1f9
                goto Ld5e
            L1f9:
                int[] r2 = new int[r2]
                r2 = {x1212: FILL_ARRAY_DATA , data: [2, 1, 1, 2, 1, 2} // fill-array
                return r2
            L1ff:
                java.lang.String r0 = "US"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L209
                goto Ld5e
            L209:
                int[] r2 = new int[r2]
                r2 = {x1222: FILL_ARRAY_DATA , data: [2, 2, 4, 1, 3, 1} // fill-array
                return r2
            L20f:
                java.lang.String r0 = "UG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L219
                goto Ld5e
            L219:
                int[] r2 = new int[r2]
                r2 = {x1232: FILL_ARRAY_DATA , data: [3, 3, 2, 3, 4, 2} // fill-array
                return r2
            L21f:
                java.lang.String r0 = "UA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc03
                goto Ld5e
            L229:
                java.lang.String r0 = "TZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L233
                goto Ld5e
            L233:
                int[] r2 = new int[r2]
                r2 = {x1242: FILL_ARRAY_DATA , data: [3, 4, 2, 1, 3, 2} // fill-array
                return r2
            L239:
                java.lang.String r0 = "TW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L243
                goto Ld5e
            L243:
                int[] r2 = new int[r2]
                r2 = {x1252: FILL_ARRAY_DATA , data: [0, 0, 0, 0, 0, 0} // fill-array
                return r2
            L249:
                java.lang.String r0 = "TV"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L697
                goto Ld5e
            L253:
                java.lang.String r0 = "TT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L25d
                goto Ld5e
            L25d:
                int[] r2 = new int[r2]
                r2 = {x1262: FILL_ARRAY_DATA , data: [2, 4, 1, 0, 2, 2} // fill-array
                return r2
            L263:
                java.lang.String r0 = "TR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld23
                goto Ld5e
            L26d:
                java.lang.String r0 = "TO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L277
                goto Ld5e
            L277:
                int[] r2 = new int[r2]
                r2 = {x1272: FILL_ARRAY_DATA , data: [3, 2, 4, 3, 2, 2} // fill-array
                return r2
            L27d:
                java.lang.String r0 = "TN"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L287
                goto Ld5e
            L287:
                int[] r2 = new int[r2]
                r2 = {x1282: FILL_ARRAY_DATA , data: [3, 1, 1, 1, 2, 2} // fill-array
                return r2
            L28d:
                java.lang.String r0 = "TM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L697
                goto Ld5e
            L297:
                java.lang.String r0 = "TL"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb89
                goto Ld5e
            L2a1:
                java.lang.String r0 = "TJ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Laf1
                goto Ld5e
            L2ab:
                java.lang.String r0 = "TH"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lbd9
                goto Ld5e
            L2b5:
                java.lang.String r0 = "TG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L2bf
                goto Ld5e
            L2bf:
                int[] r2 = new int[r2]
                r2 = {x1292: FILL_ARRAY_DATA , data: [3, 4, 1, 0, 2, 2} // fill-array
                return r2
            L2c5:
                java.lang.String r0 = "TD"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc63
                goto Ld5e
            L2cf:
                java.lang.String r0 = "TC"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L2d9
                goto Ld5e
            L2d9:
                int[] r2 = new int[r2]
                r2 = {x12a2: FILL_ARRAY_DATA , data: [3, 2, 1, 2, 2, 2} // fill-array
                return r2
            L2df:
                java.lang.String r0 = "SZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lccd
                goto Ld5e
            L2e9:
                java.lang.String r0 = "SY"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc63
                goto Ld5e
            L2f3:
                java.lang.String r0 = "SX"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            L2fd:
                java.lang.String r0 = "SV"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L307
                goto Ld5e
            L307:
                int[] r2 = new int[r2]
                r2 = {x12b2: FILL_ARRAY_DATA , data: [2, 3, 2, 1, 2, 2} // fill-array
                return r2
            L30d:
                java.lang.String r0 = "ST"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L317
                goto Ld5e
            L317:
                int[] r2 = new int[r2]
                r2 = {x12c2: FILL_ARRAY_DATA , data: [2, 2, 1, 2, 2, 2} // fill-array
                return r2
            L31d:
                java.lang.String r0 = "SS"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L991
                goto Ld5e
            L327:
                java.lang.String r0 = "SR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L331
                goto Ld5e
            L331:
                int[] r2 = new int[r2]
                r2 = {x12d2: FILL_ARRAY_DATA , data: [2, 4, 4, 1, 2, 2} // fill-array
                return r2
            L337:
                java.lang.String r0 = "SO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L341
                goto Ld5e
            L341:
                int[] r2 = new int[r2]
                r2 = {x12e2: FILL_ARRAY_DATA , data: [2, 2, 3, 4, 4, 2} // fill-array
                return r2
            L347:
                java.lang.String r0 = "SN"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L351
                goto Ld5e
            L351:
                int[] r2 = new int[r2]
                r2 = {x12f2: FILL_ARRAY_DATA , data: [4, 4, 3, 2, 2, 2} // fill-array
                return r2
            L357:
                java.lang.String r0 = "SM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld32
                goto Ld5e
            L361:
                java.lang.String r0 = "SL"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc93
                goto Ld5e
            L36b:
                java.lang.String r0 = "SK"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L375
                goto Ld5e
            L375:
                int[] r2 = new int[r2]
                r2 = {x1302: FILL_ARRAY_DATA , data: [0, 1, 1, 1, 2, 2} // fill-array
                return r2
            L37b:
                java.lang.String r0 = "SJ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La61
                goto Ld5e
            L385:
                java.lang.String r0 = "SI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc53
                goto Ld5e
            L38f:
                java.lang.String r0 = "SH"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lab1
                goto Ld5e
            L399:
                java.lang.String r0 = "SG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L3a3
                goto Ld5e
            L3a3:
                int[] r2 = new int[r2]
                r2 = {x1312: FILL_ARRAY_DATA , data: [2, 3, 3, 3, 1, 1} // fill-array
                return r2
            L3a9:
                java.lang.String r0 = "SE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lad1
                goto Ld5e
            L3b3:
                java.lang.String r0 = "SD"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc63
                goto Ld5e
            L3bd:
                java.lang.String r0 = "SC"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lab1
                goto Ld5e
            L3c7:
                java.lang.String r0 = "SB"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L3d1
                goto Ld5e
            L3d1:
                int[] r2 = new int[r2]
                r2 = {x1322: FILL_ARRAY_DATA , data: [4, 2, 4, 3, 2, 2} // fill-array
                return r2
            L3d7:
                java.lang.String r0 = "SA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L3e1
                goto Ld5e
            L3e1:
                int[] r2 = new int[r2]
                r2 = {x1332: FILL_ARRAY_DATA , data: [3, 1, 1, 2, 2, 0} // fill-array
                return r2
            L3e7:
                java.lang.String r0 = "RW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L3f1
                goto Ld5e
            L3f1:
                int[] r2 = new int[r2]
                r2 = {x1342: FILL_ARRAY_DATA , data: [3, 3, 2, 0, 2, 2} // fill-array
                return r2
            L3f7:
                java.lang.String r0 = "RU"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L401
                goto Ld5e
            L401:
                int[] r2 = new int[r2]
                r2 = {x1352: FILL_ARRAY_DATA , data: [1, 0, 0, 1, 3, 3} // fill-array
                return r2
            L407:
                java.lang.String r0 = "RS"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L411
                goto Ld5e
            L411:
                int[] r2 = new int[r2]
                r2 = {x1362: FILL_ARRAY_DATA , data: [1, 0, 0, 1, 2, 2} // fill-array
                return r2
            L417:
                java.lang.String r0 = "RO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L421
                goto Ld5e
            L421:
                int[] r2 = new int[r2]
                r2 = {x1372: FILL_ARRAY_DATA , data: [0, 0, 1, 1, 3, 2} // fill-array
                return r2
            L427:
                java.lang.String r0 = "RE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L431
                goto Ld5e
            L431:
                int[] r2 = new int[r2]
                r2 = {x1382: FILL_ARRAY_DATA , data: [0, 3, 2, 3, 1, 2} // fill-array
                return r2
            L437:
                java.lang.String r0 = "QA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L441
                goto Ld5e
            L441:
                int[] r2 = new int[r2]
                r2 = {x1392: FILL_ARRAY_DATA , data: [1, 4, 4, 4, 4, 2} // fill-array
                return r2
            L447:
                java.lang.String r0 = "PY"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L643
                goto Ld5e
            L451:
                java.lang.String r0 = "PW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L45b
                goto Ld5e
            L45b:
                int[] r2 = new int[r2]
                r2 = {x13a2: FILL_ARRAY_DATA , data: [2, 2, 4, 1, 2, 2} // fill-array
                return r2
            L461:
                java.lang.String r0 = "PT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc53
                goto Ld5e
            L46b:
                java.lang.String r0 = "PS"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L475
                goto Ld5e
            L475:
                int[] r2 = new int[r2]
                r2 = {x13b2: FILL_ARRAY_DATA , data: [3, 4, 1, 3, 2, 2} // fill-array
                return r2
            L47b:
                java.lang.String r0 = "PR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L485
                goto Ld5e
            L485:
                int[] r2 = new int[r2]
                r2 = {x13c2: FILL_ARRAY_DATA , data: [2, 0, 2, 1, 2, 0} // fill-array
                return r2
            L48b:
                java.lang.String r0 = "PM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld32
                goto Ld5e
            L495:
                java.lang.String r0 = "PL"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L49f
                goto Ld5e
            L49f:
                int[] r2 = new int[r2]
                r2 = {x13d2: FILL_ARRAY_DATA , data: [1, 0, 2, 2, 4, 4} // fill-array
                return r2
            L4a5:
                java.lang.String r0 = "PK"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L4af
                goto Ld5e
            L4af:
                int[] r2 = new int[r2]
                r2 = {x13e2: FILL_ARRAY_DATA , data: [3, 3, 3, 3, 2, 2} // fill-array
                return r2
            L4b5:
                java.lang.String r0 = "PH"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L4bf
                goto Ld5e
            L4bf:
                int[] r2 = new int[r2]
                r2 = {x13f2: FILL_ARRAY_DATA , data: [2, 1, 2, 3, 2, 1} // fill-array
                return r2
            L4c5:
                java.lang.String r0 = "PG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L72f
                goto Ld5e
            L4cf:
                java.lang.String r0 = "PF"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L4d9
                goto Ld5e
            L4d9:
                int[] r2 = new int[r2]
                r2 = {x1402: FILL_ARRAY_DATA , data: [2, 2, 3, 1, 2, 2} // fill-array
                return r2
            L4df:
                java.lang.String r0 = "PE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L4e9
                goto Ld5e
            L4e9:
                int[] r2 = new int[r2]
                r2 = {x1412: FILL_ARRAY_DATA , data: [1, 2, 4, 4, 3, 2} // fill-array
                return r2
            L4ef:
                java.lang.String r0 = "PA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld50
                goto Ld5e
            L4f9:
                java.lang.String r0 = "OM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L503
                goto Ld5e
            L503:
                int[] r2 = new int[r2]
                r2 = {x1422: FILL_ARRAY_DATA , data: [2, 3, 1, 2, 4, 2} // fill-array
                return r2
            L509:
                java.lang.String r0 = "NZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L513
                goto Ld5e
            L513:
                int[] r2 = new int[r2]
                r2 = {x1432: FILL_ARRAY_DATA , data: [0, 0, 1, 2, 4, 2} // fill-array
                return r2
            L519:
                java.lang.String r0 = "NU"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lab1
                goto Ld5e
            L523:
                java.lang.String r0 = "NR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb89
                goto Ld5e
            L52d:
                java.lang.String r0 = "NP"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L537
                goto Ld5e
            L537:
                int[] r2 = new int[r2]
                r2 = {x1442: FILL_ARRAY_DATA , data: [2, 2, 4, 3, 2, 2} // fill-array
                return r2
            L53d:
                java.lang.String r0 = "NO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L547
                goto Ld5e
            L547:
                int[] r2 = new int[r2]
                r2 = {x1452: FILL_ARRAY_DATA , data: [0, 0, 3, 0, 0, 2} // fill-array
                return r2
            L54d:
                java.lang.String r0 = "NL"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L557
                goto Ld5e
            L557:
                int[] r2 = new int[r2]
                r2 = {x1462: FILL_ARRAY_DATA , data: [2, 1, 4, 3, 0, 4} // fill-array
                return r2
            L55d:
                java.lang.String r0 = "NI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb99
                goto Ld5e
            L567:
                java.lang.String r0 = "NG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L571
                goto Ld5e
            L571:
                int[] r2 = new int[r2]
                r2 = {x1472: FILL_ARRAY_DATA , data: [3, 4, 2, 1, 2, 2} // fill-array
                return r2
            L577:
                java.lang.String r0 = "NF"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La61
                goto Ld5e
            L581:
                java.lang.String r0 = "NE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc33
                goto Ld5e
            L58b:
                java.lang.String r0 = "NC"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L595
                goto Ld5e
            L595:
                int[] r2 = new int[r2]
                r2 = {x1482: FILL_ARRAY_DATA , data: [2, 3, 3, 4, 2, 2} // fill-array
                return r2
            L59b:
                java.lang.String r0 = "NA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L5a5
                goto Ld5e
            L5a5:
                int[] r2 = new int[r2]
                r2 = {x1492: FILL_ARRAY_DATA , data: [3, 4, 3, 2, 2, 2} // fill-array
                return r2
            L5ab:
                java.lang.String r0 = "MZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L5b5
                goto Ld5e
            L5b5:
                int[] r2 = new int[r2]
                r2 = {x14a2: FILL_ARRAY_DATA , data: [3, 1, 2, 2, 2, 2} // fill-array
                return r2
            L5bb:
                java.lang.String r0 = "MY"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L5c5
                goto Ld5e
            L5c5:
                int[] r2 = new int[r2]
                r2 = {x14b2: FILL_ARRAY_DATA , data: [1, 0, 4, 1, 1, 0} // fill-array
                return r2
            L5cb:
                java.lang.String r0 = "MX"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L5d5
                goto Ld5e
            L5d5:
                int[] r2 = new int[r2]
                r2 = {x14c2: FILL_ARRAY_DATA , data: [2, 4, 4, 4, 3, 2} // fill-array
                return r2
            L5db:
                java.lang.String r0 = "MW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L5e5
                goto Ld5e
            L5e5:
                int[] r2 = new int[r2]
                r2 = {x14d2: FILL_ARRAY_DATA , data: [3, 2, 2, 1, 2, 2} // fill-array
                return r2
            L5eb:
                java.lang.String r0 = "MV"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L5f5
                goto Ld5e
            L5f5:
                int[] r2 = new int[r2]
                r2 = {x14e2: FILL_ARRAY_DATA , data: [3, 2, 1, 3, 4, 2} // fill-array
                return r2
            L5fb:
                java.lang.String r0 = "MU"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L605
                goto Ld5e
            L605:
                int[] r2 = new int[r2]
                r2 = {x14f2: FILL_ARRAY_DATA , data: [3, 1, 0, 2, 2, 2} // fill-array
                return r2
            L60b:
                java.lang.String r0 = "MT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lad1
                goto Ld5e
            L615:
                java.lang.String r0 = "MS"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld32
                goto Ld5e
            L61f:
                java.lang.String r0 = "MR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lbc9
                goto Ld5e
            L629:
                java.lang.String r0 = "MQ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L633
                goto Ld5e
            L633:
                int[] r2 = new int[r2]
                r2 = {x1502: FILL_ARRAY_DATA , data: [2, 1, 2, 3, 2, 2} // fill-array
                return r2
            L639:
                java.lang.String r0 = "MP"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L643
                goto Ld5e
            L643:
                int[] r2 = new int[r2]
                r2 = {x1512: FILL_ARRAY_DATA , data: [1, 2, 2, 2, 2, 2} // fill-array
                return r2
            L649:
                java.lang.String r0 = "MO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L653
                goto Ld5e
            L653:
                int[] r2 = new int[r2]
                r2 = {x1522: FILL_ARRAY_DATA , data: [0, 2, 4, 4, 3, 1} // fill-array
                return r2
            L659:
                java.lang.String r0 = "MN"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L663
                goto Ld5e
            L663:
                int[] r2 = new int[r2]
                r2 = {x1532: FILL_ARRAY_DATA , data: [2, 0, 2, 2, 2, 2} // fill-array
                return r2
            L669:
                java.lang.String r0 = "MM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L749
                goto Ld5e
            L673:
                java.lang.String r0 = "ML"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lbf3
                goto Ld5e
            L67d:
                java.lang.String r0 = "MK"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L687
                goto Ld5e
            L687:
                int[] r2 = new int[r2]
                r2 = {x1542: FILL_ARRAY_DATA , data: [1, 0, 0, 1, 3, 2} // fill-array
                return r2
            L68d:
                java.lang.String r0 = "MH"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L697
                goto Ld5e
            L697:
                int[] r2 = new int[r2]
                r2 = {x1552: FILL_ARRAY_DATA , data: [4, 2, 2, 4, 2, 2} // fill-array
                return r2
            L69d:
                java.lang.String r0 = "MG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lac1
                goto Ld5e
            L6a7:
                java.lang.String r0 = "MF"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L6b1
                goto Ld5e
            L6b1:
                int[] r2 = new int[r2]
                r2 = {x1562: FILL_ARRAY_DATA , data: [1, 2, 2, 3, 2, 2} // fill-array
                return r2
            L6b7:
                java.lang.String r0 = "ME"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L6c1
                goto Ld5e
            L6c1:
                int[] r2 = new int[r2]
                r2 = {x1572: FILL_ARRAY_DATA , data: [2, 0, 0, 1, 3, 2} // fill-array
                return r2
            L6c7:
                java.lang.String r0 = "MD"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L6d1
                goto Ld5e
            L6d1:
                int[] r2 = new int[r2]
                r2 = {x1582: FILL_ARRAY_DATA , data: [1, 0, 0, 0, 2, 2} // fill-array
                return r2
            L6d7:
                java.lang.String r0 = "MC"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L9a1
                goto Ld5e
            L6e1:
                java.lang.String r0 = "MA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L6eb
                goto Ld5e
            L6eb:
                int[] r2 = new int[r2]
                r2 = {x1592: FILL_ARRAY_DATA , data: [3, 3, 1, 1, 2, 2} // fill-array
                return r2
            L6f1:
                java.lang.String r0 = "LY"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc93
                goto Ld5e
            L6fb:
                java.lang.String r0 = "LV"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lad1
                goto Ld5e
            L705:
                java.lang.String r0 = "LU"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L70f
                goto Ld5e
            L70f:
                int[] r2 = new int[r2]
                r2 = {x15a2: FILL_ARRAY_DATA , data: [4, 0, 3, 2, 1, 3} // fill-array
                return r2
            L715:
                java.lang.String r0 = "LT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L71f
                goto Ld5e
            L71f:
                int[] r2 = new int[r2]
                r2 = {x15b2: FILL_ARRAY_DATA , data: [0, 1, 0, 1, 0, 2} // fill-array
                return r2
            L725:
                java.lang.String r0 = "LS"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L72f
                goto Ld5e
            L72f:
                int[] r2 = new int[r2]
                r2 = {x15c2: FILL_ARRAY_DATA , data: [4, 3, 3, 3, 2, 2} // fill-array
                return r2
            L735:
                java.lang.String r0 = "LR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb01
                goto Ld5e
            L73f:
                java.lang.String r0 = "LK"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L749
                goto Ld5e
            L749:
                int[] r2 = new int[r2]
                r2 = {x15d2: FILL_ARRAY_DATA , data: [3, 2, 3, 3, 4, 2} // fill-array
                return r2
            L74f:
                java.lang.String r0 = "LI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld32
                goto Ld5e
            L759:
                java.lang.String r0 = "LC"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L763
                goto Ld5e
            L763:
                int[] r2 = new int[r2]
                r2 = {x15e2: FILL_ARRAY_DATA , data: [2, 2, 1, 1, 2, 2} // fill-array
                return r2
            L769:
                java.lang.String r0 = "LB"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L773
                goto Ld5e
            L773:
                int[] r2 = new int[r2]
                r2 = {x15f2: FILL_ARRAY_DATA , data: [3, 1, 1, 2, 2, 2} // fill-array
                return r2
            L779:
                java.lang.String r0 = "LA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L783
                goto Ld5e
            L783:
                int[] r2 = new int[r2]
                r2 = {x1602: FILL_ARRAY_DATA , data: [1, 2, 1, 3, 2, 2} // fill-array
                return r2
            L789:
                java.lang.String r0 = "KZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L793
                goto Ld5e
            L793:
                int[] r2 = new int[r2]
                r2 = {x1612: FILL_ARRAY_DATA , data: [2, 1, 2, 2, 3, 2} // fill-array
                return r2
            L799:
                java.lang.String r0 = "KY"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            L7a3:
                java.lang.String r0 = "KW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L8f7
                goto Ld5e
            L7ad:
                java.lang.String r0 = "KR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L7b7
                goto Ld5e
            L7b7:
                int[] r2 = new int[r2]
                r2 = {x1622: FILL_ARRAY_DATA , data: [0, 2, 2, 4, 4, 4} // fill-array
                return r2
            L7bd:
                java.lang.String r0 = "KN"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            L7c7:
                java.lang.String r0 = "KM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L7d1
                goto Ld5e
            L7d1:
                int[] r2 = new int[r2]
                r2 = {x1632: FILL_ARRAY_DATA , data: [4, 3, 3, 2, 2, 2} // fill-array
                return r2
            L7d7:
                java.lang.String r0 = "KI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb89
                goto Ld5e
            L7e1:
                java.lang.String r0 = "KH"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L7eb
                goto Ld5e
            L7eb:
                int[] r2 = new int[r2]
                r2 = {x1642: FILL_ARRAY_DATA , data: [1, 0, 4, 2, 2, 2} // fill-array
                return r2
            L7f1:
                java.lang.String r0 = "KG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L7fb
                goto Ld5e
            L7fb:
                int[] r2 = new int[r2]
                r2 = {x1652: FILL_ARRAY_DATA , data: [2, 1, 1, 2, 2, 2} // fill-array
                return r2
            L801:
                java.lang.String r0 = "KE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L80b
                goto Ld5e
            L80b:
                int[] r2 = new int[r2]
                r2 = {x1662: FILL_ARRAY_DATA , data: [3, 2, 1, 1, 1, 2} // fill-array
                return r2
            L811:
                java.lang.String r0 = "JP"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L81b
                goto Ld5e
            L81b:
                int[] r2 = new int[r2]
                r2 = {x1672: FILL_ARRAY_DATA , data: [0, 3, 2, 3, 4, 2} // fill-array
                return r2
            L821:
                java.lang.String r0 = "JO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld23
                goto Ld5e
            L82b:
                java.lang.String r0 = "JM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L835
                goto Ld5e
            L835:
                int[] r2 = new int[r2]
                r2 = {x1682: FILL_ARRAY_DATA , data: [2, 4, 3, 1, 2, 2} // fill-array
                return r2
            L83b:
                java.lang.String r0 = "JE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L9b1
                goto Ld5e
            L845:
                java.lang.String r0 = "IT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L84f
                goto Ld5e
            L84f:
                int[] r2 = new int[r2]
                r2 = {x1692: FILL_ARRAY_DATA , data: [0, 1, 1, 2, 1, 2} // fill-array
                return r2
            L855:
                java.lang.String r0 = "IS"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lad1
                goto Ld5e
            L85f:
                java.lang.String r0 = "IR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L869
                goto Ld5e
            L869:
                int[] r2 = new int[r2]
                r2 = {x16a2: FILL_ARRAY_DATA , data: [4, 2, 3, 3, 4, 3} // fill-array
                return r2
            L86f:
                java.lang.String r0 = "IQ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L879
                goto Ld5e
            L879:
                int[] r2 = new int[r2]
                r2 = {x16b2: FILL_ARRAY_DATA , data: [3, 2, 3, 2, 2, 2} // fill-array
                return r2
            L87f:
                java.lang.String r0 = "IO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L889
                goto Ld5e
            L889:
                int[] r2 = new int[r2]
                r2 = {x16c2: FILL_ARRAY_DATA , data: [3, 2, 2, 0, 2, 2} // fill-array
                return r2
            L88f:
                java.lang.String r0 = "IN"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L899
                goto Ld5e
            L899:
                int[] r2 = new int[r2]
                r2 = {x16d2: FILL_ARRAY_DATA , data: [1, 1, 3, 2, 2, 3} // fill-array
                return r2
            L89f:
                java.lang.String r0 = "IM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L9b1
                goto Ld5e
            L8a9:
                java.lang.String r0 = "IL"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L8b3
                goto Ld5e
            L8b3:
                int[] r2 = new int[r2]
                r2 = {x16e2: FILL_ARRAY_DATA , data: [1, 2, 2, 3, 4, 2} // fill-array
                return r2
            L8b9:
                java.lang.String r0 = "IE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L8c3
                goto Ld5e
            L8c3:
                int[] r2 = new int[r2]
                r2 = {x16f2: FILL_ARRAY_DATA , data: [1, 1, 1, 1, 1, 2} // fill-array
                return r2
            L8c9:
                java.lang.String r0 = "ID"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L8d3
                goto Ld5e
            L8d3:
                int[] r2 = new int[r2]
                r2 = {x1702: FILL_ARRAY_DATA , data: [3, 1, 3, 3, 2, 4} // fill-array
                return r2
            L8d9:
                java.lang.String r0 = "HU"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lad1
                goto Ld5e
            L8e3:
                java.lang.String r0 = "HT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc33
                goto Ld5e
            L8ed:
                java.lang.String r0 = "HR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L8f7
                goto Ld5e
            L8f7:
                int[] r2 = new int[r2]
                r2 = {x1712: FILL_ARRAY_DATA , data: [1, 0, 0, 0, 0, 2} // fill-array
                return r2
            L8fd:
                java.lang.String r0 = "HK"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L907
                goto Ld5e
            L907:
                int[] r2 = new int[r2]
                r2 = {x1722: FILL_ARRAY_DATA , data: [0, 1, 0, 1, 1, 0} // fill-array
                return r2
            L90d:
                java.lang.String r0 = "GY"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L917
                goto Ld5e
            L917:
                int[] r2 = new int[r2]
                r2 = {x1732: FILL_ARRAY_DATA , data: [3, 1, 1, 3, 2, 2} // fill-array
                return r2
            L91d:
                java.lang.String r0 = "GW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L927
                goto Ld5e
            L927:
                int[] r2 = new int[r2]
                r2 = {x1742: FILL_ARRAY_DATA , data: [4, 4, 1, 2, 2, 2} // fill-array
                return r2
            L92d:
                java.lang.String r0 = "GU"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L937
                goto Ld5e
            L937:
                int[] r2 = new int[r2]
                r2 = {x1752: FILL_ARRAY_DATA , data: [2, 2, 4, 3, 3, 2} // fill-array
                return r2
            L93d:
                java.lang.String r0 = "GT"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L947
                goto Ld5e
            L947:
                int[] r2 = new int[r2]
                r2 = {x1762: FILL_ARRAY_DATA , data: [2, 1, 2, 1, 2, 2} // fill-array
                return r2
            L94d:
                java.lang.String r0 = "GR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L957
                goto Ld5e
            L957:
                int[] r2 = new int[r2]
                r2 = {x1772: FILL_ARRAY_DATA , data: [1, 0, 0, 0, 1, 2} // fill-array
                return r2
            L95d:
                java.lang.String r0 = "GQ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc33
                goto Ld5e
            L967:
                java.lang.String r0 = "GP"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L971
                goto Ld5e
            L971:
                int[] r2 = new int[r2]
                r2 = {x1782: FILL_ARRAY_DATA , data: [2, 1, 1, 3, 2, 2} // fill-array
                return r2
            L977:
                java.lang.String r0 = "GN"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L981
                goto Ld5e
            L981:
                int[] r2 = new int[r2]
                r2 = {x1792: FILL_ARRAY_DATA , data: [3, 4, 4, 2, 2, 2} // fill-array
                return r2
            L987:
                java.lang.String r0 = "GM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L991
                goto Ld5e
            L991:
                int[] r2 = new int[r2]
                r2 = {x17a2: FILL_ARRAY_DATA , data: [4, 3, 2, 4, 2, 2} // fill-array
                return r2
            L997:
                java.lang.String r0 = "GL"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L9a1
                goto Ld5e
            L9a1:
                int[] r2 = new int[r2]
                r2 = {x17b2: FILL_ARRAY_DATA , data: [1, 2, 2, 0, 2, 2} // fill-array
                return r2
            L9a7:
                java.lang.String r0 = "GI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L9b1
                goto Ld5e
            L9b1:
                int[] r2 = new int[r2]
                r2 = {x17c2: FILL_ARRAY_DATA , data: [0, 2, 0, 1, 2, 2} // fill-array
                return r2
            L9b7:
                java.lang.String r0 = "GH"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L9c1
                goto Ld5e
            L9c1:
                int[] r2 = new int[r2]
                r2 = {x17d2: FILL_ARRAY_DATA , data: [3, 3, 3, 2, 2, 2} // fill-array
                return r2
            L9c7:
                java.lang.String r0 = "GG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L9d1
                goto Ld5e
            L9d1:
                int[] r2 = new int[r2]
                r2 = {x17e2: FILL_ARRAY_DATA , data: [0, 2, 1, 1, 2, 2} // fill-array
                return r2
            L9d7:
                java.lang.String r0 = "GF"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L9e1
                goto Ld5e
            L9e1:
                int[] r2 = new int[r2]
                r2 = {x17f2: FILL_ARRAY_DATA , data: [3, 2, 3, 3, 2, 2} // fill-array
                return r2
            L9e7:
                java.lang.String r0 = "GE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto L9f1
                goto Ld5e
            L9f1:
                int[] r2 = new int[r2]
                r2 = {x1802: FILL_ARRAY_DATA , data: [1, 1, 0, 2, 2, 2} // fill-array
                return r2
            L9f7:
                java.lang.String r0 = "GD"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La01
                goto Ld5e
            La01:
                int[] r2 = new int[r2]
                r2 = {x1812: FILL_ARRAY_DATA , data: [2, 2, 0, 0, 2, 2} // fill-array
                return r2
            La07:
                java.lang.String r0 = "GB"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La11
                goto Ld5e
            La11:
                int[] r2 = new int[r2]
                r2 = {x1822: FILL_ARRAY_DATA , data: [1, 1, 3, 2, 2, 2} // fill-array
                return r2
            La17:
                java.lang.String r0 = "GA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La21
                goto Ld5e
            La21:
                int[] r2 = new int[r2]
                r2 = {x1832: FILL_ARRAY_DATA , data: [3, 4, 0, 0, 2, 2} // fill-array
                return r2
            La27:
                java.lang.String r0 = "FR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La31
                goto Ld5e
            La31:
                int[] r2 = new int[r2]
                r2 = {x1842: FILL_ARRAY_DATA , data: [1, 1, 1, 1, 0, 2} // fill-array
                return r2
            La37:
                java.lang.String r0 = "FO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La41
                goto Ld5e
            La41:
                int[] r2 = new int[r2]
                r2 = {x1852: FILL_ARRAY_DATA , data: [0, 2, 2, 0, 2, 2} // fill-array
                return r2
            La47:
                java.lang.String r0 = "FM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La51
                goto Ld5e
            La51:
                int[] r2 = new int[r2]
                r2 = {x1862: FILL_ARRAY_DATA , data: [4, 2, 4, 0, 2, 2} // fill-array
                return r2
            La57:
                java.lang.String r0 = "FK"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La61
                goto Ld5e
            La61:
                int[] r2 = new int[r2]
                r2 = {x1872: FILL_ARRAY_DATA , data: [3, 2, 2, 2, 2, 2} // fill-array
                return r2
            La67:
                java.lang.String r0 = "FJ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La71
                goto Ld5e
            La71:
                int[] r2 = new int[r2]
                r2 = {x1882: FILL_ARRAY_DATA , data: [3, 2, 2, 3, 2, 2} // fill-array
                return r2
            La77:
                java.lang.String r0 = "FI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La81
                goto Ld5e
            La81:
                int[] r2 = new int[r2]
                r2 = {x1892: FILL_ARRAY_DATA , data: [0, 0, 0, 1, 0, 2} // fill-array
                return r2
            La87:
                java.lang.String r0 = "ET"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto La91
                goto Ld5e
            La91:
                int[] r2 = new int[r2]
                r2 = {x18a2: FILL_ARRAY_DATA , data: [4, 3, 4, 4, 4, 2} // fill-array
                return r2
            La97:
                java.lang.String r0 = "ES"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Laa1
                goto Ld5e
            Laa1:
                int[] r2 = new int[r2]
                r2 = {x18b2: FILL_ARRAY_DATA , data: [0, 0, 0, 0, 1, 0} // fill-array
                return r2
            Laa7:
                java.lang.String r0 = "ER"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lab1
                goto Ld5e
            Lab1:
                int[] r2 = new int[r2]
                r2 = {x18c2: FILL_ARRAY_DATA , data: [4, 2, 2, 2, 2, 2} // fill-array
                return r2
            Lab7:
                java.lang.String r0 = "EG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lac1
                goto Ld5e
            Lac1:
                int[] r2 = new int[r2]
                r2 = {x18d2: FILL_ARRAY_DATA , data: [3, 4, 3, 3, 2, 2} // fill-array
                return r2
            Lac7:
                java.lang.String r0 = "EE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lad1
                goto Ld5e
            Lad1:
                int[] r2 = new int[r2]
                r2 = {x18e2: FILL_ARRAY_DATA , data: [0, 0, 0, 0, 0, 2} // fill-array
                return r2
            Lad7:
                java.lang.String r0 = "EC"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lae1
                goto Ld5e
            Lae1:
                int[] r2 = new int[r2]
                r2 = {x18f2: FILL_ARRAY_DATA , data: [1, 3, 2, 1, 2, 2} // fill-array
                return r2
            Lae7:
                java.lang.String r0 = "DZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Laf1
                goto Ld5e
            Laf1:
                int[] r2 = new int[r2]
                r2 = {x1902: FILL_ARRAY_DATA , data: [3, 3, 4, 4, 2, 2} // fill-array
                return r2
            Laf7:
                java.lang.String r0 = "DO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb01
                goto Ld5e
            Lb01:
                int[] r2 = new int[r2]
                r2 = {x1912: FILL_ARRAY_DATA , data: [3, 4, 4, 4, 2, 2} // fill-array
                return r2
            Lb07:
                java.lang.String r0 = "DM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            Lb11:
                java.lang.String r0 = "DK"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb1b
                goto Ld5e
            Lb1b:
                int[] r2 = new int[r2]
                r2 = {x1922: FILL_ARRAY_DATA , data: [0, 0, 2, 0, 0, 2} // fill-array
                return r2
            Lb21:
                java.lang.String r0 = "DJ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc93
                goto Ld5e
            Lb2b:
                java.lang.String r0 = "DE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb35
                goto Ld5e
            Lb35:
                int[] r2 = new int[r2]
                r2 = {x1932: FILL_ARRAY_DATA , data: [0, 1, 4, 2, 2, 1} // fill-array
                return r2
            Lb3b:
                java.lang.String r0 = "CZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb45
                goto Ld5e
            Lb45:
                int[] r2 = new int[r2]
                r2 = {x1942: FILL_ARRAY_DATA , data: [0, 0, 2, 0, 1, 2} // fill-array
                return r2
            Lb4b:
                java.lang.String r0 = "CY"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb55
                goto Ld5e
            Lb55:
                int[] r2 = new int[r2]
                r2 = {x1952: FILL_ARRAY_DATA , data: [1, 0, 1, 0, 0, 2} // fill-array
                return r2
            Lb5b:
                java.lang.String r0 = "CX"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld32
                goto Ld5e
            Lb65:
                java.lang.String r0 = "CW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            Lb6f:
                java.lang.String r0 = "CV"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb79
                goto Ld5e
            Lb79:
                int[] r2 = new int[r2]
                r2 = {x1962: FILL_ARRAY_DATA , data: [2, 3, 0, 1, 2, 2} // fill-array
                return r2
            Lb7f:
                java.lang.String r0 = "CU"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb89
                goto Ld5e
            Lb89:
                int[] r2 = new int[r2]
                r2 = {x1972: FILL_ARRAY_DATA , data: [4, 2, 4, 4, 2, 2} // fill-array
                return r2
            Lb8f:
                java.lang.String r0 = "CR"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lb99
                goto Ld5e
            Lb99:
                int[] r2 = new int[r2]
                r2 = {x1982: FILL_ARRAY_DATA , data: [2, 4, 4, 4, 2, 2} // fill-array
                return r2
            Lb9f:
                java.lang.String r0 = "CO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lba9
                goto Ld5e
            Lba9:
                int[] r2 = new int[r2]
                r2 = {x1992: FILL_ARRAY_DATA , data: [2, 3, 3, 2, 2, 2} // fill-array
                return r2
            Lbaf:
                java.lang.String r0 = "CN"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lbb9
                goto Ld5e
            Lbb9:
                int[] r2 = new int[r2]
                r2 = {x19a2: FILL_ARRAY_DATA , data: [2, 0, 1, 1, 3, 1} // fill-array
                return r2
            Lbbf:
                java.lang.String r0 = "CM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lbc9
                goto Ld5e
            Lbc9:
                int[] r2 = new int[r2]
                r2 = {x19b2: FILL_ARRAY_DATA , data: [4, 3, 3, 4, 2, 2} // fill-array
                return r2
            Lbcf:
                java.lang.String r0 = "CL"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lbd9
                goto Ld5e
            Lbd9:
                int[] r2 = new int[r2]
                r2 = {x19c2: FILL_ARRAY_DATA , data: [0, 1, 2, 2, 2, 2} // fill-array
                return r2
            Lbdf:
                java.lang.String r0 = "CK"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lcf6
                goto Ld5e
            Lbe9:
                java.lang.String r0 = "CD"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lbf3
                goto Ld5e
            Lbf3:
                int[] r2 = new int[r2]
                r2 = {x19d2: FILL_ARRAY_DATA , data: [3, 3, 2, 2, 2, 2} // fill-array
                return r2
            Lbf9:
                java.lang.String r0 = "CA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc03
                goto Ld5e
            Lc03:
                int[] r2 = new int[r2]
                r2 = {x19e2: FILL_ARRAY_DATA , data: [0, 2, 1, 2, 3, 3} // fill-array
                return r2
            Lc09:
                java.lang.String r0 = "BW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc13
                goto Ld5e
            Lc13:
                int[] r2 = new int[r2]
                r2 = {x19f2: FILL_ARRAY_DATA , data: [3, 2, 1, 0, 2, 2} // fill-array
                return r2
            Lc19:
                java.lang.String r0 = "BJ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc23
                goto Ld5e
            Lc23:
                int[] r2 = new int[r2]
                r2 = {x1a02: FILL_ARRAY_DATA , data: [4, 4, 2, 3, 2, 2} // fill-array
                return r2
            Lc29:
                java.lang.String r0 = "BI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc33
                goto Ld5e
            Lc33:
                int[] r2 = new int[r2]
                r2 = {x1a12: FILL_ARRAY_DATA , data: [4, 4, 4, 4, 2, 2} // fill-array
                return r2
            Lc39:
                java.lang.String r0 = "BH"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc43
                goto Ld5e
            Lc43:
                int[] r2 = new int[r2]
                r2 = {x1a22: FILL_ARRAY_DATA , data: [1, 3, 1, 3, 4, 2} // fill-array
                return r2
            Lc49:
                java.lang.String r0 = "BG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc53
                goto Ld5e
            Lc53:
                int[] r2 = new int[r2]
                r2 = {x1a32: FILL_ARRAY_DATA , data: [0, 0, 0, 0, 1, 2} // fill-array
                return r2
            Lc59:
                java.lang.String r0 = "BF"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc63
                goto Ld5e
            Lc63:
                int[] r2 = new int[r2]
                r2 = {x1a42: FILL_ARRAY_DATA , data: [4, 3, 4, 4, 2, 2} // fill-array
                return r2
            Lc69:
                java.lang.String r0 = "BE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc73
                goto Ld5e
            Lc73:
                int[] r2 = new int[r2]
                r2 = {x1a52: FILL_ARRAY_DATA , data: [0, 0, 1, 0, 1, 2} // fill-array
                return r2
            Lc79:
                java.lang.String r0 = "BD"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc83
                goto Ld5e
            Lc83:
                int[] r2 = new int[r2]
                r2 = {x1a62: FILL_ARRAY_DATA , data: [2, 1, 3, 2, 4, 2} // fill-array
                return r2
            Lc89:
                java.lang.String r0 = "AZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lc93
                goto Ld5e
            Lc93:
                int[] r2 = new int[r2]
                r2 = {x1a72: FILL_ARRAY_DATA , data: [4, 2, 3, 3, 2, 2} // fill-array
                return r2
            Lc99:
                java.lang.String r0 = "AO"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lca3
                goto Ld5e
            Lca3:
                int[] r2 = new int[r2]
                r2 = {x1a82: FILL_ARRAY_DATA , data: [3, 4, 4, 3, 2, 2} // fill-array
                return r2
            Lca9:
                java.lang.String r0 = "AI"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            Lcb3:
                java.lang.String r0 = "AG"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lcbd
                goto Ld5e
            Lcbd:
                int[] r2 = new int[r2]
                r2 = {x1a92: FILL_ARRAY_DATA , data: [2, 4, 3, 4, 2, 2} // fill-array
                return r2
            Lcc3:
                java.lang.String r0 = "AF"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lccd
                goto Ld5e
            Lccd:
                int[] r2 = new int[r2]
                r2 = {x1aa2: FILL_ARRAY_DATA , data: [4, 4, 3, 4, 2, 2} // fill-array
                return r2
            Lcd3:
                java.lang.String r0 = "AE"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lcdd
                goto Ld5e
            Lcdd:
                int[] r2 = new int[r2]
                r2 = {x1ab2: FILL_ARRAY_DATA , data: [1, 4, 2, 3, 4, 1} // fill-array
                return r2
            Lce3:
                java.lang.String r0 = "AD"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            Lced:
                java.lang.String r0 = "BZ"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Lcf6
                goto Ld5e
            Lcf6:
                int[] r2 = new int[r2]
                r2 = {x1ac2: FILL_ARRAY_DATA , data: [2, 2, 2, 1, 2, 2} // fill-array
                return r2
            Lcfc:
                java.lang.String r0 = "BY"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld05
                goto Ld5e
            Ld05:
                int[] r2 = new int[r2]
                r2 = {x1ad2: FILL_ARRAY_DATA , data: [1, 2, 3, 3, 2, 2} // fill-array
                return r2
            Ld0b:
                java.lang.String r0 = "BB"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld14
                goto Ld5e
            Ld14:
                int[] r2 = new int[r2]
                r2 = {x1ae2: FILL_ARRAY_DATA , data: [1, 2, 0, 0, 2, 2} // fill-array
                return r2
            Ld1a:
                java.lang.String r0 = "BA"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld23
                goto Ld5e
            Ld23:
                int[] r2 = new int[r2]
                r2 = {x1af2: FILL_ARRAY_DATA , data: [1, 1, 1, 1, 2, 2} // fill-array
                return r2
            Ld29:
                java.lang.String r0 = "AX"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld32
                goto Ld5e
            Ld32:
                int[] r2 = new int[r2]
                r2 = {x1b02: FILL_ARRAY_DATA , data: [0, 2, 2, 2, 2, 2} // fill-array
                return r2
            Ld38:
                java.lang.String r0 = "AW"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld41
                goto Ld5e
            Ld41:
                int[] r2 = new int[r2]
                r2 = {x1b12: FILL_ARRAY_DATA , data: [2, 2, 3, 4, 2, 2} // fill-array
                return r2
            Ld47:
                java.lang.String r0 = "AM"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld50
                goto Ld5e
            Ld50:
                int[] r2 = new int[r2]
                r2 = {x1b22: FILL_ARRAY_DATA , data: [2, 3, 2, 3, 2, 2} // fill-array
                return r2
            Ld56:
                java.lang.String r0 = "AL"
                boolean r3 = r3.equals(r0)
                if (r3 != 0) goto Ld64
            Ld5e:
                int[] r2 = new int[r2]
                r2 = {x1b32: FILL_ARRAY_DATA , data: [2, 2, 2, 2, 2, 2} // fill-array
                return r2
            Ld64:
                int[] r2 = new int[r2]
                r2 = {x1b42: FILL_ARRAY_DATA , data: [1, 1, 1, 2, 2, 2} // fill-array
                return r2
        }

        public final long[] getDEFAULT_INITIAL_BITRATE_ESTIMATES_2G() {
                r0 = this;
                long[] r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_2G$cp()
                return r0
        }

        public final long[] getDEFAULT_INITIAL_BITRATE_ESTIMATES_3G() {
                r0 = this;
                long[] r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_3G$cp()
                return r0
        }

        public final long[] getDEFAULT_INITIAL_BITRATE_ESTIMATES_4G() {
                r0 = this;
                long[] r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_4G$cp()
                return r0
        }

        public final long[] getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI() {
                r0 = this;
                long[] r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI$cp()
                return r0
        }

        public final synchronized com.apple.android.music.playback.player.MovingAverageBandwidthMeter getSingletonInstance() {
                r1 = this;
                monitor-enter(r1)
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.access$getSingletonInstance$cp()     // Catch: java.lang.Throwable -> L14
                if (r0 != 0) goto L16
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Builder r0 = new com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Builder     // Catch: java.lang.Throwable -> L14
                r0.<init>()     // Catch: java.lang.Throwable -> L14
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter r0 = r0.build()     // Catch: java.lang.Throwable -> L14
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter.access$setSingletonInstance$cp(r0)     // Catch: java.lang.Throwable -> L14
                goto L16
            L14:
                r0 = move-exception
                goto L1c
            L16:
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.access$getSingletonInstance$cp()     // Catch: java.lang.Throwable -> L14
                monitor-exit(r1)
                return r0
            L1c:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tJ\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "mainHandler", "Landroid/os/Handler;", "bandwidthMeters", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;", "Lkotlin/collections/ArrayList;", "register", "", "bandwidthMeter", "onReceive", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "updateBandwidthMeter", "removeClearedReferences", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ConnectivityActionReceiver extends android.content.BroadcastReceiver {
        public static final com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver.Companion Companion = null;
        private static com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver staticInstance;
        private final java.util.ArrayList<java.lang.ref.WeakReference<com.apple.android.music.playback.player.MovingAverageBandwidthMeter>> bandwidthMeters;
        private final android.os.Handler mainHandler;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion;", "", "<init>", "()V", "staticInstance", "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;", "getInstance", "context", "Landroid/content/Context;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final synchronized com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver getInstance(android.content.Context r3) {
                    r2 = this;
                    monitor-enter(r2)
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L27
                    com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver.access$getStaticInstance$cp()     // Catch: java.lang.Throwable -> L27
                    if (r0 != 0) goto L29
                    com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver r0 = new com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver     // Catch: java.lang.Throwable -> L27
                    r1 = 0
                    r0.<init>(r1)     // Catch: java.lang.Throwable -> L27
                    com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver.access$setStaticInstance$cp(r0)     // Catch: java.lang.Throwable -> L27
                    android.content.IntentFilter r0 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L27
                    r0.<init>()     // Catch: java.lang.Throwable -> L27
                    java.lang.String r1 = "android.net.conn.CONNECTIVITY_CHANGE"
                    r0.addAction(r1)     // Catch: java.lang.Throwable -> L27
                    com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver r1 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver.access$getStaticInstance$cp()     // Catch: java.lang.Throwable -> L27
                    r3.registerReceiver(r1, r0)     // Catch: java.lang.Throwable -> L27
                    goto L29
                L27:
                    r3 = move-exception
                    goto L2f
                L29:
                    com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver r3 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver.access$getStaticInstance$cp()     // Catch: java.lang.Throwable -> L27
                    monitor-exit(r2)
                    return r3
                L2f:
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
                    throw r3
            }
        }

        static {
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion r0 = new com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver.Companion = r0
                return
        }

        private ConnectivityActionReceiver() {
                r2 = this;
                r2.<init>()
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                r0.<init>(r1)
                r2.mainHandler = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.bandwidthMeters = r0
                return
        }

        public /* synthetic */ ConnectivityActionReceiver(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void a(com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver r0, com.apple.android.music.playback.player.MovingAverageBandwidthMeter r1) {
                register$lambda$0(r0, r1)
                return
        }

        public static final /* synthetic */ com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver access$getStaticInstance$cp() {
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver.staticInstance
                return r0
        }

        public static final /* synthetic */ void access$setStaticInstance$cp(com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver r0) {
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver.staticInstance = r0
                return
        }

        private static final void register$lambda$0(com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver r0, com.apple.android.music.playback.player.MovingAverageBandwidthMeter r1) {
                r0.updateBandwidthMeter(r1)
                return
        }

        private final void removeClearedReferences() {
                r4 = this;
                java.util.ArrayList<java.lang.ref.WeakReference<com.apple.android.music.playback.player.MovingAverageBandwidthMeter>> r0 = r4.bandwidthMeters
                int r0 = r0.size()
                int r0 = r0 + (-1)
                if (r0 < 0) goto L2b
            La:
                int r1 = r0 + (-1)
                java.util.ArrayList<java.lang.ref.WeakReference<com.apple.android.music.playback.player.MovingAverageBandwidthMeter>> r2 = r4.bandwidthMeters
                java.lang.Object r2 = r2.get(r0)
                java.lang.String r3 = "get(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
                java.lang.Object r2 = r2.get()
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter r2 = (com.apple.android.music.playback.player.MovingAverageBandwidthMeter) r2
                if (r2 != 0) goto L26
                java.util.ArrayList<java.lang.ref.WeakReference<com.apple.android.music.playback.player.MovingAverageBandwidthMeter>> r2 = r4.bandwidthMeters
                r2.remove(r0)
            L26:
                if (r1 >= 0) goto L29
                goto L2b
            L29:
                r0 = r1
                goto La
            L2b:
                return
        }

        private final void updateBandwidthMeter(com.apple.android.music.playback.player.MovingAverageBandwidthMeter r1) {
                r0 = this;
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter.access$onConnectivityAction(r1)
                return
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(android.content.Context r3, android.content.Intent r4) {
                r2 = this;
                monitor-enter(r2)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L38
                java.lang.String r3 = "intent"
                kotlin.jvm.internal.l.g(r4, r3)     // Catch: java.lang.Throwable -> L38
                boolean r3 = r2.isInitialStickyBroadcast()     // Catch: java.lang.Throwable -> L38
                if (r3 == 0) goto L13
                monitor-exit(r2)
                return
            L13:
                r2.removeClearedReferences()     // Catch: java.lang.Throwable -> L38
                java.util.ArrayList<java.lang.ref.WeakReference<com.apple.android.music.playback.player.MovingAverageBandwidthMeter>> r3 = r2.bandwidthMeters     // Catch: java.lang.Throwable -> L38
                int r3 = r3.size()     // Catch: java.lang.Throwable -> L38
                r4 = 0
            L1d:
                if (r4 >= r3) goto L3d
                java.util.ArrayList<java.lang.ref.WeakReference<com.apple.android.music.playback.player.MovingAverageBandwidthMeter>> r0 = r2.bandwidthMeters     // Catch: java.lang.Throwable -> L38
                java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L38
                java.lang.String r1 = "get(...)"
                kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> L38
                java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L38
                java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L38
                com.apple.android.music.playback.player.MovingAverageBandwidthMeter r0 = (com.apple.android.music.playback.player.MovingAverageBandwidthMeter) r0     // Catch: java.lang.Throwable -> L38
                if (r0 == 0) goto L3a
                r2.updateBandwidthMeter(r0)     // Catch: java.lang.Throwable -> L38
                goto L3a
            L38:
                r3 = move-exception
                goto L3f
            L3a:
                int r4 = r4 + 1
                goto L1d
            L3d:
                monitor-exit(r2)
                return
            L3f:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L38
                throw r3
        }

        public final synchronized void register(com.apple.android.music.playback.player.MovingAverageBandwidthMeter r3) {
                r2 = this;
                monitor-enter(r2)
                java.lang.String r0 = "bandwidthMeter"
                kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L1f
                r2.removeClearedReferences()     // Catch: java.lang.Throwable -> L1f
                java.util.ArrayList<java.lang.ref.WeakReference<com.apple.android.music.playback.player.MovingAverageBandwidthMeter>> r0 = r2.bandwidthMeters     // Catch: java.lang.Throwable -> L1f
                java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L1f
                r1.<init>(r3)     // Catch: java.lang.Throwable -> L1f
                r0.add(r1)     // Catch: java.lang.Throwable -> L1f
                android.os.Handler r0 = r2.mainHandler     // Catch: java.lang.Throwable -> L1f
                com.apple.android.music.playback.player.c r1 = new com.apple.android.music.playback.player.c     // Catch: java.lang.Throwable -> L1f
                r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L1f
                r0.post(r1)     // Catch: java.lang.Throwable -> L1f
                monitor-exit(r2)
                return
            L1f:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
                throw r3
        }
    }

    static {
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Companion r0 = new com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Companion = r0
            java.lang.String r0 = "MovingAverageBandwidthMeter"
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter.TAG = r0
            r0 = 5
            long[] r1 = new long[r0]
            r1 = {x002a: FILL_ARRAY_DATA , data: [4300000, 3200000, 2400000, 1700000, 860000} // fill-array
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = r1
            long[] r1 = new long[r0]
            r1 = {x0042: FILL_ARRAY_DATA , data: [1500000, 980000, 750000, 520000, 290000} // fill-array
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = r1
            long[] r1 = new long[r0]
            r1 = {x005a: FILL_ARRAY_DATA , data: [2000000, 1300000, 1000000, 860000, 610000} // fill-array
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = r1
            long[] r0 = new long[r0]
            r0 = {x0072: FILL_ARRAY_DATA , data: [2500000, 1700000, 1200000, 970000, 680000} // fill-array
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = r0
            return
    }

    private MovingAverageBandwidthMeter(java.util.Map<java.lang.Integer, java.lang.Long> r1, int r2, com.google.android.exoplayer2.util.Clock r3, boolean r4) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = p042bi.H.z(r1)
            r0.initialBitrateEstimates = r1
            com.google.android.exoplayer2.util.EventDispatcher r1 = new com.google.android.exoplayer2.util.EventDispatcher
            r1.<init>()
            r0.eventDispatcher = r1
            com.google.android.exoplayer2.util.SlidingPercentile r1 = new com.google.android.exoplayer2.util.SlidingPercentile
            r1.<init>(r2)
            r0.slidingPercentile = r1
            r0.clock = r3
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            int r2 = com.google.android.exoplayer2.util.Util.getNetworkType(r1)
            r0.networkType = r2
            long r2 = r0.getInitialBitrateEstimateForNetworkType(r2)
            r0.bitrateEstimate = r2
            if (r4 == 0) goto L3f
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion r2 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.ConnectivityActionReceiver.Companion
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter$ConnectivityActionReceiver r1 = r2.getInstance(r1)
            kotlin.jvm.internal.l.d(r1)
            r1.register(r0)
        L3f:
            return
    }

    public /* synthetic */ MovingAverageBandwidthMeter(java.util.Map r1, int r2, com.google.android.exoplayer2.util.Clock r3, boolean r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void a(int r0, long r1, long r3, com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r5) {
            maybeNotifyBandwidthSample$lambda$1(r0, r1, r3, r5)
            return
    }

    public static final /* synthetic */ long[] access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_2G$cp() {
            long[] r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G
            return r0
    }

    public static final /* synthetic */ long[] access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_3G$cp() {
            long[] r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G
            return r0
    }

    public static final /* synthetic */ long[] access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_4G$cp() {
            long[] r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G
            return r0
    }

    public static final /* synthetic */ long[] access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI$cp() {
            long[] r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.player.MovingAverageBandwidthMeter access$getSingletonInstance$cp() {
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter r0 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.singletonInstance
            return r0
    }

    public static final /* synthetic */ void access$onConnectivityAction(com.apple.android.music.playback.player.MovingAverageBandwidthMeter r0) {
            r0.onConnectivityAction()
            return
    }

    public static final /* synthetic */ void access$setSingletonInstance$cp(com.apple.android.music.playback.player.MovingAverageBandwidthMeter r0) {
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter.singletonInstance = r0
            return
    }

    private final long getInitialBitrateEstimateForNetworkType(int r2) {
            r1 = this;
            java.util.Map<java.lang.Integer, java.lang.Long> r0 = r1.initialBitrateEstimates
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r0.get(r2)
            java.lang.Long r2 = (java.lang.Long) r2
            if (r2 != 0) goto L1c
            java.util.Map<java.lang.Integer, java.lang.Long> r1 = r1.initialBitrateEstimates
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.get(r2)
            r2 = r1
            java.lang.Long r2 = (java.lang.Long) r2
        L1c:
            if (r2 != 0) goto L25
            r1 = 1000000(0xf4240, double:4.940656E-318)
            java.lang.Long r2 = java.lang.Long.valueOf(r1)
        L25:
            long r1 = r2.longValue()
            return r1
    }

    private static /* synthetic */ void getNetworkType$annotations() {
            return
    }

    private static /* synthetic */ void getNetworkTypeOverride$annotations() {
            return
    }

    private final void maybeNotifyBandwidthSample(int r7, long r8, long r10) {
            r6 = this;
            if (r7 != 0) goto Lf
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 != 0) goto Lf
            long r0 = r6.lastReportedBitrateEstimate
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 != 0) goto Lf
            return
        Lf:
            r6.lastReportedBitrateEstimate = r10
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.upstream.BandwidthMeter$EventListener> r6 = r6.eventDispatcher
            com.apple.android.music.playback.player.b r0 = new com.apple.android.music.playback.player.b
            r1 = r7
            r2 = r8
            r4 = r10
            r0.<init>(r1, r2, r4)
            r6.dispatch(r0)
            return
    }

    private static final void maybeNotifyBandwidthSample$lambda$1(int r3, long r4, long r6, com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r8) {
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r8, r0)
            r1 = r4
            r4 = r3
            r3 = r8
            r7 = r6
            r5 = r1
            r3.onBandwidthSample(r4, r5, r7)
            return
    }

    private final synchronized void onConnectivityAction() {
            r9 = this;
            monitor-enter(r9)
            lb.a r0 = Oc.c.h()     // Catch: java.lang.Throwable -> L14
            Ck.b0 r0 = r0.a()     // Catch: java.lang.Throwable -> L14
            java.lang.Object r0 = r0.f2301a     // Catch: java.lang.Throwable -> L6a
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L6a
            boolean r1 = r9.networkTypeOverrideSet     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L17
            int r0 = r9.networkTypeOverride     // Catch: java.lang.Throwable -> L14
            goto L1b
        L14:
            r0 = move-exception
            r3 = r9
            goto L6d
        L17:
            int r0 = com.google.android.exoplayer2.util.Util.getNetworkType(r0)     // Catch: java.lang.Throwable -> L14
        L1b:
            int r1 = r9.networkType     // Catch: java.lang.Throwable -> L14
            if (r1 != r0) goto L21
            monitor-exit(r9)
            return
        L21:
            r9.networkType = r0     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L67
            r1 = 1
            if (r0 == r1) goto L67
            r1 = 8
            if (r0 == r1) goto L67
            long r0 = r9.getInitialBitrateEstimateForNetworkType(r0)     // Catch: java.lang.Throwable -> L14
            r9.bitrateEstimate = r0     // Catch: java.lang.Throwable -> L14
            com.google.android.exoplayer2.util.Clock r0 = r9.clock     // Catch: java.lang.Throwable -> L14
            long r0 = r0.elapsedRealtime()     // Catch: java.lang.Throwable -> L14
            int r2 = r9.streamCount     // Catch: java.lang.Throwable -> L14
            if (r2 <= 0) goto L43
            long r2 = r9.sampleStartTimeMs     // Catch: java.lang.Throwable -> L14
            long r2 = r0 - r2
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L14
        L41:
            r4 = r2
            goto L45
        L43:
            r2 = 0
            goto L41
        L45:
            long r5 = r9.sampleBytesTransferred     // Catch: java.lang.Throwable -> L14
            long r7 = r9.bitrateEstimate     // Catch: java.lang.Throwable -> L14
            r3 = r9
            r3.maybeNotifyBandwidthSample(r4, r5, r7)     // Catch: java.lang.Throwable -> L65
            r3.sampleStartTimeMs = r0     // Catch: java.lang.Throwable -> L65
            r0 = 0
            r3.sampleBytesTransferred = r0     // Catch: java.lang.Throwable -> L65
            r3.totalBytesTransferred = r0     // Catch: java.lang.Throwable -> L65
            r3.totalElapsedTimeMs = r0     // Catch: java.lang.Throwable -> L65
            com.google.android.exoplayer2.util.SlidingPercentile r9 = r3.slidingPercentile     // Catch: java.lang.Throwable -> L65
            r9.reset()     // Catch: java.lang.Throwable -> L65
            java.lang.String r9 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.TAG     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = "RESET Timestamp"
            com.google.android.exoplayer2.util.Log.i(r9, r0)     // Catch: java.lang.Throwable -> L65
            monitor-exit(r3)
            return
        L65:
            r0 = move-exception
            goto L6d
        L67:
            r3 = r9
            monitor-exit(r3)
            return
        L6a:
            r0 = move-exception
            r3 = r9
            r9 = r0
        L6d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L65
            throw r0
    }

    private final void updateBitrateEstimate(java.lang.String r21) {
            r20 = this;
            r0 = r20
            com.google.android.exoplayer2.util.Clock r1 = r0.clock
            long r6 = r1.elapsedRealtime()
            long r1 = r0.sampleStartTimeMs
            long r1 = r6 - r1
            r8 = 0
            int r3 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r3 > 0) goto L18
            com.google.android.exoplayer2.util.Clock r1 = r0.clock
            long r1 = r1.elapsedRealtime()
        L18:
            r0.totalElapsedTimeMs = r1
            long r3 = r0.sampleBytesTransferred
            r0.totalBytesTransferred = r3
            int r5 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r5 <= 0) goto L140
            r10 = 2000(0x7d0, double:9.88E-321)
            int r5 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r5 >= 0) goto L2f
            r10 = 524288(0x80000, double:2.590327E-318)
            int r5 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r5 < 0) goto L140
        L2f:
            float r5 = (float) r3
            r10 = 1174011904(0x45fa0000, float:8000.0)
            float r5 = r5 * r10
            float r10 = (float) r1
            float r5 = r5 / r10
            com.google.android.exoplayer2.util.SlidingPercentile r10 = r0.slidingPercentile
            double r3 = (double) r3
            double r3 = java.lang.Math.sqrt(r3)
            int r3 = (int) r3
            r10.addSample(r3, r5)
            com.google.android.exoplayer2.util.SlidingPercentile r3 = r0.slidingPercentile
            r4 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3.getPercentile(r4)
            long r3 = (long) r3
            r0.bitrateEstimate = r3
            java.lang.String r3 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.TAG
            java.text.NumberFormat r4 = java.text.NumberFormat.getIntegerInstance()
            long r10 = r0.totalBytesTransferred
            java.lang.String r4 = r4.format(r10)
            java.lang.String r10 = "format(...)"
            kotlin.jvm.internal.l.f(r4, r10)
            r11 = 9
            r12 = 32
            java.lang.String r4 = Gj.A.T(r4, r11, r12)
            java.text.NumberFormat r11 = java.text.NumberFormat.getIntegerInstance()
            long r13 = r0.totalElapsedTimeMs
            java.lang.String r11 = r11.format(r13)
            kotlin.jvm.internal.l.f(r11, r10)
            r13 = 6
            java.lang.String r11 = Gj.A.T(r11, r13, r12)
            java.text.NumberFormat r13 = java.text.NumberFormat.getIntegerInstance()
            java.lang.Float r14 = java.lang.Float.valueOf(r5)
            java.lang.String r13 = r13.format(r14)
            kotlin.jvm.internal.l.f(r13, r10)
            r14 = 10
            java.lang.String r13 = Gj.A.T(r13, r14, r12)
            java.text.NumberFormat r15 = java.text.NumberFormat.getIntegerInstance()
            r8 = 8
            float r9 = (float) r8
            float r9 = r5 / r9
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            java.lang.String r9 = r15.format(r9)
            kotlin.jvm.internal.l.f(r9, r10)
            java.lang.String r9 = Gj.A.T(r9, r14, r12)
            r16 = r9
            long r8 = r0.sampleBytesTransferred
            double r8 = (double) r8
            double r8 = java.lang.Math.sqrt(r8)
            int r8 = (int) r8
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r9 = 4
            java.lang.String r8 = Gj.A.T(r8, r9, r12)
            java.text.NumberFormat r9 = java.text.NumberFormat.getIntegerInstance()
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.String r5 = r9.format(r5)
            kotlin.jvm.internal.l.f(r5, r10)
            java.lang.String r5 = Gj.A.T(r5, r14, r12)
            java.text.NumberFormat r9 = java.text.NumberFormat.getIntegerInstance()
            r17 = r13
            long r12 = r0.bitrateEstimate
            java.lang.String r9 = r9.format(r12)
            kotlin.jvm.internal.l.f(r9, r10)
            r12 = 32
            java.lang.String r9 = Gj.A.T(r9, r14, r12)
            java.text.NumberFormat r13 = java.text.NumberFormat.getIntegerInstance()
            long r14 = r0.bitrateEstimate
            r18 = r14
            r12 = 8
            long r14 = (long) r12
            long r14 = r18 / r14
            java.lang.String r12 = r13.format(r14)
            kotlin.jvm.internal.l.f(r12, r10)
            r10 = 32
            r13 = 10
            java.lang.String r10 = Gj.A.T(r12, r13, r10)
            java.lang.String r12 = "("
            java.lang.String r13 = " "
            java.lang.String r14 = " * 8000 / "
            r15 = r21
            java.lang.StringBuilder r4 = A6.m.b(r12, r15, r13, r4, r14)
            java.lang.String r12 = ") = "
            java.lang.String r13 = " bPS or ["
            r14 = r17
            G4.A.c(r4, r11, r12, r14, r13)
            java.lang.String r11 = " BPS] - addSample(weight="
            java.lang.String r12 = ", bitsPerSecond="
            r13 = r16
            G4.A.c(r4, r13, r11, r8, r12)
            java.lang.String r8 = ") - bitrateEstimate="
            java.lang.String r11 = " bPS ["
            G4.A.c(r4, r5, r8, r9, r11)
            r4.append(r10)
            java.lang.String r5 = " BPS]"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.google.android.exoplayer2.util.Log.i(r3, r4)
            int r1 = (int) r1
            long r2 = r0.sampleBytesTransferred
            long r4 = r0.bitrateEstimate
            r0.maybeNotifyBandwidthSample(r1, r2, r4)
            r0.sampleStartTimeMs = r6
            r1 = 0
            r0.sampleBytesTransferred = r1
            r0.totalElapsedTimeMs = r1
            r0.totalBytesTransferred = r1
        L140:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void addEventListener(android.os.Handler r2, com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r3) {
            r1 = this;
            java.lang.String r0 = "eventHandler"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "eventListener"
            kotlin.jvm.internal.l.g(r3, r0)
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.upstream.BandwidthMeter$EventListener> r1 = r1.eventDispatcher
            r1.addListener(r2, r3)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
            r7 = this;
            java.lang.String r0 = "getBitrateEstimate() Overriding bitrateEstimate to "
            monitor-enter(r7)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()     // Catch: java.lang.Throwable -> L39
            long r2 = r1.getForcedBitrateEstimate()     // Catch: java.lang.Throwable -> L39
            boolean r1 = r1.isForceTrackSelectionEnabled()     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L3b
            r4 = 0
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 <= 0) goto L3b
            java.lang.String r1 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.TAG     // Catch: java.lang.Throwable -> L39
            long r4 = r7.bitrateEstimate     // Catch: java.lang.Throwable -> L39
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L39
            r6.append(r2)     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = " bps from "
            r6.append(r0)     // Catch: java.lang.Throwable -> L39
            r6.append(r4)     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = " bps"
            r6.append(r0)     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L39
            com.google.android.exoplayer2.util.Log.i(r1, r0)     // Catch: java.lang.Throwable -> L39
            monitor-exit(r7)
            return r2
        L39:
            r0 = move-exception
            goto L3f
        L3b:
            long r0 = r7.bitrateEstimate     // Catch: java.lang.Throwable -> L39
            monitor-exit(r7)
            return r0
        L3f:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L39
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public com.google.android.exoplayer2.upstream.TransferListener getTransferListener() {
            r0 = this;
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onBytesTransferred(com.google.android.exoplayer2.upstream.DataSource r2, com.google.android.exoplayer2.upstream.DataSpec r3, boolean r4, int r5) {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = "dataSpec"
            kotlin.jvm.internal.l.g(r3, r2)     // Catch: java.lang.Throwable -> L1c
            if (r4 != 0) goto Lf
            monitor-exit(r1)
            return
        Lf:
            long r2 = r1.sampleBytesTransferred     // Catch: java.lang.Throwable -> L1c
            long r4 = (long) r5     // Catch: java.lang.Throwable -> L1c
            long r2 = r2 + r4
            r1.sampleBytesTransferred = r2     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = "ADD"
            r1.updateBitrateEstimate(r2)     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r1)
            return
        L1c:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferEnd(com.google.android.exoplayer2.upstream.DataSource r2, com.google.android.exoplayer2.upstream.DataSpec r3, boolean r4) {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = "dataSpec"
            kotlin.jvm.internal.l.g(r3, r2)     // Catch: java.lang.Throwable -> L1c
            if (r4 != 0) goto Lf
            monitor-exit(r1)
            return
        Lf:
            java.lang.String r2 = "END"
            r1.updateBitrateEstimate(r2)     // Catch: java.lang.Throwable -> L1c
            int r2 = r1.streamCount     // Catch: java.lang.Throwable -> L1c
            int r2 = r2 + (-1)
            r1.streamCount = r2     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r1)
            return
        L1c:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2, boolean r3) {
            r0 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "dataSpec"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferStart(com.google.android.exoplayer2.upstream.DataSource r3, com.google.android.exoplayer2.upstream.DataSpec r4, boolean r5) {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L24
            java.lang.String r3 = "dataSpec"
            kotlin.jvm.internal.l.g(r4, r3)     // Catch: java.lang.Throwable -> L24
            if (r5 != 0) goto Lf
            monitor-exit(r2)
            return
        Lf:
            int r3 = r2.streamCount     // Catch: java.lang.Throwable -> L24
            if (r3 != 0) goto L26
            long r3 = r2.sampleStartTimeMs     // Catch: java.lang.Throwable -> L24
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L26
            com.google.android.exoplayer2.util.Clock r3 = r2.clock     // Catch: java.lang.Throwable -> L24
            long r3 = r3.elapsedRealtime()     // Catch: java.lang.Throwable -> L24
            r2.sampleStartTimeMs = r3     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r3 = move-exception
            goto L2e
        L26:
            int r3 = r2.streamCount     // Catch: java.lang.Throwable -> L24
            int r3 = r3 + 1
            r2.streamCount = r3     // Catch: java.lang.Throwable -> L24
            monitor-exit(r2)
            return
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            throw r3
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void removeEventListener(com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r2) {
            r1 = this;
            java.lang.String r0 = "eventListener"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.upstream.BandwidthMeter$EventListener> r1 = r1.eventDispatcher
            r1.removeListener(r2)
            return
    }

    public final synchronized void setNetworkTypeOverride(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.networkTypeOverride = r1     // Catch: java.lang.Throwable -> Lb
            r1 = 1
            r0.networkTypeOverrideSet = r1     // Catch: java.lang.Throwable -> Lb
            r0.onConnectivityAction()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }
}
