package com.apple.android.music.commerce.model;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0003H&J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0002\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0002\u0010\u0013J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0017H&J\b\u0010\u001b\u001a\u00020\u0017H&J\b\u0010\u001c\u001a\u00020\u0017H&J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u001e\u001a\u00020\u001fH&J\b\u0010 \u001a\u00020!H&J\n\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0003H\u0016¨\u0006%"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "", "getTitle", "", "getType", "getDescription", "getFreeTrialPeriod", "getIconUrl", "getOriginalPriceFormatted", "getIntroPriceFormatted", "getIntorPricePeriodISO", "getOriginalJson", "getOriginalPrice", "getPriceFormatTemplate", "getPriceCurrencyCode", "getLocalizedIntroOfferPeriod", "getId", "getIntroPriceMicroUnits", "", "()Ljava/lang/Long;", "getOriginalPriceMicroUnits", "getSku", "isSelectedSku", "", "setSelectedSku", "", "isSelected", "isStudent", "isFamily", "getBuyParams", "getProrationMode", "", "getOfferType", "Lcom/apple/android/music/commerce/model/OfferType;", "getExternalOfferId", "setExternalOfferId", "externalOfferId", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface FuseSkuDetails {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        public static String getExternalOfferId(FuseSkuDetails fuseSkuDetails) {
            return null;
        }

        public static void setExternalOfferId(FuseSkuDetails fuseSkuDetails, String externalOfferId) {
            C19981l.m26525g(externalOfferId, "externalOfferId");
        }
    }

    String getBuyParams();

    String getDescription();

    String getExternalOfferId();

    String getFreeTrialPeriod();

    String getIconUrl();

    String getId();

    String getIntorPricePeriodISO();

    String getIntroPriceFormatted();

    Long getIntroPriceMicroUnits();

    String getLocalizedIntroOfferPeriod();

    OfferType getOfferType();

    String getOriginalJson();

    String getOriginalPrice();

    String getOriginalPriceFormatted();

    Long getOriginalPriceMicroUnits();

    String getPriceCurrencyCode();

    String getPriceFormatTemplate();

    int getProrationMode();

    String getSku();

    String getTitle();

    String getType();

    boolean isFamily();

    boolean isSelectedSku();

    boolean isStudent();

    void setExternalOfferId(String externalOfferId);

    void setSelectedSku(boolean isSelected);
}
