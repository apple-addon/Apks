package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R\u001e\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010'\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010\u0010R\u001c\u0010*\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010\u0010R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u000e\"\u0004\b5\u0010\u0010R\u001a\u00106\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00108\"\u0004\b9\u0010:R\u001a\u0010;\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00108\"\u0004\b<\u0010:¨\u0006>"}, d2 = {"Lcom/apple/android/music/commerce/model/AMPurchase;", "", "<init>", "()V", "purchaseState", "", "getPurchaseState", "()Ljava/lang/Integer;", "setPurchaseState", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "accountId", "", "getAccountId", "()Ljava/lang/String;", "setAccountId", "(Ljava/lang/String;)V", "profileId", "getProfileId", "setProfileId", "developerPayload", "getDeveloperPayload", "setDeveloperPayload", "orderId", "getOrderId", "setOrderId", "originalJson", "getOriginalJson", "setOriginalJson", "packageName", "getPackageName", "setPackageName", "purchaseTime", "", "getPurchaseTime", "()Ljava/lang/Long;", "setPurchaseTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "purchaseToken", "getPurchaseToken", "setPurchaseToken", "signature", "getSignature", "setSignature", "skuList", "", "getSkuList", "()Ljava/util/List;", "setSkuList", "(Ljava/util/List;)V", "sku", "getSku", "setSku", "isAcknowledged", "", "()Z", "setAcknowledged", "(Z)V", "isAutoRenewing", "setAutoRenewing", "PurchaseResult", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMPurchase {
    private java.lang.String accountId;
    private java.lang.String developerPayload;
    private boolean isAcknowledged;
    private boolean isAutoRenewing;
    private java.lang.String orderId;
    private java.lang.String originalJson;
    private java.lang.String packageName;
    private java.lang.String profileId;
    private java.lang.Integer purchaseState;
    private java.lang.Long purchaseTime;
    private java.lang.String purchaseToken;
    private java.lang.String signature;
    private java.lang.String sku;
    private java.util.List<java.lang.String> skuList;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u000e\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012¨\u0006$"}, d2 = {"Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;", "", "<init>", "()V", "Lcom/apple/android/music/commerce/model/AMBillingResult;", "billingResult", "Lcom/apple/android/music/commerce/model/AMBillingResult;", "getBillingResult", "()Lcom/apple/android/music/commerce/model/AMBillingResult;", "setBillingResult", "(Lcom/apple/android/music/commerce/model/AMBillingResult;)V", "", "Lcom/apple/android/music/commerce/model/AMPurchase;", "purchaseList", "Ljava/util/List;", "getPurchaseList", "()Ljava/util/List;", "setPurchaseList", "(Ljava/util/List;)V", "", "responseCode", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "", "isPurchaseHistory", "Z", "()Z", "setPurchaseHistory", "(Z)V", "Ls6/l;", "purchaseHistoryRecordList", "getPurchaseHistoryRecordList", "setPurchaseHistoryRecordList", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PurchaseResult {
        private com.apple.android.music.commerce.model.AMBillingResult billingResult;
        private boolean isPurchaseHistory;
        private java.util.List<? extends p377s6.C6268l> purchaseHistoryRecordList;
        private java.util.List<com.apple.android.music.commerce.model.AMPurchase> purchaseList;
        private java.lang.Integer responseCode;

        public PurchaseResult() {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.commerce.model.AMBillingResult getBillingResult() {
                r0 = this;
                com.apple.android.music.commerce.model.AMBillingResult r0 = r0.billingResult
                return r0
        }

        public final java.util.List<p377s6.C6268l> getPurchaseHistoryRecordList() {
                r0 = this;
                java.util.List<? extends s6.l> r0 = r0.purchaseHistoryRecordList
                return r0
        }

        public final java.util.List<com.apple.android.music.commerce.model.AMPurchase> getPurchaseList() {
                r0 = this;
                java.util.List<com.apple.android.music.commerce.model.AMPurchase> r0 = r0.purchaseList
                return r0
        }

        public final java.lang.Integer getResponseCode() {
                r0 = this;
                java.lang.Integer r0 = r0.responseCode
                return r0
        }

        public final boolean isPurchaseHistory() {
                r0 = this;
                boolean r0 = r0.isPurchaseHistory
                return r0
        }

        public final void setBillingResult(com.apple.android.music.commerce.model.AMBillingResult r1) {
                r0 = this;
                r0.billingResult = r1
                return
        }

        public final void setPurchaseHistory(boolean r1) {
                r0 = this;
                r0.isPurchaseHistory = r1
                return
        }

        public final void setPurchaseHistoryRecordList(java.util.List<? extends p377s6.C6268l> r1) {
                r0 = this;
                r0.purchaseHistoryRecordList = r1
                return
        }

        public final void setPurchaseList(java.util.List<com.apple.android.music.commerce.model.AMPurchase> r1) {
                r0 = this;
                r0.purchaseList = r1
                return
        }

        public final void setResponseCode(java.lang.Integer r1) {
                r0 = this;
                r0.responseCode = r1
                return
        }
    }

    public AMPurchase() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getAccountId() {
            r0 = this;
            java.lang.String r0 = r0.accountId
            return r0
    }

    public final java.lang.String getDeveloperPayload() {
            r0 = this;
            java.lang.String r0 = r0.developerPayload
            return r0
    }

    public final java.lang.String getOrderId() {
            r0 = this;
            java.lang.String r0 = r0.orderId
            return r0
    }

    public final java.lang.String getOriginalJson() {
            r0 = this;
            java.lang.String r0 = r0.originalJson
            return r0
    }

    public final java.lang.String getPackageName() {
            r0 = this;
            java.lang.String r0 = r0.packageName
            return r0
    }

    public final java.lang.String getProfileId() {
            r0 = this;
            java.lang.String r0 = r0.profileId
            return r0
    }

    public final java.lang.Integer getPurchaseState() {
            r0 = this;
            java.lang.Integer r0 = r0.purchaseState
            return r0
    }

    public final java.lang.Long getPurchaseTime() {
            r0 = this;
            java.lang.Long r0 = r0.purchaseTime
            return r0
    }

    public final java.lang.String getPurchaseToken() {
            r0 = this;
            java.lang.String r0 = r0.purchaseToken
            return r0
    }

    public final java.lang.String getSignature() {
            r0 = this;
            java.lang.String r0 = r0.signature
            return r0
    }

    public final java.lang.String getSku() {
            r0 = this;
            java.lang.String r0 = r0.sku
            return r0
    }

    public final java.util.List<java.lang.String> getSkuList() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.skuList
            return r0
    }

    public final boolean isAcknowledged() {
            r0 = this;
            boolean r0 = r0.isAcknowledged
            return r0
    }

    public final boolean isAutoRenewing() {
            r0 = this;
            boolean r0 = r0.isAutoRenewing
            return r0
    }

    public final void setAccountId(java.lang.String r1) {
            r0 = this;
            r0.accountId = r1
            return
    }

    public final void setAcknowledged(boolean r1) {
            r0 = this;
            r0.isAcknowledged = r1
            return
    }

    public final void setAutoRenewing(boolean r1) {
            r0 = this;
            r0.isAutoRenewing = r1
            return
    }

    public final void setDeveloperPayload(java.lang.String r1) {
            r0 = this;
            r0.developerPayload = r1
            return
    }

    public final void setOrderId(java.lang.String r1) {
            r0 = this;
            r0.orderId = r1
            return
    }

    public final void setOriginalJson(java.lang.String r1) {
            r0 = this;
            r0.originalJson = r1
            return
    }

    public final void setPackageName(java.lang.String r1) {
            r0 = this;
            r0.packageName = r1
            return
    }

    public final void setProfileId(java.lang.String r1) {
            r0 = this;
            r0.profileId = r1
            return
    }

    public final void setPurchaseState(java.lang.Integer r1) {
            r0 = this;
            r0.purchaseState = r1
            return
    }

    public final void setPurchaseTime(java.lang.Long r1) {
            r0 = this;
            r0.purchaseTime = r1
            return
    }

    public final void setPurchaseToken(java.lang.String r1) {
            r0 = this;
            r0.purchaseToken = r1
            return
    }

    public final void setSignature(java.lang.String r1) {
            r0 = this;
            r0.signature = r1
            return
    }

    public final void setSku(java.lang.String r1) {
            r0 = this;
            r0.sku = r1
            return
    }

    public final void setSkuList(java.util.List<java.lang.String> r1) {
            r0 = this;
            r0.skuList = r1
            return
    }
}
