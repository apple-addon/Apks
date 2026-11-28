package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Allocator {
    com.google.android.exoplayer2.upstream.Allocation allocate();

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(com.google.android.exoplayer2.upstream.Allocation r1);

    void release(com.google.android.exoplayer2.upstream.Allocation[] r1);

    void trim();
}
