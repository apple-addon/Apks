package com.apple.android.music.storeapi.model.responses;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p118F9.C1364j;
import p195J3.C2501h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;", "", "hasFamily", "", "isHoH", "hasFamilyGreaterThanOneMember", "<init>", "(ZZZ)V", "getHasFamily", "()Z", "getHasFamilyGreaterThanOneMember", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SubscriptionStatusFamily {
    private final boolean hasFamily;
    private final boolean hasFamilyGreaterThanOneMember;
    private final boolean isHoH;

    public SubscriptionStatusFamily() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ SubscriptionStatusFamily copy$default(SubscriptionStatusFamily subscriptionStatusFamily, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = subscriptionStatusFamily.hasFamily;
        }
        if ((i10 & 2) != 0) {
            z11 = subscriptionStatusFamily.isHoH;
        }
        if ((i10 & 4) != 0) {
            z12 = subscriptionStatusFamily.hasFamilyGreaterThanOneMember;
        }
        return subscriptionStatusFamily.copy(z10, z11, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasFamily() {
        return this.hasFamily;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsHoH() {
        return this.isHoH;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasFamilyGreaterThanOneMember() {
        return this.hasFamilyGreaterThanOneMember;
    }

    public final SubscriptionStatusFamily copy(boolean hasFamily, boolean isHoH, boolean hasFamilyGreaterThanOneMember) {
        return new SubscriptionStatusFamily(hasFamily, isHoH, hasFamilyGreaterThanOneMember);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionStatusFamily)) {
            return false;
        }
        SubscriptionStatusFamily subscriptionStatusFamily = (SubscriptionStatusFamily) other;
        return this.hasFamily == subscriptionStatusFamily.hasFamily && this.isHoH == subscriptionStatusFamily.isHoH && this.hasFamilyGreaterThanOneMember == subscriptionStatusFamily.hasFamilyGreaterThanOneMember;
    }

    public final boolean getHasFamily() {
        return this.hasFamily;
    }

    public final boolean getHasFamilyGreaterThanOneMember() {
        return this.hasFamilyGreaterThanOneMember;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasFamilyGreaterThanOneMember) + C1364j.m2296b(Boolean.hashCode(this.hasFamily) * 31, 31, this.isHoH);
    }

    public final boolean isHoH() {
        return this.isHoH;
    }

    public String toString() {
        boolean z10 = this.hasFamily;
        boolean z11 = this.isHoH;
        boolean z12 = this.hasFamilyGreaterThanOneMember;
        StringBuilder sb2 = new StringBuilder("SubscriptionStatusFamily(hasFamily=");
        sb2.append(z10);
        sb2.append(", isHoH=");
        sb2.append(z11);
        sb2.append(", hasFamilyGreaterThanOneMember=");
        return C2501h.m3991b(sb2, z12, ")");
    }

    public SubscriptionStatusFamily(boolean z10, boolean z11, boolean z12) {
        this.hasFamily = z10;
        this.isHoH = z11;
        this.hasFamilyGreaterThanOneMember = z12;
    }

    public /* synthetic */ SubscriptionStatusFamily(boolean z10, boolean z11, boolean z12, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12);
    }
}
