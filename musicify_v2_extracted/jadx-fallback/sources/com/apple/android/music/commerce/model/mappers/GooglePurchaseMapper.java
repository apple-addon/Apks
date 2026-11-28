package com.apple.android.music.commerce.model.mappers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;", "Lcom/apple/android/music/commerce/model/mappers/DataMapper;", "Ls6/k;", "Lcom/apple/android/music/commerce/model/AMPurchase;", "<init>", "()V", "input", "map", "(Ls6/k;)Lcom/apple/android/music/commerce/model/AMPurchase;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GooglePurchaseMapper implements com.apple.android.music.commerce.model.mappers.DataMapper<p377s6.C6267k, com.apple.android.music.commerce.model.AMPurchase> {
    public GooglePurchaseMapper() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX INFO: renamed from: map, reason: avoid collision after fix types in other method */
    public com.apple.android.music.commerce.model.AMPurchase map2(p377s6.C6267k r8) {
            r7 = this;
            java.lang.String r7 = "input"
            kotlin.jvm.internal.l.g(r8, r7)
            com.apple.android.music.commerce.model.AMPurchase r7 = new com.apple.android.music.commerce.model.AMPurchase
            r7.<init>()
            org.json.JSONObject r0 = r8.f75289c
            java.lang.String r1 = "obfuscatedAccountId"
            java.lang.String r2 = r0.optString(r1)
            java.lang.String r3 = "obfuscatedProfileId"
            java.lang.String r4 = r0.optString(r3)
            r5 = 0
            if (r2 != 0) goto L1f
            if (r4 != 0) goto L1f
            r6 = r5
            goto L24
        L1f:
            s6.a r6 = new s6.a
            r6.<init>(r2, r4)
        L24:
            if (r6 == 0) goto L29
            java.lang.String r2 = r6.f75274a
            goto L2a
        L29:
            r2 = r5
        L2a:
            r7.setAccountId(r2)
            java.lang.String r1 = r0.optString(r1)
            java.lang.String r2 = r0.optString(r3)
            if (r1 != 0) goto L3b
            if (r2 != 0) goto L3b
            r3 = r5
            goto L40
        L3b:
            s6.a r3 = new s6.a
            r3.<init>(r1, r2)
        L40:
            if (r3 == 0) goto L45
            java.lang.String r1 = r3.f75275b
            goto L46
        L45:
            r1 = r5
        L46:
            r7.setProfileId(r1)
            java.lang.String r1 = "acknowledged"
            r2 = 1
            boolean r1 = r0.optBoolean(r1, r2)
            r7.setAcknowledged(r1)
            java.lang.String r1 = r8.f75287a
            r7.setOriginalJson(r1)
            java.lang.String r1 = "autoRenewing"
            boolean r1 = r0.optBoolean(r1)
            r7.setAutoRenewing(r1)
            java.lang.String r1 = "developerPayload"
            java.lang.String r1 = r0.optString(r1)
            r7.setDeveloperPayload(r1)
            java.lang.String r1 = "purchaseState"
            int r1 = r0.optInt(r1, r2)
            r3 = 4
            if (r1 == r3) goto L74
            goto L75
        L74:
            r2 = 2
        L75:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r7.setPurchaseState(r1)
            java.lang.String r1 = r8.a()
            r7.setPurchaseToken(r1)
            java.lang.String r1 = "purchaseTime"
            long r1 = r0.optLong(r1)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r7.setPurchaseTime(r1)
            java.lang.String r1 = "orderId"
            java.lang.String r1 = r0.optString(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L9d
            goto L9e
        L9d:
            r5 = r1
        L9e:
            r7.setOrderId(r5)
            java.util.ArrayList r1 = r8.b()
            r7.setSkuList(r1)
            java.util.ArrayList r1 = r8.b()
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            r7.setSku(r1)
            java.lang.String r8 = r8.f75288b
            r7.setSignature(r8)
            java.lang.String r8 = "packageName"
            java.lang.String r8 = r0.optString(r8)
            r7.setPackageName(r8)
            return r7
    }

    @Override // com.apple.android.music.commerce.model.mappers.DataMapper
    public /* bridge */ /* synthetic */ com.apple.android.music.commerce.model.AMPurchase map(p377s6.C6267k r1) {
            r0 = this;
            s6.k r1 = (p377s6.C6267k) r1
            com.apple.android.music.commerce.model.AMPurchase r0 = r0.map2(r1)
            return r0
    }
}
