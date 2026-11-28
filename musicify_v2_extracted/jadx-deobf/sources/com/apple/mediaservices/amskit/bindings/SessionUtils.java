package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.AMSKit;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Utils/Session.hpp", "AMSKit/Android/Java/SessionUtils.hpp"})
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/SessionUtils;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "call", "Lcom/apple/mediaservices/amskit/bindings/ExpectedSession;", "amsKit", "Lcom/apple/mediaservices/amskit/bindings/SessionUtils$Wrapper;", "Wrapper", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SessionUtils extends FunctionPointer {
    public static final SessionUtils INSTANCE = new SessionUtils();

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("::AMSCore::Internal")
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 ¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/SessionUtils$Wrapper;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "value", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"SessionWrapper"})
    public static final class Wrapper extends Pointer {
        @ByVal
        @MemberGetter
        public final native Object value();
    }

    private SessionUtils() {
    }

    @ByVal
    @Name({"amsKitToSession"})
    public final ExpectedSession call(@ByVal Wrapper amsKit) {
        C19981l.m26525g(amsKit, "amsKit");
        try {
            Object objValue = amsKit.value();
            if (objValue instanceof AMSKit) {
                return new ExpectedSession(new Session(((AMSKit) objValue).getSessionOrThrow()));
            }
            throw new IllegalArgumentException(("amsKitToSession was provided the wrong type. Expected " + C19965G.f64588a.mo26494b(AMSKit.class).mo26514h() + " but found " + objValue.getClass().getName()).toString());
        } catch (Throwable th2) {
            return new ExpectedSession(Error.INSTANCE.exceptionToError(th2));
        }
    }
}
