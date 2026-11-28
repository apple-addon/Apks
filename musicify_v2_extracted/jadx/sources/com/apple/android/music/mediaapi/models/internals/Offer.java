package com.apple.android.music.mediaapi.models.internals;

import Bc.a;
import E1.M;
import com.google.android.exoplayer2.C;
import ek.b;
import ek.d;
import fk.B;
import fk.C4965h;
import fk.S;
import fk.i0;
import fk.k0;
import fk.o0;
import gk.AbstractC5005c;
import gk.C5006d;
import gk.g;
import gk.k;
import gk.m;
import gk.p;
import gk.s;
import gk.z;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p042bi.y;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b*\b\u0007\u0018\u0000 S2\u00020\u0001:\u0002STB¡\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 B\u0087\u0002\b\u0010\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b\u001f\u0010%J'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b2\u00101R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b3\u00101R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b4\u00101R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b5\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u00108R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b9\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b:\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b;\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b<\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b\u000f\u0010>R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\b\u0010\u0010>R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010B\u001a\u0004\bC\u0010DR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010/\u001a\u0004\bE\u00101\"\u0004\bF\u0010GR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010H\u001a\u0004\bI\u0010JR$\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010=\u001a\u0004\b\u0018\u0010>\"\u0004\bK\u0010LR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\bM\u00108R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010/\u001a\u0004\bN\u00101R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010/\u001a\u0004\bO\u00101R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010/\u001a\u0004\bP\u00101R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\bQ\u00101R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010/\u001a\u0004\bR\u00101¨\u0006U"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Offer;", "Ljava/io/Serializable;", "", "id", "buyParams", "type", "title", "kind", "", "price", "priceFormatted", "callToActionLabel", "url", "period", "", "isFamily", "isStudent", "", "serviceTypes", "", "durationInMilliseconds", "productCode", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "metrics", "isYearly", "introOfferPrice", "priceForDisplay", "freeTrialPeriod", "introOfferPriceForDisplay", "introOfferPeriod", "renewalPeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Offer;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getBuyParams", "getType", "getTitle", "getKind", "Ljava/lang/Float;", "getPrice", "()Ljava/lang/Float;", "getPriceFormatted", "getCallToActionLabel", "getUrl", "getPeriod", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "[Ljava/lang/String;", "getServiceTypes", "()[Ljava/lang/String;", "Ljava/lang/Long;", "getDurationInMilliseconds", "()Ljava/lang/Long;", "getProductCode", "setProductCode", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "getMetrics", "()Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "setYearly", "(Ljava/lang/Boolean;)V", "getIntroOfferPrice", "getPriceForDisplay", "getFreeTrialPeriod", "getIntroOfferPriceForDisplay", "getIntroOfferPeriod", "getRenewalPeriod", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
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
    private static final c<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, new i0(G.f62970a.b(String.class), o0.f58340a), null, null, null, null, null, null, null, null, null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "serializer", "()Lbk/c;", "OffersSerializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;", "Lbk/c;", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Map;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "Lgk/c;", "jsonWithSettings", "Lgk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class OffersSerializer implements c<Map<String, ? extends Offer>> {
            public static final OffersSerializer INSTANCE = new OffersSerializer();
            private static final e descriptor = p088dk.h.b("Offers", new e[0]);
            private static final AbstractC5005c jsonWithSettings = s.a(new a(9));

            private OffersSerializer() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit jsonWithSettings$lambda$0(g Json) {
                l.g(Json, "$this$Json");
                Json.f58912c = true;
                Json.f58916g = true;
                Json.f58913d = true;
                Json.f58911b = false;
                return Unit.f62964a;
            }

            private static final Unit serialize$lambda$25$lambda$24$lambda$23(Offer offer, z addJsonObject) {
                l.g(addJsonObject, "$this$addJsonObject");
                String buyParams = offer.getBuyParams();
                if (buyParams != null) {
                    M.q(addJsonObject, "buyParams", buyParams);
                }
                String kind = offer.getKind();
                if (kind != null) {
                    M.q(addJsonObject, "kind", kind);
                }
                String type = offer.getType();
                if (type != null) {
                    M.q(addJsonObject, "type", type);
                }
                String priceFormatted = offer.getPriceFormatted();
                if (priceFormatted != null) {
                    M.q(addJsonObject, "priceFormatted", priceFormatted);
                }
                Float price = offer.getPrice();
                if (price != null) {
                    addJsonObject.b(m.b(Float.valueOf(price.floatValue())), "price");
                }
                String callToActionLabel = offer.getCallToActionLabel();
                if (callToActionLabel != null) {
                    M.q(addJsonObject, "callToActionLabel", callToActionLabel);
                }
                String url = offer.getUrl();
                if (url != null) {
                    M.q(addJsonObject, "url", url);
                }
                String period = offer.getPeriod();
                if (period != null) {
                    M.q(addJsonObject, "period", period);
                }
                Boolean isFamily = offer.getIsFamily();
                if (isFamily != null) {
                    M.p(addJsonObject, "isFamily", isFamily);
                }
                Boolean isStudent = offer.getIsStudent();
                if (isStudent != null) {
                    M.p(addJsonObject, "isStudent", isStudent);
                }
                String[] serviceTypes = offer.getServiceTypes();
                if (serviceTypes != null) {
                    gk.e eVar = new gk.e();
                    serialize$lambda$25$lambda$24$lambda$23$lambda$14$lambda$13(serviceTypes, eVar);
                    addJsonObject.b(eVar.b(), "serviceTypes");
                }
                String productCode = offer.getProductCode();
                if (productCode != null) {
                    M.q(addJsonObject, "productCode", productCode);
                }
                Boolean isYearly = offer.getIsYearly();
                if (isYearly != null) {
                    M.p(addJsonObject, "isYearly", isYearly);
                }
                Float introOfferPrice = offer.getIntroOfferPrice();
                if (introOfferPrice != null) {
                    addJsonObject.b(m.b(Float.valueOf(introOfferPrice.floatValue())), "introOfferPrice");
                }
                String priceForDisplay = offer.getPriceForDisplay();
                if (priceForDisplay != null) {
                    M.q(addJsonObject, "priceForDisplay", priceForDisplay);
                }
                String freeTrialPeriod = offer.getFreeTrialPeriod();
                if (freeTrialPeriod != null) {
                    M.q(addJsonObject, "freeTrialPeriod", freeTrialPeriod);
                }
                String introOfferPriceForDisplay = offer.getIntroOfferPriceForDisplay();
                if (introOfferPriceForDisplay != null) {
                    M.q(addJsonObject, "introOfferPriceForDisplay", introOfferPriceForDisplay);
                }
                String introOfferPeriod = offer.getIntroOfferPeriod();
                if (introOfferPeriod != null) {
                    M.q(addJsonObject, "introOfferPeriod", introOfferPeriod);
                }
                String renewalPeriod = offer.getRenewalPeriod();
                if (renewalPeriod != null) {
                    M.q(addJsonObject, "renewalPeriod", renewalPeriod);
                }
                return Unit.f62964a;
            }

            private static final Unit serialize$lambda$25$lambda$24$lambda$23$lambda$14$lambda$13(String[] strArr, gk.e putJsonArray) {
                l.g(putJsonArray, "$this$putJsonArray");
                for (String str : strArr) {
                    putJsonArray.a(m.c(str));
                }
                return Unit.f62964a;
            }

            @Override // p044bk.j, p044bk.b
            public e getDescriptor() {
                return descriptor;
            }

            @Override // p044bk.b
            public Map<String, Offer> deserialize(ek.c decoder) {
                gk.l lVar;
                l.g(decoder, "decoder");
                k kVar = decoder instanceof k ? (k) decoder : null;
                y yVar = y.f36259a;
                if (kVar != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object objA = kVar.A();
                    if (objA instanceof C5006d) {
                        for (gk.l lVar2 : (Iterable) objA) {
                            if (lVar2 instanceof gk.y) {
                                gk.l lVar3 = (gk.l) m.k(lVar2).get("merchandisingItemKeys");
                                String strD = (lVar3 == null || (lVar = (gk.l) m.k(lVar3).get("productCode")) == null) ? null : m.l(lVar).d();
                                Offer offer = (Offer) jsonWithSettings.a(Offer.INSTANCE.serializer(), lVar2);
                                if (offer.getProductCode() == null) {
                                    offer.setProductCode(strD);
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
                return yVar;
            }

            @Override // p044bk.j
            public void serialize(d encoder, Map<String, Offer> value) {
                l.g(encoder, "encoder");
                l.g(value, "value");
                p pVar = encoder instanceof p ? (p) encoder : null;
                if (pVar == null) {
                    return;
                }
                gk.e eVar = new gk.e();
                for (Offer offer : value.values()) {
                    z zVar = new z();
                    serialize$lambda$25$lambda$24$lambda$23(offer, zVar);
                    eVar.a(zVar.a());
                }
                pVar.E(eVar.b());
            }
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final c<Offer> serializer() {
            return Offer$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public Offer() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (Float) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String[]) null, (Long) null, (String) null, (Metrics) null, (Boolean) null, (Float) null, (String) null, (String) null, (String) null, (String) null, (String) null, 8388607, (C5263g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Offer self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.id != null) {
            output.Z(serialDesc, 0, o0.f58340a, self.id);
        }
        if (output.u0(serialDesc) || self.buyParams != null) {
            output.Z(serialDesc, 1, o0.f58340a, self.buyParams);
        }
        if (output.u0(serialDesc) || self.type != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.type);
        }
        if (output.u0(serialDesc) || self.title != null) {
            output.Z(serialDesc, 3, o0.f58340a, self.title);
        }
        if (output.u0(serialDesc) || self.kind != null) {
            output.Z(serialDesc, 4, o0.f58340a, self.kind);
        }
        if (output.u0(serialDesc) || self.price != null) {
            output.Z(serialDesc, 5, B.f58260a, self.price);
        }
        if (output.u0(serialDesc) || self.priceFormatted != null) {
            output.Z(serialDesc, 6, o0.f58340a, self.priceFormatted);
        }
        if (output.u0(serialDesc) || self.callToActionLabel != null) {
            output.Z(serialDesc, 7, o0.f58340a, self.callToActionLabel);
        }
        if (output.u0(serialDesc) || self.url != null) {
            output.Z(serialDesc, 8, o0.f58340a, self.url);
        }
        if (output.u0(serialDesc) || self.period != null) {
            output.Z(serialDesc, 9, o0.f58340a, self.period);
        }
        if (output.u0(serialDesc) || self.isFamily != null) {
            output.Z(serialDesc, 10, C4965h.f58317a, self.isFamily);
        }
        if (output.u0(serialDesc) || self.isStudent != null) {
            output.Z(serialDesc, 11, C4965h.f58317a, self.isStudent);
        }
        if (output.u0(serialDesc) || self.serviceTypes != null) {
            output.Z(serialDesc, 12, cVarArr[12], self.serviceTypes);
        }
        if (output.u0(serialDesc) || self.durationInMilliseconds != null) {
            output.Z(serialDesc, 13, S.f58280a, self.durationInMilliseconds);
        }
        if (output.u0(serialDesc) || self.productCode != null) {
            output.Z(serialDesc, 14, o0.f58340a, self.productCode);
        }
        if (output.u0(serialDesc) || self.metrics != null) {
            output.Z(serialDesc, 15, Metrics$$serializer.INSTANCE, self.metrics);
        }
        if (output.u0(serialDesc) || self.isYearly != null) {
            output.Z(serialDesc, 16, C4965h.f58317a, self.isYearly);
        }
        if (output.u0(serialDesc) || self.introOfferPrice != null) {
            output.Z(serialDesc, 17, B.f58260a, self.introOfferPrice);
        }
        if (output.u0(serialDesc) || self.priceForDisplay != null) {
            output.Z(serialDesc, 18, o0.f58340a, self.priceForDisplay);
        }
        if (output.u0(serialDesc) || self.freeTrialPeriod != null) {
            output.Z(serialDesc, 19, o0.f58340a, self.freeTrialPeriod);
        }
        if (output.u0(serialDesc) || self.introOfferPriceForDisplay != null) {
            output.Z(serialDesc, 20, o0.f58340a, self.introOfferPriceForDisplay);
        }
        if (output.u0(serialDesc) || self.introOfferPeriod != null) {
            output.Z(serialDesc, 21, o0.f58340a, self.introOfferPeriod);
        }
        if (!output.u0(serialDesc) && self.renewalPeriod == null) {
            return;
        }
        output.Z(serialDesc, 22, o0.f58340a, self.renewalPeriod);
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

    public /* synthetic */ Offer(int i10, String str, String str2, String str3, String str4, String str5, Float f10, String str6, String str7, String str8, String str9, Boolean bool, Boolean bool2, String[] strArr, Long l, String str10, Metrics metrics, Boolean bool3, Float f11, String str11, String str12, String str13, String str14, String str15, k0 k0Var) {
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
        if ((i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.isStudent = null;
        } else {
            this.isStudent = bool2;
        }
        if ((i10 & 4096) == 0) {
            this.serviceTypes = null;
        } else {
            this.serviceTypes = strArr;
        }
        if ((i10 & C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.durationInMilliseconds = null;
        } else {
            this.durationInMilliseconds = l;
        }
        if ((i10 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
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

    public /* synthetic */ Offer(String str, String str2, String str3, String str4, String str5, Float f10, String str6, String str7, String str8, String str9, Boolean bool, Boolean bool2, String[] strArr, Long l, String str10, Metrics metrics, Boolean bool3, Float f11, String str11, String str12, String str13, String str14, String str15, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : f10, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & 512) != 0 ? null : str9, (i10 & 1024) != 0 ? null : bool, (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : bool2, (i10 & 4096) != 0 ? null : strArr, (i10 & C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : l, (i10 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : str10, (i10 & 32768) != 0 ? null : metrics, (i10 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : bool3, (i10 & 131072) != 0 ? null : f11, (i10 & 262144) != 0 ? null : str11, (i10 & 524288) != 0 ? null : str12, (i10 & 1048576) != 0 ? null : str13, (i10 & 2097152) != 0 ? null : str14, (i10 & 4194304) != 0 ? null : str15);
    }
}
