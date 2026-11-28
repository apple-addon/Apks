package com.apple.android.music.storeapi.model.responses.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/StorePlatformData;", "", "lockup", "Lcom/apple/android/music/storeapi/model/responses/social/LockupContainer;", "product", "Lcom/apple/android/music/storeapi/model/responses/social/ProductContainer;", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/social/LockupContainer;Lcom/apple/android/music/storeapi/model/responses/social/ProductContainer;)V", "getLockup", "()Lcom/apple/android/music/storeapi/model/responses/social/LockupContainer;", "getProduct", "()Lcom/apple/android/music/storeapi/model/responses/social/ProductContainer;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StorePlatformData {
    private final com.apple.android.music.storeapi.model.responses.social.LockupContainer lockup;
    private final com.apple.android.music.storeapi.model.responses.social.ProductContainer product;

    public StorePlatformData() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public StorePlatformData(com.apple.android.music.storeapi.model.responses.social.LockupContainer r1, com.apple.android.music.storeapi.model.responses.social.ProductContainer r2) {
            r0 = this;
            r0.<init>()
            r0.lockup = r1
            r0.product = r2
            return
    }

    public /* synthetic */ StorePlatformData(com.apple.android.music.storeapi.model.responses.social.LockupContainer r2, com.apple.android.music.storeapi.model.responses.social.ProductContainer r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.social.StorePlatformData copy$default(com.apple.android.music.storeapi.model.responses.social.StorePlatformData r0, com.apple.android.music.storeapi.model.responses.social.LockupContainer r1, com.apple.android.music.storeapi.model.responses.social.ProductContainer r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            com.apple.android.music.storeapi.model.responses.social.LockupContainer r1 = r0.lockup
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            com.apple.android.music.storeapi.model.responses.social.ProductContainer r2 = r0.product
        Lc:
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r0 = r0.copy(r1, r2)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.LockupContainer component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.LockupContainer r0 = r0.lockup
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.ProductContainer component2() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.ProductContainer r0 = r0.product
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.StorePlatformData copy(com.apple.android.music.storeapi.model.responses.social.LockupContainer r1, com.apple.android.music.storeapi.model.responses.social.ProductContainer r2) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r0 = new com.apple.android.music.storeapi.model.responses.social.StorePlatformData
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.social.StorePlatformData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.social.StorePlatformData r5 = (com.apple.android.music.storeapi.model.responses.social.StorePlatformData) r5
            com.apple.android.music.storeapi.model.responses.social.LockupContainer r1 = r4.lockup
            com.apple.android.music.storeapi.model.responses.social.LockupContainer r3 = r5.lockup
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.android.music.storeapi.model.responses.social.ProductContainer r4 = r4.product
            com.apple.android.music.storeapi.model.responses.social.ProductContainer r5 = r5.product
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.LockupContainer getLockup() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.LockupContainer r0 = r0.lockup
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.social.ProductContainer getProduct() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.social.ProductContainer r0 = r0.product
            return r0
    }

    public int hashCode() {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.social.LockupContainer r0 = r2.lockup
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.responses.social.ProductContainer r2 = r2.product
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            com.apple.android.music.storeapi.model.responses.social.LockupContainer r0 = r3.lockup
            com.apple.android.music.storeapi.model.responses.social.ProductContainer r3 = r3.product
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "StorePlatformData(lockup="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", product="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
