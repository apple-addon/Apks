package com.apple.mediaservices.amskit.network;

import com.apple.mediaservices.amskit.bindings.Chrono;
import kotlin.Metadata;
import org.bytedeco.javacpp.BoolPointer;
import org.bytedeco.javacpp.LongPointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002¢\u0006\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, m26487d2 = {"toMsOrNull", "", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;", "valueOrNull", "Lorg/bytedeco/javacpp/LongPointer;", "(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;", "", "Lorg/bytedeco/javacpp/BoolPointer;", "(Lorg/bytedeco/javacpp/BoolPointer;)Ljava/lang/Boolean;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPMetricsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Long toMsOrNull(Chrono.TimePoint.Optional optional) {
        Chrono.TimePoint timePoint = optional.get();
        if (timePoint != null) {
            return Long.valueOf(timePoint.toMs());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long valueOrNull(LongPointer longPointer) {
        if (longPointer != null) {
            if (longPointer.isNull()) {
                longPointer = null;
            }
            if (longPointer != null) {
                return Long.valueOf(longPointer.get());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean valueOrNull(BoolPointer boolPointer) {
        if (boolPointer != null) {
            if (boolPointer.isNull()) {
                boolPointer = null;
            }
            if (boolPointer != null) {
                return Boolean.valueOf(boolPointer.get());
            }
        }
        return null;
    }
}
