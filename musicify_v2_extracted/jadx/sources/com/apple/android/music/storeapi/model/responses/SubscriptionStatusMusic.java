package com.apple.android.music.storeapi.model.responses;

import A6.m;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.google.android.exoplayer2.C;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 52\u00020\u0001:\u00015B©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J²\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0005\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0007\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\b\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\n\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u000b\u0010\u0017R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\f\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u000f\u0010\u0017R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u001f¨\u00066"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "", EmojiClass.COLUMN_EMOJI_STATUS, "", "reason", "isAutoRenewEnabled", "", "isInFreeTrial", "isFamilySubscription", "hasOfflineSlots", "isPurchaser", "isAdmin", "isNotEligibleForFreeTrial", "expirationDate", "source", "isUnlinked", "subscriptionPartner", "isCipFunded", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)V", "getStatus", "()Ljava/lang/String;", "getReason", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasOfflineSlots", "getExpirationDate", "getSource", "getSubscriptionPartner$annotations", "()V", "getSubscriptionPartner", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubscriptionStatusMusic {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String expirationDate;
    private final Boolean hasOfflineSlots;
    private final Boolean isAdmin;
    private final Boolean isAutoRenewEnabled;
    private final boolean isCipFunded;
    private final Boolean isFamilySubscription;
    private final Boolean isInFreeTrial;
    private final Boolean isNotEligibleForFreeTrial;
    private final Boolean isPurchaser;
    private final Boolean isUnlinked;
    private final String reason;
    private final String source;
    private final String status;

    @SerializedName("partner")
    private final String subscriptionPartner;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic$Companion;", "", "<init>", "()V", "getDisabledSubscription", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final SubscriptionStatusMusic getDisabledSubscription() {
            return new SubscriptionStatusMusic("Disabled", null, null, null, null, null, null, null, null, null, null, null, null, false, 16382, null);
        }

        private Companion() {
        }
    }

    public SubscriptionStatusMusic(String status, String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, String str2, String str3, Boolean bool8, String str4, boolean z10) {
        l.g(status, "status");
        this.status = status;
        this.reason = str;
        this.isAutoRenewEnabled = bool;
        this.isInFreeTrial = bool2;
        this.isFamilySubscription = bool3;
        this.hasOfflineSlots = bool4;
        this.isPurchaser = bool5;
        this.isAdmin = bool6;
        this.isNotEligibleForFreeTrial = bool7;
        this.expirationDate = str2;
        this.source = str3;
        this.isUnlinked = bool8;
        this.subscriptionPartner = str4;
        this.isCipFunded = z10;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsUnlinked() {
        return this.isUnlinked;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSubscriptionPartner() {
        return this.subscriptionPartner;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsCipFunded() {
        return this.isCipFunded;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsAutoRenewEnabled() {
        return this.isAutoRenewEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsInFreeTrial() {
        return this.isInFreeTrial;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsFamilySubscription() {
        return this.isFamilySubscription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getHasOfflineSlots() {
        return this.hasOfflineSlots;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsPurchaser() {
        return this.isPurchaser;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsAdmin() {
        return this.isAdmin;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsNotEligibleForFreeTrial() {
        return this.isNotEligibleForFreeTrial;
    }

    public final SubscriptionStatusMusic copy(String status, String reason, Boolean isAutoRenewEnabled, Boolean isInFreeTrial, Boolean isFamilySubscription, Boolean hasOfflineSlots, Boolean isPurchaser, Boolean isAdmin, Boolean isNotEligibleForFreeTrial, String expirationDate, String source, Boolean isUnlinked, String subscriptionPartner, boolean isCipFunded) {
        l.g(status, "status");
        return new SubscriptionStatusMusic(status, reason, isAutoRenewEnabled, isInFreeTrial, isFamilySubscription, hasOfflineSlots, isPurchaser, isAdmin, isNotEligibleForFreeTrial, expirationDate, source, isUnlinked, subscriptionPartner, isCipFunded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionStatusMusic)) {
            return false;
        }
        SubscriptionStatusMusic subscriptionStatusMusic = (SubscriptionStatusMusic) other;
        return l.c(this.status, subscriptionStatusMusic.status) && l.c(this.reason, subscriptionStatusMusic.reason) && l.c(this.isAutoRenewEnabled, subscriptionStatusMusic.isAutoRenewEnabled) && l.c(this.isInFreeTrial, subscriptionStatusMusic.isInFreeTrial) && l.c(this.isFamilySubscription, subscriptionStatusMusic.isFamilySubscription) && l.c(this.hasOfflineSlots, subscriptionStatusMusic.hasOfflineSlots) && l.c(this.isPurchaser, subscriptionStatusMusic.isPurchaser) && l.c(this.isAdmin, subscriptionStatusMusic.isAdmin) && l.c(this.isNotEligibleForFreeTrial, subscriptionStatusMusic.isNotEligibleForFreeTrial) && l.c(this.expirationDate, subscriptionStatusMusic.expirationDate) && l.c(this.source, subscriptionStatusMusic.source) && l.c(this.isUnlinked, subscriptionStatusMusic.isUnlinked) && l.c(this.subscriptionPartner, subscriptionStatusMusic.subscriptionPartner) && this.isCipFunded == subscriptionStatusMusic.isCipFunded;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final Boolean getHasOfflineSlots() {
        return this.hasOfflineSlots;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubscriptionPartner() {
        return this.subscriptionPartner;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.reason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isAutoRenewEnabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isInFreeTrial;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isFamilySubscription;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.hasOfflineSlots;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isPurchaser;
        int iHashCode7 = (iHashCode6 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isAdmin;
        int iHashCode8 = (iHashCode7 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.isNotEligibleForFreeTrial;
        int iHashCode9 = (iHashCode8 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        String str2 = this.expirationDate;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.source;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool8 = this.isUnlinked;
        int iHashCode12 = (iHashCode11 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        String str4 = this.subscriptionPartner;
        return Boolean.hashCode(this.isCipFunded) + ((iHashCode12 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final Boolean isAdmin() {
        return this.isAdmin;
    }

    public final Boolean isAutoRenewEnabled() {
        return this.isAutoRenewEnabled;
    }

    public final boolean isCipFunded() {
        return this.isCipFunded;
    }

    public final Boolean isFamilySubscription() {
        return this.isFamilySubscription;
    }

    public final Boolean isInFreeTrial() {
        return this.isInFreeTrial;
    }

    public final Boolean isNotEligibleForFreeTrial() {
        return this.isNotEligibleForFreeTrial;
    }

    public final Boolean isPurchaser() {
        return this.isPurchaser;
    }

    public final Boolean isUnlinked() {
        return this.isUnlinked;
    }

    public String toString() {
        String str = this.status;
        String str2 = this.reason;
        Boolean bool = this.isAutoRenewEnabled;
        Boolean bool2 = this.isInFreeTrial;
        Boolean bool3 = this.isFamilySubscription;
        Boolean bool4 = this.hasOfflineSlots;
        Boolean bool5 = this.isPurchaser;
        Boolean bool6 = this.isAdmin;
        Boolean bool7 = this.isNotEligibleForFreeTrial;
        String str3 = this.expirationDate;
        String str4 = this.source;
        Boolean bool8 = this.isUnlinked;
        String str5 = this.subscriptionPartner;
        boolean z10 = this.isCipFunded;
        StringBuilder sbB = m.b("SubscriptionStatusMusic(status=", str, ", reason=", str2, ", isAutoRenewEnabled=");
        sbB.append(bool);
        sbB.append(", isInFreeTrial=");
        sbB.append(bool2);
        sbB.append(", isFamilySubscription=");
        sbB.append(bool3);
        sbB.append(", hasOfflineSlots=");
        sbB.append(bool4);
        sbB.append(", isPurchaser=");
        sbB.append(bool5);
        sbB.append(", isAdmin=");
        sbB.append(bool6);
        sbB.append(", isNotEligibleForFreeTrial=");
        sbB.append(bool7);
        sbB.append(", expirationDate=");
        sbB.append(str3);
        sbB.append(", source=");
        sbB.append(str4);
        sbB.append(", isUnlinked=");
        sbB.append(bool8);
        sbB.append(", subscriptionPartner=");
        sbB.append(str5);
        sbB.append(", isCipFunded=");
        sbB.append(z10);
        sbB.append(")");
        return sbB.toString();
    }

    public /* synthetic */ SubscriptionStatusMusic(String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, String str3, String str4, Boolean bool8, String str5, boolean z10, int i10, C5263g c5263g) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : bool2, (i10 & 16) != 0 ? null : bool3, (i10 & 32) != 0 ? null : bool4, (i10 & 64) != 0 ? null : bool5, (i10 & 128) != 0 ? null : bool6, (i10 & 256) != 0 ? null : bool7, (i10 & 512) != 0 ? null : str3, (i10 & 1024) != 0 ? null : str4, (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : bool8, (i10 & 4096) == 0 ? str5 : null, (i10 & C.ROLE_FLAG_EASY_TO_READ) != 0 ? false : z10);
    }

    public static /* synthetic */ void getSubscriptionPartner$annotations() {
    }
}
