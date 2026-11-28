package com.apple.android.music.commerce.billing.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/PriceInfo;", "", "localizedPrice", "", "priceAmountMicros", "priceCurrencyCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocalizedPrice", "()Ljava/lang/String;", "getPriceAmountMicros", "getPriceCurrencyCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriceInfo {
    private final java.lang.String localizedPrice;
    private final java.lang.String priceAmountMicros;
    private final java.lang.String priceCurrencyCode;

    public PriceInfo(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "localizedPrice"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "priceAmountMicros"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "priceCurrencyCode"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.localizedPrice = r2
            r1.priceAmountMicros = r3
            r1.priceCurrencyCode = r4
            return
    }

    public static /* synthetic */ com.apple.android.music.commerce.billing.network.PriceInfo copy$default(com.apple.android.music.commerce.billing.network.PriceInfo r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.String r1 = r0.localizedPrice
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.priceAmountMicros
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.String r3 = r0.priceCurrencyCode
        L12:
            com.apple.android.music.commerce.billing.network.PriceInfo r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.localizedPrice
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.priceAmountMicros
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.priceCurrencyCode
            return r0
    }

    public final com.apple.android.music.commerce.billing.network.PriceInfo copy(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            java.lang.String r0 = "localizedPrice"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "priceAmountMicros"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "priceCurrencyCode"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.commerce.billing.network.PriceInfo r0 = new com.apple.android.music.commerce.billing.network.PriceInfo
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.commerce.billing.network.PriceInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.commerce.billing.network.PriceInfo r5 = (com.apple.android.music.commerce.billing.network.PriceInfo) r5
            java.lang.String r1 = r4.localizedPrice
            java.lang.String r3 = r5.localizedPrice
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.priceAmountMicros
            java.lang.String r3 = r5.priceAmountMicros
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.priceCurrencyCode
            java.lang.String r5 = r5.priceCurrencyCode
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final java.lang.String getLocalizedPrice() {
            r0 = this;
            java.lang.String r0 = r0.localizedPrice
            return r0
    }

    public final java.lang.String getPriceAmountMicros() {
            r0 = this;
            java.lang.String r0 = r0.priceAmountMicros
            return r0
    }

    public final java.lang.String getPriceCurrencyCode() {
            r0 = this;
            java.lang.String r0 = r0.priceCurrencyCode
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.localizedPrice
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.priceAmountMicros
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.priceCurrencyCode
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.localizedPrice
            java.lang.String r1 = r5.priceAmountMicros
            java.lang.String r5 = r5.priceCurrencyCode
            java.lang.String r2 = "PriceInfo(localizedPrice="
            java.lang.String r3 = ", priceAmountMicros="
            java.lang.String r4 = ", priceCurrencyCode="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            java.lang.String r1 = ")"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }
}
