package p206je;

/* JADX INFO: renamed from: je.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5158e extends p206je.C5159f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f61152c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p206je.C5158e f61153d = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p206je.C5158e.f61152c = r0
            je.e r0 = new je.e
            r0.<init>()
            p206je.C5158e.f61153d = r0
            return
    }

    public static android.app.AlertDialog d(android.app.Activity r5, int r6, p283ne.AbstractDialogInterfaceOnClickListenerC5548x r7, android.content.DialogInterface.OnCancelListener r8) {
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            android.util.TypedValue r1 = new android.util.TypedValue
            r1.<init>()
            android.content.res.Resources$Theme r2 = r5.getTheme()
            r3 = 16843529(0x1010309, float:2.3695736E-38)
            r4 = 1
            r2.resolveAttribute(r3, r1, r4)
            android.content.res.Resources r2 = r5.getResources()
            int r1 = r1.resourceId
            java.lang.String r1 = r2.getResourceEntryName(r1)
            java.lang.String r2 = "Theme.Dialog.Alert"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2c
            android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder
            r1 = 5
            r0.<init>(r5, r1)
        L2c:
            if (r0 != 0) goto L33
            android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder
            r0.<init>(r5)
        L33:
            java.lang.String r1 = p283ne.C5545u.b(r5, r6)
            r0.setMessage(r1)
            if (r8 == 0) goto L3f
            r0.setOnCancelListener(r8)
        L3f:
            android.content.res.Resources r8 = r5.getResources()
            if (r6 == r4) goto L63
            r1 = 2
            if (r6 == r1) goto L5b
            r1 = 3
            if (r6 == r1) goto L53
            r1 = 17039370(0x104000a, float:2.42446E-38)
            java.lang.String r8 = r8.getString(r1)
            goto L6a
        L53:
            r1 = 2132018007(0x7f140357, float:1.9674308E38)
            java.lang.String r8 = r8.getString(r1)
            goto L6a
        L5b:
            r1 = 2132018017(0x7f140361, float:1.9674329E38)
            java.lang.String r8 = r8.getString(r1)
            goto L6a
        L63:
            r1 = 2132018010(0x7f14035a, float:1.9674315E38)
            java.lang.String r8 = r8.getString(r1)
        L6a:
            if (r8 == 0) goto L6f
            r0.setPositiveButton(r8, r7)
        L6f:
            java.lang.String r5 = p283ne.C5545u.a(r5, r6)
            if (r5 == 0) goto L78
            r0.setTitle(r5)
        L78:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            android.app.AlertDialog r5 = r0.create()
            return r5
    }

    public static void g(android.app.Activity r3, android.app.AlertDialog r4, java.lang.String r5, android.content.DialogInterface.OnCancelListener r6) {
            java.lang.String r0 = "Cannot display null dialog"
            r1 = 0
            boolean r2 = r3 instanceof androidx.fragment.app.ActivityC2871t     // Catch: java.lang.NoClassDefFoundError -> L25
            if (r2 == 0) goto L25
            androidx.fragment.app.t r3 = (androidx.fragment.app.ActivityC2871t) r3
            androidx.fragment.app.H r3 = r3.M()
            je.k r2 = new je.k
            r2.<init>()
            p283ne.C5538m.i(r4, r0)
            r4.setOnCancelListener(r1)
            r4.setOnDismissListener(r1)
            r2.f61164a = r4
            if (r6 == 0) goto L21
            r2.f61165b = r6
        L21:
            r2.show(r3, r5)
            return
        L25:
            android.app.FragmentManager r3 = r3.getFragmentManager()
            je.c r2 = new je.c
            r2.<init>()
            p283ne.C5538m.i(r4, r0)
            r4.setOnCancelListener(r1)
            r4.setOnDismissListener(r1)
            r2.f61145a = r4
            if (r6 == 0) goto L3d
            r2.f61146b = r6
        L3d:
            r2.show(r3, r5)
            return
    }

    public final void c(com.google.android.gms.common.api.GoogleApiActivity r2, int r3, com.google.android.gms.common.api.GoogleApiActivity r4) {
            r1 = this;
            java.lang.String r0 = "d"
            android.content.Intent r1 = super.a(r3, r2, r0)
            ne.v r0 = new ne.v
            r0.<init>(r1, r2)
            android.app.AlertDialog r1 = d(r2, r3, r0, r4)
            if (r1 != 0) goto L12
            return
        L12:
            java.lang.String r3 = "GooglePlayServicesErrorDialog"
            g(r2, r1, r3, r4)
            return
    }

    public final void e(android.app.Activity r2, p245le.InterfaceC5402g r3, int r4, android.content.DialogInterface.OnCancelListener r5) {
            r1 = this;
            java.lang.String r0 = "d"
            android.content.Intent r1 = super.a(r4, r2, r0)
            ne.w r0 = new ne.w
            r0.<init>(r1, r3)
            android.app.AlertDialog r1 = d(r2, r4, r0, r5)
            if (r1 != 0) goto L12
            return
        L12:
            java.lang.String r3 = "GooglePlayServicesErrorDialog"
            g(r2, r1, r3, r5)
            return
    }

    @android.annotation.TargetApi(20)
    public final void f(android.content.Context r9, int r10, android.app.PendingIntent r11) {
            r8 = this;
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            r0 = 18
            r1 = 1
            if (r10 != r0) goto L16
            je.l r10 = new je.l
            r10.<init>(r8, r9)
            r8 = 120000(0x1d4c0, double:5.9288E-319)
            r10.sendEmptyMessageDelayed(r1, r8)
            return
        L16:
            if (r11 != 0) goto L19
            return
        L19:
            r8 = 6
            if (r10 != r8) goto L23
            java.lang.String r0 = "common_google_play_services_resolution_required_title"
            java.lang.String r0 = p283ne.C5545u.e(r9, r0)
            goto L27
        L23:
            java.lang.String r0 = p283ne.C5545u.a(r9, r10)
        L27:
            r2 = 2132018014(0x7f14035e, float:1.9674323E38)
            if (r0 != 0) goto L34
            android.content.res.Resources r0 = r9.getResources()
            java.lang.String r0 = r0.getString(r2)
        L34:
            if (r10 == r8) goto L40
            r8 = 19
            if (r10 != r8) goto L3b
            goto L40
        L3b:
            java.lang.String r8 = p283ne.C5545u.b(r9, r10)
            goto L4a
        L40:
            java.lang.String r8 = p283ne.C5545u.c(r9)
            java.lang.String r3 = "common_google_play_services_resolution_required_text"
            java.lang.String r8 = p283ne.C5545u.d(r9, r3, r8)
        L4a:
            android.content.res.Resources r3 = r9.getResources()
            java.lang.String r4 = "notification"
            java.lang.Object r4 = r9.getSystemService(r4)
            p283ne.C5538m.h(r4)
            android.app.NotificationManager r4 = (android.app.NotificationManager) r4
            k2.m r5 = new k2.m
            r6 = 0
            r5.<init>(r9, r6)
            r5.f61799p = r1
            r6 = 16
            r5.d(r6, r1)
            java.lang.CharSequence r0 = p215k2.m.b(r0)
            r5.f61789e = r0
            k2.l r0 = new k2.l
            r0.<init>()
            java.lang.CharSequence r6 = p215k2.m.b(r8)
            r0.f61784b = r6
            r5.f(r0)
            android.content.pm.PackageManager r0 = r9.getPackageManager()
            java.lang.Boolean r6 = p384se.b.f75676a
            if (r6 != 0) goto L8e
            java.lang.String r6 = "android.hardware.type.watch"
            boolean r0 = r0.hasSystemFeature(r6)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            p384se.b.f75676a = r0
        L8e:
            java.lang.Boolean r0 = p384se.b.f75676a
            boolean r0 = r0.booleanValue()
            r6 = 2
            r7 = 17301642(0x108008a, float:2.4979642E-38)
            if (r0 == 0) goto Lc8
            android.content.pm.ApplicationInfo r8 = r9.getApplicationInfo()
            int r8 = r8.icon
            if (r8 != 0) goto La3
            goto La4
        La3:
            r7 = r8
        La4:
            android.app.Notification r8 = r5.w
            r8.icon = r7
            r5.f61794j = r6
            boolean r8 = p384se.b.a(r9)
            if (r8 == 0) goto Lc5
            r8 = 2132018022(0x7f140366, float:1.9674339E38)
            java.lang.String r8 = r3.getString(r8)
            java.util.ArrayList<k2.j> r0 = r5.f61786b
            k2.j r2 = new k2.j
            r3 = 2131231750(0x7f080406, float:1.807959E38)
            r2.<init>(r3, r11, r8)
            r0.add(r2)
            goto Le5
        Lc5:
            r5.f61791g = r11
            goto Le5
        Lc8:
            android.app.Notification r0 = r5.w
            r0.icon = r7
            java.lang.String r0 = r3.getString(r2)
            android.app.Notification r2 = r5.w
            java.lang.CharSequence r0 = p215k2.m.b(r0)
            r2.tickerText = r0
            long r2 = java.lang.System.currentTimeMillis()
            android.app.Notification r0 = r5.w
            r0.when = r2
            r5.f61791g = r11
            r5.c(r8)
        Le5:
            java.lang.Object r8 = p206je.C5158e.f61152c
            monitor-enter(r8)
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L133
            java.lang.String r8 = "com.google.android.gms.availability"
            android.app.NotificationChannel r11 = r4.getNotificationChannel(r8)
            android.content.res.Resources r9 = r9.getResources()
            r0 = 2132018013(0x7f14035d, float:1.967432E38)
            java.lang.String r9 = r9.getString(r0)
            if (r11 != 0) goto L106
            android.app.NotificationChannel r11 = new android.app.NotificationChannel
            r0 = 4
            r11.<init>(r8, r9, r0)
            r4.createNotificationChannel(r11)
            goto L116
        L106:
            java.lang.CharSequence r0 = r11.getName()
            boolean r0 = r9.contentEquals(r0)
            if (r0 != 0) goto L116
            r11.setName(r9)
            r4.createNotificationChannel(r11)
        L116:
            r5.f61803t = r8
            android.app.Notification r8 = r5.a()
            if (r10 == r1) goto L127
            if (r10 == r6) goto L127
            r9 = 3
            if (r10 == r9) goto L127
            r9 = 39789(0x9b6d, float:5.5756E-41)
            goto L12f
        L127:
            java.util.concurrent.atomic.AtomicBoolean r9 = p206je.i.f61157a
            r10 = 0
            r9.set(r10)
            r9 = 10436(0x28c4, float:1.4624E-41)
        L12f:
            r4.notify(r9, r8)
            return
        L133:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L133
            throw r9
    }
}
