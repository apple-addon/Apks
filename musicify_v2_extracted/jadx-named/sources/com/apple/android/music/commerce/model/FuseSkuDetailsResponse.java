package com.apple.android.music.commerce.model;

import com.android.billingclient.api.C10476d;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "", "<init>", "()V", "Lcom/android/billingclient/api/d;", "billingResult", "Lcom/android/billingclient/api/d;", "getBillingResult", "()Lcom/android/billingclient/api/d;", "setBillingResult", "(Lcom/android/billingclient/api/d;)V", "", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "skuList", "Ljava/util/List;", "getSkuList", "()Ljava/util/List;", "setSkuList", "(Ljava/util/List;)V", "", "defaultSkuId", "Ljava/lang/String;", "getDefaultSkuId", "()Ljava/lang/String;", "setDefaultSkuId", "(Ljava/lang/String;)V", "studentVerificationUrl", "getStudentVerificationUrl", "setStudentVerificationUrl", "", "isVerifiedStudent", "Z", "()Z", "setVerifiedStudent", "(Z)V", "currentSkuId", "getCurrentSkuId", "setCurrentSkuId", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FuseSkuDetailsResponse {
    private C10476d billingResult;
    private String currentSkuId;
    private String defaultSkuId;
    private boolean isVerifiedStudent;
    private List<? extends FuseSkuDetails> skuList;
    private String studentVerificationUrl;

    public final C10476d getBillingResult() {
        return this.billingResult;
    }

    public final String getCurrentSkuId() {
        return this.currentSkuId;
    }

    public final String getDefaultSkuId() {
        return this.defaultSkuId;
    }

    public final List<FuseSkuDetails> getSkuList() {
        return this.skuList;
    }

    public final String getStudentVerificationUrl() {
        return this.studentVerificationUrl;
    }

    /* JADX INFO: renamed from: isVerifiedStudent, reason: from getter */
    public final boolean getIsVerifiedStudent() {
        return this.isVerifiedStudent;
    }

    public final void setBillingResult(C10476d c10476d) {
        this.billingResult = c10476d;
    }

    public final void setCurrentSkuId(String str) {
        this.currentSkuId = str;
    }

    public final void setDefaultSkuId(String str) {
        this.defaultSkuId = str;
    }

    public final void setSkuList(List<? extends FuseSkuDetails> list) {
        this.skuList = list;
    }

    public final void setStudentVerificationUrl(String str) {
        this.studentVerificationUrl = str;
    }

    public final void setVerifiedStudent(boolean z10) {
        this.isVerifiedStudent = z10;
    }
}
