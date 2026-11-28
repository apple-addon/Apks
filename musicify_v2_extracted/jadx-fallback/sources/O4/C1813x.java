package O4;

/* JADX INFO: renamed from: O4.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1813x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14745a;

    public /* synthetic */ C1813x(int r1) {
            r0 = this;
            r0.f14745a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 0
            int r7 = r7.f14745a
            switch(r7) {
                case 0: goto Lb4;
                case 1: goto La9;
                case 2: goto La2;
                case 3: goto L9c;
                case 4: goto L58;
                case 5: goto L4e;
                case 6: goto L39;
                case 7: goto L14;
                case 8: goto Ld;
                default: goto L6;
            }
        L6:
            com.apple.mediaservices.amskit.bindings.WebJSResponse r8 = (com.apple.mediaservices.amskit.bindings.WebJSResponse) r8
            com.apple.mediaservices.amskit.webcontainers.WebJSResponse r7 = com.apple.mediaservices.amskit.webcontainers.WebJSResponse.Companion.a(r8)
            return r7
        Ld:
            com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$OptionsBuilder r8 = (com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.OptionsBuilder) r8
            kotlin.Unit r7 = com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.Options.Companion.a(r8)
            return r7
        L14:
            java.lang.Float r8 = (java.lang.Float) r8
            float r7 = r8.floatValue()
            r8 = 1007753410(0x3c1118c2, float:0.008856)
            int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r8 <= 0) goto L2c
            double r7 = (double) r7
            r0 = 1051372203(0x3eaaaaab, float:0.33333334)
            double r0 = (double) r0
            double r7 = java.lang.Math.pow(r7, r0)
            float r7 = (float) r7
            goto L34
        L2c:
            r8 = 1090072347(0x40f92f1b, float:7.787)
            float r7 = r7 * r8
            r8 = 1041055179(0x3e0d3dcb, float:0.13793103)
            float r7 = r7 + r8
        L34:
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            return r7
        L39:
            V.x r8 = (V.InterfaceC2532x) r8
            int r7 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r7 = "$this$item"
            kotlin.jvm.internal.l.g(r8, r7)
            r7 = 12
            long r7 = Gj.C1149a.b(r7)
            V.c r0 = new V.c
            r0.<init>(r7)
            return r0
        L4e:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r8 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r8
            int r7 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            java.util.Objects.toString(r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L58:
            H.q r8 = (H.InterfaceC1183q) r8
            java.lang.String r7 = "$this$AnimatedContent"
            kotlin.jvm.internal.l.g(r8, r7)
            I.C r7 = I.D.f6597d
            I.R0 r8 = new I.R0
            r1 = 640(0x280, float:8.97E-43)
            r2 = 160(0xa0, float:2.24E-43)
            r8.<init>(r1, r2, r7)
            r3 = 2
            H.N0 r8 = H.C1182p0.e(r8, r3)
            r4 = 4
            I.R0 r5 = I.C1251m.f(r1, r2, r0, r4)
            r6 = 1063675494(0x3f666666, float:0.9)
            H.N0 r5 = H.C1182p0.g(r5, r6)
            H.N0 r8 = r8.b(r5)
            I.R0 r5 = new I.R0
            r5.<init>(r1, r2, r7)
            H.P0 r7 = H.C1182p0.f(r5, r3)
            I.R0 r0 = I.C1251m.f(r1, r2, r0, r4)
            H.P0 r0 = H.C1182p0.h(r0)
            H.P0 r7 = r7.b(r0)
            int r0 = H.C1155c.f5745b
            H.b0 r0 = new H.b0
            r0.<init>(r8, r7)
            return r0
        L9c:
            java.lang.Integer r8 = (java.lang.Integer) r8
            r8.getClass()
            return r0
        La2:
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Comparable r7 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache.g(r8)
            return r7
        La9:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            kotlin.Unit r7 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.v(r7)
            return r7
        Lb4:
            s3.a r8 = (p374s3.a) r8
            java.lang.String r7 = "$this$initializer"
            kotlin.jvm.internal.l.g(r8, r7)
            androidx.navigation.NavControllerViewModel r7 = new androidx.navigation.NavControllerViewModel
            r7.<init>()
            return r7
    }
}
