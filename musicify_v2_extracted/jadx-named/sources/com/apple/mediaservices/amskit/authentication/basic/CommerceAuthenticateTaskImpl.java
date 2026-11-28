package com.apple.mediaservices.amskit.authentication.basic;

import com.apple.mediaservices.amskit.bindings.AuthenticateResultTask;
import com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptions;
import com.apple.mediaservices.amskit.bindings.Session;
import kotlin.Metadata;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Accounts/Authentication/Commerce/CommerceAuthenticateTask.hpp"})
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 ¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTaskImpl;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "options", "Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CommerceAuthenticateTaskImpl {
    public static final CommerceAuthenticateTaskImpl INSTANCE = new CommerceAuthenticateTaskImpl();

    private CommerceAuthenticateTaskImpl() {
    }

    @ByVal
    @Namespace("AMSCore::CommerceAuthenticateTask")
    public static final native AuthenticateResultTask perform(@ByVal Session session, @ByRef(true) CommerceAuthenticateTaskOptions options);
}
