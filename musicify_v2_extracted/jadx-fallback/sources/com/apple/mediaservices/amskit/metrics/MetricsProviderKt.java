package com.apple.mediaservices.amskit.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¨\u0006\u0005"}, d2 = {"toCppVector", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/MetricsVector;", "", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MetricsProviderKt {
    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected access$toCppVector(java.util.List r0) {
            com.apple.mediaservices.amskit.bindings.Expected r0 = toCppVector(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.MetricsVector> toCppVector(java.util.List<? extends com.apple.mediaservices.amskit.metrics.MetricsProvider.Event> r3) {
            com.apple.mediaservices.amskit.bindings.MetricsVector r0 = new com.apple.mediaservices.amskit.bindings.MetricsVector
            r0.<init>()
            int r1 = r3.size()
            long r1 = (long) r1
            r0.reserve(r1)
            java.util.Iterator r3 = r3.iterator()
        L11:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L48
            java.lang.Object r1 = r3.next()
            com.apple.mediaservices.amskit.metrics.MetricsProvider$Event r1 = (com.apple.mediaservices.amskit.metrics.MetricsProvider.Event) r1
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.takeValue$AMSKit_fullRelease()
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r2 == 0) goto L31
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1
            java.lang.Object r1 = r1.getValue()
            com.apple.mediaservices.amskit.bindings.EventUPtr r1 = (com.apple.mediaservices.amskit.bindings.EventUPtr) r1
            r0.emplace_back(r1)
            goto L11
        L31:
            boolean r3 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r3 == 0) goto L42
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
            com.apple.mediaservices.amskit.AMSException r3 = r1.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r3 = r0.failure(r3)
            return r3
        L42:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L48:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r3 = r3.success(r0)
            return r3
    }
}
