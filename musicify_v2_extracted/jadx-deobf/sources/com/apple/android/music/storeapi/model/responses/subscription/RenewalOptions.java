package com.apple.android.music.storeapi.model.responses.subscription;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p134G4.C1505A;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010!\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\"\u001a\u00020\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J³\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00103\u001a\u00020\u00032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017¨\u00068"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;", "", "isSalableSelected", "", "buyParams", "", "period", "price", "trialPrice", "isFreeTrial", "trialOfferPeriod", "isDiscounted", PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, "trialPeriod", "adamId", "salableAdamId", "isStudent", "isSharable", "subscriptionType", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "()Z", "getBuyParams", "()Ljava/lang/String;", "getPeriod", "getPrice", "getTrialPrice", "getTrialOfferPeriod", "getDisplayName", "getTrialPeriod", "getAdamId", "getSalableAdamId", "getSubscriptionType", "getAdamIdValue", "getIsStudent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RenewalOptions {
    private final String adamId;
    private final String buyParams;
    private final String displayName;
    private final boolean isDiscounted;
    private final boolean isFreeTrial;
    private final boolean isSalableSelected;
    private final boolean isSharable;
    private final boolean isStudent;
    private final String period;
    private final String price;
    private final String salableAdamId;
    private final String subscriptionType;
    private final String trialOfferPeriod;
    private final String trialPeriod;
    private final String trialPrice;

    public RenewalOptions() {
        this(false, null, null, null, null, false, null, false, null, null, null, null, false, false, null, 32767, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSalableSelected() {
        return this.isSalableSelected;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTrialPeriod() {
        return this.trialPeriod;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAdamId() {
        return this.adamId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSalableAdamId() {
        return this.salableAdamId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsStudent() {
        return this.isStudent;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsSharable() {
        return this.isSharable;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSubscriptionType() {
        return this.subscriptionType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBuyParams() {
        return this.buyParams;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPeriod() {
        return this.period;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTrialPrice() {
        return this.trialPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsFreeTrial() {
        return this.isFreeTrial;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTrialOfferPeriod() {
        return this.trialOfferPeriod;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsDiscounted() {
        return this.isDiscounted;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final RenewalOptions copy(boolean isSalableSelected, String buyParams, String period, String price, String trialPrice, boolean isFreeTrial, String trialOfferPeriod, boolean isDiscounted, String displayName, String trialPeriod, String adamId, String salableAdamId, boolean isStudent, boolean isSharable, String subscriptionType) {
        return new RenewalOptions(isSalableSelected, buyParams, period, price, trialPrice, isFreeTrial, trialOfferPeriod, isDiscounted, displayName, trialPeriod, adamId, salableAdamId, isStudent, isSharable, subscriptionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenewalOptions)) {
            return false;
        }
        RenewalOptions renewalOptions = (RenewalOptions) other;
        return this.isSalableSelected == renewalOptions.isSalableSelected && C19981l.m26521c(this.buyParams, renewalOptions.buyParams) && C19981l.m26521c(this.period, renewalOptions.period) && C19981l.m26521c(this.price, renewalOptions.price) && C19981l.m26521c(this.trialPrice, renewalOptions.trialPrice) && this.isFreeTrial == renewalOptions.isFreeTrial && C19981l.m26521c(this.trialOfferPeriod, renewalOptions.trialOfferPeriod) && this.isDiscounted == renewalOptions.isDiscounted && C19981l.m26521c(this.displayName, renewalOptions.displayName) && C19981l.m26521c(this.trialPeriod, renewalOptions.trialPeriod) && C19981l.m26521c(this.adamId, renewalOptions.adamId) && C19981l.m26521c(this.salableAdamId, renewalOptions.salableAdamId) && this.isStudent == renewalOptions.isStudent && this.isSharable == renewalOptions.isSharable && C19981l.m26521c(this.subscriptionType, renewalOptions.subscriptionType);
    }

    public final String getAdamId() {
        return this.adamId;
    }

    public final String getAdamIdValue() {
        String str = this.salableAdamId;
        return str == null ? this.adamId : str;
    }

    public final String getBuyParams() {
        return this.buyParams;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final boolean getIsStudent() {
        return this.isStudent || "Student".equalsIgnoreCase(this.subscriptionType);
    }

    public final String getPeriod() {
        return this.period;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getSalableAdamId() {
        return this.salableAdamId;
    }

    public final String getSubscriptionType() {
        return this.subscriptionType;
    }

    public final String getTrialOfferPeriod() {
        return this.trialOfferPeriod;
    }

    public final String getTrialPeriod() {
        return this.trialPeriod;
    }

    public final String getTrialPrice() {
        return this.trialPrice;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSalableSelected) * 31;
        String str = this.buyParams;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.period;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.price;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.trialPrice;
        int iM2296b = C1364j.m2296b((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.isFreeTrial);
        String str5 = this.trialOfferPeriod;
        int iM2296b2 = C1364j.m2296b((iM2296b + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.isDiscounted);
        String str6 = this.displayName;
        int iHashCode5 = (iM2296b2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.trialPeriod;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.adamId;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.salableAdamId;
        int iM2296b3 = C1364j.m2296b(C1364j.m2296b((iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31, 31, this.isStudent), 31, this.isSharable);
        String str10 = this.subscriptionType;
        return iM2296b3 + (str10 != null ? str10.hashCode() : 0);
    }

    public final boolean isDiscounted() {
        return this.isDiscounted;
    }

    public final boolean isFreeTrial() {
        return this.isFreeTrial;
    }

    public final boolean isSalableSelected() {
        return this.isSalableSelected;
    }

    public final boolean isSharable() {
        return this.isSharable;
    }

    public final boolean isStudent() {
        return this.isStudent;
    }

    public String toString() {
        boolean z10 = this.isSalableSelected;
        String str = this.buyParams;
        String str2 = this.period;
        String str3 = this.price;
        String str4 = this.trialPrice;
        boolean z11 = this.isFreeTrial;
        String str5 = this.trialOfferPeriod;
        boolean z12 = this.isDiscounted;
        String str6 = this.displayName;
        String str7 = this.trialPeriod;
        String str8 = this.adamId;
        String str9 = this.salableAdamId;
        boolean z13 = this.isStudent;
        boolean z14 = this.isSharable;
        String str10 = this.subscriptionType;
        StringBuilder sb2 = new StringBuilder("RenewalOptions(isSalableSelected=");
        sb2.append(z10);
        sb2.append(", buyParams=");
        sb2.append(str);
        sb2.append(", period=");
        C1505A.m2596c(sb2, str2, ", price=", str3, ", trialPrice=");
        sb2.append(str4);
        sb2.append(", isFreeTrial=");
        sb2.append(z11);
        sb2.append(", trialOfferPeriod=");
        sb2.append(str5);
        sb2.append(", isDiscounted=");
        sb2.append(z12);
        sb2.append(", displayName=");
        C1505A.m2596c(sb2, str6, ", trialPeriod=", str7, ", adamId=");
        C1505A.m2596c(sb2, str8, ", salableAdamId=", str9, ", isStudent=");
        sb2.append(z13);
        sb2.append(", isSharable=");
        sb2.append(z14);
        sb2.append(", subscriptionType=");
        return C2446B.m3847a(sb2, str10, ")");
    }

    public RenewalOptions(boolean z10, String str, String str2, String str3, String str4, boolean z11, String str5, boolean z12, String str6, String str7, String str8, String str9, boolean z13, boolean z14, String str10) {
        this.isSalableSelected = z10;
        this.buyParams = str;
        this.period = str2;
        this.price = str3;
        this.trialPrice = str4;
        this.isFreeTrial = z11;
        this.trialOfferPeriod = str5;
        this.isDiscounted = z12;
        this.displayName = str6;
        this.trialPeriod = str7;
        this.adamId = str8;
        this.salableAdamId = str9;
        this.isStudent = z13;
        this.isSharable = z14;
        this.subscriptionType = str10;
    }

    public /* synthetic */ RenewalOptions(boolean z10, String str, String str2, String str3, String str4, boolean z11, String str5, boolean z12, String str6, String str7, String str8, String str9, boolean z13, boolean z14, String str10, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? false : z12, (i10 & 256) != 0 ? null : str6, (i10 & 512) != 0 ? null : str7, (i10 & 1024) != 0 ? null : str8, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : str9, (i10 & 4096) != 0 ? false : z13, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? false : z14, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : str10);
    }
}
