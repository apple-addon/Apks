package com.apple.android.music.commerce.model.mappers;

import android.text.TextUtils;
import com.apple.android.music.commerce.model.AMPurchase;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.json.JSONObject;
import p868s6.C23056a;
import p868s6.C23067k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;", "Lcom/apple/android/music/commerce/model/mappers/DataMapper;", "Ls6/k;", "Lcom/apple/android/music/commerce/model/AMPurchase;", "<init>", "()V", "input", "map", "(Ls6/k;)Lcom/apple/android/music/commerce/model/AMPurchase;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GooglePurchaseMapper implements DataMapper<C23067k, AMPurchase> {
    @Override // com.apple.android.music.commerce.model.mappers.DataMapper
    public AMPurchase map(C23067k input) {
        C19981l.m26525g(input, "input");
        AMPurchase aMPurchase = new AMPurchase();
        JSONObject jSONObject = input.f77017c;
        String strOptString = jSONObject.optString("obfuscatedAccountId");
        String strOptString2 = jSONObject.optString("obfuscatedProfileId");
        C23056a c23056a = (strOptString == null && strOptString2 == null) ? null : new C23056a(strOptString, strOptString2);
        aMPurchase.setAccountId(c23056a != null ? c23056a.f77002a : null);
        String strOptString3 = jSONObject.optString("obfuscatedAccountId");
        String strOptString4 = jSONObject.optString("obfuscatedProfileId");
        C23056a c23056a2 = (strOptString3 == null && strOptString4 == null) ? null : new C23056a(strOptString3, strOptString4);
        aMPurchase.setProfileId(c23056a2 != null ? c23056a2.f77003b : null);
        aMPurchase.setAcknowledged(jSONObject.optBoolean("acknowledged", true));
        aMPurchase.setOriginalJson(input.f77015a);
        aMPurchase.setAutoRenewing(jSONObject.optBoolean("autoRenewing"));
        aMPurchase.setDeveloperPayload(jSONObject.optString("developerPayload"));
        aMPurchase.setPurchaseState(Integer.valueOf(jSONObject.optInt("purchaseState", 1) == 4 ? 2 : 1));
        aMPurchase.setPurchaseToken(input.m29391a());
        aMPurchase.setPurchaseTime(Long.valueOf(jSONObject.optLong("purchaseTime")));
        String strOptString5 = jSONObject.optString("orderId");
        aMPurchase.setOrderId(TextUtils.isEmpty(strOptString5) ? null : strOptString5);
        aMPurchase.setSkuList(input.m29392b());
        aMPurchase.setSku((String) input.m29392b().get(0));
        aMPurchase.setSignature(input.f77016b);
        aMPurchase.setPackageName(jSONObject.optString("packageName"));
        return aMPurchase;
    }
}
