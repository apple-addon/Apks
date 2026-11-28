package com.google.android.exoplayer2.text.ttml;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class TtmlSubtitle implements com.google.android.exoplayer2.text.Subtitle {
    private final long[] eventTimesUs;
    private final java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> globalStyles;
    private final java.util.Map<java.lang.String, java.lang.String> imageMap;
    private final java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlRegion> regionMap;
    private final com.google.android.exoplayer2.text.ttml.TtmlNode root;

    public TtmlSubtitle(com.google.android.exoplayer2.text.ttml.TtmlNode r1, java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> r2, java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlRegion> r3, java.util.Map<java.lang.String, java.lang.String> r4) {
            r0 = this;
            r0.<init>()
            r0.root = r1
            r0.regionMap = r3
            r0.imageMap = r4
            if (r2 == 0) goto L10
            java.util.Map r2 = java.util.Collections.unmodifiableMap(r2)
            goto L12
        L10:
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
        L12:
            r0.globalStyles = r2
            long[] r1 = r1.getEventTimesUs()
            r0.eventTimesUs = r1
            return
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public java.util.List<com.google.android.exoplayer2.text.Cue> getCues(long r7) {
            r6 = this;
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = r6.root
            java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> r3 = r6.globalStyles
            java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlRegion> r4 = r6.regionMap
            java.util.Map<java.lang.String, java.lang.String> r5 = r6.imageMap
            r1 = r7
            java.util.List r6 = r0.getCues(r1, r3, r4, r5)
            return r6
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int r1) {
            r0 = this;
            long[] r0 = r0.eventTimesUs
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
            r0 = this;
            long[] r0 = r0.eventTimesUs
            int r0 = r0.length
            return r0
    }

    public java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> getGlobalStyles() {
            r0 = this;
            java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> r0 = r0.globalStyles
            return r0
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long r3) {
            r2 = this;
            long[] r0 = r2.eventTimesUs
            r1 = 0
            int r3 = com.google.android.exoplayer2.util.Util.binarySearchCeil(r0, r3, r1, r1)
            long[] r2 = r2.eventTimesUs
            int r2 = r2.length
            if (r3 >= r2) goto Ld
            return r3
        Ld:
            r2 = -1
            return r2
    }

    public com.google.android.exoplayer2.text.ttml.TtmlNode getRoot() {
            r0 = this;
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = r0.root
            return r0
    }
}
