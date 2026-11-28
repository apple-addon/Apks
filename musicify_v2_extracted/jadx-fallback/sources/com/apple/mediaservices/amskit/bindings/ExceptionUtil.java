package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Android/Java/JNIException.hpp"})
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Error"})
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "ThrowableWrapper", "Callback", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExceptionUtil extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.ExceptionUtil INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$Callback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "convert", "Lcom/apple/mediaservices/amskit/bindings/Error;", "t", "", "call", "wrapper", "Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$ThrowableWrapper;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Callback extends org.bytedeco.javacpp.FunctionPointer {
        private Callback() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"exceptionToErrorChain"})
        public final com.apple.mediaservices.amskit.bindings.Error call(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ExceptionUtil.ThrowableWrapper r2) {
                r1 = this;
                java.lang.String r0 = "wrapper"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Throwable r2 = r2.getThrowable()
                com.apple.mediaservices.amskit.bindings.Error r1 = r1.convert(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.Error convert(java.lang.Throwable r5) {
                r4 = this;
                java.lang.String r0 = "t"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.Throwable r0 = r5.getCause()
                if (r0 == 0) goto L10
                com.apple.mediaservices.amskit.bindings.Error r4 = r4.convert(r0)
                goto L11
            L10:
                r4 = 0
            L11:
                boolean r0 = r5 instanceof android.system.ErrnoException
                java.lang.String r1 = ""
                if (r0 == 0) goto L44
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl
                r0.<init>()
                org.bytedeco.javacpp.BytePointer r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AndroidErrnoCode()
                java.lang.String r2 = r2.getString()
                java.lang.String r3 = "getString(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                android.system.ErrnoException r5 = (android.system.ErrnoException) r5
                int r3 = r5.errno
                r0.emplace(r2, r3)
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.androidErrnoException
                com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
                com.apple.mediaservices.amskit.bindings.Error r3 = new com.apple.mediaservices.amskit.bindings.Error
                java.lang.String r5 = r5.getMessage()
                if (r5 != 0) goto L3f
                goto L40
            L3f:
                r1 = r5
            L40:
                r3.<init>(r4, r2, r0, r1)
                return r3
            L44:
                boolean r0 = r5 instanceof java.net.ConnectException
                if (r0 == 0) goto L4f
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.failedToConnect
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r0)
                goto L79
            L4f:
                boolean r0 = r5 instanceof java.io.IOException
                if (r0 == 0) goto L5a
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.failedToConnect
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r0)
                goto L79
            L5a:
                boolean r0 = r5 instanceof java.util.concurrent.CancellationException
                if (r0 == 0) goto L65
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.cancelled
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r0)
                goto L79
            L65:
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.AMSException
                if (r0 == 0) goto L73
                com.apple.mediaservices.amskit.bindings.StdErrorCode$Companion r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.Companion
                r2 = r5
                com.apple.mediaservices.amskit.AMSException r2 = (com.apple.mediaservices.amskit.AMSException) r2
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = r0.fromAMSException(r2)
                goto L79
            L73:
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniError
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r0)
            L79:
                com.apple.mediaservices.amskit.bindings.Error r2 = new com.apple.mediaservices.amskit.bindings.Error
                java.lang.String r5 = r5.getMessage()
                if (r5 != 0) goto L82
                goto L83
            L82:
                r1 = r5
            L83:
                r2.<init>(r4, r0, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::jni")
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 ¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$ThrowableWrapper;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getThrowable", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ThrowableWrapper extends org.bytedeco.javacpp.Pointer {
        public ThrowableWrapper() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Raw
        @org.bytedeco.javacpp.annotation.Name({"throwable"})
        public final native java.lang.Throwable getThrowable();
    }

    static {
            com.apple.mediaservices.amskit.bindings.ExceptionUtil r0 = new com.apple.mediaservices.amskit.bindings.ExceptionUtil
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.ExceptionUtil.INSTANCE = r0
            return
    }

    private ExceptionUtil() {
            r0 = this;
            r0.<init>()
            return
    }
}
