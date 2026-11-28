package com.google.android.exoplayer2.text.tx3g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class Tx3gSubtitle implements com.google.android.exoplayer2.text.Subtitle {
    public static final com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle EMPTY = null;
    private final java.util.List<com.google.android.exoplayer2.text.Cue> cues;

    static {
            com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle r0 = new com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle
            r0.<init>()
            com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle.EMPTY = r0
            return
    }

    private Tx3gSubtitle() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.cues = r0
            return
    }

    public Tx3gSubtitle(com.google.android.exoplayer2.text.Cue r1) {
            r0 = this;
            r0.<init>()
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r0.cues = r1
            return
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public java.util.List<com.google.android.exoplayer2.text.Cue> getCues(long r3) {
            r2 = this;
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 < 0) goto L9
            java.util.List<com.google.android.exoplayer2.text.Cue> r2 = r2.cues
            return r2
        L9:
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long r3) {
            r2 = this;
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8
            r2 = 0
            return r2
        L8:
            r2 = -1
            return r2
    }
}
