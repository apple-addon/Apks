package com.apple.android.music.mediaapi.models.internals;

import bi.C10085x;
import ck.C10375a;
import com.apple.android.music.commerce.model.UserInfo;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0349b;
import p118F9.C1364j;
import p134G4.C1505A;
import p195J3.C2501h;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18808c;
import p660gk.C18812g;
import p660gk.C18824s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b(\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0002_`B¥\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015B\u008f\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0010\u0010&\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJ\u0010\u0010+\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b+\u0010'J®\u0001\u0010,\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b.\u0010\u001eJ\u0010\u0010/\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103J'\u0010<\u001a\u0002092\u0006\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b:\u0010;R*\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010\u001c\"\u0004\b?\u0010@R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010A\u001a\u0004\bB\u0010\u001e\"\u0004\bC\u0010DR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010A\u001a\u0004\bE\u0010\u001e\"\u0004\bF\u0010DR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010A\u001a\u0004\bG\u0010\u001e\"\u0004\bH\u0010DR$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010A\u001a\u0004\bI\u0010\u001e\"\u0004\bJ\u0010DR$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010A\u001a\u0004\bK\u0010\u001e\"\u0004\bL\u0010DR*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010M\u0012\u0004\bQ\u0010R\u001a\u0004\bN\u0010$\"\u0004\bO\u0010PR$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010A\u001a\u0004\bS\u0010\u001e\"\u0004\bT\u0010DR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010U\u001a\u0004\b\u000f\u0010'\"\u0004\bV\u0010WR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010A\u001a\u0004\bX\u0010\u001e\"\u0004\bY\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010A\u001a\u0004\bZ\u0010\u001e\"\u0004\b[\u0010DR$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010A\u001a\u0004\b\\\u0010\u001e\"\u0004\b]\u0010DR \u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010U\u0012\u0004\b^\u0010R\u001a\u0004\b\u0013\u0010'¨\u0006a"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offers", "", "detailText", "buttonText", "promoText", "freeTrialPeriodUnit", "freeTrialPeriod", "Lcom/apple/android/music/commerce/model/UserInfo;", "userInfo", "studentPriceForDisplay", "", "isStudentOfferIsYearly", "studentVerificationUrl", "eligibleOffer", "formattedPriceDiff", "isEligibleForFreeTrial", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Lcom/apple/android/music/commerce/model/UserInfo;", "component8", "component9", "()Z", "component10", "component11", "component12", "component13", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getOffers", "setOffers", "(Ljava/util/List;)V", "Ljava/lang/String;", "getDetailText", "setDetailText", "(Ljava/lang/String;)V", "getButtonText", "setButtonText", "getPromoText", "setPromoText", "getFreeTrialPeriodUnit", "setFreeTrialPeriodUnit", "getFreeTrialPeriod", "setFreeTrialPeriod", "Lcom/apple/android/music/commerce/model/UserInfo;", "getUserInfo", "setUserInfo", "(Lcom/apple/android/music/commerce/model/UserInfo;)V", "getUserInfo$annotations", "()V", "getStudentPriceForDisplay", "setStudentPriceForDisplay", "Z", "setStudentOfferIsYearly", "(Z)V", "getStudentVerificationUrl", "setStudentVerificationUrl", "getEligibleOffer", "setEligibleOffer", "getFormattedPriceDiff", "setFormattedPriceDiff", "isEligibleForFreeTrial$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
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
    private static final InterfaceC10091c<Object>[] $childSerializers = {new C18545e(C10375a.m14870b(Offer$$serializer.INSTANCE)), null, null, null, null, null, null, null, null, null, null};
    private static final AbstractC18808c json = C18824s.m25077a(new C0349b(10));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "toSubscriptionoffers", "(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "Lbk/c;", "serializer", "()Lbk/c;", "Lgk/c;", "json", "Lgk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<SubscriptionOffers> serializer() {
            return SubscriptionOffers$$serializer.INSTANCE;
        }

        public final SubscriptionOffers toSubscriptionoffers(Response response) {
            C19981l.m26525g(response, "<this>");
            AbstractC18808c abstractC18808c = SubscriptionOffers.json;
            String strBodyAsString = response.bodyAsString();
            abstractC18808c.getClass();
            return (SubscriptionOffers) abstractC18808c.m25051b(SubscriptionOffers.INSTANCE.serializer(), strBodyAsString);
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
        return subscriptionOffers.copy(list, (i10 & 2) != 0 ? subscriptionOffers.detailText : str, (i10 & 4) != 0 ? subscriptionOffers.buttonText : str2, (i10 & 8) != 0 ? subscriptionOffers.promoText : str3, (i10 & 16) != 0 ? subscriptionOffers.freeTrialPeriodUnit : str4, (i10 & 32) != 0 ? subscriptionOffers.freeTrialPeriod : str5, (i10 & 64) != 0 ? subscriptionOffers.userInfo : userInfo, (i10 & 128) != 0 ? subscriptionOffers.studentPriceForDisplay : str6, (i10 & 256) != 0 ? subscriptionOffers.isStudentOfferIsYearly : z10, (i10 & 512) != 0 ? subscriptionOffers.studentVerificationUrl : str7, (i10 & 1024) != 0 ? subscriptionOffers.eligibleOffer : str8, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? subscriptionOffers.formattedPriceDiff : str9, (i10 & 4096) != 0 ? subscriptionOffers.isEligibleForFreeTrial : z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        Json.f60476g = true;
        Json.f60473d = true;
        return Unit.f64582a;
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(SubscriptionOffers self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.offers, C10085x.f36819a)) {
            output.mo3458v(serialDesc, 0, interfaceC10091cArr[0], self.offers);
        }
        if (output.mo24452u0(serialDesc) || self.detailText != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.detailText);
        }
        if (output.mo24452u0(serialDesc) || self.buttonText != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.buttonText);
        }
        if (output.mo24452u0(serialDesc) || self.promoText != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.promoText);
        }
        if (output.mo24452u0(serialDesc) || self.freeTrialPeriodUnit != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.freeTrialPeriodUnit);
        }
        if (output.mo24452u0(serialDesc) || self.freeTrialPeriod != null) {
            output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.freeTrialPeriod);
        }
        if (output.mo24452u0(serialDesc) || self.studentPriceForDisplay != null) {
            output.mo3434Z(serialDesc, 6, C18566o0.f59891a, self.studentPriceForDisplay);
        }
        if (output.mo24452u0(serialDesc) || self.isStudentOfferIsYearly) {
            output.mo3462y(serialDesc, 7, self.isStudentOfferIsYearly);
        }
        if (output.mo24452u0(serialDesc) || self.studentVerificationUrl != null) {
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.studentVerificationUrl);
        }
        if (output.mo24452u0(serialDesc) || self.eligibleOffer != null) {
            output.mo3434Z(serialDesc, 9, C18566o0.f59891a, self.eligibleOffer);
        }
        if (!output.mo24452u0(serialDesc) && self.formattedPriceDiff == null) {
            return;
        }
        output.mo3434Z(serialDesc, 10, C18566o0.f59891a, self.formattedPriceDiff);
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
        C19981l.m26525g(offers, "offers");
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
        return C19981l.m26521c(this.offers, subscriptionOffers.offers) && C19981l.m26521c(this.detailText, subscriptionOffers.detailText) && C19981l.m26521c(this.buttonText, subscriptionOffers.buttonText) && C19981l.m26521c(this.promoText, subscriptionOffers.promoText) && C19981l.m26521c(this.freeTrialPeriodUnit, subscriptionOffers.freeTrialPeriodUnit) && C19981l.m26521c(this.freeTrialPeriod, subscriptionOffers.freeTrialPeriod) && C19981l.m26521c(this.userInfo, subscriptionOffers.userInfo) && C19981l.m26521c(this.studentPriceForDisplay, subscriptionOffers.studentPriceForDisplay) && this.isStudentOfferIsYearly == subscriptionOffers.isStudentOfferIsYearly && C19981l.m26521c(this.studentVerificationUrl, subscriptionOffers.studentVerificationUrl) && C19981l.m26521c(this.eligibleOffer, subscriptionOffers.eligibleOffer) && C19981l.m26521c(this.formattedPriceDiff, subscriptionOffers.formattedPriceDiff) && this.isEligibleForFreeTrial == subscriptionOffers.isEligibleForFreeTrial;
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
        int iM2296b = C1364j.m2296b((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.isStudentOfferIsYearly);
        String str7 = this.studentVerificationUrl;
        int iHashCode8 = (iM2296b + (str7 == null ? 0 : str7.hashCode())) * 31;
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
        C19981l.m26525g(list, "<set-?>");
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
        C1505A.m2596c(sb2, str2, ", promoText=", str3, ", freeTrialPeriodUnit=");
        C1505A.m2596c(sb2, str4, ", freeTrialPeriod=", str5, ", userInfo=");
        sb2.append(userInfo);
        sb2.append(", studentPriceForDisplay=");
        sb2.append(str6);
        sb2.append(", isStudentOfferIsYearly=");
        sb2.append(z10);
        sb2.append(", studentVerificationUrl=");
        sb2.append(str7);
        sb2.append(", eligibleOffer=");
        C1505A.m2596c(sb2, str8, ", formattedPriceDiff=", str9, ", isEligibleForFreeTrial=");
        return C2501h.m3991b(sb2, z11, ")");
    }

    public /* synthetic */ SubscriptionOffers(int i10, List list, String str, String str2, String str3, String str4, String str5, String str6, boolean z10, String str7, String str8, String str9, C18558k0 c18558k0) {
        this.offers = (i10 & 1) == 0 ? C10085x.f36819a : list;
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
        C19981l.m26525g(offers, "offers");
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
    public /* synthetic */ SubscriptionOffers(List list, String str, String str2, String str3, String str4, String str5, UserInfo userInfo, String str6, boolean z10, String str7, String str8, String str9, boolean z11, int i10, C19976g c19976g) {
        boolean zIsEligibleForFreeTrial;
        list = (i10 & 1) != 0 ? C10085x.f36819a : list;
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
        String str18 = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0 ? str9 : null;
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
