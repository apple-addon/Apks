package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVAudioDecoderConfig.h"}, link = {"androidappmusic"})
public class SVAudioDecoderConfig {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVAudioDecoderConfig>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVAudioDecoderConfigSRef extends org.bytedeco.javacpp.Pointer {
        public SVAudioDecoderConfigSRef() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.music.renderer.javanative.SVAudioDecoderConfig.SVAudioDecoderConfigSRef create(int r2, java.nio.ByteBuffer r3) {
                int r0 = r3.position()
                r1 = 0
                r3.position(r1)
                com.apple.android.music.renderer.javanative.SVAudioDecoderConfig$SVAudioDecoderConfigSRef r2 = createSharedPtr(r2, r3, r0)
                r3.position(r0)
                return r2
        }

        public static com.apple.android.music.renderer.javanative.SVAudioDecoderConfig.SVAudioDecoderConfigSRef create(java.nio.ByteBuffer r2, int r3, int r4) {
                int r0 = r2.position()
                r1 = 0
                r2.position(r1)
                com.apple.android.music.renderer.javanative.SVAudioDecoderConfig$SVAudioDecoderConfigSRef r3 = createSharedPtr(r2, r0, r3, r4)
                r2.position(r0)
                return r3
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVAudioDecoderConfig>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.music.renderer.javanative.SVAudioDecoderConfig.SVAudioDecoderConfigSRef createSharedPtr(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r0, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) java.nio.ByteBuffer r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r2);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVAudioDecoderConfig>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.music.renderer.javanative.SVAudioDecoderConfig.SVAudioDecoderConfigSRef createSharedPtr(@org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) java.nio.ByteBuffer r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r3);
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public SVAudioDecoderConfig() {
            r0 = this;
            r0.<init>()
            return
    }
}
