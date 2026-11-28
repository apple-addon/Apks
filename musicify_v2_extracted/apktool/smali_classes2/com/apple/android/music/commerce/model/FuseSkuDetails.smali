.class public interface abstract Lcom/apple/android/music/commerce/model/FuseSkuDetails;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/model/FuseSkuDetails$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000e\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0008\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u000c\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0003H&J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&\u00a2\u0006\u0002\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0012H&\u00a2\u0006\u0002\u0010\u0013J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0003H&J\u0008\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0017H&J\u0008\u0010\u001b\u001a\u00020\u0017H&J\u0008\u0010\u001c\u001a\u00020\u0017H&J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0003H&J\u0008\u0010\u001e\u001a\u00020\u001fH&J\u0008\u0010 \u001a\u00020!H&J\n\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0003H\u0016\u00a8\u0006%"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "",
        "getTitle",
        "",
        "getType",
        "getDescription",
        "getFreeTrialPeriod",
        "getIconUrl",
        "getOriginalPriceFormatted",
        "getIntroPriceFormatted",
        "getIntorPricePeriodISO",
        "getOriginalJson",
        "getOriginalPrice",
        "getPriceFormatTemplate",
        "getPriceCurrencyCode",
        "getLocalizedIntroOfferPeriod",
        "getId",
        "getIntroPriceMicroUnits",
        "",
        "()Ljava/lang/Long;",
        "getOriginalPriceMicroUnits",
        "getSku",
        "isSelectedSku",
        "",
        "setSelectedSku",
        "",
        "isSelected",
        "isStudent",
        "isFamily",
        "getBuyParams",
        "getProrationMode",
        "",
        "getOfferType",
        "Lcom/apple/android/music/commerce/model/OfferType;",
        "getExternalOfferId",
        "setExternalOfferId",
        "externalOfferId",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract getBuyParams()Ljava/lang/String;
.end method

.method public abstract getDescription()Ljava/lang/String;
.end method

.method public abstract getExternalOfferId()Ljava/lang/String;
.end method

.method public abstract getFreeTrialPeriod()Ljava/lang/String;
.end method

.method public abstract getIconUrl()Ljava/lang/String;
.end method

.method public abstract getId()Ljava/lang/String;
.end method

.method public abstract getIntorPricePeriodISO()Ljava/lang/String;
.end method

.method public abstract getIntroPriceFormatted()Ljava/lang/String;
.end method

.method public abstract getIntroPriceMicroUnits()Ljava/lang/Long;
.end method

.method public abstract getLocalizedIntroOfferPeriod()Ljava/lang/String;
.end method

.method public abstract getOfferType()Lcom/apple/android/music/commerce/model/OfferType;
.end method

.method public abstract getOriginalJson()Ljava/lang/String;
.end method

.method public abstract getOriginalPrice()Ljava/lang/String;
.end method

.method public abstract getOriginalPriceFormatted()Ljava/lang/String;
.end method

.method public abstract getOriginalPriceMicroUnits()Ljava/lang/Long;
.end method

.method public abstract getPriceCurrencyCode()Ljava/lang/String;
.end method

.method public abstract getPriceFormatTemplate()Ljava/lang/String;
.end method

.method public abstract getProrationMode()I
.end method

.method public abstract getSku()Ljava/lang/String;
.end method

.method public abstract getTitle()Ljava/lang/String;
.end method

.method public abstract getType()Ljava/lang/String;
.end method

.method public abstract isFamily()Z
.end method

.method public abstract isSelectedSku()Z
.end method

.method public abstract isStudent()Z
.end method

.method public abstract setExternalOfferId(Ljava/lang/String;)V
.end method

.method public abstract setSelectedSku(Z)V
.end method
