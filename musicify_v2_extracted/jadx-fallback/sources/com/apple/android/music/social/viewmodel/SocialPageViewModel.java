package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/common/StoreResponseViewModel;", "", "metricsPageRenderEvent", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "hasLoggedPageEvent", "", "logPageEventOnce", "", "provider", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SocialPageViewModel extends com.apple.android.music.common.StoreResponseViewModel<java.lang.Object> {
    public static final int $stable = 8;
    private boolean hasLoggedPageEvent;

    public SocialPageViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r2) {
            r1 = this;
            java.lang.String r0 = "metricsPageRenderEvent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            return
    }

    public final void logPageEventOnce(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r2.hasLoggedPageEvent
            if (r0 == 0) goto L5
            goto L22
        L5:
            N8.q r0 = com.apple.android.music.metrics.b.p(r3)
            java.lang.String r1 = "getMetricsProvider(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r1 = r0.isPageReadyForMetric()
            if (r1 == 0) goto L22
            boolean r0 = r0.isMetricEnabled()
            if (r0 != 0) goto L1b
            goto L22
        L1b:
            r0 = 1
            r2.hasLoggedPageEvent = r0
            r2 = 0
            com.apple.android.music.metrics.c.i(r3, r2)
        L22:
            return
    }
}
