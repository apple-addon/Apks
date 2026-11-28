package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"UUID/Java/JNIUUID.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/UUID;", "Lorg/bytedeco/javacpp/Pointer;", "uuid", "Ljava/util/UUID;", "<init>", "(Ljava/util/UUID;)V", "allocate", "", "toString", "", "encloseInBraces", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UUID extends org.bytedeco.javacpp.Pointer {
    public UUID(java.util.UUID r2) {
            r1 = this;
            java.lang.String r0 = "uuid"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    private final native void allocate(@org.bytedeco.javacpp.annotation.Raw java.util.UUID r1);

    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String toString(boolean r1);
}
