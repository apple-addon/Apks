package com.apple.android.music.widget;

import Z2.AbstractC2753f0;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import androidx.glance.appwidget.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p263mc.AbstractC5494m;
import p263mc.O;
import p401tc.d;
import p401tc.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/apple/android/music/widget/RadioWidgetReceiver;", "Landroidx/glance/appwidget/a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioWidgetReceiver extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2753f0 f51575c;

    public RadioWidgetReceiver() {
        d glanceAppWidget = d.f76228c;
        l.g(glanceAppWidget, "glanceAppWidget");
        this.f51575c = glanceAppWidget;
    }

    @Override // androidx.glance.appwidget.a
    /* JADX INFO: renamed from: e, reason: from getter */
    public final AbstractC2753f0 getF51578c() {
        return this.f51575c;
    }

    @Override // androidx.glance.appwidget.a, android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i10, Bundle newOptions) {
        l.g(context, "context");
        l.g(appWidgetManager, "appWidgetManager");
        l.g(newOptions, "newOptions");
        O.f65263a.getClass();
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i10, newOptions);
    }

    @Override // androidx.glance.appwidget.a, android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        l.g(context, "context");
        l.g(appWidgetManager, "appWidgetManager");
        l.g(appWidgetIds, "appWidgetIds");
        super.onUpdate(context, appWidgetManager, appWidgetIds);
        AbstractC5494m.g(g.f76238c, context, appWidgetIds, 4);
    }
}
