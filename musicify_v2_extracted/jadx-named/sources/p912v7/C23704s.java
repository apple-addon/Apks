package p912v7;

import p006A6.C0087m;
import p118F9.C1361g;
import p195J3.C2446B;
import p295O1.C4292f;

/* JADX INFO: renamed from: v7.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23704s {

    /* JADX INFO: renamed from: a */
    public final float f79291a;

    /* JADX INFO: renamed from: b */
    public final float f79292b;

    /* JADX INFO: renamed from: c */
    public final float f79293c;

    public C23704s(float f10, float f11, float f12) {
        this.f79291a = f10;
        this.f79292b = f11;
        this.f79293c = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23704s)) {
            return false;
        }
        C23704s c23704s = (C23704s) obj;
        return C4292f.m6472e(this.f79291a, c23704s.f79291a) && C4292f.m6472e(this.f79292b, c23704s.f79292b) && C4292f.m6472e(this.f79293c, c23704s.f79293c);
    }

    public final int hashCode() {
        return Float.hashCode(this.f79293c) + C1361g.m2290b(this.f79292b, Float.hashCode(this.f79291a) * 31, 31);
    }

    public final String toString() {
        String strM6473g = C4292f.m6473g(this.f79291a);
        String strM6473g2 = C4292f.m6473g(this.f79292b);
        return C2446B.m3847a(C0087m.m226b("CollectionHeaderArtworkConfig(horizontalPadding=", strM6473g, ", artworkSize=", strM6473g2, ", cornerRadius="), C4292f.m6473g(this.f79293c), ")");
    }
}
