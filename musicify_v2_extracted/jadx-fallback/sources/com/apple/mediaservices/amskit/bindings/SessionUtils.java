package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Utils/Session.hpp", "AMSKit/Android/Java/SessionUtils.hpp"})
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/SessionUtils;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "call", "Lcom/apple/mediaservices/amskit/bindings/ExpectedSession;", "amsKit", "Lcom/apple/mediaservices/amskit/bindings/SessionUtils$Wrapper;", "Wrapper", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionUtils extends org.bytedeco.javacpp.FunctionPointer {
    public static final com.apple.mediaservices.amskit.bindings.SessionUtils INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::Internal")
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 ¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/SessionUtils$Wrapper;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "value", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"SessionWrapper"})
    public static final class Wrapper extends org.bytedeco.javacpp.Pointer {
        public Wrapper() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.MemberGetter
        public final native java.lang.Object value();
    }

    static {
            com.apple.mediaservices.amskit.bindings.SessionUtils r0 = new com.apple.mediaservices.amskit.bindings.SessionUtils
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.SessionUtils.INSTANCE = r0
            return
    }

    private SessionUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"amsKitToSession"})
    public final com.apple.mediaservices.amskit.bindings.ExpectedSession call(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.SessionUtils.Wrapper r3) {
            r2 = this;
            java.lang.String r2 = "amsKitToSession was provided the wrong type. Expected "
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r3 = r3.value()     // Catch: java.lang.Throwable -> L52
            boolean r0 = r3 instanceof com.apple.mediaservices.amskit.AMSKit     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L20
            com.apple.mediaservices.amskit.bindings.Session r2 = new com.apple.mediaservices.amskit.bindings.Session     // Catch: java.lang.Throwable -> L52
            com.apple.mediaservices.amskit.AMSKit r3 = (com.apple.mediaservices.amskit.AMSKit) r3     // Catch: java.lang.Throwable -> L52
            com.apple.mediaservices.amskit.bindings.Session r3 = r3.getSessionOrThrow()     // Catch: java.lang.Throwable -> L52
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L52
            com.apple.mediaservices.amskit.bindings.ExpectedSession r3 = new com.apple.mediaservices.amskit.bindings.ExpectedSession     // Catch: java.lang.Throwable -> L52
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L52
            return r3
        L20:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L52
            java.lang.Class<com.apple.mediaservices.amskit.AMSKit> r2 = com.apple.mediaservices.amskit.AMSKit.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a     // Catch: java.lang.Throwable -> L52
            vi.d r2 = r1.b(r2)     // Catch: java.lang.Throwable -> L52
            java.lang.String r2 = r2.h()     // Catch: java.lang.Throwable -> L52
            r0.append(r2)     // Catch: java.lang.Throwable -> L52
            java.lang.String r2 = " but found "
            r0.append(r2)     // Catch: java.lang.Throwable -> L52
            java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Throwable -> L52
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L52
            r0.append(r2)     // Catch: java.lang.Throwable -> L52
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L52
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L52
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L52
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L52
            throw r3     // Catch: java.lang.Throwable -> L52
        L52:
            r2 = move-exception
            com.apple.mediaservices.amskit.bindings.ExpectedSession r3 = new com.apple.mediaservices.amskit.bindings.ExpectedSession
            com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
            com.apple.mediaservices.amskit.bindings.Error r2 = r0.exceptionToError(r2)
            r3.<init>(r2)
            return r3
    }
}
