package com.apple.android.music.storeapi.model.responses.subscription;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1362h;
import p118F9.C1364j;
import p134G4.C1505A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 M2\u00020\u0001:\u0001MBÕ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014J\b\u00101\u001a\u0004\u0018\u00010\u0016J\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u0005J\u0006\u00104\u001a\u00020\u0005J\b\u00105\u001a\u0004\u0018\u00010\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0010HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014HÆ\u0003J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0019HÆ\u0003J×\u0001\u0010G\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001J\u0013\u0010H\u001a\u00020\u00052\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006N"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "", "serviceType", "", "isAutoRenewEnabled", "", "isEligibleForTrialCancellation", "isInFreeTrialPeriod", "subscriptionId", "latestPlan", "Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;", "showFamilyName", "familyName", "publicationName", "expirationDate", "expirationTimestamp", "", EmojiClass.COLUMN_EMOJI_STATUS, "dayBefore", "childSubscriptions", "", "renewalOptions", "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;", "nextPlan", "channelInfo", "Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;", "<init>", "(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;)V", "getServiceType", "()Ljava/lang/String;", "()Z", "getSubscriptionId", "getLatestPlan", "()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;", "getShowFamilyName", "getFamilyName", "getPublicationName", "getExpirationDate", "getExpirationTimestamp", "()J", "getStatus", "getDayBefore", "getChildSubscriptions", "()Ljava/util/List;", "getRenewalOptions", "getNextPlan", "getChannelInfo", "()Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;", "getRenewalOptionsFiltered", "getCurrentRenewalOptions", "isServiceTypeMusic", "isServiceTypeBundle", "isServiceTypeAppleCare", "getExpirationDateValue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SubscriptionDetail {
    public static final String SERVICETYPE_APPLECARE = "AppleCare";
    public static final String SERVICETYPE_BUNDLE = "bundle";
    public static final String SERVICETYPE_MUSIC = "music";
    public static final String SERVICETYPE_MUSIC_V3 = "AppleMusic";
    private final ChannelInfo channelInfo;
    private final List<SubscriptionDetail> childSubscriptions;
    private final String dayBefore;
    private final String expirationDate;
    private final long expirationTimestamp;
    private final String familyName;
    private final boolean isAutoRenewEnabled;
    private final boolean isEligibleForTrialCancellation;
    private final boolean isInFreeTrialPeriod;
    private final Plan latestPlan;
    private final Plan nextPlan;
    private final String publicationName;
    private final List<RenewalOptions> renewalOptions;
    private final String serviceType;
    private final boolean showFamilyName;
    private final String status;
    private final String subscriptionId;

    public SubscriptionDetail() {
        this(null, false, false, false, null, null, false, null, null, null, 0L, null, null, null, null, null, null, 131071, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionDetail copy$default(SubscriptionDetail subscriptionDetail, String str, boolean z10, boolean z11, boolean z12, String str2, Plan plan, boolean z13, String str3, String str4, String str5, long j10, String str6, String str7, List list, List list2, Plan plan2, ChannelInfo channelInfo, int i10, Object obj) {
        ChannelInfo channelInfo2;
        Plan plan3;
        String str8 = (i10 & 1) != 0 ? subscriptionDetail.serviceType : str;
        boolean z14 = (i10 & 2) != 0 ? subscriptionDetail.isAutoRenewEnabled : z10;
        boolean z15 = (i10 & 4) != 0 ? subscriptionDetail.isEligibleForTrialCancellation : z11;
        boolean z16 = (i10 & 8) != 0 ? subscriptionDetail.isInFreeTrialPeriod : z12;
        String str9 = (i10 & 16) != 0 ? subscriptionDetail.subscriptionId : str2;
        Plan plan4 = (i10 & 32) != 0 ? subscriptionDetail.latestPlan : plan;
        boolean z17 = (i10 & 64) != 0 ? subscriptionDetail.showFamilyName : z13;
        String str10 = (i10 & 128) != 0 ? subscriptionDetail.familyName : str3;
        String str11 = (i10 & 256) != 0 ? subscriptionDetail.publicationName : str4;
        String str12 = (i10 & 512) != 0 ? subscriptionDetail.expirationDate : str5;
        long j11 = (i10 & 1024) != 0 ? subscriptionDetail.expirationTimestamp : j10;
        String str13 = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? subscriptionDetail.status : str6;
        String str14 = (i10 & 4096) != 0 ? subscriptionDetail.dayBefore : str7;
        String str15 = str8;
        List list3 = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? subscriptionDetail.childSubscriptions : list;
        List list4 = (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? subscriptionDetail.renewalOptions : list2;
        Plan plan5 = (i10 & 32768) != 0 ? subscriptionDetail.nextPlan : plan2;
        if ((i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            plan3 = plan5;
            channelInfo2 = subscriptionDetail.channelInfo;
        } else {
            channelInfo2 = channelInfo;
            plan3 = plan5;
        }
        return subscriptionDetail.copy(str15, z14, z15, z16, str9, plan4, z17, str10, str11, str12, j11, str13, str14, list3, list4, plan3, channelInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServiceType() {
        return this.serviceType;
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
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDayBefore() {
        return this.dayBefore;
    }

    public final List<SubscriptionDetail> component14() {
        return this.childSubscriptions;
    }

    public final List<RenewalOptions> component15() {
        return this.renewalOptions;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Plan getNextPlan() {
        return this.nextPlan;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ChannelInfo getChannelInfo() {
        return this.channelInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAutoRenewEnabled() {
        return this.isAutoRenewEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEligibleForTrialCancellation() {
        return this.isEligibleForTrialCancellation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsInFreeTrialPeriod() {
        return this.isInFreeTrialPeriod;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Plan getLatestPlan() {
        return this.latestPlan;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowFamilyName() {
        return this.showFamilyName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFamilyName() {
        return this.familyName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPublicationName() {
        return this.publicationName;
    }

    public final SubscriptionDetail copy(String serviceType, boolean isAutoRenewEnabled, boolean isEligibleForTrialCancellation, boolean isInFreeTrialPeriod, String subscriptionId, Plan latestPlan, boolean showFamilyName, String familyName, String publicationName, String expirationDate, long expirationTimestamp, String status, String dayBefore, List<SubscriptionDetail> childSubscriptions, List<RenewalOptions> renewalOptions, Plan nextPlan, ChannelInfo channelInfo) {
        return new SubscriptionDetail(serviceType, isAutoRenewEnabled, isEligibleForTrialCancellation, isInFreeTrialPeriod, subscriptionId, latestPlan, showFamilyName, familyName, publicationName, expirationDate, expirationTimestamp, status, dayBefore, childSubscriptions, renewalOptions, nextPlan, channelInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionDetail)) {
            return false;
        }
        SubscriptionDetail subscriptionDetail = (SubscriptionDetail) other;
        return C19981l.m26521c(this.serviceType, subscriptionDetail.serviceType) && this.isAutoRenewEnabled == subscriptionDetail.isAutoRenewEnabled && this.isEligibleForTrialCancellation == subscriptionDetail.isEligibleForTrialCancellation && this.isInFreeTrialPeriod == subscriptionDetail.isInFreeTrialPeriod && C19981l.m26521c(this.subscriptionId, subscriptionDetail.subscriptionId) && C19981l.m26521c(this.latestPlan, subscriptionDetail.latestPlan) && this.showFamilyName == subscriptionDetail.showFamilyName && C19981l.m26521c(this.familyName, subscriptionDetail.familyName) && C19981l.m26521c(this.publicationName, subscriptionDetail.publicationName) && C19981l.m26521c(this.expirationDate, subscriptionDetail.expirationDate) && this.expirationTimestamp == subscriptionDetail.expirationTimestamp && C19981l.m26521c(this.status, subscriptionDetail.status) && C19981l.m26521c(this.dayBefore, subscriptionDetail.dayBefore) && C19981l.m26521c(this.childSubscriptions, subscriptionDetail.childSubscriptions) && C19981l.m26521c(this.renewalOptions, subscriptionDetail.renewalOptions) && C19981l.m26521c(this.nextPlan, subscriptionDetail.nextPlan) && C19981l.m26521c(this.channelInfo, subscriptionDetail.channelInfo);
    }

    public final ChannelInfo getChannelInfo() {
        return this.channelInfo;
    }

    public final List<SubscriptionDetail> getChildSubscriptions() {
        return this.childSubscriptions;
    }

    public final RenewalOptions getCurrentRenewalOptions() {
        List<RenewalOptions> list = this.renewalOptions;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((RenewalOptions) obj2).isSalableSelected()) {
                obj = obj2;
                break;
            }
        }
        return (RenewalOptions) obj;
    }

    public final String getDayBefore() {
        return this.dayBefore;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final String getExpirationDateValue() {
        String str = this.expirationDate;
        if (str != null) {
            return str;
        }
        Plan plan = this.latestPlan;
        if (plan != null) {
            return plan.getExpirationDateFormattedInShortMonthDayYear();
        }
        return null;
    }

    public final long getExpirationTimestamp() {
        return this.expirationTimestamp;
    }

    public final String getFamilyName() {
        return this.familyName;
    }

    public final Plan getLatestPlan() {
        return this.latestPlan;
    }

    public final Plan getNextPlan() {
        return this.nextPlan;
    }

    public final String getPublicationName() {
        return this.publicationName;
    }

    public final List<RenewalOptions> getRenewalOptions() {
        return this.renewalOptions;
    }

    public final List<RenewalOptions> getRenewalOptionsFiltered() {
        if (!isServiceTypeBundle()) {
            return this.renewalOptions;
        }
        List<RenewalOptions> list = this.renewalOptions;
        if (list == null) {
            return null;
        }
        for (RenewalOptions renewalOptions : list) {
            if (renewalOptions.isSalableSelected()) {
                return C0354c.m568l(renewalOptions);
            }
        }
        return null;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public final boolean getShowFamilyName() {
        return this.showFamilyName;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public int hashCode() {
        String str = this.serviceType;
        int iM2296b = C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((str == null ? 0 : str.hashCode()) * 31, 31, this.isAutoRenewEnabled), 31, this.isEligibleForTrialCancellation), 31, this.isInFreeTrialPeriod);
        String str2 = this.subscriptionId;
        int iHashCode = (iM2296b + (str2 == null ? 0 : str2.hashCode())) * 31;
        Plan plan = this.latestPlan;
        int iM2296b2 = C1364j.m2296b((iHashCode + (plan == null ? 0 : plan.hashCode())) * 31, 31, this.showFamilyName);
        String str3 = this.familyName;
        int iHashCode2 = (iM2296b2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.publicationName;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.expirationDate;
        int iM2292b = C1362h.m2292b((iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.expirationTimestamp);
        String str6 = this.status;
        int iHashCode4 = (iM2292b + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dayBefore;
        int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<SubscriptionDetail> list = this.childSubscriptions;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<RenewalOptions> list2 = this.renewalOptions;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Plan plan2 = this.nextPlan;
        int iHashCode8 = (iHashCode7 + (plan2 == null ? 0 : plan2.hashCode())) * 31;
        ChannelInfo channelInfo = this.channelInfo;
        return iHashCode8 + (channelInfo != null ? channelInfo.hashCode() : 0);
    }

    public final boolean isAutoRenewEnabled() {
        return this.isAutoRenewEnabled;
    }

    public final boolean isEligibleForTrialCancellation() {
        return this.isEligibleForTrialCancellation;
    }

    public final boolean isInFreeTrialPeriod() {
        return this.isInFreeTrialPeriod;
    }

    public final boolean isServiceTypeAppleCare() {
        return SERVICETYPE_APPLECARE.equalsIgnoreCase(this.serviceType);
    }

    public final boolean isServiceTypeBundle() {
        return "bundle".equalsIgnoreCase(this.serviceType) || "AppleOne".equalsIgnoreCase(this.serviceType);
    }

    public final boolean isServiceTypeMusic() {
        return "music".equalsIgnoreCase(this.serviceType) || "AppleMusic".equalsIgnoreCase(this.serviceType);
    }

    public String toString() {
        String str = this.serviceType;
        boolean z10 = this.isAutoRenewEnabled;
        boolean z11 = this.isEligibleForTrialCancellation;
        boolean z12 = this.isInFreeTrialPeriod;
        String str2 = this.subscriptionId;
        Plan plan = this.latestPlan;
        boolean z13 = this.showFamilyName;
        String str3 = this.familyName;
        String str4 = this.publicationName;
        String str5 = this.expirationDate;
        long j10 = this.expirationTimestamp;
        String str6 = this.status;
        String str7 = this.dayBefore;
        List<SubscriptionDetail> list = this.childSubscriptions;
        List<RenewalOptions> list2 = this.renewalOptions;
        Plan plan2 = this.nextPlan;
        ChannelInfo channelInfo = this.channelInfo;
        StringBuilder sb2 = new StringBuilder("SubscriptionDetail(serviceType=");
        sb2.append(str);
        sb2.append(", isAutoRenewEnabled=");
        sb2.append(z10);
        sb2.append(", isEligibleForTrialCancellation=");
        sb2.append(z11);
        sb2.append(", isInFreeTrialPeriod=");
        sb2.append(z12);
        sb2.append(", subscriptionId=");
        sb2.append(str2);
        sb2.append(", latestPlan=");
        sb2.append(plan);
        sb2.append(", showFamilyName=");
        sb2.append(z13);
        sb2.append(", familyName=");
        sb2.append(str3);
        sb2.append(", publicationName=");
        C1505A.m2596c(sb2, str4, ", expirationDate=", str5, ", expirationTimestamp=");
        sb2.append(j10);
        sb2.append(", status=");
        sb2.append(str6);
        sb2.append(", dayBefore=");
        sb2.append(str7);
        sb2.append(", childSubscriptions=");
        sb2.append(list);
        sb2.append(", renewalOptions=");
        sb2.append(list2);
        sb2.append(", nextPlan=");
        sb2.append(plan2);
        sb2.append(", channelInfo=");
        sb2.append(channelInfo);
        sb2.append(")");
        return sb2.toString();
    }

    public SubscriptionDetail(String str, boolean z10, boolean z11, boolean z12, String str2, Plan plan, boolean z13, String str3, String str4, String str5, long j10, String str6, String str7, List<SubscriptionDetail> list, List<RenewalOptions> list2, Plan plan2, ChannelInfo channelInfo) {
        this.serviceType = str;
        this.isAutoRenewEnabled = z10;
        this.isEligibleForTrialCancellation = z11;
        this.isInFreeTrialPeriod = z12;
        this.subscriptionId = str2;
        this.latestPlan = plan;
        this.showFamilyName = z13;
        this.familyName = str3;
        this.publicationName = str4;
        this.expirationDate = str5;
        this.expirationTimestamp = j10;
        this.status = str6;
        this.dayBefore = str7;
        this.childSubscriptions = list;
        this.renewalOptions = list2;
        this.nextPlan = plan2;
        this.channelInfo = channelInfo;
    }

    public /* synthetic */ SubscriptionDetail(String str, boolean z10, boolean z11, boolean z12, String str2, Plan plan, boolean z13, String str3, String str4, String str5, long j10, String str6, String str7, List list, List list2, Plan plan2, ChannelInfo channelInfo, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : plan, (i10 & 64) == 0 ? z13 : false, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? null : str4, (i10 & 512) != 0 ? null : str5, (i10 & 1024) != 0 ? 0L : j10, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : list, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : list2, (i10 & 32768) != 0 ? null : plan2, (i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : channelInfo);
    }
}
