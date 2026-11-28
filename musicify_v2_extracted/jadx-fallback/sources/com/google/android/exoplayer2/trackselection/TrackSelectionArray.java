package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TrackSelectionArray {
    private int hashCode;
    public final int length;
    private final com.google.android.exoplayer2.trackselection.TrackSelection[] trackSelections;

    public TrackSelectionArray(com.google.android.exoplayer2.trackselection.TrackSelection... r1) {
            r0 = this;
            r0.<init>()
            r0.trackSelections = r1
            int r1 = r1.length
            r0.length = r1
            return
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<com.google.android.exoplayer2.trackselection.TrackSelectionArray> r1 = com.google.android.exoplayer2.trackselection.TrackSelectionArray.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r3 = (com.google.android.exoplayer2.trackselection.TrackSelectionArray) r3
            com.google.android.exoplayer2.trackselection.TrackSelection[] r2 = r2.trackSelections
            com.google.android.exoplayer2.trackselection.TrackSelection[] r3 = r3.trackSelections
            boolean r2 = java.util.Arrays.equals(r2, r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public com.google.android.exoplayer2.trackselection.TrackSelection get(int r1) {
            r0 = this;
            com.google.android.exoplayer2.trackselection.TrackSelection[] r0 = r0.trackSelections
            r0 = r0[r1]
            return r0
    }

    public com.google.android.exoplayer2.trackselection.TrackSelection[] getAll() {
            r0 = this;
            com.google.android.exoplayer2.trackselection.TrackSelection[] r0 = r0.trackSelections
            java.lang.Object r0 = r0.clone()
            com.google.android.exoplayer2.trackselection.TrackSelection[] r0 = (com.google.android.exoplayer2.trackselection.TrackSelection[]) r0
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.hashCode
            if (r0 != 0) goto Lf
            com.google.android.exoplayer2.trackselection.TrackSelection[] r0 = r2.trackSelections
            int r0 = java.util.Arrays.hashCode(r0)
            r1 = 527(0x20f, float:7.38E-43)
            int r1 = r1 + r0
            r2.hashCode = r1
        Lf:
            int r2 = r2.hashCode
            return r2
    }
}
