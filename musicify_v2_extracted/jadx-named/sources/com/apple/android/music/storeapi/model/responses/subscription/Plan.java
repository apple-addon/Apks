package com.apple.android.music.storeapi.model.responses.subscription;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p118F9.C1362h;
import p118F9.C1364j;
import p134G4.C1505A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0093\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00063"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;", "", "period", "", PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, "salableAdamId", "agreedToPrice", "paidPrice", "trialOfferPeriod", "trialPeriod", "isDiscounted", "", "inGracePeriod", "expirationDate", "expirationTimestamp", "", "expirationDateFormattedInShortMonthDayYear", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;JLjava/lang/String;)V", "getPeriod", "()Ljava/lang/String;", "getDisplayName", "getSalableAdamId", "getAgreedToPrice", "getPaidPrice", "getTrialOfferPeriod", "getTrialPeriod", "()Z", "getInGracePeriod", "getExpirationDate", "getExpirationTimestamp", "()J", "getExpirationDateFormattedInShortMonthDayYear", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class Plan {
    private final String agreedToPrice;
    private final String displayName;
    private final String expirationDate;
    private final String expirationDateFormattedInShortMonthDayYear;
    private final long expirationTimestamp;
    private final boolean inGracePeriod;
    private final boolean isDiscounted;
    private final String paidPrice;
    private final String period;
    private final String salableAdamId;
    private final String trialOfferPeriod;
    private final String trialPeriod;

    public Plan() {
        this(null, null, null, null, null, null, null, false, false, null, 0L, null, 4095, null);
    }

    public static /* synthetic */ Plan copy$default(Plan plan, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, String str8, long j10, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = plan.period;
        }
        return plan.copy(str, (i10 & 2) != 0 ? plan.displayName : str2, (i10 & 4) != 0 ? plan.salableAdamId : str3, (i10 & 8) != 0 ? plan.agreedToPrice : str4, (i10 & 16) != 0 ? plan.paidPrice : str5, (i10 & 32) != 0 ? plan.trialOfferPeriod : str6, (i10 & 64) != 0 ? plan.trialPeriod : str7, (i10 & 128) != 0 ? plan.isDiscounted : z10, (i10 & 256) != 0 ? plan.inGracePeriod : z11, (i10 & 512) != 0 ? plan.expirationDate : str8, (i10 & 1024) != 0 ? plan.expirationTimestamp : j10, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? plan.expirationDateFormattedInShortMonthDayYear : str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPeriod() {
        return this.period;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getExpirationTimestamp() {
        return this.expirationTimestamp;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getExpirationDateFormattedInShortMonthDayYear() {
        return this.expirationDateFormattedInShortMonthDayYear;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSalableAdamId() {
        return this.salableAdamId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAgreedToPrice() {
        return this.agreedToPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPaidPrice() {
        return this.paidPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTrialOfferPeriod() {
        return this.trialOfferPeriod;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTrialPeriod() {
        return this.trialPeriod;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsDiscounted() {
        return this.isDiscounted;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getInGracePeriod() {
        return this.inGracePeriod;
    }

    public final Plan copy(String period, String displayName, String salableAdamId, String agreedToPrice, String paidPrice, String trialOfferPeriod, String trialPeriod, boolean isDiscounted, boolean inGracePeriod, String expirationDate, long expirationTimestamp, String expirationDateFormattedInShortMonthDayYear) {
        return new Plan(period, displayName, salableAdamId, agreedToPrice, paidPrice, trialOfferPeriod, trialPeriod, isDiscounted, inGracePeriod, expirationDate, expirationTimestamp, expirationDateFormattedInShortMonthDayYear);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Plan)) {
            return false;
        }
        Plan plan = (Plan) other;
        return C19981l.m26521c(this.period, plan.period) && C19981l.m26521c(this.displayName, plan.displayName) && C19981l.m26521c(this.salableAdamId, plan.salableAdamId) && C19981l.m26521c(this.agreedToPrice, plan.agreedToPrice) && C19981l.m26521c(this.paidPrice, plan.paidPrice) && C19981l.m26521c(this.trialOfferPeriod, plan.trialOfferPeriod) && C19981l.m26521c(this.trialPeriod, plan.trialPeriod) && this.isDiscounted == plan.isDiscounted && this.inGracePeriod == plan.inGracePeriod && C19981l.m26521c(this.expirationDate, plan.expirationDate) && this.expirationTimestamp == plan.expirationTimestamp && C19981l.m26521c(this.expirationDateFormattedInShortMonthDayYear, plan.expirationDateFormattedInShortMonthDayYear);
    }

    public final String getAgreedToPrice() {
        return this.agreedToPrice;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final String getExpirationDateFormattedInShortMonthDayYear() {
        return this.expirationDateFormattedInShortMonthDayYear;
    }

    public final long getExpirationTimestamp() {
        return this.expirationTimestamp;
    }

    public final boolean getInGracePeriod() {
        return this.inGracePeriod;
    }

    public final String getPaidPrice() {
        return this.paidPrice;
    }

    public final String getPeriod() {
        return this.period;
    }

    public final String getSalableAdamId() {
        return this.salableAdamId;
    }

    public final String getTrialOfferPeriod() {
        return this.trialOfferPeriod;
    }

    public final String getTrialPeriod() {
        return this.trialPeriod;
    }

    public int hashCode() {
        String str = this.period;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.salableAdamId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.agreedToPrice;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.paidPrice;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.trialOfferPeriod;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.trialPeriod;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.isDiscounted), 31, this.inGracePeriod);
        String str8 = this.expirationDate;
        int iM2292b = C1362h.m2292b((iM2296b + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.expirationTimestamp);
        String str9 = this.expirationDateFormattedInShortMonthDayYear;
        return iM2292b + (str9 != null ? str9.hashCode() : 0);
    }

    public final boolean isDiscounted() {
        return this.isDiscounted;
    }

    public String toString() {
        String str = this.period;
        String str2 = this.displayName;
        String str3 = this.salableAdamId;
        String str4 = this.agreedToPrice;
        String str5 = this.paidPrice;
        String str6 = this.trialOfferPeriod;
        String str7 = this.trialPeriod;
        boolean z10 = this.isDiscounted;
        boolean z11 = this.inGracePeriod;
        String str8 = this.expirationDate;
        long j10 = this.expirationTimestamp;
        String str9 = this.expirationDateFormattedInShortMonthDayYear;
        StringBuilder sbM226b = C0087m.m226b("Plan(period=", str, ", displayName=", str2, ", salableAdamId=");
        C1505A.m2596c(sbM226b, str3, ", agreedToPrice=", str4, ", paidPrice=");
        C1505A.m2596c(sbM226b, str5, ", trialOfferPeriod=", str6, ", trialPeriod=");
        sbM226b.append(str7);
        sbM226b.append(", isDiscounted=");
        sbM226b.append(z10);
        sbM226b.append(", inGracePeriod=");
        sbM226b.append(z11);
        sbM226b.append(", expirationDate=");
        sbM226b.append(str8);
        sbM226b.append(", expirationTimestamp=");
        sbM226b.append(j10);
        sbM226b.append(", expirationDateFormattedInShortMonthDayYear=");
        sbM226b.append(str9);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public Plan(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, String str8, long j10, String str9) {
        this.period = str;
        this.displayName = str2;
        this.salableAdamId = str3;
        this.agreedToPrice = str4;
        this.paidPrice = str5;
        this.trialOfferPeriod = str6;
        this.trialPeriod = str7;
        this.isDiscounted = z10;
        this.inGracePeriod = z11;
        this.expirationDate = str8;
        this.expirationTimestamp = j10;
        this.expirationDateFormattedInShortMonthDayYear = str9;
    }

    public /* synthetic */ Plan(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, String str8, long j10, String str9, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? false : z10, (i10 & 256) == 0 ? z11 : false, (i10 & 512) != 0 ? null : str8, (i10 & 1024) != 0 ? 0L : j10, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : str9);
    }
}
