package p379S1;

import com.google.android.exoplayer2.C16311C;
import p118F9.C1364j;
import p984z0.C25551T;

/* JADX INFO: renamed from: S1.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5695T {

    /* JADX INFO: renamed from: a */
    public final int f19275a;

    /* JADX INFO: renamed from: b */
    public final boolean f19276b;

    /* JADX INFO: renamed from: c */
    public final boolean f19277c;

    /* JADX INFO: renamed from: d */
    public final boolean f19278d;

    /* JADX INFO: renamed from: e */
    public final boolean f19279e;

    public C5695T(boolean z10, int i10) {
        this((i10 & 1) != 0 ? false : z10, EnumC5696U.Inherit, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5695T)) {
            return false;
        }
        C5695T c5695t = (C5695T) obj;
        return this.f19275a == c5695t.f19275a && this.f19276b == c5695t.f19276b && this.f19277c == c5695t.f19277c && this.f19278d == c5695t.f19278d && this.f19279e == c5695t.f19279e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(this.f19275a * 31, 31, this.f19276b), 31, this.f19277c), 31, this.f19278d), 31, this.f19279e);
    }

    public C5695T(boolean z10, EnumC5696U enumC5696U, boolean z11) {
        C25551T c25551t = C5708k.f19299a;
        int i10 = !z10 ? 262152 : 262144;
        i10 = enumC5696U == EnumC5696U.SecureOn ? i10 | C16311C.ROLE_FLAG_EASY_TO_READ : i10;
        i10 = z11 ? i10 : i10 | 512;
        boolean z12 = enumC5696U == EnumC5696U.Inherit;
        this.f19275a = i10;
        this.f19276b = z12;
        this.f19277c = true;
        this.f19278d = true;
        this.f19279e = true;
    }
}
