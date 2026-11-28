package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVAudioDecoderObserverJNI.h"}, link = {"androidappmusic"})
public class SVFuseAudioDecoderObserver {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVAudioDecoderObserverJNI"})
    public static class SVAudioDecoderObserver extends org.bytedeco.javacpp.Pointer {
        public SVAudioDecoderObserver() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver.SVAudioDecoderObserverPtr create(com.apple.android.music.renderer.javanative.SVBufferToBeFilledCallback r0, com.apple.android.music.renderer.javanative.SVEndOfStreamCallback r1, com.apple.android.music.renderer.javanative.SVErrorCallback r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVAudioDecoderObserverJNI>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVAudioDecoderObserverPtr extends org.bytedeco.javacpp.Pointer {
        public SVAudioDecoderObserverPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVAudioDecoderObserverJNI>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver.SVAudioDecoderObserverPtr create(com.apple.android.music.renderer.javanative.SVBufferToBeFilledCallback r0, com.apple.android.music.renderer.javanative.SVEndOfStreamCallback r1, com.apple.android.music.renderer.javanative.SVErrorCallback r2);
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public SVFuseAudioDecoderObserver() {
            r0 = this;
            r0.<init>()
            return
    }
}
