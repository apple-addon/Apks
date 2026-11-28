package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "call", "Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback$Wrapper;", "error", "Lcom/apple/mediaservices/amskit/bindings/Error;", "Wrapper", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorConversionCallback extends org.bytedeco.javacpp.FunctionPointer {
    public static final com.apple.mediaservices.amskit.bindings.ErrorConversionCallback INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::jni::internal")
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback$Wrapper;", "Lorg/bytedeco/javacpp/Pointer;", "e", "", "<init>", "(Ljava/lang/Throwable;)V", "allocate", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"AMSExceptionWrapper"})
    public static final class Wrapper extends org.bytedeco.javacpp.Pointer {
        public Wrapper(java.lang.Throwable r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        private final native void allocate(@org.bytedeco.javacpp.annotation.Raw java.lang.Throwable r1);
    }

    static {
            com.apple.mediaservices.amskit.bindings.ErrorConversionCallback r0 = new com.apple.mediaservices.amskit.bindings.ErrorConversionCallback
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.ErrorConversionCallback.INSTANCE = r0
            return
    }

    private ErrorConversionCallback() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"errorToAMSException"})
    public final com.apple.mediaservices.amskit.bindings.ErrorConversionCallback.Wrapper call(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Error r1) {
            r0 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.ErrorConversionCallback$Wrapper r0 = new com.apple.mediaservices.amskit.bindings.ErrorConversionCallback$Wrapper
            com.apple.mediaservices.amskit.AMSException r1 = com.apple.mediaservices.amskit.bindings.ErrorKt.access$makeException(r1)
            r0.<init>(r1)
            return r0
    }
}
