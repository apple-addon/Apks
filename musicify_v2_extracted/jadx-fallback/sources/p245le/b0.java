package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p245le.a0 f64393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p245le.c0 f64394b;

    public b0(p245le.c0 r1, p245le.a0 r2) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f64394b = r1
            r0.f64393a = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r9 = this;
            le.c0 r0 = r9.f64394b
            boolean r1 = r0.f64395b
            if (r1 != 0) goto L8
            goto Led
        L8:
            le.a0 r1 = r9.f64393a
            je.b r2 = r1.f64387b
            int r3 = r2.f61141b
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L18
            android.app.PendingIntent r3 = r2.f61142c
            if (r3 == 0) goto L18
            r3 = r5
            goto L19
        L18:
            r3 = r4
        L19:
            if (r3 == 0) goto L44
            java.lang.Object r9 = r0.f64418a
            android.app.Activity r0 = r0.a()
            android.app.PendingIntent r2 = r2.f61142c
            p283ne.C5538m.h(r2)
            int r1 = r1.f64386a
            int r3 = com.google.android.gms.common.api.GoogleApiActivity.f52818b
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.google.android.gms.common.api.GoogleApiActivity> r6 = com.google.android.gms.common.api.GoogleApiActivity.class
            r3.<init>(r0, r6)
            java.lang.String r0 = "pending_intent"
            r3.putExtra(r0, r2)
            java.lang.String r0 = "failing_client_id"
            r3.putExtra(r0, r1)
            java.lang.String r0 = "notify_manager"
            r3.putExtra(r0, r4)
            r9.startActivityForResult(r3, r5)
            return
        L44:
            android.app.Activity r3 = r0.a()
            int r6 = r2.f61141b
            je.e r7 = r0.f64398e
            r8 = 0
            android.content.Intent r3 = r7.a(r6, r3, r8)
            if (r3 == 0) goto L5f
            android.app.Activity r9 = r0.a()
            java.lang.Object r1 = r0.f64418a
            int r2 = r2.f61141b
            r7.e(r9, r1, r2, r0)
            return
        L5f:
            int r3 = r2.f61141b
            r6 = 18
            if (r3 != r6) goto Lee
            android.app.Activity r1 = r0.a()
            android.widget.ProgressBar r2 = new android.widget.ProgressBar
            r3 = 16842874(0x101007a, float:2.36939E-38)
            r2.<init>(r1, r8, r3)
            r2.setIndeterminate(r5)
            r2.setVisibility(r4)
            android.app.AlertDialog$Builder r3 = new android.app.AlertDialog$Builder
            r3.<init>(r1)
            r3.setView(r2)
            java.lang.String r2 = p283ne.C5545u.b(r1, r6)
            r3.setMessage(r2)
            java.lang.String r2 = ""
            r3.setPositiveButton(r2, r8)
            android.app.AlertDialog r2 = r3.create()
            java.lang.String r3 = "GooglePlayServicesUpdatingDialog"
            p206je.C5158e.g(r1, r2, r3, r0)
            android.app.Activity r0 = r0.a()
            android.content.Context r0 = r0.getApplicationContext()
            A0.g r1 = new A0.g
            r1.<init>(r9, r2)
            android.content.IntentFilter r3 = new android.content.IntentFilter
            java.lang.String r4 = "android.intent.action.PACKAGE_ADDED"
            r3.<init>(r4)
            java.lang.String r4 = "package"
            r3.addDataScheme(r4)
            le.E r4 = new le.E
            r4.<init>(r1)
            r1 = 2
            p235l2.a.c(r0, r4, r3, r8, r1)
            r4.f64345a = r0
            boolean r0 = p206je.i.b(r0)
            if (r0 != 0) goto Led
            le.c0 r9 = r9.f64394b
            java.util.concurrent.atomic.AtomicReference r0 = r9.f64396c
            r0.set(r8)
            le.s r9 = (p245le.C5413s) r9
            le.e r9 = r9.f64454g
            Ge.f r9 = r9.f64403H
            r0 = 3
            android.os.Message r0 = r9.obtainMessage(r0)
            r9.sendMessage(r0)
            boolean r9 = r2.isShowing()
            if (r9 == 0) goto Ldc
            r2.dismiss()
        Ldc:
            monitor-enter(r4)
            android.content.Context r9 = r4.f64345a     // Catch: java.lang.Throwable -> Le5
            if (r9 == 0) goto Le7
            r9.unregisterReceiver(r4)     // Catch: java.lang.Throwable -> Le5
            goto Le7
        Le5:
            r9 = move-exception
            goto Leb
        Le7:
            r4.f64345a = r8     // Catch: java.lang.Throwable -> Le5
            monitor-exit(r4)
            return
        Leb:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le5
            throw r9
        Led:
            return
        Lee:
            int r9 = r1.f64386a
            r0.h(r2, r9)
            return
    }
}
