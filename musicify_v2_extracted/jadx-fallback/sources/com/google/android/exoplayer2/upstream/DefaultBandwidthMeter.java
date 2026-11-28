package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultBandwidthMeter implements com.google.android.exoplayer2.upstream.BandwidthMeter, com.google.android.exoplayer2.upstream.TransferListener {
    private static final int BYTES_TRANSFERRED_FOR_ESTIMATE = 524288;
    public static final java.util.Map<java.lang.String, int[]> DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS = null;
    public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000;
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = null;
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = null;
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = null;
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = null;
    public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 2000;
    private static final int ELAPSED_MILLIS_FOR_ESTIMATE = 2000;
    private static final java.lang.String TAG = "DefaultBandwidthMeter";
    private static com.google.android.exoplayer2.upstream.DefaultBandwidthMeter singletonInstance;
    private long bitrateEstimate;
    private final com.google.android.exoplayer2.util.Clock clock;
    private final android.content.Context context;
    private final com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener> eventDispatcher;
    private final android.util.SparseArray<java.lang.Long> initialBitrateEstimates;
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

    /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private com.google.android.exoplayer2.util.Clock clock;
        private final android.content.Context context;
        private android.util.SparseArray<java.lang.Long> initialBitrateEstimates;
        private boolean resetOnNetworkTypeChange;
        private int slidingWindowMaxWeight;

        public Builder(android.content.Context r2) {
                r1 = this;
                r1.<init>()
                if (r2 != 0) goto L7
                r0 = 0
                goto Lb
            L7:
                android.content.Context r0 = r2.getApplicationContext()
            Lb:
                r1.context = r0
                java.lang.String r2 = com.google.android.exoplayer2.util.Util.getCountryCode(r2)
                android.util.SparseArray r2 = getInitialBitrateEstimatesForCountry(r2)
                r1.initialBitrateEstimates = r2
                r2 = 2000(0x7d0, float:2.803E-42)
                r1.slidingWindowMaxWeight = r2
                com.google.android.exoplayer2.util.Clock r2 = com.google.android.exoplayer2.util.Clock.DEFAULT
                r1.clock = r2
                r2 = 1
                r1.resetOnNetworkTypeChange = r2
                return
        }

        private static int[] getCountryGroupIndices(java.lang.String r2) {
                java.util.Map<java.lang.String, int[]> r0 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS
                java.lang.Object r2 = r0.get(r2)
                int[] r2 = (int[]) r2
                if (r2 != 0) goto L19
                r2 = 4
                int[] r2 = new int[r2]
                r0 = 0
                r1 = 2
                r2[r0] = r1
                r0 = 1
                r2[r0] = r1
                r2[r1] = r1
                r0 = 3
                r2[r0] = r1
            L19:
                return r2
        }

        private static android.util.SparseArray<java.lang.Long> getInitialBitrateEstimatesForCountry(java.lang.String r7) {
                int[] r7 = getCountryGroupIndices(r7)
                android.util.SparseArray r0 = new android.util.SparseArray
                r1 = 6
                r0.<init>(r1)
                r1 = 1000000(0xf4240, double:4.940656E-318)
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                r2 = 0
                r0.append(r2, r1)
                long[] r1 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI
                r3 = r7[r2]
                r3 = r1[r3]
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                r4 = 2
                r0.append(r4, r3)
                long[] r3 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G
                r5 = 1
                r5 = r7[r5]
                r5 = r3[r5]
                java.lang.Long r3 = java.lang.Long.valueOf(r5)
                r5 = 3
                r0.append(r5, r3)
                long[] r3 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G
                r4 = r7[r4]
                r3 = r3[r4]
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                r4 = 4
                r0.append(r4, r3)
                long[] r3 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G
                r4 = r7[r5]
                r3 = r3[r4]
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                r4 = 5
                r0.append(r4, r3)
                r3 = r7[r2]
                r3 = r1[r3]
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                r4 = 7
                r0.append(r4, r3)
                r7 = r7[r2]
                r1 = r1[r7]
                java.lang.Long r7 = java.lang.Long.valueOf(r1)
                r1 = 9
                r0.append(r1, r7)
                return r0
        }

        public com.google.android.exoplayer2.upstream.DefaultBandwidthMeter build() {
                r7 = this;
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r0 = new com.google.android.exoplayer2.upstream.DefaultBandwidthMeter
                android.content.Context r1 = r7.context
                android.util.SparseArray<java.lang.Long> r2 = r7.initialBitrateEstimates
                int r3 = r7.slidingWindowMaxWeight
                com.google.android.exoplayer2.util.Clock r4 = r7.clock
                boolean r5 = r7.resetOnNetworkTypeChange
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        public com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.Builder setClock(com.google.android.exoplayer2.util.Clock r1) {
                r0 = this;
                r0.clock = r1
                return r0
        }

        public com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.Builder setInitialBitrateEstimate(int r2, long r3) {
                r1 = this;
                android.util.SparseArray<java.lang.Long> r0 = r1.initialBitrateEstimates
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                r0.put(r2, r3)
                return r1
        }

        public com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.Builder setInitialBitrateEstimate(long r4) {
                r3 = this;
                r0 = 0
            L1:
                android.util.SparseArray<java.lang.Long> r1 = r3.initialBitrateEstimates
                int r1 = r1.size()
                if (r0 >= r1) goto L15
                android.util.SparseArray<java.lang.Long> r1 = r3.initialBitrateEstimates
                java.lang.Long r2 = java.lang.Long.valueOf(r4)
                r1.setValueAt(r0, r2)
                int r0 = r0 + 1
                goto L1
            L15:
                return r3
        }

        public com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.Builder setInitialBitrateEstimate(java.lang.String r1) {
                r0 = this;
                java.lang.String r1 = com.google.android.exoplayer2.util.Util.toUpperInvariant(r1)
                android.util.SparseArray r1 = getInitialBitrateEstimatesForCountry(r1)
                r0.initialBitrateEstimates = r1
                return r0
        }

        public com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.Builder setResetOnNetworkTypeChange(boolean r1) {
                r0 = this;
                r0.resetOnNetworkTypeChange = r1
                return r0
        }

        public com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.Builder setSlidingWindowMaxWeight(int r1) {
                r0 = this;
                r0.slidingWindowMaxWeight = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ConnectivityActionReceiver extends android.content.BroadcastReceiver {
        private static com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.ConnectivityActionReceiver staticInstance;
        private final java.util.ArrayList<java.lang.ref.WeakReference<com.google.android.exoplayer2.upstream.DefaultBandwidthMeter>> bandwidthMeters;
        private final android.os.Handler mainHandler;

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

        public static /* synthetic */ void a(com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.ConnectivityActionReceiver r0, com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r1) {
                r0.lambda$register$0(r1)
                return
        }

        public static synchronized com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.ConnectivityActionReceiver getInstance(android.content.Context r3) {
                java.lang.Class<com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$ConnectivityActionReceiver> r0 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.ConnectivityActionReceiver.class
                monitor-enter(r0)
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$ConnectivityActionReceiver r1 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.ConnectivityActionReceiver.staticInstance     // Catch: java.lang.Throwable -> L1e
                if (r1 != 0) goto L20
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$ConnectivityActionReceiver r1 = new com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$ConnectivityActionReceiver     // Catch: java.lang.Throwable -> L1e
                r1.<init>()     // Catch: java.lang.Throwable -> L1e
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.ConnectivityActionReceiver.staticInstance = r1     // Catch: java.lang.Throwable -> L1e
                android.content.IntentFilter r1 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L1e
                r1.<init>()     // Catch: java.lang.Throwable -> L1e
                java.lang.String r2 = "android.net.conn.CONNECTIVITY_CHANGE"
                r1.addAction(r2)     // Catch: java.lang.Throwable -> L1e
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$ConnectivityActionReceiver r2 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.ConnectivityActionReceiver.staticInstance     // Catch: java.lang.Throwable -> L1e
                r3.registerReceiver(r2, r1)     // Catch: java.lang.Throwable -> L1e
                goto L20
            L1e:
                r3 = move-exception
                goto L24
            L20:
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$ConnectivityActionReceiver r3 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.ConnectivityActionReceiver.staticInstance     // Catch: java.lang.Throwable -> L1e
                monitor-exit(r0)
                return r3
            L24:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
                throw r3
        }

        private /* synthetic */ void lambda$register$0(com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r1) {
                r0 = this;
                r0.updateBandwidthMeter(r1)
                return
        }

        private void removeClearedReferences() {
                r2 = this;
                java.util.ArrayList<java.lang.ref.WeakReference<com.google.android.exoplayer2.upstream.DefaultBandwidthMeter>> r0 = r2.bandwidthMeters
                int r0 = r0.size()
                int r0 = r0 + (-1)
            L8:
                if (r0 < 0) goto L22
                java.util.ArrayList<java.lang.ref.WeakReference<com.google.android.exoplayer2.upstream.DefaultBandwidthMeter>> r1 = r2.bandwidthMeters
                java.lang.Object r1 = r1.get(r0)
                java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
                java.lang.Object r1 = r1.get()
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r1 = (com.google.android.exoplayer2.upstream.DefaultBandwidthMeter) r1
                if (r1 != 0) goto L1f
                java.util.ArrayList<java.lang.ref.WeakReference<com.google.android.exoplayer2.upstream.DefaultBandwidthMeter>> r1 = r2.bandwidthMeters
                r1.remove(r0)
            L1f:
                int r0 = r0 + (-1)
                goto L8
            L22:
                return
        }

        private void updateBandwidthMeter(com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r1) {
                r0 = this;
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.access$100(r1)
                return
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(android.content.Context r1, android.content.Intent r2) {
                r0 = this;
                monitor-enter(r0)
                boolean r1 = r0.isInitialStickyBroadcast()     // Catch: java.lang.Throwable -> L29
                if (r1 == 0) goto L9
                monitor-exit(r0)
                return
            L9:
                r0.removeClearedReferences()     // Catch: java.lang.Throwable -> L29
                r1 = 0
            Ld:
                java.util.ArrayList<java.lang.ref.WeakReference<com.google.android.exoplayer2.upstream.DefaultBandwidthMeter>> r2 = r0.bandwidthMeters     // Catch: java.lang.Throwable -> L29
                int r2 = r2.size()     // Catch: java.lang.Throwable -> L29
                if (r1 >= r2) goto L2e
                java.util.ArrayList<java.lang.ref.WeakReference<com.google.android.exoplayer2.upstream.DefaultBandwidthMeter>> r2 = r0.bandwidthMeters     // Catch: java.lang.Throwable -> L29
                java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L29
                java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch: java.lang.Throwable -> L29
                java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L29
                com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r2 = (com.google.android.exoplayer2.upstream.DefaultBandwidthMeter) r2     // Catch: java.lang.Throwable -> L29
                if (r2 == 0) goto L2b
                r0.updateBandwidthMeter(r2)     // Catch: java.lang.Throwable -> L29
                goto L2b
            L29:
                r1 = move-exception
                goto L30
            L2b:
                int r1 = r1 + 1
                goto Ld
            L2e:
                monitor-exit(r0)
                return
            L30:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
                throw r1
        }

        public synchronized void register(com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r3) {
                r2 = this;
                monitor-enter(r2)
                r2.removeClearedReferences()     // Catch: java.lang.Throwable -> L1a
                java.util.ArrayList<java.lang.ref.WeakReference<com.google.android.exoplayer2.upstream.DefaultBandwidthMeter>> r0 = r2.bandwidthMeters     // Catch: java.lang.Throwable -> L1a
                java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L1a
                r1.<init>(r3)     // Catch: java.lang.Throwable -> L1a
                r0.add(r1)     // Catch: java.lang.Throwable -> L1a
                android.os.Handler r0 = r2.mainHandler     // Catch: java.lang.Throwable -> L1a
                com.google.android.exoplayer2.upstream.b r1 = new com.google.android.exoplayer2.upstream.b     // Catch: java.lang.Throwable -> L1a
                r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L1a
                r0.post(r1)     // Catch: java.lang.Throwable -> L1a
                monitor-exit(r2)
                return
            L1a:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
                throw r3
        }
    }

    static {
            java.util.Map r0 = createInitialBitrateCountryGroupAssignment()
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS = r0
            r0 = 5
            long[] r1 = new long[r0]
            r1 = {x0024: FILL_ARRAY_DATA , data: [5700000, 3500000, 2000000, 1100000, 470000} // fill-array
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = r1
            long[] r1 = new long[r0]
            r1 = {x003c: FILL_ARRAY_DATA , data: [200000, 148000, 132000, 115000, 95000} // fill-array
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = r1
            long[] r1 = new long[r0]
            r1 = {x0054: FILL_ARRAY_DATA , data: [2200000, 1300000, 970000, 810000, 490000} // fill-array
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = r1
            long[] r0 = new long[r0]
            r0 = {x006c: FILL_ARRAY_DATA , data: [5300000, 3200000, 2000000, 1400000, 690000} // fill-array
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = r0
            return
    }

    @java.lang.Deprecated
    public DefaultBandwidthMeter() {
            r6 = this;
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            com.google.android.exoplayer2.util.Clock r4 = com.google.android.exoplayer2.util.Clock.DEFAULT
            r5 = 0
            r1 = 0
            r3 = 2000(0x7d0, float:2.803E-42)
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    private DefaultBandwidthMeter(android.content.Context r2, android.util.SparseArray<java.lang.Long> r3, int r4, com.google.android.exoplayer2.util.Clock r5, boolean r6) {
            r1 = this;
            r1.<init>()
            if (r2 != 0) goto L7
            r0 = 0
            goto Lb
        L7:
            android.content.Context r0 = r2.getApplicationContext()
        Lb:
            r1.context = r0
            r1.initialBitrateEstimates = r3
            com.google.android.exoplayer2.util.EventDispatcher r3 = new com.google.android.exoplayer2.util.EventDispatcher
            r3.<init>()
            r1.eventDispatcher = r3
            com.google.android.exoplayer2.util.SlidingPercentile r3 = new com.google.android.exoplayer2.util.SlidingPercentile
            r3.<init>(r4)
            r1.slidingPercentile = r3
            r1.clock = r5
            if (r2 != 0) goto L23
            r3 = 0
            goto L27
        L23:
            int r3 = com.google.android.exoplayer2.util.Util.getNetworkType(r2)
        L27:
            r1.networkType = r3
            long r3 = r1.getInitialBitrateEstimateForNetworkType(r3)
            r1.bitrateEstimate = r3
            if (r2 == 0) goto L3a
            if (r6 == 0) goto L3a
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$ConnectivityActionReceiver r2 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.ConnectivityActionReceiver.getInstance(r2)
            r2.register(r1)
        L3a:
            return
    }

    public /* synthetic */ DefaultBandwidthMeter(android.content.Context r1, android.util.SparseArray r2, int r3, com.google.android.exoplayer2.util.Clock r4, boolean r5, com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.AnonymousClass1 r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void a(int r0, long r1, long r3, com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r5) {
            lambda$maybeNotifyBandwidthSample$0(r0, r1, r3, r5)
            return
    }

    public static /* synthetic */ void access$100(com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r0) {
            r0.onConnectivityAction()
            return
    }

    private static java.util.Map<java.lang.String, int[]> createInitialBitrateCountryGroupAssignment() {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 1
            r2 = 0
            int[] r3 = new int[]{r1, r1, r2, r2}
            java.lang.String r4 = "AD"
            r0.put(r4, r3)
            r3 = 4
            int[] r4 = new int[]{r1, r3, r3, r3}
            java.lang.String r5 = "AE"
            r0.put(r5, r4)
            r4 = 3
            int[] r5 = new int[]{r3, r3, r4, r4}
            java.lang.String r6 = "AF"
            r0.put(r6, r5)
            java.lang.String r5 = "AG"
            int[] r6 = new int[]{r4, r1, r2, r1}
            r0.put(r5, r6)
            java.lang.String r5 = "AI"
            int[] r6 = new int[]{r1, r2, r2, r4}
            r0.put(r5, r6)
            r5 = 2
            int[] r6 = new int[]{r1, r5, r2, r1}
            java.lang.String r7 = "AL"
            r0.put(r7, r6)
            java.lang.String r6 = "AM"
            int[] r7 = new int[]{r5, r5, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "AO"
            int[] r7 = new int[]{r4, r3, r5, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "AR"
            int[] r7 = new int[]{r5, r4, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "AS"
            int[] r7 = new int[]{r4, r2, r3, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "AT"
            int[] r7 = new int[]{r2, r4, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "AU"
            int[] r7 = new int[]{r2, r4, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "AW"
            int[] r7 = new int[]{r1, r1, r2, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "AX"
            int[] r7 = new int[]{r2, r4, r2, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "AZ"
            int[] r7 = new int[]{r4, r4, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "BA"
            int[] r7 = new int[]{r1, r1, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "BB"
            int[] r7 = new int[]{r2, r5, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "BD"
            int[] r7 = new int[]{r5, r1, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "BE"
            int[] r7 = new int[]{r2, r2, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "BF"
            int[] r7 = new int[]{r3, r3, r3, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "BG"
            int[] r7 = new int[]{r2, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "BH"
            int[] r7 = new int[]{r5, r1, r4, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "BI"
            int[] r7 = new int[]{r3, r3, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "BJ"
            int[] r7 = new int[]{r3, r3, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "BL"
            int[] r7 = new int[]{r1, r2, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "BM"
            int[] r7 = new int[]{r1, r5, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "BN"
            int[] r7 = new int[]{r3, r1, r4, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "BO"
            int[] r7 = new int[]{r1, r5, r4, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "BQ"
            int[] r7 = new int[]{r1, r1, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "BR"
            int[] r7 = new int[]{r5, r4, r4, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "BS"
            int[] r7 = new int[]{r5, r1, r1, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "BT"
            int[] r7 = new int[]{r4, r2, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "BW"
            int[] r7 = new int[]{r3, r3, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "BY"
            int[] r7 = new int[]{r2, r1, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "BZ"
            int[] r7 = new int[]{r5, r5, r5, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "CA"
            int[] r7 = new int[]{r2, r4, r1, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "CD"
            int[] r7 = new int[]{r3, r3, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "CF"
            int[] r7 = new int[]{r3, r3, r4, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "CG"
            int[] r7 = new int[]{r4, r3, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "CH"
            int[] r7 = new int[]{r2, r2, r1, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "CI"
            int[] r7 = new int[]{r4, r3, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "CK"
            int[] r7 = new int[]{r5, r3, r1, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "CL"
            int[] r7 = new int[]{r1, r5, r5, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "CM"
            int[] r7 = new int[]{r4, r3, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "CN"
            int[] r7 = new int[]{r5, r2, r5, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "CO"
            int[] r7 = new int[]{r5, r4, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "CR"
            int[] r7 = new int[]{r5, r4, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "CU"
            int[] r7 = new int[]{r3, r3, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "CV"
            int[] r7 = new int[]{r5, r4, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "CW"
            int[] r7 = new int[]{r1, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "CY"
            int[] r7 = new int[]{r1, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "CZ"
            int[] r7 = new int[]{r2, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "DE"
            int[] r7 = new int[]{r2, r1, r1, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "DJ"
            int[] r7 = new int[]{r3, r4, r3, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "DK"
            int[] r7 = new int[]{r2, r2, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "DM"
            int[] r7 = new int[]{r1, r2, r1, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "DO"
            int[] r7 = new int[]{r4, r4, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "DZ"
            int[] r7 = new int[]{r4, r4, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "EC"
            int[] r7 = new int[]{r5, r4, r3, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "EE"
            int[] r7 = new int[]{r2, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "EG"
            int[] r7 = new int[]{r4, r3, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "EH"
            int[] r7 = new int[]{r5, r2, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "ER"
            int[] r7 = new int[]{r3, r5, r5, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "ES"
            int[] r7 = new int[]{r2, r1, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "ET"
            int[] r7 = new int[]{r3, r3, r3, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "FI"
            int[] r7 = new int[]{r2, r2, r1, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "FJ"
            int[] r7 = new int[]{r4, r2, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "FK"
            int[] r7 = new int[]{r4, r3, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "FM"
            int[] r7 = new int[]{r3, r2, r3, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "FO"
            int[] r7 = new int[]{r2, r2, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "FR"
            int[] r7 = new int[]{r1, r2, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "GA"
            int[] r7 = new int[]{r4, r4, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "GB"
            int[] r7 = new int[]{r2, r1, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "GD"
            int[] r7 = new int[]{r5, r2, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "GE"
            int[] r7 = new int[]{r1, r1, r1, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "GF"
            int[] r7 = new int[]{r5, r4, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "GG"
            int[] r7 = new int[]{r2, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "GH"
            int[] r7 = new int[]{r4, r4, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "GI"
            int[] r7 = new int[]{r2, r2, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "GL"
            int[] r7 = new int[]{r5, r5, r2, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "GM"
            int[] r7 = new int[]{r3, r3, r4, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "GN"
            int[] r7 = new int[]{r4, r3, r3, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "GP"
            int[] r7 = new int[]{r5, r1, r1, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "GQ"
            int[] r7 = new int[]{r3, r3, r4, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "GR"
            int[] r7 = new int[]{r1, r1, r2, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "GT"
            int[] r7 = new int[]{r4, r4, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "GU"
            int[] r7 = new int[]{r1, r5, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "GW"
            int[] r7 = new int[]{r3, r3, r3, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "GY"
            int[] r7 = new int[]{r4, r5, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "HK"
            int[] r7 = new int[]{r2, r5, r4, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "HN"
            int[] r7 = new int[]{r4, r5, r4, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "HR"
            int[] r7 = new int[]{r1, r1, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "HT"
            int[] r7 = new int[]{r3, r3, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "HU"
            int[] r7 = new int[]{r2, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "ID"
            int[] r7 = new int[]{r4, r5, r4, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "IE"
            int[] r7 = new int[]{r1, r2, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "IL"
            int[] r7 = new int[]{r2, r2, r5, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "IM"
            int[] r7 = new int[]{r2, r2, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "IN"
            int[] r7 = new int[]{r5, r5, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "IO"
            int[] r7 = new int[]{r3, r5, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "IQ"
            int[] r7 = new int[]{r4, r4, r3, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "IR"
            int[] r7 = new int[]{r4, r2, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "IS"
            int[] r7 = new int[]{r2, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "IT"
            int[] r7 = new int[]{r1, r2, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "JE"
            int[] r7 = new int[]{r1, r2, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "JM"
            int[] r7 = new int[]{r5, r4, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "JO"
            int[] r7 = new int[]{r1, r5, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "JP"
            int[] r7 = new int[]{r2, r5, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "KE"
            int[] r7 = new int[]{r4, r3, r3, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "KG"
            int[] r7 = new int[]{r1, r1, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "KH"
            int[] r7 = new int[]{r1, r2, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "KI"
            int[] r7 = new int[]{r3, r3, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "KM"
            int[] r7 = new int[]{r3, r4, r5, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "KN"
            int[] r7 = new int[]{r1, r2, r1, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "KP"
            int[] r7 = new int[]{r3, r5, r3, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "KR"
            int[] r7 = new int[]{r2, r1, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "KW"
            int[] r7 = new int[]{r5, r4, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "KY"
            int[] r7 = new int[]{r1, r1, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "KZ"
            int[] r7 = new int[]{r1, r5, r5, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "LA"
            int[] r7 = new int[]{r5, r5, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "LB"
            int[] r7 = new int[]{r4, r5, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "LC"
            int[] r7 = new int[]{r1, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "LI"
            int[] r7 = new int[]{r2, r2, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "LK"
            int[] r7 = new int[]{r5, r1, r5, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "LR"
            int[] r7 = new int[]{r4, r3, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "LS"
            int[] r7 = new int[]{r4, r4, r5, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "LT"
            int[] r7 = new int[]{r2, r2, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "LU"
            int[] r7 = new int[]{r2, r2, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "LV"
            int[] r7 = new int[]{r2, r2, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "LY"
            int[] r7 = new int[]{r3, r3, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "MA"
            int[] r7 = new int[]{r5, r1, r5, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "MC"
            int[] r7 = new int[]{r2, r2, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "MD"
            int[] r7 = new int[]{r1, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "ME"
            int[] r7 = new int[]{r1, r5, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "MF"
            int[] r7 = new int[]{r1, r1, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "MG"
            int[] r7 = new int[]{r4, r3, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "MH"
            int[] r7 = new int[]{r3, r2, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "MK"
            int[] r7 = new int[]{r1, r2, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "ML"
            int[] r7 = new int[]{r3, r3, r5, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "MM"
            int[] r7 = new int[]{r4, r4, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "MN"
            int[] r7 = new int[]{r5, r4, r5, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "MO"
            int[] r7 = new int[]{r2, r2, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "MP"
            int[] r7 = new int[]{r2, r5, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "MQ"
            int[] r7 = new int[]{r5, r1, r1, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "MR"
            int[] r7 = new int[]{r3, r5, r3, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "MS"
            int[] r7 = new int[]{r1, r5, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "MT"
            int[] r7 = new int[]{r2, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "MU"
            int[] r7 = new int[]{r5, r5, r4, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "MV"
            int[] r7 = new int[]{r3, r4, r2, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "MW"
            int[] r7 = new int[]{r4, r5, r1, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "MX"
            int[] r7 = new int[]{r5, r3, r3, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "MY"
            int[] r7 = new int[]{r5, r5, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "MZ"
            int[] r7 = new int[]{r4, r4, r5, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "NA"
            int[] r7 = new int[]{r4, r4, r5, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "NC"
            int[] r7 = new int[]{r5, r2, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "NE"
            int[] r7 = new int[]{r3, r3, r3, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "NF"
            int[] r7 = new int[]{r1, r5, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "NG"
            int[] r7 = new int[]{r4, r3, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "NI"
            int[] r7 = new int[]{r4, r4, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "NL"
            int[] r7 = new int[]{r2, r5, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "NO"
            int[] r7 = new int[]{r2, r1, r1, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "NP"
            int[] r7 = new int[]{r5, r5, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "NR"
            int[] r7 = new int[]{r3, r2, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "NZ"
            int[] r7 = new int[]{r2, r2, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "OM"
            int[] r7 = new int[]{r4, r5, r1, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "PA"
            int[] r7 = new int[]{r1, r4, r4, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "PE"
            int[] r7 = new int[]{r5, r4, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "PF"
            int[] r7 = new int[]{r5, r5, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "PG"
            int[] r7 = new int[]{r3, r4, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "PH"
            int[] r7 = new int[]{r4, r2, r4, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "PK"
            int[] r7 = new int[]{r4, r4, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "PL"
            int[] r7 = new int[]{r1, r2, r1, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "PM"
            int[] r7 = new int[]{r2, r5, r5, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "PR"
            int[] r7 = new int[]{r1, r5, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "PS"
            int[] r7 = new int[]{r4, r4, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "PT"
            int[] r7 = new int[]{r1, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "PW"
            int[] r7 = new int[]{r5, r1, r5, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "PY"
            int[] r7 = new int[]{r5, r2, r5, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "QA"
            int[] r7 = new int[]{r5, r5, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "RE"
            int[] r7 = new int[]{r1, r2, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "RO"
            int[] r7 = new int[]{r2, r1, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "RS"
            int[] r7 = new int[]{r1, r5, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "RU"
            int[] r7 = new int[]{r2, r1, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "RW"
            int[] r7 = new int[]{r3, r3, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "SA"
            int[] r7 = new int[]{r5, r5, r5, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "SB"
            int[] r7 = new int[]{r3, r3, r4, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "SC"
            int[] r7 = new int[]{r3, r5, r2, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "SD"
            int[] r7 = new int[]{r3, r3, r3, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "SE"
            int[] r7 = new int[]{r2, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "SG"
            int[] r7 = new int[]{r2, r5, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "SH"
            int[] r7 = new int[]{r3, r3, r5, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "SI"
            int[] r7 = new int[]{r2, r2, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "SJ"
            int[] r7 = new int[]{r5, r2, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "SK"
            int[] r7 = new int[]{r2, r1, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "SL"
            int[] r7 = new int[]{r3, r4, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "SM"
            int[] r7 = new int[]{r2, r2, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "SN"
            int[] r7 = new int[]{r4, r3, r3, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "SO"
            int[] r7 = new int[]{r4, r3, r3, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "SR"
            int[] r7 = new int[]{r5, r5, r1, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "SS"
            int[] r7 = new int[]{r3, r4, r3, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "ST"
            int[] r7 = new int[]{r4, r3, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "SV"
            int[] r7 = new int[]{r5, r4, r4, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "SX"
            int[] r7 = new int[]{r5, r3, r1, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "SY"
            int[] r7 = new int[]{r3, r4, r5, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "SZ"
            int[] r7 = new int[]{r3, r3, r4, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "TC"
            int[] r7 = new int[]{r1, r5, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "TD"
            int[] r7 = new int[]{r3, r3, r3, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "TG"
            int[] r7 = new int[]{r4, r4, r1, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "TH"
            int[] r7 = new int[]{r1, r4, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "TJ"
            int[] r7 = new int[]{r3, r3, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "TL"
            int[] r7 = new int[]{r3, r5, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "TM"
            int[] r7 = new int[]{r3, r1, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "TN"
            int[] r7 = new int[]{r5, r5, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "TO"
            int[] r7 = new int[]{r4, r4, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "TR"
            int[] r7 = new int[]{r5, r5, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "TT"
            int[] r7 = new int[]{r1, r4, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "TV"
            int[] r7 = new int[]{r3, r5, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "TW"
            int[] r7 = new int[]{r2, r2, r2, r2}
            r0.put(r6, r7)
            java.lang.String r6 = "TZ"
            int[] r7 = new int[]{r4, r4, r3, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "UA"
            int[] r7 = new int[]{r2, r5, r1, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "UG"
            int[] r7 = new int[]{r3, r4, r4, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "US"
            int[] r7 = new int[]{r1, r1, r4, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "UY"
            int[] r7 = new int[]{r5, r5, r1, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "UZ"
            int[] r7 = new int[]{r5, r5, r5, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "VA"
            int[] r7 = new int[]{r1, r5, r3, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "VC"
            int[] r7 = new int[]{r5, r2, r5, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "VE"
            int[] r7 = new int[]{r3, r3, r3, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "VG"
            int[] r7 = new int[]{r4, r2, r1, r4}
            r0.put(r6, r7)
            java.lang.String r6 = "VI"
            int[] r7 = new int[]{r1, r1, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "VN"
            int[] r7 = new int[]{r2, r5, r3, r3}
            r0.put(r6, r7)
            java.lang.String r6 = "VU"
            int[] r7 = new int[]{r3, r1, r4, r1}
            r0.put(r6, r7)
            java.lang.String r6 = "WS"
            int[] r7 = new int[]{r4, r4, r4, r5}
            r0.put(r6, r7)
            java.lang.String r6 = "XK"
            int[] r2 = new int[]{r1, r5, r1, r2}
            r0.put(r6, r2)
            java.lang.String r2 = "YE"
            int[] r6 = new int[]{r3, r3, r3, r4}
            r0.put(r2, r6)
            java.lang.String r2 = "YT"
            int[] r6 = new int[]{r5, r5, r5, r4}
            r0.put(r2, r6)
            java.lang.String r2 = "ZA"
            int[] r3 = new int[]{r5, r3, r5, r5}
            r0.put(r2, r3)
            java.lang.String r2 = "ZM"
            int[] r3 = new int[]{r4, r5, r5, r1}
            r0.put(r2, r3)
            java.lang.String r2 = "ZW"
            int[] r1 = new int[]{r4, r4, r5, r1}
            r0.put(r2, r1)
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
            return r0
    }

    private long getInitialBitrateEstimateForNetworkType(int r2) {
            r1 = this;
            android.util.SparseArray<java.lang.Long> r0 = r1.initialBitrateEstimates
            java.lang.Object r2 = r0.get(r2)
            java.lang.Long r2 = (java.lang.Long) r2
            if (r2 != 0) goto L14
            android.util.SparseArray<java.lang.Long> r1 = r1.initialBitrateEstimates
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            r2 = r1
            java.lang.Long r2 = (java.lang.Long) r2
        L14:
            if (r2 != 0) goto L1d
            r1 = 1000000(0xf4240, double:4.940656E-318)
            java.lang.Long r2 = java.lang.Long.valueOf(r1)
        L1d:
            long r1 = r2.longValue()
            return r1
    }

    public static synchronized com.google.android.exoplayer2.upstream.DefaultBandwidthMeter getSingletonInstance(android.content.Context r2) {
            java.lang.Class<com.google.android.exoplayer2.upstream.DefaultBandwidthMeter> r0 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.class
            monitor-enter(r0)
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r1 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.singletonInstance     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$Builder r1 = new com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$Builder     // Catch: java.lang.Throwable -> L13
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L13
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r2 = r1.build()     // Catch: java.lang.Throwable -> L13
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.singletonInstance = r2     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r2 = move-exception
            goto L19
        L15:
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r2 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.singletonInstance     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)
            return r2
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r2
    }

    private static /* synthetic */ void lambda$maybeNotifyBandwidthSample$0(int r2, long r3, long r5, com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r7) {
            r0 = r3
            r3 = r2
            r2 = r7
            r6 = r5
            r4 = r0
            r2.onBandwidthSample(r3, r4, r6)
            return
    }

    private void maybeNotifyBandwidthSample(int r7, long r8, long r10) {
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
            com.google.android.exoplayer2.upstream.a r0 = new com.google.android.exoplayer2.upstream.a
            r1 = r7
            r2 = r8
            r4 = r10
            r0.<init>(r1, r2, r4)
            r6.dispatch(r0)
            return
    }

    private synchronized void onConnectivityAction() {
            r10 = this;
            monitor-enter(r10)
            boolean r0 = r10.networkTypeOverrideSet     // Catch: java.lang.Throwable -> L9
            r1 = 0
            if (r0 == 0) goto Lc
            int r0 = r10.networkTypeOverride     // Catch: java.lang.Throwable -> L9
            goto L16
        L9:
            r0 = move-exception
            r4 = r10
            goto L5c
        Lc:
            android.content.Context r0 = r10.context     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto L12
            r0 = r1
            goto L16
        L12:
            int r0 = com.google.android.exoplayer2.util.Util.getNetworkType(r0)     // Catch: java.lang.Throwable -> L9
        L16:
            int r2 = r10.networkType     // Catch: java.lang.Throwable -> L9
            if (r2 != r0) goto L1c
            monitor-exit(r10)
            return
        L1c:
            r10.networkType = r0     // Catch: java.lang.Throwable -> L9
            r2 = 1
            if (r0 == r2) goto L27
            if (r0 == 0) goto L27
            r2 = 8
            if (r0 != r2) goto L29
        L27:
            r4 = r10
            goto L5a
        L29:
            long r2 = r10.getInitialBitrateEstimateForNetworkType(r0)     // Catch: java.lang.Throwable -> L9
            r10.bitrateEstimate = r2     // Catch: java.lang.Throwable -> L9
            com.google.android.exoplayer2.util.Clock r0 = r10.clock     // Catch: java.lang.Throwable -> L9
            long r2 = r0.elapsedRealtime()     // Catch: java.lang.Throwable -> L9
            int r0 = r10.streamCount     // Catch: java.lang.Throwable -> L9
            if (r0 <= 0) goto L3e
            long r0 = r10.sampleStartTimeMs     // Catch: java.lang.Throwable -> L9
            long r0 = r2 - r0
            int r1 = (int) r0     // Catch: java.lang.Throwable -> L9
        L3e:
            r5 = r1
            long r6 = r10.sampleBytesTransferred     // Catch: java.lang.Throwable -> L9
            long r8 = r10.bitrateEstimate     // Catch: java.lang.Throwable -> L9
            r4 = r10
            r4.maybeNotifyBandwidthSample(r5, r6, r8)     // Catch: java.lang.Throwable -> L58
            r4.sampleStartTimeMs = r2     // Catch: java.lang.Throwable -> L58
            r0 = 0
            r4.sampleBytesTransferred = r0     // Catch: java.lang.Throwable -> L58
            r4.totalBytesTransferred = r0     // Catch: java.lang.Throwable -> L58
            r4.totalElapsedTimeMs = r0     // Catch: java.lang.Throwable -> L58
            com.google.android.exoplayer2.util.SlidingPercentile r10 = r4.slidingPercentile     // Catch: java.lang.Throwable -> L58
            r10.reset()     // Catch: java.lang.Throwable -> L58
            monitor-exit(r4)
            return
        L58:
            r0 = move-exception
            goto L5c
        L5a:
            monitor-exit(r4)
            return
        L5c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L58
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void addEventListener(android.os.Handler r1, com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r2) {
            r0 = this;
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.upstream.BandwidthMeter$EventListener> r0 = r0.eventDispatcher
            r0.addListener(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
            r2 = this;
            monitor-enter(r2)
            long r0 = r2.bitrateEstimate     // Catch: java.lang.Throwable -> L5
            monitor-exit(r2)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public com.google.android.exoplayer2.upstream.TransferListener getTransferListener() {
            r0 = this;
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onBytesTransferred(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2, boolean r3, int r4) {
            r0 = this;
            monitor-enter(r0)
            if (r3 != 0) goto L5
            monitor-exit(r0)
            return
        L5:
            long r1 = r0.sampleBytesTransferred     // Catch: java.lang.Throwable -> Ld
            long r3 = (long) r4     // Catch: java.lang.Throwable -> Ld
            long r1 = r1 + r3
            r0.sampleBytesTransferred = r1     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return
        Ld:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r1
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferEnd(com.google.android.exoplayer2.upstream.DataSource r9, com.google.android.exoplayer2.upstream.DataSpec r10, boolean r11) {
            r8 = this;
            java.lang.String r10 = "streamCount = "
            monitor-enter(r8)
            if (r11 != 0) goto L7
            monitor-exit(r8)
            return
        L7:
            java.lang.String r11 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.TAG     // Catch: java.lang.Throwable -> L96
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L96
            r0.<init>(r10)     // Catch: java.lang.Throwable -> L96
            int r10 = r8.streamCount     // Catch: java.lang.Throwable -> L96
            r0.append(r10)     // Catch: java.lang.Throwable -> L96
            java.lang.String r10 = " source = "
            r0.append(r10)     // Catch: java.lang.Throwable -> L96
            if (r9 == 0) goto L2e
            android.net.Uri r10 = r9.getUri()     // Catch: java.lang.Throwable -> L29
            if (r10 == 0) goto L2e
            android.net.Uri r9 = r9.getUri()     // Catch: java.lang.Throwable -> L29
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L29
            goto L30
        L29:
            r0 = move-exception
            r9 = r0
            r2 = r8
            goto La2
        L2e:
            java.lang.String r9 = "null"
        L30:
            r0.append(r9)     // Catch: java.lang.Throwable -> L96
            java.lang.String r9 = r0.toString()     // Catch: java.lang.Throwable -> L96
            com.google.android.exoplayer2.util.Log.i(r11, r9)     // Catch: java.lang.Throwable -> L96
            java.lang.Thread.dumpStack()     // Catch: java.lang.Throwable -> L96
            com.google.android.exoplayer2.util.Clock r9 = r8.clock     // Catch: java.lang.Throwable -> L96
            long r9 = r9.elapsedRealtime()     // Catch: java.lang.Throwable -> L96
            long r0 = r8.sampleStartTimeMs     // Catch: java.lang.Throwable -> L96
            long r0 = r9 - r0
            int r3 = (int) r0     // Catch: java.lang.Throwable -> L96
            long r0 = r8.totalElapsedTimeMs     // Catch: java.lang.Throwable -> L96
            long r4 = (long) r3     // Catch: java.lang.Throwable -> L96
            long r0 = r0 + r4
            r8.totalElapsedTimeMs = r0     // Catch: java.lang.Throwable -> L96
            long r0 = r8.totalBytesTransferred     // Catch: java.lang.Throwable -> L96
            long r4 = r8.sampleBytesTransferred     // Catch: java.lang.Throwable -> L96
            long r0 = r0 + r4
            r8.totalBytesTransferred = r0     // Catch: java.lang.Throwable -> L96
            if (r3 <= 0) goto L99
            float r11 = (float) r4     // Catch: java.lang.Throwable -> L96
            r0 = 1174011904(0x45fa0000, float:8000.0)
            float r11 = r11 * r0
            float r0 = (float) r3     // Catch: java.lang.Throwable -> L96
            float r11 = r11 / r0
            com.google.android.exoplayer2.util.SlidingPercentile r0 = r8.slidingPercentile     // Catch: java.lang.Throwable -> L96
            double r1 = (double) r4     // Catch: java.lang.Throwable -> L96
            double r1 = java.lang.Math.sqrt(r1)     // Catch: java.lang.Throwable -> L96
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L96
            r0.addSample(r1, r11)     // Catch: java.lang.Throwable -> L96
            long r0 = r8.totalElapsedTimeMs     // Catch: java.lang.Throwable -> L96
            r4 = 2000(0x7d0, double:9.88E-321)
            int r11 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r11 >= 0) goto L79
            long r0 = r8.totalBytesTransferred     // Catch: java.lang.Throwable -> L29
            r4 = 524288(0x80000, double:2.590327E-318)
            int r11 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r11 < 0) goto L84
        L79:
            com.google.android.exoplayer2.util.SlidingPercentile r11 = r8.slidingPercentile     // Catch: java.lang.Throwable -> L96
            r0 = 1056964608(0x3f000000, float:0.5)
            float r11 = r11.getPercentile(r0)     // Catch: java.lang.Throwable -> L96
            long r0 = (long) r11     // Catch: java.lang.Throwable -> L96
            r8.bitrateEstimate = r0     // Catch: java.lang.Throwable -> L96
        L84:
            long r4 = r8.sampleBytesTransferred     // Catch: java.lang.Throwable -> L96
            long r6 = r8.bitrateEstimate     // Catch: java.lang.Throwable -> L96
            r2 = r8
            r2.maybeNotifyBandwidthSample(r3, r4, r6)     // Catch: java.lang.Throwable -> L93
            r2.sampleStartTimeMs = r9     // Catch: java.lang.Throwable -> L93
            r8 = 0
            r2.sampleBytesTransferred = r8     // Catch: java.lang.Throwable -> L93
            goto L9a
        L93:
            r0 = move-exception
        L94:
            r9 = r0
            goto La2
        L96:
            r0 = move-exception
            r2 = r8
            goto L94
        L99:
            r2 = r8
        L9a:
            int r8 = r2.streamCount     // Catch: java.lang.Throwable -> L93
            int r8 = r8 + (-1)
            r2.streamCount = r8     // Catch: java.lang.Throwable -> L93
            monitor-exit(r2)
            return
        La2:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L93
            throw r9
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2, boolean r3) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferStart(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2, boolean r3) {
            r0 = this;
            monitor-enter(r0)
            if (r3 != 0) goto L5
            monitor-exit(r0)
            return
        L5:
            int r1 = r0.streamCount     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L14
            com.google.android.exoplayer2.util.Clock r1 = r0.clock     // Catch: java.lang.Throwable -> L12
            long r1 = r1.elapsedRealtime()     // Catch: java.lang.Throwable -> L12
            r0.sampleStartTimeMs = r1     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r1 = move-exception
            goto L1c
        L14:
            int r1 = r0.streamCount     // Catch: java.lang.Throwable -> L12
            int r1 = r1 + 1
            r0.streamCount = r1     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            return
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r1
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void removeEventListener(com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r1) {
            r0 = this;
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.upstream.BandwidthMeter$EventListener> r0 = r0.eventDispatcher
            r0.removeListener(r1)
            return
    }

    public synchronized void setNetworkTypeOverride(int r1) {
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
