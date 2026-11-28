package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19207a;

    public /* synthetic */ D(int r1) {
            r0 = this;
            r0.f19207a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r1 = r1.f19207a
            switch(r1) {
                case 0: goto L84;
                case 1: goto L69;
                case 2: goto L55;
                case 3: goto L4e;
                case 4: goto L47;
                case 5: goto L25;
                case 6: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r2, r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r2.intValue()
            K1.f$c r2 = new K1.f$c
            r2.<init>(r1)
            return r2
        L16:
            gk.g r2 = (gk.g) r2
            java.lang.String r1 = "$this$Json"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 1
            r2.f58912c = r1
            r2.f58913d = r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L25:
            I.X$b r2 = (I.X.b) r2
            r1 = 1332(0x534, float:1.867E-42)
            r2.f6689a = r1
            r1 = 0
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0 = 0
            I.X$a r1 = r2.b(r0, r1)
            I.w r0 = p331q0.C5776o0.f69252b
            r1.f500b = r0
            r1 = 1133576192(0x43910000, float:290.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0 = 666(0x29a, float:9.33E-43)
            r2.b(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L47:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl) r2
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = com.apple.mediaservices.amskit.bag.BagImpl.b(r2)
            return r1
        L4e:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Throwable r1 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion.a(r2)
            return r1
        L55:
            z0.S r2 = (p506z0.S) r2
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r1 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.metrics.c.i(r2, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$c r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$c
            r1.<init>()
            return r1
        L69:
            o5.a r2 = (p295o5.a) r2
            java.lang.String r1 = "_connection"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "DELETE FROM WorkProgress"
            o5.c r1 = r2.J0(r1)
            r1.H0()     // Catch: java.lang.Throwable -> L7f
            r1.close()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L7f:
            r2 = move-exception
            r1.close()
            throw r2
        L84:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            kotlin.Unit r1 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.e(r1)
            return r1
    }
}
