package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Raw;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "call", "Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback$Wrapper;", "error", "Lcom/apple/mediaservices/amskit/bindings/Error;", "Wrapper", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorConversionCallback extends FunctionPointer {
    public static final ErrorConversionCallback INSTANCE = new ErrorConversionCallback();

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("::AMSCore::jni::internal")
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback$Wrapper;", "Lorg/bytedeco/javacpp/Pointer;", "e", "", "<init>", "(Ljava/lang/Throwable;)V", "allocate", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Name({"AMSExceptionWrapper"})
    public static final class Wrapper extends Pointer {
        public Wrapper(Throwable e10) {
            l.g(e10, "e");
            allocate(e10);
        }

        private final native void allocate(@Raw Throwable e10);
    }

    private ErrorConversionCallback() {
    }

    @ByVal
    @Name({"errorToAMSException"})
    public final Wrapper call(@ByRef @Const Error error) {
        l.g(error, "error");
        return new Wrapper(ErrorKt.makeException(error));
    }
}
