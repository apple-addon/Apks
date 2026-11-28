package com.apple.android.music.commerce.model.mappers;

import android.text.TextUtils;
import com.apple.android.music.commerce.model.AMPurchase;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;
import p377s6.C6257a;
import p377s6.C6267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;", "Lcom/apple/android/music/commerce/model/mappers/DataMapper;", "Ls6/k;", "Lcom/apple/android/music/commerce/model/AMPurchase;", "<init>", "()V", "input", "map", "(Ls6/k;)Lcom/apple/android/music/commerce/model/AMPurchase;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GooglePurchaseMapper implements DataMapper<C6267k, AMPurchase> {
    @Override // com.apple.android.music.commerce.model.mappers.DataMapper
    public AMPurchase map(C6267k input) {
        l.g(input, "input");
        AMPurchase aMPurchase = new AMPurchase();
        JSONObject jSONObject = input.f75289c;
        String strOptString = jSONObject.optString("obfuscatedAccountId");
        String strOptString2 = jSONObject.optString("obfuscatedProfileId");
        C6257a c6257a = (strOptString == null && strOptString2 == null) ? null : new C6257a(strOptString, strOptString2);
        aMPurchase.setAccountId(c6257a != null ? c6257a.f75274a : null);
        String strOptString3 = jSONObject.optString("obfuscatedAccountId");
        String strOptString4 = jSONObject.optString("obfuscatedProfileId");
        C6257a c6257a2 = (strOptString3 == null && strOptString4 == null) ? null : new C6257a(strOptString3, strOptString4);
        aMPurchase.setProfileId(c6257a2 != null ? c6257a2.f75275b : null);
        aMPurchase.setAcknowledged(jSONObject.optBoolean("acknowledged", true));
        aMPurchase.setOriginalJson(input.f75287a);
        aMPurchase.setAutoRenewing(jSONObject.optBoolean("autoRenewing"));
        aMPurchase.setDeveloperPayload(jSONObject.optString("developerPayload"));
        aMPurchase.setPurchaseState(Integer.valueOf(jSONObject.optInt("purchaseState", 1) == 4 ? 2 : 1));
        aMPurchase.setPurchaseToken(input.a());
        aMPurchase.setPurchaseTime(Long.valueOf(jSONObject.optLong("purchaseTime")));
        String strOptString5 = jSONObject.optString("orderId");
        aMPurchase.setOrderId(TextUtils.isEmpty(strOptString5) ? null : strOptString5);
        aMPurchase.setSkuList(input.b());
        aMPurchase.setSku((String) input.b().get(0));
        aMPurchase.setSignature(input.f75288b);
        aMPurchase.setPackageName(jSONObject.optString("packageName"));
        return aMPurchase;
    }
}
