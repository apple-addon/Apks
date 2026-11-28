package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22093b;

    public /* synthetic */ H(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f22092a = r2
            r0.f22093b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            r1 = 6
            r2 = 0
            java.lang.Object r3 = r6.f22093b
            int r6 = r6.f22092a
            switch(r6) {
                case 0: goto Lb8;
                case 1: goto L9e;
                case 2: goto L94;
                case 3: goto L2d;
                default: goto La;
            }
        La:
            java.io.File r7 = (java.io.File) r7
            int r6 = com.apple.android.music.replayinapp.MilestoneFullScreenFragment.f48385c
            java.lang.String r6 = "assetFile"
            kotlin.jvm.internal.l.g(r7, r6)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment r3 = (com.apple.android.music.replayinapp.MilestoneFullScreenFragment) r3
            r3.dismissAlertDialog()
            com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()
            O.X0 r0 = new O.X0
            r0.<init>(r3, r1, r7)
            com.apple.android.music.ui.modal.d1 r6 = com.apple.android.music.replayinapp.q.a(r6, r7, r0)
            r3.showModalBottomSheet(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L2d:
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r3 = (com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity) r3
            r6 = -1
            if (r7 != 0) goto L37
            goto L41
        L37:
            int r4 = r7.intValue()
            if (r4 != 0) goto L41
            r3.setResult(r6)
            goto L91
        L41:
            if (r7 != 0) goto L44
            goto L53
        L44:
            int r4 = r7.intValue()
            r5 = 110(0x6e, float:1.54E-43)
            if (r4 != r5) goto L53
            r3.o0(r2)
            r3.setResult(r6)
            goto L91
        L53:
            if (r7 != 0) goto L56
            goto L5c
        L56:
            int r6 = r7.intValue()
            if (r6 == r0) goto L8b
        L5c:
            if (r7 != 0) goto L5f
            goto L67
        L5f:
            int r6 = r7.intValue()
            r0 = 114(0x72, float:1.6E-43)
            if (r6 == r0) goto L8b
        L67:
            if (r7 != 0) goto L6a
            goto L73
        L6a:
            int r6 = r7.intValue()
            r0 = 111(0x6f, float:1.56E-43)
            if (r6 != r0) goto L73
            goto L8b
        L73:
            if (r7 != 0) goto L76
            goto L7c
        L76:
            int r6 = r7.intValue()
            if (r6 == r1) goto L87
        L7c:
            if (r7 != 0) goto L7f
            goto L91
        L7f:
            int r6 = r7.intValue()
            r7 = 112(0x70, float:1.57E-43)
            if (r6 != r7) goto L91
        L87:
            r3.o0(r2)
            goto L91
        L8b:
            r3.o0(r2)
            r3.setResult(r2)
        L91:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L94:
            m1.y0$a r7 = (m1.y0.a) r7
            m1.y0 r3 = (p252m1.y0) r3
            m1.y0.a.k(r7, r3, r2, r2)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L9e:
            V0.M r7 = (V0.M) r7
            java.lang.String r6 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r7, r6)
            r6 = 1067450368(0x3fa00000, float:1.25)
            r7.r0(r6)
            r7.f1(r6)
            V0.b0 r3 = (V0.b0) r3
            r7.L(r3)
            r7.v0(r2)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lb8:
            java.lang.String r3 = (java.lang.String) r3
            o5.a r7 = (p295o5.a) r7
            java.lang.String r6 = "_connection"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)"
            o5.c r6 = r7.J0(r6)
            r6.J(r0, r3)     // Catch: java.lang.Throwable -> Ldd
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ldd
            r7.<init>()     // Catch: java.lang.Throwable -> Ldd
        Lcf:
            boolean r0 = r6.H0()     // Catch: java.lang.Throwable -> Ldd
            if (r0 == 0) goto Ldf
            java.lang.String r0 = r6.y0(r2)     // Catch: java.lang.Throwable -> Ldd
            r7.add(r0)     // Catch: java.lang.Throwable -> Ldd
            goto Lcf
        Ldd:
            r7 = move-exception
            goto Le3
        Ldf:
            r6.close()
            return r7
        Le3:
            r6.close()
            throw r7
    }
}
