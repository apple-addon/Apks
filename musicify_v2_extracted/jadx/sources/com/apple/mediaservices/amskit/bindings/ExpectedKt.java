package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.AMSException;
import kotlin.Metadata;
import p020ai.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aQ\u0010\u0007\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00010\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\f\u0010\u000b\u001aC\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0003¢\u0006\u0004\b\r\u0010\u000b\u001aA\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010\u0000*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"T", "R", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lkotlin/Function1;", "onSuccess", "Lcom/apple/mediaservices/amskit/AMSException;", "onFailure", "fold", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;Loi/l;)Ljava/lang/Object;", "transform", "map", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "mapError", "flatMap", "getOrElse", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ExpectedKt {
    public static final <R, T> Expected<R> flatMap(Expected<T> expected, l<? super T, ? extends Expected<R>> transform) {
        kotlin.jvm.internal.l.g(expected, "<this>");
        kotlin.jvm.internal.l.g(transform, "transform");
        if (expected instanceof Expected.Failure) {
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        if (expected instanceof Expected.Success) {
            return transform.invoke((Object) ((Expected.Success) expected).getValue());
        }
        throw new n();
    }

    public static final <T, R> R fold(Expected<T> expected, l<? super T, ? extends R> onSuccess, l<? super AMSException, ? extends R> onFailure) {
        kotlin.jvm.internal.l.g(expected, "<this>");
        kotlin.jvm.internal.l.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.l.g(onFailure, "onFailure");
        if (expected instanceof Expected.Success) {
            return onSuccess.invoke((Object) ((Expected.Success) expected).getValue());
        }
        if (expected instanceof Expected.Failure) {
            return onFailure.invoke(((Expected.Failure) expected).getException());
        }
        throw new n();
    }

    public static final <R, T extends R> R getOrElse(Expected<T> expected, l<? super AMSException, ? extends R> onFailure) {
        kotlin.jvm.internal.l.g(expected, "<this>");
        kotlin.jvm.internal.l.g(onFailure, "onFailure");
        if (expected instanceof Expected.Success) {
            return (R) ((Expected.Success) expected).getValue();
        }
        if (expected instanceof Expected.Failure) {
            return onFailure.invoke(((Expected.Failure) expected).getException());
        }
        throw new n();
    }

    public static final <R, T> Expected<R> map(Expected<T> expected, l<? super T, ? extends R> transform) {
        kotlin.jvm.internal.l.g(expected, "<this>");
        kotlin.jvm.internal.l.g(transform, "transform");
        if (expected instanceof Expected.Success) {
            return Expected.INSTANCE.success(transform.invoke((Object) ((Expected.Success) expected).getValue()));
        }
        if (!(expected instanceof Expected.Failure)) {
            throw new n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
    }

    public static final <T> Expected<T> mapError(Expected<T> expected, l<? super AMSException, ? extends AMSException> transform) {
        kotlin.jvm.internal.l.g(expected, "<this>");
        kotlin.jvm.internal.l.g(transform, "transform");
        if (expected instanceof Expected.Failure) {
            return Expected.INSTANCE.failure(transform.invoke(((Expected.Failure) expected).getException()));
        }
        if (expected instanceof Expected.Success) {
            return expected;
        }
        throw new n();
    }
}
