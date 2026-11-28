package com.google.android.exoplayer2.trackselection;

import I.B0;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.LoadControl;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Log;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BufferSizeAdaptationBuilder {
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS = 5000;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_MS = 2500;
    public static final int DEFAULT_HYSTERESIS_BUFFER_MS = 5000;
    public static final int DEFAULT_MAX_BUFFER_MS = 50000;
    public static final int DEFAULT_MIN_BUFFER_MS = 15000;
    public static final float DEFAULT_START_UP_BANDWIDTH_FRACTION = 0.7f;
    public static final int DEFAULT_START_UP_MIN_BUFFER_FOR_QUALITY_INCREASE_MS = 10000;
    private DefaultAllocator allocator;
    private boolean buildCalled;
    private Clock clock = Clock.DEFAULT;
    private int minBufferMs = 15000;
    private int maxBufferMs = 50000;
    private int bufferForPlaybackMs = 2500;
    private int bufferForPlaybackAfterRebufferMs = 5000;
    private int hysteresisBufferMs = 5000;
    private float startUpBandwidthFraction = 0.7f;
    private int startUpMinBufferForQualityIncreaseMs = 10000;
    private DynamicFormatFilter dynamicFormatFilter = DynamicFormatFilter.NO_FILTER;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AnonymousClass1 implements TrackSelection.Factory {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ TrackSelection lambda$createTrackSelections$0(BandwidthMeter bandwidthMeter, TrackSelection.Definition definition) {
            return new BufferSizeAdaptiveTrackSelection(definition.group, definition.tracks, bandwidthMeter, BufferSizeAdaptationBuilder.this.minBufferMs, BufferSizeAdaptationBuilder.this.maxBufferMs, BufferSizeAdaptationBuilder.this.hysteresisBufferMs, BufferSizeAdaptationBuilder.this.startUpBandwidthFraction, BufferSizeAdaptationBuilder.this.startUpMinBufferForQualityIncreaseMs, BufferSizeAdaptationBuilder.this.dynamicFormatFilter, BufferSizeAdaptationBuilder.this.clock, null);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection.Factory
        public TrackSelection[] createTrackSelections(TrackSelection.Definition[] definitionArr, final BandwidthMeter bandwidthMeter) {
            return TrackSelectionUtil.createTrackSelectionsForDefinitions(definitionArr, new TrackSelectionUtil.AdaptiveTrackSelectionFactory() { // from class: com.google.android.exoplayer2.trackselection.a
                @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
                public final TrackSelection createAdaptiveTrackSelection(TrackSelection.Definition definition) {
                    return this.f52584a.lambda$createTrackSelections$0(bandwidthMeter, definition);
                }
            });
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class BufferSizeAdaptiveTrackSelection extends BaseTrackSelection {
        private static final int BITRATE_BLACKLISTED = -1;
        private final BandwidthMeter bandwidthMeter;
        private final double bitrateToBufferFunctionIntercept;
        private final double bitrateToBufferFunctionSlope;
        private final Clock clock;
        private final DynamicFormatFilter dynamicFormatFilter;
        private final int[] formatBitrates;
        private final long hysteresisBufferUs;
        private boolean isInSteadyState;
        private final int maxBitrate;
        private final long maxBufferUs;
        private final int minBitrate;
        private final long minBufferUs;
        private float playbackSpeed;
        private int selectedIndex;
        private int selectionReason;
        private final float startUpBandwidthFraction;
        private final long startUpMinBufferForQualityIncreaseUs;

        public /* synthetic */ BufferSizeAdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, BandwidthMeter bandwidthMeter, int i10, int i11, int i12, float f10, int i13, DynamicFormatFilter dynamicFormatFilter, Clock clock, AnonymousClass1 anonymousClass1) {
            this(trackGroup, iArr, bandwidthMeter, i10, i11, i12, f10, i13, dynamicFormatFilter, clock);
        }

        private static long getCurrentPeriodBufferedDurationUs(long j10, long j11) {
            return j10 >= 0 ? j11 : j10 + j11;
        }

        private long getTargetBufferForBitrateUs(int i10) {
            if (i10 <= this.minBitrate) {
                return this.minBufferUs;
            }
            if (i10 >= this.maxBitrate) {
                return this.maxBufferUs - this.hysteresisBufferUs;
            }
            return (int) ((Math.log(i10) * this.bitrateToBufferFunctionSlope) + this.bitrateToBufferFunctionIntercept);
        }

        private boolean isOutsideHysteresis(long j10) {
            int i10 = this.formatBitrates[this.selectedIndex];
            return i10 == -1 || Math.abs(j10 - getTargetBufferForBitrateUs(i10)) > this.hysteresisBufferUs;
        }

        private int selectIdealIndexUsingBandwidth(boolean z10) {
            long bitrateEstimate = (long) (this.bandwidthMeter.getBitrateEstimate() * this.startUpBandwidthFraction);
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int[] iArr = this.formatBitrates;
                if (i10 >= iArr.length) {
                    return i11;
                }
                int i12 = iArr[i10];
                if (i12 != -1) {
                    if (Math.round(i12 * this.playbackSpeed) <= bitrateEstimate && this.dynamicFormatFilter.isFormatAllowed(getFormat(i10), this.formatBitrates[i10], z10)) {
                        return i10;
                    }
                    i11 = i10;
                }
                i10++;
            }
        }

        private int selectIdealIndexUsingBufferSize(long j10) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int[] iArr = this.formatBitrates;
                if (i10 >= iArr.length) {
                    return i11;
                }
                int i12 = iArr[i10];
                if (i12 != -1) {
                    if (getTargetBufferForBitrateUs(i12) <= j10 && this.dynamicFormatFilter.isFormatAllowed(getFormat(i10), this.formatBitrates[i10], false)) {
                        return i10;
                    }
                    i11 = i10;
                }
                i10++;
            }
        }

        private void selectIndexStartUpPhase(long j10) {
            int iSelectIdealIndexUsingBandwidth = selectIdealIndexUsingBandwidth(false);
            int iSelectIdealIndexUsingBufferSize = selectIdealIndexUsingBufferSize(j10);
            int i10 = this.selectedIndex;
            if (iSelectIdealIndexUsingBufferSize <= i10) {
                this.selectedIndex = iSelectIdealIndexUsingBufferSize;
                this.isInSteadyState = true;
            } else if (j10 >= this.startUpMinBufferForQualityIncreaseUs || iSelectIdealIndexUsingBandwidth >= i10 || this.formatBitrates[i10] == -1) {
                this.selectedIndex = iSelectIdealIndexUsingBandwidth;
            }
        }

        private void selectIndexSteadyState(long j10) {
            if (isOutsideHysteresis(j10)) {
                this.selectedIndex = selectIdealIndexUsingBufferSize(j10);
            }
        }

        private void updateFormatBitrates(long j10) {
            for (int i10 = 0; i10 < this.length; i10++) {
                if (j10 == Long.MIN_VALUE || !isBlacklisted(i10, j10)) {
                    this.formatBitrates[i10] = getFormat(i10).bitrate;
                } else {
                    this.formatBitrates[i10] = -1;
                }
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int getSelectedIndex() {
            return this.selectedIndex;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public Object getSelectionData() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int getSelectionReason() {
            return this.selectionReason;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public void onDiscontinuity() {
            this.isInSteadyState = false;
        }

        @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
        public void onPlaybackSpeed(float f10) {
            this.playbackSpeed = f10;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public void updateSelectedTrack(long j10, long j11, long j12, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr, long j13) {
            updateFormatBitrates(this.clock.elapsedRealtime());
            if (this.selectionReason == 0) {
                this.selectionReason = 1;
                this.selectedIndex = selectIdealIndexUsingBandwidth(true);
                return;
            }
            long currentPeriodBufferedDurationUs = getCurrentPeriodBufferedDurationUs(j10, j11);
            int i10 = this.selectedIndex;
            if (this.isInSteadyState) {
                selectIndexSteadyState(currentPeriodBufferedDurationUs);
            } else {
                selectIndexStartUpPhase(currentPeriodBufferedDurationUs);
            }
            if (this.selectedIndex != i10) {
                this.selectionReason = 3;
            }
        }

        private BufferSizeAdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, BandwidthMeter bandwidthMeter, int i10, int i11, int i12, float f10, int i13, DynamicFormatFilter dynamicFormatFilter, Clock clock) {
            super(trackGroup, iArr);
            this.bandwidthMeter = bandwidthMeter;
            long jMsToUs = C.msToUs(i10);
            this.minBufferUs = jMsToUs;
            long jMsToUs2 = C.msToUs(i11);
            this.maxBufferUs = jMsToUs2;
            long jMsToUs3 = C.msToUs(i12);
            this.hysteresisBufferUs = jMsToUs3;
            this.startUpBandwidthFraction = f10;
            this.startUpMinBufferForQualityIncreaseUs = C.msToUs(i13);
            this.dynamicFormatFilter = dynamicFormatFilter;
            this.clock = clock;
            this.formatBitrates = new int[this.length];
            int i14 = getFormat(0).bitrate;
            this.maxBitrate = i14;
            int i15 = getFormat(this.length - 1).bitrate;
            this.minBitrate = i15;
            this.selectionReason = 0;
            this.playbackSpeed = 1.0f;
            double dLog = ((jMsToUs2 - jMsToUs3) - jMsToUs) / Math.log(((double) i14) / ((double) i15));
            this.bitrateToBufferFunctionSlope = dLog;
            this.bitrateToBufferFunctionIntercept = jMsToUs - (Math.log(i15) * dLog);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface DynamicFormatFilter {
        public static final DynamicFormatFilter NO_FILTER = new B0();

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ boolean lambda$static$0(Format format, int i10, boolean z10) {
            return true;
        }

        boolean isFormatAllowed(Format format, int i10, boolean z10);
    }

    public Pair<TrackSelection.Factory, LoadControl> buildPlayerComponents() {
        Assertions.checkArgument(this.hysteresisBufferMs < this.maxBufferMs - this.minBufferMs);
        Assertions.checkState(!this.buildCalled);
        this.buildCalled = true;
        DefaultLoadControl.Builder targetBufferBytes = new DefaultLoadControl.Builder().setTargetBufferBytes(Log.LOG_LEVEL_OFF);
        int i10 = this.maxBufferMs;
        DefaultLoadControl.Builder bufferDurationsMs = targetBufferBytes.setBufferDurationsMs(i10, i10, this.bufferForPlaybackMs, this.bufferForPlaybackAfterRebufferMs);
        DefaultAllocator defaultAllocator = this.allocator;
        if (defaultAllocator != null) {
            bufferDurationsMs.setAllocator(defaultAllocator);
        }
        return Pair.create(new AnonymousClass1(), bufferDurationsMs.createDefaultLoadControl());
    }

    public BufferSizeAdaptationBuilder setAllocator(DefaultAllocator defaultAllocator) {
        Assertions.checkState(!this.buildCalled);
        this.allocator = defaultAllocator;
        return this;
    }

    public BufferSizeAdaptationBuilder setBufferDurationsMs(int i10, int i11, int i12, int i13) {
        Assertions.checkState(!this.buildCalled);
        this.minBufferMs = i10;
        this.maxBufferMs = i11;
        this.bufferForPlaybackMs = i12;
        this.bufferForPlaybackAfterRebufferMs = i13;
        return this;
    }

    public BufferSizeAdaptationBuilder setClock(Clock clock) {
        Assertions.checkState(!this.buildCalled);
        this.clock = clock;
        return this;
    }

    public BufferSizeAdaptationBuilder setDynamicFormatFilter(DynamicFormatFilter dynamicFormatFilter) {
        Assertions.checkState(!this.buildCalled);
        this.dynamicFormatFilter = dynamicFormatFilter;
        return this;
    }

    public BufferSizeAdaptationBuilder setHysteresisBufferMs(int i10) {
        Assertions.checkState(!this.buildCalled);
        this.hysteresisBufferMs = i10;
        return this;
    }

    public BufferSizeAdaptationBuilder setStartUpTrackSelectionParameters(float f10, int i10) {
        Assertions.checkState(!this.buildCalled);
        this.startUpBandwidthFraction = f10;
        this.startUpMinBufferForQualityIncreaseMs = i10;
        return this;
    }
}
