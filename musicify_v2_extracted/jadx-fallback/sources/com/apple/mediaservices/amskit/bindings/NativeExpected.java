package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007J\b\u0010\u0007\u001a\u00020\bH$J\r\u0010\t\u001a\u00028\u0000H$¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH$¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/NativeExpected;", "T", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toExpected", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "hasValue", "", "value", "()Ljava/lang/Object;", "error", "Lcom/apple/mediaservices/amskit/bindings/Error;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class NativeExpected<T> extends org.bytedeco.javacpp.Pointer {
    public NativeExpected() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract com.apple.mediaservices.amskit.bindings.Error error();

    public abstract boolean hasValue();

    public final com.apple.mediaservices.amskit.bindings.Expected<T> toExpected() {
            r2 = this;
            boolean r0 = r2.hasValue()     // Catch: java.lang.Throwable -> L12
            r1 = 1
            if (r0 != r1) goto L14
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r2.value()     // Catch: java.lang.Throwable -> L12
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r1)     // Catch: java.lang.Throwable -> L12
            goto L24
        L12:
            r0 = move-exception
            goto L2e
        L14:
            if (r0 != 0) goto L28
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion     // Catch: java.lang.Throwable -> L12
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.error()     // Catch: java.lang.Throwable -> L12
            com.apple.mediaservices.amskit.AMSException r1 = r1.toException()     // Catch: java.lang.Throwable -> L12
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r1)     // Catch: java.lang.Throwable -> L12
        L24:
            r2.close()
            return r0
        L28:
            ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            throw r0     // Catch: java.lang.Throwable -> L12
        L2e:
            throw r0     // Catch: java.lang.Throwable -> L2f
        L2f:
            r1 = move-exception
            N5.b0.b(r2, r0)
            throw r1
    }

    public abstract T value();
}
