package com.apple.android.music.social.viewmodel;

import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p282N8.InterfaceC3945q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/common/StoreResponseViewModel;", "", "metricsPageRenderEvent", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "hasLoggedPageEvent", "", "logPageEventOnce", "", "provider", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class SocialPageViewModel extends StoreResponseViewModel<Object> {
    public static final int $stable = 8;
    private boolean hasLoggedPageEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialPageViewModel(PageRenderEvent metricsPageRenderEvent) {
        super(metricsPageRenderEvent);
        C19981l.m26525g(metricsPageRenderEvent, "metricsPageRenderEvent");
    }

    public final void logPageEventOnce(Object provider) {
        if (this.hasLoggedPageEvent) {
            return;
        }
        InterfaceC3945q interfaceC3945qM16917p = EnumC13331b.m16917p(provider);
        C19981l.m26524f(interfaceC3945qM16917p, "getMetricsProvider(...)");
        if (interfaceC3945qM16917p.getF27291b() && interfaceC3945qM16917p.getF50353g0()) {
            this.hasLoggedPageEvent = true;
            C13332c.m16938i(provider, null);
        }
    }
}
