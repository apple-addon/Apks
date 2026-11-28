package com.google.android.exoplayer2.text.ssa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class SsaSubtitle implements com.google.android.exoplayer2.text.Subtitle {
    private final java.util.List<java.lang.Long> cueTimesUs;
    private final java.util.List<java.util.List<com.google.android.exoplayer2.text.Cue>> cues;

    public SsaSubtitle(java.util.List<java.util.List<com.google.android.exoplayer2.text.Cue>> r1, java.util.List<java.lang.Long> r2) {
            r0 = this;
            r0.<init>()
            r0.cues = r1
            r0.cueTimesUs = r2
            return
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public java.util.List<com.google.android.exoplayer2.text.Cue> getCues(long r3) {
            r2 = this;
            java.util.List<java.lang.Long> r0 = r2.cueTimesUs
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r4 = 1
            r1 = 0
            int r3 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r0, r3, r4, r1)
            r4 = -1
            if (r3 != r4) goto L12
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
        L12:
            java.util.List<java.util.List<com.google.android.exoplayer2.text.Cue>> r2 = r2.cues
            java.lang.Object r2 = r2.get(r3)
            java.util.List r2 = (java.util.List) r2
            return r2
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            java.util.List<java.lang.Long> r2 = r3.cueTimesUs
            int r2 = r2.size()
            if (r4 >= r2) goto L13
            r0 = r1
        L13:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            java.util.List<java.lang.Long> r3 = r3.cueTimesUs
            java.lang.Object r3 = r3.get(r4)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            return r3
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
            r0 = this;
            java.util.List<java.lang.Long> r0 = r0.cueTimesUs
            int r0 = r0.size()
            return r0
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long r2) {
            r1 = this;
            java.util.List<java.lang.Long> r0 = r1.cueTimesUs
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r3 = 0
            int r2 = com.google.android.exoplayer2.util.Util.binarySearchCeil(r0, r2, r3, r3)
            java.util.List<java.lang.Long> r1 = r1.cueTimesUs
            int r1 = r1.size()
            if (r2 >= r1) goto L14
            return r2
        L14:
            r1 = -1
            return r1
    }
}
