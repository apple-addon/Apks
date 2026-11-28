package Bc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1234a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f1234a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f1234a
            switch(r0) {
                case 0: goto L70;
                case 1: goto L69;
                case 2: goto L5f;
                case 3: goto L58;
                case 4: goto L51;
                case 5: goto L4a;
                case 6: goto L43;
                case 7: goto L34;
                case 8: goto L2c;
                case 9: goto L25;
                case 10: goto L1e;
                case 11: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            D1.o r1 = new D1.o
            r1.<init>(r0)
            return r1
        L16:
            java.lang.Float r1 = (java.lang.Float) r1
            r1.floatValue()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1e:
            gk.g r1 = (gk.g) r1
            kotlin.Unit r0 = com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.a(r1)
            return r0
        L25:
            q0.N r1 = (p331q0.N) r1
            float r0 = p331q0.L.f68976a
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L2c:
            gk.g r1 = (gk.g) r1
            r0 = 1
            r1.f58912c = r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L34:
            V0.M r1 = (V0.M) r1
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 24
            r1.e(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L43:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl) r1
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = com.apple.mediaservices.amskit.purchase.PurchaseTask.a(r1)
            return r0
        L4a:
            com.apple.mediaservices.amskit.bindings.Session r1 = (com.apple.mediaservices.amskit.bindings.Session) r1
            com.apple.mediaservices.amskit.bindings.ITFEProvider r0 = com.apple.mediaservices.amskit.AMSKit.m(r1)
            return r0
        L51:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            kotlin.Unit r0 = com.apple.android.music.settings.fragment.SettingsViewModel.a(r1)
            return r0
        L58:
            gk.g r1 = (gk.g) r1
            kotlin.Unit r0 = com.apple.android.music.playback.util.SerializationUtils.a(r1)
            return r0
        L5f:
            w1.L r1 = (p447w1.L) r1
            java.lang.String r0 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L69:
            o5.a r1 = (p295o5.a) r1
            java.util.List r0 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.f(r1)
            return r0
        L70:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl) r1
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.Companion.a(r1)
            return r0
    }
}
