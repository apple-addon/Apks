package com.apple.android.music.storeapi.model.responses.carrier;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;", "", "statusCode", "", "body", "", "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "getBody", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CarrierSoapResponse {
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse.Companion Companion = null;
    private final java.lang.String body;
    private final int statusCode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;", "toCarrierSoapResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse toCarrierSoapResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse r1 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse
                B extends com.apple.android.music.storeapi.modelprivate.Response r2 = r2.f76211b
                int r0 = r2.getStatusCode()
                java.lang.String r2 = r2.bodyAsString()
                r1.<init>(r0, r2)
                return r1
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse.Companion = r0
            return
    }

    public CarrierSoapResponse(int r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.statusCode = r2
            r1.body = r3
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse copy$default(com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse r0, int r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            int r1 = r0.statusCode
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.body
        Lc:
            com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse r0 = r0.copy(r1, r2)
            return r0
    }

    public final int component1() {
            r0 = this;
            int r0 = r0.statusCode
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.body
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse copy(int r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse r5 = (com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse) r5
            int r1 = r4.statusCode
            int r3 = r5.statusCode
            if (r1 == r3) goto L13
            return r2
        L13:
            java.lang.String r4 = r4.body
            java.lang.String r5 = r5.body
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final java.lang.String getBody() {
            r0 = this;
            java.lang.String r0 = r0.body
            return r0
    }

    public final int getStatusCode() {
            r0 = this;
            int r0 = r0.statusCode
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.statusCode
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            java.lang.String r1 = r1.body
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r3 = this;
            int r0 = r3.statusCode
            java.lang.String r3 = r3.body
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CarrierSoapResponse(statusCode="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", body="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
