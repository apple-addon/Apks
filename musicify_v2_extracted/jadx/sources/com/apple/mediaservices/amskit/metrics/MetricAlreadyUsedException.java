package com.apple.mediaservices.amskit.metrics;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricAlreadyUsedException;", "Lcom/apple/mediaservices/amskit/AMSException;", "<init>", "()V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class MetricAlreadyUsedException extends AMSException {
    public MetricAlreadyUsedException() {
        super(AMSException.ErrorCode.inconsistentState.value, "Metric was already used", Error.INSTANCE.jni(), "", (Throwable) null, (AMSAnyMap) null, 48, (C5263g) null);
    }
}
