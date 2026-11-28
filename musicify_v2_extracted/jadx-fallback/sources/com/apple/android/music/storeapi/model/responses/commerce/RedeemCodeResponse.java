package com.apple.android.music.storeapi.model.responses.commerce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001,B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J]\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010'\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001e¨\u0006-"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;", "Lcom/apple/android/music/storeapi/model/responses/ErrorBase;", "redeemedCredit", "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;", "totalCredit", "Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;", "customizedThankYouPageURL", "", "postRedemptionRedirectURL", "thankYouAMCData", "Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;", "status", "", "userPresentableErrorMessage", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;)V", "getRedeemedCredit", "()Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;", "getTotalCredit", "()Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;", "getCustomizedThankYouPageURL", "()Ljava/lang/String;", "getPostRedemptionRedirectURL", "getThankYouAMCData", "()Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;", "getStatus", "()Ljava/lang/Object;", "getUserPresentableErrorMessage", "isSuccess", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RedeemCodeResponse extends com.apple.android.music.storeapi.model.responses.ErrorBase {
    public static final com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("customizedThankYouPageURL")
    private final java.lang.String customizedThankYouPageURL;

    @com.google.gson.annotations.SerializedName("postRedemptionRedirectURL")
    private final java.lang.String postRedemptionRedirectURL;

    @com.google.gson.annotations.SerializedName("redeemedCredit")
    private final com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit redeemedCredit;

    @com.google.gson.annotations.SerializedName("status")
    private final java.lang.Object status;

    @com.google.gson.annotations.SerializedName("thankYouAMCData")
    private final com.apple.android.music.storeapi.model.responses.commerce.PlacardData thankYouAMCData;

    @com.google.gson.annotations.SerializedName("totalCredit")
    private final com.apple.android.music.storeapi.model.responses.commerce.TotalCredit totalCredit;

    @com.google.gson.annotations.SerializedName("userPresentableErrorMessage")
    private final java.lang.String userPresentableErrorMessage;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;", "toRedeemCodeResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse toRedeemCodeResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse> r0 = com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r2 = (com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse.Companion = r0
            return
    }

    public RedeemCodeResponse() {
            r10 = this;
            r8 = 127(0x7f, float:1.78E-43)
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public RedeemCodeResponse(com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r1, com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.responses.commerce.PlacardData r5, java.lang.Object r6, java.lang.String r7) {
            r0 = this;
            r0.<init>()
            r0.redeemedCredit = r1
            r0.totalCredit = r2
            r0.customizedThankYouPageURL = r3
            r0.postRedemptionRedirectURL = r4
            r0.thankYouAMCData = r5
            r0.status = r6
            r0.userPresentableErrorMessage = r7
            return
    }

    public /* synthetic */ RedeemCodeResponse(com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r2, com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.responses.commerce.PlacardData r6, java.lang.Object r7, java.lang.String r8, int r9, kotlin.jvm.internal.C5263g r10) {
            r1 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L6
            r2 = r0
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lb
            r3 = r0
        Lb:
            r10 = r9 & 4
            if (r10 == 0) goto L10
            r4 = r0
        L10:
            r10 = r9 & 8
            if (r10 == 0) goto L15
            r5 = r0
        L15:
            r10 = r9 & 16
            if (r10 == 0) goto L1a
            r6 = r0
        L1a:
            r10 = r9 & 32
            if (r10 == 0) goto L1f
            r7 = r0
        L1f:
            r9 = r9 & 64
            if (r9 == 0) goto L24
            r8 = r0
        L24:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse copy$default(com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r0, com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r1, com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.responses.commerce.PlacardData r5, java.lang.Object r6, java.lang.String r7, int r8, java.lang.Object r9) {
            r9 = r8 & 1
            if (r9 == 0) goto L6
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r1 = r0.redeemedCredit
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r2 = r0.totalCredit
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            java.lang.String r3 = r0.customizedThankYouPageURL
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            java.lang.String r4 = r0.postRedemptionRedirectURL
        L18:
            r9 = r8 & 16
            if (r9 == 0) goto L1e
            com.apple.android.music.storeapi.model.responses.commerce.PlacardData r5 = r0.thankYouAMCData
        L1e:
            r9 = r8 & 32
            if (r9 == 0) goto L24
            java.lang.Object r6 = r0.status
        L24:
            r8 = r8 & 64
            if (r8 == 0) goto L2a
            java.lang.String r7 = r0.userPresentableErrorMessage
        L2a:
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r0 = r0.redeemedCredit
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.commerce.TotalCredit component2() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r0 = r0.totalCredit
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.customizedThankYouPageURL
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.postRedemptionRedirectURL
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.commerce.PlacardData component5() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.commerce.PlacardData r0 = r0.thankYouAMCData
            return r0
    }

    public final java.lang.Object component6() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.userPresentableErrorMessage
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse copy(com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r1, com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.responses.commerce.PlacardData r5, java.lang.Object r6, java.lang.String r7) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r0 = new com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r5 = (com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse) r5
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r1 = r4.redeemedCredit
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r3 = r5.redeemedCredit
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r1 = r4.totalCredit
            com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r3 = r5.totalCredit
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.customizedThankYouPageURL
            java.lang.String r3 = r5.customizedThankYouPageURL
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.postRedemptionRedirectURL
            java.lang.String r3 = r5.postRedemptionRedirectURL
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            com.apple.android.music.storeapi.model.responses.commerce.PlacardData r1 = r4.thankYouAMCData
            com.apple.android.music.storeapi.model.responses.commerce.PlacardData r3 = r5.thankYouAMCData
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.Object r1 = r4.status
            java.lang.Object r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r4 = r4.userPresentableErrorMessage
            java.lang.String r5 = r5.userPresentableErrorMessage
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L59
            return r2
        L59:
            return r0
    }

    public final java.lang.String getCustomizedThankYouPageURL() {
            r0 = this;
            java.lang.String r0 = r0.customizedThankYouPageURL
            return r0
    }

    public final java.lang.String getPostRedemptionRedirectURL() {
            r0 = this;
            java.lang.String r0 = r0.postRedemptionRedirectURL
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit getRedeemedCredit() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r0 = r0.redeemedCredit
            return r0
    }

    public final java.lang.Object getStatus() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.commerce.PlacardData getThankYouAMCData() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.commerce.PlacardData r0 = r0.thankYouAMCData
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.commerce.TotalCredit getTotalCredit() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r0 = r0.totalCredit
            return r0
    }

    public final java.lang.String getUserPresentableErrorMessage() {
            r0 = this;
            java.lang.String r0 = r0.userPresentableErrorMessage
            return r0
    }

    public int hashCode() {
            r3 = this;
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r0 = r3.redeemedCredit
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r2 = r3.totalCredit
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.customizedThankYouPageURL
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.postRedemptionRedirectURL
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.responses.commerce.PlacardData r2 = r3.thankYouAMCData
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Object r2 = r3.status
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.userPresentableErrorMessage
            if (r3 != 0) goto L53
            goto L57
        L53:
            int r1 = r3.hashCode()
        L57:
            int r0 = r0 + r1
            return r0
    }

    public final boolean isSuccess() {
            r1 = this;
            java.lang.Object r1 = r1.status
            java.lang.String r0 = "success"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            return r1
    }

    public java.lang.String toString() {
            r8 = this;
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r0 = r8.redeemedCredit
            com.apple.android.music.storeapi.model.responses.commerce.TotalCredit r1 = r8.totalCredit
            java.lang.String r2 = r8.customizedThankYouPageURL
            java.lang.String r3 = r8.postRedemptionRedirectURL
            com.apple.android.music.storeapi.model.responses.commerce.PlacardData r4 = r8.thankYouAMCData
            java.lang.Object r5 = r8.status
            java.lang.String r8 = r8.userPresentableErrorMessage
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "RedeemCodeResponse(redeemedCredit="
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r0 = ", totalCredit="
            r6.append(r0)
            r6.append(r1)
            java.lang.String r0 = ", customizedThankYouPageURL="
            r6.append(r0)
            java.lang.String r0 = ", postRedemptionRedirectURL="
            java.lang.String r1 = ", thankYouAMCData="
            G4.A.c(r6, r2, r0, r3, r1)
            r6.append(r4)
            java.lang.String r0 = ", status="
            r6.append(r0)
            r6.append(r5)
            java.lang.String r0 = ", userPresentableErrorMessage="
            r6.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r8 = J3.B.a(r6, r8, r0)
            return r8
    }
}
