package com.apple.android.music.playback.player;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import bi.C10056H;
import com.apple.android.music.mediaapi.models.TypesKt;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.EventDispatcher;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.SlidingPercentile;
import com.google.android.exoplayer2.util.Util;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;
import p149Gj.C1708A;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0003;<=B5\b\u0002\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0005J\b\u0010\"\u001a\u00020\u0006H\u0016J\n\u0010#\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0010H\u0016J\u0010\u0010(\u001a\u00020!2\u0006\u0010'\u001a\u00020\u0010H\u0016J \u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bH\u0016J \u0010/\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bH\u0016J(\u00100\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0005H\u0016J \u00102\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bH\u0016J\u0010\u00103\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u00020!H\u0002J \u00107\u001a\u00020!2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010:\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u0005X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u0005X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u001f\u0010\u0018¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;", "Lcom/google/android/exoplayer2/upstream/BandwidthMeter;", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "initialBitrateEstimates", "", "", "", "maxWeight", "clock", "Lcom/google/android/exoplayer2/util/Clock;", "resetOnNetworkTypeChange", "", "<init>", "(Ljava/util/Map;ILcom/google/android/exoplayer2/util/Clock;Z)V", "eventDispatcher", "Lcom/google/android/exoplayer2/util/EventDispatcher;", "Lcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;", "slidingPercentile", "Lcom/google/android/exoplayer2/util/SlidingPercentile;", "streamCount", "sampleStartTimeMs", "sampleBytesTransferred", "networkType", "getNetworkType$annotations", "()V", "totalElapsedTimeMs", "totalBytesTransferred", "bitrateEstimate", "lastReportedBitrateEstimate", "networkTypeOverrideSet", "networkTypeOverride", "getNetworkTypeOverride$annotations", "setNetworkTypeOverride", "", "getBitrateEstimate", "getTransferListener", "addEventListener", "eventHandler", "Landroid/os/Handler;", "eventListener", "removeEventListener", "onTransferInitializing", "source", "Lcom/google/android/exoplayer2/upstream/DataSource;", "dataSpec", "Lcom/google/android/exoplayer2/upstream/DataSpec;", "isNetwork", "onTransferStart", "onBytesTransferred", "bytes", "onTransferEnd", "updateBitrateEstimate", "tag", "", "onConnectivityAction", "maybeNotifyBandwidthSample", "elapsedMs", "bytesTransferred", "getInitialBitrateEstimateForNetworkType", "Builder", "ConnectivityActionReceiver", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MovingAverageBandwidthMeter implements BandwidthMeter, TransferListener {
    private static final int BYTES_TRANSFERRED_FOR_ESTIMATE = 524288;
    private static final int COUNTRY_GROUP_INDEX_2G = 1;
    private static final int COUNTRY_GROUP_INDEX_3G = 2;
    private static final int COUNTRY_GROUP_INDEX_4G = 3;
    private static final int COUNTRY_GROUP_INDEX_WIFI = 0;
    public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000;
    public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 5000;
    private static final int ELAPSED_MILLIS_FOR_ESTIMATE = 2000;
    private static MovingAverageBandwidthMeter singletonInstance;
    private long bitrateEstimate;
    private final Clock clock;
    private final EventDispatcher<BandwidthMeter.EventListener> eventDispatcher;
    private final Map<Integer, Long> initialBitrateEstimates;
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

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MovingAverageBandwidthMeter";
    private static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = {4300000, 3200000, 2400000, 1700000, 860000};
    private static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = {1500000, 980000, 750000, 520000, 290000};
    private static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = {2000000, 1300000, 1000000, 860000, 610000};
    private static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = {2500000, 1700000, 1200000, 970000, 680000};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0005H\u0002R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, m26487d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI", "", "getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI", "()[J", "DEFAULT_INITIAL_BITRATE_ESTIMATES_2G", "getDEFAULT_INITIAL_BITRATE_ESTIMATES_2G", "DEFAULT_INITIAL_BITRATE_ESTIMATES_3G", "getDEFAULT_INITIAL_BITRATE_ESTIMATES_3G", "DEFAULT_INITIAL_BITRATE_ESTIMATES_4G", "getDEFAULT_INITIAL_BITRATE_ESTIMATES_4G", "DEFAULT_INITIAL_BITRATE_ESTIMATE", "", "COUNTRY_GROUP_INDEX_WIFI", "", "COUNTRY_GROUP_INDEX_2G", "COUNTRY_GROUP_INDEX_3G", "COUNTRY_GROUP_INDEX_4G", "DEFAULT_SLIDING_WINDOW_MAX_WEIGHT", "singletonInstance", "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;", "getSingletonInstance", "ELAPSED_MILLIS_FOR_ESTIMATE", "BYTES_TRANSFERRED_FOR_ESTIMATE", "getInitialBitrateCountryGroupAssignment", "", "country", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:1002:0x0c8f, code lost:
        
            if (r3.equals("AZ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1005:0x0c98, code lost:
        
            return new int[]{4, 2, 3, 3, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:1012:0x0caf, code lost:
        
            if (r3.equals("AI") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1015:0x0cb9, code lost:
        
            if (r3.equals("AG") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1018:0x0cc2, code lost:
        
            return new int[]{2, 4, 3, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:1020:0x0cc9, code lost:
        
            if (r3.equals("AF") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1023:0x0cd2, code lost:
        
            return new int[]{4, 4, 3, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:1030:0x0ce9, code lost:
        
            if (r3.equals("AD") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1033:0x0cf3, code lost:
        
            if (r3.equals("BZ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1036:0x0cfb, code lost:
        
            return new int[]{2, 2, 2, 1, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:1043:0x0d11, code lost:
        
            if (r3.equals("BB") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1046:0x0d19, code lost:
        
            return new int[]{1, 2, 0, 0, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:1048:0x0d20, code lost:
        
            if (r3.equals("BA") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1051:0x0d28, code lost:
        
            return new int[]{1, 1, 1, 1, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:1053:0x0d2f, code lost:
        
            if (r3.equals("AX") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1056:0x0d37, code lost:
        
            return new int[]{0, 2, 2, 2, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:1063:0x0d4d, code lost:
        
            if (r3.equals("AM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:1066:0x0d55, code lost:
        
            return new int[]{2, 3, 2, 3, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x0155, code lost:
        
            if (r3.equals("YT") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:115:0x015f, code lost:
        
            if (r3.equals("YE") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x0179, code lost:
        
            if (r3.equals("WS") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x0183, code lost:
        
            if (r3.equals("WF") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:129:0x018d, code lost:
        
            if (r3.equals("VU") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:147:0x01c7, code lost:
        
            if (r3.equals("VE") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:150:0x01d1, code lost:
        
            if (r3.equals("VC") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:153:0x01db, code lost:
        
            if (r3.equals("VA") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:176:0x0225, code lost:
        
            if (r3.equals("UA") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:189:0x024f, code lost:
        
            if (r3.equals("TV") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:197:0x0269, code lost:
        
            if (r3.equals("TR") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:210:0x0293, code lost:
        
            if (r3.equals("TM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:213:0x029d, code lost:
        
            if (r3.equals("TL") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:216:0x02a7, code lost:
        
            if (r3.equals("TJ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:219:0x02b1, code lost:
        
            if (r3.equals("TH") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:227:0x02cb, code lost:
        
            if (r3.equals("TD") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:235:0x02e5, code lost:
        
            if (r3.equals("SZ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:238:0x02ef, code lost:
        
            if (r3.equals("SY") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:241:0x02f9, code lost:
        
            if (r3.equals("SX") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:254:0x0323, code lost:
        
            if (r3.equals("SS") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x003f, code lost:
        
            if (r3.equals("CI") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:272:0x035d, code lost:
        
            if (r3.equals("SM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:275:0x0367, code lost:
        
            if (r3.equals("SL") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:283:0x0381, code lost:
        
            if (r3.equals("SJ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:286:0x038b, code lost:
        
            if (r3.equals("SI") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:289:0x0395, code lost:
        
            if (r3.equals("SH") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:297:0x03af, code lost:
        
            if (r3.equals("SE") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:300:0x03b9, code lost:
        
            if (r3.equals("SD") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:303:0x03c3, code lost:
        
            if (r3.equals("SC") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:306:0x03cd, code lost:
        
            if (r3.equals("SB") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:309:0x03d6, code lost:
        
            return new int[]{4, 2, 4, 3, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:346:0x044d, code lost:
        
            if (r3.equals("PY") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        
            if (r3.equals("CG") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:354:0x0467, code lost:
        
            if (r3.equals("PT") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:367:0x0491, code lost:
        
            if (r3.equals("PM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:385:0x04cb, code lost:
        
            if (r3.equals("PG") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:398:0x04f5, code lost:
        
            if (r3.equals("PA") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:411:0x051f, code lost:
        
            if (r3.equals("NU") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:414:0x0529, code lost:
        
            if (r3.equals("NR") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:432:0x0563, code lost:
        
            if (r3.equals("NI") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:440:0x057d, code lost:
        
            if (r3.equals("NF") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:443:0x0587, code lost:
        
            if (r3.equals("NE") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:446:0x0591, code lost:
        
            if (r3.equals("NC") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:449:0x059a, code lost:
        
            return new int[]{2, 3, 3, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:456:0x05b1, code lost:
        
            if (r3.equals("MZ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:459:0x05ba, code lost:
        
            return new int[]{3, 1, 2, 2, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:486:0x0611, code lost:
        
            if (r3.equals("MT") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:489:0x061b, code lost:
        
            if (r3.equals("MS") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:492:0x0625, code lost:
        
            if (r3.equals("MR") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:500:0x063f, code lost:
        
            if (r3.equals("MP") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:503:0x0648, code lost:
        
            return new int[]{1, 2, 2, 2, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:515:0x066f, code lost:
        
            if (r3.equals("MM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:518:0x0679, code lost:
        
            if (r3.equals("ML") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:526:0x0693, code lost:
        
            if (r3.equals("MH") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:529:0x069c, code lost:
        
            return new int[]{4, 2, 2, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:531:0x06a3, code lost:
        
            if (r3.equals("MG") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:549:0x06dd, code lost:
        
            if (r3.equals("MC") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:557:0x06f7, code lost:
        
            if (r3.equals("LY") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:560:0x0701, code lost:
        
            if (r3.equals("LV") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:573:0x072b, code lost:
        
            if (r3.equals("LS") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:576:0x0734, code lost:
        
            return new int[]{4, 3, 3, 3, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:578:0x073b, code lost:
        
            if (r3.equals("LR") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00a3, code lost:
        
            if (r3.equals("BQ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:581:0x0745, code lost:
        
            if (r3.equals("LK") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:584:0x074e, code lost:
        
            return new int[]{3, 2, 3, 3, 4, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:586:0x0755, code lost:
        
            if (r3.equals("LI") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:609:0x079f, code lost:
        
            if (r3.equals("KY") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:612:0x07a9, code lost:
        
            if (r3.equals("KW") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:620:0x07c3, code lost:
        
            if (r3.equals("KN") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:623:0x07cd, code lost:
        
            if (r3.equals("KM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:626:0x07d6, code lost:
        
            return new int[]{4, 3, 3, 2, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:628:0x07dd, code lost:
        
            if (r3.equals("KI") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:651:0x0827, code lost:
        
            if (r3.equals("JO") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:659:0x0841, code lost:
        
            if (r3.equals("JE") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:667:0x085b, code lost:
        
            if (r3.equals("IS") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:690:0x08a5, code lost:
        
            if (r3.equals("IM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:708:0x08df, code lost:
        
            if (r3.equals("HU") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:711:0x08e9, code lost:
        
            if (r3.equals("HT") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:714:0x08f3, code lost:
        
            if (r3.equals("HR") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:717:0x08fc, code lost:
        
            return new int[]{1, 0, 0, 0, 0, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:749:0x0963, code lost:
        
            if (r3.equals("GQ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x00dd, code lost:
        
            if (r3.equals("BL") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:762:0x098d, code lost:
        
            if (r3.equals("GM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:765:0x0996, code lost:
        
            return new int[]{4, 3, 2, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:767:0x099d, code lost:
        
            if (r3.equals("GL") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:770:0x09a6, code lost:
        
            return new int[]{1, 2, 2, 0, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:772:0x09ad, code lost:
        
            if (r3.equals("GI") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:775:0x09b6, code lost:
        
            return new int[]{0, 2, 0, 1, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:827:0x0a5d, code lost:
        
            if (r3.equals("FK") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:830:0x0a66, code lost:
        
            return new int[]{3, 2, 2, 2, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x00f7, code lost:
        
            if (r3.equals("AT") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:852:0x0aad, code lost:
        
            if (r3.equals("ER") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:855:0x0ab6, code lost:
        
            return new int[]{4, 2, 2, 2, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:857:0x0abd, code lost:
        
            if (r3.equals("EG") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:860:0x0ac6, code lost:
        
            return new int[]{3, 4, 3, 3, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:862:0x0acd, code lost:
        
            if (r3.equals("EE") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:865:0x0ad6, code lost:
        
            return new int[]{0, 0, 0, 0, 0, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:872:0x0aed, code lost:
        
            if (r3.equals("DZ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:875:0x0af6, code lost:
        
            return new int[]{3, 3, 4, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:877:0x0afd, code lost:
        
            if (r3.equals("DO") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:880:0x0b06, code lost:
        
            return new int[]{3, 4, 4, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:882:0x0b0d, code lost:
        
            if (r3.equals("DM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:890:0x0b27, code lost:
        
            if (r3.equals("DJ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:908:0x0b61, code lost:
        
            if (r3.equals("CX") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:911:0x0b6b, code lost:
        
            if (r3.equals("CW") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:919:0x0b85, code lost:
        
            if (r3.equals("CU") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:922:0x0b8e, code lost:
        
            return new int[]{4, 2, 4, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:924:0x0b95, code lost:
        
            if (r3.equals("CR") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:927:0x0b9e, code lost:
        
            return new int[]{2, 4, 4, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:939:0x0bc5, code lost:
        
            if (r3.equals("CM") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:942:0x0bce, code lost:
        
            return new int[]{4, 3, 3, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:944:0x0bd5, code lost:
        
            if (r3.equals("CL") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:947:0x0bde, code lost:
        
            return new int[]{0, 1, 2, 2, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:949:0x0be5, code lost:
        
            if (r3.equals("CK") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:952:0x0bef, code lost:
        
            if (r3.equals("CD") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:955:0x0bf8, code lost:
        
            return new int[]{3, 3, 2, 2, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:957:0x0bff, code lost:
        
            if (r3.equals("CA") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:960:0x0c08, code lost:
        
            return new int[]{0, 2, 1, 2, 3, 3};
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0121, code lost:
        
            if (r3.equals("AQ") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:972:0x0c2f, code lost:
        
            if (r3.equals("BI") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:975:0x0c38, code lost:
        
            return new int[]{4, 4, 4, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:982:0x0c4f, code lost:
        
            if (r3.equals("BG") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:985:0x0c58, code lost:
        
            return new int[]{0, 0, 0, 0, 1, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:987:0x0c5f, code lost:
        
            if (r3.equals("BF") == false) goto L1069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:990:0x0c68, code lost:
        
            return new int[]{4, 3, 4, 4, 2, 2};
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x012b, code lost:
        
            if (r3.equals("ZW") == false) goto L1069;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int[] getInitialBitrateCountryGroupAssignment(String country) {
            int iHashCode = country.hashCode();
            if (iHashCode != 2091) {
                if (iHashCode != 2092) {
                    if (iHashCode != 2102) {
                        if (iHashCode != 2103) {
                            if (iHashCode != 2111) {
                                if (iHashCode != 2112) {
                                    if (iHashCode != 2135) {
                                        if (iHashCode != 2136) {
                                            switch (iHashCode) {
                                                case 2083:
                                                    break;
                                                case 2084:
                                                    if (country.equals("AE")) {
                                                        return new int[]{1, 4, 2, 3, 4, 1};
                                                    }
                                                    break;
                                                case 2085:
                                                    break;
                                                case 2086:
                                                    break;
                                                default:
                                                    switch (iHashCode) {
                                                        case 2088:
                                                            break;
                                                        case 2094:
                                                            if (country.equals("AO")) {
                                                                return new int[]{3, 4, 4, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2105:
                                                            break;
                                                        case 2114:
                                                            if (country.equals("BD")) {
                                                                return new int[]{2, 1, 3, 2, 4, 2};
                                                            }
                                                            break;
                                                        case 2115:
                                                            if (country.equals("BE")) {
                                                                return new int[]{0, 0, 1, 0, 1, 2};
                                                            }
                                                            break;
                                                        case 2116:
                                                            break;
                                                        case 2117:
                                                            break;
                                                        case 2118:
                                                            if (country.equals("BH")) {
                                                                return new int[]{1, 3, 1, 3, 4, 2};
                                                            }
                                                            break;
                                                        case 2119:
                                                            break;
                                                        case 2120:
                                                            if (country.equals("BJ")) {
                                                                return new int[]{4, 4, 2, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2133:
                                                            if (country.equals("BW")) {
                                                                return new int[]{3, 2, 1, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2142:
                                                            break;
                                                        case 2145:
                                                            break;
                                                        case 2152:
                                                            break;
                                                        case 2153:
                                                            break;
                                                        case 2154:
                                                            break;
                                                        case 2155:
                                                            if (country.equals("CN")) {
                                                                return new int[]{2, 0, 1, 1, 3, 1};
                                                            }
                                                            break;
                                                        case 2156:
                                                            if (country.equals("CO")) {
                                                                return new int[]{2, 3, 3, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2159:
                                                            break;
                                                        case 2162:
                                                            break;
                                                        case 2163:
                                                            if (country.equals("CV")) {
                                                                return new int[]{2, 3, 0, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2164:
                                                            break;
                                                        case 2165:
                                                            break;
                                                        case 2166:
                                                            if (country.equals("CY")) {
                                                                return new int[]{1, 0, 1, 0, 0, 2};
                                                            }
                                                            break;
                                                        case 2167:
                                                            if (country.equals("CZ")) {
                                                                return new int[]{0, 0, 2, 0, 1, 2};
                                                            }
                                                            break;
                                                        case 2177:
                                                            if (country.equals("DE")) {
                                                                return new int[]{0, 1, 4, 2, 2, 1};
                                                            }
                                                            break;
                                                        case 2182:
                                                            break;
                                                        case 2183:
                                                            if (country.equals("DK")) {
                                                                return new int[]{0, 0, 2, 0, 0, 2};
                                                            }
                                                            break;
                                                        case 2185:
                                                            break;
                                                        case 2187:
                                                            break;
                                                        case 2198:
                                                            break;
                                                        case 2206:
                                                            if (country.equals("EC")) {
                                                                return new int[]{1, 3, 2, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2208:
                                                            break;
                                                        case 2210:
                                                            break;
                                                        case 2221:
                                                            break;
                                                        case 2222:
                                                            if (country.equals("ES")) {
                                                                return new int[]{0, 0, 0, 0, 1, 0};
                                                            }
                                                            break;
                                                        case 2223:
                                                            if (country.equals("ET")) {
                                                                return new int[]{4, 3, 4, 4, 4, 2};
                                                            }
                                                            break;
                                                        case 2243:
                                                            if (country.equals("FI")) {
                                                                return new int[]{0, 0, 0, 1, 0, 2};
                                                            }
                                                            break;
                                                        case 2244:
                                                            if (country.equals("FJ")) {
                                                                return new int[]{3, 2, 2, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2245:
                                                            break;
                                                        case 2247:
                                                            if (country.equals("FM")) {
                                                                return new int[]{4, 2, 4, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2249:
                                                            if (country.equals("FO")) {
                                                                return new int[]{0, 2, 2, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2252:
                                                            if (country.equals("FR")) {
                                                                return new int[]{1, 1, 1, 1, 0, 2};
                                                            }
                                                            break;
                                                        case 2266:
                                                            if (country.equals("GA")) {
                                                                return new int[]{3, 4, 0, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2267:
                                                            if (country.equals("GB")) {
                                                                return new int[]{1, 1, 3, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2269:
                                                            if (country.equals("GD")) {
                                                                return new int[]{2, 2, 0, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2270:
                                                            if (country.equals("GE")) {
                                                                return new int[]{1, 1, 0, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2271:
                                                            if (country.equals("GF")) {
                                                                return new int[]{3, 2, 3, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2272:
                                                            if (country.equals("GG")) {
                                                                return new int[]{0, 2, 1, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2273:
                                                            if (country.equals("GH")) {
                                                                return new int[]{3, 3, 3, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2274:
                                                            break;
                                                        case 2277:
                                                            break;
                                                        case 2278:
                                                            break;
                                                        case 2279:
                                                            if (country.equals("GN")) {
                                                                return new int[]{3, 4, 4, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2281:
                                                            if (country.equals("GP")) {
                                                                return new int[]{2, 1, 1, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2282:
                                                            break;
                                                        case 2283:
                                                            if (country.equals("GR")) {
                                                                return new int[]{1, 0, 0, 0, 1, 2};
                                                            }
                                                            break;
                                                        case 2285:
                                                            if (country.equals("GT")) {
                                                                return new int[]{2, 1, 2, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2286:
                                                            if (country.equals("GU")) {
                                                                return new int[]{2, 2, 4, 3, 3, 2};
                                                            }
                                                            break;
                                                        case 2288:
                                                            if (country.equals("GW")) {
                                                                return new int[]{4, 4, 1, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2290:
                                                            if (country.equals("GY")) {
                                                                return new int[]{3, 1, 1, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2307:
                                                            if (country.equals("HK")) {
                                                                return new int[]{0, 1, 0, 1, 1, 0};
                                                            }
                                                            break;
                                                        case 2314:
                                                            break;
                                                        case 2316:
                                                            break;
                                                        case 2317:
                                                            break;
                                                        case 2331:
                                                            if (country.equals("ID")) {
                                                                return new int[]{3, 1, 3, 3, 2, 4};
                                                            }
                                                            break;
                                                        case 2332:
                                                            if (country.equals("IE")) {
                                                                return new int[]{1, 1, 1, 1, 1, 2};
                                                            }
                                                            break;
                                                        case 2339:
                                                            if (country.equals("IL")) {
                                                                return new int[]{1, 2, 2, 3, 4, 2};
                                                            }
                                                            break;
                                                        case 2340:
                                                            break;
                                                        case 2341:
                                                            if (country.equals("IN")) {
                                                                return new int[]{1, 1, 3, 2, 2, 3};
                                                            }
                                                            break;
                                                        case 2342:
                                                            if (country.equals("IO")) {
                                                                return new int[]{3, 2, 2, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2344:
                                                            if (country.equals("IQ")) {
                                                                return new int[]{3, 2, 3, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2345:
                                                            if (country.equals("IR")) {
                                                                return new int[]{4, 2, 3, 3, 4, 3};
                                                            }
                                                            break;
                                                        case 2346:
                                                            break;
                                                        case 2347:
                                                            if (country.equals("IT")) {
                                                                return new int[]{0, 1, 1, 2, 1, 2};
                                                            }
                                                            break;
                                                        case 2363:
                                                            break;
                                                        case 2371:
                                                            if (country.equals("JM")) {
                                                                return new int[]{2, 4, 3, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2373:
                                                            break;
                                                        case 2374:
                                                            if (country.equals("JP")) {
                                                                return new int[]{0, 3, 2, 3, 4, 2};
                                                            }
                                                            break;
                                                        case 2394:
                                                            if (country.equals("KE")) {
                                                                return new int[]{3, 2, 1, 1, 1, 2};
                                                            }
                                                            break;
                                                        case 2396:
                                                            if (country.equals("KG")) {
                                                                return new int[]{2, 1, 1, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2397:
                                                            if (country.equals("KH")) {
                                                                return new int[]{1, 0, 4, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2398:
                                                            break;
                                                        case 2402:
                                                            break;
                                                        case 2403:
                                                            break;
                                                        case 2407:
                                                            if (country.equals("KR")) {
                                                                return new int[]{0, 2, 2, 4, 4, 4};
                                                            }
                                                            break;
                                                        case 2412:
                                                            break;
                                                        case 2414:
                                                            break;
                                                        case 2415:
                                                            if (country.equals("KZ")) {
                                                                return new int[]{2, 1, 2, 2, 3, 2};
                                                            }
                                                            break;
                                                        case 2421:
                                                            if (country.equals("LA")) {
                                                                return new int[]{1, 2, 1, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2422:
                                                            if (country.equals("LB")) {
                                                                return new int[]{3, 1, 1, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2423:
                                                            if (country.equals("LC")) {
                                                                return new int[]{2, 2, 1, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2429:
                                                            break;
                                                        case 2431:
                                                            break;
                                                        case 2438:
                                                            break;
                                                        case 2439:
                                                            break;
                                                        case 2440:
                                                            if (country.equals("LT")) {
                                                                return new int[]{0, 1, 0, 1, 0, 2};
                                                            }
                                                            break;
                                                        case 2441:
                                                            if (country.equals("LU")) {
                                                                return new int[]{4, 0, 3, 2, 1, 3};
                                                            }
                                                            break;
                                                        case 2442:
                                                            break;
                                                        case 2445:
                                                            break;
                                                        case 2452:
                                                            if (country.equals("MA")) {
                                                                return new int[]{3, 3, 1, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2454:
                                                            break;
                                                        case 2455:
                                                            if (country.equals("MD")) {
                                                                return new int[]{1, 0, 0, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2456:
                                                            if (country.equals("ME")) {
                                                                return new int[]{2, 0, 0, 1, 3, 2};
                                                            }
                                                            break;
                                                        case 2457:
                                                            if (country.equals("MF")) {
                                                                return new int[]{1, 2, 2, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2458:
                                                            break;
                                                        case 2459:
                                                            break;
                                                        case 2462:
                                                            if (country.equals("MK")) {
                                                                return new int[]{1, 0, 0, 1, 3, 2};
                                                            }
                                                            break;
                                                        case 2463:
                                                            break;
                                                        case 2464:
                                                            break;
                                                        case 2465:
                                                            if (country.equals("MN")) {
                                                                return new int[]{2, 0, 2, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2466:
                                                            if (country.equals("MO")) {
                                                                return new int[]{0, 2, 4, 4, 3, 1};
                                                            }
                                                            break;
                                                        case 2467:
                                                            break;
                                                        case 2468:
                                                            if (country.equals("MQ")) {
                                                                return new int[]{2, 1, 2, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2469:
                                                            break;
                                                        case 2470:
                                                            break;
                                                        case 2471:
                                                            break;
                                                        case 2472:
                                                            if (country.equals("MU")) {
                                                                return new int[]{3, 1, 0, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2473:
                                                            if (country.equals("MV")) {
                                                                return new int[]{3, 2, 1, 3, 4, 2};
                                                            }
                                                            break;
                                                        case 2474:
                                                            if (country.equals("MW")) {
                                                                return new int[]{3, 2, 2, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2475:
                                                            if (country.equals("MX")) {
                                                                return new int[]{2, 4, 4, 4, 3, 2};
                                                            }
                                                            break;
                                                        case 2476:
                                                            if (country.equals("MY")) {
                                                                return new int[]{1, 0, 4, 1, 1, 0};
                                                            }
                                                            break;
                                                        case 2477:
                                                            break;
                                                        case 2483:
                                                            if (country.equals(TypesKt.NO_RELATIONSHIP_TYPE)) {
                                                                return new int[]{3, 4, 3, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2485:
                                                            break;
                                                        case 2487:
                                                            break;
                                                        case 2488:
                                                            break;
                                                        case 2489:
                                                            if (country.equals("NG")) {
                                                                return new int[]{3, 4, 2, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2491:
                                                            break;
                                                        case 2494:
                                                            if (country.equals("NL")) {
                                                                return new int[]{2, 1, 4, 3, 0, 4};
                                                            }
                                                            break;
                                                        case 2497:
                                                            if (country.equals("NO")) {
                                                                return new int[]{0, 0, 3, 0, 0, 2};
                                                            }
                                                            break;
                                                        case 2498:
                                                            if (country.equals("NP")) {
                                                                return new int[]{2, 2, 4, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2500:
                                                            break;
                                                        case 2503:
                                                            break;
                                                        case 2508:
                                                            if (country.equals("NZ")) {
                                                                return new int[]{0, 0, 1, 2, 4, 2};
                                                            }
                                                            break;
                                                        case 2526:
                                                            if (country.equals("OM")) {
                                                                return new int[]{2, 3, 1, 2, 4, 2};
                                                            }
                                                            break;
                                                        case 2545:
                                                            break;
                                                        case 2549:
                                                            if (country.equals("PE")) {
                                                                return new int[]{1, 2, 4, 4, 3, 2};
                                                            }
                                                            break;
                                                        case 2550:
                                                            if (country.equals("PF")) {
                                                                return new int[]{2, 2, 3, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2551:
                                                            break;
                                                        case 2552:
                                                            if (country.equals("PH")) {
                                                                return new int[]{2, 1, 2, 3, 2, 1};
                                                            }
                                                            break;
                                                        case 2555:
                                                            if (country.equals("PK")) {
                                                                return new int[]{3, 3, 3, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2556:
                                                            if (country.equals("PL")) {
                                                                return new int[]{1, 0, 2, 2, 4, 4};
                                                            }
                                                            break;
                                                        case 2557:
                                                            break;
                                                        case 2562:
                                                            if (country.equals("PR")) {
                                                                return new int[]{2, 0, 2, 1, 2, 0};
                                                            }
                                                            break;
                                                        case 2563:
                                                            if (country.equals("PS")) {
                                                                return new int[]{3, 4, 1, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2564:
                                                            break;
                                                        case 2567:
                                                            if (country.equals("PW")) {
                                                                return new int[]{2, 2, 4, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2569:
                                                            break;
                                                        case 2576:
                                                            if (country.equals("QA")) {
                                                                return new int[]{1, 4, 4, 4, 4, 2};
                                                            }
                                                            break;
                                                        case 2611:
                                                            if (country.equals("RE")) {
                                                                return new int[]{0, 3, 2, 3, 1, 2};
                                                            }
                                                            break;
                                                        case 2621:
                                                            if (country.equals("RO")) {
                                                                return new int[]{0, 0, 1, 1, 3, 2};
                                                            }
                                                            break;
                                                        case 2625:
                                                            if (country.equals("RS")) {
                                                                return new int[]{1, 0, 0, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2627:
                                                            if (country.equals("RU")) {
                                                                return new int[]{1, 0, 0, 1, 3, 3};
                                                            }
                                                            break;
                                                        case 2629:
                                                            if (country.equals("RW")) {
                                                                return new int[]{3, 3, 2, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2638:
                                                            if (country.equals("SA")) {
                                                                return new int[]{3, 1, 1, 2, 2, 0};
                                                            }
                                                            break;
                                                        case 2639:
                                                            break;
                                                        case 2640:
                                                            break;
                                                        case 2641:
                                                            break;
                                                        case 2642:
                                                            break;
                                                        case 2644:
                                                            if (country.equals("SG")) {
                                                                return new int[]{2, 3, 3, 3, 1, 1};
                                                            }
                                                            break;
                                                        case 2645:
                                                            break;
                                                        case 2646:
                                                            break;
                                                        case 2647:
                                                            break;
                                                        case 2648:
                                                            if (country.equals("SK")) {
                                                                return new int[]{0, 1, 1, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2649:
                                                            break;
                                                        case 2650:
                                                            break;
                                                        case 2651:
                                                            if (country.equals("SN")) {
                                                                return new int[]{4, 4, 3, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2652:
                                                            if (country.equals("SO")) {
                                                                return new int[]{2, 2, 3, 4, 4, 2};
                                                            }
                                                            break;
                                                        case 2655:
                                                            if (country.equals("SR")) {
                                                                return new int[]{2, 4, 4, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2656:
                                                            break;
                                                        case 2657:
                                                            if (country.equals("ST")) {
                                                                return new int[]{2, 2, 1, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2659:
                                                            if (country.equals("SV")) {
                                                                return new int[]{2, 3, 2, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2661:
                                                            break;
                                                        case 2662:
                                                            break;
                                                        case 2663:
                                                            break;
                                                        case 2671:
                                                            if (country.equals("TC")) {
                                                                return new int[]{3, 2, 1, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2672:
                                                            break;
                                                        case 2675:
                                                            if (country.equals("TG")) {
                                                                return new int[]{3, 4, 1, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2676:
                                                            break;
                                                        case 2678:
                                                            break;
                                                        case 2680:
                                                            break;
                                                        case 2681:
                                                            break;
                                                        case 2682:
                                                            if (country.equals("TN")) {
                                                                return new int[]{3, 1, 1, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2683:
                                                            if (country.equals("TO")) {
                                                                return new int[]{3, 2, 4, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2686:
                                                            break;
                                                        case 2688:
                                                            if (country.equals("TT")) {
                                                                return new int[]{2, 4, 1, 0, 2, 2};
                                                            }
                                                            break;
                                                        case 2690:
                                                            break;
                                                        case 2691:
                                                            if (country.equals("TW")) {
                                                                return new int[]{0, 0, 0, 0, 0, 0};
                                                            }
                                                            break;
                                                        case 2694:
                                                            if (country.equals("TZ")) {
                                                                return new int[]{3, 4, 2, 1, 3, 2};
                                                            }
                                                            break;
                                                        case 2700:
                                                            break;
                                                        case 2706:
                                                            if (country.equals("UG")) {
                                                                return new int[]{3, 3, 2, 3, 4, 2};
                                                            }
                                                            break;
                                                        case 2718:
                                                            if (country.equals("US")) {
                                                                return new int[]{2, 2, 4, 1, 3, 1};
                                                            }
                                                            break;
                                                        case 2724:
                                                            if (country.equals("UY")) {
                                                                return new int[]{2, 1, 1, 2, 1, 2};
                                                            }
                                                            break;
                                                        case 2725:
                                                            if (country.equals("UZ")) {
                                                                return new int[]{1, 2, 3, 4, 3, 2};
                                                            }
                                                            break;
                                                        case 2731:
                                                            break;
                                                        case 2733:
                                                            break;
                                                        case 2735:
                                                            break;
                                                        case 2737:
                                                            if (country.equals("VG")) {
                                                                return new int[]{2, 2, 1, 1, 2, 4};
                                                            }
                                                            break;
                                                        case 2739:
                                                            if (country.equals("VI")) {
                                                                return new int[]{0, 2, 1, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2744:
                                                            if (country.equals("VN")) {
                                                                return new int[]{0, 0, 1, 2, 2, 2};
                                                            }
                                                            break;
                                                        case 2751:
                                                            break;
                                                        case 2767:
                                                            break;
                                                        case 2780:
                                                            break;
                                                        case 2803:
                                                            if (country.equals("XK")) {
                                                                return new int[]{1, 2, 1, 1, 2, 2};
                                                            }
                                                            break;
                                                        case 2828:
                                                            break;
                                                        case 2843:
                                                            break;
                                                        case 2855:
                                                            if (country.equals("ZA")) {
                                                                return new int[]{2, 4, 2, 1, 1, 2};
                                                            }
                                                            break;
                                                        case 2867:
                                                            if (country.equals("ZM")) {
                                                                return new int[]{4, 4, 4, 3, 2, 2};
                                                            }
                                                            break;
                                                        case 2877:
                                                            break;
                                                        default:
                                                            switch (iHashCode) {
                                                                case 2096:
                                                                    break;
                                                                case 2097:
                                                                    if (country.equals("AR")) {
                                                                        return new int[]{2, 2, 2, 2, 1, 2};
                                                                    }
                                                                    break;
                                                                case 2098:
                                                                    if (country.equals("AS")) {
                                                                        return new int[]{2, 2, 3, 3, 2, 2};
                                                                    }
                                                                    break;
                                                                case 2099:
                                                                    break;
                                                                case 2100:
                                                                    if (country.equals("AU")) {
                                                                        return new int[]{0, 3, 1, 1, 3, 0};
                                                                    }
                                                                    break;
                                                                default:
                                                                    switch (iHashCode) {
                                                                        case 2122:
                                                                            break;
                                                                        case 2123:
                                                                            if (country.equals("BM")) {
                                                                                return new int[]{0, 2, 0, 0, 2, 2};
                                                                            }
                                                                            break;
                                                                        case 2124:
                                                                            if (country.equals("BN")) {
                                                                                return new int[]{3, 2, 0, 0, 2, 2};
                                                                            }
                                                                            break;
                                                                        case 2125:
                                                                            if (country.equals("BO")) {
                                                                                return new int[]{1, 2, 4, 4, 2, 2};
                                                                            }
                                                                            break;
                                                                        default:
                                                                            switch (iHashCode) {
                                                                                case 2127:
                                                                                    break;
                                                                                case 2128:
                                                                                    if (country.equals("BR")) {
                                                                                        return new int[]{1, 1, 1, 1, 2, 4};
                                                                                    }
                                                                                    break;
                                                                                case 2129:
                                                                                    if (country.equals("BS")) {
                                                                                        return new int[]{3, 2, 1, 1, 2, 2};
                                                                                    }
                                                                                    break;
                                                                                case 2130:
                                                                                    if (country.equals("BT")) {
                                                                                        return new int[]{3, 1, 2, 2, 3, 2};
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    switch (iHashCode) {
                                                                                        case 2147:
                                                                                            if (country.equals("CF")) {
                                                                                                return new int[]{4, 2, 4, 2, 2, 2};
                                                                                            }
                                                                                            break;
                                                                                        case 2148:
                                                                                            break;
                                                                                        case 2149:
                                                                                            if (country.equals("CH")) {
                                                                                                return new int[]{0, 1, 0, 0, 0, 2};
                                                                                            }
                                                                                            break;
                                                                                        case 2150:
                                                                                            break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                        }
                                    } else if (country.equals("BY")) {
                                        return new int[]{1, 2, 3, 3, 2, 2};
                                    }
                                }
                            }
                        }
                    } else if (country.equals("AW")) {
                        return new int[]{2, 2, 3, 4, 2, 2};
                    }
                }
            } else if (country.equals("AL")) {
                return new int[]{1, 1, 1, 2, 2, 2};
            }
            return new int[]{2, 2, 2, 2, 2, 2};
        }

        public final long[] getDEFAULT_INITIAL_BITRATE_ESTIMATES_2G() {
            return MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G;
        }

        public final long[] getDEFAULT_INITIAL_BITRATE_ESTIMATES_3G() {
            return MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G;
        }

        public final long[] getDEFAULT_INITIAL_BITRATE_ESTIMATES_4G() {
            return MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G;
        }

        public final long[] getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI() {
            return MovingAverageBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI;
        }

        public final synchronized MovingAverageBandwidthMeter getSingletonInstance() {
            try {
                if (MovingAverageBandwidthMeter.singletonInstance == null) {
                    MovingAverageBandwidthMeter.singletonInstance = new Builder().build();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return MovingAverageBandwidthMeter.singletonInstance;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tJ\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "mainHandler", "Landroid/os/Handler;", "bandwidthMeters", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;", "Lkotlin/collections/ArrayList;", "register", "", "bandwidthMeter", "onReceive", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "updateBandwidthMeter", "removeClearedReferences", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class ConnectivityActionReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static ConnectivityActionReceiver staticInstance;
        private final ArrayList<WeakReference<MovingAverageBandwidthMeter>> bandwidthMeters;
        private final Handler mainHandler;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion;", "", "<init>", "()V", "staticInstance", "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;", "getInstance", "context", "Landroid/content/Context;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final synchronized ConnectivityActionReceiver getInstance(Context context) {
                try {
                    C19981l.m26525g(context, "context");
                    if (ConnectivityActionReceiver.staticInstance == null) {
                        ConnectivityActionReceiver.staticInstance = new ConnectivityActionReceiver(null);
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                        context.registerReceiver(ConnectivityActionReceiver.staticInstance, intentFilter);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
                return ConnectivityActionReceiver.staticInstance;
            }

            private Companion() {
            }
        }

        public /* synthetic */ ConnectivityActionReceiver(C19976g c19976g) {
            this();
        }

        private final void removeClearedReferences() {
            int size = this.bandwidthMeters.size() - 1;
            if (size < 0) {
                return;
            }
            while (true) {
                int i10 = size - 1;
                WeakReference<MovingAverageBandwidthMeter> weakReference = this.bandwidthMeters.get(size);
                C19981l.m26524f(weakReference, "get(...)");
                if (weakReference.get() == null) {
                    this.bandwidthMeters.remove(size);
                }
                if (i10 < 0) {
                    return;
                } else {
                    size = i10;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void updateBandwidthMeter(MovingAverageBandwidthMeter bandwidthMeter) throws Throwable {
            bandwidthMeter.onConnectivityAction();
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            C19981l.m26525g(context, "context");
            C19981l.m26525g(intent, "intent");
            if (isInitialStickyBroadcast()) {
                return;
            }
            removeClearedReferences();
            int size = this.bandwidthMeters.size();
            for (int i10 = 0; i10 < size; i10++) {
                WeakReference<MovingAverageBandwidthMeter> weakReference = this.bandwidthMeters.get(i10);
                C19981l.m26524f(weakReference, "get(...)");
                MovingAverageBandwidthMeter movingAverageBandwidthMeter = weakReference.get();
                if (movingAverageBandwidthMeter != null) {
                    updateBandwidthMeter(movingAverageBandwidthMeter);
                }
            }
        }

        public final synchronized void register(final MovingAverageBandwidthMeter bandwidthMeter) {
            C19981l.m26525g(bandwidthMeter, "bandwidthMeter");
            removeClearedReferences();
            this.bandwidthMeters.add(new WeakReference<>(bandwidthMeter));
            this.mainHandler.post(new Runnable() { // from class: com.apple.android.music.playback.player.c
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f46971a.updateBandwidthMeter(bandwidthMeter);
                }
            });
        }

        private ConnectivityActionReceiver() {
            this.mainHandler = new Handler(Looper.getMainLooper());
            this.bandwidthMeters = new ArrayList<>();
        }
    }

    public /* synthetic */ MovingAverageBandwidthMeter(Map map, int i10, Clock clock, boolean z10, C19976g c19976g) {
        this(map, i10, clock, z10);
    }

    private final long getInitialBitrateEstimateForNetworkType(int networkType) {
        Long l = this.initialBitrateEstimates.get(Integer.valueOf(networkType));
        if (l == null) {
            l = this.initialBitrateEstimates.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    private final void maybeNotifyBandwidthSample(final int elapsedMs, final long bytesTransferred, final long bitrateEstimate) {
        if (elapsedMs == 0 && bytesTransferred == 0 && bitrateEstimate == this.lastReportedBitrateEstimate) {
            return;
        }
        this.lastReportedBitrateEstimate = bitrateEstimate;
        this.eventDispatcher.dispatch(new EventDispatcher.Event() { // from class: com.apple.android.music.playback.player.b
            @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
            public final void sendTo(Object obj) {
                MovingAverageBandwidthMeter.maybeNotifyBandwidthSample$lambda$1(elapsedMs, bytesTransferred, bitrateEstimate, (BandwidthMeter.EventListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeNotifyBandwidthSample$lambda$1(int i10, long j10, long j11, BandwidthMeter.EventListener listener) {
        C19981l.m26525g(listener, "listener");
        listener.onBandwidthSample(i10, j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void onConnectivityAction() throws Throwable {
        try {
            try {
                try {
                    int networkType = this.networkTypeOverrideSet ? this.networkTypeOverride : Util.getNetworkType((Context) C4446c.m6770h().m26776a().f2300a);
                    if (this.networkType == networkType) {
                        return;
                    }
                    this.networkType = networkType;
                    if (networkType == 0 || networkType == 1 || networkType == 8) {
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
                    Log.m20254i(TAG, "RESET Timestamp");
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    private final void updateBitrateEstimate(String tag) {
        long jElapsedRealtime = this.clock.elapsedRealtime();
        long jElapsedRealtime2 = jElapsedRealtime - this.sampleStartTimeMs;
        if (jElapsedRealtime2 <= 0) {
            jElapsedRealtime2 = this.clock.elapsedRealtime();
        }
        this.totalElapsedTimeMs = jElapsedRealtime2;
        long j10 = this.sampleBytesTransferred;
        this.totalBytesTransferred = j10;
        if (jElapsedRealtime2 > 0) {
            if (jElapsedRealtime2 >= AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS || j10 >= 524288) {
                float f10 = (j10 * 8000.0f) / jElapsedRealtime2;
                this.slidingPercentile.addSample((int) Math.sqrt(j10), f10);
                this.bitrateEstimate = (long) this.slidingPercentile.getPercentile(0.5f);
                String str = TAG;
                String str2 = NumberFormat.getIntegerInstance().format(this.totalBytesTransferred);
                C19981l.m26524f(str2, "format(...)");
                String strM2863T = C1708A.m2863T(str2, 9, ' ');
                String str3 = NumberFormat.getIntegerInstance().format(this.totalElapsedTimeMs);
                C19981l.m26524f(str3, "format(...)");
                String strM2863T2 = C1708A.m2863T(str3, 6, ' ');
                String str4 = NumberFormat.getIntegerInstance().format(Float.valueOf(f10));
                C19981l.m26524f(str4, "format(...)");
                String strM2863T3 = C1708A.m2863T(str4, 10, ' ');
                String str5 = NumberFormat.getIntegerInstance().format(Float.valueOf(f10 / 8));
                C19981l.m26524f(str5, "format(...)");
                String strM2863T4 = C1708A.m2863T(str5, 10, ' ');
                String strM2863T5 = C1708A.m2863T(String.valueOf((int) Math.sqrt(this.sampleBytesTransferred)), 4, ' ');
                String str6 = NumberFormat.getIntegerInstance().format(Float.valueOf(f10));
                C19981l.m26524f(str6, "format(...)");
                String strM2863T6 = C1708A.m2863T(str6, 10, ' ');
                String str7 = NumberFormat.getIntegerInstance().format(this.bitrateEstimate);
                C19981l.m26524f(str7, "format(...)");
                String strM2863T7 = C1708A.m2863T(str7, 10, ' ');
                String str8 = NumberFormat.getIntegerInstance().format(this.bitrateEstimate / ((long) 8));
                C19981l.m26524f(str8, "format(...)");
                String strM2863T8 = C1708A.m2863T(str8, 10, ' ');
                StringBuilder sbM226b = C0087m.m226b("(", tag, " ", strM2863T, " * 8000 / ");
                C1505A.m2596c(sbM226b, strM2863T2, ") = ", strM2863T3, " bPS or [");
                C1505A.m2596c(sbM226b, strM2863T4, " BPS] - addSample(weight=", strM2863T5, ", bitsPerSecond=");
                C1505A.m2596c(sbM226b, strM2863T6, ") - bitrateEstimate=", strM2863T7, " bPS [");
                sbM226b.append(strM2863T8);
                sbM226b.append(" BPS]");
                Log.m20254i(str, sbM226b.toString());
                maybeNotifyBandwidthSample((int) jElapsedRealtime2, this.sampleBytesTransferred, this.bitrateEstimate);
                this.sampleStartTimeMs = jElapsedRealtime;
                this.sampleBytesTransferred = 0L;
                this.totalElapsedTimeMs = 0L;
                this.totalBytesTransferred = 0L;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void addEventListener(Handler eventHandler, BandwidthMeter.EventListener eventListener) {
        C19981l.m26525g(eventHandler, "eventHandler");
        C19981l.m26525g(eventListener, "eventListener");
        this.eventDispatcher.addListener(eventHandler, eventListener);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        long forcedBitrateEstimate = mediaPlaybackPreferences.getForcedBitrateEstimate();
        if (!mediaPlaybackPreferences.isForceTrackSelectionEnabled() || forcedBitrateEstimate <= 0) {
            return this.bitrateEstimate;
        }
        Log.m20254i(TAG, "getBitrateEstimate() Overriding bitrateEstimate to " + forcedBitrateEstimate + " bps from " + this.bitrateEstimate + " bps");
        return forcedBitrateEstimate;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onBytesTransferred(DataSource source, DataSpec dataSpec, boolean isNetwork, int bytes) {
        C19981l.m26525g(source, "source");
        C19981l.m26525g(dataSpec, "dataSpec");
        if (isNetwork) {
            this.sampleBytesTransferred += (long) bytes;
            updateBitrateEstimate("ADD");
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferEnd(DataSource source, DataSpec dataSpec, boolean isNetwork) {
        C19981l.m26525g(source, "source");
        C19981l.m26525g(dataSpec, "dataSpec");
        if (isNetwork) {
            updateBitrateEstimate("END");
            this.streamCount--;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(DataSource source, DataSpec dataSpec, boolean isNetwork) {
        C19981l.m26525g(source, "source");
        C19981l.m26525g(dataSpec, "dataSpec");
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferStart(DataSource source, DataSpec dataSpec, boolean isNetwork) {
        try {
            C19981l.m26525g(source, "source");
            C19981l.m26525g(dataSpec, "dataSpec");
            if (isNetwork) {
                if (this.streamCount == 0 && this.sampleStartTimeMs == 0) {
                    this.sampleStartTimeMs = this.clock.elapsedRealtime();
                }
                this.streamCount++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void removeEventListener(BandwidthMeter.EventListener eventListener) {
        C19981l.m26525g(eventListener, "eventListener");
        this.eventDispatcher.removeListener(eventListener);
    }

    public final synchronized void setNetworkTypeOverride(int networkType) {
        this.networkTypeOverride = networkType;
        this.networkTypeOverrideSet = true;
        onConnectivityAction();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007J\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;", "", "<init>", "()V", "initialBitrateEstimates", "", "", "", "slidingWindowMaxWeight", "clock", "Lcom/google/android/exoplayer2/util/Clock;", "resetOnNetworkTypeChange", "", "setSlidingWindowMaxWeight", "setInitialBitrateEstimate", "initialBitrateEstimate", "networkType", "countryCode", "", "setClock", "setResetOnNetworkTypeChange", "build", "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private Clock clock;
        private Map<Integer, Long> initialBitrateEstimates;
        private boolean resetOnNetworkTypeChange;
        private int slidingWindowMaxWeight;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder$Companion;", "", "<init>", "()V", "getInitialBitrateEstimatesForCountry", "", "", "", "countryCode", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Map<Integer, Long> getInitialBitrateEstimatesForCountry(String countryCode) {
                C19981l.m26525g(countryCode, "countryCode");
                Companion companion = MovingAverageBandwidthMeter.INSTANCE;
                int[] initialBitrateCountryGroupAssignment = companion.getInitialBitrateCountryGroupAssignment(countryCode);
                HashMap map = new HashMap(7);
                map.put(0, 1000000L);
                map.put(2, Long.valueOf(companion.getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI()[initialBitrateCountryGroupAssignment[0]]));
                map.put(3, Long.valueOf(companion.getDEFAULT_INITIAL_BITRATE_ESTIMATES_2G()[initialBitrateCountryGroupAssignment[1]]));
                map.put(4, Long.valueOf(companion.getDEFAULT_INITIAL_BITRATE_ESTIMATES_3G()[initialBitrateCountryGroupAssignment[2]]));
                map.put(5, Long.valueOf(companion.getDEFAULT_INITIAL_BITRATE_ESTIMATES_4G()[initialBitrateCountryGroupAssignment[3]]));
                map.put(7, Long.valueOf(companion.getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI()[initialBitrateCountryGroupAssignment[0]]));
                map.put(9, Long.valueOf(companion.getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI()[initialBitrateCountryGroupAssignment[0]]));
                return map;
            }

            private Companion() {
            }
        }

        public Builder() {
            Companion companion = INSTANCE;
            String countryCode = Util.getCountryCode((Context) C4446c.m6770h().m26776a().f2300a);
            C19981l.m26524f(countryCode, "getCountryCode(...)");
            this.initialBitrateEstimates = companion.getInitialBitrateEstimatesForCountry(countryCode);
            this.slidingWindowMaxWeight = 5000;
            this.clock = Clock.DEFAULT;
            this.resetOnNetworkTypeChange = true;
        }

        public final MovingAverageBandwidthMeter build() {
            return new MovingAverageBandwidthMeter(this.initialBitrateEstimates, this.slidingWindowMaxWeight, this.clock, this.resetOnNetworkTypeChange, null);
        }

        public final Builder setClock(Clock clock) {
            C19981l.m26525g(clock, "clock");
            this.clock = clock;
            return this;
        }

        public final Builder setInitialBitrateEstimate(long initialBitrateEstimate) {
            Iterator<Integer> it = this.initialBitrateEstimates.keySet().iterator();
            while (it.hasNext()) {
                setInitialBitrateEstimate(it.next().intValue(), initialBitrateEstimate);
            }
            return this;
        }

        public final Builder setResetOnNetworkTypeChange(boolean resetOnNetworkTypeChange) {
            this.resetOnNetworkTypeChange = resetOnNetworkTypeChange;
            return this;
        }

        public final Builder setSlidingWindowMaxWeight(int slidingWindowMaxWeight) {
            this.slidingWindowMaxWeight = slidingWindowMaxWeight;
            return this;
        }

        public final Builder setInitialBitrateEstimate(int networkType, long initialBitrateEstimate) {
            this.initialBitrateEstimates.put(Integer.valueOf(networkType), Long.valueOf(initialBitrateEstimate));
            return this;
        }

        public final Builder setInitialBitrateEstimate(String countryCode) {
            String upperCase;
            Companion companion = INSTANCE;
            if (countryCode != null) {
                upperCase = countryCode.toUpperCase(Locale.ROOT);
                C19981l.m26524f(upperCase, "toUpperCase(...)");
            } else {
                upperCase = "";
            }
            this.initialBitrateEstimates = companion.getInitialBitrateEstimatesForCountry(upperCase);
            return this;
        }
    }

    private MovingAverageBandwidthMeter(Map<Integer, Long> map, int i10, Clock clock, boolean z10) {
        this.initialBitrateEstimates = C10056H.m14331z(map);
        this.eventDispatcher = new EventDispatcher<>();
        this.slidingPercentile = new SlidingPercentile(i10);
        this.clock = clock;
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        int networkType = Util.getNetworkType(context);
        this.networkType = networkType;
        this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(networkType);
        if (z10) {
            ConnectivityActionReceiver companion = ConnectivityActionReceiver.INSTANCE.getInstance(context);
            C19981l.m26522d(companion);
            companion.register(this);
        }
    }

    private static /* synthetic */ void getNetworkType$annotations() {
    }

    private static /* synthetic */ void getNetworkTypeOverride$annotations() {
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public TransferListener getTransferListener() {
        return this;
    }
}
