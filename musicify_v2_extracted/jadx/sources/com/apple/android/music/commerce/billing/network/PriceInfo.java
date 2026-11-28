package com.apple.android.music.commerce.billing.network;

import A6.m;
import J3.B;
import J3.C;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/PriceInfo;", "", "localizedPrice", "", "priceAmountMicros", "priceCurrencyCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocalizedPrice", "()Ljava/lang/String;", "getPriceAmountMicros", "getPriceCurrencyCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PriceInfo {
    private final String localizedPrice;
    private final String priceAmountMicros;
    private final String priceCurrencyCode;

    public PriceInfo(String localizedPrice, String priceAmountMicros, String priceCurrencyCode) {
        l.g(localizedPrice, "localizedPrice");
        l.g(priceAmountMicros, "priceAmountMicros");
        l.g(priceCurrencyCode, "priceCurrencyCode");
        this.localizedPrice = localizedPrice;
        this.priceAmountMicros = priceAmountMicros;
        this.priceCurrencyCode = priceCurrencyCode;
    }

    public static /* synthetic */ PriceInfo copy$default(PriceInfo priceInfo, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = priceInfo.localizedPrice;
        }
        if ((i10 & 2) != 0) {
            str2 = priceInfo.priceAmountMicros;
        }
        if ((i10 & 4) != 0) {
            str3 = priceInfo.priceCurrencyCode;
        }
        return priceInfo.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocalizedPrice() {
        return this.localizedPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPriceAmountMicros() {
        return this.priceAmountMicros;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPriceCurrencyCode() {
        return this.priceCurrencyCode;
    }

    public final PriceInfo copy(String localizedPrice, String priceAmountMicros, String priceCurrencyCode) {
        l.g(localizedPrice, "localizedPrice");
        l.g(priceAmountMicros, "priceAmountMicros");
        l.g(priceCurrencyCode, "priceCurrencyCode");
        return new PriceInfo(localizedPrice, priceAmountMicros, priceCurrencyCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInfo)) {
            return false;
        }
        PriceInfo priceInfo = (PriceInfo) other;
        return l.c(this.localizedPrice, priceInfo.localizedPrice) && l.c(this.priceAmountMicros, priceInfo.priceAmountMicros) && l.c(this.priceCurrencyCode, priceInfo.priceCurrencyCode);
    }

    public final String getLocalizedPrice() {
        return this.localizedPrice;
    }

    public final String getPriceAmountMicros() {
        return this.priceAmountMicros;
    }

    public final String getPriceCurrencyCode() {
        return this.priceCurrencyCode;
    }

    public int hashCode() {
        return this.priceCurrencyCode.hashCode() + C.a(this.localizedPrice.hashCode() * 31, 31, this.priceAmountMicros);
    }

    public String toString() {
        String str = this.localizedPrice;
        String str2 = this.priceAmountMicros;
        return B.a(m.b("PriceInfo(localizedPrice=", str, ", priceAmountMicros=", str2, ", priceCurrencyCode="), this.priceCurrencyCode, ")");
    }
}
