package com.apple.android.music.navigation.deeplink;

import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.EnumC12179z;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p195J3.C2501h;
import p298O4.C4355L;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13394b {

    /* JADX INFO: renamed from: a */
    public final int f46849a;

    /* JADX INFO: renamed from: b */
    public final Bundle f46850b;

    /* JADX INFO: renamed from: c */
    public final EnumC12179z f46851c;

    /* JADX INFO: renamed from: d */
    public final C4355L f46852d;

    /* JADX INFO: renamed from: e */
    public final boolean f46853e;

    public C13394b(int i10, Bundle bundle, EnumC12179z enumC12179z, C4355L c4355l, boolean z10, int i11) {
        bundle = (i11 & 2) != 0 ? null : bundle;
        enumC12179z = (i11 & 4) != 0 ? null : enumC12179z;
        c4355l = (i11 & 8) != 0 ? null : c4355l;
        z10 = (i11 & 16) != 0 ? false : z10;
        this.f46849a = i10;
        this.f46850b = bundle;
        this.f46851c = enumC12179z;
        this.f46852d = c4355l;
        this.f46853e = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13394b)) {
            return false;
        }
        C13394b c13394b = (C13394b) obj;
        return this.f46849a == c13394b.f46849a && C19981l.m26521c(this.f46850b, c13394b.f46850b) && this.f46851c == c13394b.f46851c && C19981l.m26521c(this.f46852d, c13394b.f46852d) && this.f46853e == c13394b.f46853e;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f46849a) * 31;
        Bundle bundle = this.f46850b;
        int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
        EnumC12179z enumC12179z = this.f46851c;
        int iHashCode3 = (iHashCode2 + (enumC12179z == null ? 0 : enumC12179z.hashCode())) * 31;
        C4355L c4355l = this.f46852d;
        return Boolean.hashCode(this.f46853e) + ((iHashCode3 + (c4355l != null ? c4355l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String resourceName;
        int i10 = this.f46849a;
        if (i10 != 0) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            resourceName = AppleMusicApplication.C10541a.m15193a().getResources().getResourceName(i10);
            C19981l.m26522d(resourceName);
        } else {
            resourceName = "";
        }
        StringBuilder sbM3022h = C1787a.m3022h("DeepLink(destinationId=", resourceName, ", selectBottomTab=");
        sbM3022h.append(this.f46851c);
        sbM3022h.append(", args=");
        sbM3022h.append(this.f46850b);
        sbM3022h.append(", isActivityLevelNavigate=");
        return C2501h.m3991b(sbM3022h, this.f46853e, ")");
    }
}
