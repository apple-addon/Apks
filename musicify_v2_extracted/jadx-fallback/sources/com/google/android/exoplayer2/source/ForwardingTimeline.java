package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ForwardingTimeline extends com.google.android.exoplayer2.Timeline {
    protected final com.google.android.exoplayer2.Timeline timeline;

    public ForwardingTimeline(com.google.android.exoplayer2.Timeline r1) {
            r0 = this;
            r0.<init>()
            r0.timeline = r1
            return
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getFirstWindowIndex(boolean r1) {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r0 = r0.getFirstWindowIndex(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getIndexOfPeriod(java.lang.Object r1) {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r0 = r0.getIndexOfPeriod(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getLastWindowIndex(boolean r1) {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r0 = r0.getLastWindowIndex(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getNextWindowIndex(int r1, int r2, boolean r3) {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r0 = r0.getNextWindowIndex(r1, r2, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public com.google.android.exoplayer2.Timeline.Period getPeriod(int r1, com.google.android.exoplayer2.Timeline.Period r2, boolean r3) {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            com.google.android.exoplayer2.Timeline$Period r0 = r0.getPeriod(r1, r2, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPeriodCount() {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r0 = r0.getPeriodCount()
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPreviousWindowIndex(int r1, int r2, boolean r3) {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r0 = r0.getPreviousWindowIndex(r1, r2, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public java.lang.Object getUidOfPeriod(int r1) {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            java.lang.Object r0 = r0.getUidOfPeriod(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public com.google.android.exoplayer2.Timeline.Window getWindow(int r1, com.google.android.exoplayer2.Timeline.Window r2, long r3) {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            com.google.android.exoplayer2.Timeline$Window r0 = r0.getWindow(r1, r2, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getWindowCount() {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r0 = r0.getWindowCount()
            return r0
    }
}
