package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002¢\u0006\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"toMsOrNull", "", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;", "valueOrNull", "Lorg/bytedeco/javacpp/LongPointer;", "(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;", "", "Lorg/bytedeco/javacpp/BoolPointer;", "(Lorg/bytedeco/javacpp/BoolPointer;)Ljava/lang/Boolean;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HTTPMetricsKt {
    public static final /* synthetic */ java.lang.Long access$toMsOrNull(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r0) {
            java.lang.Long r0 = toMsOrNull(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Boolean access$valueOrNull(org.bytedeco.javacpp.BoolPointer r0) {
            java.lang.Boolean r0 = valueOrNull(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Long access$valueOrNull(org.bytedeco.javacpp.LongPointer r0) {
            java.lang.Long r0 = valueOrNull(r0)
            return r0
    }

    private static final java.lang.Long toMsOrNull(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r2) {
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r2 = r2.get()
            if (r2 == 0) goto Lf
            long r0 = r2.toMs()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        Lf:
            r2 = 0
            return r2
    }

    private static final java.lang.Boolean valueOrNull(org.bytedeco.javacpp.BoolPointer r2) {
            r0 = 0
            if (r2 == 0) goto L16
            boolean r1 = r2.isNull()
            if (r1 != 0) goto La
            goto Lb
        La:
            r2 = r0
        Lb:
            if (r2 == 0) goto L16
            boolean r2 = r2.get()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L16:
            return r0
    }

    private static final java.lang.Long valueOrNull(org.bytedeco.javacpp.LongPointer r2) {
            r0 = 0
            if (r2 == 0) goto L16
            boolean r1 = r2.isNull()
            if (r1 != 0) goto La
            goto Lb
        La:
            r2 = r0
        Lb:
            if (r2 == 0) goto L16
            long r0 = r2.get()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            return r0
    }
}
