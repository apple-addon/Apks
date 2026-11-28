package com.apple.android.music.storeapi.model.responses.subscription;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0016\u0018\u0000 *2\u00020\u0001:\u0001*B«\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010(\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006+"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/Subscription;", "", "serviceType", "", "isAutoRenewEnabled", "", "isEligibleForTrialCancellation", "isInFreeTrialPeriod", "subscriptionId", "latestPlan", "Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;", "showFamilyName", "familyName", "publicationName", "expirationDate", "expirationTimestamp", "", EmojiClass.COLUMN_EMOJI_STATUS, "dayBefore", "childSubscriptions", "", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "<init>", "(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getServiceType", "()Ljava/lang/String;", "()Z", "getSubscriptionId", "getLatestPlan", "()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;", "getShowFamilyName", "getFamilyName", "getPublicationName", "getExpirationDate", "getExpirationTimestamp", "()J", "getStatus", "getDayBefore", "getChildSubscriptions", "()Ljava/util/List;", "isServiceTypeMusic", "isServiceTypeBundle", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class Subscription {
    public static final String SERVICETYPE_BUNDLE = "bundle";
    public static final String SERVICETYPE_MUSIC = "music";
    public static final String SERVICETYPE_MUSIC_V3 = "AppleMusic";
    private final List<SubscriptionDetail> childSubscriptions;
    private final String dayBefore;
    private final String expirationDate;
    private final long expirationTimestamp;
    private final String familyName;
    private final boolean isAutoRenewEnabled;
    private final boolean isEligibleForTrialCancellation;
    private final boolean isInFreeTrialPeriod;
    private final Plan latestPlan;
    private final String publicationName;
    private final String serviceType;
    private final boolean showFamilyName;
    private final String status;
    private final String subscriptionId;

    public Subscription() {
        this(null, false, false, false, null, null, false, null, null, null, 0L, null, null, null, 16383, null);
    }

    public final List<SubscriptionDetail> getChildSubscriptions() {
        return this.childSubscriptions;
    }

    public final String getDayBefore() {
        return this.dayBefore;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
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

    public final String getPublicationName() {
        return this.publicationName;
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

    /* JADX INFO: renamed from: isAutoRenewEnabled, reason: from getter */
    public final boolean getIsAutoRenewEnabled() {
        return this.isAutoRenewEnabled;
    }

    /* JADX INFO: renamed from: isEligibleForTrialCancellation, reason: from getter */
    public final boolean getIsEligibleForTrialCancellation() {
        return this.isEligibleForTrialCancellation;
    }

    /* JADX INFO: renamed from: isInFreeTrialPeriod, reason: from getter */
    public final boolean getIsInFreeTrialPeriod() {
        return this.isInFreeTrialPeriod;
    }

    public final boolean isServiceTypeBundle() {
        return "bundle".equalsIgnoreCase(this.serviceType) || "AppleOne".equalsIgnoreCase(this.serviceType);
    }

    public final boolean isServiceTypeMusic() {
        return "music".equalsIgnoreCase(this.serviceType) || "AppleMusic".equalsIgnoreCase(this.serviceType);
    }

    public Subscription(String str, boolean z10, boolean z11, boolean z12, String str2, Plan plan, boolean z13, String str3, String str4, String str5, long j10, String str6, String str7, List<SubscriptionDetail> list) {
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
    }

    public /* synthetic */ Subscription(String str, boolean z10, boolean z11, boolean z12, String str2, Plan plan, boolean z13, String str3, String str4, String str5, long j10, String str6, String str7, List list, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : plan, (i10 & 64) == 0 ? z13 : false, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? null : str4, (i10 & 512) != 0 ? null : str5, (i10 & 1024) != 0 ? 0L : j10, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : list);
    }
}
