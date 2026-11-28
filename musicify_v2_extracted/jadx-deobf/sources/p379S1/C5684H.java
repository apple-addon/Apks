package p379S1;

import p118F9.C1364j;

/* JADX INFO: renamed from: S1.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5684H {

    /* JADX INFO: renamed from: a */
    public final boolean f19227a;

    /* JADX INFO: renamed from: b */
    public final boolean f19228b;

    /* JADX INFO: renamed from: c */
    public final EnumC5696U f19229c;

    /* JADX INFO: renamed from: d */
    public final boolean f19230d;

    /* JADX INFO: renamed from: e */
    public final boolean f19231e;

    /* JADX INFO: renamed from: f */
    public final String f19232f;

    public C5684H() {
        this(false, false, null, false, false, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5684H)) {
            return false;
        }
        C5684H c5684h = (C5684H) obj;
        return this.f19227a == c5684h.f19227a && this.f19228b == c5684h.f19228b && this.f19229c == c5684h.f19229c && this.f19230d == c5684h.f19230d && this.f19231e == c5684h.f19231e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19231e) + C1364j.m2296b((this.f19229c.hashCode() + C1364j.m2296b(Boolean.hashCode(this.f19227a) * 31, 31, this.f19228b)) * 31, 31, this.f19230d);
    }

    public C5684H(boolean z10, boolean z11, EnumC5696U enumC5696U, boolean z12, boolean z13, int i10) {
        z10 = (i10 & 1) != 0 ? true : z10;
        z11 = (i10 & 2) != 0 ? true : z11;
        enumC5696U = (i10 & 4) != 0 ? EnumC5696U.Inherit : enumC5696U;
        z12 = (i10 & 8) != 0 ? true : z12;
        z13 = (i10 & 16) != 0 ? true : z13;
        this.f19227a = z10;
        this.f19228b = z11;
        this.f19229c = enumC5696U;
        this.f19230d = z12;
        this.f19231e = z13;
        this.f19232f = "";
    }

    public /* synthetic */ C5684H(int i10, boolean z10, boolean z11) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0);
    }

    public C5684H(boolean z10, boolean z11, boolean z12) {
        this(z10, z11, EnumC5696U.Inherit, z12, true, 32);
    }
}
