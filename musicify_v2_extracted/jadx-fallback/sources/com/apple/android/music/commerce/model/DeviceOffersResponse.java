package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/apple/android/music/commerce/model/DeviceOffersResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "offers", "", "Lcom/apple/android/music/commerce/model/DeviceOffer;", "getOffers", "()Ljava/util/List;", "setOffers", "(Ljava/util/List;)V", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceOffersResponse extends com.apple.android.music.commerce.model.CommerceBaseResponse {
    public static final com.apple.android.music.commerce.model.DeviceOffersResponse.Companion Companion = null;
    private java.util.List<com.apple.android.music.commerce.model.DeviceOffer> offers;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/DeviceOffersResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/DeviceOffersResponse;", "toDeviceOffersResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/DeviceOffersResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.commerce.model.DeviceOffersResponse toDeviceOffersResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                B extends com.apple.android.music.storeapi.modelprivate.Response r1 = r2.f76211b
                com.apple.android.music.storeapi.modelprivate.Headers r2 = r1.getHeaders()
                java.lang.String r0 = "Content-type"
                java.lang.String r2 = r2.get(r0)
                java.lang.String r0 = "application/json"
                boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
                java.lang.Class<com.apple.android.music.commerce.model.DeviceOffersResponse> r0 = com.apple.android.music.commerce.model.DeviceOffersResponse.class
                if (r2 == 0) goto L2e
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                java.lang.String r1 = r1.bodyAsString()
                java.lang.Object r1 = r2.fromJson(r1, r0)
                kotlin.jvm.internal.l.d(r1)
                com.apple.android.music.commerce.model.DeviceOffersResponse r1 = (com.apple.android.music.commerce.model.DeviceOffersResponse) r1
                return r1
            L2e:
                java.util.Map r1 = Pb.e.d(r1)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                com.google.gson.JsonElement r1 = r2.toJsonTree(r1)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                java.lang.Object r1 = r2.fromJson(r1, r0)
                kotlin.jvm.internal.l.d(r1)
                com.apple.android.music.commerce.model.DeviceOffersResponse r1 = (com.apple.android.music.commerce.model.DeviceOffersResponse) r1
                return r1
        }
    }

    static {
            com.apple.android.music.commerce.model.DeviceOffersResponse$Companion r0 = new com.apple.android.music.commerce.model.DeviceOffersResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.model.DeviceOffersResponse.Companion = r0
            return
    }

    public DeviceOffersResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.util.List<com.apple.android.music.commerce.model.DeviceOffer> getOffers() {
            r0 = this;
            java.util.List<com.apple.android.music.commerce.model.DeviceOffer> r0 = r0.offers
            return r0
    }

    public final void setOffers(java.util.List<com.apple.android.music.commerce.model.DeviceOffer> r1) {
            r0 = this;
            r0.offers = r1
            return
    }
}
