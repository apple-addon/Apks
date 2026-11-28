package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVAudioDecoderObserverJNI.h", "SVBuffer.h", "SVAudioSample.h"}, link = {"androidappmusic"})
public class SVErrorCallback extends org.bytedeco.javacpp.FunctionPointer {
    private com.apple.android.music.playback.renderer.SVAudioRendererObserver observer;

    public SVErrorCallback(com.apple.android.music.playback.renderer.SVAudioRendererObserver r1) {
            r0 = this;
            r0.<init>()
            r0.observer = r1
            r0.allocate()
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.Cast({"int32_t"}) int r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.renderer.javanative.SVError r3) {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.renderer.SVAudioRendererObserver r0 = r1.observer     // Catch: java.lang.Throwable -> L8
            r0.handleErrorNotification(r2, r3)     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r2
    }
}
