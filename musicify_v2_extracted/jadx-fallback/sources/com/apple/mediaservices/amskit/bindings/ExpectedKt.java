package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aQ\u0010\u0007\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00010\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\f\u0010\u000b\u001aC\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0003¢\u0006\u0004\b\r\u0010\u000b\u001aA\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010\u0000*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"T", "R", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lkotlin/Function1;", "onSuccess", "Lcom/apple/mediaservices/amskit/AMSException;", "onFailure", "fold", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;Loi/l;)Ljava/lang/Object;", "transform", "map", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "mapError", "flatMap", "getOrElse", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ExpectedKt {
    public static final <R, T> com.apple.mediaservices.amskit.bindings.Expected<R> flatMap(com.apple.mediaservices.amskit.bindings.Expected<T> r1, p308oi.l<? super T, ? extends com.apple.mediaservices.amskit.bindings.Expected<R>> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r0 == 0) goto L1b
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()
            com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
            return r1
        L1b:
            boolean r0 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L2c
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Object r1 = r2.invoke(r1)
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
            return r1
        L2c:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public static final <T, R> R fold(com.apple.mediaservices.amskit.bindings.Expected<T> r1, p308oi.l<? super T, ? extends R> r2, p308oi.l<? super com.apple.mediaservices.amskit.AMSException, ? extends R> r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onSuccess"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onFailure"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L1e
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Object r1 = r2.invoke(r1)
            return r1
        L1e:
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r2 == 0) goto L2d
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()
            java.lang.Object r1 = r3.invoke(r1)
            return r1
        L2d:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public static final <R, T extends R> R getOrElse(com.apple.mediaservices.amskit.bindings.Expected<T> r1, p308oi.l<? super com.apple.mediaservices.amskit.AMSException, ? extends R> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onFailure"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L15
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1
            java.lang.Object r1 = r1.getValue()
            return r1
        L15:
            boolean r0 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r0 == 0) goto L24
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()
            java.lang.Object r1 = r2.invoke(r1)
            return r1
        L24:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public static final <R, T> com.apple.mediaservices.amskit.bindings.Expected<R> map(com.apple.mediaservices.amskit.bindings.Expected<T> r1, p308oi.l<? super T, ? extends R> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L1f
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1
            java.lang.Object r1 = r1.getValue()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            java.lang.Object r1 = r2.invoke(r1)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r0.success(r1)
            return r1
        L1f:
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r2 == 0) goto L30
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
            return r1
        L30:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public static final <T> com.apple.mediaservices.amskit.bindings.Expected<T> mapError(com.apple.mediaservices.amskit.bindings.Expected<T> r1, p308oi.l<? super com.apple.mediaservices.amskit.AMSException, ? extends com.apple.mediaservices.amskit.AMSException> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r0 == 0) goto L21
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()
            java.lang.Object r1 = r2.invoke(r1)
            com.apple.mediaservices.amskit.AMSException r1 = (com.apple.mediaservices.amskit.AMSException) r1
            com.apple.mediaservices.amskit.bindings.Expected r1 = r0.failure(r1)
            return r1
        L21:
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r2 == 0) goto L26
            return r1
        L26:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }
}
