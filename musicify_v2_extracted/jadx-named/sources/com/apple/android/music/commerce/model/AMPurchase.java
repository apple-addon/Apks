package com.apple.android.music.commerce.model;

import java.util.List;
import kotlin.Metadata;
import p868s6.C23068l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R\u001e\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010'\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010\u0010R\u001c\u0010*\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010\u0010R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u000e\"\u0004\b5\u0010\u0010R\u001a\u00106\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00108\"\u0004\b9\u0010:R\u001a\u0010;\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00108\"\u0004\b<\u0010:¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/AMPurchase;", "", "<init>", "()V", "purchaseState", "", "getPurchaseState", "()Ljava/lang/Integer;", "setPurchaseState", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "accountId", "", "getAccountId", "()Ljava/lang/String;", "setAccountId", "(Ljava/lang/String;)V", "profileId", "getProfileId", "setProfileId", "developerPayload", "getDeveloperPayload", "setDeveloperPayload", "orderId", "getOrderId", "setOrderId", "originalJson", "getOriginalJson", "setOriginalJson", "packageName", "getPackageName", "setPackageName", "purchaseTime", "", "getPurchaseTime", "()Ljava/lang/Long;", "setPurchaseTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "purchaseToken", "getPurchaseToken", "setPurchaseToken", "signature", "getSignature", "setSignature", "skuList", "", "getSkuList", "()Ljava/util/List;", "setSkuList", "(Ljava/util/List;)V", "sku", "getSku", "setSku", "isAcknowledged", "", "()Z", "setAcknowledged", "(Z)V", "isAutoRenewing", "setAutoRenewing", "PurchaseResult", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMPurchase {
    private String accountId;
    private String developerPayload;
    private boolean isAcknowledged;
    private boolean isAutoRenewing;
    private String orderId;
    private String originalJson;
    private String packageName;
    private String profileId;
    private Integer purchaseState;
    private Long purchaseTime;
    private String purchaseToken;
    private String signature;
    private String sku;
    private List<String> skuList;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u000e\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;", "", "<init>", "()V", "Lcom/apple/android/music/commerce/model/AMBillingResult;", "billingResult", "Lcom/apple/android/music/commerce/model/AMBillingResult;", "getBillingResult", "()Lcom/apple/android/music/commerce/model/AMBillingResult;", "setBillingResult", "(Lcom/apple/android/music/commerce/model/AMBillingResult;)V", "", "Lcom/apple/android/music/commerce/model/AMPurchase;", "purchaseList", "Ljava/util/List;", "getPurchaseList", "()Ljava/util/List;", "setPurchaseList", "(Ljava/util/List;)V", "", "responseCode", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "", "isPurchaseHistory", "Z", "()Z", "setPurchaseHistory", "(Z)V", "Ls6/l;", "purchaseHistoryRecordList", "getPurchaseHistoryRecordList", "setPurchaseHistoryRecordList", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class PurchaseResult {
        private AMBillingResult billingResult;
        private boolean isPurchaseHistory;
        private List<? extends C23068l> purchaseHistoryRecordList;
        private List<AMPurchase> purchaseList;
        private Integer responseCode;

        public final AMBillingResult getBillingResult() {
            return this.billingResult;
        }

        public final List<C23068l> getPurchaseHistoryRecordList() {
            return this.purchaseHistoryRecordList;
        }

        public final List<AMPurchase> getPurchaseList() {
            return this.purchaseList;
        }

        public final Integer getResponseCode() {
            return this.responseCode;
        }

        /* JADX INFO: renamed from: isPurchaseHistory, reason: from getter */
        public final boolean getIsPurchaseHistory() {
            return this.isPurchaseHistory;
        }

        public final void setBillingResult(AMBillingResult aMBillingResult) {
            this.billingResult = aMBillingResult;
        }

        public final void setPurchaseHistory(boolean z10) {
            this.isPurchaseHistory = z10;
        }

        public final void setPurchaseHistoryRecordList(List<? extends C23068l> list) {
            this.purchaseHistoryRecordList = list;
        }

        public final void setPurchaseList(List<AMPurchase> list) {
            this.purchaseList = list;
        }

        public final void setResponseCode(Integer num) {
            this.responseCode = num;
        }
    }

    public final String getAccountId() {
        return this.accountId;
    }

    public final String getDeveloperPayload() {
        return this.developerPayload;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getOriginalJson() {
        return this.originalJson;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final Integer getPurchaseState() {
        return this.purchaseState;
    }

    public final Long getPurchaseTime() {
        return this.purchaseTime;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getSku() {
        return this.sku;
    }

    public final List<String> getSkuList() {
        return this.skuList;
    }

    /* JADX INFO: renamed from: isAcknowledged, reason: from getter */
    public final boolean getIsAcknowledged() {
        return this.isAcknowledged;
    }

    /* JADX INFO: renamed from: isAutoRenewing, reason: from getter */
    public final boolean getIsAutoRenewing() {
        return this.isAutoRenewing;
    }

    public final void setAccountId(String str) {
        this.accountId = str;
    }

    public final void setAcknowledged(boolean z10) {
        this.isAcknowledged = z10;
    }

    public final void setAutoRenewing(boolean z10) {
        this.isAutoRenewing = z10;
    }

    public final void setDeveloperPayload(String str) {
        this.developerPayload = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setOriginalJson(String str) {
        this.originalJson = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setProfileId(String str) {
        this.profileId = str;
    }

    public final void setPurchaseState(Integer num) {
        this.purchaseState = num;
    }

    public final void setPurchaseTime(Long l) {
        this.purchaseTime = l;
    }

    public final void setPurchaseToken(String str) {
        this.purchaseToken = str;
    }

    public final void setSignature(String str) {
        this.signature = str;
    }

    public final void setSku(String str) {
        this.sku = str;
    }

    public final void setSkuList(List<String> list) {
        this.skuList = list;
    }
}
