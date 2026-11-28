package com.google.android.exoplayer2.text.cea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class Cea708Cue extends com.google.android.exoplayer2.text.Cue implements java.lang.Comparable<com.google.android.exoplayer2.text.cea.Cea708Cue> {
    public final int priority;

    public Cea708Cue(java.lang.CharSequence r1, android.text.Layout.Alignment r2, float r3, int r4, int r5, float r6, int r7, float r8, boolean r9, int r10, int r11) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0.priority = r11
            return
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(com.google.android.exoplayer2.text.cea.Cea708Cue r1) {
            r0 = this;
            int r1 = r1.priority
            int r0 = r0.priority
            if (r1 >= r0) goto L8
            r0 = -1
            return r0
        L8:
            if (r1 <= r0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(com.google.android.exoplayer2.text.cea.Cea708Cue r1) {
            r0 = this;
            com.google.android.exoplayer2.text.cea.Cea708Cue r1 = (com.google.android.exoplayer2.text.cea.Cea708Cue) r1
            int r0 = r0.compareTo2(r1)
            return r0
    }
}
