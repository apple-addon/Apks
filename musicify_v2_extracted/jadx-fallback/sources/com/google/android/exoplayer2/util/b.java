package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.google.android.exoplayer2.util.SlidingPercentile$Sample r1 = (com.google.android.exoplayer2.util.SlidingPercentile.Sample) r1
            com.google.android.exoplayer2.util.SlidingPercentile$Sample r2 = (com.google.android.exoplayer2.util.SlidingPercentile.Sample) r2
            int r0 = com.google.android.exoplayer2.util.SlidingPercentile.a(r1, r2)
            return r0
    }
}
