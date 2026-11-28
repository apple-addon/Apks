package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVDecryptor.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVDecryptor {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVDecryptor"})
    public static class SVDecryptorNative extends org.bytedeco.javacpp.Pointer {
        public SVDecryptorNative() {
                r0 = this;
                r0.<init>()
                return
        }

        public native void decryptSample(@org.bytedeco.javacpp.annotation.Cast({"uint8_t*"}) java.nio.ByteBuffer r1, @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) int r2, @org.bytedeco.javacpp.annotation.Cast({"uint32_t*"}) org.bytedeco.javacpp.IntPointer r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVDecryptor>"})
    public static class SVDecryptorPtr extends org.bytedeco.javacpp.Pointer {
        public SVDecryptorPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.SVDecryptor.SVDecryptorNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public SVDecryptor() {
            r0 = this;
            r0.<init>()
            return
    }
}
