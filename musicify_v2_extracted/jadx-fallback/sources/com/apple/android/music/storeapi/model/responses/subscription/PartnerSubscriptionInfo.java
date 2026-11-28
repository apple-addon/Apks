package com.apple.android.music.storeapi.model.responses.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;", "", "currentSkuId", "", "renewingSkuId", "isAutoRenewing", "", "isActive", "isOnFreeTrial", "expireDateMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZJ)V", "getCurrentSkuId", "()Ljava/lang/String;", "getRenewingSkuId", "()Z", "getExpireDateMillis", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PartnerSubscriptionInfo {
    private final java.lang.String currentSkuId;
    private final long expireDateMillis;
    private final boolean isActive;
    private final boolean isAutoRenewing;
    private final boolean isOnFreeTrial;
    private final java.lang.String renewingSkuId;

    public PartnerSubscriptionInfo() {
            r10 = this;
            r8 = 63
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            return
    }

    public PartnerSubscriptionInfo(java.lang.String r1, java.lang.String r2, boolean r3, boolean r4, boolean r5, long r6) {
            r0 = this;
            r0.<init>()
            r0.currentSkuId = r1
            r0.renewingSkuId = r2
            r0.isAutoRenewing = r3
            r0.isActive = r4
            r0.isOnFreeTrial = r5
            r0.expireDateMillis = r6
            return
    }

    public /* synthetic */ PartnerSubscriptionInfo(java.lang.String r2, java.lang.String r3, boolean r4, boolean r5, boolean r6, long r7, int r9, kotlin.jvm.internal.C5263g r10) {
            r1 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L6
            r2 = r0
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lb
            r3 = r0
        Lb:
            r10 = r9 & 4
            r0 = 0
            if (r10 == 0) goto L11
            r4 = r0
        L11:
            r10 = r9 & 8
            if (r10 == 0) goto L16
            r5 = r0
        L16:
            r10 = r9 & 16
            if (r10 == 0) goto L1b
            r6 = r0
        L1b:
            r9 = r9 & 32
            if (r9 == 0) goto L21
            r7 = 0
        L21:
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo copy$default(com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r0, java.lang.String r1, java.lang.String r2, boolean r3, boolean r4, boolean r5, long r6, int r8, java.lang.Object r9) {
            r9 = r8 & 1
            if (r9 == 0) goto L6
            java.lang.String r1 = r0.currentSkuId
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            java.lang.String r2 = r0.renewingSkuId
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            boolean r3 = r0.isAutoRenewing
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            boolean r4 = r0.isActive
        L18:
            r9 = r8 & 16
            if (r9 == 0) goto L1e
            boolean r5 = r0.isOnFreeTrial
        L1e:
            r8 = r8 & 32
            if (r8 == 0) goto L24
            long r6 = r0.expireDateMillis
        L24:
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r0 = r2.copy(r3, r4, r5, r6, r7, r8)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.currentSkuId
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.renewingSkuId
            return r0
    }

    public final boolean component3() {
            r0 = this;
            boolean r0 = r0.isAutoRenewing
            return r0
    }

    public final boolean component4() {
            r0 = this;
            boolean r0 = r0.isActive
            return r0
    }

    public final boolean component5() {
            r0 = this;
            boolean r0 = r0.isOnFreeTrial
            return r0
    }

    public final long component6() {
            r2 = this;
            long r0 = r2.expireDateMillis
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo copy(java.lang.String r1, java.lang.String r2, boolean r3, boolean r4, boolean r5, long r6) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r0 = new com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r6 = (com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo) r6
            java.lang.String r1 = r5.currentSkuId
            java.lang.String r3 = r6.currentSkuId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r5.renewingSkuId
            java.lang.String r3 = r6.renewingSkuId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r5.isAutoRenewing
            boolean r3 = r6.isAutoRenewing
            if (r1 == r3) goto L29
            return r2
        L29:
            boolean r1 = r5.isActive
            boolean r3 = r6.isActive
            if (r1 == r3) goto L30
            return r2
        L30:
            boolean r1 = r5.isOnFreeTrial
            boolean r3 = r6.isOnFreeTrial
            if (r1 == r3) goto L37
            return r2
        L37:
            long r3 = r5.expireDateMillis
            long r5 = r6.expireDateMillis
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L40
            return r2
        L40:
            return r0
    }

    public final java.lang.String getCurrentSkuId() {
            r0 = this;
            java.lang.String r0 = r0.currentSkuId
            return r0
    }

    public final long getExpireDateMillis() {
            r2 = this;
            long r0 = r2.expireDateMillis
            return r0
    }

    public final java.lang.String getRenewingSkuId() {
            r0 = this;
            java.lang.String r0 = r0.renewingSkuId
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.currentSkuId
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            java.lang.String r3 = r4.renewingSkuId
            if (r3 != 0) goto L13
            goto L17
        L13:
            int r1 = r3.hashCode()
        L17:
            int r0 = r0 + r1
            int r0 = r0 * r2
            boolean r1 = r4.isAutoRenewing
            int r0 = F9.j.b(r0, r2, r1)
            boolean r1 = r4.isActive
            int r0 = F9.j.b(r0, r2, r1)
            boolean r1 = r4.isOnFreeTrial
            int r0 = F9.j.b(r0, r2, r1)
            long r1 = r4.expireDateMillis
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final boolean isActive() {
            r0 = this;
            boolean r0 = r0.isActive
            return r0
    }

    public final boolean isAutoRenewing() {
            r0 = this;
            boolean r0 = r0.isAutoRenewing
            return r0
    }

    public final boolean isOnFreeTrial() {
            r0 = this;
            boolean r0 = r0.isOnFreeTrial
            return r0
    }

    public java.lang.String toString() {
            r9 = this;
            java.lang.String r0 = r9.currentSkuId
            java.lang.String r1 = r9.renewingSkuId
            boolean r2 = r9.isAutoRenewing
            boolean r3 = r9.isActive
            boolean r4 = r9.isOnFreeTrial
            long r5 = r9.expireDateMillis
            java.lang.String r9 = "PartnerSubscriptionInfo(currentSkuId="
            java.lang.String r7 = ", renewingSkuId="
            java.lang.String r8 = ", isAutoRenewing="
            java.lang.StringBuilder r9 = A6.m.b(r9, r0, r7, r1, r8)
            r9.append(r2)
            java.lang.String r0 = ", isActive="
            r9.append(r0)
            r9.append(r3)
            java.lang.String r0 = ", isOnFreeTrial="
            r9.append(r0)
            r9.append(r4)
            java.lang.String r0 = ", expireDateMillis="
            r9.append(r0)
            r9.append(r5)
            java.lang.String r0 = ")"
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            return r9
    }
}
