package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13006b;

    public /* synthetic */ Y(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f13005a = r2
            r0.f13006b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.Object r0 = r7.f13006b
            int r7 = r7.f13005a
            switch(r7) {
                case 0: goto L7d;
                case 1: goto L7a;
                case 2: goto L72;
                case 3: goto L5b;
                case 4: goto L54;
                case 5: goto L3f;
                case 6: goto L3a;
                case 7: goto L32;
                case 8: goto L21;
                case 9: goto L17;
                default: goto L7;
            }
        L7:
            mc.H r0 = (p263mc.H) r0
            java.lang.String r7 = r0.f65232b
            mc.O r7 = p263mc.O.f65263a
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f65234d
            r1 = 0
            r2 = 6
            p263mc.O.k(r7, r0, r1, r1, r2)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L17:
            la.d r0 = (p242la.C5328d) r0
            N5.B r7 = r0.f63892a
            r7.invoke()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L21:
            l0.b1 r0 = (p233l0.b1) r0
            l0.m1 r7 = r0.f63153Q
            k0.e r7 = r7.f63325a
            k0.b r7 = r7.b()
            java.lang.CharSequence r7 = r7.f61738c
            java.lang.String r7 = r7.toString()
            return r7
        L32:
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L3a:
            Nj.t0 r7 = Nj.C1727u0.c()
            return r7
        L3f:
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r7 = r0.keySet()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "saveEditProfile(): profile attributes rejected for "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
        L54:
            oi.l r0 = (p308oi.l) r0
            kotlin.Unit r7 = com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.h(r0)
            return r7
        L5b:
            int r7 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r0 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r0
            O4.w r1 = E1.M.g(r0)
            O4.L r4 = r0.f49257b
            r5 = 0
            r2 = 2131364360(0x7f0a0a08, float:1.8348555E38)
            r3 = 0
            r6 = 10
            M9.p.p(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L72:
            I.A0 r0 = (I.A0) r0
            r0.invoke()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L7a:
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            return r0
        L7d:
            N5.Z r0 = (N5.Z) r0
            r0.getClass()
            int r7 = P5.c.f15305f
            int r7 = android.os.Build.VERSION.SDK_INT
            android.content.Context r1 = r0.f13009a
            r2 = 34
            if (r7 < r2) goto L93
            android.app.job.JobScheduler r7 = P5.a.a(r1)
            r7.cancelAll()
        L93:
            java.lang.String r7 = "jobscheduler"
            java.lang.Object r7 = r1.getSystemService(r7)
            android.app.job.JobScheduler r7 = (android.app.job.JobScheduler) r7
            java.util.ArrayList r1 = P5.c.d(r1, r7)
            if (r1 == 0) goto Lbf
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto Lbf
            java.util.Iterator r1 = r1.iterator()
        Lab:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lbf
            java.lang.Object r2 = r1.next()
            android.app.job.JobInfo r2 = (android.app.job.JobInfo) r2
            int r2 = r2.getId()
            P5.c.c(r7, r2)
            goto Lab
        Lbf:
            androidx.work.impl.WorkDatabase r7 = r0.f13011c
            U5.A r1 = r7.g()
            r1.n()
            androidx.work.a r1 = r0.f13010b
            java.util.List<N5.r> r0 = r0.f13013e
            N5.C1669u.b(r1, r7, r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
