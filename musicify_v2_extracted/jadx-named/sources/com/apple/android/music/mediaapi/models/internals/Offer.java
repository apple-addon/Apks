package com.apple.android.music.mediaapi.models.internals;

import bi.C10086y;
import com.google.android.exoplayer2.C16311C;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18511B;
import fk.C18529S;
import fk.C18551h;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0348a;
import p089E1.C0953M;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18810e;
import p660gk.C18812g;
import p660gk.C18818m;
import p660gk.C18824s;
import p660gk.C18830y;
import p660gk.C18831z;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b*\b\u0007\u0018\u0000 S2\u00020\u0001:\u0002STB¡\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 B\u0087\u0002\b\u0010\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b\u001f\u0010%J'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b2\u00101R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b3\u00101R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b4\u00101R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b5\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u00108R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b9\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b:\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b;\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b<\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b\u000f\u0010>R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\b\u0010\u0010>R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010B\u001a\u0004\bC\u0010DR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010/\u001a\u0004\bE\u00101\"\u0004\bF\u0010GR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010H\u001a\u0004\bI\u0010JR$\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010=\u001a\u0004\b\u0018\u0010>\"\u0004\bK\u0010LR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\bM\u00108R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010/\u001a\u0004\bN\u00101R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010/\u001a\u0004\bO\u00101R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010/\u001a\u0004\bP\u00101R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\bQ\u00101R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010/\u001a\u0004\bR\u00101¨\u0006U"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Offer;", "Ljava/io/Serializable;", "", "id", "buyParams", "type", "title", "kind", "", "price", "priceFormatted", "callToActionLabel", "url", "period", "", "isFamily", "isStudent", "", "serviceTypes", "", "durationInMilliseconds", "productCode", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "metrics", "isYearly", "introOfferPrice", "priceForDisplay", "freeTrialPeriod", "introOfferPriceForDisplay", "introOfferPeriod", "renewalPeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Offer;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getBuyParams", "getType", "getTitle", "getKind", "Ljava/lang/Float;", "getPrice", "()Ljava/lang/Float;", "getPriceFormatted", "getCallToActionLabel", "getUrl", "getPeriod", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "[Ljava/lang/String;", "getServiceTypes", "()[Ljava/lang/String;", "Ljava/lang/Long;", "getDurationInMilliseconds", "()Ljava/lang/Long;", "getProductCode", "setProductCode", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "getMetrics", "()Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "setYearly", "(Ljava/lang/Boolean;)V", "getIntroOfferPrice", "getPriceForDisplay", "getFreeTrialPeriod", "getIntroOfferPriceForDisplay", "getIntroOfferPeriod", "getRenewalPeriod", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Offer implements Serializable {
    private final String buyParams;
    private final String callToActionLabel;
    private final Long durationInMilliseconds;
    private final String freeTrialPeriod;
    private final String id;
    private final String introOfferPeriod;
    private final Float introOfferPrice;
    private final String introOfferPriceForDisplay;
    private final Boolean isFamily;
    private final Boolean isStudent;
    private Boolean isYearly;
    private final String kind;
    private final Metrics metrics;
    private final String period;
    private final Float price;
    private final String priceForDisplay;
    private final String priceFormatted;
    private String productCode;
    private final String renewalPeriod;
    private final String[] serviceTypes;
    private final String title;
    private final String type;
    private final String url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, new C18554i0(C19965G.f64588a.mo26494b(String.class), C18566o0.f59891a), null, null, null, null, null, null, null, null, null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "serializer", "()Lbk/c;", "OffersSerializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;", "Lbk/c;", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Map;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "Lgk/c;", "jsonWithSettings", "Lgk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class OffersSerializer implements InterfaceC10091c<Map<String, ? extends Offer>> {
            public static final OffersSerializer INSTANCE = new OffersSerializer();
            private static final InterfaceC18177e descriptor = C18180h.m24205b("Offers", new InterfaceC18177e[0]);
            private static final AbstractC18808c jsonWithSettings = C18824s.m25077a(new C0348a(9));

            private OffersSerializer() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit jsonWithSettings$lambda$0(C18812g Json) {
                C19981l.m26525g(Json, "$this$Json");
                Json.f60472c = true;
                Json.f60476g = true;
                Json.f60473d = true;
                Json.f60471b = false;
                return Unit.f64582a;
            }

            private static final Unit serialize$lambda$25$lambda$24$lambda$23(Offer offer, C18831z addJsonObject) {
                C19981l.m26525g(addJsonObject, "$this$addJsonObject");
                String buyParams = offer.getBuyParams();
                if (buyParams != null) {
                    C0953M.m1676q(addJsonObject, "buyParams", buyParams);
                }
                String kind = offer.getKind();
                if (kind != null) {
                    C0953M.m1676q(addJsonObject, "kind", kind);
                }
                String type = offer.getType();
                if (type != null) {
                    C0953M.m1676q(addJsonObject, "type", type);
                }
                String priceFormatted = offer.getPriceFormatted();
                if (priceFormatted != null) {
                    C0953M.m1676q(addJsonObject, "priceFormatted", priceFormatted);
                }
                Float price = offer.getPrice();
                if (price != null) {
                    addJsonObject.m25080b(C18818m.m25060b(Float.valueOf(price.floatValue())), "price");
                }
                String callToActionLabel = offer.getCallToActionLabel();
                if (callToActionLabel != null) {
                    C0953M.m1676q(addJsonObject, "callToActionLabel", callToActionLabel);
                }
                String url = offer.getUrl();
                if (url != null) {
                    C0953M.m1676q(addJsonObject, "url", url);
                }
                String period = offer.getPeriod();
                if (period != null) {
                    C0953M.m1676q(addJsonObject, "period", period);
                }
                Boolean isFamily = offer.getIsFamily();
                if (isFamily != null) {
                    C0953M.m1675p(addJsonObject, "isFamily", isFamily);
                }
                Boolean isStudent = offer.getIsStudent();
                if (isStudent != null) {
                    C0953M.m1675p(addJsonObject, "isStudent", isStudent);
                }
                String[] serviceTypes = offer.getServiceTypes();
                if (serviceTypes != null) {
                    C18810e c18810e = new C18810e();
                    serialize$lambda$25$lambda$24$lambda$23$lambda$14$lambda$13(serviceTypes, c18810e);
                    addJsonObject.m25080b(c18810e.m25056b(), "serviceTypes");
                }
                String productCode = offer.getProductCode();
                if (productCode != null) {
                    C0953M.m1676q(addJsonObject, "productCode", productCode);
                }
                Boolean isYearly = offer.getIsYearly();
                if (isYearly != null) {
                    C0953M.m1675p(addJsonObject, "isYearly", isYearly);
                }
                Float introOfferPrice = offer.getIntroOfferPrice();
                if (introOfferPrice != null) {
                    addJsonObject.m25080b(C18818m.m25060b(Float.valueOf(introOfferPrice.floatValue())), "introOfferPrice");
                }
                String priceForDisplay = offer.getPriceForDisplay();
                if (priceForDisplay != null) {
                    C0953M.m1676q(addJsonObject, "priceForDisplay", priceForDisplay);
                }
                String freeTrialPeriod = offer.getFreeTrialPeriod();
                if (freeTrialPeriod != null) {
                    C0953M.m1676q(addJsonObject, "freeTrialPeriod", freeTrialPeriod);
                }
                String introOfferPriceForDisplay = offer.getIntroOfferPriceForDisplay();
                if (introOfferPriceForDisplay != null) {
                    C0953M.m1676q(addJsonObject, "introOfferPriceForDisplay", introOfferPriceForDisplay);
                }
                String introOfferPeriod = offer.getIntroOfferPeriod();
                if (introOfferPeriod != null) {
                    C0953M.m1676q(addJsonObject, "introOfferPeriod", introOfferPeriod);
                }
                String renewalPeriod = offer.getRenewalPeriod();
                if (renewalPeriod != null) {
                    C0953M.m1676q(addJsonObject, "renewalPeriod", renewalPeriod);
                }
                return Unit.f64582a;
            }

            private static final Unit serialize$lambda$25$lambda$24$lambda$23$lambda$14$lambda$13(String[] strArr, C18810e putJsonArray) {
                C19981l.m26525g(putJsonArray, "$this$putJsonArray");
                for (String str : strArr) {
                    putJsonArray.m25055a(C18818m.m25061c(str));
                }
                return Unit.f64582a;
            }

            @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
            public InterfaceC18177e getDescriptor() {
                return descriptor;
            }

            @Override // p569bk.InterfaceC10090b
            public Map<String, Offer> deserialize(InterfaceC18340c decoder) {
                AbstractC18817l abstractC18817l;
                C19981l.m26525g(decoder, "decoder");
                InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
                C10086y c10086y = C10086y.f36820a;
                if (interfaceC18816k != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object objMo25057A = interfaceC18816k.mo25057A();
                    if (objMo25057A instanceof C18809d) {
                        for (AbstractC18817l abstractC18817l2 : (Iterable) objMo25057A) {
                            if (abstractC18817l2 instanceof C18830y) {
                                AbstractC18817l abstractC18817l3 = (AbstractC18817l) C18818m.m25069k(abstractC18817l2).get("merchandisingItemKeys");
                                String strMo25048d = (abstractC18817l3 == null || (abstractC18817l = (AbstractC18817l) C18818m.m25069k(abstractC18817l3).get("productCode")) == null) ? null : C18818m.m25070l(abstractC18817l).mo25048d();
                                Offer offer = (Offer) jsonWithSettings.m25050a(Offer.INSTANCE.serializer(), abstractC18817l2);
                                if (offer.getProductCode() == null) {
                                    offer.setProductCode(strMo25048d);
                                }
                                String type = offer.getType();
                                if (type == null) {
                                    type = offer.getKind();
                                }
                                if (type != null) {
                                    linkedHashMap.put(type, offer);
                                }
                            }
                        }
                        return linkedHashMap;
                    }
                }
                return c10086y;
            }

            @Override // p569bk.InterfaceC10098j
            public void serialize(InterfaceC18341d encoder, Map<String, Offer> value) {
                C19981l.m26525g(encoder, "encoder");
                C19981l.m26525g(value, "value");
                InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
                if (interfaceC18821p == null) {
                    return;
                }
                C18810e c18810e = new C18810e();
                for (Offer offer : value.values()) {
                    C18831z c18831z = new C18831z();
                    serialize$lambda$25$lambda$24$lambda$23(offer, c18831z);
                    c18810e.m25055a(c18831z.m25079a());
                }
                interfaceC18821p.mo25075E(c18810e.m25056b());
            }
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<Offer> serializer() {
            return Offer$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public Offer() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (Float) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String[]) null, (Long) null, (String) null, (Metrics) null, (Boolean) null, (Float) null, (String) null, (String) null, (String) null, (String) null, (String) null, 8388607, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Offer self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.id != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.id);
        }
        if (output.mo24452u0(serialDesc) || self.buyParams != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.buyParams);
        }
        if (output.mo24452u0(serialDesc) || self.type != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.type);
        }
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.kind != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.kind);
        }
        if (output.mo24452u0(serialDesc) || self.price != null) {
            output.mo3434Z(serialDesc, 5, C18511B.f59810a, self.price);
        }
        if (output.mo24452u0(serialDesc) || self.priceFormatted != null) {
            output.mo3434Z(serialDesc, 6, C18566o0.f59891a, self.priceFormatted);
        }
        if (output.mo24452u0(serialDesc) || self.callToActionLabel != null) {
            output.mo3434Z(serialDesc, 7, C18566o0.f59891a, self.callToActionLabel);
        }
        if (output.mo24452u0(serialDesc) || self.url != null) {
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.url);
        }
        if (output.mo24452u0(serialDesc) || self.period != null) {
            output.mo3434Z(serialDesc, 9, C18566o0.f59891a, self.period);
        }
        if (output.mo24452u0(serialDesc) || self.isFamily != null) {
            output.mo3434Z(serialDesc, 10, C18551h.f59868a, self.isFamily);
        }
        if (output.mo24452u0(serialDesc) || self.isStudent != null) {
            output.mo3434Z(serialDesc, 11, C18551h.f59868a, self.isStudent);
        }
        if (output.mo24452u0(serialDesc) || self.serviceTypes != null) {
            output.mo3434Z(serialDesc, 12, interfaceC10091cArr[12], self.serviceTypes);
        }
        if (output.mo24452u0(serialDesc) || self.durationInMilliseconds != null) {
            output.mo3434Z(serialDesc, 13, C18529S.f59830a, self.durationInMilliseconds);
        }
        if (output.mo24452u0(serialDesc) || self.productCode != null) {
            output.mo3434Z(serialDesc, 14, C18566o0.f59891a, self.productCode);
        }
        if (output.mo24452u0(serialDesc) || self.metrics != null) {
            output.mo3434Z(serialDesc, 15, Metrics$$serializer.INSTANCE, self.metrics);
        }
        if (output.mo24452u0(serialDesc) || self.isYearly != null) {
            output.mo3434Z(serialDesc, 16, C18551h.f59868a, self.isYearly);
        }
        if (output.mo24452u0(serialDesc) || self.introOfferPrice != null) {
            output.mo3434Z(serialDesc, 17, C18511B.f59810a, self.introOfferPrice);
        }
        if (output.mo24452u0(serialDesc) || self.priceForDisplay != null) {
            output.mo3434Z(serialDesc, 18, C18566o0.f59891a, self.priceForDisplay);
        }
        if (output.mo24452u0(serialDesc) || self.freeTrialPeriod != null) {
            output.mo3434Z(serialDesc, 19, C18566o0.f59891a, self.freeTrialPeriod);
        }
        if (output.mo24452u0(serialDesc) || self.introOfferPriceForDisplay != null) {
            output.mo3434Z(serialDesc, 20, C18566o0.f59891a, self.introOfferPriceForDisplay);
        }
        if (output.mo24452u0(serialDesc) || self.introOfferPeriod != null) {
            output.mo3434Z(serialDesc, 21, C18566o0.f59891a, self.introOfferPeriod);
        }
        if (!output.mo24452u0(serialDesc) && self.renewalPeriod == null) {
            return;
        }
        output.mo3434Z(serialDesc, 22, C18566o0.f59891a, self.renewalPeriod);
    }

    public final String getBuyParams() {
        return this.buyParams;
    }

    public final String getCallToActionLabel() {
        return this.callToActionLabel;
    }

    public final Long getDurationInMilliseconds() {
        return this.durationInMilliseconds;
    }

    public final String getFreeTrialPeriod() {
        return this.freeTrialPeriod;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIntroOfferPeriod() {
        return this.introOfferPeriod;
    }

    public final Float getIntroOfferPrice() {
        return this.introOfferPrice;
    }

    public final String getIntroOfferPriceForDisplay() {
        return this.introOfferPriceForDisplay;
    }

    public final String getKind() {
        return this.kind;
    }

    public final Metrics getMetrics() {
        return this.metrics;
    }

    public final String getPeriod() {
        return this.period;
    }

    public final Float getPrice() {
        return this.price;
    }

    public final String getPriceForDisplay() {
        return this.priceForDisplay;
    }

    public final String getPriceFormatted() {
        return this.priceFormatted;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getRenewalPeriod() {
        return this.renewalPeriod;
    }

    public final String[] getServiceTypes() {
        return this.serviceTypes;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: isFamily, reason: from getter */
    public final Boolean getIsFamily() {
        return this.isFamily;
    }

    /* JADX INFO: renamed from: isStudent, reason: from getter */
    public final Boolean getIsStudent() {
        return this.isStudent;
    }

    /* JADX INFO: renamed from: isYearly, reason: from getter */
    public final Boolean getIsYearly() {
        return this.isYearly;
    }

    public final void setProductCode(String str) {
        this.productCode = str;
    }

    public final void setYearly(Boolean bool) {
        this.isYearly = bool;
    }

    public /* synthetic */ Offer(int i10, String str, String str2, String str3, String str4, String str5, Float f10, String str6, String str7, String str8, String str9, Boolean bool, Boolean bool2, String[] strArr, Long l, String str10, Metrics metrics, Boolean bool3, Float f11, String str11, String str12, String str13, String str14, String str15, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i10 & 2) == 0) {
            this.buyParams = null;
        } else {
            this.buyParams = str2;
        }
        if ((i10 & 4) == 0) {
            this.type = null;
        } else {
            this.type = str3;
        }
        if ((i10 & 8) == 0) {
            this.title = null;
        } else {
            this.title = str4;
        }
        if ((i10 & 16) == 0) {
            this.kind = null;
        } else {
            this.kind = str5;
        }
        if ((i10 & 32) == 0) {
            this.price = null;
        } else {
            this.price = f10;
        }
        if ((i10 & 64) == 0) {
            this.priceFormatted = null;
        } else {
            this.priceFormatted = str6;
        }
        if ((i10 & 128) == 0) {
            this.callToActionLabel = null;
        } else {
            this.callToActionLabel = str7;
        }
        if ((i10 & 256) == 0) {
            this.url = null;
        } else {
            this.url = str8;
        }
        if ((i10 & 512) == 0) {
            this.period = null;
        } else {
            this.period = str9;
        }
        if ((i10 & 1024) == 0) {
            this.isFamily = null;
        } else {
            this.isFamily = bool;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.isStudent = null;
        } else {
            this.isStudent = bool2;
        }
        if ((i10 & 4096) == 0) {
            this.serviceTypes = null;
        } else {
            this.serviceTypes = strArr;
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.durationInMilliseconds = null;
        } else {
            this.durationInMilliseconds = l;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.productCode = null;
        } else {
            this.productCode = str10;
        }
        if ((32768 & i10) == 0) {
            this.metrics = null;
        } else {
            this.metrics = metrics;
        }
        if ((65536 & i10) == 0) {
            this.isYearly = null;
        } else {
            this.isYearly = bool3;
        }
        if ((131072 & i10) == 0) {
            this.introOfferPrice = null;
        } else {
            this.introOfferPrice = f11;
        }
        if ((262144 & i10) == 0) {
            this.priceForDisplay = null;
        } else {
            this.priceForDisplay = str11;
        }
        if ((524288 & i10) == 0) {
            this.freeTrialPeriod = null;
        } else {
            this.freeTrialPeriod = str12;
        }
        if ((1048576 & i10) == 0) {
            this.introOfferPriceForDisplay = null;
        } else {
            this.introOfferPriceForDisplay = str13;
        }
        if ((2097152 & i10) == 0) {
            this.introOfferPeriod = null;
        } else {
            this.introOfferPeriod = str14;
        }
        if ((i10 & 4194304) == 0) {
            this.renewalPeriod = null;
        } else {
            this.renewalPeriod = str15;
        }
    }

    public Offer(String str, String str2, String str3, String str4, String str5, Float f10, String str6, String str7, String str8, String str9, Boolean bool, Boolean bool2, String[] strArr, Long l, String str10, Metrics metrics, Boolean bool3, Float f11, String str11, String str12, String str13, String str14, String str15) {
        this.id = str;
        this.buyParams = str2;
        this.type = str3;
        this.title = str4;
        this.kind = str5;
        this.price = f10;
        this.priceFormatted = str6;
        this.callToActionLabel = str7;
        this.url = str8;
        this.period = str9;
        this.isFamily = bool;
        this.isStudent = bool2;
        this.serviceTypes = strArr;
        this.durationInMilliseconds = l;
        this.productCode = str10;
        this.metrics = metrics;
        this.isYearly = bool3;
        this.introOfferPrice = f11;
        this.priceForDisplay = str11;
        this.freeTrialPeriod = str12;
        this.introOfferPriceForDisplay = str13;
        this.introOfferPeriod = str14;
        this.renewalPeriod = str15;
    }

    public /* synthetic */ Offer(String str, String str2, String str3, String str4, String str5, Float f10, String str6, String str7, String str8, String str9, Boolean bool, Boolean bool2, String[] strArr, Long l, String str10, Metrics metrics, Boolean bool3, Float f11, String str11, String str12, String str13, String str14, String str15, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : f10, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & 512) != 0 ? null : str9, (i10 & 1024) != 0 ? null : bool, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : bool2, (i10 & 4096) != 0 ? null : strArr, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : l, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : str10, (i10 & 32768) != 0 ? null : metrics, (i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : bool3, (i10 & 131072) != 0 ? null : f11, (i10 & 262144) != 0 ? null : str11, (i10 & 524288) != 0 ? null : str12, (i10 & 1048576) != 0 ? null : str13, (i10 & 2097152) != 0 ? null : str14, (i10 & 4194304) != 0 ? null : str15);
    }
}
