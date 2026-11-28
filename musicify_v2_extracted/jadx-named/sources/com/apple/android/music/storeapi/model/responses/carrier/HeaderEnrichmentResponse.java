package com.apple.android.music.storeapi.model.responses.carrier;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p134G4.C1505A;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p170I.C2084W;
import p195J3.C2446B;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b&\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010B\u0083\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0085\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010,\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u000bHÖ\u0001J\t\u0010/\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0016\u0010\u000f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u00061"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;", "", "fuseCarrierBundleStatus", "Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;", "isAcceptedFuseTnC", "", "fuseHeaderEnrichmentUrl", "", "fuseHeaderEnrichmentMessage", "fuseHeaderEnrichmentSessionId", "waitTime", "", "isFamily", "msisdn", "fuseCarrierSubscribeUrl", "errorCode", "errorMessageKey", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getFuseCarrierBundleStatus", "()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;", "()Z", "getFuseHeaderEnrichmentUrl", "()Ljava/lang/String;", "getFuseHeaderEnrichmentMessage", "getFuseHeaderEnrichmentSessionId", "getWaitTime", "()I", "getMsisdn", "getFuseCarrierSubscribeUrl", "getErrorCode", "getErrorMessageKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class HeaderEnrichmentResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("errorCode")
    private final int errorCode;

    @SerializedName("errorMessageKey")
    private final String errorMessageKey;

    @SerializedName("fuseCarrierBundleStatus")
    private final CarrierBundleStatus fuseCarrierBundleStatus;

    @SerializedName("fuseCarrierSubscribeUrl")
    private final String fuseCarrierSubscribeUrl;

    @SerializedName("fuseHeaderEnrichmentMessage")
    private final String fuseHeaderEnrichmentMessage;

    @SerializedName("fuseHeaderEnrichmentSessionId")
    private final String fuseHeaderEnrichmentSessionId;

    @SerializedName("fuseHeaderEnrichmentUrl")
    private final String fuseHeaderEnrichmentUrl;

    @SerializedName("isAcceptedFuseTnC")
    private final boolean isAcceptedFuseTnC;

    @SerializedName("isFamily")
    private final boolean isFamily;

    @SerializedName("msisdn")
    private final String msisdn;

    @SerializedName("waitTime")
    private final int waitTime;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;", "toHeaderEnrichmentResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final HeaderEnrichmentResponse toHeaderEnrichmentResponse(C23313f<? extends Response> c23313f) {
            return (HeaderEnrichmentResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), HeaderEnrichmentResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public HeaderEnrichmentResponse() {
        this(null, false, null, null, null, 0, false, null, null, 0, null, 2047, null);
    }

    public static /* synthetic */ HeaderEnrichmentResponse copy$default(HeaderEnrichmentResponse headerEnrichmentResponse, CarrierBundleStatus carrierBundleStatus, boolean z10, String str, String str2, String str3, int i10, boolean z11, String str4, String str5, int i11, String str6, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            carrierBundleStatus = headerEnrichmentResponse.fuseCarrierBundleStatus;
        }
        if ((i12 & 2) != 0) {
            z10 = headerEnrichmentResponse.isAcceptedFuseTnC;
        }
        if ((i12 & 4) != 0) {
            str = headerEnrichmentResponse.fuseHeaderEnrichmentUrl;
        }
        if ((i12 & 8) != 0) {
            str2 = headerEnrichmentResponse.fuseHeaderEnrichmentMessage;
        }
        if ((i12 & 16) != 0) {
            str3 = headerEnrichmentResponse.fuseHeaderEnrichmentSessionId;
        }
        if ((i12 & 32) != 0) {
            i10 = headerEnrichmentResponse.waitTime;
        }
        if ((i12 & 64) != 0) {
            z11 = headerEnrichmentResponse.isFamily;
        }
        if ((i12 & 128) != 0) {
            str4 = headerEnrichmentResponse.msisdn;
        }
        if ((i12 & 256) != 0) {
            str5 = headerEnrichmentResponse.fuseCarrierSubscribeUrl;
        }
        if ((i12 & 512) != 0) {
            i11 = headerEnrichmentResponse.errorCode;
        }
        if ((i12 & 1024) != 0) {
            str6 = headerEnrichmentResponse.errorMessageKey;
        }
        int i13 = i11;
        String str7 = str6;
        String str8 = str4;
        String str9 = str5;
        int i14 = i10;
        boolean z12 = z11;
        String str10 = str3;
        String str11 = str;
        return headerEnrichmentResponse.copy(carrierBundleStatus, z10, str11, str2, str10, i14, z12, str8, str9, i13, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CarrierBundleStatus getFuseCarrierBundleStatus() {
        return this.fuseCarrierBundleStatus;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getErrorMessageKey() {
        return this.errorMessageKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAcceptedFuseTnC() {
        return this.isAcceptedFuseTnC;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFuseHeaderEnrichmentUrl() {
        return this.fuseHeaderEnrichmentUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFuseHeaderEnrichmentMessage() {
        return this.fuseHeaderEnrichmentMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFuseHeaderEnrichmentSessionId() {
        return this.fuseHeaderEnrichmentSessionId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getWaitTime() {
        return this.waitTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsFamily() {
        return this.isFamily;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMsisdn() {
        return this.msisdn;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFuseCarrierSubscribeUrl() {
        return this.fuseCarrierSubscribeUrl;
    }

    public final HeaderEnrichmentResponse copy(CarrierBundleStatus fuseCarrierBundleStatus, boolean isAcceptedFuseTnC, String fuseHeaderEnrichmentUrl, String fuseHeaderEnrichmentMessage, String fuseHeaderEnrichmentSessionId, int waitTime, boolean isFamily, String msisdn, String fuseCarrierSubscribeUrl, int errorCode, String errorMessageKey) {
        return new HeaderEnrichmentResponse(fuseCarrierBundleStatus, isAcceptedFuseTnC, fuseHeaderEnrichmentUrl, fuseHeaderEnrichmentMessage, fuseHeaderEnrichmentSessionId, waitTime, isFamily, msisdn, fuseCarrierSubscribeUrl, errorCode, errorMessageKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderEnrichmentResponse)) {
            return false;
        }
        HeaderEnrichmentResponse headerEnrichmentResponse = (HeaderEnrichmentResponse) other;
        return this.fuseCarrierBundleStatus == headerEnrichmentResponse.fuseCarrierBundleStatus && this.isAcceptedFuseTnC == headerEnrichmentResponse.isAcceptedFuseTnC && C19981l.m26521c(this.fuseHeaderEnrichmentUrl, headerEnrichmentResponse.fuseHeaderEnrichmentUrl) && C19981l.m26521c(this.fuseHeaderEnrichmentMessage, headerEnrichmentResponse.fuseHeaderEnrichmentMessage) && C19981l.m26521c(this.fuseHeaderEnrichmentSessionId, headerEnrichmentResponse.fuseHeaderEnrichmentSessionId) && this.waitTime == headerEnrichmentResponse.waitTime && this.isFamily == headerEnrichmentResponse.isFamily && C19981l.m26521c(this.msisdn, headerEnrichmentResponse.msisdn) && C19981l.m26521c(this.fuseCarrierSubscribeUrl, headerEnrichmentResponse.fuseCarrierSubscribeUrl) && this.errorCode == headerEnrichmentResponse.errorCode && C19981l.m26521c(this.errorMessageKey, headerEnrichmentResponse.errorMessageKey);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessageKey() {
        return this.errorMessageKey;
    }

    public final CarrierBundleStatus getFuseCarrierBundleStatus() {
        return this.fuseCarrierBundleStatus;
    }

    public final String getFuseCarrierSubscribeUrl() {
        return this.fuseCarrierSubscribeUrl;
    }

    public final String getFuseHeaderEnrichmentMessage() {
        return this.fuseHeaderEnrichmentMessage;
    }

    public final String getFuseHeaderEnrichmentSessionId() {
        return this.fuseHeaderEnrichmentSessionId;
    }

    public final String getFuseHeaderEnrichmentUrl() {
        return this.fuseHeaderEnrichmentUrl;
    }

    public final String getMsisdn() {
        return this.msisdn;
    }

    public final int getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        CarrierBundleStatus carrierBundleStatus = this.fuseCarrierBundleStatus;
        int iM2296b = C1364j.m2296b((carrierBundleStatus == null ? 0 : carrierBundleStatus.hashCode()) * 31, 31, this.isAcceptedFuseTnC);
        String str = this.fuseHeaderEnrichmentUrl;
        int iHashCode = (iM2296b + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fuseHeaderEnrichmentMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fuseHeaderEnrichmentSessionId;
        int iM2296b2 = C1364j.m2296b(C2084W.m3470a(this.waitTime, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.isFamily);
        String str4 = this.msisdn;
        int iHashCode3 = (iM2296b2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fuseCarrierSubscribeUrl;
        int iM3470a = C2084W.m3470a(this.errorCode, (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.errorMessageKey;
        return iM3470a + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isAcceptedFuseTnC() {
        return this.isAcceptedFuseTnC;
    }

    public final boolean isFamily() {
        return this.isFamily;
    }

    public String toString() {
        CarrierBundleStatus carrierBundleStatus = this.fuseCarrierBundleStatus;
        boolean z10 = this.isAcceptedFuseTnC;
        String str = this.fuseHeaderEnrichmentUrl;
        String str2 = this.fuseHeaderEnrichmentMessage;
        String str3 = this.fuseHeaderEnrichmentSessionId;
        int i10 = this.waitTime;
        boolean z11 = this.isFamily;
        String str4 = this.msisdn;
        String str5 = this.fuseCarrierSubscribeUrl;
        int i11 = this.errorCode;
        String str6 = this.errorMessageKey;
        StringBuilder sb2 = new StringBuilder("HeaderEnrichmentResponse(fuseCarrierBundleStatus=");
        sb2.append(carrierBundleStatus);
        sb2.append(", isAcceptedFuseTnC=");
        sb2.append(z10);
        sb2.append(", fuseHeaderEnrichmentUrl=");
        C1505A.m2596c(sb2, str, ", fuseHeaderEnrichmentMessage=", str2, ", fuseHeaderEnrichmentSessionId=");
        C2446B.m3850e(sb2, str3, ", waitTime=", i10, ", isFamily=");
        sb2.append(z11);
        sb2.append(", msisdn=");
        sb2.append(str4);
        sb2.append(", fuseCarrierSubscribeUrl=");
        C2446B.m3850e(sb2, str5, ", errorCode=", i11, ", errorMessageKey=");
        return C2446B.m3847a(sb2, str6, ")");
    }

    public HeaderEnrichmentResponse(CarrierBundleStatus carrierBundleStatus, boolean z10, String str, String str2, String str3, int i10, boolean z11, String str4, String str5, int i11, String str6) {
        this.fuseCarrierBundleStatus = carrierBundleStatus;
        this.isAcceptedFuseTnC = z10;
        this.fuseHeaderEnrichmentUrl = str;
        this.fuseHeaderEnrichmentMessage = str2;
        this.fuseHeaderEnrichmentSessionId = str3;
        this.waitTime = i10;
        this.isFamily = z11;
        this.msisdn = str4;
        this.fuseCarrierSubscribeUrl = str5;
        this.errorCode = i11;
        this.errorMessageKey = str6;
    }

    public /* synthetic */ HeaderEnrichmentResponse(CarrierBundleStatus carrierBundleStatus, boolean z10, String str, String str2, String str3, int i10, boolean z11, String str4, String str5, int i11, String str6, int i12, C19976g c19976g) {
        this((i12 & 1) != 0 ? null : carrierBundleStatus, (i12 & 2) != 0 ? false : z10, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : str3, (i12 & 32) != 0 ? 0 : i10, (i12 & 64) != 0 ? false : z11, (i12 & 128) != 0 ? null : str4, (i12 & 256) != 0 ? null : str5, (i12 & 512) != 0 ? 0 : i11, (i12 & 1024) != 0 ? null : str6);
    }
}
