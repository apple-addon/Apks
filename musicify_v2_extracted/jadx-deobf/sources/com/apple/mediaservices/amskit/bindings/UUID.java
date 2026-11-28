package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Raw;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"UUID/Java/JNIUUID.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/UUID;", "Lorg/bytedeco/javacpp/Pointer;", "uuid", "Ljava/util/UUID;", "<init>", "(Ljava/util/UUID;)V", "allocate", "", "toString", "", "encloseInBraces", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UUID extends Pointer {
    public UUID(java.util.UUID uuid) {
        C19981l.m26525g(uuid, "uuid");
        allocate(uuid);
    }

    private final native void allocate(@Raw java.util.UUID uuid);

    @Const
    @StdString
    public final native String toString(boolean encloseInBraces);
}
