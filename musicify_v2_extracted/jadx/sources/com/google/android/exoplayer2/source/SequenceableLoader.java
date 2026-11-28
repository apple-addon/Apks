package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface SequenceableLoader {

    /* JADX INFO: compiled from: MusicApp */
    public interface Callback<T extends SequenceableLoader> {
        void onContinueLoadingRequested(T t9);
    }

    boolean continueLoading(long j10);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j10);
}
