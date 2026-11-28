package com.apple.android.music.renderer.javanative;

import com.apple.android.music.playback.renderer.SVAudioRendererObserver;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"SVAudioDecoderObserverJNI.h", "SVBuffer.h", "SVAudioSample.h"}, link = {"androidappmusic"})
public class SVEndOfStreamCallback extends FunctionPointer {
    private SVAudioRendererObserver observer;

    public SVEndOfStreamCallback(SVAudioRendererObserver sVAudioRendererObserver) {
        this.observer = sVAudioRendererObserver;
        allocate();
    }

    private native void allocate();

    public void call(@Cast({"int32_t"}) int i10) {
        synchronized (this) {
            this.observer.endOfStream(i10);
        }
    }
}
