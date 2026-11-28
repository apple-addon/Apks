package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/HTTPConstants.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 ¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPConstants;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toString", "", "method", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({""})
public final class HTTPConstants extends Pointer {
    public static final HTTPConstants INSTANCE = new HTTPConstants();

    private HTTPConstants() {
    }

    @StdString
    public static final native String toString(@Cast({"AMSCore::IHTTPMethod"}) int method);
}
