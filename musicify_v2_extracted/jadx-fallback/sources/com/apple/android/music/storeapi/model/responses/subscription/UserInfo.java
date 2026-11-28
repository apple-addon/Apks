package com.apple.android.music.storeapi.model.responses.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;", "", "isEligibleForFreeTrial", "", "isStudent", "isValidStudent", "partnerSubscriptionInfo", "Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;", "<init>", "(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;)V", "()Z", "getPartnerSubscriptionInfo", "()Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserInfo {
    private final boolean isEligibleForFreeTrial;
    private final boolean isStudent;
    private final boolean isValidStudent;

    @com.google.gson.annotations.SerializedName("subscriptionInfo")
    private final com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo partnerSubscriptionInfo;

    public UserInfo() {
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

    public UserInfo(boolean r1, boolean r2, boolean r3, com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r4) {
            r0 = this;
            r0.<init>()
            r0.isEligibleForFreeTrial = r1
            r0.isStudent = r2
            r0.isValidStudent = r3
            r0.partnerSubscriptionInfo = r4
            return
    }

    public /* synthetic */ UserInfo(boolean r2, boolean r3, boolean r4, com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = 0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.subscription.UserInfo copy$default(com.apple.android.music.storeapi.model.responses.subscription.UserInfo r0, boolean r1, boolean r2, boolean r3, com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            boolean r1 = r0.isEligibleForFreeTrial
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            boolean r2 = r0.isStudent
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            boolean r3 = r0.isValidStudent
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r4 = r0.partnerSubscriptionInfo
        L18:
            com.apple.android.music.storeapi.model.responses.subscription.UserInfo r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final boolean component1() {
            r0 = this;
            boolean r0 = r0.isEligibleForFreeTrial
            return r0
    }

    public final boolean component2() {
            r0 = this;
            boolean r0 = r0.isStudent
            return r0
    }

    public final boolean component3() {
            r0 = this;
            boolean r0 = r0.isValidStudent
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo component4() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r0 = r0.partnerSubscriptionInfo
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.subscription.UserInfo copy(boolean r1, boolean r2, boolean r3, com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r4) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.subscription.UserInfo r0 = new com.apple.android.music.storeapi.model.responses.subscription.UserInfo
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.subscription.UserInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.subscription.UserInfo r5 = (com.apple.android.music.storeapi.model.responses.subscription.UserInfo) r5
            boolean r1 = r4.isEligibleForFreeTrial
            boolean r3 = r5.isEligibleForFreeTrial
            if (r1 == r3) goto L13
            return r2
        L13:
            boolean r1 = r4.isStudent
            boolean r3 = r5.isStudent
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r1 = r4.isValidStudent
            boolean r3 = r5.isValidStudent
            if (r1 == r3) goto L21
            return r2
        L21:
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r4 = r4.partnerSubscriptionInfo
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r5 = r5.partnerSubscriptionInfo
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2c
            return r2
        L2c:
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo getPartnerSubscriptionInfo() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r0 = r0.partnerSubscriptionInfo
            return r0
    }

    public int hashCode() {
            r3 = this;
            boolean r0 = r3.isEligibleForFreeTrial
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.isStudent
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.isValidStudent
            int r0 = F9.j.b(r0, r1, r2)
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r3 = r3.partnerSubscriptionInfo
            if (r3 != 0) goto L1b
            r3 = 0
            goto L1f
        L1b:
            int r3 = r3.hashCode()
        L1f:
            int r0 = r0 + r3
            return r0
    }

    public final boolean isEligibleForFreeTrial() {
            r0 = this;
            boolean r0 = r0.isEligibleForFreeTrial
            return r0
    }

    public final boolean isStudent() {
            r0 = this;
            boolean r0 = r0.isStudent
            return r0
    }

    public final boolean isValidStudent() {
            r0 = this;
            boolean r0 = r0.isValidStudent
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            boolean r0 = r5.isEligibleForFreeTrial
            boolean r1 = r5.isStudent
            boolean r2 = r5.isValidStudent
            com.apple.android.music.storeapi.model.responses.subscription.PartnerSubscriptionInfo r5 = r5.partnerSubscriptionInfo
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "UserInfo(isEligibleForFreeTrial="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", isStudent="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", isValidStudent="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = ", partnerSubscriptionInfo="
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = ")"
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}
