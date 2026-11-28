package com.apple.mediaservices.amskit.finance;

import ai.C8538o;
import ai.InterfaceC8527d;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.EventUPtr;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.metrics.MetricsProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\rJ\u0017\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u0017H\u0010¢\u0006\u0002\b\u0019R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "internal", "Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;", "Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEventBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", Event.TOPIC, "", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;", "value", "targetId", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "takeValue", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "takeValue$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FinanceMetricsEvent extends MetricsProvider.Event {
    private final com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent internal;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceMetricsEvent(com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent internal) {
        super(new EventUPtr.FinanceMetricsEventValueType(internal));
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent getInternal() {
        return this.internal;
    }

    @InterfaceC8527d
    public final String getTargetId() {
        throw new C8538o();
    }

    public final void setTargetId(String str) {
        this.internal.withTargetId(str);
    }

    @Override // com.apple.mediaservices.amskit.metrics.MetricsProvider.Event
    public Expected<EventUPtr<?>> takeValue$AMSKit_fullRelease() {
        throw new IllegalStateException("FinanceMetricsEvent cannot be enqueued directly");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceMetricsEvent(AMSKit amsKit, String topic, AndroidBundleInfo bundleInfo) {
        this(new com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent(amsKit.getSessionOrThrow(), topic, BundleInfoWrapper.INSTANCE.invoke(bundleInfo)));
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(topic, "topic");
        C19981l.m26525g(bundleInfo, "bundleInfo");
    }
}
