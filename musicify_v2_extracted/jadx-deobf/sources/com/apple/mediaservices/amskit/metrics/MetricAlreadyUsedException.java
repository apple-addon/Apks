package com.apple.mediaservices.amskit.metrics;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricAlreadyUsedException;", "Lcom/apple/mediaservices/amskit/AMSException;", "<init>", "()V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class MetricAlreadyUsedException extends AMSException {
    public MetricAlreadyUsedException() {
        super(AMSException.ErrorCode.inconsistentState.value, "Metric was already used", Error.INSTANCE.jni(), "", (Throwable) null, (AMSAnyMap) null, 48, (C19976g) null);
    }
}
