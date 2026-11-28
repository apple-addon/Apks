package androidx.core.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/core/widget/RemoteViewsCompatService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", "a", "b", "core-remoteviews_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RemoteViewsCompatService extends android.widget.RemoteViewsService {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f30534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f30535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f30536c;

        /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0353a {
            public static java.lang.Object a(byte[] r3, p308oi.l r4) {
                    java.lang.String r0 = "bytes"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "creator"
                    kotlin.jvm.internal.l.g(r4, r0)
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "obtain()"
                    kotlin.jvm.internal.l.f(r0, r1)
                    int r1 = r3.length     // Catch: java.lang.Throwable -> L23
                    r2 = 0
                    r0.unmarshall(r3, r2, r1)     // Catch: java.lang.Throwable -> L23
                    r0.setDataPosition(r2)     // Catch: java.lang.Throwable -> L23
                    java.lang.Object r3 = r4.invoke(r0)     // Catch: java.lang.Throwable -> L23
                    r0.recycle()
                    return r3
                L23:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }
        }

        public a(android.os.Parcel r3) {
                r2 = this;
                java.lang.String r0 = "parcel"
                kotlin.jvm.internal.l.g(r3, r0)
                r2.<init>()
                int r0 = r3.readInt()
                byte[] r0 = new byte[r0]
                r2.f30534a = r0
                r3.readByteArray(r0)
                java.lang.String r0 = r3.readString()
                kotlin.jvm.internal.l.d(r0)
                r2.f30535b = r0
                long r0 = r3.readLong()
                r2.f30536c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.widget.RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final B2.e f30537e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.core.widget.RemoteViewsCompatService f30538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public B2.e f30541d;

        static {
                B2.e r0 = new B2.e
                r1 = 0
                long[] r2 = new long[r1]
                android.widget.RemoteViews[] r1 = new android.widget.RemoteViews[r1]
                r0.<init>(r2, r1)
                androidx.core.widget.RemoteViewsCompatService.b.f30537e = r0
                return
        }

        public b(androidx.core.widget.RemoteViewsCompatService r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f30538a = r1
                r0.f30539b = r2
                r0.f30540c = r3
                B2.e r1 = androidx.core.widget.RemoteViewsCompatService.b.f30537e
                r0.f30541d = r1
                return
        }

        public final void a() {
                r7 = this;
                androidx.core.widget.RemoteViewsCompatService r0 = r7.f30538a
                java.lang.String r1 = "androidx.core.widget.prefs.RemoteViewsCompat"
                r2 = 0
                android.content.SharedPreferences r1 = r0.getSharedPreferences(r1, r2)
                java.lang.String r3 = "context.getSharedPrefere…S_FILENAME, MODE_PRIVATE)"
                kotlin.jvm.internal.l.f(r1, r3)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                int r4 = r7.f30539b
                r3.append(r4)
                r4 = 58
                r3.append(r4)
                int r4 = r7.f30540c
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                r4 = 0
                java.lang.String r1 = r1.getString(r3, r4)
                if (r1 != 0) goto L2e
                goto L85
            L2e:
                java.lang.String r3 = "creator"
                androidx.core.widget.b r5 = androidx.core.widget.b.f30543a
                kotlin.jvm.internal.l.g(r5, r3)
                byte[] r1 = android.util.Base64.decode(r1, r2)
                java.lang.String r3 = "decode(hexString, Base64.DEFAULT)"
                kotlin.jvm.internal.l.f(r1, r3)
                java.lang.Object r1 = androidx.core.widget.RemoteViewsCompatService.a.C0353a.a(r1, r5)
                androidx.core.widget.RemoteViewsCompatService$a r1 = (androidx.core.widget.RemoteViewsCompatService.a) r1
                java.lang.String r3 = android.os.Build.VERSION.INCREMENTAL
                java.lang.String r5 = r1.f30535b
                boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
                if (r3 != 0) goto L4f
                goto L85
            L4f:
                android.content.pm.PackageManager r3 = r0.getPackageManager()
                java.lang.String r5 = r0.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L64
                android.content.pm.PackageInfo r0 = r3.getPackageInfo(r5, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L64
                long r2 = r0.getLongVersionCode()
                java.lang.Long r0 = java.lang.Long.valueOf(r2)
                goto L6c
            L64:
                android.content.pm.PackageManager r0 = r0.getPackageManager()
                java.util.Objects.toString(r0)
                r0 = r4
            L6c:
                if (r0 != 0) goto L6f
                goto L85
            L6f:
                long r2 = r0.longValue()
                long r5 = r1.f30536c
                int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r0 == 0) goto L7a
                goto L85
            L7a:
                byte[] r0 = r1.f30534a     // Catch: java.lang.Throwable -> L85
                androidx.core.widget.a r1 = androidx.core.widget.a.f30542a     // Catch: java.lang.Throwable -> L85
                java.lang.Object r0 = androidx.core.widget.RemoteViewsCompatService.a.C0353a.a(r0, r1)     // Catch: java.lang.Throwable -> L85
                B2.e r0 = (B2.e) r0     // Catch: java.lang.Throwable -> L85
                r4 = r0
            L85:
                if (r4 != 0) goto L89
                B2.e r4 = androidx.core.widget.RemoteViewsCompatService.b.f30537e
            L89:
                r7.f30541d = r4
                return
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getCount() {
                r0 = this;
                B2.e r0 = r0.f30541d
                long[] r0 = r0.f811a
                int r0 = r0.length
                return r0
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final long getItemId(int r1) {
                r0 = this;
                B2.e r0 = r0.f30541d     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L7
                long[] r0 = r0.f811a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L7
                r0 = r0[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L7
                return r0
            L7:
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
                B2.e r0 = r1.f30541d     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L7
                android.widget.RemoteViews[] r0 = r0.f812b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L7
                r1 = r0[r2]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L7
                return r1
            L7:
                android.widget.RemoteViews r2 = new android.widget.RemoteViews
                androidx.core.widget.RemoteViewsCompatService r1 = r1.f30538a
                java.lang.String r1 = r1.getPackageName()
                r0 = 2131559373(0x7f0d03cd, float:1.8744088E38)
                r2.<init>(r1, r0)
                return r2
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getViewTypeCount() {
                r0 = this;
                B2.e r0 = r0.f30541d
                int r0 = r0.f814d
                return r0
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final boolean hasStableIds() {
                r0 = this;
                B2.e r0 = r0.f30541d
                boolean r0 = r0.f813c
                return r0
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onCreate() {
                r0 = this;
                r0.a()
                return
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDataSetChanged() {
                r0 = this;
                r0.a()
                return
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDestroy() {
                r0 = this;
                return
        }
    }

    public RemoteViewsCompatService() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.widget.RemoteViewsService
    public final android.widget.RemoteViewsService.RemoteViewsFactory onGetViewFactory(android.content.Intent r4) {
            r3 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "appWidgetId"
            r1 = -1
            int r0 = r4.getIntExtra(r0, r1)
            if (r0 == r1) goto L24
            java.lang.String r2 = "androidx.core.widget.extra.view_id"
            int r4 = r4.getIntExtra(r2, r1)
            if (r4 == r1) goto L1c
            androidx.core.widget.RemoteViewsCompatService$b r1 = new androidx.core.widget.RemoteViewsCompatService$b
            r1.<init>(r3, r0, r4)
            return r1
        L1c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "No view id was present in the intent"
            r3.<init>(r4)
            throw r3
        L24:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "No app widget id was present in the intent"
            r3.<init>(r4)
            throw r3
    }
}
