package com.google.android.exoplayer2.source.ads;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SinglePeriodAdTimeline extends com.google.android.exoplayer2.source.ForwardingTimeline {
    private final com.google.android.exoplayer2.source.ads.AdPlaybackState adPlaybackState;

    public SinglePeriodAdTimeline(com.google.android.exoplayer2.Timeline r4, com.google.android.exoplayer2.source.ads.AdPlaybackState r5) {
            r3 = this;
            r3.<init>(r4)
            int r0 = r4.getPeriodCount()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto Ld
            r0 = r2
            goto Le
        Ld:
            r0 = r1
        Le:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            int r4 = r4.getWindowCount()
            if (r4 != r2) goto L18
            r1 = r2
        L18:
            com.google.android.exoplayer2.util.Assertions.checkState(r1)
            r3.adPlaybackState = r5
            return
    }

    @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
    public com.google.android.exoplayer2.Timeline.Period getPeriod(int r11, com.google.android.exoplayer2.Timeline.Period r12, boolean r13) {
            r10 = this;
            com.google.android.exoplayer2.Timeline r0 = r10.timeline
            r0.getPeriod(r11, r12, r13)
            java.lang.Object r2 = r12.f52482id
            java.lang.Object r3 = r12.uid
            int r4 = r12.windowIndex
            long r5 = r12.durationUs
            long r7 = r12.getPositionInWindowUs()
            com.google.android.exoplayer2.source.ads.AdPlaybackState r9 = r10.adPlaybackState
            r1 = r12
            r1.set(r2, r3, r4, r5, r7, r9)
            return r1
    }

    @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
    public com.google.android.exoplayer2.Timeline.Window getWindow(int r3, com.google.android.exoplayer2.Timeline.Window r4, long r5) {
            r2 = this;
            com.google.android.exoplayer2.Timeline$Window r3 = super.getWindow(r3, r4, r5)
            long r4 = r3.durationUs
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L15
            com.google.android.exoplayer2.source.ads.AdPlaybackState r2 = r2.adPlaybackState
            long r4 = r2.contentDurationUs
            r3.durationUs = r4
        L15:
            return r3
    }
}
