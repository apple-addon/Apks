package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010B\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0092\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\f\u0010\u001bR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u000e\u0010\u001b¨\u00061"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "creditCardId", "", "creditCardLastFourDigits", "billingType", "verificationType", "creditCardImageUrl", "cardFooter", "cardDetails", "smsSessionID", "liteSMSSessionID", "isCVVRequired", "", "isSubscriber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCreditCardId", "()Ljava/lang/String;", "getCreditCardLastFourDigits", "getBillingType", "getVerificationType", "getCreditCardImageUrl", "getCardFooter", "getCardDetails", "getSmsSessionID", "getLiteSMSSessionID", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "equals", "other", "", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ITunesAccountPaymentInfoResponse extends com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse {
    public static final com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("billingType")
    private final java.lang.String billingType;

    @com.google.gson.annotations.SerializedName("card-details")
    private final java.lang.String cardDetails;

    @com.google.gson.annotations.SerializedName("card-footer")
    private final java.lang.String cardFooter;

    @com.google.gson.annotations.SerializedName("creditCardId")
    private final java.lang.String creditCardId;
    private final java.lang.String creditCardImageUrl;

    @com.google.gson.annotations.SerializedName("creditCardLastFourDigits")
    private final java.lang.String creditCardLastFourDigits;

    @com.google.gson.annotations.SerializedName("isCVVRequired")
    private final java.lang.Boolean isCVVRequired;

    @com.google.gson.annotations.SerializedName("isSubscriber")
    private final java.lang.Boolean isSubscriber;

    @com.google.gson.annotations.SerializedName("liteSMSSessionID")
    private final java.lang.String liteSMSSessionID;

    @com.google.gson.annotations.SerializedName("smsSessionID")
    private final java.lang.String smsSessionID;

    @com.google.gson.annotations.SerializedName("verificationType")
    private final java.lang.String verificationType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "toITunesAccountPaymentInfoResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse toITunesAccountPaymentInfoResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                B extends com.apple.android.music.storeapi.modelprivate.Response r1 = r2.f76211b
                r1.bodyAsString()
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                java.lang.String r1 = r1.bodyAsString()
                java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> r0 = com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse.class
                java.lang.Object r1 = r2.fromJson(r1, r0)
                com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse) r1
                if (r1 != 0) goto L1e
                r1 = 0
            L1e:
                return r1
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse.Companion = r0
            return
    }

    public ITunesAccountPaymentInfoResponse() {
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

    public ITunesAccountPaymentInfoResponse(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Boolean r10, java.lang.Boolean r11) {
            r0 = this;
            r0.<init>()
            r0.creditCardId = r1
            r0.creditCardLastFourDigits = r2
            r0.billingType = r3
            r0.verificationType = r4
            r0.creditCardImageUrl = r5
            r0.cardFooter = r6
            r0.cardDetails = r7
            r0.smsSessionID = r8
            r0.liteSMSSessionID = r9
            r0.isCVVRequired = r10
            r0.isSubscriber = r11
            return
    }

    public /* synthetic */ ITunesAccountPaymentInfoResponse(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.Boolean r11, java.lang.Boolean r12, int r13, kotlin.jvm.internal.C5263g r14) {
            r1 = this;
            r14 = r13 & 1
            r0 = 0
            if (r14 == 0) goto L6
            r2 = r0
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lb
            r3 = r0
        Lb:
            r14 = r13 & 4
            if (r14 == 0) goto L10
            r4 = r0
        L10:
            r14 = r13 & 8
            if (r14 == 0) goto L15
            r5 = r0
        L15:
            r14 = r13 & 16
            if (r14 == 0) goto L1a
            r6 = r0
        L1a:
            r14 = r13 & 32
            if (r14 == 0) goto L1f
            r7 = r0
        L1f:
            r14 = r13 & 64
            if (r14 == 0) goto L24
            r8 = r0
        L24:
            r14 = r13 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L29
            r9 = r0
        L29:
            r14 = r13 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L2e
            r10 = r0
        L2e:
            r14 = r13 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L33
            r11 = r0
        L33:
            r13 = r13 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L38
            r12 = r0
        L38:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse copy$default(com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Boolean r10, java.lang.Boolean r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L6
            java.lang.String r1 = r0.creditCardId
        L6:
            r13 = r12 & 2
            if (r13 == 0) goto Lc
            java.lang.String r2 = r0.creditCardLastFourDigits
        Lc:
            r13 = r12 & 4
            if (r13 == 0) goto L12
            java.lang.String r3 = r0.billingType
        L12:
            r13 = r12 & 8
            if (r13 == 0) goto L18
            java.lang.String r4 = r0.verificationType
        L18:
            r13 = r12 & 16
            if (r13 == 0) goto L1e
            java.lang.String r5 = r0.creditCardImageUrl
        L1e:
            r13 = r12 & 32
            if (r13 == 0) goto L24
            java.lang.String r6 = r0.cardFooter
        L24:
            r13 = r12 & 64
            if (r13 == 0) goto L2a
            java.lang.String r7 = r0.cardDetails
        L2a:
            r13 = r12 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L30
            java.lang.String r8 = r0.smsSessionID
        L30:
            r13 = r12 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L36
            java.lang.String r9 = r0.liteSMSSessionID
        L36:
            r13 = r12 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L3c
            java.lang.Boolean r10 = r0.isCVVRequired
        L3c:
            r12 = r12 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L42
            java.lang.Boolean r11 = r0.isSubscriber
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
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.creditCardId
            return r0
    }

    public final java.lang.Boolean component10() {
            r0 = this;
            java.lang.Boolean r0 = r0.isCVVRequired
            return r0
    }

    public final java.lang.Boolean component11() {
            r0 = this;
            java.lang.Boolean r0 = r0.isSubscriber
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.creditCardLastFourDigits
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.billingType
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.verificationType
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.creditCardImageUrl
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.cardFooter
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.cardDetails
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.smsSessionID
            return r0
    }

    public final java.lang.String component9() {
            r0 = this;
            java.lang.String r0 = r0.liteSMSSessionID
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Boolean r10, java.lang.Boolean r11) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r0 = new com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r5 = (com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse) r5
            java.lang.String r1 = r4.creditCardId
            java.lang.String r3 = r5.creditCardId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.creditCardLastFourDigits
            java.lang.String r3 = r5.creditCardLastFourDigits
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.billingType
            java.lang.String r3 = r5.billingType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.verificationType
            java.lang.String r3 = r5.verificationType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.creditCardImageUrl
            java.lang.String r3 = r5.creditCardImageUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.cardFooter
            java.lang.String r3 = r5.cardFooter
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r4.cardDetails
            java.lang.String r3 = r5.cardDetails
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r1 = r4.smsSessionID
            java.lang.String r3 = r5.smsSessionID
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.String r1 = r4.liteSMSSessionID
            java.lang.String r3 = r5.liteSMSSessionID
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            java.lang.Boolean r1 = r4.isCVVRequired
            java.lang.Boolean r3 = r5.isCVVRequired
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            java.lang.Boolean r4 = r4.isSubscriber
            java.lang.Boolean r5 = r5.isSubscriber
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L85
            return r2
        L85:
            return r0
    }

    public final java.lang.String getBillingType() {
            r0 = this;
            java.lang.String r0 = r0.billingType
            return r0
    }

    public final java.lang.String getCardDetails() {
            r0 = this;
            java.lang.String r0 = r0.cardDetails
            return r0
    }

    public final java.lang.String getCardFooter() {
            r0 = this;
            java.lang.String r0 = r0.cardFooter
            return r0
    }

    public final java.lang.String getCreditCardId() {
            r0 = this;
            java.lang.String r0 = r0.creditCardId
            return r0
    }

    public final java.lang.String getCreditCardImageUrl() {
            r0 = this;
            java.lang.String r0 = r0.creditCardImageUrl
            return r0
    }

    public final java.lang.String getCreditCardLastFourDigits() {
            r0 = this;
            java.lang.String r0 = r0.creditCardLastFourDigits
            return r0
    }

    public final java.lang.String getLiteSMSSessionID() {
            r0 = this;
            java.lang.String r0 = r0.liteSMSSessionID
            return r0
    }

    public final java.lang.String getSmsSessionID() {
            r0 = this;
            java.lang.String r0 = r0.smsSessionID
            return r0
    }

    public final java.lang.String getVerificationType() {
            r0 = this;
            java.lang.String r0 = r0.verificationType
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.creditCardId
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.creditCardLastFourDigits
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.billingType
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.verificationType
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.creditCardImageUrl
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.cardFooter
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.cardDetails
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.smsSessionID
            if (r2 != 0) goto L61
            r2 = r1
            goto L65
        L61:
            int r2 = r2.hashCode()
        L65:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.liteSMSSessionID
            if (r2 != 0) goto L6e
            r2 = r1
            goto L72
        L6e:
            int r2 = r2.hashCode()
        L72:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isCVVRequired
            if (r2 != 0) goto L7b
            r2 = r1
            goto L7f
        L7b:
            int r2 = r2.hashCode()
        L7f:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r3 = r3.isSubscriber
            if (r3 != 0) goto L87
            goto L8b
        L87:
            int r1 = r3.hashCode()
        L8b:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.Boolean isCVVRequired() {
            r0 = this;
            java.lang.Boolean r0 = r0.isCVVRequired
            return r0
    }

    public final java.lang.Boolean isSubscriber() {
            r0 = this;
            java.lang.Boolean r0 = r0.isSubscriber
            return r0
    }

    public java.lang.String toString() {
            r13 = this;
            java.lang.String r0 = r13.creditCardId
            java.lang.String r1 = r13.creditCardLastFourDigits
            java.lang.String r2 = r13.billingType
            java.lang.String r3 = r13.verificationType
            java.lang.String r4 = r13.creditCardImageUrl
            java.lang.String r5 = r13.cardFooter
            java.lang.String r6 = r13.cardDetails
            java.lang.String r7 = r13.smsSessionID
            java.lang.String r8 = r13.liteSMSSessionID
            java.lang.Boolean r9 = r13.isCVVRequired
            java.lang.Boolean r13 = r13.isSubscriber
            java.lang.String r10 = "ITunesAccountPaymentInfoResponse(creditCardId="
            java.lang.String r11 = ", creditCardLastFourDigits="
            java.lang.String r12 = ", billingType="
            java.lang.StringBuilder r0 = A6.m.b(r10, r0, r11, r1, r12)
            java.lang.String r1 = ", verificationType="
            java.lang.String r10 = ", creditCardImageUrl="
            G4.A.c(r0, r2, r1, r3, r10)
            java.lang.String r1 = ", cardFooter="
            java.lang.String r2 = ", cardDetails="
            G4.A.c(r0, r4, r1, r5, r2)
            java.lang.String r1 = ", smsSessionID="
            java.lang.String r2 = ", liteSMSSessionID="
            G4.A.c(r0, r6, r1, r7, r2)
            r0.append(r8)
            java.lang.String r1 = ", isCVVRequired="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = ", isSubscriber="
            r0.append(r1)
            r0.append(r13)
            java.lang.String r13 = ")"
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            return r13
    }
}
