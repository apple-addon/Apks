package com.apple.android.music.storeapi.model.responses.carrier;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p134G4.C1505A;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p170I.C2084W;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\\\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000f¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;", "", "isBundlePartner", "", "fuseCarrierBundleStatus", "", "carrierDisplayName", "", "carrierCodeName", "fuseCarrierOfferMonths", "carrierStatus", "Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;)V", "()Z", "getFuseCarrierBundleStatus", "()I", "getCarrierDisplayName", "()Ljava/lang/String;", "getCarrierCodeName", "getFuseCarrierOfferMonths", "getCarrierStatus", "()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "isSuccess", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;", "equals", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class CarrierCheckResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("carrierCodeName")
    private final String carrierCodeName;

    @SerializedName("carrierDisplayName")
    private final String carrierDisplayName;

    @SerializedName("carrierStatus")
    private final CarrierStatus carrierStatus;

    @SerializedName("fuseCarrierBundleStatus")
    private final int fuseCarrierBundleStatus;

    @SerializedName("fuseCarrierOfferMonths")
    private final int fuseCarrierOfferMonths;

    @SerializedName("isBundlePartner")
    private final boolean isBundlePartner;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Integer status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;", "toCarrierCheckResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final CarrierCheckResponse toCarrierCheckResponse(C23313f<? extends Response> c23313f) {
            return (CarrierCheckResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), CarrierCheckResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public CarrierCheckResponse() {
        this(false, 0, null, null, 0, null, null, 127, null);
    }

    public static /* synthetic */ CarrierCheckResponse copy$default(CarrierCheckResponse carrierCheckResponse, boolean z10, int i10, String str, String str2, int i11, CarrierStatus carrierStatus, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = carrierCheckResponse.isBundlePartner;
        }
        if ((i12 & 2) != 0) {
            i10 = carrierCheckResponse.fuseCarrierBundleStatus;
        }
        if ((i12 & 4) != 0) {
            str = carrierCheckResponse.carrierDisplayName;
        }
        if ((i12 & 8) != 0) {
            str2 = carrierCheckResponse.carrierCodeName;
        }
        if ((i12 & 16) != 0) {
            i11 = carrierCheckResponse.fuseCarrierOfferMonths;
        }
        if ((i12 & 32) != 0) {
            carrierStatus = carrierCheckResponse.carrierStatus;
        }
        if ((i12 & 64) != 0) {
            num = carrierCheckResponse.status;
        }
        CarrierStatus carrierStatus2 = carrierStatus;
        Integer num2 = num;
        int i13 = i11;
        String str3 = str;
        return carrierCheckResponse.copy(z10, i10, str3, str2, i13, carrierStatus2, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsBundlePartner() {
        return this.isBundlePartner;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFuseCarrierBundleStatus() {
        return this.fuseCarrierBundleStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCarrierDisplayName() {
        return this.carrierDisplayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCarrierCodeName() {
        return this.carrierCodeName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFuseCarrierOfferMonths() {
        return this.fuseCarrierOfferMonths;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CarrierStatus getCarrierStatus() {
        return this.carrierStatus;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    public final CarrierCheckResponse copy(boolean isBundlePartner, int fuseCarrierBundleStatus, String carrierDisplayName, String carrierCodeName, int fuseCarrierOfferMonths, CarrierStatus carrierStatus, Integer status) {
        return new CarrierCheckResponse(isBundlePartner, fuseCarrierBundleStatus, carrierDisplayName, carrierCodeName, fuseCarrierOfferMonths, carrierStatus, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarrierCheckResponse)) {
            return false;
        }
        CarrierCheckResponse carrierCheckResponse = (CarrierCheckResponse) other;
        return this.isBundlePartner == carrierCheckResponse.isBundlePartner && this.fuseCarrierBundleStatus == carrierCheckResponse.fuseCarrierBundleStatus && C19981l.m26521c(this.carrierDisplayName, carrierCheckResponse.carrierDisplayName) && C19981l.m26521c(this.carrierCodeName, carrierCheckResponse.carrierCodeName) && this.fuseCarrierOfferMonths == carrierCheckResponse.fuseCarrierOfferMonths && this.carrierStatus == carrierCheckResponse.carrierStatus && C19981l.m26521c(this.status, carrierCheckResponse.status);
    }

    public final String getCarrierCodeName() {
        return this.carrierCodeName;
    }

    public final String getCarrierDisplayName() {
        return this.carrierDisplayName;
    }

    public final CarrierStatus getCarrierStatus() {
        return this.carrierStatus;
    }

    public final int getFuseCarrierBundleStatus() {
        return this.fuseCarrierBundleStatus;
    }

    public final int getFuseCarrierOfferMonths() {
        return this.fuseCarrierOfferMonths;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iM3470a = C2084W.m3470a(this.fuseCarrierBundleStatus, Boolean.hashCode(this.isBundlePartner) * 31, 31);
        String str = this.carrierDisplayName;
        int iHashCode = (iM3470a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.carrierCodeName;
        int iM3470a2 = C2084W.m3470a(this.fuseCarrierOfferMonths, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        CarrierStatus carrierStatus = this.carrierStatus;
        int iHashCode2 = (iM3470a2 + (carrierStatus == null ? 0 : carrierStatus.hashCode())) * 31;
        Integer num = this.status;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final boolean isBundlePartner() {
        return this.isBundlePartner;
    }

    public final boolean isSuccess() {
        Integer num = this.status;
        return num != null && num.intValue() == 0;
    }

    public String toString() {
        boolean z10 = this.isBundlePartner;
        int i10 = this.fuseCarrierBundleStatus;
        String str = this.carrierDisplayName;
        String str2 = this.carrierCodeName;
        int i11 = this.fuseCarrierOfferMonths;
        CarrierStatus carrierStatus = this.carrierStatus;
        Integer num = this.status;
        StringBuilder sb2 = new StringBuilder("CarrierCheckResponse(isBundlePartner=");
        sb2.append(z10);
        sb2.append(", fuseCarrierBundleStatus=");
        sb2.append(i10);
        sb2.append(", carrierDisplayName=");
        C1505A.m2596c(sb2, str, ", carrierCodeName=", str2, ", fuseCarrierOfferMonths=");
        sb2.append(i11);
        sb2.append(", carrierStatus=");
        sb2.append(carrierStatus);
        sb2.append(", status=");
        sb2.append(num);
        sb2.append(")");
        return sb2.toString();
    }

    public CarrierCheckResponse(boolean z10, int i10, String str, String str2, int i11, CarrierStatus carrierStatus, Integer num) {
        this.isBundlePartner = z10;
        this.fuseCarrierBundleStatus = i10;
        this.carrierDisplayName = str;
        this.carrierCodeName = str2;
        this.fuseCarrierOfferMonths = i11;
        this.carrierStatus = carrierStatus;
        this.status = num;
    }

    public /* synthetic */ CarrierCheckResponse(boolean z10, int i10, String str, String str2, int i11, CarrierStatus carrierStatus, Integer num, int i12, C19976g c19976g) {
        this((i12 & 1) != 0 ? false : z10, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? 0 : i11, (i12 & 32) != 0 ? CarrierStatus.LAUNCHED : carrierStatus, (i12 & 64) != 0 ? null : num);
    }
}
