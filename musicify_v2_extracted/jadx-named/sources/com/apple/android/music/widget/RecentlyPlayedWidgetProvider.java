package com.apple.android.music.widget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.glance.appwidget.AbstractC9045a;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20638m;
import mc.C20618O;
import p520Z2.AbstractC8116f0;
import p753lh.C20390b;
import p897uc.C23453J;
import p897uc.C23458e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m26487d2 = {"Lcom/apple/android/music/widget/RecentlyPlayedWidgetProvider;", "Landroidx/glance/appwidget/a;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecentlyPlayedWidgetProvider extends AbstractC9045a {

    /* JADX INFO: renamed from: c */
    public final AbstractC8116f0 f52964c;

    public RecentlyPlayedWidgetProvider() {
        C23458e glanceAppWidget = C23458e.f78347c;
        C19981l.m26525g(glanceAppWidget, "glanceAppWidget");
        this.f52964c = glanceAppWidget;
    }

    @Override // androidx.glance.appwidget.AbstractC9045a
    /* JADX INFO: renamed from: e, reason: from getter */
    public final AbstractC8116f0 getF52966c() {
        return this.f52964c;
    }

    @Override // androidx.glance.appwidget.AbstractC9045a, android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i10, Bundle newOptions) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(appWidgetManager, "appWidgetManager");
        C19981l.m26525g(newOptions, "newOptions");
        C20618O.f66915a.getClass();
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i10, newOptions);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        C23453J.f78323c.getClass();
        C20390b c20390bM26863b = C20390b.m26863b();
        C23453J.a aVar = C23453J.f78328h;
        if (c20390bM26863b.m26866e(aVar)) {
            c20390bM26863b.m26873l(aVar);
        }
        super.onDisabled(context);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        super.onEnabled(context);
        C23453J.f78323c.getClass();
        C23453J.m29745i();
    }

    @Override // androidx.glance.appwidget.AbstractC9045a, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(intent, "intent");
        super.onReceive(context, intent);
    }

    @Override // androidx.glance.appwidget.AbstractC9045a, android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(appWidgetManager, "appWidgetManager");
        C19981l.m26525g(appWidgetIds, "appWidgetIds");
        super.onUpdate(context, appWidgetManager, appWidgetIds);
        C23453J c23453j = C23453J.f78323c;
        c23453j.getClass();
        C23453J.m29745i();
        AbstractC20638m.m27198g(c23453j, context, appWidgetIds, 4);
    }
}
