package com.apple.mediaservices.amskit.authentication.basic;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Accounts/Authentication/Commerce/CommerceAuthenticateTask.hpp"})
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTaskImpl;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "options", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommerceAuthenticateTaskImpl {
    public static final com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTaskImpl INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTaskImpl r0 = new com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTaskImpl
            r0.<init>()
            com.apple.mediaservices.amskit.authentication.basic.CommerceAuthenticateTaskImpl.INSTANCE = r0
            return
    }

    private CommerceAuthenticateTaskImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::CommerceAuthenticateTask")
    public static final native com.apple.mediaservices.amskit.bindings.AuthenticateResultTask perform(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptions r1);
}
