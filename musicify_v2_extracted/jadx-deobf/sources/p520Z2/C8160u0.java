package p520Z2;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.glance.appwidget.GlanceRemoteViewsService;
import java.util.LinkedHashMap;
import kotlin.Unit;
import p082Dg.C0859c;

/* JADX INFO: renamed from: Z2.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8160u0 {
    /* JADX INFO: renamed from: a */
    public static final void m10679a(RemoteViews remoteViews, C8144o1 c8144o1, int i10, String str, C8097Y0 c8097y0) {
        if (Build.VERSION.SDK_INT > 31) {
            C8049A.m10603a(remoteViews, i10, c8097y0);
            return;
        }
        Context context = c8144o1.f28234a;
        int i11 = c8144o1.f28235b;
        Intent intentPutExtra = new Intent().setComponent(c8144o1.f28248o.f28303d).putExtra("appWidgetId", i11).putExtra("androidx.glance.widget.extra.view_id", i10).putExtra("androidx.glance.widget.extra.size_info", str);
        intentPutExtra.setData(Uri.parse(intentPutExtra.toUri(1)));
        if (context.getPackageManager().resolveService(intentPutExtra, 0) == null) {
            throw new IllegalStateException((intentPutExtra.getComponent() + " could not be resolved, check the app manifest.").toString());
        }
        remoteViews.setRemoteAdapter(i10, intentPutExtra);
        C0859c c0859c = GlanceRemoteViewsService.f31634a;
        synchronized (c0859c) {
            ((LinkedHashMap) c0859c.f2868a).put(C0859c.m1522c(i11, i10, str), c8097y0);
            Unit unit = Unit.f64582a;
        }
        AppWidgetManager.getInstance(context).notifyAppWidgetViewDataChanged(i11, i10);
    }
}
