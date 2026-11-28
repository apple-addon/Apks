package com.apple.mediaservices.amskit.bindings;

import android.system.ErrnoException;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import java.io.IOException;
import java.net.ConnectException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Raw;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Android/Java/JNIException.hpp"})
@Name({"AMSCore::Error"})
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "ThrowableWrapper", "Callback", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ExceptionUtil extends Pointer {
    public static final ExceptionUtil INSTANCE = new ExceptionUtil();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$Callback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "convert", "Lcom/apple/mediaservices/amskit/bindings/Error;", "t", "", "call", "wrapper", "Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$ThrowableWrapper;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Callback extends FunctionPointer {
        private Callback() {
        }

        @ByVal
        @Name({"exceptionToErrorChain"})
        public final Error call(@ByVal ThrowableWrapper wrapper) {
            C19981l.m26525g(wrapper, "wrapper");
            return convert(wrapper.getThrowable());
        }

        public final Error convert(Throwable t9) {
            StdErrorCode stdErrorCodeFromAMSException;
            C19981l.m26525g(t9, "t");
            Throwable cause = t9.getCause();
            Error errorConvert = cause != null ? convert(cause) : null;
            if (t9 instanceof ErrnoException) {
                AMSAnyMapImpl aMSAnyMapImpl = new AMSAnyMapImpl();
                String string = AppleMediaServicesCore.AndroidErrnoCode().getString();
                C19981l.m26524f(string, "getString(...)");
                ErrnoException errnoException = (ErrnoException) t9;
                aMSAnyMapImpl.emplace(string, errnoException.errno);
                StdErrorCode stdErrorCode = ExceptionUtilKt.toStdErrorCode(AppleMediaServicesCore.JNIErrorCode.androidErrnoException);
                String message = errnoException.getMessage();
                return new Error(errorConvert, stdErrorCode, aMSAnyMapImpl, message != null ? message : "");
            }
            if ((t9 instanceof ConnectException) || (t9 instanceof IOException)) {
                stdErrorCodeFromAMSException = ExceptionUtilKt.toStdErrorCode(AppleMediaServicesCore.NetworkErrorCode.failedToConnect);
            } else if (t9 instanceof CancellationException) {
                stdErrorCodeFromAMSException = ExceptionUtilKt.toStdErrorCode(AppleMediaServicesCore.ErrorCode.cancelled);
            } else {
                stdErrorCodeFromAMSException = t9 instanceof AMSException ? StdErrorCode.INSTANCE.fromAMSException((AMSException) t9) : ExceptionUtilKt.toStdErrorCode(AppleMediaServicesCore.JNIErrorCode.jniError);
            }
            String message2 = t9.getMessage();
            return new Error(errorConvert, stdErrorCodeFromAMSException, message2 != null ? message2 : "");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("::AMSCore::jni")
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 ¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$ThrowableWrapper;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getThrowable", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class ThrowableWrapper extends Pointer {
        @ByVal
        @MemberGetter
        @Raw
        @Name({"throwable"})
        public final native Throwable getThrowable();
    }

    private ExceptionUtil() {
    }
}
