package com.apple.android.music.metrics;

import java.util.HashMap;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;

/* JADX INFO: renamed from: com.apple.android.music.metrics.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13330a implements InterfaceC3945q {

    /* JADX INFO: renamed from: a */
    public final String f46658a;

    /* JADX INFO: renamed from: b */
    public final String f46659b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3945q f46660c;

    public C13330a(String str, String str2, InterfaceC3945q interfaceC3945q) {
        this.f46659b = str;
        this.f46658a = str2;
        this.f46660c = interfaceC3945q;
    }

    @Override // p282N8.InterfaceC3945q
    public final C3932d getMetricImpressionLogger() {
        return this.f46660c.getMetricImpressionLogger();
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return this.f46659b + "_" + this.f46658a;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return this.f46660c.getMetricPageContext();
    }

    @Override // p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return this.f46658a;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return this.f46659b;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return this.f46660c.getMetricPageUrl();
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefApp() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50253h0() {
        return true;
    }

    @Override // p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return this.f46660c.isMetricImpressionEnabled();
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return this.f46660c.getIsPageReadyForMetric();
    }
}
