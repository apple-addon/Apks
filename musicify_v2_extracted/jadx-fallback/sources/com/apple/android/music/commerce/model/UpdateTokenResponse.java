package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR:\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "eventType", "", "getEventType", "()Ljava/lang/String;", "setEventType", "(Ljava/lang/String;)V", "skuType", "getSkuType", "setSkuType", "metrics", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getMetrics", "()Ljava/util/HashMap;", "setMetrics", "(Ljava/util/HashMap;)V", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateTokenResponse extends com.apple.android.music.commerce.model.CommerceBaseResponse {
    public static final com.apple.android.music.commerce.model.UpdateTokenResponse.Companion Companion = null;
    private java.lang.String eventType;
    private java.util.HashMap<java.lang.String, java.lang.Object> metrics;
    private java.lang.String skuType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/UpdateTokenResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "toUpdateTokenResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.commerce.model.UpdateTokenResponse toUpdateTokenResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.commerce.model.UpdateTokenResponse> r0 = com.apple.android.music.commerce.model.UpdateTokenResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.commerce.model.UpdateTokenResponse r2 = (com.apple.android.music.commerce.model.UpdateTokenResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.commerce.model.UpdateTokenResponse$Companion r0 = new com.apple.android.music.commerce.model.UpdateTokenResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.model.UpdateTokenResponse.Companion = r0
            return
    }

    public UpdateTokenResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getEventType() {
            r0 = this;
            java.lang.String r0 = r0.eventType
            return r0
    }

    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetrics() {
            r0 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r0.metrics
            return r0
    }

    public final java.lang.String getSkuType() {
            r0 = this;
            java.lang.String r0 = r0.skuType
            return r0
    }

    public final void setEventType(java.lang.String r1) {
            r0 = this;
            r0.eventType = r1
            return
    }

    public final void setMetrics(java.util.HashMap<java.lang.String, java.lang.Object> r1) {
            r0 = this;
            r0.metrics = r1
            return
    }

    public final void setSkuType(java.lang.String r1) {
            r0 = this;
            r0.skuType = r1
            return
    }
}
