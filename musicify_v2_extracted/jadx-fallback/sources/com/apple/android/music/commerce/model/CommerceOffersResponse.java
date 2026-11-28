package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B?\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010%\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)¨\u0006."}, d2 = {"Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "", "seen0", "", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "offers", "", "defaultSkuId", "studentVerificationUrl", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/commerce/model/CommerceOffersResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/commerce/model/UserInfo;", "userInfo", "Lcom/apple/android/music/commerce/model/UserInfo;", "getUserInfo", "()Lcom/apple/android/music/commerce/model/UserInfo;", "setUserInfo", "(Lcom/apple/android/music/commerce/model/UserInfo;)V", "getUserInfo$annotations", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "setOffers", "(Ljava/util/List;)V", "Ljava/lang/String;", "getDefaultSkuId", "()Ljava/lang/String;", "setDefaultSkuId", "(Ljava/lang/String;)V", "getStudentVerificationUrl", "setStudentVerificationUrl", "Companion", "$serializer", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class CommerceOffersResponse extends com.apple.android.music.commerce.model.CommerceBaseResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.commerce.model.CommerceOffersResponse.Companion Companion = null;
    private java.lang.String defaultSkuId;
    private java.util.List<? extends com.apple.android.music.commerce.model.CommerceOffer> offers;
    private java.lang.String studentVerificationUrl;
    private com.apple.android.music.commerce.model.UserInfo userInfo;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/commerce/model/CommerceOffersResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "toCommerceOffersResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "Lbk/c;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.commerce.model.CommerceOffersResponse> serializer() {
                r0 = this;
                com.apple.android.music.commerce.model.CommerceOffersResponse$$serializer r0 = com.apple.android.music.commerce.model.CommerceOffersResponse$$serializer.INSTANCE
                return r0
        }

        public final com.apple.android.music.commerce.model.CommerceOffersResponse toCommerceOffersResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.commerce.model.CommerceOffersResponse> r0 = com.apple.android.music.commerce.model.CommerceOffersResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.commerce.model.CommerceOffersResponse r2 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.commerce.model.CommerceOffersResponse$Companion r0 = new com.apple.android.music.commerce.model.CommerceOffersResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.model.CommerceOffersResponse.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.commerce.model.CommerceOffer$$serializer r2 = com.apple.android.music.commerce.model.CommerceOffer$$serializer.INSTANCE
            r0.<init>(r2)
            r2 = 3
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            r0 = 2
            r2[r0] = r1
            com.apple.android.music.commerce.model.CommerceOffersResponse.$childSerializers = r2
            return
    }

    public CommerceOffersResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ CommerceOffersResponse(int r2, java.util.List r3, java.lang.String r4, java.lang.String r5, fk.k0 r6) {
            r1 = this;
            r1.<init>()
            r6 = 0
            r1.userInfo = r6
            r0 = r2 & 1
            if (r0 != 0) goto Ld
            r1.offers = r6
            goto Lf
        Ld:
            r1.offers = r3
        Lf:
            r3 = r2 & 2
            if (r3 != 0) goto L16
            r1.defaultSkuId = r6
            goto L18
        L16:
            r1.defaultSkuId = r4
        L18:
            r2 = r2 & 4
            if (r2 != 0) goto L1f
            r1.studentVerificationUrl = r6
            return
        L1f:
            r1.studentVerificationUrl = r5
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.commerce.model.CommerceOffersResponse.$childSerializers
            return r0
    }

    public static /* synthetic */ void getUserInfo$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(com.apple.android.music.commerce.model.CommerceOffersResponse r3, ek.b r4, p088dk.e r5) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.commerce.model.CommerceOffersResponse.$childSerializers
            boolean r1 = r4.u0(r5)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.util.List<? extends com.apple.android.music.commerce.model.CommerceOffer> r1 = r3.offers
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            java.util.List<? extends com.apple.android.music.commerce.model.CommerceOffer> r2 = r3.offers
            r4.Z(r5, r1, r0, r2)
        L15:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String r0 = r3.defaultSkuId
            if (r0 == 0) goto L28
        L20:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.defaultSkuId
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L28:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2f
            goto L33
        L2f:
            java.lang.String r0 = r3.studentVerificationUrl
            if (r0 == 0) goto L3b
        L33:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.studentVerificationUrl
            r1 = 2
            r4.Z(r5, r1, r0, r3)
        L3b:
            return
    }

    public final java.lang.String getDefaultSkuId() {
            r0 = this;
            java.lang.String r0 = r0.defaultSkuId
            return r0
    }

    public final java.util.List<com.apple.android.music.commerce.model.CommerceOffer> getOffers() {
            r0 = this;
            java.util.List<? extends com.apple.android.music.commerce.model.CommerceOffer> r0 = r0.offers
            return r0
    }

    public final java.lang.String getStudentVerificationUrl() {
            r0 = this;
            java.lang.String r0 = r0.studentVerificationUrl
            return r0
    }

    public final com.apple.android.music.commerce.model.UserInfo getUserInfo() {
            r0 = this;
            com.apple.android.music.commerce.model.UserInfo r0 = r0.userInfo
            return r0
    }

    public final void setDefaultSkuId(java.lang.String r1) {
            r0 = this;
            r0.defaultSkuId = r1
            return
    }

    public final void setOffers(java.util.List<? extends com.apple.android.music.commerce.model.CommerceOffer> r1) {
            r0 = this;
            r0.offers = r1
            return
    }

    public final void setStudentVerificationUrl(java.lang.String r1) {
            r0 = this;
            r0.studentVerificationUrl = r1
            return
    }

    public final void setUserInfo(com.apple.android.music.commerce.model.UserInfo r1) {
            r0 = this;
            r0.userInfo = r1
            return
    }
}
