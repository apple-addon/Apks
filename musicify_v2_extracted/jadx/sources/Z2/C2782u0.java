package Z2;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.glance.appwidget.GlanceRemoteViewsService;
import java.util.LinkedHashMap;
import kotlin.Unit;

/* JADX INFO: renamed from: Z2.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2782u0 {
    public static final void a(RemoteViews remoteViews, o1 o1Var, int i10, String str, Y0 y10) {
        if (Build.VERSION.SDK_INT > 31) {
            A.a(remoteViews, i10, y10);
            return;
        }
        Context context = o1Var.f27841a;
        int i11 = o1Var.f27842b;
        Intent intentPutExtra = new Intent().setComponent(o1Var.f27854o.f27909d).putExtra("appWidgetId", i11).putExtra("androidx.glance.widget.extra.view_id", i10).putExtra("androidx.glance.widget.extra.size_info", str);
        intentPutExtra.setData(Uri.parse(intentPutExtra.toUri(1)));
        if (context.getPackageManager().resolveService(intentPutExtra, 0) == null) {
            throw new IllegalStateException((intentPutExtra.getComponent() + " could not be resolved, check the app manifest.").toString());
        }
        remoteViews.setRemoteAdapter(i10, intentPutExtra);
        Dg.c cVar = GlanceRemoteViewsService.f31171a;
        synchronized (cVar) {
            ((LinkedHashMap) cVar.f2866a).put(Dg.c.c(i11, i10, str), y10);
            Unit unit = Unit.f62964a;
        }
        AppWidgetManager.getInstance(context).notifyAppWidgetViewDataChanged(i11, i10);
    }
}
