package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b*\b\u0007\u0018\u0000 S2\u00020\u0001:\u0002STB¡\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 B\u0087\u0002\b\u0010\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b\u001f\u0010%J'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b2\u00101R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b3\u00101R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b4\u00101R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b5\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u00108R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b9\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b:\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b;\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b<\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b\u000f\u0010>R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\b\u0010\u0010>R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010B\u001a\u0004\bC\u0010DR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010/\u001a\u0004\bE\u00101\"\u0004\bF\u0010GR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010H\u001a\u0004\bI\u0010JR$\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010=\u001a\u0004\b\u0018\u0010>\"\u0004\bK\u0010LR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\bM\u00108R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010/\u001a\u0004\bN\u00101R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010/\u001a\u0004\bO\u00101R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010/\u001a\u0004\bP\u00101R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\bQ\u00101R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010/\u001a\u0004\bR\u00101¨\u0006U"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Offer;", "Ljava/io/Serializable;", "", "id", "buyParams", "type", "title", "kind", "", "price", "priceFormatted", "callToActionLabel", "url", "period", "", "isFamily", "isStudent", "", "serviceTypes", "", "durationInMilliseconds", "productCode", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "metrics", "isYearly", "introOfferPrice", "priceForDisplay", "freeTrialPeriod", "introOfferPriceForDisplay", "introOfferPeriod", "renewalPeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Offer;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getBuyParams", "getType", "getTitle", "getKind", "Ljava/lang/Float;", "getPrice", "()Ljava/lang/Float;", "getPriceFormatted", "getCallToActionLabel", "getUrl", "getPeriod", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "[Ljava/lang/String;", "getServiceTypes", "()[Ljava/lang/String;", "Ljava/lang/Long;", "getDurationInMilliseconds", "()Ljava/lang/Long;", "getProductCode", "setProductCode", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "getMetrics", "()Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "setYearly", "(Ljava/lang/Boolean;)V", "getIntroOfferPrice", "getPriceForDisplay", "getFreeTrialPeriod", "getIntroOfferPriceForDisplay", "getIntroOfferPeriod", "getRenewalPeriod", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Offer implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.Offer.Companion Companion = null;
    private final java.lang.String buyParams;
    private final java.lang.String callToActionLabel;
    private final java.lang.Long durationInMilliseconds;
    private final java.lang.String freeTrialPeriod;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f45363id;
    private final java.lang.String introOfferPeriod;
    private final java.lang.Float introOfferPrice;
    private final java.lang.String introOfferPriceForDisplay;
    private final java.lang.Boolean isFamily;
    private final java.lang.Boolean isStudent;
    private java.lang.Boolean isYearly;
    private final java.lang.String kind;
    private final com.apple.android.music.mediaapi.models.internals.Metrics metrics;
    private final java.lang.String period;
    private final java.lang.Float price;
    private final java.lang.String priceForDisplay;
    private final java.lang.String priceFormatted;
    private java.lang.String productCode;
    private final java.lang.String renewalPeriod;
    private final java.lang.String[] serviceTypes;
    private final java.lang.String title;
    private final java.lang.String type;
    private final java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "serializer", "()Lbk/c;", "OffersSerializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;", "Lbk/c;", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Map;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "Lgk/c;", "jsonWithSettings", "Lgk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class OffersSerializer implements p044bk.c<java.util.Map<java.lang.String, ? extends com.apple.android.music.mediaapi.models.internals.Offer>> {
            public static final com.apple.android.music.mediaapi.models.internals.Offer.Companion.OffersSerializer INSTANCE = null;
            private static final p088dk.e descriptor = null;
            private static final gk.AbstractC5005c jsonWithSettings = null;

            static {
                    com.apple.android.music.mediaapi.models.internals.Offer$Companion$OffersSerializer r0 = new com.apple.android.music.mediaapi.models.internals.Offer$Companion$OffersSerializer
                    r0.<init>()
                    com.apple.android.music.mediaapi.models.internals.Offer.Companion.OffersSerializer.INSTANCE = r0
                    r0 = 0
                    dk.e[] r0 = new p088dk.e[r0]
                    java.lang.String r1 = "Offers"
                    dk.f r0 = p088dk.h.b(r1, r0)
                    com.apple.android.music.mediaapi.models.internals.Offer.Companion.OffersSerializer.descriptor = r0
                    Bc.a r0 = new Bc.a
                    r1 = 9
                    r0.<init>(r1)
                    gk.r r0 = gk.s.a(r0)
                    com.apple.android.music.mediaapi.models.internals.Offer.Companion.OffersSerializer.jsonWithSettings = r0
                    return
            }

            private OffersSerializer() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public static /* synthetic */ kotlin.Unit a(gk.g r0) {
                    kotlin.Unit r0 = jsonWithSettings$lambda$0(r0)
                    return r0
            }

            private static final kotlin.Unit jsonWithSettings$lambda$0(gk.g r1) {
                    java.lang.String r0 = "$this$Json"
                    kotlin.jvm.internal.l.g(r1, r0)
                    r0 = 1
                    r1.f58912c = r0
                    r1.f58916g = r0
                    r1.f58913d = r0
                    r0 = 0
                    r1.f58911b = r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            private static final kotlin.Unit serialize$lambda$25$lambda$24$lambda$23(com.apple.android.music.mediaapi.models.internals.Offer r2, gk.z r3) {
                    java.lang.String r0 = "$this$addJsonObject"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = r2.getBuyParams()
                    if (r0 == 0) goto L10
                    java.lang.String r1 = "buyParams"
                    E1.M.q(r3, r1, r0)
                L10:
                    java.lang.String r0 = r2.getKind()
                    if (r0 == 0) goto L1b
                    java.lang.String r1 = "kind"
                    E1.M.q(r3, r1, r0)
                L1b:
                    java.lang.String r0 = r2.getType()
                    if (r0 == 0) goto L26
                    java.lang.String r1 = "type"
                    E1.M.q(r3, r1, r0)
                L26:
                    java.lang.String r0 = r2.getPriceFormatted()
                    if (r0 == 0) goto L31
                    java.lang.String r1 = "priceFormatted"
                    E1.M.q(r3, r1, r0)
                L31:
                    java.lang.Float r0 = r2.getPrice()
                    if (r0 == 0) goto L48
                    float r0 = r0.floatValue()
                    java.lang.Float r0 = java.lang.Float.valueOf(r0)
                    gk.B r0 = gk.m.b(r0)
                    java.lang.String r1 = "price"
                    r3.b(r0, r1)
                L48:
                    java.lang.String r0 = r2.getCallToActionLabel()
                    if (r0 == 0) goto L53
                    java.lang.String r1 = "callToActionLabel"
                    E1.M.q(r3, r1, r0)
                L53:
                    java.lang.String r0 = r2.getUrl()
                    if (r0 == 0) goto L5e
                    java.lang.String r1 = "url"
                    E1.M.q(r3, r1, r0)
                L5e:
                    java.lang.String r0 = r2.getPeriod()
                    if (r0 == 0) goto L69
                    java.lang.String r1 = "period"
                    E1.M.q(r3, r1, r0)
                L69:
                    java.lang.Boolean r0 = r2.isFamily()
                    if (r0 == 0) goto L74
                    java.lang.String r1 = "isFamily"
                    E1.M.p(r3, r1, r0)
                L74:
                    java.lang.Boolean r0 = r2.isStudent()
                    if (r0 == 0) goto L7f
                    java.lang.String r1 = "isStudent"
                    E1.M.p(r3, r1, r0)
                L7f:
                    java.lang.String[] r0 = r2.getServiceTypes()
                    if (r0 == 0) goto L96
                    gk.e r1 = new gk.e
                    r1.<init>()
                    serialize$lambda$25$lambda$24$lambda$23$lambda$14$lambda$13(r0, r1)
                    gk.d r0 = r1.b()
                    java.lang.String r1 = "serviceTypes"
                    r3.b(r0, r1)
                L96:
                    java.lang.String r0 = r2.getProductCode()
                    if (r0 == 0) goto La1
                    java.lang.String r1 = "productCode"
                    E1.M.q(r3, r1, r0)
                La1:
                    java.lang.Boolean r0 = r2.isYearly()
                    if (r0 == 0) goto Lac
                    java.lang.String r1 = "isYearly"
                    E1.M.p(r3, r1, r0)
                Lac:
                    java.lang.Float r0 = r2.getIntroOfferPrice()
                    if (r0 == 0) goto Lc3
                    float r0 = r0.floatValue()
                    java.lang.Float r0 = java.lang.Float.valueOf(r0)
                    gk.B r0 = gk.m.b(r0)
                    java.lang.String r1 = "introOfferPrice"
                    r3.b(r0, r1)
                Lc3:
                    java.lang.String r0 = r2.getPriceForDisplay()
                    if (r0 == 0) goto Lce
                    java.lang.String r1 = "priceForDisplay"
                    E1.M.q(r3, r1, r0)
                Lce:
                    java.lang.String r0 = r2.getFreeTrialPeriod()
                    if (r0 == 0) goto Ld9
                    java.lang.String r1 = "freeTrialPeriod"
                    E1.M.q(r3, r1, r0)
                Ld9:
                    java.lang.String r0 = r2.getIntroOfferPriceForDisplay()
                    if (r0 == 0) goto Le4
                    java.lang.String r1 = "introOfferPriceForDisplay"
                    E1.M.q(r3, r1, r0)
                Le4:
                    java.lang.String r0 = r2.getIntroOfferPeriod()
                    if (r0 == 0) goto Lef
                    java.lang.String r1 = "introOfferPeriod"
                    E1.M.q(r3, r1, r0)
                Lef:
                    java.lang.String r2 = r2.getRenewalPeriod()
                    if (r2 == 0) goto Lfa
                    java.lang.String r0 = "renewalPeriod"
                    E1.M.q(r3, r0, r2)
                Lfa:
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }

            private static final kotlin.Unit serialize$lambda$25$lambda$24$lambda$23$lambda$14$lambda$13(java.lang.String[] r3, gk.e r4) {
                    java.lang.String r0 = "$this$putJsonArray"
                    kotlin.jvm.internal.l.g(r4, r0)
                    int r0 = r3.length
                    r1 = 0
                L7:
                    if (r1 >= r0) goto L15
                    r2 = r3[r1]
                    gk.B r2 = gk.m.c(r2)
                    r4.a(r2)
                    int r1 = r1 + 1
                    goto L7
                L15:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }

            @Override // p044bk.b
            public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
                    r0 = this;
                    java.util.Map r0 = r0.deserialize(r1)
                    return r0
            }

            @Override // p044bk.b
            public java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Offer> deserialize(ek.c r6) {
                    r5 = this;
                    java.lang.String r5 = "decoder"
                    kotlin.jvm.internal.l.g(r6, r5)
                    boolean r5 = r6 instanceof gk.k
                    r0 = 0
                    if (r5 == 0) goto Ld
                    gk.k r6 = (gk.k) r6
                    goto Le
                Ld:
                    r6 = r0
                Le:
                    bi.y r5 = p042bi.y.f36259a
                    if (r6 != 0) goto L14
                    goto L85
                L14:
                    java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                    r1.<init>()
                    gk.l r6 = r6.A()
                    boolean r2 = r6 instanceof gk.C5006d
                    if (r2 == 0) goto L85
                    java.lang.Iterable r6 = (java.lang.Iterable) r6
                    java.util.Iterator r5 = r6.iterator()
                L27:
                    boolean r6 = r5.hasNext()
                    if (r6 == 0) goto L84
                    java.lang.Object r6 = r5.next()
                    gk.l r6 = (gk.l) r6
                    boolean r2 = r6 instanceof gk.y
                    if (r2 == 0) goto L27
                    gk.y r2 = gk.m.k(r6)
                    java.lang.String r3 = "merchandisingItemKeys"
                    java.lang.Object r2 = r2.get(r3)
                    gk.l r2 = (gk.l) r2
                    if (r2 == 0) goto L5c
                    gk.y r2 = gk.m.k(r2)
                    java.lang.String r3 = "productCode"
                    java.lang.Object r2 = r2.get(r3)
                    gk.l r2 = (gk.l) r2
                    if (r2 == 0) goto L5c
                    gk.B r2 = gk.m.l(r2)
                    java.lang.String r2 = r2.d()
                    goto L5d
                L5c:
                    r2 = r0
                L5d:
                    gk.c r3 = com.apple.android.music.mediaapi.models.internals.Offer.Companion.OffersSerializer.jsonWithSettings
                    com.apple.android.music.mediaapi.models.internals.Offer$Companion r4 = com.apple.android.music.mediaapi.models.internals.Offer.Companion
                    bk.c r4 = r4.serializer()
                    java.lang.Object r6 = r3.a(r4, r6)
                    com.apple.android.music.mediaapi.models.internals.Offer r6 = (com.apple.android.music.mediaapi.models.internals.Offer) r6
                    java.lang.String r3 = r6.getProductCode()
                    if (r3 != 0) goto L74
                    r6.setProductCode(r2)
                L74:
                    java.lang.String r2 = r6.getType()
                    if (r2 != 0) goto L7e
                    java.lang.String r2 = r6.getKind()
                L7e:
                    if (r2 == 0) goto L27
                    r1.put(r2, r6)
                    goto L27
                L84:
                    return r1
                L85:
                    return r5
            }

            @Override // p044bk.j, p044bk.b
            public p088dk.e getDescriptor() {
                    r0 = this;
                    dk.e r0 = com.apple.android.music.mediaapi.models.internals.Offer.Companion.OffersSerializer.descriptor
                    return r0
            }

            @Override // p044bk.j
            public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
                    r0 = this;
                    java.util.Map r2 = (java.util.Map) r2
                    r0.serialize(r1, r2)
                    return
            }

            public void serialize(ek.d r3, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Offer> r4) {
                    r2 = this;
                    java.lang.String r2 = "encoder"
                    kotlin.jvm.internal.l.g(r3, r2)
                    java.lang.String r2 = "value"
                    kotlin.jvm.internal.l.g(r4, r2)
                    boolean r2 = r3 instanceof gk.p
                    if (r2 == 0) goto L11
                    gk.p r3 = (gk.p) r3
                    goto L12
                L11:
                    r3 = 0
                L12:
                    if (r3 != 0) goto L15
                    return
                L15:
                    gk.e r2 = new gk.e
                    r2.<init>()
                    java.util.Collection r4 = r4.values()
                    java.lang.Iterable r4 = (java.lang.Iterable) r4
                    java.util.Iterator r4 = r4.iterator()
                L24:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto L40
                    java.lang.Object r0 = r4.next()
                    com.apple.android.music.mediaapi.models.internals.Offer r0 = (com.apple.android.music.mediaapi.models.internals.Offer) r0
                    gk.z r1 = new gk.z
                    r1.<init>()
                    serialize$lambda$25$lambda$24$lambda$23(r0, r1)
                    gk.y r0 = r1.a()
                    r2.a(r0)
                    goto L24
                L40:
                    gk.d r2 = r2.b()
                    r3.E(r2)
                    return
            }
        }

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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Offer> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Offer$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Offer$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Offer$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Offer$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Offer.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            vi.d r2 = r2.b(r3)
            fk.o0 r3 = fk.o0.f58340a
            r0.<init>(r2, r3)
            r2 = 23
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r1
            r3 = 2
            r2[r3] = r1
            r3 = 3
            r2[r3] = r1
            r3 = 4
            r2[r3] = r1
            r3 = 5
            r2[r3] = r1
            r3 = 6
            r2[r3] = r1
            r3 = 7
            r2[r3] = r1
            r3 = 8
            r2[r3] = r1
            r3 = 9
            r2[r3] = r1
            r3 = 10
            r2[r3] = r1
            r3 = 11
            r2[r3] = r1
            r3 = 12
            r2[r3] = r0
            r0 = 13
            r2[r0] = r1
            r0 = 14
            r2[r0] = r1
            r0 = 15
            r2[r0] = r1
            r0 = 16
            r2[r0] = r1
            r0 = 17
            r2[r0] = r1
            r0 = 18
            r2[r0] = r1
            r0 = 19
            r2[r0] = r1
            r0 = 20
            r2[r0] = r1
            r0 = 21
            r2[r0] = r1
            r0 = 22
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.internals.Offer.$childSerializers = r2
            return
    }

    public Offer() {
            r26 = this;
            r24 = 8388607(0x7fffff, float:1.1754942E-38)
            r25 = 0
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
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r0 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return
    }

    public /* synthetic */ Offer(int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.Float r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.Boolean r14, java.lang.Boolean r15, java.lang.String[] r16, java.lang.Long r17, java.lang.String r18, com.apple.android.music.mediaapi.models.internals.Metrics r19, java.lang.Boolean r20, java.lang.Float r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, fk.k0 r27) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.f45363id = r1
            goto Ld
        Lb:
            r2.f45363id = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.buyParams = r1
            goto L16
        L14:
            r2.buyParams = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.type = r1
            goto L1f
        L1d:
            r2.type = r6
        L1f:
            r4 = r3 & 8
            if (r4 != 0) goto L26
            r2.title = r1
            goto L28
        L26:
            r2.title = r7
        L28:
            r4 = r3 & 16
            if (r4 != 0) goto L2f
            r2.kind = r1
            goto L31
        L2f:
            r2.kind = r8
        L31:
            r4 = r3 & 32
            if (r4 != 0) goto L38
            r2.price = r1
            goto L3a
        L38:
            r2.price = r9
        L3a:
            r4 = r3 & 64
            if (r4 != 0) goto L41
            r2.priceFormatted = r1
            goto L43
        L41:
            r2.priceFormatted = r10
        L43:
            r4 = r3 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L4a
            r2.callToActionLabel = r1
            goto L4c
        L4a:
            r2.callToActionLabel = r11
        L4c:
            r4 = r3 & 256(0x100, float:3.59E-43)
            if (r4 != 0) goto L53
            r2.url = r1
            goto L55
        L53:
            r2.url = r12
        L55:
            r4 = r3 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L5c
            r2.period = r1
            goto L5e
        L5c:
            r2.period = r13
        L5e:
            r4 = r3 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L65
            r2.isFamily = r1
            goto L67
        L65:
            r2.isFamily = r14
        L67:
            r4 = r3 & 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L6e
            r2.isStudent = r1
            goto L70
        L6e:
            r2.isStudent = r15
        L70:
            r4 = r3 & 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L77
            r2.serviceTypes = r1
            goto L7b
        L77:
            r4 = r16
            r2.serviceTypes = r4
        L7b:
            r4 = r3 & 8192(0x2000, float:1.148E-41)
            if (r4 != 0) goto L82
            r2.durationInMilliseconds = r1
            goto L86
        L82:
            r4 = r17
            r2.durationInMilliseconds = r4
        L86:
            r4 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r4 != 0) goto L8d
            r2.productCode = r1
            goto L91
        L8d:
            r4 = r18
            r2.productCode = r4
        L91:
            r4 = 32768(0x8000, float:4.5918E-41)
            r4 = r4 & r3
            if (r4 != 0) goto L9a
            r2.metrics = r1
            goto L9e
        L9a:
            r4 = r19
            r2.metrics = r4
        L9e:
            r4 = 65536(0x10000, float:9.1835E-41)
            r4 = r4 & r3
            if (r4 != 0) goto La6
            r2.isYearly = r1
            goto Laa
        La6:
            r4 = r20
            r2.isYearly = r4
        Laa:
            r4 = 131072(0x20000, float:1.83671E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lb2
            r2.introOfferPrice = r1
            goto Lb6
        Lb2:
            r4 = r21
            r2.introOfferPrice = r4
        Lb6:
            r4 = 262144(0x40000, float:3.67342E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lbe
            r2.priceForDisplay = r1
            goto Lc2
        Lbe:
            r4 = r22
            r2.priceForDisplay = r4
        Lc2:
            r4 = 524288(0x80000, float:7.34684E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lca
            r2.freeTrialPeriod = r1
            goto Lce
        Lca:
            r4 = r23
            r2.freeTrialPeriod = r4
        Lce:
            r4 = 1048576(0x100000, float:1.469368E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Ld6
            r2.introOfferPriceForDisplay = r1
            goto Lda
        Ld6:
            r4 = r24
            r2.introOfferPriceForDisplay = r4
        Lda:
            r4 = 2097152(0x200000, float:2.938736E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Le2
            r2.introOfferPeriod = r1
            goto Le6
        Le2:
            r4 = r25
            r2.introOfferPeriod = r4
        Le6:
            r4 = 4194304(0x400000, float:5.877472E-39)
            r3 = r3 & r4
            if (r3 != 0) goto Lee
            r2.renewalPeriod = r1
            return
        Lee:
            r3 = r26
            r2.renewalPeriod = r3
            return
    }

    public Offer(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.Float r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String[] r13, java.lang.Long r14, java.lang.String r15, com.apple.android.music.mediaapi.models.internals.Metrics r16, java.lang.Boolean r17, java.lang.Float r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23) {
            r0 = this;
            r0.<init>()
            r0.f45363id = r1
            r0.buyParams = r2
            r0.type = r3
            r0.title = r4
            r0.kind = r5
            r0.price = r6
            r0.priceFormatted = r7
            r0.callToActionLabel = r8
            r0.url = r9
            r0.period = r10
            r0.isFamily = r11
            r0.isStudent = r12
            r0.serviceTypes = r13
            r0.durationInMilliseconds = r14
            r0.productCode = r15
            r1 = r16
            r0.metrics = r1
            r1 = r17
            r0.isYearly = r1
            r1 = r18
            r0.introOfferPrice = r1
            r1 = r19
            r0.priceForDisplay = r1
            r1 = r20
            r0.freeTrialPeriod = r1
            r1 = r21
            r0.introOfferPriceForDisplay = r1
            r1 = r22
            r0.introOfferPeriod = r1
            r1 = r23
            r0.renewalPeriod = r1
            return
    }

    public /* synthetic */ Offer(java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.Float r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.Boolean r35, java.lang.Boolean r36, java.lang.String[] r37, java.lang.Long r38, java.lang.String r39, com.apple.android.music.mediaapi.models.internals.Metrics r40, java.lang.Boolean r41, java.lang.Float r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, int r48, kotlin.jvm.internal.C5263g r49) {
            r24 = this;
            r0 = r48
            r1 = r0 & 1
            if (r1 == 0) goto L8
            r1 = 0
            goto La
        L8:
            r1 = r25
        La:
            r3 = r0 & 2
            if (r3 == 0) goto L10
            r3 = 0
            goto L12
        L10:
            r3 = r26
        L12:
            r4 = r0 & 4
            if (r4 == 0) goto L18
            r4 = 0
            goto L1a
        L18:
            r4 = r27
        L1a:
            r5 = r0 & 8
            if (r5 == 0) goto L20
            r5 = 0
            goto L22
        L20:
            r5 = r28
        L22:
            r6 = r0 & 16
            if (r6 == 0) goto L28
            r6 = 0
            goto L2a
        L28:
            r6 = r29
        L2a:
            r7 = r0 & 32
            if (r7 == 0) goto L30
            r7 = 0
            goto L32
        L30:
            r7 = r30
        L32:
            r8 = r0 & 64
            if (r8 == 0) goto L38
            r8 = 0
            goto L3a
        L38:
            r8 = r31
        L3a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L40
            r9 = 0
            goto L42
        L40:
            r9 = r32
        L42:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L48
            r10 = 0
            goto L4a
        L48:
            r10 = r33
        L4a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L50
            r11 = 0
            goto L52
        L50:
            r11 = r34
        L52:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L58
            r12 = 0
            goto L5a
        L58:
            r12 = r35
        L5a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L60
            r13 = 0
            goto L62
        L60:
            r13 = r36
        L62:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L68
            r14 = 0
            goto L6a
        L68:
            r14 = r37
        L6a:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L70
            r15 = 0
            goto L72
        L70:
            r15 = r38
        L72:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L78
            r2 = 0
            goto L7a
        L78:
            r2 = r39
        L7a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L84
            r16 = 0
            goto L86
        L84:
            r16 = r40
        L86:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L8f
            r17 = 0
            goto L91
        L8f:
            r17 = r41
        L91:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L9a
            r18 = 0
            goto L9c
        L9a:
            r18 = r42
        L9c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto La5
            r19 = 0
            goto La7
        La5:
            r19 = r43
        La7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto Lb0
            r20 = 0
            goto Lb2
        Lb0:
            r20 = r44
        Lb2:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto Lbb
            r21 = 0
            goto Lbd
        Lbb:
            r21 = r45
        Lbd:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto Lc6
            r22 = 0
            goto Lc8
        Lc6:
            r22 = r46
        Lc8:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r23
            if (r0 == 0) goto Lff
            r48 = 0
        Ld0:
            r25 = r24
            r26 = r1
            r40 = r2
            r27 = r3
            r28 = r4
            r29 = r5
            r30 = r6
            r31 = r7
            r32 = r8
            r33 = r9
            r34 = r10
            r35 = r11
            r36 = r12
            r37 = r13
            r38 = r14
            r39 = r15
            r41 = r16
            r42 = r17
            r43 = r18
            r44 = r19
            r45 = r20
            r46 = r21
            r47 = r22
            goto L102
        Lff:
            r48 = r47
            goto Ld0
        L102:
            r25.<init>(r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Offer.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.Offer r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Offer.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.f45363id
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.f45363id
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String r1 = r4.buyParams
            if (r1 == 0) goto L28
        L20:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.buyParams
            r3 = 1
            r5.Z(r6, r3, r1, r2)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            java.lang.String r1 = r4.type
            if (r1 == 0) goto L3b
        L33:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.type
            r3 = 2
            r5.Z(r6, r3, r1, r2)
        L3b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L42
            goto L46
        L42:
            java.lang.String r1 = r4.title
            if (r1 == 0) goto L4e
        L46:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.title
            r3 = 3
            r5.Z(r6, r3, r1, r2)
        L4e:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L55
            goto L59
        L55:
            java.lang.String r1 = r4.kind
            if (r1 == 0) goto L61
        L59:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.kind
            r3 = 4
            r5.Z(r6, r3, r1, r2)
        L61:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L68
            goto L6c
        L68:
            java.lang.Float r1 = r4.price
            if (r1 == 0) goto L74
        L6c:
            fk.B r1 = fk.B.f58260a
            java.lang.Float r2 = r4.price
            r3 = 5
            r5.Z(r6, r3, r1, r2)
        L74:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L7b
            goto L7f
        L7b:
            java.lang.String r1 = r4.priceFormatted
            if (r1 == 0) goto L87
        L7f:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.priceFormatted
            r3 = 6
            r5.Z(r6, r3, r1, r2)
        L87:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L8e
            goto L92
        L8e:
            java.lang.String r1 = r4.callToActionLabel
            if (r1 == 0) goto L9a
        L92:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.callToActionLabel
            r3 = 7
            r5.Z(r6, r3, r1, r2)
        L9a:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto La1
            goto La5
        La1:
            java.lang.String r1 = r4.url
            if (r1 == 0) goto Lae
        La5:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.url
            r3 = 8
            r5.Z(r6, r3, r1, r2)
        Lae:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lb5
            goto Lb9
        Lb5:
            java.lang.String r1 = r4.period
            if (r1 == 0) goto Lc2
        Lb9:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.period
            r3 = 9
            r5.Z(r6, r3, r1, r2)
        Lc2:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lc9
            goto Lcd
        Lc9:
            java.lang.Boolean r1 = r4.isFamily
            if (r1 == 0) goto Ld6
        Lcd:
            fk.h r1 = fk.C4965h.f58317a
            java.lang.Boolean r2 = r4.isFamily
            r3 = 10
            r5.Z(r6, r3, r1, r2)
        Ld6:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Ldd
            goto Le1
        Ldd:
            java.lang.Boolean r1 = r4.isStudent
            if (r1 == 0) goto Lea
        Le1:
            fk.h r1 = fk.C4965h.f58317a
            java.lang.Boolean r2 = r4.isStudent
            r3 = 11
            r5.Z(r6, r3, r1, r2)
        Lea:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lf1
            goto Lf5
        Lf1:
            java.lang.String[] r1 = r4.serviceTypes
            if (r1 == 0) goto Lfe
        Lf5:
            r1 = 12
            r0 = r0[r1]
            java.lang.String[] r2 = r4.serviceTypes
            r5.Z(r6, r1, r0, r2)
        Lfe:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L105
            goto L109
        L105:
            java.lang.Long r0 = r4.durationInMilliseconds
            if (r0 == 0) goto L112
        L109:
            fk.S r0 = fk.S.f58280a
            java.lang.Long r1 = r4.durationInMilliseconds
            r2 = 13
            r5.Z(r6, r2, r0, r1)
        L112:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L119
            goto L11d
        L119:
            java.lang.String r0 = r4.productCode
            if (r0 == 0) goto L126
        L11d:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.productCode
            r2 = 14
            r5.Z(r6, r2, r0, r1)
        L126:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L12d
            goto L131
        L12d:
            com.apple.android.music.mediaapi.models.internals.Metrics r0 = r4.metrics
            if (r0 == 0) goto L13a
        L131:
            com.apple.android.music.mediaapi.models.internals.Metrics$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Metrics r1 = r4.metrics
            r2 = 15
            r5.Z(r6, r2, r0, r1)
        L13a:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L141
            goto L145
        L141:
            java.lang.Boolean r0 = r4.isYearly
            if (r0 == 0) goto L14e
        L145:
            fk.h r0 = fk.C4965h.f58317a
            java.lang.Boolean r1 = r4.isYearly
            r2 = 16
            r5.Z(r6, r2, r0, r1)
        L14e:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L155
            goto L159
        L155:
            java.lang.Float r0 = r4.introOfferPrice
            if (r0 == 0) goto L162
        L159:
            fk.B r0 = fk.B.f58260a
            java.lang.Float r1 = r4.introOfferPrice
            r2 = 17
            r5.Z(r6, r2, r0, r1)
        L162:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L169
            goto L16d
        L169:
            java.lang.String r0 = r4.priceForDisplay
            if (r0 == 0) goto L176
        L16d:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.priceForDisplay
            r2 = 18
            r5.Z(r6, r2, r0, r1)
        L176:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L17d
            goto L181
        L17d:
            java.lang.String r0 = r4.freeTrialPeriod
            if (r0 == 0) goto L18a
        L181:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.freeTrialPeriod
            r2 = 19
            r5.Z(r6, r2, r0, r1)
        L18a:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L191
            goto L195
        L191:
            java.lang.String r0 = r4.introOfferPriceForDisplay
            if (r0 == 0) goto L19e
        L195:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.introOfferPriceForDisplay
            r2 = 20
            r5.Z(r6, r2, r0, r1)
        L19e:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L1a5
            goto L1a9
        L1a5:
            java.lang.String r0 = r4.introOfferPeriod
            if (r0 == 0) goto L1b2
        L1a9:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.introOfferPeriod
            r2 = 21
            r5.Z(r6, r2, r0, r1)
        L1b2:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L1b9
            goto L1bd
        L1b9:
            java.lang.String r0 = r4.renewalPeriod
            if (r0 == 0) goto L1c6
        L1bd:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r4 = r4.renewalPeriod
            r1 = 22
            r5.Z(r6, r1, r0, r4)
        L1c6:
            return
    }

    public final java.lang.String getBuyParams() {
            r0 = this;
            java.lang.String r0 = r0.buyParams
            return r0
    }

    public final java.lang.String getCallToActionLabel() {
            r0 = this;
            java.lang.String r0 = r0.callToActionLabel
            return r0
    }

    public final java.lang.Long getDurationInMilliseconds() {
            r0 = this;
            java.lang.Long r0 = r0.durationInMilliseconds
            return r0
    }

    public final java.lang.String getFreeTrialPeriod() {
            r0 = this;
            java.lang.String r0 = r0.freeTrialPeriod
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45363id
            return r0
    }

    public final java.lang.String getIntroOfferPeriod() {
            r0 = this;
            java.lang.String r0 = r0.introOfferPeriod
            return r0
    }

    public final java.lang.Float getIntroOfferPrice() {
            r0 = this;
            java.lang.Float r0 = r0.introOfferPrice
            return r0
    }

    public final java.lang.String getIntroOfferPriceForDisplay() {
            r0 = this;
            java.lang.String r0 = r0.introOfferPriceForDisplay
            return r0
    }

    public final java.lang.String getKind() {
            r0 = this;
            java.lang.String r0 = r0.kind
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Metrics getMetrics() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Metrics r0 = r0.metrics
            return r0
    }

    public final java.lang.String getPeriod() {
            r0 = this;
            java.lang.String r0 = r0.period
            return r0
    }

    public final java.lang.Float getPrice() {
            r0 = this;
            java.lang.Float r0 = r0.price
            return r0
    }

    public final java.lang.String getPriceForDisplay() {
            r0 = this;
            java.lang.String r0 = r0.priceForDisplay
            return r0
    }

    public final java.lang.String getPriceFormatted() {
            r0 = this;
            java.lang.String r0 = r0.priceFormatted
            return r0
    }

    public final java.lang.String getProductCode() {
            r0 = this;
            java.lang.String r0 = r0.productCode
            return r0
    }

    public final java.lang.String getRenewalPeriod() {
            r0 = this;
            java.lang.String r0 = r0.renewalPeriod
            return r0
    }

    public final java.lang.String[] getServiceTypes() {
            r0 = this;
            java.lang.String[] r0 = r0.serviceTypes
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.Boolean isFamily() {
            r0 = this;
            java.lang.Boolean r0 = r0.isFamily
            return r0
    }

    public final java.lang.Boolean isStudent() {
            r0 = this;
            java.lang.Boolean r0 = r0.isStudent
            return r0
    }

    public final java.lang.Boolean isYearly() {
            r0 = this;
            java.lang.Boolean r0 = r0.isYearly
            return r0
    }

    public final void setProductCode(java.lang.String r1) {
            r0 = this;
            r0.productCode = r1
            return
    }

    public final void setYearly(java.lang.Boolean r1) {
            r0 = this;
            r0.isYearly = r1
            return
    }
}
