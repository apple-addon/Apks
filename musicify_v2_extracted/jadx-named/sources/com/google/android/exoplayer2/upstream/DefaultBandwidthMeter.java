package com.google.android.exoplayer2.upstream;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.apple.android.music.mediaapi.models.TypesKt;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.EventDispatcher;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.SlidingPercentile;
import com.google.android.exoplayer2.util.Util;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {
    private static final int BYTES_TRANSFERRED_FOR_ESTIMATE = 524288;
    public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000;
    public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 2000;
    private static final int ELAPSED_MILLIS_FOR_ESTIMATE = 2000;
    private static final String TAG = "DefaultBandwidthMeter";
    private static DefaultBandwidthMeter singletonInstance;
    private long bitrateEstimate;
    private final Clock clock;
    private final Context context;
    private final EventDispatcher<BandwidthMeter.EventListener> eventDispatcher;
    private final SparseArray<Long> initialBitrateEstimates;
    private long lastReportedBitrateEstimate;
    private int networkType;
    private int networkTypeOverride;
    private boolean networkTypeOverrideSet;
    private long sampleBytesTransferred;
    private long sampleStartTimeMs;
    private final SlidingPercentile slidingPercentile;
    private int streamCount;
    private long totalBytesTransferred;
    private long totalElapsedTimeMs;
    public static final Map<String, int[]> DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS = createInitialBitrateCountryGroupAssignment();
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = {5700000, 3500000, 2000000, 1100000, 470000};
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = {200000, 148000, 132000, 115000, 95000};
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = {2200000, 1300000, 970000, 810000, 490000};
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = {5300000, 3200000, 2000000, 1400000, 690000};

    /* JADX INFO: compiled from: MusicApp */
    public static class ConnectivityActionReceiver extends BroadcastReceiver {
        private static ConnectivityActionReceiver staticInstance;
        private final Handler mainHandler = new Handler(Looper.getMainLooper());
        private final ArrayList<WeakReference<DefaultBandwidthMeter>> bandwidthMeters = new ArrayList<>();

        private ConnectivityActionReceiver() {
        }

        public static synchronized ConnectivityActionReceiver getInstance(Context context) {
            try {
                if (staticInstance == null) {
                    staticInstance = new ConnectivityActionReceiver();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    context.registerReceiver(staticInstance, intentFilter);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return staticInstance;
        }

        private void removeClearedReferences() {
            for (int size = this.bandwidthMeters.size() - 1; size >= 0; size--) {
                if (this.bandwidthMeters.get(size).get() == null) {
                    this.bandwidthMeters.remove(size);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: updateBandwidthMeter, reason: merged with bridge method [inline-methods] */
        public void lambda$register$0(DefaultBandwidthMeter defaultBandwidthMeter) throws Throwable {
            defaultBandwidthMeter.onConnectivityAction();
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            removeClearedReferences();
            for (int i10 = 0; i10 < this.bandwidthMeters.size(); i10++) {
                DefaultBandwidthMeter defaultBandwidthMeter = this.bandwidthMeters.get(i10).get();
                if (defaultBandwidthMeter != null) {
                    lambda$register$0(defaultBandwidthMeter);
                }
            }
        }

        public synchronized void register(final DefaultBandwidthMeter defaultBandwidthMeter) {
            removeClearedReferences();
            this.bandwidthMeters.add(new WeakReference<>(defaultBandwidthMeter));
            this.mainHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.b
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f54017a.lambda$register$0(defaultBandwidthMeter);
                }
            });
        }
    }

    private static Map<String, int[]> createInitialBitrateCountryGroupAssignment() {
        HashMap map = new HashMap();
        map.put("AD", new int[]{1, 1, 0, 0});
        map.put("AE", new int[]{1, 4, 4, 4});
        map.put("AF", new int[]{4, 4, 3, 3});
        map.put("AG", new int[]{3, 1, 0, 1});
        map.put("AI", new int[]{1, 0, 0, 3});
        map.put("AL", new int[]{1, 2, 0, 1});
        map.put("AM", new int[]{2, 2, 2, 2});
        map.put("AO", new int[]{3, 4, 2, 0});
        map.put("AR", new int[]{2, 3, 2, 2});
        map.put("AS", new int[]{3, 0, 4, 2});
        map.put("AT", new int[]{0, 3, 0, 0});
        map.put("AU", new int[]{0, 3, 0, 1});
        map.put("AW", new int[]{1, 1, 0, 3});
        map.put("AX", new int[]{0, 3, 0, 2});
        map.put("AZ", new int[]{3, 3, 3, 3});
        map.put("BA", new int[]{1, 1, 0, 1});
        map.put("BB", new int[]{0, 2, 0, 0});
        map.put("BD", new int[]{2, 1, 3, 3});
        map.put("BE", new int[]{0, 0, 0, 1});
        map.put("BF", new int[]{4, 4, 4, 1});
        map.put("BG", new int[]{0, 1, 0, 0});
        map.put("BH", new int[]{2, 1, 3, 4});
        map.put("BI", new int[]{4, 4, 4, 4});
        map.put("BJ", new int[]{4, 4, 4, 4});
        map.put("BL", new int[]{1, 0, 2, 2});
        map.put("BM", new int[]{1, 2, 0, 0});
        map.put("BN", new int[]{4, 1, 3, 2});
        map.put("BO", new int[]{1, 2, 3, 2});
        map.put("BQ", new int[]{1, 1, 2, 4});
        map.put("BR", new int[]{2, 3, 3, 2});
        map.put("BS", new int[]{2, 1, 1, 4});
        map.put("BT", new int[]{3, 0, 3, 1});
        map.put("BW", new int[]{4, 4, 1, 2});
        map.put("BY", new int[]{0, 1, 1, 2});
        map.put("BZ", new int[]{2, 2, 2, 1});
        map.put("CA", new int[]{0, 3, 1, 3});
        map.put("CD", new int[]{4, 4, 2, 2});
        map.put("CF", new int[]{4, 4, 3, 0});
        map.put("CG", new int[]{3, 4, 2, 4});
        map.put("CH", new int[]{0, 0, 1, 0});
        map.put("CI", new int[]{3, 4, 3, 3});
        map.put("CK", new int[]{2, 4, 1, 0});
        map.put("CL", new int[]{1, 2, 2, 3});
        map.put("CM", new int[]{3, 4, 3, 1});
        map.put("CN", new int[]{2, 0, 2, 3});
        map.put("CO", new int[]{2, 3, 2, 2});
        map.put("CR", new int[]{2, 3, 4, 4});
        map.put("CU", new int[]{4, 4, 3, 1});
        map.put("CV", new int[]{2, 3, 1, 2});
        map.put("CW", new int[]{1, 1, 0, 0});
        map.put("CY", new int[]{1, 1, 0, 0});
        map.put("CZ", new int[]{0, 1, 0, 0});
        map.put("DE", new int[]{0, 1, 1, 3});
        map.put("DJ", new int[]{4, 3, 4, 1});
        map.put("DK", new int[]{0, 0, 1, 1});
        map.put("DM", new int[]{1, 0, 1, 3});
        map.put("DO", new int[]{3, 3, 4, 4});
        map.put("DZ", new int[]{3, 3, 4, 4});
        map.put("EC", new int[]{2, 3, 4, 3});
        map.put("EE", new int[]{0, 1, 0, 0});
        map.put("EG", new int[]{3, 4, 2, 2});
        map.put("EH", new int[]{2, 0, 3, 3});
        map.put("ER", new int[]{4, 2, 2, 0});
        map.put("ES", new int[]{0, 1, 1, 1});
        map.put("ET", new int[]{4, 4, 4, 0});
        map.put("FI", new int[]{0, 0, 1, 0});
        map.put("FJ", new int[]{3, 0, 3, 3});
        map.put("FK", new int[]{3, 4, 2, 2});
        map.put("FM", new int[]{4, 0, 4, 0});
        map.put("FO", new int[]{0, 0, 0, 0});
        map.put("FR", new int[]{1, 0, 3, 1});
        map.put("GA", new int[]{3, 3, 2, 2});
        map.put("GB", new int[]{0, 1, 3, 3});
        map.put("GD", new int[]{2, 0, 4, 4});
        map.put("GE", new int[]{1, 1, 1, 4});
        map.put("GF", new int[]{2, 3, 4, 4});
        map.put("GG", new int[]{0, 1, 0, 0});
        map.put("GH", new int[]{3, 3, 2, 2});
        map.put("GI", new int[]{0, 0, 0, 1});
        map.put("GL", new int[]{2, 2, 0, 2});
        map.put("GM", new int[]{4, 4, 3, 4});
        map.put("GN", new int[]{3, 4, 4, 2});
        map.put("GP", new int[]{2, 1, 1, 4});
        map.put("GQ", new int[]{4, 4, 3, 0});
        map.put("GR", new int[]{1, 1, 0, 2});
        map.put("GT", new int[]{3, 3, 3, 3});
        map.put("GU", new int[]{1, 2, 4, 4});
        map.put("GW", new int[]{4, 4, 4, 1});
        map.put("GY", new int[]{3, 2, 1, 1});
        map.put("HK", new int[]{0, 2, 3, 4});
        map.put("HN", new int[]{3, 2, 3, 2});
        map.put("HR", new int[]{1, 1, 0, 1});
        map.put("HT", new int[]{4, 4, 4, 4});
        map.put("HU", new int[]{0, 1, 0, 0});
        map.put("ID", new int[]{3, 2, 3, 4});
        map.put("IE", new int[]{1, 0, 1, 1});
        map.put("IL", new int[]{0, 0, 2, 3});
        map.put("IM", new int[]{0, 0, 0, 1});
        map.put("IN", new int[]{2, 2, 4, 4});
        map.put("IO", new int[]{4, 2, 2, 2});
        map.put("IQ", new int[]{3, 3, 4, 2});
        map.put("IR", new int[]{3, 0, 2, 2});
        map.put("IS", new int[]{0, 1, 0, 0});
        map.put("IT", new int[]{1, 0, 1, 2});
        map.put("JE", new int[]{1, 0, 0, 1});
        map.put("JM", new int[]{2, 3, 3, 1});
        map.put("JO", new int[]{1, 2, 1, 2});
        map.put("JP", new int[]{0, 2, 1, 1});
        map.put("KE", new int[]{3, 4, 4, 3});
        map.put("KG", new int[]{1, 1, 2, 2});
        map.put("KH", new int[]{1, 0, 4, 4});
        map.put("KI", new int[]{4, 4, 4, 4});
        map.put("KM", new int[]{4, 3, 2, 3});
        map.put("KN", new int[]{1, 0, 1, 3});
        map.put("KP", new int[]{4, 2, 4, 2});
        map.put("KR", new int[]{0, 1, 1, 1});
        map.put("KW", new int[]{2, 3, 1, 1});
        map.put("KY", new int[]{1, 1, 0, 1});
        map.put("KZ", new int[]{1, 2, 2, 3});
        map.put("LA", new int[]{2, 2, 1, 1});
        map.put("LB", new int[]{3, 2, 0, 0});
        map.put("LC", new int[]{1, 1, 0, 0});
        map.put("LI", new int[]{0, 0, 2, 4});
        map.put("LK", new int[]{2, 1, 2, 3});
        map.put("LR", new int[]{3, 4, 3, 1});
        map.put("LS", new int[]{3, 3, 2, 0});
        map.put("LT", new int[]{0, 0, 0, 0});
        map.put("LU", new int[]{0, 0, 0, 0});
        map.put("LV", new int[]{0, 0, 0, 0});
        map.put("LY", new int[]{4, 4, 4, 4});
        map.put("MA", new int[]{2, 1, 2, 1});
        map.put("MC", new int[]{0, 0, 0, 1});
        map.put("MD", new int[]{1, 1, 0, 0});
        map.put("ME", new int[]{1, 2, 1, 2});
        map.put("MF", new int[]{1, 1, 1, 1});
        map.put("MG", new int[]{3, 4, 2, 2});
        map.put("MH", new int[]{4, 0, 2, 4});
        map.put("MK", new int[]{1, 0, 0, 0});
        map.put("ML", new int[]{4, 4, 2, 0});
        map.put("MM", new int[]{3, 3, 1, 2});
        map.put("MN", new int[]{2, 3, 2, 3});
        map.put("MO", new int[]{0, 0, 4, 4});
        map.put("MP", new int[]{0, 2, 4, 4});
        map.put("MQ", new int[]{2, 1, 1, 4});
        map.put("MR", new int[]{4, 2, 4, 2});
        map.put("MS", new int[]{1, 2, 3, 3});
        map.put("MT", new int[]{0, 1, 0, 0});
        map.put("MU", new int[]{2, 2, 3, 4});
        map.put("MV", new int[]{4, 3, 0, 2});
        map.put("MW", new int[]{3, 2, 1, 0});
        map.put("MX", new int[]{2, 4, 4, 3});
        map.put("MY", new int[]{2, 2, 3, 3});
        map.put("MZ", new int[]{3, 3, 2, 1});
        map.put(TypesKt.NO_RELATIONSHIP_TYPE, new int[]{3, 3, 2, 1});
        map.put("NC", new int[]{2, 0, 3, 3});
        map.put("NE", new int[]{4, 4, 4, 3});
        map.put("NF", new int[]{1, 2, 2, 2});
        map.put("NG", new int[]{3, 4, 3, 1});
        map.put("NI", new int[]{3, 3, 4, 4});
        map.put("NL", new int[]{0, 2, 3, 3});
        map.put("NO", new int[]{0, 1, 1, 0});
        map.put("NP", new int[]{2, 2, 2, 2});
        map.put("NR", new int[]{4, 0, 3, 1});
        map.put("NZ", new int[]{0, 0, 1, 2});
        map.put("OM", new int[]{3, 2, 1, 3});
        map.put("PA", new int[]{1, 3, 3, 4});
        map.put("PE", new int[]{2, 3, 4, 4});
        map.put("PF", new int[]{2, 2, 0, 1});
        map.put("PG", new int[]{4, 3, 3, 1});
        map.put("PH", new int[]{3, 0, 3, 4});
        map.put("PK", new int[]{3, 3, 3, 3});
        map.put("PL", new int[]{1, 0, 1, 3});
        map.put("PM", new int[]{0, 2, 2, 0});
        map.put("PR", new int[]{1, 2, 3, 3});
        map.put("PS", new int[]{3, 3, 2, 4});
        map.put("PT", new int[]{1, 1, 0, 0});
        map.put("PW", new int[]{2, 1, 2, 0});
        map.put("PY", new int[]{2, 0, 2, 3});
        map.put("QA", new int[]{2, 2, 1, 2});
        map.put("RE", new int[]{1, 0, 2, 2});
        map.put("RO", new int[]{0, 1, 1, 2});
        map.put("RS", new int[]{1, 2, 0, 0});
        map.put("RU", new int[]{0, 1, 1, 1});
        map.put("RW", new int[]{4, 4, 2, 4});
        map.put("SA", new int[]{2, 2, 2, 1});
        map.put("SB", new int[]{4, 4, 3, 0});
        map.put("SC", new int[]{4, 2, 0, 1});
        map.put("SD", new int[]{4, 4, 4, 3});
        map.put("SE", new int[]{0, 1, 0, 0});
        map.put("SG", new int[]{0, 2, 3, 3});
        map.put("SH", new int[]{4, 4, 2, 3});
        map.put("SI", new int[]{0, 0, 0, 0});
        map.put("SJ", new int[]{2, 0, 2, 4});
        map.put("SK", new int[]{0, 1, 0, 0});
        map.put("SL", new int[]{4, 3, 3, 3});
        map.put("SM", new int[]{0, 0, 2, 4});
        map.put("SN", new int[]{3, 4, 4, 2});
        map.put("SO", new int[]{3, 4, 4, 3});
        map.put("SR", new int[]{2, 2, 1, 0});
        map.put("SS", new int[]{4, 3, 4, 3});
        map.put("ST", new int[]{3, 4, 2, 2});
        map.put("SV", new int[]{2, 3, 3, 4});
        map.put("SX", new int[]{2, 4, 1, 0});
        map.put("SY", new int[]{4, 3, 2, 1});
        map.put("SZ", new int[]{4, 4, 3, 4});
        map.put("TC", new int[]{1, 2, 1, 1});
        map.put("TD", new int[]{4, 4, 4, 2});
        map.put("TG", new int[]{3, 3, 1, 0});
        map.put("TH", new int[]{1, 3, 4, 4});
        map.put("TJ", new int[]{4, 4, 4, 4});
        map.put("TL", new int[]{4, 2, 4, 4});
        map.put("TM", new int[]{4, 1, 2, 2});
        map.put("TN", new int[]{2, 2, 1, 2});
        map.put("TO", new int[]{3, 3, 3, 1});
        map.put("TR", new int[]{2, 2, 1, 2});
        map.put("TT", new int[]{1, 3, 1, 2});
        map.put("TV", new int[]{4, 2, 2, 4});
        map.put("TW", new int[]{0, 0, 0, 0});
        map.put("TZ", new int[]{3, 3, 4, 3});
        map.put("UA", new int[]{0, 2, 1, 2});
        map.put("UG", new int[]{4, 3, 3, 2});
        map.put("US", new int[]{1, 1, 3, 3});
        map.put("UY", new int[]{2, 2, 1, 1});
        map.put("UZ", new int[]{2, 2, 2, 2});
        map.put("VA", new int[]{1, 2, 4, 2});
        map.put("VC", new int[]{2, 0, 2, 4});
        map.put("VE", new int[]{4, 4, 4, 3});
        map.put("VG", new int[]{3, 0, 1, 3});
        map.put("VI", new int[]{1, 1, 4, 4});
        map.put("VN", new int[]{0, 2, 4, 4});
        map.put("VU", new int[]{4, 1, 3, 1});
        map.put("WS", new int[]{3, 3, 3, 2});
        map.put("XK", new int[]{1, 2, 1, 0});
        map.put("YE", new int[]{4, 4, 4, 3});
        map.put("YT", new int[]{2, 2, 2, 3});
        map.put("ZA", new int[]{2, 4, 2, 2});
        map.put("ZM", new int[]{3, 2, 2, 1});
        map.put("ZW", new int[]{3, 3, 2, 1});
        return Collections.unmodifiableMap(map);
    }

    private long getInitialBitrateEstimateForNetworkType(int i10) {
        Long l = this.initialBitrateEstimates.get(i10);
        if (l == null) {
            l = this.initialBitrateEstimates.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    public static synchronized DefaultBandwidthMeter getSingletonInstance(Context context) {
        try {
            if (singletonInstance == null) {
                singletonInstance = new Builder(context).build();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return singletonInstance;
    }

    private void maybeNotifyBandwidthSample(final int i10, final long j10, final long j11) {
        if (i10 == 0 && j10 == 0 && j11 == this.lastReportedBitrateEstimate) {
            return;
        }
        this.lastReportedBitrateEstimate = j11;
        this.eventDispatcher.dispatch(new EventDispatcher.Event() { // from class: com.google.android.exoplayer2.upstream.a
            @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
            public final void sendTo(Object obj) {
                ((BandwidthMeter.EventListener) obj).onBandwidthSample(i10, j10, j11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onConnectivityAction() throws Throwable {
        int networkType;
        try {
            try {
                if (this.networkTypeOverrideSet) {
                    networkType = this.networkTypeOverride;
                } else {
                    Context context = this.context;
                    networkType = context == null ? 0 : Util.getNetworkType(context);
                }
                if (this.networkType == networkType) {
                    return;
                }
                this.networkType = networkType;
                if (networkType == 1 || networkType == 0 || networkType == 8) {
                    return;
                }
                this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(networkType);
                long jElapsedRealtime = this.clock.elapsedRealtime();
                maybeNotifyBandwidthSample(this.streamCount > 0 ? (int) (jElapsedRealtime - this.sampleStartTimeMs) : 0, this.sampleBytesTransferred, this.bitrateEstimate);
                this.sampleStartTimeMs = jElapsedRealtime;
                this.sampleBytesTransferred = 0L;
                this.totalBytesTransferred = 0L;
                this.totalElapsedTimeMs = 0L;
                this.slidingPercentile.reset();
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void addEventListener(Handler handler, BandwidthMeter.EventListener eventListener) {
        this.eventDispatcher.addListener(handler, eventListener);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        return this.bitrateEstimate;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onBytesTransferred(DataSource dataSource, DataSpec dataSpec, boolean z10, int i10) {
        if (z10) {
            this.sampleBytesTransferred += (long) i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferEnd(DataSource dataSource, DataSpec dataSpec, boolean z10) throws Throwable {
        Throwable th2;
        String string;
        DefaultBandwidthMeter defaultBandwidthMeter;
        try {
            if (z10) {
                try {
                    String str = TAG;
                    StringBuilder sb2 = new StringBuilder("streamCount = ");
                    sb2.append(this.streamCount);
                    sb2.append(" source = ");
                    if (dataSource != null) {
                        try {
                            if (dataSource.getUri() != null) {
                                string = dataSource.getUri().toString();
                            } else {
                                string = "null";
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    } else {
                        string = "null";
                    }
                    sb2.append(string);
                    Log.m20254i(str, sb2.toString());
                    Thread.dumpStack();
                    long jElapsedRealtime = this.clock.elapsedRealtime();
                    int i10 = (int) (jElapsedRealtime - this.sampleStartTimeMs);
                    this.totalElapsedTimeMs += (long) i10;
                    long j10 = this.totalBytesTransferred;
                    long j11 = this.sampleBytesTransferred;
                    this.totalBytesTransferred = j10 + j11;
                    if (i10 > 0) {
                        this.slidingPercentile.addSample((int) Math.sqrt(j11), (j11 * 8000.0f) / i10);
                        if (this.totalElapsedTimeMs >= AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS || this.totalBytesTransferred >= 524288) {
                            this.bitrateEstimate = (long) this.slidingPercentile.getPercentile(0.5f);
                        }
                        defaultBandwidthMeter = this;
                        defaultBandwidthMeter.maybeNotifyBandwidthSample(i10, this.sampleBytesTransferred, this.bitrateEstimate);
                        defaultBandwidthMeter.sampleStartTimeMs = jElapsedRealtime;
                        defaultBandwidthMeter.sampleBytesTransferred = 0L;
                    } else {
                        defaultBandwidthMeter = this;
                    }
                    defaultBandwidthMeter.streamCount--;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferStart(DataSource dataSource, DataSpec dataSpec, boolean z10) {
        if (z10) {
            try {
                if (this.streamCount == 0) {
                    this.sampleStartTimeMs = this.clock.elapsedRealtime();
                }
                this.streamCount++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void removeEventListener(BandwidthMeter.EventListener eventListener) {
        this.eventDispatcher.removeListener(eventListener);
    }

    public synchronized void setNetworkTypeOverride(int i10) {
        this.networkTypeOverride = i10;
        this.networkTypeOverrideSet = true;
        onConnectivityAction();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private Clock clock;
        private final Context context;
        private SparseArray<Long> initialBitrateEstimates;
        private boolean resetOnNetworkTypeChange;
        private int slidingWindowMaxWeight;

        public Builder(Context context) {
            this.context = context == null ? null : context.getApplicationContext();
            this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Util.getCountryCode(context));
            this.slidingWindowMaxWeight = 2000;
            this.clock = Clock.DEFAULT;
            this.resetOnNetworkTypeChange = true;
        }

        private static int[] getCountryGroupIndices(String str) {
            int[] iArr = DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS.get(str);
            return iArr == null ? new int[]{2, 2, 2, 2} : iArr;
        }

        private static SparseArray<Long> getInitialBitrateEstimatesForCountry(String str) {
            int[] countryGroupIndices = getCountryGroupIndices(str);
            SparseArray<Long> sparseArray = new SparseArray<>(6);
            sparseArray.append(0, 1000000L);
            long[] jArr = DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI;
            sparseArray.append(2, Long.valueOf(jArr[countryGroupIndices[0]]));
            sparseArray.append(3, Long.valueOf(DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G[countryGroupIndices[1]]));
            sparseArray.append(4, Long.valueOf(DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G[countryGroupIndices[2]]));
            sparseArray.append(5, Long.valueOf(DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G[countryGroupIndices[3]]));
            sparseArray.append(7, Long.valueOf(jArr[countryGroupIndices[0]]));
            sparseArray.append(9, Long.valueOf(jArr[countryGroupIndices[0]]));
            return sparseArray;
        }

        public DefaultBandwidthMeter build() {
            return new DefaultBandwidthMeter(this.context, this.initialBitrateEstimates, this.slidingWindowMaxWeight, this.clock, this.resetOnNetworkTypeChange);
        }

        public Builder setClock(Clock clock) {
            this.clock = clock;
            return this;
        }

        public Builder setInitialBitrateEstimate(long j10) {
            for (int i10 = 0; i10 < this.initialBitrateEstimates.size(); i10++) {
                this.initialBitrateEstimates.setValueAt(i10, Long.valueOf(j10));
            }
            return this;
        }

        public Builder setResetOnNetworkTypeChange(boolean z10) {
            this.resetOnNetworkTypeChange = z10;
            return this;
        }

        public Builder setSlidingWindowMaxWeight(int i10) {
            this.slidingWindowMaxWeight = i10;
            return this;
        }

        public Builder setInitialBitrateEstimate(int i10, long j10) {
            this.initialBitrateEstimates.put(i10, Long.valueOf(j10));
            return this;
        }

        public Builder setInitialBitrateEstimate(String str) {
            this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Util.toUpperInvariant(str));
            return this;
        }
    }

    @Deprecated
    public DefaultBandwidthMeter() {
        this(null, new SparseArray(), 2000, Clock.DEFAULT, false);
    }

    private DefaultBandwidthMeter(Context context, SparseArray<Long> sparseArray, int i10, Clock clock, boolean z10) {
        this.context = context == null ? null : context.getApplicationContext();
        this.initialBitrateEstimates = sparseArray;
        this.eventDispatcher = new EventDispatcher<>();
        this.slidingPercentile = new SlidingPercentile(i10);
        this.clock = clock;
        int networkType = context == null ? 0 : Util.getNetworkType(context);
        this.networkType = networkType;
        this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(networkType);
        if (context == null || !z10) {
            return;
        }
        ConnectivityActionReceiver.getInstance(context).register(this);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public TransferListener getTransferListener() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(DataSource dataSource, DataSpec dataSpec, boolean z10) {
    }
}
