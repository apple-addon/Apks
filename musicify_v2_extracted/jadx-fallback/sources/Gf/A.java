package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5403b;

    public /* synthetic */ A(J4.C1441o1 r1, J4.C1441o1.c r2) {
            r0 = this;
            r2 = 1
            r0.f5402a = r2
            r0.<init>()
            r0.f5403b = r1
            return
    }

    public /* synthetic */ A(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5402a = r2
            r0.f5403b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            r0 = 0
            r1 = 1
            int r2 = r7.f5402a
            switch(r2) {
                case 0: goto Lf2;
                case 1: goto Lcb;
                case 2: goto L25;
                default: goto L7;
            }
        L7:
            java.lang.Object r7 = r7.f5403b
            com.google.android.material.search.e r7 = (com.google.android.material.search.e) r7
            com.google.android.material.internal.ClippableRoundedCornerLayout r0 = r7.f54983c
            int r2 = r0.getHeight()
            float r2 = (float) r2
            r0.setTranslationY(r2)
            android.animation.AnimatorSet r0 = r7.h(r1)
            com.google.android.material.search.c r1 = new com.google.android.material.search.c
            r1.<init>(r7)
            r0.addListener(r1)
            r0.start()
            return
        L25:
            java.lang.Object r7 = r7.f5403b
            J4.k3 r7 = (J4.AbstractServiceC1423k3) r7
            java.lang.Object r2 = r7.f8674b
            monitor-enter(r2)
            com.apple.android.music.player.MediaPlaybackService$a r7 = r7.f8680h     // Catch: java.lang.Throwable -> Lc8
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc8
            if (r7 == 0) goto Lc7
            int r2 = com.apple.android.music.player.MediaPlaybackService.f46069U
            int r2 = android.os.Build.VERSION.SDK_INT
            com.apple.android.music.player.MediaPlaybackService r7 = r7.f46077a
            r3 = 36
            if (r2 < r3) goto L45
            java.lang.String r2 = "android.permission.POST_NOTIFICATIONS"
            int r2 = r7.checkSelfPermission(r2)
            if (r2 == 0) goto L45
            goto Lc7
        L45:
            k2.q r2 = new k2.q
            r2.<init>(r7)
            android.app.NotificationManager r2 = r2.f61816a
            java.lang.String r3 = "playback"
            android.app.NotificationChannel r4 = r2.getNotificationChannel(r3)
            if (r4 == 0) goto L55
            goto L65
        L55:
            android.app.NotificationChannel r4 = new android.app.NotificationChannel
            r5 = 2132019167(0x7f1407df, float:1.9676661E38)
            java.lang.String r5 = r7.getString(r5)
            r6 = 3
            r4.<init>(r3, r5, r6)
            r2.createNotificationChannel(r4)
        L65:
            k2.m r4 = new k2.m
            r4.<init>(r7, r3)
            android.app.Notification r3 = r4.w
            r5 = 2131232485(0x7f0806e5, float:1.808108E38)
            r3.icon = r5
            java.lang.String r3 = "medialibraryservice notification"
            java.lang.CharSequence r3 = p215k2.m.b(r3)
            r4.f61789e = r3
            r4.f61794j = r0
            r3 = 16
            r4.d(r3, r1)
            android.app.Notification r1 = r4.a()
            android.os.Bundle r3 = r1.extras
            r4 = 41251(0xa123, float:5.7805E-41)
            r5 = 0
            if (r3 == 0) goto Lc4
            java.lang.String r6 = "android.support.useSideChannel"
            boolean r3 = r3.getBoolean(r6)
            if (r3 == 0) goto Lc4
            k2.q$a r3 = new k2.q$a
            java.lang.String r6 = r7.getPackageName()
            r3.<init>(r6, r1)
            java.lang.Object r6 = p215k2.q.f61814e
            monitor-enter(r6)
            k2.q$c r1 = p215k2.q.f61815f     // Catch: java.lang.Throwable -> Lb0
            if (r1 != 0) goto Lb2
            k2.q$c r1 = new k2.q$c     // Catch: java.lang.Throwable -> Lb0
            android.content.Context r7 = r7.getApplicationContext()     // Catch: java.lang.Throwable -> Lb0
            r1.<init>(r7)     // Catch: java.lang.Throwable -> Lb0
            p215k2.q.f61815f = r1     // Catch: java.lang.Throwable -> Lb0
            goto Lb2
        Lb0:
            r7 = move-exception
            goto Lc2
        Lb2:
            k2.q$c r7 = p215k2.q.f61815f     // Catch: java.lang.Throwable -> Lb0
            android.os.Handler r7 = r7.f61822b     // Catch: java.lang.Throwable -> Lb0
            android.os.Message r7 = r7.obtainMessage(r0, r3)     // Catch: java.lang.Throwable -> Lb0
            r7.sendToTarget()     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lb0
            r2.cancel(r5, r4)
            goto Lc7
        Lc2:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lb0
            throw r7
        Lc4:
            r2.notify(r5, r4, r1)
        Lc7:
            return
        Lc8:
            r7 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc8
            throw r7
        Lcb:
            java.lang.Object r7 = r7.f5403b
            J4.o1 r7 = (J4.C1441o1) r7
            J4.B r7 = r7.h()
            r7.getClass()
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Handler r3 = r7.f7998e
            android.os.Looper r3 = r3.getLooper()
            if (r2 != r3) goto Le3
            r0 = r1
        Le3:
            F3.m.y(r0)
            J4.B$a r7 = r7.f7997d
            r7.getClass()
            J4.B.a.m()
            r7.j()
            return
        Lf2:
            java.lang.Object r7 = r7.f5403b
            com.google.android.material.textfield.TextInputLayout r7 = (com.google.android.material.textfield.TextInputLayout) r7
            android.widget.EditText r7 = r7.f55236d
            r7.requestLayout()
            return
    }
}
