package com.apple.android.music.commerce.model;

import com.apple.android.music.storeapi.modelprivate.Response;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B?\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010%\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)¨\u0006."}, m26487d2 = {"Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "", "seen0", "", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "offers", "", "defaultSkuId", "studentVerificationUrl", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/commerce/model/CommerceOffersResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/commerce/model/UserInfo;", "userInfo", "Lcom/apple/android/music/commerce/model/UserInfo;", "getUserInfo", "()Lcom/apple/android/music/commerce/model/UserInfo;", "setUserInfo", "(Lcom/apple/android/music/commerce/model/UserInfo;)V", "getUserInfo$annotations", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "setOffers", "(Ljava/util/List;)V", "Ljava/lang/String;", "getDefaultSkuId", "()Ljava/lang/String;", "setDefaultSkuId", "(Ljava/lang/String;)V", "getStudentVerificationUrl", "setStudentVerificationUrl", "Companion", "$serializer", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class CommerceOffersResponse extends CommerceBaseResponse {
    private String defaultSkuId;
    private List<? extends CommerceOffer> offers;
    private String studentVerificationUrl;
    private UserInfo userInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {new C18545e(CommerceOffer$$serializer.INSTANCE), null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/CommerceOffersResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "toCommerceOffersResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "Lbk/c;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<CommerceOffersResponse> serializer() {
            return CommerceOffersResponse$$serializer.INSTANCE;
        }

        public final CommerceOffersResponse toCommerceOffersResponse(C23313f<? extends Response> c23313f) {
            return (CommerceOffersResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), CommerceOffersResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public /* synthetic */ CommerceOffersResponse(int i10, List list, String str, String str2, C18558k0 c18558k0) {
        this.userInfo = null;
        if ((i10 & 1) == 0) {
            this.offers = null;
        } else {
            this.offers = list;
        }
        if ((i10 & 2) == 0) {
            this.defaultSkuId = null;
        } else {
            this.defaultSkuId = str;
        }
        if ((i10 & 4) == 0) {
            this.studentVerificationUrl = null;
        } else {
            this.studentVerificationUrl = str2;
        }
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(CommerceOffersResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.offers != null) {
            output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.offers);
        }
        if (output.mo24452u0(serialDesc) || self.defaultSkuId != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.defaultSkuId);
        }
        if (!output.mo24452u0(serialDesc) && self.studentVerificationUrl == null) {
            return;
        }
        output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.studentVerificationUrl);
    }

    public final String getDefaultSkuId() {
        return this.defaultSkuId;
    }

    public final List<CommerceOffer> getOffers() {
        return this.offers;
    }

    public final String getStudentVerificationUrl() {
        return this.studentVerificationUrl;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final void setDefaultSkuId(String str) {
        this.defaultSkuId = str;
    }

    public final void setOffers(List<? extends CommerceOffer> list) {
        this.offers = list;
    }

    public final void setStudentVerificationUrl(String str) {
        this.studentVerificationUrl = str;
    }

    public final void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public CommerceOffersResponse() {
    }

    public static /* synthetic */ void getUserInfo$annotations() {
    }
}
