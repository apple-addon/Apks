package com.apple.android.music.mediaapi.models.internals;

import Bc.b;
import F9.j;
import G4.A;
import J3.C1340h;
import com.apple.android.music.commerce.model.UserInfo;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C;
import fk.C4962e;
import fk.k0;
import fk.o0;
import gk.AbstractC5005c;
import gk.g;
import gk.s;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p042bi.x;
import p044bk.c;
import p044bk.h;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b(\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0002_`B¥\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015B\u008f\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0010\u0010&\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJ\u0010\u0010+\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b+\u0010'J®\u0001\u0010,\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b.\u0010\u001eJ\u0010\u0010/\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103J'\u0010<\u001a\u0002092\u0006\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b:\u0010;R*\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010\u001c\"\u0004\b?\u0010@R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010A\u001a\u0004\bB\u0010\u001e\"\u0004\bC\u0010DR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010A\u001a\u0004\bE\u0010\u001e\"\u0004\bF\u0010DR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010A\u001a\u0004\bG\u0010\u001e\"\u0004\bH\u0010DR$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010A\u001a\u0004\bI\u0010\u001e\"\u0004\bJ\u0010DR$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010A\u001a\u0004\bK\u0010\u001e\"\u0004\bL\u0010DR*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010M\u0012\u0004\bQ\u0010R\u001a\u0004\bN\u0010$\"\u0004\bO\u0010PR$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010A\u001a\u0004\bS\u0010\u001e\"\u0004\bT\u0010DR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010U\u001a\u0004\b\u000f\u0010'\"\u0004\bV\u0010WR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010A\u001a\u0004\bX\u0010\u001e\"\u0004\bY\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010A\u001a\u0004\bZ\u0010\u001e\"\u0004\b[\u0010DR$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010A\u001a\u0004\b\\\u0010\u001e\"\u0004\b]\u0010DR \u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010U\u0012\u0004\b^\u0010R\u001a\u0004\b\u0013\u0010'¨\u0006a"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offers", "", "detailText", "buttonText", "promoText", "freeTrialPeriodUnit", "freeTrialPeriod", "Lcom/apple/android/music/commerce/model/UserInfo;", "userInfo", "studentPriceForDisplay", "", "isStudentOfferIsYearly", "studentVerificationUrl", "eligibleOffer", "formattedPriceDiff", "isEligibleForFreeTrial", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Lcom/apple/android/music/commerce/model/UserInfo;", "component8", "component9", "()Z", "component10", "component11", "component12", "component13", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getOffers", "setOffers", "(Ljava/util/List;)V", "Ljava/lang/String;", "getDetailText", "setDetailText", "(Ljava/lang/String;)V", "getButtonText", "setButtonText", "getPromoText", "setPromoText", "getFreeTrialPeriodUnit", "setFreeTrialPeriodUnit", "getFreeTrialPeriod", "setFreeTrialPeriod", "Lcom/apple/android/music/commerce/model/UserInfo;", "getUserInfo", "setUserInfo", "(Lcom/apple/android/music/commerce/model/UserInfo;)V", "getUserInfo$annotations", "()V", "getStudentPriceForDisplay", "setStudentPriceForDisplay", "Z", "setStudentOfferIsYearly", "(Z)V", "getStudentVerificationUrl", "setStudentVerificationUrl", "getEligibleOffer", "setEligibleOffer", "getFormattedPriceDiff", "setFormattedPriceDiff", "isEligibleForFreeTrial$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final /* data */ class SubscriptionOffers {
    private String buttonText;
    private String detailText;
    private String eligibleOffer;
    private String formattedPriceDiff;
    private String freeTrialPeriod;
    private String freeTrialPeriodUnit;
    private final boolean isEligibleForFreeTrial;
    private boolean isStudentOfferIsYearly;
    private List<Offer> offers;
    private String promoText;
    private String studentPriceForDisplay;
    private String studentVerificationUrl;
    private UserInfo userInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final c<Object>[] $childSerializers = {new C4962e(a.b(Offer$$serializer.INSTANCE)), null, null, null, null, null, null, null, null, null, null};
    private static final AbstractC5005c json = s.a(new b(10));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "toSubscriptionoffers", "(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "Lbk/c;", "serializer", "()Lbk/c;", "Lgk/c;", "json", "Lgk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final c<SubscriptionOffers> serializer() {
            return SubscriptionOffers$$serializer.INSTANCE;
        }

        public final SubscriptionOffers toSubscriptionoffers(Response response) {
            l.g(response, "<this>");
            AbstractC5005c abstractC5005c = SubscriptionOffers.json;
            String strBodyAsString = response.bodyAsString();
            abstractC5005c.getClass();
            return (SubscriptionOffers) abstractC5005c.b(SubscriptionOffers.INSTANCE.serializer(), strBodyAsString);
        }

        private Companion() {
        }
    }

    public SubscriptionOffers() {
        this(null, null, null, null, null, null, null, null, false, null, null, null, false, 8191, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionOffers copy$default(SubscriptionOffers subscriptionOffers, List list, String str, String str2, String str3, String str4, String str5, UserInfo userInfo, String str6, boolean z10, String str7, String str8, String str9, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = subscriptionOffers.offers;
        }
        return subscriptionOffers.copy(list, (i10 & 2) != 0 ? subscriptionOffers.detailText : str, (i10 & 4) != 0 ? subscriptionOffers.buttonText : str2, (i10 & 8) != 0 ? subscriptionOffers.promoText : str3, (i10 & 16) != 0 ? subscriptionOffers.freeTrialPeriodUnit : str4, (i10 & 32) != 0 ? subscriptionOffers.freeTrialPeriod : str5, (i10 & 64) != 0 ? subscriptionOffers.userInfo : userInfo, (i10 & 128) != 0 ? subscriptionOffers.studentPriceForDisplay : str6, (i10 & 256) != 0 ? subscriptionOffers.isStudentOfferIsYearly : z10, (i10 & 512) != 0 ? subscriptionOffers.studentVerificationUrl : str7, (i10 & 1024) != 0 ? subscriptionOffers.eligibleOffer : str8, (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? subscriptionOffers.formattedPriceDiff : str9, (i10 & 4096) != 0 ? subscriptionOffers.isEligibleForFreeTrial : z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(g Json) {
        l.g(Json, "$this$Json");
        Json.f58912c = true;
        Json.f58916g = true;
        Json.f58913d = true;
        return Unit.f62964a;
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(SubscriptionOffers self, ek.b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || !l.c(self.offers, x.f36258a)) {
            output.v(serialDesc, 0, cVarArr[0], self.offers);
        }
        if (output.u0(serialDesc) || self.detailText != null) {
            output.Z(serialDesc, 1, o0.f58340a, self.detailText);
        }
        if (output.u0(serialDesc) || self.buttonText != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.buttonText);
        }
        if (output.u0(serialDesc) || self.promoText != null) {
            output.Z(serialDesc, 3, o0.f58340a, self.promoText);
        }
        if (output.u0(serialDesc) || self.freeTrialPeriodUnit != null) {
            output.Z(serialDesc, 4, o0.f58340a, self.freeTrialPeriodUnit);
        }
        if (output.u0(serialDesc) || self.freeTrialPeriod != null) {
            output.Z(serialDesc, 5, o0.f58340a, self.freeTrialPeriod);
        }
        if (output.u0(serialDesc) || self.studentPriceForDisplay != null) {
            output.Z(serialDesc, 6, o0.f58340a, self.studentPriceForDisplay);
        }
        if (output.u0(serialDesc) || self.isStudentOfferIsYearly) {
            output.y(serialDesc, 7, self.isStudentOfferIsYearly);
        }
        if (output.u0(serialDesc) || self.studentVerificationUrl != null) {
            output.Z(serialDesc, 8, o0.f58340a, self.studentVerificationUrl);
        }
        if (output.u0(serialDesc) || self.eligibleOffer != null) {
            output.Z(serialDesc, 9, o0.f58340a, self.eligibleOffer);
        }
        if (!output.u0(serialDesc) && self.formattedPriceDiff == null) {
            return;
        }
        output.Z(serialDesc, 10, o0.f58340a, self.formattedPriceDiff);
    }

    public final List<Offer> component1() {
        return this.offers;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStudentVerificationUrl() {
        return this.studentVerificationUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEligibleOffer() {
        return this.eligibleOffer;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFormattedPriceDiff() {
        return this.formattedPriceDiff;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsEligibleForFreeTrial() {
        return this.isEligibleForFreeTrial;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetailText() {
        return this.detailText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPromoText() {
        return this.promoText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFreeTrialPeriodUnit() {
        return this.freeTrialPeriodUnit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFreeTrialPeriod() {
        return this.freeTrialPeriod;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStudentPriceForDisplay() {
        return this.studentPriceForDisplay;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsStudentOfferIsYearly() {
        return this.isStudentOfferIsYearly;
    }

    public final SubscriptionOffers copy(List<Offer> offers, String detailText, String buttonText, String promoText, String freeTrialPeriodUnit, String freeTrialPeriod, UserInfo userInfo, String studentPriceForDisplay, boolean isStudentOfferIsYearly, String studentVerificationUrl, String eligibleOffer, String formattedPriceDiff, boolean isEligibleForFreeTrial) {
        l.g(offers, "offers");
        return new SubscriptionOffers(offers, detailText, buttonText, promoText, freeTrialPeriodUnit, freeTrialPeriod, userInfo, studentPriceForDisplay, isStudentOfferIsYearly, studentVerificationUrl, eligibleOffer, formattedPriceDiff, isEligibleForFreeTrial);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionOffers)) {
            return false;
        }
        SubscriptionOffers subscriptionOffers = (SubscriptionOffers) other;
        return l.c(this.offers, subscriptionOffers.offers) && l.c(this.detailText, subscriptionOffers.detailText) && l.c(this.buttonText, subscriptionOffers.buttonText) && l.c(this.promoText, subscriptionOffers.promoText) && l.c(this.freeTrialPeriodUnit, subscriptionOffers.freeTrialPeriodUnit) && l.c(this.freeTrialPeriod, subscriptionOffers.freeTrialPeriod) && l.c(this.userInfo, subscriptionOffers.userInfo) && l.c(this.studentPriceForDisplay, subscriptionOffers.studentPriceForDisplay) && this.isStudentOfferIsYearly == subscriptionOffers.isStudentOfferIsYearly && l.c(this.studentVerificationUrl, subscriptionOffers.studentVerificationUrl) && l.c(this.eligibleOffer, subscriptionOffers.eligibleOffer) && l.c(this.formattedPriceDiff, subscriptionOffers.formattedPriceDiff) && this.isEligibleForFreeTrial == subscriptionOffers.isEligibleForFreeTrial;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDetailText() {
        return this.detailText;
    }

    public final String getEligibleOffer() {
        return this.eligibleOffer;
    }

    public final String getFormattedPriceDiff() {
        return this.formattedPriceDiff;
    }

    public final String getFreeTrialPeriod() {
        return this.freeTrialPeriod;
    }

    public final String getFreeTrialPeriodUnit() {
        return this.freeTrialPeriodUnit;
    }

    public final List<Offer> getOffers() {
        return this.offers;
    }

    public final String getPromoText() {
        return this.promoText;
    }

    public final String getStudentPriceForDisplay() {
        return this.studentPriceForDisplay;
    }

    public final String getStudentVerificationUrl() {
        return this.studentVerificationUrl;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        int iHashCode = this.offers.hashCode() * 31;
        String str = this.detailText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buttonText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.promoText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.freeTrialPeriodUnit;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.freeTrialPeriod;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UserInfo userInfo = this.userInfo;
        int iHashCode7 = (iHashCode6 + (userInfo == null ? 0 : userInfo.hashCode())) * 31;
        String str6 = this.studentPriceForDisplay;
        int iB = j.b((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.isStudentOfferIsYearly);
        String str7 = this.studentVerificationUrl;
        int iHashCode8 = (iB + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.eligibleOffer;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.formattedPriceDiff;
        return Boolean.hashCode(this.isEligibleForFreeTrial) + ((iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31);
    }

    public final boolean isEligibleForFreeTrial() {
        return this.isEligibleForFreeTrial;
    }

    public final boolean isStudentOfferIsYearly() {
        return this.isStudentOfferIsYearly;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setDetailText(String str) {
        this.detailText = str;
    }

    public final void setEligibleOffer(String str) {
        this.eligibleOffer = str;
    }

    public final void setFormattedPriceDiff(String str) {
        this.formattedPriceDiff = str;
    }

    public final void setFreeTrialPeriod(String str) {
        this.freeTrialPeriod = str;
    }

    public final void setFreeTrialPeriodUnit(String str) {
        this.freeTrialPeriodUnit = str;
    }

    public final void setOffers(List<Offer> list) {
        l.g(list, "<set-?>");
        this.offers = list;
    }

    public final void setPromoText(String str) {
        this.promoText = str;
    }

    public final void setStudentOfferIsYearly(boolean z10) {
        this.isStudentOfferIsYearly = z10;
    }

    public final void setStudentPriceForDisplay(String str) {
        this.studentPriceForDisplay = str;
    }

    public final void setStudentVerificationUrl(String str) {
        this.studentVerificationUrl = str;
    }

    public final void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public String toString() {
        List<Offer> list = this.offers;
        String str = this.detailText;
        String str2 = this.buttonText;
        String str3 = this.promoText;
        String str4 = this.freeTrialPeriodUnit;
        String str5 = this.freeTrialPeriod;
        UserInfo userInfo = this.userInfo;
        String str6 = this.studentPriceForDisplay;
        boolean z10 = this.isStudentOfferIsYearly;
        String str7 = this.studentVerificationUrl;
        String str8 = this.eligibleOffer;
        String str9 = this.formattedPriceDiff;
        boolean z11 = this.isEligibleForFreeTrial;
        StringBuilder sb2 = new StringBuilder("SubscriptionOffers(offers=");
        sb2.append(list);
        sb2.append(", detailText=");
        sb2.append(str);
        sb2.append(", buttonText=");
        A.c(sb2, str2, ", promoText=", str3, ", freeTrialPeriodUnit=");
        A.c(sb2, str4, ", freeTrialPeriod=", str5, ", userInfo=");
        sb2.append(userInfo);
        sb2.append(", studentPriceForDisplay=");
        sb2.append(str6);
        sb2.append(", isStudentOfferIsYearly=");
        sb2.append(z10);
        sb2.append(", studentVerificationUrl=");
        sb2.append(str7);
        sb2.append(", eligibleOffer=");
        A.c(sb2, str8, ", formattedPriceDiff=", str9, ", isEligibleForFreeTrial=");
        return C1340h.b(sb2, z11, ")");
    }

    public /* synthetic */ SubscriptionOffers(int i10, List list, String str, String str2, String str3, String str4, String str5, String str6, boolean z10, String str7, String str8, String str9, k0 k0Var) {
        this.offers = (i10 & 1) == 0 ? x.f36258a : list;
        if ((i10 & 2) == 0) {
            this.detailText = null;
        } else {
            this.detailText = str;
        }
        if ((i10 & 4) == 0) {
            this.buttonText = null;
        } else {
            this.buttonText = str2;
        }
        if ((i10 & 8) == 0) {
            this.promoText = null;
        } else {
            this.promoText = str3;
        }
        if ((i10 & 16) == 0) {
            this.freeTrialPeriodUnit = null;
        } else {
            this.freeTrialPeriodUnit = str4;
        }
        if ((i10 & 32) == 0) {
            this.freeTrialPeriod = null;
        } else {
            this.freeTrialPeriod = str5;
        }
        this.userInfo = null;
        if ((i10 & 64) == 0) {
            this.studentPriceForDisplay = null;
        } else {
            this.studentPriceForDisplay = str6;
        }
        if ((i10 & 128) == 0) {
            this.isStudentOfferIsYearly = false;
        } else {
            this.isStudentOfferIsYearly = z10;
        }
        if ((i10 & 256) == 0) {
            this.studentVerificationUrl = null;
        } else {
            this.studentVerificationUrl = str7;
        }
        if ((i10 & 512) == 0) {
            this.eligibleOffer = null;
        } else {
            this.eligibleOffer = str8;
        }
        if ((i10 & 1024) == 0) {
            this.formattedPriceDiff = null;
        } else {
            this.formattedPriceDiff = str9;
        }
        this.isEligibleForFreeTrial = true;
    }

    public SubscriptionOffers(List<Offer> offers, String str, String str2, String str3, String str4, String str5, UserInfo userInfo, String str6, boolean z10, String str7, String str8, String str9, boolean z11) {
        l.g(offers, "offers");
        this.offers = offers;
        this.detailText = str;
        this.buttonText = str2;
        this.promoText = str3;
        this.freeTrialPeriodUnit = str4;
        this.freeTrialPeriod = str5;
        this.userInfo = userInfo;
        this.studentPriceForDisplay = str6;
        this.isStudentOfferIsYearly = z10;
        this.studentVerificationUrl = str7;
        this.eligibleOffer = str8;
        this.formattedPriceDiff = str9;
        this.isEligibleForFreeTrial = z11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SubscriptionOffers(List list, String str, String str2, String str3, String str4, String str5, UserInfo userInfo, String str6, boolean z10, String str7, String str8, String str9, boolean z11, int i10, C5263g c5263g) {
        boolean zIsEligibleForFreeTrial;
        list = (i10 & 1) != 0 ? x.f36258a : list;
        String str10 = (i10 & 2) != 0 ? null : str;
        String str11 = (i10 & 4) != 0 ? null : str2;
        String str12 = (i10 & 8) != 0 ? null : str3;
        String str13 = (i10 & 16) != 0 ? null : str4;
        String str14 = (i10 & 32) != 0 ? null : str5;
        UserInfo userInfo2 = (i10 & 64) != 0 ? null : userInfo;
        String str15 = (i10 & 128) != 0 ? null : str6;
        boolean z12 = (i10 & 256) != 0 ? false : z10;
        String str16 = (i10 & 512) != 0 ? null : str7;
        String str17 = (i10 & 1024) != 0 ? null : str8;
        String str18 = (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0 ? str9 : null;
        if ((i10 & 4096) != 0) {
            zIsEligibleForFreeTrial = userInfo2 != null ? userInfo2.isEligibleForFreeTrial() : true;
        } else {
            zIsEligibleForFreeTrial = z11;
        }
        this((List<Offer>) list, str10, str11, str12, str13, str14, userInfo2, str15, z12, str16, str17, str18, zIsEligibleForFreeTrial);
    }

    public static /* synthetic */ void getUserInfo$annotations() {
    }

    public static /* synthetic */ void isEligibleForFreeTrial$annotations() {
    }
}
