package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVAudioDecoderJNI.h", "SVAudioDecoderObserverJNI.h", "SVBuffer.h", "SVAudioSample.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVAudioDecoderJNI"})
public class SVAudioDecoderJNI extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"AudioFormatDescription"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class AudioFormatDescription extends org.bytedeco.javacpp.Pointer {
        public AudioFormatDescription() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private native void allocate();

        public native long format();

        public native void format(long r1);

        public native long framesPerPacket();

        public native void framesPerPacket(long r1);

        public native long numberOfChannels();

        public native void numberOfChannels(long r1);

        public native long sampleRate();

        public native void sampleRate(long r1);
    }

    public SVAudioDecoderJNI(int r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate(int r1);

    public native int bitsPerChannel();

    public native void bufferConsumed(int r1);

    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.SVBuffer bufferToBeRendered();

    public native void clearOutputBuffers();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.android.music.renderer.javanative.SVError discardData();

    @org.bytedeco.javacpp.annotation.Cast({"int8_t"})
    public native int enqueueAudioConfigChange(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.SVAudioDecoderJNI.AudioFormatDescription r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.SVAudioDecoderConfig.SVAudioDecoderConfigSRef r5);

    public native void enqueueDecryptionData(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) byte[] r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r3, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) byte[] r4, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r5, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r6, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r7);

    public native void enqueueDecryptionDataReplacement(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) byte[] r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r3, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) byte[] r4, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r5, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) byte[] r6, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r7, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) byte[] r8, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r9, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r10, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r11);

    @org.bytedeco.javacpp.annotation.Cast({"int8_t"})
    public native int enqueueSample(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint8_t"}) @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint64_t"}) @org.bytedeco.javacpp.annotation.Const long r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint64_t"}) @org.bytedeco.javacpp.annotation.Const long r4, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) java.nio.ByteBuffer r6, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r7, boolean r8);

    public native int framesPerPacket();

    public native boolean hasPendingData();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.android.music.renderer.javanative.SVError init(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.SVAudioDecoderJNI.AudioFormatDescription r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.SVAudioDecoderConfig.SVAudioDecoderConfigSRef r3);

    @org.bytedeco.javacpp.annotation.StdString
    public native java.lang.String name();

    public native int numberOfChannels();

    public native int outputFormat();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.android.music.renderer.javanative.SVError pause();

    public native boolean registerOutputBuffer(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.ByPtr com.apple.android.music.renderer.javanative.SVBuffer r1);

    public native boolean requiresOutputBuffers();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.android.music.renderer.javanative.SVError reset();

    public native int samplingRate();

    public native void setObserver(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver.SVAudioDecoderObserverPtr r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.android.music.renderer.javanative.SVError start();

    @org.bytedeco.javacpp.annotation.Cast({"int8_t"})
    public native int state();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.android.music.renderer.javanative.SVError stop();
}
