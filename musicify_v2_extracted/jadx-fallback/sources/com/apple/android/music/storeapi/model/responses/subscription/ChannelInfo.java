package com.apple.android.music.storeapi.model.responses.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;", "", "isChannelFundedSubscription", "", "carrierName", "", "providerName", "partnerSpecificLink", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getCarrierName", "()Ljava/lang/String;", "getProviderName", "getPartnerSpecificLink", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelInfo {
    private final java.lang.String carrierName;
    private final boolean isChannelFundedSubscription;
    private final java.lang.String partnerSpecificLink;
    private final java.lang.String providerName;

    public ChannelInfo() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public ChannelInfo(boolean r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.isChannelFundedSubscription = r1
            r0.carrierName = r2
            r0.providerName = r3
            r0.partnerSpecificLink = r4
            return
    }

    public /* synthetic */ ChannelInfo(boolean r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            if (r7 == 0) goto L5
            r2 = 0
        L5:
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo copy$default(com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo r0, boolean r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            boolean r1 = r0.isChannelFundedSubscription
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.carrierName
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.String r3 = r0.providerName
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.String r4 = r0.partnerSpecificLink
        L18:
            com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final boolean component1() {
            r0 = this;
            boolean r0 = r0.isChannelFundedSubscription
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.carrierName
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.providerName
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.partnerSpecificLink
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo copy(boolean r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo r0 = new com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo r5 = (com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo) r5
            boolean r1 = r4.isChannelFundedSubscription
            boolean r3 = r5.isChannelFundedSubscription
            if (r1 == r3) goto L13
            return r2
        L13:
            java.lang.String r1 = r4.carrierName
            java.lang.String r3 = r5.carrierName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r4.providerName
            java.lang.String r3 = r5.providerName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.String r4 = r4.partnerSpecificLink
            java.lang.String r5 = r5.partnerSpecificLink
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final java.lang.String getCarrierName() {
            r0 = this;
            java.lang.String r0 = r0.carrierName
            return r0
    }

    public final java.lang.String getPartnerSpecificLink() {
            r0 = this;
            java.lang.String r0 = r0.partnerSpecificLink
            return r0
    }

    public final java.lang.String getProviderName() {
            r0 = this;
            java.lang.String r0 = r0.providerName
            return r0
    }

    public int hashCode() {
            r3 = this;
            boolean r0 = r3.isChannelFundedSubscription
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            java.lang.String r1 = r3.carrierName
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = r1.hashCode()
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.providerName
            if (r1 != 0) goto L1c
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.partnerSpecificLink
            if (r3 != 0) goto L28
            goto L2c
        L28:
            int r2 = r3.hashCode()
        L2c:
            int r0 = r0 + r2
            return r0
    }

    public final boolean isChannelFundedSubscription() {
            r0 = this;
            boolean r0 = r0.isChannelFundedSubscription
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            boolean r0 = r5.isChannelFundedSubscription
            java.lang.String r1 = r5.carrierName
            java.lang.String r2 = r5.providerName
            java.lang.String r5 = r5.partnerSpecificLink
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "ChannelInfo(isChannelFundedSubscription="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", carrierName="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", providerName="
            r3.append(r0)
            java.lang.String r0 = ", partnerSpecificLink="
            java.lang.String r1 = ")"
            java.lang.String r5 = I3.C1283d.e(r3, r2, r0, r5, r1)
            return r5
    }
}
