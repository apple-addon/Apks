package com.apple.android.music.commerce.model.mappers;

import com.android.billingclient.api.d;
import com.apple.android.music.commerce.model.AMBillingResult;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/mappers/GoogleBillingResultMapper;", "Lcom/apple/android/music/commerce/model/mappers/DataMapper;", "Lcom/android/billingclient/api/d;", "Lcom/apple/android/music/commerce/model/AMBillingResult;", "<init>", "()V", "input", "map", "(Lcom/android/billingclient/api/d;)Lcom/apple/android/music/commerce/model/AMBillingResult;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleBillingResultMapper implements DataMapper<d, AMBillingResult> {
    @Override // com.apple.android.music.commerce.model.mappers.DataMapper
    public AMBillingResult map(d input) {
        l.g(input, "input");
        AMBillingResult aMBillingResult = new AMBillingResult();
        aMBillingResult.setDebugMessage(input.f37674c);
        aMBillingResult.setResponseCode(Integer.valueOf(input.f37672a));
        return aMBillingResult;
    }
}
