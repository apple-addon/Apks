package com.apple.mediaservices.amskit.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricAlreadyUsedException;", "Lcom/apple/mediaservices/amskit/AMSException;", "<init>", "()V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class MetricAlreadyUsedException extends com.apple.mediaservices.amskit.AMSException {
    public MetricAlreadyUsedException() {
            r11 = this;
            com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
            int r0 = r0.value
            long r2 = (long) r0
            com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
            java.lang.String r5 = r0.jni()
            r9 = 48
            r10 = 0
            java.lang.String r4 = "Metric was already used"
            java.lang.String r6 = ""
            r7 = 0
            r8 = 0
            r1 = r11
            r1.<init>(r2, r4, r5, r6, r7, r8, r9, r10)
            return
    }
}
