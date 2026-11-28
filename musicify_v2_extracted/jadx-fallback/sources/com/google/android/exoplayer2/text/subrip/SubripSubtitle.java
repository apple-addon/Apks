package com.google.android.exoplayer2.text.subrip;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class SubripSubtitle implements com.google.android.exoplayer2.text.Subtitle {
    private final long[] cueTimesUs;
    private final com.google.android.exoplayer2.text.Cue[] cues;

    public SubripSubtitle(com.google.android.exoplayer2.text.Cue[] r1, long[] r2) {
            r0 = this;
            r0.<init>()
            r0.cues = r1
            r0.cueTimesUs = r2
            return
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public java.util.List<com.google.android.exoplayer2.text.Cue> getCues(long r4) {
            r3 = this;
            long[] r0 = r3.cueTimesUs
            r1 = 1
            r2 = 0
            int r4 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r0, r4, r1, r2)
            r5 = -1
            if (r4 == r5) goto L19
            com.google.android.exoplayer2.text.Cue[] r3 = r3.cues
            r3 = r3[r4]
            com.google.android.exoplayer2.text.Cue r4 = com.google.android.exoplayer2.text.Cue.EMPTY
            if (r3 != r4) goto L14
            goto L19
        L14:
            java.util.List r3 = java.util.Collections.singletonList(r3)
            return r3
        L19:
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            return r3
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
            long[] r2 = r3.cueTimesUs
            int r2 = r2.length
            if (r4 >= r2) goto L10
            r0 = r1
        L10:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            long[] r3 = r3.cueTimesUs
            r3 = r3[r4]
            return r3
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
            r0 = this;
            long[] r0 = r0.cueTimesUs
            int r0 = r0.length
            return r0
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long r3) {
            r2 = this;
            long[] r0 = r2.cueTimesUs
            r1 = 0
            int r3 = com.google.android.exoplayer2.util.Util.binarySearchCeil(r0, r3, r1, r1)
            long[] r2 = r2.cueTimesUs
            int r2 = r2.length
            if (r3 >= r2) goto Ld
            return r3
        Ld:
            r2 = -1
            return r2
    }
}
