package com.apple.android.music.widget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import androidx.glance.appwidget.AbstractC9045a;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20633h;
import mc.C20618O;
import p520Z2.AbstractC8116f0;
import vc.C23728g;
import vc.C23738q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m26487d2 = {"Lcom/apple/android/music/widget/RecommendationsWidgetProvider;", "Landroidx/glance/appwidget/a;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecommendationsWidgetProvider extends AbstractC9045a {

    /* JADX INFO: renamed from: c */
    public final AbstractC8116f0 f52966c;

    public RecommendationsWidgetProvider() {
        C23728g glanceAppWidget = C23728g.f79380c;
        C19981l.m26525g(glanceAppWidget, "glanceAppWidget");
        this.f52966c = glanceAppWidget;
    }

    @Override // androidx.glance.appwidget.AbstractC9045a
    /* JADX INFO: renamed from: e, reason: from getter */
    public final AbstractC8116f0 getF52966c() {
        return this.f52966c;
    }

    @Override // androidx.glance.appwidget.AbstractC9045a, android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i10, Bundle newOptions) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(appWidgetManager, "appWidgetManager");
        C19981l.m26525g(newOptions, "newOptions");
        C20618O.f66915a.getClass();
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i10, newOptions);
    }

    @Override // androidx.glance.appwidget.AbstractC9045a, android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(appWidgetManager, "appWidgetManager");
        C19981l.m26525g(appWidgetIds, "appWidgetIds");
        super.onUpdate(context, appWidgetManager, appWidgetIds);
        AbstractC20633h.m27189g(C23738q.f79413c, appWidgetIds);
    }
}
