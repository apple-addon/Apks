package com.apple.android.music.playback.player.mediasource;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackBandwidthMonitor extends BroadcastReceiver implements TransferListener {
    public static final long BITRATE_UNKNOWN = -1;
    private static final int MAX_BANDWIDTH_HISTORY = 10;
    private static final float SMOOTHING_ALPHA = 0.75f;
    private static final String TAG = "BandwidthMonitor";
    private final Map<DataSource, BandwidthData> activeDataSources;
    private final Context applicationContext;
    private final List<BandwidthData> bandwidthHistory;

    /* JADX INFO: compiled from: MusicApp */
    public static class BandwidthData {
        long bytesTransferred;
        long endTime;
        final long startTime = SystemClock.elapsedRealtime();

        public long getBitrate() {
            long jElapsedRealtime = this.endTime;
            if (jElapsedRealtime == 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            long j10 = (jElapsedRealtime - this.startTime) / 1000;
            if (j10 == 0) {
                return 0L;
            }
            return ((this.bytesTransferred * 8) / 1000) / j10;
        }
    }

    public PlaybackBandwidthMonitor(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.applicationContext = applicationContext;
        this.activeDataSources = Collections.synchronizedMap(new C1199a());
        this.bandwidthHistory = Collections.synchronizedList(new ArrayList(10));
        applicationContext.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public long getAverageBitrate() {
        synchronized (this.bandwidthHistory) {
            try {
                int size = this.bandwidthHistory.size();
                if (size == 0) {
                    return -1L;
                }
                if (size == 1) {
                    return this.bandwidthHistory.get(0).getBitrate();
                }
                long bitrate = this.bandwidthHistory.get(size - 1).getBitrate();
                long bitrate2 = bitrate;
                for (int i10 = size - 2; i10 >= 0; i10--) {
                    bitrate2 = (long) ((bitrate2 * 0.25f) + (this.bandwidthHistory.get(i10).getBitrate() * 0.75f));
                    bitrate += bitrate2;
                }
                return bitrate / ((long) size);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long getCurrentBitrate() {
        synchronized (this.bandwidthHistory) {
            try {
                int size = this.bandwidthHistory.size();
                if (size == 0) {
                    return -1L;
                }
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    long bitrate = this.bandwidthHistory.get(i10).getBitrate();
                    if (bitrate > 0) {
                        return bitrate;
                    }
                }
                return -1L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onBytesTransferred(DataSource dataSource, DataSpec dataSpec, boolean z10, int i10) {
        BandwidthData bandwidthData = this.activeDataSources.get(dataSource);
        if (bandwidthData != null) {
            bandwidthData.bytesTransferred += (long) i10;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            this.bandwidthHistory.clear();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferEnd(DataSource dataSource, DataSpec dataSpec, boolean z10) {
        BandwidthData bandwidthDataRemove = this.activeDataSources.remove(dataSource);
        if (bandwidthDataRemove != null) {
            bandwidthDataRemove.endTime = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferStart(DataSource dataSource, DataSpec dataSpec, boolean z10) {
        BandwidthData bandwidthData = new BandwidthData();
        this.activeDataSources.put(dataSource, bandwidthData);
        while (this.bandwidthHistory.size() >= 10) {
            this.bandwidthHistory.remove(0);
        }
        this.bandwidthHistory.add(bandwidthData);
    }

    public void release() {
        this.applicationContext.unregisterReceiver(this);
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(DataSource dataSource, DataSpec dataSpec, boolean z10) {
    }
}
