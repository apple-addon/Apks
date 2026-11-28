package com.apple.android.music.playback.renderer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SVAudioBuffer {
    private com.google.android.exoplayer2.decoder.DecoderInputBuffer buffer;
    private java.util.concurrent.atomic.AtomicBoolean waitingToBeProcessed;

    public SVAudioBuffer(int r3) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            r2.waitingToBeProcessed = r0
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = new com.google.android.exoplayer2.decoder.DecoderInputBuffer
            r1 = 2
            r0.<init>(r1)
            r2.buffer = r0
            r0.ensureSpaceForWrite(r3)
            return
    }

    public com.google.android.exoplayer2.decoder.DecoderInputBuffer buffer() {
            r0 = this;
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r0.buffer
            return r0
    }

    public boolean isWaitingToBeProcessed() {
            r0 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.waitingToBeProcessed
            boolean r0 = r0.get()
            return r0
    }

    public void reset() {
            r2 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.waitingToBeProcessed
            r1 = 0
            r0.set(r1)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r2.buffer
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r0.appCryptoInfo
            r0.reset()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r2.buffer
            r2.clear()
            return
    }

    public void setWaitingToBeProcessed(boolean r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.waitingToBeProcessed
            r0.set(r1)
            return
    }
}
