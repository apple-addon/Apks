package com.apple.android.music.storeapi.model.responses.carrier;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b&\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010B\u0083\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0085\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010,\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u000bHÖ\u0001J\t\u0010/\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0016\u0010\u000f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u00061"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;", "", "fuseCarrierBundleStatus", "Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;", "isAcceptedFuseTnC", "", "fuseHeaderEnrichmentUrl", "", "fuseHeaderEnrichmentMessage", "fuseHeaderEnrichmentSessionId", "waitTime", "", "isFamily", "msisdn", "fuseCarrierSubscribeUrl", "errorCode", "errorMessageKey", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getFuseCarrierBundleStatus", "()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;", "()Z", "getFuseHeaderEnrichmentUrl", "()Ljava/lang/String;", "getFuseHeaderEnrichmentMessage", "getFuseHeaderEnrichmentSessionId", "getWaitTime", "()I", "getMsisdn", "getFuseCarrierSubscribeUrl", "getErrorCode", "getErrorMessageKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeaderEnrichmentResponse {
    public static final com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("errorCode")
    private final int errorCode;

    @com.google.gson.annotations.SerializedName("errorMessageKey")
    private final java.lang.String errorMessageKey;

    @com.google.gson.annotations.SerializedName("fuseCarrierBundleStatus")
    private final com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus fuseCarrierBundleStatus;

    @com.google.gson.annotations.SerializedName("fuseCarrierSubscribeUrl")
    private final java.lang.String fuseCarrierSubscribeUrl;

    @com.google.gson.annotations.SerializedName("fuseHeaderEnrichmentMessage")
    private final java.lang.String fuseHeaderEnrichmentMessage;

    @com.google.gson.annotations.SerializedName("fuseHeaderEnrichmentSessionId")
    private final java.lang.String fuseHeaderEnrichmentSessionId;

    @com.google.gson.annotations.SerializedName("fuseHeaderEnrichmentUrl")
    private final java.lang.String fuseHeaderEnrichmentUrl;

    @com.google.gson.annotations.SerializedName("isAcceptedFuseTnC")
    private final boolean isAcceptedFuseTnC;

    @com.google.gson.annotations.SerializedName("isFamily")
    private final boolean isFamily;

    @com.google.gson.annotations.SerializedName("msisdn")
    private final java.lang.String msisdn;

    @com.google.gson.annotations.SerializedName("waitTime")
    private final int waitTime;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;", "toHeaderEnrichmentResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse toHeaderEnrichmentResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse> r0 = com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r2 = (com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse.Companion = r0
            return
    }

    public HeaderEnrichmentResponse() {
            r14 = this;
            r12 = 2047(0x7ff, float:2.868E-42)
            r13 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public HeaderEnrichmentResponse(com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1, boolean r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, boolean r7, java.lang.String r8, java.lang.String r9, int r10, java.lang.String r11) {
            r0 = this;
            r0.<init>()
            r0.fuseCarrierBundleStatus = r1
            r0.isAcceptedFuseTnC = r2
            r0.fuseHeaderEnrichmentUrl = r3
            r0.fuseHeaderEnrichmentMessage = r4
            r0.fuseHeaderEnrichmentSessionId = r5
            r0.waitTime = r6
            r0.isFamily = r7
            r0.msisdn = r8
            r0.fuseCarrierSubscribeUrl = r9
            r0.errorCode = r10
            r0.errorMessageKey = r11
            return
    }

    public /* synthetic */ HeaderEnrichmentResponse(com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r3, boolean r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8, boolean r9, java.lang.String r10, java.lang.String r11, int r12, java.lang.String r13, int r14, kotlin.jvm.internal.C5263g r15) {
            r2 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L6
            r3 = r0
        L6:
            r15 = r14 & 2
            r1 = 0
            if (r15 == 0) goto Lc
            r4 = r1
        Lc:
            r15 = r14 & 4
            if (r15 == 0) goto L11
            r5 = r0
        L11:
            r15 = r14 & 8
            if (r15 == 0) goto L16
            r6 = r0
        L16:
            r15 = r14 & 16
            if (r15 == 0) goto L1b
            r7 = r0
        L1b:
            r15 = r14 & 32
            if (r15 == 0) goto L20
            r8 = r1
        L20:
            r15 = r14 & 64
            if (r15 == 0) goto L25
            r9 = r1
        L25:
            r15 = r14 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L2a
            r10 = r0
        L2a:
            r15 = r14 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L2f
            r11 = r0
        L2f:
            r15 = r14 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L34
            r12 = r1
        L34:
            r14 = r14 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L39
            r13 = r0
        L39:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse copy$default(com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r0, com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1, boolean r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, boolean r7, java.lang.String r8, java.lang.String r9, int r10, java.lang.String r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L6
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = r0.fuseCarrierBundleStatus
        L6:
            r13 = r12 & 2
            if (r13 == 0) goto Lc
            boolean r2 = r0.isAcceptedFuseTnC
        Lc:
            r13 = r12 & 4
            if (r13 == 0) goto L12
            java.lang.String r3 = r0.fuseHeaderEnrichmentUrl
        L12:
            r13 = r12 & 8
            if (r13 == 0) goto L18
            java.lang.String r4 = r0.fuseHeaderEnrichmentMessage
        L18:
            r13 = r12 & 16
            if (r13 == 0) goto L1e
            java.lang.String r5 = r0.fuseHeaderEnrichmentSessionId
        L1e:
            r13 = r12 & 32
            if (r13 == 0) goto L24
            int r6 = r0.waitTime
        L24:
            r13 = r12 & 64
            if (r13 == 0) goto L2a
            boolean r7 = r0.isFamily
        L2a:
            r13 = r12 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L30
            java.lang.String r8 = r0.msisdn
        L30:
            r13 = r12 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L36
            java.lang.String r9 = r0.fuseCarrierSubscribeUrl
        L36:
            r13 = r12 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L3c
            int r10 = r0.errorCode
        L3c:
            r12 = r12 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L42
            java.lang.String r11 = r0.errorMessageKey
        L42:
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = r0.fuseCarrierBundleStatus
            return r0
    }

    public final int component10() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    public final java.lang.String component11() {
            r0 = this;
            java.lang.String r0 = r0.errorMessageKey
            return r0
    }

    public final boolean component2() {
            r0 = this;
            boolean r0 = r0.isAcceptedFuseTnC
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.fuseHeaderEnrichmentUrl
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.fuseHeaderEnrichmentMessage
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.fuseHeaderEnrichmentSessionId
            return r0
    }

    public final int component6() {
            r0 = this;
            int r0 = r0.waitTime
            return r0
    }

    public final boolean component7() {
            r0 = this;
            boolean r0 = r0.isFamily
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.msisdn
            return r0
    }

    public final java.lang.String component9() {
            r0 = this;
            java.lang.String r0 = r0.fuseCarrierSubscribeUrl
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse copy(com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1, boolean r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, boolean r7, java.lang.String r8, java.lang.String r9, int r10, java.lang.String r11) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r0 = new com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r5 = (com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse) r5
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = r4.fuseCarrierBundleStatus
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r3 = r5.fuseCarrierBundleStatus
            if (r1 == r3) goto L13
            return r2
        L13:
            boolean r1 = r4.isAcceptedFuseTnC
            boolean r3 = r5.isAcceptedFuseTnC
            if (r1 == r3) goto L1a
            return r2
        L1a:
            java.lang.String r1 = r4.fuseHeaderEnrichmentUrl
            java.lang.String r3 = r5.fuseHeaderEnrichmentUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L25
            return r2
        L25:
            java.lang.String r1 = r4.fuseHeaderEnrichmentMessage
            java.lang.String r3 = r5.fuseHeaderEnrichmentMessage
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            java.lang.String r1 = r4.fuseHeaderEnrichmentSessionId
            java.lang.String r3 = r5.fuseHeaderEnrichmentSessionId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3b
            return r2
        L3b:
            int r1 = r4.waitTime
            int r3 = r5.waitTime
            if (r1 == r3) goto L42
            return r2
        L42:
            boolean r1 = r4.isFamily
            boolean r3 = r5.isFamily
            if (r1 == r3) goto L49
            return r2
        L49:
            java.lang.String r1 = r4.msisdn
            java.lang.String r3 = r5.msisdn
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L54
            return r2
        L54:
            java.lang.String r1 = r4.fuseCarrierSubscribeUrl
            java.lang.String r3 = r5.fuseCarrierSubscribeUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L5f
            return r2
        L5f:
            int r1 = r4.errorCode
            int r3 = r5.errorCode
            if (r1 == r3) goto L66
            return r2
        L66:
            java.lang.String r4 = r4.errorMessageKey
            java.lang.String r5 = r5.errorMessageKey
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L71
            return r2
        L71:
            return r0
    }

    public final int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    public final java.lang.String getErrorMessageKey() {
            r0 = this;
            java.lang.String r0 = r0.errorMessageKey
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus getFuseCarrierBundleStatus() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = r0.fuseCarrierBundleStatus
            return r0
    }

    public final java.lang.String getFuseCarrierSubscribeUrl() {
            r0 = this;
            java.lang.String r0 = r0.fuseCarrierSubscribeUrl
            return r0
    }

    public final java.lang.String getFuseHeaderEnrichmentMessage() {
            r0 = this;
            java.lang.String r0 = r0.fuseHeaderEnrichmentMessage
            return r0
    }

    public final java.lang.String getFuseHeaderEnrichmentSessionId() {
            r0 = this;
            java.lang.String r0 = r0.fuseHeaderEnrichmentSessionId
            return r0
    }

    public final java.lang.String getFuseHeaderEnrichmentUrl() {
            r0 = this;
            java.lang.String r0 = r0.fuseHeaderEnrichmentUrl
            return r0
    }

    public final java.lang.String getMsisdn() {
            r0 = this;
            java.lang.String r0 = r0.msisdn
            return r0
    }

    public final int getWaitTime() {
            r0 = this;
            int r0 = r0.waitTime
            return r0
    }

    public int hashCode() {
            r4 = this;
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = r4.fuseCarrierBundleStatus
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            boolean r3 = r4.isAcceptedFuseTnC
            int r0 = F9.j.b(r0, r2, r3)
            java.lang.String r3 = r4.fuseHeaderEnrichmentUrl
            if (r3 != 0) goto L1a
            r3 = r1
            goto L1e
        L1a:
            int r3 = r3.hashCode()
        L1e:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.fuseHeaderEnrichmentMessage
            if (r3 != 0) goto L26
            r3 = r1
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.fuseHeaderEnrichmentSessionId
            if (r3 != 0) goto L32
            r3 = r1
            goto L36
        L32:
            int r3 = r3.hashCode()
        L36:
            int r0 = r0 + r3
            int r0 = r0 * r2
            int r3 = r4.waitTime
            int r0 = I.W.a(r3, r0, r2)
            boolean r3 = r4.isFamily
            int r0 = F9.j.b(r0, r2, r3)
            java.lang.String r3 = r4.msisdn
            if (r3 != 0) goto L4a
            r3 = r1
            goto L4e
        L4a:
            int r3 = r3.hashCode()
        L4e:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.fuseCarrierSubscribeUrl
            if (r3 != 0) goto L56
            r3 = r1
            goto L5a
        L56:
            int r3 = r3.hashCode()
        L5a:
            int r0 = r0 + r3
            int r0 = r0 * r2
            int r3 = r4.errorCode
            int r0 = I.W.a(r3, r0, r2)
            java.lang.String r4 = r4.errorMessageKey
            if (r4 != 0) goto L67
            goto L6b
        L67:
            int r1 = r4.hashCode()
        L6b:
            int r0 = r0 + r1
            return r0
    }

    public final boolean isAcceptedFuseTnC() {
            r0 = this;
            boolean r0 = r0.isAcceptedFuseTnC
            return r0
    }

    public final boolean isFamily() {
            r0 = this;
            boolean r0 = r0.isFamily
            return r0
    }

    public java.lang.String toString() {
            r12 = this;
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = r12.fuseCarrierBundleStatus
            boolean r1 = r12.isAcceptedFuseTnC
            java.lang.String r2 = r12.fuseHeaderEnrichmentUrl
            java.lang.String r3 = r12.fuseHeaderEnrichmentMessage
            java.lang.String r4 = r12.fuseHeaderEnrichmentSessionId
            int r5 = r12.waitTime
            boolean r6 = r12.isFamily
            java.lang.String r7 = r12.msisdn
            java.lang.String r8 = r12.fuseCarrierSubscribeUrl
            int r9 = r12.errorCode
            java.lang.String r12 = r12.errorMessageKey
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "HeaderEnrichmentResponse(fuseCarrierBundleStatus="
            r10.<init>(r11)
            r10.append(r0)
            java.lang.String r0 = ", isAcceptedFuseTnC="
            r10.append(r0)
            r10.append(r1)
            java.lang.String r0 = ", fuseHeaderEnrichmentUrl="
            r10.append(r0)
            java.lang.String r0 = ", fuseHeaderEnrichmentMessage="
            java.lang.String r1 = ", fuseHeaderEnrichmentSessionId="
            G4.A.c(r10, r2, r0, r3, r1)
            java.lang.String r0 = ", waitTime="
            java.lang.String r1 = ", isFamily="
            J3.B.e(r10, r4, r0, r5, r1)
            r10.append(r6)
            java.lang.String r0 = ", msisdn="
            r10.append(r0)
            r10.append(r7)
            java.lang.String r0 = ", fuseCarrierSubscribeUrl="
            r10.append(r0)
            java.lang.String r0 = ", errorCode="
            java.lang.String r1 = ", errorMessageKey="
            J3.B.e(r10, r8, r0, r9, r1)
            java.lang.String r0 = ")"
            java.lang.String r12 = J3.B.a(r10, r12, r0)
            return r12
    }
}
