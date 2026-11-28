package com.apple.android.music.commerce.model;

import com.apple.mediaservices.amskit.AMSException;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/DeviceOffer;", "", "<init>", "()V", "offerIdentifier", "", "getOfferIdentifier", "()Ljava/lang/String;", "setOfferIdentifier", "(Ljava/lang/String;)V", "adamId", "getAdamId", "setAdamId", AMSException.ErrorDescription, "getDescription", "setDescription", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DeviceOffer {
    private String adamId;
    private String description;
    private String offerIdentifier;

    public final String getAdamId() {
        return this.adamId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getOfferIdentifier() {
        return this.offerIdentifier;
    }

    public final void setAdamId(String str) {
        this.adamId = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setOfferIdentifier(String str) {
        this.offerIdentifier = str;
    }
}
