package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVDecryptorFactory.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVDecryptorFactory"})
public class SVDecryptorFactory extends org.bytedeco.javacpp.Pointer {
    public SVDecryptorFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.android.music.renderer.javanative.SVDecryptor.SVDecryptorPtr create(@org.bytedeco.javacpp.annotation.Cast({"SVDecryptor::SVDecryptorType"}) int r0, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) byte[] r1, @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) int r2, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) byte[] r3, @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) int r4, @org.bytedeco.javacpp.annotation.Cast({"SVDecryptor::SVDecryptorTrackType"}) int r5, boolean r6, boolean r7, @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) int r8);
}
