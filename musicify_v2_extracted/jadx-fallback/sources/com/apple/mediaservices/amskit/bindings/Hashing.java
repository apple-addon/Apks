package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Utils/Hash/Hash.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 ¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Hashing;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "sha256", "Lcom/apple/mediaservices/amskit/bindings/ExpectedDataBuffer;", "str", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "sha512", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IHash"})
public final class Hashing extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.Hashing INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.bindings.Hashing r0 = new com.apple.mediaservices.amskit.bindings.Hashing
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.Hashing.INSTANCE = r0
            return
    }

    private Hashing() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.ExpectedDataBuffer sha256(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.ExpectedDataBuffer sha512(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r0);
}
