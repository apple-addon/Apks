package com.apple.android.music.commerce.model;

import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "externalOfferId", "", "getExternalOfferId", "()Ljava/lang/String;", "setExternalOfferId", "(Ljava/lang/String;)V", "skuId", "getSkuId", "setSkuId", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IAPRedeemCodeResponse extends CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String externalOfferId;
    private String skuId;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;", "toRedeemCodeResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final IAPRedeemCodeResponse toRedeemCodeResponse(C23313f<? extends Response> c23313f) {
            return (IAPRedeemCodeResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), IAPRedeemCodeResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public final String getExternalOfferId() {
        return this.externalOfferId;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final void setExternalOfferId(String str) {
        this.externalOfferId = str;
    }

    public final void setSkuId(String str) {
        this.skuId = str;
    }
}
