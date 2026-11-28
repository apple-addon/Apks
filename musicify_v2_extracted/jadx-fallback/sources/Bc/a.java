package Bc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1233a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f1233a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            r1 = 0
            int r2 = r2.f1233a
            switch(r2) {
                case 0: goto L9c;
                case 1: goto L91;
                case 2: goto L67;
                case 3: goto L60;
                case 4: goto L50;
                case 5: goto L49;
                case 6: goto L42;
                case 7: goto L33;
                case 8: goto L1c;
                case 9: goto L15;
                case 10: goto Le;
                default: goto L7;
            }
        L7:
            V.x r3 = (V.InterfaceC2532x) r3
            V.c r2 = com.apple.android.music.replayinapp.ReplayRoomFragment.D1(r3)
            return r2
        Le:
            w0.o4 r3 = (p446w0.EnumC6468o4) r3
            float r2 = p446w0.N2.f78429a
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L15:
            gk.g r3 = (gk.g) r3
            kotlin.Unit r2 = com.apple.android.music.mediaapi.models.internals.Offer.Companion.OffersSerializer.a(r3)
            return r2
        L1c:
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            int r2 = r3.intValue()
            float r2 = (float) r2
            int r3 = r3.intValue()
            float r3 = (float) r3
            V0.u r0 = new V0.u
            r0.<init>(r2, r3, r1)
            return r0
        L33:
            V0.M r3 = (V0.M) r3
            java.lang.String r2 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = 15
            r3.e(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L42:
            com.apple.mediaservices.amskit.purchase.PurchaseTaskResult r3 = (com.apple.mediaservices.amskit.purchase.PurchaseTaskResult) r3
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result r2 = com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.b(r3)
            return r2
        L49:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            com.apple.mediaservices.amskit.AMSException r2 = com.apple.mediaservices.amskit.AMSExceptionKt.a(r3)
            return r2
        L50:
            gk.g r3 = (gk.g) r3
            java.lang.String r2 = "$this$Json"
            kotlin.jvm.internal.l.g(r3, r2)
            r3.f58912c = r0
            r3.f58913d = r0
            r3.f58914e = r1
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L60:
            gk.g r3 = (gk.g) r3
            kotlin.Unit r2 = com.apple.android.music.playback.util.HlsDownloadInfo.a(r3)
            return r2
        L67:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            r3 = 2
            if (r2 != r3) goto L71
            goto L72
        L71:
            r0 = r1
        L72:
            lb.a r2 = Oc.c.h()
            Ck.b0 r2 = r2.a()
            java.lang.Object r2 = r2.f2301a
            android.content.Context r2 = (android.content.Context) r2
            android.content.SharedPreferences r2 = O8.a.C0148a.a(r2)
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r3 = "key_auto_connection"
            r2.putBoolean(r3, r0)
            r2.apply()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L91:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            kotlin.Unit r2 = com.apple.android.music.settings2.model.SettingsViewModel.n(r2)
            return r2
        L9c:
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r3 = (com.apple.mediaservices.amskit.datastorage.AMSAnyImpl) r3
            com.apple.mediaservices.amskit.datastorage.AMSAny r2 = com.apple.mediaservices.amskit.datastorage.AMSAny.Companion.a(r3)
            return r2
    }
}
