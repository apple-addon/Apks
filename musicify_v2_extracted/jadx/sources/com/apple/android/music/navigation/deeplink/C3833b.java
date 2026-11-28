package com.apple.android.music.navigation.deeplink;

import H.C1151a;
import J3.C1340h;
import O4.L;
import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.EnumC3570z;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3833b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f45602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC3570z f45603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L f45604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f45605e;

    public C3833b(int i10, Bundle bundle, EnumC3570z enumC3570z, L l, boolean z10, int i11) {
        bundle = (i11 & 2) != 0 ? null : bundle;
        enumC3570z = (i11 & 4) != 0 ? null : enumC3570z;
        l = (i11 & 8) != 0 ? null : l;
        z10 = (i11 & 16) != 0 ? false : z10;
        this.f45601a = i10;
        this.f45602b = bundle;
        this.f45603c = enumC3570z;
        this.f45604d = l;
        this.f45605e = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3833b)) {
            return false;
        }
        C3833b c3833b = (C3833b) obj;
        return this.f45601a == c3833b.f45601a && kotlin.jvm.internal.l.c(this.f45602b, c3833b.f45602b) && this.f45603c == c3833b.f45603c && kotlin.jvm.internal.l.c(this.f45604d, c3833b.f45604d) && this.f45605e == c3833b.f45605e;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f45601a) * 31;
        Bundle bundle = this.f45602b;
        int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
        EnumC3570z enumC3570z = this.f45603c;
        int iHashCode3 = (iHashCode2 + (enumC3570z == null ? 0 : enumC3570z.hashCode())) * 31;
        L l = this.f45604d;
        return Boolean.hashCode(this.f45605e) + ((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String resourceName;
        int i10 = this.f45601a;
        if (i10 != 0) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            resourceName = AppleMusicApplication.a.a().getResources().getResourceName(i10);
            kotlin.jvm.internal.l.d(resourceName);
        } else {
            resourceName = "";
        }
        StringBuilder sbH = C1151a.h("DeepLink(destinationId=", resourceName, ", selectBottomTab=");
        sbH.append(this.f45603c);
        sbH.append(", args=");
        sbH.append(this.f45602b);
        sbH.append(", isActivityLevelNavigate=");
        return C1340h.b(sbH, this.f45605e, ")");
    }
}
