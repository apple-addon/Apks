package com.apple.android.music.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/apple/android/music/widget/RecommendationsWidgetProvider;", "Landroidx/glance/appwidget/a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendationsWidgetProvider extends androidx.glance.appwidget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z2.AbstractC2753f0 f51578c;

    public RecommendationsWidgetProvider() {
            r2 = this;
            vc.g r0 = p439vc.g.f77621c
            java.lang.String r1 = "glanceAppWidget"
            kotlin.jvm.internal.l.g(r0, r1)
            r2.<init>()
            r2.f51578c = r0
            return
    }

    @Override // androidx.glance.appwidget.a
    public final Z2.AbstractC2753f0 e() {
            r0 = this;
            Z2.f0 r0 = r0.f51578c
            return r0
    }

    @Override // androidx.glance.appwidget.a, android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(android.content.Context r2, android.appwidget.AppWidgetManager r3, int r4, android.os.Bundle r5) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "appWidgetManager"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "newOptions"
            kotlin.jvm.internal.l.g(r5, r0)
            mc.O r0 = p263mc.O.f65263a
            r0.getClass()
            super.onAppWidgetOptionsChanged(r2, r3, r4, r5)
            return
    }

    @Override // androidx.glance.appwidget.a, android.appwidget.AppWidgetProvider
    public final void onUpdate(android.content.Context r2, android.appwidget.AppWidgetManager r3, int[] r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "appWidgetManager"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "appWidgetIds"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onUpdate(r2, r3, r4)
            vc.q r1 = p439vc.q.f77654c
            p263mc.AbstractC5489h.g(r1, r4)
            return
    }
}
