package Z2;

/* JADX INFO: renamed from: Z2.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2782u0 {
    public static final void a(android.widget.RemoteViews r4, Z2.o1 r5, int r6, java.lang.String r7, Z2.Y0 r8) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 <= r1) goto La
            Z2.A.a(r4, r6, r8)
            return
        La:
            android.content.Context r0 = r5.f27841a
            int r1 = r5.f27842b
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            Z2.t0 r5 = r5.f27854o
            android.content.ComponentName r5 = r5.f27909d
            android.content.Intent r5 = r2.setComponent(r5)
            java.lang.String r2 = "appWidgetId"
            android.content.Intent r5 = r5.putExtra(r2, r1)
            java.lang.String r2 = "androidx.glance.widget.extra.view_id"
            android.content.Intent r5 = r5.putExtra(r2, r6)
            java.lang.String r2 = "androidx.glance.widget.extra.size_info"
            android.content.Intent r5 = r5.putExtra(r2, r7)
            r2 = 1
            java.lang.String r2 = r5.toUri(r2)
            android.net.Uri r2 = android.net.Uri.parse(r2)
            r5.setData(r2)
            android.content.pm.PackageManager r2 = r0.getPackageManager()
            r3 = 0
            android.content.pm.ResolveInfo r2 = r2.resolveService(r5, r3)
            if (r2 == 0) goto L63
            r4.setRemoteAdapter(r6, r5)
            Dg.c r4 = androidx.glance.appwidget.GlanceRemoteViewsService.f31171a
            monitor-enter(r4)
            java.io.Serializable r5 = r4.f2866a     // Catch: java.lang.Throwable -> L60
            java.util.LinkedHashMap r5 = (java.util.LinkedHashMap) r5     // Catch: java.lang.Throwable -> L60
            java.lang.String r7 = Dg.c.c(r1, r6, r7)     // Catch: java.lang.Throwable -> L60
            r5.put(r7, r8)     // Catch: java.lang.Throwable -> L60
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L60
            monitor-exit(r4)
            android.appwidget.AppWidgetManager r4 = android.appwidget.AppWidgetManager.getInstance(r0)
            r4.notifyAppWidgetViewDataChanged(r1, r6)
            return
        L60:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        L63:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            android.content.ComponentName r5 = r5.getComponent()
            r4.append(r5)
            java.lang.String r5 = " could not be resolved, check the app manifest."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }
}
