package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/UserAgent.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/UserAgentNative;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "create", "", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"UserAgent"})
public final class UserAgentNative extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.UserAgentNative INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.bindings.UserAgentNative r0 = new com.apple.mediaservices.amskit.bindings.UserAgentNative
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.UserAgentNative.INSTANCE = r0
            return
    }

    private UserAgentNative() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.StdString
    public static final native java.lang.String create(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1);
}
