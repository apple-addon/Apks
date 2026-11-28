package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface SequenceableLoader {

    /* JADX INFO: compiled from: MusicApp */
    public interface Callback<T extends com.google.android.exoplayer2.source.SequenceableLoader> {
        void onContinueLoadingRequested(T r1);
    }

    boolean continueLoading(long r1);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long r1);
}
