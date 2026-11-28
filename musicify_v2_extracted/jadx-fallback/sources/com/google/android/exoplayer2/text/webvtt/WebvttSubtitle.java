package com.google.android.exoplayer2.text.webvtt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class WebvttSubtitle implements com.google.android.exoplayer2.text.Subtitle {
    private final long[] cueTimesUs;
    private final java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCue> cues;
    private final int numCues;
    private final long[] sortedCueTimesUs;

    public WebvttSubtitle(java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCue> r7) {
            r6 = this;
            r6.<init>()
            r6.cues = r7
            int r0 = r7.size()
            r6.numCues = r0
            int r0 = r0 * 2
            long[] r0 = new long[r0]
            r6.cueTimesUs = r0
            r0 = 0
        L12:
            int r1 = r6.numCues
            if (r0 >= r1) goto L2d
            java.lang.Object r1 = r7.get(r0)
            com.google.android.exoplayer2.text.webvtt.WebvttCue r1 = (com.google.android.exoplayer2.text.webvtt.WebvttCue) r1
            int r2 = r0 * 2
            long[] r3 = r6.cueTimesUs
            long r4 = r1.startTime
            r3[r2] = r4
            int r2 = r2 + 1
            long r4 = r1.endTime
            r3[r2] = r4
            int r0 = r0 + 1
            goto L12
        L2d:
            long[] r7 = r6.cueTimesUs
            int r0 = r7.length
            long[] r7 = java.util.Arrays.copyOf(r7, r0)
            r6.sortedCueTimesUs = r7
            java.util.Arrays.sort(r7)
            return
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public java.util.List<com.google.android.exoplayer2.text.Cue> getCues(long r9) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = 0
            r3 = r2
            r2 = r1
        L9:
            int r4 = r8.numCues
            if (r3 >= r4) goto L6c
            long[] r4 = r8.cueTimesUs
            int r5 = r3 * 2
            r6 = r4[r5]
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 > 0) goto L69
            int r5 = r5 + 1
            r4 = r4[r5]
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 >= 0) goto L69
            java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCue> r4 = r8.cues
            java.lang.Object r4 = r4.get(r3)
            com.google.android.exoplayer2.text.webvtt.WebvttCue r4 = (com.google.android.exoplayer2.text.webvtt.WebvttCue) r4
            boolean r5 = r4.isNormalCue()
            if (r5 == 0) goto L66
            if (r2 != 0) goto L31
            r2 = r4
            goto L69
        L31:
            java.lang.String r5 = "\n"
            if (r1 != 0) goto L56
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            r1.<init>()
            java.lang.CharSequence r6 = r2.text
            java.lang.Object r6 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r6)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            android.text.SpannableStringBuilder r6 = r1.append(r6)
            android.text.SpannableStringBuilder r5 = r6.append(r5)
            java.lang.CharSequence r4 = r4.text
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r5.append(r4)
            goto L69
        L56:
            android.text.SpannableStringBuilder r5 = r1.append(r5)
            java.lang.CharSequence r4 = r4.text
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r5.append(r4)
            goto L69
        L66:
            r0.add(r4)
        L69:
            int r3 = r3 + 1
            goto L9
        L6c:
            if (r1 == 0) goto L7f
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r8 = new com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder
            r8.<init>()
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r8 = r8.setText(r1)
            com.google.android.exoplayer2.text.webvtt.WebvttCue r8 = r8.build()
            r0.add(r8)
            return r0
        L7f:
            if (r2 == 0) goto L84
            r0.add(r2)
        L84:
            return r0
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
            long[] r2 = r3.sortedCueTimesUs
            int r2 = r2.length
            if (r4 >= r2) goto L10
            r0 = r1
        L10:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            long[] r3 = r3.sortedCueTimesUs
            r3 = r3[r4]
            return r3
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
            r0 = this;
            long[] r0 = r0.sortedCueTimesUs
            int r0 = r0.length
            return r0
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long r3) {
            r2 = this;
            long[] r0 = r2.sortedCueTimesUs
            r1 = 0
            int r3 = com.google.android.exoplayer2.util.Util.binarySearchCeil(r0, r3, r1, r1)
            long[] r2 = r2.sortedCueTimesUs
            int r2 = r2.length
            if (r3 >= r2) goto Ld
            return r3
        Ld:
            r2 = -1
            return r2
    }
}
