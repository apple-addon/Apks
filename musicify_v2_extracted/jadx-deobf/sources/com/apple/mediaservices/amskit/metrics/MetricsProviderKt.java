package com.apple.mediaservices.amskit.metrics;

import ai.C8537n;
import com.apple.mediaservices.amskit.bindings.EventUPtr;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.MetricsVector;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¨\u0006\u0005"}, m26487d2 = {"toCppVector", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/MetricsVector;", "", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MetricsProviderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Expected<MetricsVector> toCppVector(List<? extends MetricsProvider.Event> list) {
        MetricsVector metricsVector = new MetricsVector();
        metricsVector.reserve(list.size());
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Expected<EventUPtr<?>> expectedTakeValue$AMSKit_fullRelease = ((MetricsProvider.Event) it.next()).takeValue$AMSKit_fullRelease();
            if (!(expectedTakeValue$AMSKit_fullRelease instanceof Expected.Success)) {
                if (!(expectedTakeValue$AMSKit_fullRelease instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                return Expected.INSTANCE.failure(((Expected.Failure) expectedTakeValue$AMSKit_fullRelease).getException());
            }
            metricsVector.emplace_back((EventUPtr) ((Expected.Success) expectedTakeValue$AMSKit_fullRelease).getValue());
        }
        return Expected.INSTANCE.success(metricsVector);
    }
}
