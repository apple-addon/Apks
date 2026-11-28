package com.apple.android.music.storeapi.model.responses;

import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019JÚ\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u000fHÖ\u0001J\t\u0010?\u001a\u00020@HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b \u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b!\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\n\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u000b\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\f\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\r\u0010\u0019R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0010\u0010\u0019R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b%\u0010\u0019R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b&\u0010\u0019R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b'\u0010\u0019R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0014\u0010\u0019R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b(\u0010\u0019¨\u0006A"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/AccountFlags;", "", "personalization", "", "underThirteen", "identityLastVerified", "", "verifiedExpirationDate", "retailDemo", com.apple.android.music.storeapi.model.AccountFlags.FlagAutoPlay, "isDisabledAccount", "isRestrictedAccount", "isManagedAccount", "isInRestrictedRegion", "accountFlagsVersion", "", "isInBadCredit", "hasAgreedToTerms", "hasAgreedToAppClipTerms", "hasWatchHardwareOffer", "isInFamily", "hasSubscriptionFamilySharingEnabled", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getPersonalization", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUnderThirteen", "getIdentityLastVerified", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVerifiedExpirationDate", "getRetailDemo", "getAutoPlay", "getAccountFlagsVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHasAgreedToTerms", "getHasAgreedToAppClipTerms", "getHasWatchHardwareOffer", "getHasSubscriptionFamilySharingEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/AccountFlags;", "equals", "other", "hashCode", "toString", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AccountFlags {
    private final Integer accountFlagsVersion;
    private final Boolean autoPlay;
    private final Boolean hasAgreedToAppClipTerms;
    private final Boolean hasAgreedToTerms;
    private final Boolean hasSubscriptionFamilySharingEnabled;
    private final Boolean hasWatchHardwareOffer;
    private final Long identityLastVerified;
    private final Boolean isDisabledAccount;
    private final Boolean isInBadCredit;
    private final Boolean isInFamily;
    private final Boolean isInRestrictedRegion;
    private final Boolean isManagedAccount;
    private final Boolean isRestrictedAccount;
    private final Boolean personalization;
    private final Boolean retailDemo;
    private final Boolean underThirteen;
    private final Long verifiedExpirationDate;

    public AccountFlags(Boolean bool, Boolean bool2, Long l, Long l10, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Integer num, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14) {
        this.personalization = bool;
        this.underThirteen = bool2;
        this.identityLastVerified = l;
        this.verifiedExpirationDate = l10;
        this.retailDemo = bool3;
        this.autoPlay = bool4;
        this.isDisabledAccount = bool5;
        this.isRestrictedAccount = bool6;
        this.isManagedAccount = bool7;
        this.isInRestrictedRegion = bool8;
        this.accountFlagsVersion = num;
        this.isInBadCredit = bool9;
        this.hasAgreedToTerms = bool10;
        this.hasAgreedToAppClipTerms = bool11;
        this.hasWatchHardwareOffer = bool12;
        this.isInFamily = bool13;
        this.hasSubscriptionFamilySharingEnabled = bool14;
    }

    public static /* synthetic */ AccountFlags copy$default(AccountFlags accountFlags, Boolean bool, Boolean bool2, Long l, Long l10, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Integer num, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, int i10, Object obj) {
        Boolean bool15;
        Boolean bool16;
        Boolean bool17 = (i10 & 1) != 0 ? accountFlags.personalization : bool;
        Boolean bool18 = (i10 & 2) != 0 ? accountFlags.underThirteen : bool2;
        Long l11 = (i10 & 4) != 0 ? accountFlags.identityLastVerified : l;
        Long l12 = (i10 & 8) != 0 ? accountFlags.verifiedExpirationDate : l10;
        Boolean bool19 = (i10 & 16) != 0 ? accountFlags.retailDemo : bool3;
        Boolean bool20 = (i10 & 32) != 0 ? accountFlags.autoPlay : bool4;
        Boolean bool21 = (i10 & 64) != 0 ? accountFlags.isDisabledAccount : bool5;
        Boolean bool22 = (i10 & 128) != 0 ? accountFlags.isRestrictedAccount : bool6;
        Boolean bool23 = (i10 & 256) != 0 ? accountFlags.isManagedAccount : bool7;
        Boolean bool24 = (i10 & 512) != 0 ? accountFlags.isInRestrictedRegion : bool8;
        Integer num2 = (i10 & 1024) != 0 ? accountFlags.accountFlagsVersion : num;
        Boolean bool25 = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? accountFlags.isInBadCredit : bool9;
        Boolean bool26 = (i10 & 4096) != 0 ? accountFlags.hasAgreedToTerms : bool10;
        Boolean bool27 = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? accountFlags.hasAgreedToAppClipTerms : bool11;
        Boolean bool28 = bool17;
        Boolean bool29 = (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? accountFlags.hasWatchHardwareOffer : bool12;
        Boolean bool30 = (i10 & 32768) != 0 ? accountFlags.isInFamily : bool13;
        if ((i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            bool16 = bool30;
            bool15 = accountFlags.hasSubscriptionFamilySharingEnabled;
        } else {
            bool15 = bool14;
            bool16 = bool30;
        }
        return accountFlags.copy(bool28, bool18, l11, l12, bool19, bool20, bool21, bool22, bool23, bool24, num2, bool25, bool26, bool27, bool29, bool16, bool15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getPersonalization() {
        return this.personalization;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsInRestrictedRegion() {
        return this.isInRestrictedRegion;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getAccountFlagsVersion() {
        return this.accountFlagsVersion;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsInBadCredit() {
        return this.isInBadCredit;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getHasAgreedToTerms() {
        return this.hasAgreedToTerms;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getHasAgreedToAppClipTerms() {
        return this.hasAgreedToAppClipTerms;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getHasWatchHardwareOffer() {
        return this.hasWatchHardwareOffer;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getIsInFamily() {
        return this.isInFamily;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getHasSubscriptionFamilySharingEnabled() {
        return this.hasSubscriptionFamilySharingEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getUnderThirteen() {
        return this.underThirteen;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getIdentityLastVerified() {
        return this.identityLastVerified;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getVerifiedExpirationDate() {
        return this.verifiedExpirationDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getRetailDemo() {
        return this.retailDemo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getAutoPlay() {
        return this.autoPlay;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsDisabledAccount() {
        return this.isDisabledAccount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsRestrictedAccount() {
        return this.isRestrictedAccount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsManagedAccount() {
        return this.isManagedAccount;
    }

    public final AccountFlags copy(Boolean personalization, Boolean underThirteen, Long identityLastVerified, Long verifiedExpirationDate, Boolean retailDemo, Boolean autoPlay, Boolean isDisabledAccount, Boolean isRestrictedAccount, Boolean isManagedAccount, Boolean isInRestrictedRegion, Integer accountFlagsVersion, Boolean isInBadCredit, Boolean hasAgreedToTerms, Boolean hasAgreedToAppClipTerms, Boolean hasWatchHardwareOffer, Boolean isInFamily, Boolean hasSubscriptionFamilySharingEnabled) {
        return new AccountFlags(personalization, underThirteen, identityLastVerified, verifiedExpirationDate, retailDemo, autoPlay, isDisabledAccount, isRestrictedAccount, isManagedAccount, isInRestrictedRegion, accountFlagsVersion, isInBadCredit, hasAgreedToTerms, hasAgreedToAppClipTerms, hasWatchHardwareOffer, isInFamily, hasSubscriptionFamilySharingEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountFlags)) {
            return false;
        }
        AccountFlags accountFlags = (AccountFlags) other;
        return C19981l.m26521c(this.personalization, accountFlags.personalization) && C19981l.m26521c(this.underThirteen, accountFlags.underThirteen) && C19981l.m26521c(this.identityLastVerified, accountFlags.identityLastVerified) && C19981l.m26521c(this.verifiedExpirationDate, accountFlags.verifiedExpirationDate) && C19981l.m26521c(this.retailDemo, accountFlags.retailDemo) && C19981l.m26521c(this.autoPlay, accountFlags.autoPlay) && C19981l.m26521c(this.isDisabledAccount, accountFlags.isDisabledAccount) && C19981l.m26521c(this.isRestrictedAccount, accountFlags.isRestrictedAccount) && C19981l.m26521c(this.isManagedAccount, accountFlags.isManagedAccount) && C19981l.m26521c(this.isInRestrictedRegion, accountFlags.isInRestrictedRegion) && C19981l.m26521c(this.accountFlagsVersion, accountFlags.accountFlagsVersion) && C19981l.m26521c(this.isInBadCredit, accountFlags.isInBadCredit) && C19981l.m26521c(this.hasAgreedToTerms, accountFlags.hasAgreedToTerms) && C19981l.m26521c(this.hasAgreedToAppClipTerms, accountFlags.hasAgreedToAppClipTerms) && C19981l.m26521c(this.hasWatchHardwareOffer, accountFlags.hasWatchHardwareOffer) && C19981l.m26521c(this.isInFamily, accountFlags.isInFamily) && C19981l.m26521c(this.hasSubscriptionFamilySharingEnabled, accountFlags.hasSubscriptionFamilySharingEnabled);
    }

    public final Integer getAccountFlagsVersion() {
        return this.accountFlagsVersion;
    }

    public final Boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final Boolean getHasAgreedToAppClipTerms() {
        return this.hasAgreedToAppClipTerms;
    }

    public final Boolean getHasAgreedToTerms() {
        return this.hasAgreedToTerms;
    }

    public final Boolean getHasSubscriptionFamilySharingEnabled() {
        return this.hasSubscriptionFamilySharingEnabled;
    }

    public final Boolean getHasWatchHardwareOffer() {
        return this.hasWatchHardwareOffer;
    }

    public final Long getIdentityLastVerified() {
        return this.identityLastVerified;
    }

    public final Boolean getPersonalization() {
        return this.personalization;
    }

    public final Boolean getRetailDemo() {
        return this.retailDemo;
    }

    public final Boolean getUnderThirteen() {
        return this.underThirteen;
    }

    public final Long getVerifiedExpirationDate() {
        return this.verifiedExpirationDate;
    }

    public int hashCode() {
        Boolean bool = this.personalization;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.underThirteen;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l = this.identityLastVerified;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l10 = this.verifiedExpirationDate;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Boolean bool3 = this.retailDemo;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.autoPlay;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isDisabledAccount;
        int iHashCode7 = (iHashCode6 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isRestrictedAccount;
        int iHashCode8 = (iHashCode7 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.isManagedAccount;
        int iHashCode9 = (iHashCode8 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.isInRestrictedRegion;
        int iHashCode10 = (iHashCode9 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Integer num = this.accountFlagsVersion;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool9 = this.isInBadCredit;
        int iHashCode12 = (iHashCode11 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.hasAgreedToTerms;
        int iHashCode13 = (iHashCode12 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.hasAgreedToAppClipTerms;
        int iHashCode14 = (iHashCode13 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.hasWatchHardwareOffer;
        int iHashCode15 = (iHashCode14 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        Boolean bool13 = this.isInFamily;
        int iHashCode16 = (iHashCode15 + (bool13 == null ? 0 : bool13.hashCode())) * 31;
        Boolean bool14 = this.hasSubscriptionFamilySharingEnabled;
        return iHashCode16 + (bool14 != null ? bool14.hashCode() : 0);
    }

    public final Boolean isDisabledAccount() {
        return this.isDisabledAccount;
    }

    public final Boolean isInBadCredit() {
        return this.isInBadCredit;
    }

    public final Boolean isInFamily() {
        return this.isInFamily;
    }

    public final Boolean isInRestrictedRegion() {
        return this.isInRestrictedRegion;
    }

    public final Boolean isManagedAccount() {
        return this.isManagedAccount;
    }

    public final Boolean isRestrictedAccount() {
        return this.isRestrictedAccount;
    }

    public String toString() {
        return "AccountFlags(personalization=" + this.personalization + ", underThirteen=" + this.underThirteen + ", identityLastVerified=" + this.identityLastVerified + ", verifiedExpirationDate=" + this.verifiedExpirationDate + ", retailDemo=" + this.retailDemo + ", autoPlay=" + this.autoPlay + ", isDisabledAccount=" + this.isDisabledAccount + ", isRestrictedAccount=" + this.isRestrictedAccount + ", isManagedAccount=" + this.isManagedAccount + ", isInRestrictedRegion=" + this.isInRestrictedRegion + ", accountFlagsVersion=" + this.accountFlagsVersion + ", isInBadCredit=" + this.isInBadCredit + ", hasAgreedToTerms=" + this.hasAgreedToTerms + ", hasAgreedToAppClipTerms=" + this.hasAgreedToAppClipTerms + ", hasWatchHardwareOffer=" + this.hasWatchHardwareOffer + ", isInFamily=" + this.isInFamily + ", hasSubscriptionFamilySharingEnabled=" + this.hasSubscriptionFamilySharingEnabled + ")";
    }
}
