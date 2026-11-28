package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019¨\u0006&"}, d2 = {"Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "", "<init>", "()V", "Lcom/android/billingclient/api/d;", "billingResult", "Lcom/android/billingclient/api/d;", "getBillingResult", "()Lcom/android/billingclient/api/d;", "setBillingResult", "(Lcom/android/billingclient/api/d;)V", "", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "skuList", "Ljava/util/List;", "getSkuList", "()Ljava/util/List;", "setSkuList", "(Ljava/util/List;)V", "", "defaultSkuId", "Ljava/lang/String;", "getDefaultSkuId", "()Ljava/lang/String;", "setDefaultSkuId", "(Ljava/lang/String;)V", "studentVerificationUrl", "getStudentVerificationUrl", "setStudentVerificationUrl", "", "isVerifiedStudent", "Z", "()Z", "setVerifiedStudent", "(Z)V", "currentSkuId", "getCurrentSkuId", "setCurrentSkuId", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FuseSkuDetailsResponse {
    private com.android.billingclient.api.d billingResult;
    private java.lang.String currentSkuId;
    private java.lang.String defaultSkuId;
    private boolean isVerifiedStudent;
    private java.util.List<? extends com.apple.android.music.commerce.model.FuseSkuDetails> skuList;
    private java.lang.String studentVerificationUrl;

    public FuseSkuDetailsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.android.billingclient.api.d getBillingResult() {
            r0 = this;
            com.android.billingclient.api.d r0 = r0.billingResult
            return r0
    }

    public final java.lang.String getCurrentSkuId() {
            r0 = this;
            java.lang.String r0 = r0.currentSkuId
            return r0
    }

    public final java.lang.String getDefaultSkuId() {
            r0 = this;
            java.lang.String r0 = r0.defaultSkuId
            return r0
    }

    public final java.util.List<com.apple.android.music.commerce.model.FuseSkuDetails> getSkuList() {
            r0 = this;
            java.util.List<? extends com.apple.android.music.commerce.model.FuseSkuDetails> r0 = r0.skuList
            return r0
    }

    public final java.lang.String getStudentVerificationUrl() {
            r0 = this;
            java.lang.String r0 = r0.studentVerificationUrl
            return r0
    }

    public final boolean isVerifiedStudent() {
            r0 = this;
            boolean r0 = r0.isVerifiedStudent
            return r0
    }

    public final void setBillingResult(com.android.billingclient.api.d r1) {
            r0 = this;
            r0.billingResult = r1
            return
    }

    public final void setCurrentSkuId(java.lang.String r1) {
            r0 = this;
            r0.currentSkuId = r1
            return
    }

    public final void setDefaultSkuId(java.lang.String r1) {
            r0 = this;
            r0.defaultSkuId = r1
            return
    }

    public final void setSkuList(java.util.List<? extends com.apple.android.music.commerce.model.FuseSkuDetails> r1) {
            r0 = this;
            r0.skuList = r1
            return
    }

    public final void setStudentVerificationUrl(java.lang.String r1) {
            r0 = this;
            r0.studentVerificationUrl = r1
            return
    }

    public final void setVerifiedStudent(boolean r1) {
            r0 = this;
            r0.isVerifiedStudent = r1
            return
    }
}
