package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/HTTPConstants.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPConstants;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toString", "", "method", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({""})
public final class HTTPConstants extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.HTTPConstants INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.bindings.HTTPConstants r0 = new com.apple.mediaservices.amskit.bindings.HTTPConstants
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.HTTPConstants.INSTANCE = r0
            return
    }

    private HTTPConstants() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.StdString
    public static final native java.lang.String toString(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IHTTPMethod"}) int r0);
}
