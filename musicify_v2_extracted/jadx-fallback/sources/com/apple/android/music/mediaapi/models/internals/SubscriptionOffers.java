package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b(\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0002_`B¥\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015B\u008f\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0010\u0010&\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJ\u0010\u0010+\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b+\u0010'J®\u0001\u0010,\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b.\u0010\u001eJ\u0010\u0010/\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103J'\u0010<\u001a\u0002092\u0006\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b:\u0010;R*\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010\u001c\"\u0004\b?\u0010@R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010A\u001a\u0004\bB\u0010\u001e\"\u0004\bC\u0010DR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010A\u001a\u0004\bE\u0010\u001e\"\u0004\bF\u0010DR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010A\u001a\u0004\bG\u0010\u001e\"\u0004\bH\u0010DR$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010A\u001a\u0004\bI\u0010\u001e\"\u0004\bJ\u0010DR$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010A\u001a\u0004\bK\u0010\u001e\"\u0004\bL\u0010DR*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010M\u0012\u0004\bQ\u0010R\u001a\u0004\bN\u0010$\"\u0004\bO\u0010PR$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010A\u001a\u0004\bS\u0010\u001e\"\u0004\bT\u0010DR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010U\u001a\u0004\b\u000f\u0010'\"\u0004\bV\u0010WR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010A\u001a\u0004\bX\u0010\u001e\"\u0004\bY\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010A\u001a\u0004\bZ\u0010\u001e\"\u0004\b[\u0010DR$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010A\u001a\u0004\b\\\u0010\u001e\"\u0004\b]\u0010DR \u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010U\u0012\u0004\b^\u0010R\u001a\u0004\b\u0013\u0010'¨\u0006a"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offers", "", "detailText", "buttonText", "promoText", "freeTrialPeriodUnit", "freeTrialPeriod", "Lcom/apple/android/music/commerce/model/UserInfo;", "userInfo", "studentPriceForDisplay", "", "isStudentOfferIsYearly", "studentVerificationUrl", "eligibleOffer", "formattedPriceDiff", "isEligibleForFreeTrial", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Lcom/apple/android/music/commerce/model/UserInfo;", "component8", "component9", "()Z", "component10", "component11", "component12", "component13", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getOffers", "setOffers", "(Ljava/util/List;)V", "Ljava/lang/String;", "getDetailText", "setDetailText", "(Ljava/lang/String;)V", "getButtonText", "setButtonText", "getPromoText", "setPromoText", "getFreeTrialPeriodUnit", "setFreeTrialPeriodUnit", "getFreeTrialPeriod", "setFreeTrialPeriod", "Lcom/apple/android/music/commerce/model/UserInfo;", "getUserInfo", "setUserInfo", "(Lcom/apple/android/music/commerce/model/UserInfo;)V", "getUserInfo$annotations", "()V", "getStudentPriceForDisplay", "setStudentPriceForDisplay", "Z", "setStudentOfferIsYearly", "(Z)V", "getStudentVerificationUrl", "setStudentVerificationUrl", "getEligibleOffer", "setEligibleOffer", "getFormattedPriceDiff", "setFormattedPriceDiff", "isEligibleForFreeTrial$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class SubscriptionOffers {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.Companion Companion = null;
    private static final gk.AbstractC5005c json = null;
    private java.lang.String buttonText;
    private java.lang.String detailText;
    private java.lang.String eligibleOffer;
    private java.lang.String formattedPriceDiff;
    private java.lang.String freeTrialPeriod;
    private java.lang.String freeTrialPeriodUnit;
    private final boolean isEligibleForFreeTrial;
    private boolean isStudentOfferIsYearly;
    private java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> offers;
    private java.lang.String promoText;
    private java.lang.String studentPriceForDisplay;
    private java.lang.String studentVerificationUrl;
    private com.apple.android.music.commerce.model.UserInfo userInfo;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "toSubscriptionoffers", "(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;", "Lbk/c;", "serializer", "()Lbk/c;", "Lgk/c;", "json", "Lgk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.SubscriptionOffers> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SubscriptionOffers$$serializer.INSTANCE
                return r0
        }

        public final com.apple.android.music.mediaapi.models.internals.SubscriptionOffers toSubscriptionoffers(com.apple.android.music.storeapi.modelprivate.Response r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                gk.c r1 = com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.access$getJson$cp()
                java.lang.String r2 = r2.bodyAsString()
                r1.getClass()
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers$Companion r0 = com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.Companion
                bk.c r0 = r0.serializer()
                java.lang.Object r1 = r1.b(r0, r2)
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r1 = (com.apple.android.music.mediaapi.models.internals.SubscriptionOffers) r1
                return r1
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers$Companion r0 = new com.apple.android.music.mediaapi.models.internals.SubscriptionOffers$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.mediaapi.models.internals.Offer$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Offer$$serializer.INSTANCE
            bk.c r2 = p066ck.a.b(r2)
            r0.<init>(r2)
            r2 = 11
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            r0 = 2
            r2[r0] = r1
            r0 = 3
            r2[r0] = r1
            r0 = 4
            r2[r0] = r1
            r0 = 5
            r2[r0] = r1
            r0 = 6
            r2[r0] = r1
            r0 = 7
            r2[r0] = r1
            r0 = 8
            r2[r0] = r1
            r0 = 9
            r2[r0] = r1
            r0 = 10
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.$childSerializers = r2
            Bc.b r1 = new Bc.b
            r1.<init>(r0)
            gk.r r0 = gk.s.a(r1)
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.json = r0
            return
    }

    public SubscriptionOffers() {
            r16 = this;
            r14 = 8191(0x1fff, float:1.1478E-41)
            r15 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r0 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public /* synthetic */ SubscriptionOffers(int r1, java.util.List r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, fk.k0 r13) {
            r0 = this;
            r0.<init>()
            r13 = r1 & 1
            if (r13 != 0) goto L9
            bi.x r2 = p042bi.x.f36258a
        L9:
            r0.offers = r2
            r2 = r1 & 2
            r13 = 0
            if (r2 != 0) goto L13
            r0.detailText = r13
            goto L15
        L13:
            r0.detailText = r3
        L15:
            r2 = r1 & 4
            if (r2 != 0) goto L1c
            r0.buttonText = r13
            goto L1e
        L1c:
            r0.buttonText = r4
        L1e:
            r2 = r1 & 8
            if (r2 != 0) goto L25
            r0.promoText = r13
            goto L27
        L25:
            r0.promoText = r5
        L27:
            r2 = r1 & 16
            if (r2 != 0) goto L2e
            r0.freeTrialPeriodUnit = r13
            goto L30
        L2e:
            r0.freeTrialPeriodUnit = r6
        L30:
            r2 = r1 & 32
            if (r2 != 0) goto L37
            r0.freeTrialPeriod = r13
            goto L39
        L37:
            r0.freeTrialPeriod = r7
        L39:
            r0.userInfo = r13
            r2 = r1 & 64
            if (r2 != 0) goto L42
            r0.studentPriceForDisplay = r13
            goto L44
        L42:
            r0.studentPriceForDisplay = r8
        L44:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 != 0) goto L4c
            r2 = 0
            r0.isStudentOfferIsYearly = r2
            goto L4e
        L4c:
            r0.isStudentOfferIsYearly = r9
        L4e:
            r2 = r1 & 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L55
            r0.studentVerificationUrl = r13
            goto L57
        L55:
            r0.studentVerificationUrl = r10
        L57:
            r2 = r1 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L5e
            r0.eligibleOffer = r13
            goto L60
        L5e:
            r0.eligibleOffer = r11
        L60:
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 != 0) goto L67
            r0.formattedPriceDiff = r13
            goto L69
        L67:
            r0.formattedPriceDiff = r12
        L69:
            r1 = 1
            r0.isEligibleForFreeTrial = r1
            return
    }

    public SubscriptionOffers(java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, com.apple.android.music.commerce.model.UserInfo r8, java.lang.String r9, boolean r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, boolean r14) {
            r1 = this;
            java.lang.String r0 = "offers"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.offers = r2
            r1.detailText = r3
            r1.buttonText = r4
            r1.promoText = r5
            r1.freeTrialPeriodUnit = r6
            r1.freeTrialPeriod = r7
            r1.userInfo = r8
            r1.studentPriceForDisplay = r9
            r1.isStudentOfferIsYearly = r10
            r1.studentVerificationUrl = r11
            r1.eligibleOffer = r12
            r1.formattedPriceDiff = r13
            r1.isEligibleForFreeTrial = r14
            return
    }

    public /* synthetic */ SubscriptionOffers(java.util.List r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, com.apple.android.music.commerce.model.UserInfo r20, java.lang.String r21, boolean r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, boolean r26, int r27, kotlin.jvm.internal.C5263g r28) {
            r13 = this;
            r0 = r27
            r1 = r0 & 1
            if (r1 == 0) goto L8
            bi.x r14 = p042bi.x.f36258a
        L8:
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto Lf
            r1 = r2
            goto L10
        Lf:
            r1 = r15
        L10:
            r3 = r0 & 4
            if (r3 == 0) goto L16
            r3 = r2
            goto L18
        L16:
            r3 = r16
        L18:
            r4 = r0 & 8
            if (r4 == 0) goto L1e
            r4 = r2
            goto L20
        L1e:
            r4 = r17
        L20:
            r5 = r0 & 16
            if (r5 == 0) goto L26
            r5 = r2
            goto L28
        L26:
            r5 = r18
        L28:
            r6 = r0 & 32
            if (r6 == 0) goto L2e
            r6 = r2
            goto L30
        L2e:
            r6 = r19
        L30:
            r7 = r0 & 64
            if (r7 == 0) goto L36
            r7 = r2
            goto L38
        L36:
            r7 = r20
        L38:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L3e
            r8 = r2
            goto L40
        L3e:
            r8 = r21
        L40:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L46
            r9 = 0
            goto L48
        L46:
            r9 = r22
        L48:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L4e
            r10 = r2
            goto L50
        L4e:
            r10 = r23
        L50:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L56
            r11 = r2
            goto L58
        L56:
            r11 = r24
        L58:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L5d
            goto L5f
        L5d:
            r2 = r25
        L5f:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L87
            if (r7 == 0) goto L6a
            boolean r0 = r7.isEligibleForFreeTrial()
            goto L6b
        L6a:
            r0 = 1
        L6b:
            r28 = r0
        L6d:
            r15 = r13
            r16 = r14
            r17 = r1
            r27 = r2
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            goto L8a
        L87:
            r28 = r26
            goto L6d
        L8a:
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = json$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.$childSerializers
            return r0
    }

    public static final /* synthetic */ gk.AbstractC5005c access$getJson$cp() {
            gk.c r0 = com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.json
            return r0
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.internals.SubscriptionOffers copy$default(com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r12, java.util.List r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, com.apple.android.music.commerce.model.UserInfo r19, java.lang.String r20, boolean r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, boolean r25, int r26, java.lang.Object r27) {
            r0 = r26
            r1 = r0 & 1
            if (r1 == 0) goto L8
            java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r13 = r12.offers
        L8:
            r1 = r0 & 2
            if (r1 == 0) goto Lf
            java.lang.String r1 = r12.detailText
            goto L10
        Lf:
            r1 = r14
        L10:
            r2 = r0 & 4
            if (r2 == 0) goto L17
            java.lang.String r2 = r12.buttonText
            goto L18
        L17:
            r2 = r15
        L18:
            r3 = r0 & 8
            if (r3 == 0) goto L1f
            java.lang.String r3 = r12.promoText
            goto L21
        L1f:
            r3 = r16
        L21:
            r4 = r0 & 16
            if (r4 == 0) goto L28
            java.lang.String r4 = r12.freeTrialPeriodUnit
            goto L2a
        L28:
            r4 = r17
        L2a:
            r5 = r0 & 32
            if (r5 == 0) goto L31
            java.lang.String r5 = r12.freeTrialPeriod
            goto L33
        L31:
            r5 = r18
        L33:
            r6 = r0 & 64
            if (r6 == 0) goto L3a
            com.apple.android.music.commerce.model.UserInfo r6 = r12.userInfo
            goto L3c
        L3a:
            r6 = r19
        L3c:
            r7 = r0 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L43
            java.lang.String r7 = r12.studentPriceForDisplay
            goto L45
        L43:
            r7 = r20
        L45:
            r8 = r0 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L4c
            boolean r8 = r12.isStudentOfferIsYearly
            goto L4e
        L4c:
            r8 = r21
        L4e:
            r9 = r0 & 512(0x200, float:7.17E-43)
            if (r9 == 0) goto L55
            java.lang.String r9 = r12.studentVerificationUrl
            goto L57
        L55:
            r9 = r22
        L57:
            r10 = r0 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L5e
            java.lang.String r10 = r12.eligibleOffer
            goto L60
        L5e:
            r10 = r23
        L60:
            r11 = r0 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L67
            java.lang.String r11 = r12.formattedPriceDiff
            goto L69
        L67:
            r11 = r24
        L69:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L8a
            boolean r0 = r12.isEligibleForFreeTrial
            r27 = r0
        L71:
            r14 = r12
            r15 = r13
            r16 = r1
            r17 = r2
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            goto L8d
        L8a:
            r27 = r25
            goto L71
        L8d:
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r12 = r14.copy(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return r12
    }

    public static /* synthetic */ void getUserInfo$annotations() {
            return
    }

    public static /* synthetic */ void isEligibleForFreeTrial$annotations() {
            return
    }

    private static final kotlin.Unit json$lambda$0(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58912c = r0
            r1.f58916g = r0
            r1.f58913d = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r3, ek.b r4, p088dk.e r5) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.$childSerializers
            boolean r1 = r4.u0(r5)
            if (r1 == 0) goto L9
            goto L13
        L9:
            java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r1 = r3.offers
            bi.x r2 = p042bi.x.f36258a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L1b
        L13:
            r1 = 0
            r0 = r0[r1]
            java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r2 = r3.offers
            r4.v(r5, r1, r0, r2)
        L1b:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L22
            goto L26
        L22:
            java.lang.String r0 = r3.detailText
            if (r0 == 0) goto L2e
        L26:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.detailText
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L2e:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L35
            goto L39
        L35:
            java.lang.String r0 = r3.buttonText
            if (r0 == 0) goto L41
        L39:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.buttonText
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L41:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L48
            goto L4c
        L48:
            java.lang.String r0 = r3.promoText
            if (r0 == 0) goto L54
        L4c:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.promoText
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L54:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L5b
            goto L5f
        L5b:
            java.lang.String r0 = r3.freeTrialPeriodUnit
            if (r0 == 0) goto L67
        L5f:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.freeTrialPeriodUnit
            r2 = 4
            r4.Z(r5, r2, r0, r1)
        L67:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L6e
            goto L72
        L6e:
            java.lang.String r0 = r3.freeTrialPeriod
            if (r0 == 0) goto L7a
        L72:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.freeTrialPeriod
            r2 = 5
            r4.Z(r5, r2, r0, r1)
        L7a:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L81
            goto L85
        L81:
            java.lang.String r0 = r3.studentPriceForDisplay
            if (r0 == 0) goto L8d
        L85:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.studentPriceForDisplay
            r2 = 6
            r4.Z(r5, r2, r0, r1)
        L8d:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L94
            goto L98
        L94:
            boolean r0 = r3.isStudentOfferIsYearly
            if (r0 == 0) goto L9e
        L98:
            boolean r0 = r3.isStudentOfferIsYearly
            r1 = 7
            r4.y(r5, r1, r0)
        L9e:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto La5
            goto La9
        La5:
            java.lang.String r0 = r3.studentVerificationUrl
            if (r0 == 0) goto Lb2
        La9:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.studentVerificationUrl
            r2 = 8
            r4.Z(r5, r2, r0, r1)
        Lb2:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lb9
            goto Lbd
        Lb9:
            java.lang.String r0 = r3.eligibleOffer
            if (r0 == 0) goto Lc6
        Lbd:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.eligibleOffer
            r2 = 9
            r4.Z(r5, r2, r0, r1)
        Lc6:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lcd
            goto Ld1
        Lcd:
            java.lang.String r0 = r3.formattedPriceDiff
            if (r0 == 0) goto Lda
        Ld1:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.formattedPriceDiff
            r1 = 10
            r4.Z(r5, r1, r0, r3)
        Lda:
            return
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> component1() {
            r0 = this;
            java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r0 = r0.offers
            return r0
    }

    public final java.lang.String component10() {
            r0 = this;
            java.lang.String r0 = r0.studentVerificationUrl
            return r0
    }

    public final java.lang.String component11() {
            r0 = this;
            java.lang.String r0 = r0.eligibleOffer
            return r0
    }

    public final java.lang.String component12() {
            r0 = this;
            java.lang.String r0 = r0.formattedPriceDiff
            return r0
    }

    public final boolean component13() {
            r0 = this;
            boolean r0 = r0.isEligibleForFreeTrial
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.detailText
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.buttonText
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.promoText
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.freeTrialPeriodUnit
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.freeTrialPeriod
            return r0
    }

    public final com.apple.android.music.commerce.model.UserInfo component7() {
            r0 = this;
            com.apple.android.music.commerce.model.UserInfo r0 = r0.userInfo
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.studentPriceForDisplay
            return r0
    }

    public final boolean component9() {
            r0 = this;
            boolean r0 = r0.isStudentOfferIsYearly
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SubscriptionOffers copy(java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, com.apple.android.music.commerce.model.UserInfo r21, java.lang.String r22, boolean r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, boolean r27) {
            r14 = this;
            java.lang.String r14 = "offers"
            kotlin.jvm.internal.l.g(r15, r14)
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r0 = new com.apple.android.music.mediaapi.models.internals.SubscriptionOffers
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r11 = r25
            r12 = r26
            r13 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.internals.SubscriptionOffers
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r5 = (com.apple.android.music.mediaapi.models.internals.SubscriptionOffers) r5
            java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r1 = r4.offers
            java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r3 = r5.offers
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.detailText
            java.lang.String r3 = r5.detailText
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.buttonText
            java.lang.String r3 = r5.buttonText
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.promoText
            java.lang.String r3 = r5.promoText
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.freeTrialPeriodUnit
            java.lang.String r3 = r5.freeTrialPeriodUnit
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.freeTrialPeriod
            java.lang.String r3 = r5.freeTrialPeriod
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            com.apple.android.music.commerce.model.UserInfo r1 = r4.userInfo
            com.apple.android.music.commerce.model.UserInfo r3 = r5.userInfo
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r1 = r4.studentPriceForDisplay
            java.lang.String r3 = r5.studentPriceForDisplay
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            boolean r1 = r4.isStudentOfferIsYearly
            boolean r3 = r5.isStudentOfferIsYearly
            if (r1 == r3) goto L6b
            return r2
        L6b:
            java.lang.String r1 = r4.studentVerificationUrl
            java.lang.String r3 = r5.studentVerificationUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L76
            return r2
        L76:
            java.lang.String r1 = r4.eligibleOffer
            java.lang.String r3 = r5.eligibleOffer
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L81
            return r2
        L81:
            java.lang.String r1 = r4.formattedPriceDiff
            java.lang.String r3 = r5.formattedPriceDiff
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L8c
            return r2
        L8c:
            boolean r4 = r4.isEligibleForFreeTrial
            boolean r5 = r5.isEligibleForFreeTrial
            if (r4 == r5) goto L93
            return r2
        L93:
            return r0
    }

    public final java.lang.String getButtonText() {
            r0 = this;
            java.lang.String r0 = r0.buttonText
            return r0
    }

    public final java.lang.String getDetailText() {
            r0 = this;
            java.lang.String r0 = r0.detailText
            return r0
    }

    public final java.lang.String getEligibleOffer() {
            r0 = this;
            java.lang.String r0 = r0.eligibleOffer
            return r0
    }

    public final java.lang.String getFormattedPriceDiff() {
            r0 = this;
            java.lang.String r0 = r0.formattedPriceDiff
            return r0
    }

    public final java.lang.String getFreeTrialPeriod() {
            r0 = this;
            java.lang.String r0 = r0.freeTrialPeriod
            return r0
    }

    public final java.lang.String getFreeTrialPeriodUnit() {
            r0 = this;
            java.lang.String r0 = r0.freeTrialPeriodUnit
            return r0
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> getOffers() {
            r0 = this;
            java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r0 = r0.offers
            return r0
    }

    public final java.lang.String getPromoText() {
            r0 = this;
            java.lang.String r0 = r0.promoText
            return r0
    }

    public final java.lang.String getStudentPriceForDisplay() {
            r0 = this;
            java.lang.String r0 = r0.studentPriceForDisplay
            return r0
    }

    public final java.lang.String getStudentVerificationUrl() {
            r0 = this;
            java.lang.String r0 = r0.studentVerificationUrl
            return r0
    }

    public final com.apple.android.music.commerce.model.UserInfo getUserInfo() {
            r0 = this;
            com.apple.android.music.commerce.model.UserInfo r0 = r0.userInfo
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r0 = r4.offers
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.detailText
            r3 = 0
            if (r2 != 0) goto L10
            r2 = r3
            goto L14
        L10:
            int r2 = r2.hashCode()
        L14:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.buttonText
            if (r2 != 0) goto L1c
            r2 = r3
            goto L20
        L1c:
            int r2 = r2.hashCode()
        L20:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.promoText
            if (r2 != 0) goto L28
            r2 = r3
            goto L2c
        L28:
            int r2 = r2.hashCode()
        L2c:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.freeTrialPeriodUnit
            if (r2 != 0) goto L34
            r2 = r3
            goto L38
        L34:
            int r2 = r2.hashCode()
        L38:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.freeTrialPeriod
            if (r2 != 0) goto L40
            r2 = r3
            goto L44
        L40:
            int r2 = r2.hashCode()
        L44:
            int r0 = r0 + r2
            int r0 = r0 * r1
            com.apple.android.music.commerce.model.UserInfo r2 = r4.userInfo
            if (r2 != 0) goto L4c
            r2 = r3
            goto L50
        L4c:
            int r2 = r2.hashCode()
        L50:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.studentPriceForDisplay
            if (r2 != 0) goto L58
            r2 = r3
            goto L5c
        L58:
            int r2 = r2.hashCode()
        L5c:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.isStudentOfferIsYearly
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r2 = r4.studentVerificationUrl
            if (r2 != 0) goto L6a
            r2 = r3
            goto L6e
        L6a:
            int r2 = r2.hashCode()
        L6e:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.eligibleOffer
            if (r2 != 0) goto L76
            r2 = r3
            goto L7a
        L76:
            int r2 = r2.hashCode()
        L7a:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.formattedPriceDiff
            if (r2 != 0) goto L81
            goto L85
        L81:
            int r3 = r2.hashCode()
        L85:
            int r0 = r0 + r3
            int r0 = r0 * r1
            boolean r4 = r4.isEligibleForFreeTrial
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final boolean isEligibleForFreeTrial() {
            r0 = this;
            boolean r0 = r0.isEligibleForFreeTrial
            return r0
    }

    public final boolean isStudentOfferIsYearly() {
            r0 = this;
            boolean r0 = r0.isStudentOfferIsYearly
            return r0
    }

    public final void setButtonText(java.lang.String r1) {
            r0 = this;
            r0.buttonText = r1
            return
    }

    public final void setDetailText(java.lang.String r1) {
            r0 = this;
            r0.detailText = r1
            return
    }

    public final void setEligibleOffer(java.lang.String r1) {
            r0 = this;
            r0.eligibleOffer = r1
            return
    }

    public final void setFormattedPriceDiff(java.lang.String r1) {
            r0 = this;
            r0.formattedPriceDiff = r1
            return
    }

    public final void setFreeTrialPeriod(java.lang.String r1) {
            r0 = this;
            r0.freeTrialPeriod = r1
            return
    }

    public final void setFreeTrialPeriodUnit(java.lang.String r1) {
            r0 = this;
            r0.freeTrialPeriodUnit = r1
            return
    }

    public final void setOffers(java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.offers = r2
            return
    }

    public final void setPromoText(java.lang.String r1) {
            r0 = this;
            r0.promoText = r1
            return
    }

    public final void setStudentOfferIsYearly(boolean r1) {
            r0 = this;
            r0.isStudentOfferIsYearly = r1
            return
    }

    public final void setStudentPriceForDisplay(java.lang.String r1) {
            r0 = this;
            r0.studentPriceForDisplay = r1
            return
    }

    public final void setStudentVerificationUrl(java.lang.String r1) {
            r0 = this;
            r0.studentVerificationUrl = r1
            return
    }

    public final void setUserInfo(com.apple.android.music.commerce.model.UserInfo r1) {
            r0 = this;
            r0.userInfo = r1
            return
    }

    public java.lang.String toString() {
            r14 = this;
            java.util.List<com.apple.android.music.mediaapi.models.internals.Offer> r0 = r14.offers
            java.lang.String r1 = r14.detailText
            java.lang.String r2 = r14.buttonText
            java.lang.String r3 = r14.promoText
            java.lang.String r4 = r14.freeTrialPeriodUnit
            java.lang.String r5 = r14.freeTrialPeriod
            com.apple.android.music.commerce.model.UserInfo r6 = r14.userInfo
            java.lang.String r7 = r14.studentPriceForDisplay
            boolean r8 = r14.isStudentOfferIsYearly
            java.lang.String r9 = r14.studentVerificationUrl
            java.lang.String r10 = r14.eligibleOffer
            java.lang.String r11 = r14.formattedPriceDiff
            boolean r14 = r14.isEligibleForFreeTrial
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "SubscriptionOffers(offers="
            r12.<init>(r13)
            r12.append(r0)
            java.lang.String r0 = ", detailText="
            r12.append(r0)
            r12.append(r1)
            java.lang.String r0 = ", buttonText="
            r12.append(r0)
            java.lang.String r0 = ", promoText="
            java.lang.String r1 = ", freeTrialPeriodUnit="
            G4.A.c(r12, r2, r0, r3, r1)
            java.lang.String r0 = ", freeTrialPeriod="
            java.lang.String r1 = ", userInfo="
            G4.A.c(r12, r4, r0, r5, r1)
            r12.append(r6)
            java.lang.String r0 = ", studentPriceForDisplay="
            r12.append(r0)
            r12.append(r7)
            java.lang.String r0 = ", isStudentOfferIsYearly="
            r12.append(r0)
            r12.append(r8)
            java.lang.String r0 = ", studentVerificationUrl="
            r12.append(r0)
            r12.append(r9)
            java.lang.String r0 = ", eligibleOffer="
            r12.append(r0)
            java.lang.String r0 = ", formattedPriceDiff="
            java.lang.String r1 = ", isEligibleForFreeTrial="
            G4.A.c(r12, r10, r0, r11, r1)
            java.lang.String r0 = ")"
            java.lang.String r14 = J3.C1340h.b(r12, r14, r0)
            return r14
    }
}
