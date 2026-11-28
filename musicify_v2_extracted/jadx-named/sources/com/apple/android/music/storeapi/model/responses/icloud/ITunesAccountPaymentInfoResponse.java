package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010B\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0092\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\f\u0010\u001bR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u000e\u0010\u001b¨\u00061"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "creditCardId", "", "creditCardLastFourDigits", "billingType", "verificationType", "creditCardImageUrl", "cardFooter", "cardDetails", "smsSessionID", "liteSMSSessionID", "isCVVRequired", "", "isSubscriber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCreditCardId", "()Ljava/lang/String;", "getCreditCardLastFourDigits", "getBillingType", "getVerificationType", "getCreditCardImageUrl", "getCardFooter", "getCardDetails", "getSmsSessionID", "getLiteSMSSessionID", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "equals", "other", "", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ITunesAccountPaymentInfoResponse extends ICloudBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("billingType")
    private final String billingType;

    @SerializedName("card-details")
    private final String cardDetails;

    @SerializedName("card-footer")
    private final String cardFooter;

    @SerializedName("creditCardId")
    private final String creditCardId;
    private final String creditCardImageUrl;

    @SerializedName("creditCardLastFourDigits")
    private final String creditCardLastFourDigits;

    @SerializedName("isCVVRequired")
    private final Boolean isCVVRequired;

    @SerializedName("isSubscriber")
    private final Boolean isSubscriber;

    @SerializedName("liteSMSSessionID")
    private final String liteSMSSessionID;

    @SerializedName("smsSessionID")
    private final String smsSessionID;

    @SerializedName("verificationType")
    private final String verificationType;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "toITunesAccountPaymentInfoResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final ITunesAccountPaymentInfoResponse toITunesAccountPaymentInfoResponse(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            B b10 = c23313f.f77956b;
            b10.bodyAsString();
            ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse = (ITunesAccountPaymentInfoResponse) new Gson().fromJson(b10.bodyAsString(), ITunesAccountPaymentInfoResponse.class);
            if (iTunesAccountPaymentInfoResponse == null) {
                return null;
            }
            return iTunesAccountPaymentInfoResponse;
        }

        private Companion() {
        }
    }

    public ITunesAccountPaymentInfoResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ ITunesAccountPaymentInfoResponse copy$default(ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iTunesAccountPaymentInfoResponse.creditCardId;
        }
        if ((i10 & 2) != 0) {
            str2 = iTunesAccountPaymentInfoResponse.creditCardLastFourDigits;
        }
        if ((i10 & 4) != 0) {
            str3 = iTunesAccountPaymentInfoResponse.billingType;
        }
        if ((i10 & 8) != 0) {
            str4 = iTunesAccountPaymentInfoResponse.verificationType;
        }
        if ((i10 & 16) != 0) {
            str5 = iTunesAccountPaymentInfoResponse.creditCardImageUrl;
        }
        if ((i10 & 32) != 0) {
            str6 = iTunesAccountPaymentInfoResponse.cardFooter;
        }
        if ((i10 & 64) != 0) {
            str7 = iTunesAccountPaymentInfoResponse.cardDetails;
        }
        if ((i10 & 128) != 0) {
            str8 = iTunesAccountPaymentInfoResponse.smsSessionID;
        }
        if ((i10 & 256) != 0) {
            str9 = iTunesAccountPaymentInfoResponse.liteSMSSessionID;
        }
        if ((i10 & 512) != 0) {
            bool = iTunesAccountPaymentInfoResponse.isCVVRequired;
        }
        if ((i10 & 1024) != 0) {
            bool2 = iTunesAccountPaymentInfoResponse.isSubscriber;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return iTunesAccountPaymentInfoResponse.copy(str, str2, str15, str4, str14, str12, str13, str10, str11, bool3, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCreditCardId() {
        return this.creditCardId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsCVVRequired() {
        return this.isCVVRequired;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsSubscriber() {
        return this.isSubscriber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreditCardLastFourDigits() {
        return this.creditCardLastFourDigits;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBillingType() {
        return this.billingType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVerificationType() {
        return this.verificationType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCreditCardImageUrl() {
        return this.creditCardImageUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCardFooter() {
        return this.cardFooter;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCardDetails() {
        return this.cardDetails;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSmsSessionID() {
        return this.smsSessionID;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLiteSMSSessionID() {
        return this.liteSMSSessionID;
    }

    public final ITunesAccountPaymentInfoResponse copy(String creditCardId, String creditCardLastFourDigits, String billingType, String verificationType, String creditCardImageUrl, String cardFooter, String cardDetails, String smsSessionID, String liteSMSSessionID, Boolean isCVVRequired, Boolean isSubscriber) {
        return new ITunesAccountPaymentInfoResponse(creditCardId, creditCardLastFourDigits, billingType, verificationType, creditCardImageUrl, cardFooter, cardDetails, smsSessionID, liteSMSSessionID, isCVVRequired, isSubscriber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ITunesAccountPaymentInfoResponse)) {
            return false;
        }
        ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse = (ITunesAccountPaymentInfoResponse) other;
        return C19981l.m26521c(this.creditCardId, iTunesAccountPaymentInfoResponse.creditCardId) && C19981l.m26521c(this.creditCardLastFourDigits, iTunesAccountPaymentInfoResponse.creditCardLastFourDigits) && C19981l.m26521c(this.billingType, iTunesAccountPaymentInfoResponse.billingType) && C19981l.m26521c(this.verificationType, iTunesAccountPaymentInfoResponse.verificationType) && C19981l.m26521c(this.creditCardImageUrl, iTunesAccountPaymentInfoResponse.creditCardImageUrl) && C19981l.m26521c(this.cardFooter, iTunesAccountPaymentInfoResponse.cardFooter) && C19981l.m26521c(this.cardDetails, iTunesAccountPaymentInfoResponse.cardDetails) && C19981l.m26521c(this.smsSessionID, iTunesAccountPaymentInfoResponse.smsSessionID) && C19981l.m26521c(this.liteSMSSessionID, iTunesAccountPaymentInfoResponse.liteSMSSessionID) && C19981l.m26521c(this.isCVVRequired, iTunesAccountPaymentInfoResponse.isCVVRequired) && C19981l.m26521c(this.isSubscriber, iTunesAccountPaymentInfoResponse.isSubscriber);
    }

    public final String getBillingType() {
        return this.billingType;
    }

    public final String getCardDetails() {
        return this.cardDetails;
    }

    public final String getCardFooter() {
        return this.cardFooter;
    }

    public final String getCreditCardId() {
        return this.creditCardId;
    }

    public final String getCreditCardImageUrl() {
        return this.creditCardImageUrl;
    }

    public final String getCreditCardLastFourDigits() {
        return this.creditCardLastFourDigits;
    }

    public final String getLiteSMSSessionID() {
        return this.liteSMSSessionID;
    }

    public final String getSmsSessionID() {
        return this.smsSessionID;
    }

    public final String getVerificationType() {
        return this.verificationType;
    }

    public int hashCode() {
        String str = this.creditCardId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.creditCardLastFourDigits;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.billingType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.verificationType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.creditCardImageUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cardFooter;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.cardDetails;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.smsSessionID;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.liteSMSSessionID;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.isCVVRequired;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isSubscriber;
        return iHashCode10 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isCVVRequired() {
        return this.isCVVRequired;
    }

    public final Boolean isSubscriber() {
        return this.isSubscriber;
    }

    public String toString() {
        String str = this.creditCardId;
        String str2 = this.creditCardLastFourDigits;
        String str3 = this.billingType;
        String str4 = this.verificationType;
        String str5 = this.creditCardImageUrl;
        String str6 = this.cardFooter;
        String str7 = this.cardDetails;
        String str8 = this.smsSessionID;
        String str9 = this.liteSMSSessionID;
        Boolean bool = this.isCVVRequired;
        Boolean bool2 = this.isSubscriber;
        StringBuilder sbM226b = C0087m.m226b("ITunesAccountPaymentInfoResponse(creditCardId=", str, ", creditCardLastFourDigits=", str2, ", billingType=");
        C1505A.m2596c(sbM226b, str3, ", verificationType=", str4, ", creditCardImageUrl=");
        C1505A.m2596c(sbM226b, str5, ", cardFooter=", str6, ", cardDetails=");
        C1505A.m2596c(sbM226b, str7, ", smsSessionID=", str8, ", liteSMSSessionID=");
        sbM226b.append(str9);
        sbM226b.append(", isCVVRequired=");
        sbM226b.append(bool);
        sbM226b.append(", isSubscriber=");
        sbM226b.append(bool2);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ ITunesAccountPaymentInfoResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, Boolean bool2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & 512) != 0 ? null : bool, (i10 & 1024) != 0 ? null : bool2);
    }

    public ITunesAccountPaymentInfoResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, Boolean bool2) {
        this.creditCardId = str;
        this.creditCardLastFourDigits = str2;
        this.billingType = str3;
        this.verificationType = str4;
        this.creditCardImageUrl = str5;
        this.cardFooter = str6;
        this.cardDetails = str7;
        this.smsSessionID = str8;
        this.liteSMSSessionID = str9;
        this.isCVVRequired = bool;
        this.isSubscriber = bool2;
    }
}
