package com.apple.android.music.renderer.javanative;

import java.nio.ByteBuffer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"SVAudioDecoderConfig.h"}, link = {"androidappmusic"})
public class SVAudioDecoderConfig {
    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVAudioDecoderConfig>"})
    @Namespace("")
    public static class SVAudioDecoderConfigSRef extends Pointer {
        public static SVAudioDecoderConfigSRef create(int i10, ByteBuffer byteBuffer) {
            int iPosition = byteBuffer.position();
            byteBuffer.position(0);
            SVAudioDecoderConfigSRef sVAudioDecoderConfigSRefCreateSharedPtr = createSharedPtr(i10, byteBuffer, iPosition);
            byteBuffer.position(iPosition);
            return sVAudioDecoderConfigSRefCreateSharedPtr;
        }

        @ByVal
        @Name({"std::make_shared<SVAudioDecoderConfig>"})
        @Namespace("")
        private static native SVAudioDecoderConfigSRef createSharedPtr(@ByRef @Cast({"uint32_t"}) @Const int i10, @Cast({"const uint8_t*"}) ByteBuffer byteBuffer, @ByRef @Cast({"uint32_t"}) @Const int i11);

        @ByVal
        @Name({"std::make_shared<SVAudioDecoderConfig>"})
        @Namespace("")
        private static native SVAudioDecoderConfigSRef createSharedPtr(@Cast({"const uint8_t*"}) ByteBuffer byteBuffer, @ByRef @Cast({"uint32_t"}) @Const int i10, @ByRef @Cast({"uint32_t"}) @Const int i11, @ByRef @Cast({"uint32_t"}) @Const int i12);

        public static SVAudioDecoderConfigSRef create(ByteBuffer byteBuffer, int i10, int i11) {
            int iPosition = byteBuffer.position();
            byteBuffer.position(0);
            SVAudioDecoderConfigSRef sVAudioDecoderConfigSRefCreateSharedPtr = createSharedPtr(byteBuffer, iPosition, i10, i11);
            byteBuffer.position(iPosition);
            return sVAudioDecoderConfigSRefCreateSharedPtr;
        }
    }
}
