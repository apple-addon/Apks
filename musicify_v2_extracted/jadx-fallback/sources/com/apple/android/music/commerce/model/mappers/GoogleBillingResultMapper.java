package com.apple.android.music.commerce.model.mappers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/mappers/GoogleBillingResultMapper;", "Lcom/apple/android/music/commerce/model/mappers/DataMapper;", "Lcom/android/billingclient/api/d;", "Lcom/apple/android/music/commerce/model/AMBillingResult;", "<init>", "()V", "input", "map", "(Lcom/android/billingclient/api/d;)Lcom/apple/android/music/commerce/model/AMBillingResult;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleBillingResultMapper implements com.apple.android.music.commerce.model.mappers.DataMapper<com.android.billingclient.api.d, com.apple.android.music.commerce.model.AMBillingResult> {
    public GoogleBillingResultMapper() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX INFO: renamed from: map, reason: avoid collision after fix types in other method */
    public com.apple.android.music.commerce.model.AMBillingResult map2(com.android.billingclient.api.d r2) {
            r1 = this;
            java.lang.String r1 = "input"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.android.music.commerce.model.AMBillingResult r1 = new com.apple.android.music.commerce.model.AMBillingResult
            r1.<init>()
            java.lang.String r0 = r2.f37674c
            r1.setDebugMessage(r0)
            int r2 = r2.f37672a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.setResponseCode(r2)
            return r1
    }

    @Override // com.apple.android.music.commerce.model.mappers.DataMapper
    public /* bridge */ /* synthetic */ com.apple.android.music.commerce.model.AMBillingResult map(com.android.billingclient.api.d r1) {
            r0 = this;
            com.android.billingclient.api.d r1 = (com.android.billingclient.api.d) r1
            com.apple.android.music.commerce.model.AMBillingResult r0 = r0.map2(r1)
            return r0
    }
}
