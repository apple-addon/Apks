package com.apple.android.music.storeapi.model.responses.social;

import com.apple.android.music.playback.queue.LookupType;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/StorePlatformData;", "", LookupType.LOCKUP, "Lcom/apple/android/music/storeapi/model/responses/social/LockupContainer;", "product", "Lcom/apple/android/music/storeapi/model/responses/social/ProductContainer;", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/social/LockupContainer;Lcom/apple/android/music/storeapi/model/responses/social/ProductContainer;)V", "getLockup", "()Lcom/apple/android/music/storeapi/model/responses/social/LockupContainer;", "getProduct", "()Lcom/apple/android/music/storeapi/model/responses/social/ProductContainer;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class StorePlatformData {
    private final LockupContainer lockup;
    private final ProductContainer product;

    /* JADX WARN: Multi-variable type inference failed */
    public StorePlatformData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ StorePlatformData copy$default(StorePlatformData storePlatformData, LockupContainer lockupContainer, ProductContainer productContainer, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lockupContainer = storePlatformData.lockup;
        }
        if ((i10 & 2) != 0) {
            productContainer = storePlatformData.product;
        }
        return storePlatformData.copy(lockupContainer, productContainer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LockupContainer getLockup() {
        return this.lockup;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProductContainer getProduct() {
        return this.product;
    }

    public final StorePlatformData copy(LockupContainer lockup, ProductContainer product) {
        return new StorePlatformData(lockup, product);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorePlatformData)) {
            return false;
        }
        StorePlatformData storePlatformData = (StorePlatformData) other;
        return C19981l.m26521c(this.lockup, storePlatformData.lockup) && C19981l.m26521c(this.product, storePlatformData.product);
    }

    public final LockupContainer getLockup() {
        return this.lockup;
    }

    public final ProductContainer getProduct() {
        return this.product;
    }

    public int hashCode() {
        LockupContainer lockupContainer = this.lockup;
        int iHashCode = (lockupContainer == null ? 0 : lockupContainer.hashCode()) * 31;
        ProductContainer productContainer = this.product;
        return iHashCode + (productContainer != null ? productContainer.hashCode() : 0);
    }

    public String toString() {
        return "StorePlatformData(lockup=" + this.lockup + ", product=" + this.product + ")";
    }

    public StorePlatformData(LockupContainer lockupContainer, ProductContainer productContainer) {
        this.lockup = lockupContainer;
        this.product = productContainer;
    }

    public /* synthetic */ StorePlatformData(LockupContainer lockupContainer, ProductContainer productContainer, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : lockupContainer, (i10 & 2) != 0 ? null : productContainer);
    }
}
