package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14596b;

    public /* synthetic */ B(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14595a = r2
            r0.f14596b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.Object r0 = r7.f14596b
            int r7 = r7.f14595a
            switch(r7) {
                case 0: goto Lcf;
                case 1: goto Lc7;
                case 2: goto Lb6;
                case 3: goto La9;
                case 4: goto L9f;
                case 5: goto L95;
                case 6: goto L8c;
                case 7: goto L7c;
                case 8: goto L75;
                case 9: goto L5e;
                case 10: goto L4d;
                case 11: goto L23;
                case 12: goto Lf;
                default: goto L7;
            }
        L7:
            p9.l r7 = new p9.l
            com.apple.android.music.mediaapi.cache.MediaApiCache_Impl r0 = (com.apple.android.music.mediaapi.cache.MediaApiCache_Impl) r0
            r7.<init>(r0)
            return r7
        Lf:
            int r7 = com.apple.android.music.concerts.ConcertHubLocationPickerFragment.f42762b
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment r0 = (com.apple.android.music.concerts.ConcertHubLocationPickerFragment) r0
            boolean r7 = r0.isAdded()
            if (r7 == 0) goto L20
            O4.w r7 = E1.M.g(r0)
            r7.f()
        L20:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L23:
            android.app.RemoteAction r0 = (android.app.RemoteAction) r0
            android.app.PendingIntent r7 = r0.getActionIntent()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L47
            android.app.ActivityOptions r0 = android.app.ActivityOptions.makeBasic()     // Catch: android.app.PendingIntent.CanceledException -> L3f
            android.app.ActivityOptions r0 = p132g0.w.a(r0)     // Catch: android.app.PendingIntent.CanceledException -> L3f
            android.os.Bundle r0 = r0.toBundle()     // Catch: android.app.PendingIntent.CanceledException -> L3f
            p132g0.x.b(r7, r0)     // Catch: android.app.PendingIntent.CanceledException -> L3f
            goto L4a
        L3f:
            r0 = move-exception
            java.util.Objects.toString(r7)
            r0.toString()
            goto L4a
        L47:
            r7.send()
        L4a:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L4d:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "blockProfile failed for profileId="
            r7.<init>(r1)
            java.lang.String r0 = (java.lang.String) r0
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            return r7
        L5e:
            int r7 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r0 = (com.apple.android.music.settings2.fragment.SettingsFragment) r0
            O4.w r1 = E1.M.g(r0)
            O4.L r4 = r0.f49502d
            r5 = 0
            r2 = 2131364277(0x7f0a09b5, float:1.8348387E38)
            r3 = 0
            r6 = 10
            M9.p.p(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L75:
            java.lang.Exception r0 = (java.lang.Exception) r0
            java.lang.String r7 = com.apple.android.music.profiles.GenericProfileViewModel.f(r0)
            return r7
        L7c:
            com.apple.android.music.common.views.EmojiKeyboard r0 = (com.apple.android.music.common.views.EmojiKeyboard) r0
            androidx.fragment.app.o r7 = r0.getParentFragment()
            if (r7 == 0) goto L8b
            androidx.fragment.app.o r0 = r0.requireParentFragment()
            kotlin.jvm.internal.l.d(r0)
        L8b:
            return r0
        L8c:
            r7 = -1
            z0.r0 r0 = (p506z0.InterfaceC6996r0) r0
            r0.f(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L95:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L9f:
            Z2.l r0 = (Z2.C2764l) r0
            z0.C0 r7 = r0.f27801j
            r7.getValue()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        La9:
            W.r0 r0 = (W.r0) r0
            W.o0 r7 = r0.f24569M
            float r7 = r7.b()
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            return r7
        Lb6:
            I.c r0 = (I.C1231c) r0
            java.lang.Object r7 = r0.d()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            return r7
        Lc7:
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lcf:
            O4.E r0 = (O4.E) r0
            java.lang.Object r7 = r0.f14616j
            java.lang.Object r7 = r7.getValue()
            kotlin.Pair r7 = (kotlin.Pair) r7
            if (r7 == 0) goto Le2
            java.lang.Object r7 = r7.getSecond()
            java.lang.String r7 = (java.lang.String) r7
            goto Le3
        Le2:
            r7 = 0
        Le3:
            return r7
    }
}
