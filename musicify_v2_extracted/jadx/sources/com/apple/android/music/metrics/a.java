package com.apple.android.music.metrics;

import N8.q;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f45418c;

    public a(String str, String str2, q qVar) {
        this.f45417b = str;
        this.f45416a = str2;
        this.f45418c = qVar;
    }

    @Override // N8.q
    public final N8.d getMetricImpressionLogger() {
        return this.f45418c.getMetricImpressionLogger();
    }

    @Override // N8.q
    public final String getMetricPage() {
        return this.f45417b + "_" + this.f45416a;
    }

    @Override // N8.q
    public final String getMetricPageContext() {
        return this.f45418c.getMetricPageContext();
    }

    @Override // N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageId() {
        return this.f45416a;
    }

    @Override // N8.q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageType() {
        return this.f45417b;
    }

    @Override // N8.q
    public final String getMetricPageUrl() {
        return this.f45418c.getMetricPageUrl();
    }

    @Override // N8.q
    public final String getRefApp() {
        return null;
    }

    @Override // N8.q
    public final String getRefUrl() {
        return null;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48888h0() {
        return true;
    }

    @Override // N8.q
    public final boolean isMetricImpressionEnabled() {
        return this.f45418c.isMetricImpressionEnabled();
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return this.f45418c.getIsPageReadyForMetric();
    }
}
