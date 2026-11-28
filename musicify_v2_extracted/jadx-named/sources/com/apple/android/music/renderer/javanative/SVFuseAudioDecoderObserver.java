package com.apple.android.music.renderer.javanative;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"SVAudioDecoderObserverJNI.h"}, link = {"androidappmusic"})
public class SVFuseAudioDecoderObserver {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVAudioDecoderObserverJNI"})
    public static class SVAudioDecoderObserver extends Pointer {
        @ByVal
        public static native SVAudioDecoderObserverPtr create(SVBufferToBeFilledCallback sVBufferToBeFilledCallback, SVEndOfStreamCallback sVEndOfStreamCallback, SVErrorCallback sVErrorCallback);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVAudioDecoderObserverJNI>"})
    @Namespace("")
    public static class SVAudioDecoderObserverPtr extends Pointer {
        @ByVal
        @Name({"std::make_shared<SVAudioDecoderObserverJNI>"})
        @Namespace("")
        public static native SVAudioDecoderObserverPtr create(SVBufferToBeFilledCallback sVBufferToBeFilledCallback, SVEndOfStreamCallback sVEndOfStreamCallback, SVErrorCallback sVErrorCallback);
    }

    static {
        Loader.load();
    }
}
