package com.apple.android.music.storeapi.model.responses.commerce;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.storeapi.model.responses.ErrorBase;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p134G4.C1505A;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p195J3.C2446B;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001,B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J]\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010'\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001e¨\u0006-"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;", "Lcom/apple/android/music/storeapi/model/responses/ErrorBase;", "redeemedCredit", "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;", "totalCredit", "Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;", "customizedThankYouPageURL", "", "postRedemptionRedirectURL", "thankYouAMCData", "Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;", EmojiClass.COLUMN_EMOJI_STATUS, "", "userPresentableErrorMessage", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;)V", "getRedeemedCredit", "()Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;", "getTotalCredit", "()Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;", "getCustomizedThankYouPageURL", "()Ljava/lang/String;", "getPostRedemptionRedirectURL", "getThankYouAMCData", "()Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;", "getStatus", "()Ljava/lang/Object;", "getUserPresentableErrorMessage", "isSuccess", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RedeemCodeResponse extends ErrorBase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("customizedThankYouPageURL")
    private final String customizedThankYouPageURL;

    @SerializedName("postRedemptionRedirectURL")
    private final String postRedemptionRedirectURL;

    @SerializedName("redeemedCredit")
    private final RedeemedCredit redeemedCredit;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    @SerializedName("thankYouAMCData")
    private final PlacardData thankYouAMCData;

    @SerializedName("totalCredit")
    private final TotalCredit totalCredit;

    @SerializedName("userPresentableErrorMessage")
    private final String userPresentableErrorMessage;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;", "toRedeemCodeResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final RedeemCodeResponse toRedeemCodeResponse(C23313f<? extends Response> c23313f) {
            return (RedeemCodeResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), RedeemCodeResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public RedeemCodeResponse() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ RedeemCodeResponse copy$default(RedeemCodeResponse redeemCodeResponse, RedeemedCredit redeemedCredit, TotalCredit totalCredit, String str, String str2, PlacardData placardData, Object obj, String str3, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            redeemedCredit = redeemCodeResponse.redeemedCredit;
        }
        if ((i10 & 2) != 0) {
            totalCredit = redeemCodeResponse.totalCredit;
        }
        if ((i10 & 4) != 0) {
            str = redeemCodeResponse.customizedThankYouPageURL;
        }
        if ((i10 & 8) != 0) {
            str2 = redeemCodeResponse.postRedemptionRedirectURL;
        }
        if ((i10 & 16) != 0) {
            placardData = redeemCodeResponse.thankYouAMCData;
        }
        if ((i10 & 32) != 0) {
            obj = redeemCodeResponse.status;
        }
        if ((i10 & 64) != 0) {
            str3 = redeemCodeResponse.userPresentableErrorMessage;
        }
        Object obj3 = obj;
        String str4 = str3;
        PlacardData placardData2 = placardData;
        String str5 = str;
        return redeemCodeResponse.copy(redeemedCredit, totalCredit, str5, str2, placardData2, obj3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RedeemedCredit getRedeemedCredit() {
        return this.redeemedCredit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TotalCredit getTotalCredit() {
        return this.totalCredit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCustomizedThankYouPageURL() {
        return this.customizedThankYouPageURL;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPostRedemptionRedirectURL() {
        return this.postRedemptionRedirectURL;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PlacardData getThankYouAMCData() {
        return this.thankYouAMCData;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUserPresentableErrorMessage() {
        return this.userPresentableErrorMessage;
    }

    public final RedeemCodeResponse copy(RedeemedCredit redeemedCredit, TotalCredit totalCredit, String customizedThankYouPageURL, String postRedemptionRedirectURL, PlacardData thankYouAMCData, Object status, String userPresentableErrorMessage) {
        return new RedeemCodeResponse(redeemedCredit, totalCredit, customizedThankYouPageURL, postRedemptionRedirectURL, thankYouAMCData, status, userPresentableErrorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemCodeResponse)) {
            return false;
        }
        RedeemCodeResponse redeemCodeResponse = (RedeemCodeResponse) other;
        return C19981l.m26521c(this.redeemedCredit, redeemCodeResponse.redeemedCredit) && C19981l.m26521c(this.totalCredit, redeemCodeResponse.totalCredit) && C19981l.m26521c(this.customizedThankYouPageURL, redeemCodeResponse.customizedThankYouPageURL) && C19981l.m26521c(this.postRedemptionRedirectURL, redeemCodeResponse.postRedemptionRedirectURL) && C19981l.m26521c(this.thankYouAMCData, redeemCodeResponse.thankYouAMCData) && C19981l.m26521c(this.status, redeemCodeResponse.status) && C19981l.m26521c(this.userPresentableErrorMessage, redeemCodeResponse.userPresentableErrorMessage);
    }

    public final String getCustomizedThankYouPageURL() {
        return this.customizedThankYouPageURL;
    }

    public final String getPostRedemptionRedirectURL() {
        return this.postRedemptionRedirectURL;
    }

    public final RedeemedCredit getRedeemedCredit() {
        return this.redeemedCredit;
    }

    public final Object getStatus() {
        return this.status;
    }

    public final PlacardData getThankYouAMCData() {
        return this.thankYouAMCData;
    }

    public final TotalCredit getTotalCredit() {
        return this.totalCredit;
    }

    public final String getUserPresentableErrorMessage() {
        return this.userPresentableErrorMessage;
    }

    public int hashCode() {
        RedeemedCredit redeemedCredit = this.redeemedCredit;
        int iHashCode = (redeemedCredit == null ? 0 : redeemedCredit.hashCode()) * 31;
        TotalCredit totalCredit = this.totalCredit;
        int iHashCode2 = (iHashCode + (totalCredit == null ? 0 : totalCredit.hashCode())) * 31;
        String str = this.customizedThankYouPageURL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.postRedemptionRedirectURL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PlacardData placardData = this.thankYouAMCData;
        int iHashCode5 = (iHashCode4 + (placardData == null ? 0 : placardData.hashCode())) * 31;
        Object obj = this.status;
        int iHashCode6 = (iHashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str3 = this.userPresentableErrorMessage;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return C19981l.m26521c(this.status, BaseResponse.SUCCESS);
    }

    public String toString() {
        RedeemedCredit redeemedCredit = this.redeemedCredit;
        TotalCredit totalCredit = this.totalCredit;
        String str = this.customizedThankYouPageURL;
        String str2 = this.postRedemptionRedirectURL;
        PlacardData placardData = this.thankYouAMCData;
        Object obj = this.status;
        String str3 = this.userPresentableErrorMessage;
        StringBuilder sb2 = new StringBuilder("RedeemCodeResponse(redeemedCredit=");
        sb2.append(redeemedCredit);
        sb2.append(", totalCredit=");
        sb2.append(totalCredit);
        sb2.append(", customizedThankYouPageURL=");
        C1505A.m2596c(sb2, str, ", postRedemptionRedirectURL=", str2, ", thankYouAMCData=");
        sb2.append(placardData);
        sb2.append(", status=");
        sb2.append(obj);
        sb2.append(", userPresentableErrorMessage=");
        return C2446B.m3847a(sb2, str3, ")");
    }

    public /* synthetic */ RedeemCodeResponse(RedeemedCredit redeemedCredit, TotalCredit totalCredit, String str, String str2, PlacardData placardData, Object obj, String str3, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : redeemedCredit, (i10 & 2) != 0 ? null : totalCredit, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : placardData, (i10 & 32) != 0 ? null : obj, (i10 & 64) != 0 ? null : str3);
    }

    public RedeemCodeResponse(RedeemedCredit redeemedCredit, TotalCredit totalCredit, String str, String str2, PlacardData placardData, Object obj, String str3) {
        this.redeemedCredit = redeemedCredit;
        this.totalCredit = totalCredit;
        this.customizedThankYouPageURL = str;
        this.postRedemptionRedirectURL = str2;
        this.thankYouAMCData = placardData;
        this.status = obj;
        this.userPresentableErrorMessage = str3;
    }
}
