package com.apple.mediaservices.amskit.bindings;

import ai.C8537n;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007J\b\u0010\u0007\u001a\u00020\bH$J\r\u0010\t\u001a\u00028\u0000H$¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH$¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/NativeExpected;", "T", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toExpected", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "hasValue", "", "value", "()Ljava/lang/Object;", "error", "Lcom/apple/mediaservices/amskit/bindings/Error;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class NativeExpected<T> extends Pointer {
    public abstract Error error();

    public abstract boolean hasValue();

    public final Expected<T> toExpected() {
        Expected<T> expectedFailure;
        try {
            boolean zHasValue = hasValue();
            if (zHasValue) {
                expectedFailure = Expected.INSTANCE.success(value());
            } else {
                if (zHasValue) {
                    throw new C8537n();
                }
                expectedFailure = Expected.INSTANCE.failure(error().toException());
            }
            close();
            return expectedFailure;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(this, th2);
                throw th3;
            }
        }
    }

    public abstract T value();
}
