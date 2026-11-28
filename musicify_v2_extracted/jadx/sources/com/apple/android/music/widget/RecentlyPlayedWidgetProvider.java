package com.apple.android.music.widget;

import Z2.AbstractC2753f0;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.glance.appwidget.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p248lh.b;
import p263mc.AbstractC5494m;
import p263mc.O;
import p421uc.C6297e;
import p421uc.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/apple/android/music/widget/RecentlyPlayedWidgetProvider;", "Landroidx/glance/appwidget/a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlyPlayedWidgetProvider extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2753f0 f51576c;

    public RecentlyPlayedWidgetProvider() {
        C6297e glanceAppWidget = C6297e.f76598c;
        l.g(glanceAppWidget, "glanceAppWidget");
        this.f51576c = glanceAppWidget;
    }

    @Override // androidx.glance.appwidget.a
    /* JADX INFO: renamed from: e, reason: from getter */
    public final AbstractC2753f0 getF51578c() {
        return this.f51576c;
    }

    @Override // androidx.glance.appwidget.a, android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i10, Bundle newOptions) {
        l.g(context, "context");
        l.g(appWidgetManager, "appWidgetManager");
        l.g(newOptions, "newOptions");
        O.f65263a.getClass();
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i10, newOptions);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        J.f76574c.getClass();
        b bVarB = b.b();
        J.a aVar = J.f76579h;
        if (bVarB.e(aVar)) {
            bVarB.l(aVar);
        }
        super.onDisabled(context);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        super.onEnabled(context);
        J.f76574c.getClass();
        J.i();
    }

    @Override // androidx.glance.appwidget.a, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        l.g(context, "context");
        l.g(intent, "intent");
        super.onReceive(context, intent);
    }

    @Override // androidx.glance.appwidget.a, android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        l.g(context, "context");
        l.g(appWidgetManager, "appWidgetManager");
        l.g(appWidgetIds, "appWidgetIds");
        super.onUpdate(context, appWidgetManager, appWidgetIds);
        J j10 = J.f76574c;
        j10.getClass();
        J.i();
        AbstractC5494m.g(j10, context, appWidgetIds, 4);
    }
}
