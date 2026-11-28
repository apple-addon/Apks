package androidx.glance.appwidget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/glance/appwidget/GlanceRemoteViewsService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", "a", "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class GlanceRemoteViewsService extends android.widget.RemoteViewsService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Dg.c f31171a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.widget.RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.glance.appwidget.GlanceRemoteViewsService f31172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31173b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f31174c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f31175d;

        public a(androidx.glance.appwidget.GlanceRemoteViewsService r1, int r2, int r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.f31172a = r1
                r0.f31173b = r2
                r0.f31174c = r3
                r0.f31175d = r4
                return
        }

        public static final java.lang.Object a(androidx.glance.appwidget.GlanceRemoteViewsService.a r10, Z2.C2758i r11, p150gi.c r12) {
                boolean r0 = r12 instanceof androidx.glance.appwidget.d
                if (r0 == 0) goto L14
                r0 = r12
                androidx.glance.appwidget.d r0 = (androidx.glance.appwidget.d) r0
                int r1 = r0.f31218c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L14
                int r1 = r1 - r2
                r0.f31218c = r1
            L12:
                r6 = r0
                goto L1a
            L14:
                androidx.glance.appwidget.d r0 = new androidx.glance.appwidget.d
                r0.<init>(r10, r12)
                goto L12
            L1a:
                java.lang.Object r12 = r6.f31216a
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f31218c
                int r7 = r10.f31173b
                r8 = 3
                r2 = 1
                r9 = 0
                if (r1 == 0) goto L46
                if (r1 == r2) goto L42
                r10 = 2
                if (r1 == r10) goto L3b
                if (r1 != r8) goto L33
                p020ai.r.b(r12)
                goto La9
            L33:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L3b:
                p020ai.r.b(r12)
                r9 = r12
                Nj.r0 r9 = (Nj.InterfaceC1721r0) r9
                goto L9e
            L42:
                p020ai.r.b(r12)
                goto L92
            L46:
                p020ai.r.b(r12)
                androidx.glance.appwidget.GlanceRemoteViewsService r10 = r10.f31172a
                android.appwidget.AppWidgetManager r12 = android.appwidget.AppWidgetManager.getInstance(r10)
                android.appwidget.AppWidgetProviderInfo r12 = r12.getAppWidgetInfo(r7)
                if (r12 == 0) goto L7d
                android.content.ComponentName r12 = r12.provider
                if (r12 == 0) goto L7d
                java.lang.String r12 = r12.getClassName()
                if (r12 == 0) goto L7d
                java.lang.Class r12 = java.lang.Class.forName(r12)
                r1 = 0
                java.lang.Class[] r3 = new java.lang.Class[r1]
                java.lang.reflect.Constructor r12 = r12.getDeclaredConstructor(r3)
                java.lang.Object[] r1 = new java.lang.Object[r1]
                java.lang.Object r12 = r12.newInstance(r1)
                java.lang.String r1 = "null cannot be cast to non-null type androidx.glance.appwidget.GlanceAppWidgetReceiver"
                kotlin.jvm.internal.l.e(r12, r1)
                androidx.glance.appwidget.a r12 = (androidx.glance.appwidget.a) r12
                Z2.f0 r12 = r12.e()
                r1 = r12
                goto L7e
            L7d:
                r1 = r9
            L7e:
                if (r1 == 0) goto L99
                androidx.glance.appwidget.e r5 = new androidx.glance.appwidget.e
                r12 = 4
                r5.<init>(r12, r9)
                r6.f31218c = r2
                r4 = 0
                r2 = r10
                r3 = r11
                java.lang.Object r12 = r1.b(r2, r3, r4, r5, r6)
                if (r12 != r0) goto L92
                goto La8
            L92:
                Nj.r0 r12 = (Nj.InterfaceC1721r0) r12
                if (r12 != 0) goto L97
                goto L99
            L97:
                r9 = r12
                goto L9e
            L99:
                androidx.glance.appwidget.UnmanagedSessionReceiver$a r10 = androidx.glance.appwidget.UnmanagedSessionReceiver.f31179a
                androidx.glance.appwidget.UnmanagedSessionReceiver.a.a(r7)
            L9e:
                if (r9 == 0) goto Lac
                r6.f31218c = r8
                java.lang.Object r10 = r9.L(r6)
                if (r10 != r0) goto La9
            La8:
                return r0
            La9:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            Lac:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }

        public final Z2.Y0 b() {
                r4 = this;
                Dg.c r0 = androidx.glance.appwidget.GlanceRemoteViewsService.f31171a
                int r0 = r4.f31173b
                int r1 = r4.f31174c
                java.lang.String r4 = r4.f31175d
                Dg.c r2 = androidx.glance.appwidget.GlanceRemoteViewsService.f31171a
                monitor-enter(r2)
                java.io.Serializable r3 = r2.f2866a     // Catch: java.lang.Throwable -> L1e
                java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3     // Catch: java.lang.Throwable -> L1e
                java.lang.String r4 = Dg.c.c(r0, r1, r4)     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r4 = r3.get(r4)     // Catch: java.lang.Throwable -> L1e
                Z2.Y0 r4 = (Z2.Y0) r4     // Catch: java.lang.Throwable -> L1e
                if (r4 != 0) goto L20
                Z2.Y0 r4 = Z2.Y0.f27704e     // Catch: java.lang.Throwable -> L1e
                goto L20
            L1e:
                r4 = move-exception
                goto L22
            L20:
                monitor-exit(r2)
                return r4
            L22:
                monitor-exit(r2)
                throw r4
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getCount() {
                r0 = this;
                Z2.Y0 r0 = r0.b()
                long[] r0 = r0.f27705a
                int r0 = r0.length
                return r0
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final long getItemId(int r1) {
                r0 = this;
                Z2.Y0 r0 = r0.b()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
                long[] r0 = r0.f27705a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
                r0 = r0[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
                return r0
            L9:
                r0 = -1
                return r0
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final /* bridge */ /* synthetic */ android.widget.RemoteViews getLoadingView() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final android.widget.RemoteViews getViewAt(int r2) {
                r1 = this;
                Z2.Y0 r0 = r1.b()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
                android.widget.RemoteViews[] r0 = r0.f27706b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
                r1 = r0[r2]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
                return r1
            L9:
                android.widget.RemoteViews r2 = new android.widget.RemoteViews
                androidx.glance.appwidget.GlanceRemoteViewsService r1 = r1.f31172a
                java.lang.String r1 = r1.getPackageName()
                r0 = 2131559155(0x7f0d02f3, float:1.8743646E38)
                r2.<init>(r1, r0)
                return r2
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getViewTypeCount() {
                r0 = this;
                Z2.Y0 r0 = r0.b()
                int r0 = r0.f27708d
                return r0
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final boolean hasStableIds() {
                r0 = this;
                Z2.Y0 r0 = r0.b()
                boolean r0 = r0.f27707c
                return r0
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onCreate() {
                r0 = this;
                return
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDataSetChanged() {
                r2 = this;
                androidx.glance.appwidget.c r0 = new androidx.glance.appwidget.c
                r1 = 0
                r0.<init>(r2, r1)
                Nj.C1699g.e(r0)
                return
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDestroy() {
                r4 = this;
                Dg.c r0 = androidx.glance.appwidget.GlanceRemoteViewsService.f31171a
                int r0 = r4.f31173b
                int r1 = r4.f31174c
                java.lang.String r4 = r4.f31175d
                Dg.c r2 = androidx.glance.appwidget.GlanceRemoteViewsService.f31171a
                monitor-enter(r2)
                java.io.Serializable r3 = r2.f2866a     // Catch: java.lang.Throwable -> L1a
                java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3     // Catch: java.lang.Throwable -> L1a
                java.lang.String r4 = Dg.c.c(r0, r1, r4)     // Catch: java.lang.Throwable -> L1a
                r3.remove(r4)     // Catch: java.lang.Throwable -> L1a
                kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a
                monitor-exit(r2)
                return
            L1a:
                r4 = move-exception
                monitor-exit(r2)
                throw r4
        }
    }

    static {
            Dg.c r0 = new Dg.c
            r0.<init>()
            androidx.glance.appwidget.GlanceRemoteViewsService.f31171a = r0
            return
    }

    public GlanceRemoteViewsService() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.widget.RemoteViewsService
    public final android.widget.RemoteViewsService.RemoteViewsFactory onGetViewFactory(android.content.Intent r4) {
            r3 = this;
            if (r4 == 0) goto L3f
            java.lang.String r0 = "appWidgetId"
            r1 = -1
            int r0 = r4.getIntExtra(r0, r1)
            if (r0 == r1) goto L37
            java.lang.String r2 = "androidx.glance.widget.extra.view_id"
            int r2 = r4.getIntExtra(r2, r1)
            if (r2 == r1) goto L2f
            java.lang.String r1 = "androidx.glance.widget.extra.size_info"
            java.lang.String r4 = r4.getStringExtra(r1)
            if (r4 == 0) goto L27
            int r1 = r4.length()
            if (r1 == 0) goto L27
            androidx.glance.appwidget.GlanceRemoteViewsService$a r1 = new androidx.glance.appwidget.GlanceRemoteViewsService$a
            r1.<init>(r3, r0, r2, r4)
            return r1
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "No size info was present in the intent"
            r3.<init>(r4)
            throw r3
        L2f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "No view id was present in the intent"
            r3.<init>(r4)
            throw r3
        L37:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "No app widget id was present in the intent"
            r3.<init>(r4)
            throw r3
        L3f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Intent is null"
            r3.<init>(r4)
            throw r3
    }
}
