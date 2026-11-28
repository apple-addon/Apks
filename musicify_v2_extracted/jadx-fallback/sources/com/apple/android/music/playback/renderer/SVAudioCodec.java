package com.apple.android.music.playback.renderer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface SVAudioCodec {

    /* JADX INFO: compiled from: MusicApp */
    public interface SVAudioCodecObserver {
        void bufferToBeFilled(int r1);

        void handleErrorNotification(int r1, java.lang.String r2, int r3);
    }

    int bitsPerChannel();

    void bufferConsumed(int r1);

    com.apple.android.music.renderer.javanative.SVBuffer bufferToBeRendered();

    void clearOutputBuffers();

    void destroy();

    com.apple.android.music.renderer.javanative.SVError discardData();

    int enqueueAudioConfigurationChange(com.google.android.exoplayer2.Format r1, int r2, java.nio.ByteBuffer r3);

    void enqueueDecryptData(int r1, byte[] r2, byte[] r3, boolean r4, int r5);

    void enqueueDecryptDataReplacement(int r1, byte[] r2, byte[] r3, byte[] r4, byte[] r5, boolean r6, int r7);

    int enqueueSample(int r1, long r2, long r4, java.nio.ByteBuffer r6, boolean r7);

    int framesPerPacket();

    boolean hasPendingData();

    com.apple.android.music.renderer.javanative.SVError init(com.google.android.exoplayer2.Format r1, java.nio.ByteBuffer r2);

    java.lang.String name();

    int numberOfChannels();

    int outputFormat();

    com.apple.android.music.renderer.javanative.SVError pause();

    boolean registerOutputBuffers(java.nio.ByteBuffer... r1);

    boolean requiresOutputBuffers();

    com.apple.android.music.renderer.javanative.SVError reset();

    int samplingRate();

    void setObserver(com.apple.android.music.playback.renderer.SVAudioRendererObserver r1);

    com.apple.android.music.renderer.javanative.SVError start();

    int state();

    com.apple.android.music.renderer.javanative.SVError stop();
}
