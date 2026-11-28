package F8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$fetchAssetData$purchaseResponse$1", f = "DownloadablesFactoryImpl.kt", l = {}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.mediasource.PurchaseResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F8.b f4076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H8.b f4077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f4078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f4079d;

    public e(F8.b r1, H8.b r2, java.lang.String r3, java.lang.String r4, kotlin.coroutines.Continuation<? super F8.e> r5) {
            r0 = this;
            r0.f4076a = r1
            r0.f4077b = r2
            r0.f4078c = r3
            r0.f4079d = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            F8.e r0 = new F8.e
            java.lang.String r3 = r6.f4078c
            java.lang.String r4 = r6.f4079d
            F8.b r1 = r6.f4076a
            H8.b r2 = r6.f4077b
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.mediasource.PurchaseResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            F8.e r0 = (F8.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r8)
            com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils r8 = com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils.INSTANCE
            H8.b r0 = r7.f4077b
            int r1 = r0.f6181c
            F8.b r2 = r7.f4076a
            r2.getClass()
            r3 = 2
            r4 = 1
            if (r1 == r4) goto L1c
            if (r1 == r3) goto L19
            java.lang.String r1 = "subDownload"
            goto L1e
        L19:
            java.lang.String r1 = "paidRedownloadProduct"
            goto L1e
        L1c:
            java.lang.String r1 = "redownloadProduct"
        L1e:
            long r5 = r0.f6180b
            int r0 = r0.f6181c
            r2.getClass()
            java.lang.String r2 = r7.f4078c
            java.lang.String r7 = r7.f4079d
            if (r0 == r4) goto L58
            if (r0 == r3) goto L49
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "productType="
            r7.<init>(r0)
            r7.append(r2)
            java.lang.String r0 = "&price=0&salableAdamId="
            r7.append(r0)
            r7.append(r5)
            java.lang.String r0 = "&pricingParameters=SUBS"
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            goto L76
        L49:
            if (r7 == 0) goto L51
            int r0 = r7.length()
            if (r0 != 0) goto L76
        L51:
            java.lang.String r7 = "sagaId="
            java.lang.String r7 = C3.J.b(r5, r7)
            goto L76
        L58:
            if (r7 == 0) goto L60
            int r0 = r7.length()
            if (r0 != 0) goto L76
        L60:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "salableAdamId="
            r7.<init>(r0)
            r7.append(r5)
            java.lang.String r0 = "&price=0&pricingParameters=HQRDL&productType="
            r7.append(r0)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
        L76:
            com.apple.android.music.playback.player.mediasource.PurchaseResponse r7 = r8.requestDownloadableAsset(r1, r7)
            return r7
    }
}
