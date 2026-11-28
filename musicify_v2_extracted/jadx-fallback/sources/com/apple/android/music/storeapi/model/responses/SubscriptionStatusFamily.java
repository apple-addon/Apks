package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;", "", "hasFamily", "", "isHoH", "hasFamilyGreaterThanOneMember", "<init>", "(ZZZ)V", "getHasFamily", "()Z", "getHasFamilyGreaterThanOneMember", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubscriptionStatusFamily {
    private final boolean hasFamily;
    private final boolean hasFamilyGreaterThanOneMember;
    private final boolean isHoH;

    public SubscriptionStatusFamily() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public SubscriptionStatusFamily(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.hasFamily = r1
            r0.isHoH = r2
            r0.hasFamilyGreaterThanOneMember = r3
            return
    }

    public /* synthetic */ SubscriptionStatusFamily(boolean r2, boolean r3, boolean r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily copy$default(com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r0, boolean r1, boolean r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            boolean r1 = r0.hasFamily
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            boolean r2 = r0.isHoH
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            boolean r3 = r0.hasFamilyGreaterThanOneMember
        L12:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final boolean component1() {
            r0 = this;
            boolean r0 = r0.hasFamily
            return r0
    }

    public final boolean component2() {
            r0 = this;
            boolean r0 = r0.isHoH
            return r0
    }

    public final boolean component3() {
            r0 = this;
            boolean r0 = r0.hasFamilyGreaterThanOneMember
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily copy(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r0 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r5 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily) r5
            boolean r1 = r4.hasFamily
            boolean r3 = r5.hasFamily
            if (r1 == r3) goto L13
            return r2
        L13:
            boolean r1 = r4.isHoH
            boolean r3 = r5.isHoH
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r4 = r4.hasFamilyGreaterThanOneMember
            boolean r5 = r5.hasFamilyGreaterThanOneMember
            if (r4 == r5) goto L21
            return r2
        L21:
            return r0
    }

    public final boolean getHasFamily() {
            r0 = this;
            boolean r0 = r0.hasFamily
            return r0
    }

    public final boolean getHasFamilyGreaterThanOneMember() {
            r0 = this;
            boolean r0 = r0.hasFamilyGreaterThanOneMember
            return r0
    }

    public int hashCode() {
            r3 = this;
            boolean r0 = r3.hasFamily
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.isHoH
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.hasFamilyGreaterThanOneMember
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final boolean isHoH() {
            r0 = this;
            boolean r0 = r0.isHoH
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            boolean r0 = r4.hasFamily
            boolean r1 = r4.isHoH
            boolean r4 = r4.hasFamilyGreaterThanOneMember
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "SubscriptionStatusFamily(hasFamily="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", isHoH="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", hasFamilyGreaterThanOneMember="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.C1340h.b(r2, r4, r0)
            return r4
    }
}
