package mh;

import bi.C10076o;
import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1363i;
import p150H.C1787a;
import p295O1.C4292f;
import p438V0.C7017y;

/* JADX INFO: renamed from: mh.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20705x {

    /* JADX INFO: renamed from: f */
    public static final C20705x f67268f = new C20705x(0.0f, 29, 0, C10085x.f36819a);

    /* JADX INFO: renamed from: a */
    public final long f67269a;

    /* JADX INFO: renamed from: b */
    public final List<C20707z> f67270b;

    /* JADX INFO: renamed from: c */
    public final float f67271c;

    /* JADX INFO: renamed from: d */
    public final float f67272d;

    /* JADX INFO: renamed from: e */
    public final C20707z f67273e;

    public C20705x() {
        throw null;
    }

    public C20705x(long j10, List list, float f10, float f11, C20707z fallbackTint) {
        C19981l.m26525g(fallbackTint, "fallbackTint");
        this.f67269a = j10;
        this.f67270b = list;
        this.f67271c = f10;
        this.f67272d = f11;
        this.f67273e = fallbackTint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20705x)) {
            return false;
        }
        C20705x c20705x = (C20705x) obj;
        return C7017y.m9470c(this.f67269a, c20705x.f67269a) && C19981l.m26521c(this.f67270b, c20705x.f67270b) && C4292f.m6472e(this.f67271c, c20705x.f67271c) && Float.compare(this.f67272d, c20705x.f67272d) == 0 && C19981l.m26521c(this.f67273e, c20705x.f67273e);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return this.f67273e.hashCode() + C1361g.m2290b(this.f67272d, C1361g.m2290b(this.f67271c, C1363i.m2293d(Long.hashCode(this.f67269a) * 31, 31, this.f67270b), 31), 31);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f67269a);
        String strM6473g = C4292f.m6473g(this.f67271c);
        StringBuilder sbM3022h = C1787a.m3022h("HazeStyle(backgroundColor=", strM9476i, ", tints=");
        sbM3022h.append(this.f67270b);
        sbM3022h.append(", blurRadius=");
        sbM3022h.append(strM6473g);
        sbM3022h.append(", noiseFactor=");
        sbM3022h.append(this.f67272d);
        sbM3022h.append(", fallbackTint=");
        sbM3022h.append(this.f67273e);
        sbM3022h.append(")");
        return sbM3022h.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20705x(long j10, C20707z c20707z, float f10, float f11, int i10) {
        f11 = (i10 & 8) != 0 ? -1.0f : f11;
        C20707z fallbackTint = C20707z.f67275d;
        C19981l.m26525g(fallbackTint, "fallbackTint");
        this(j10, C10076o.m14391u(c20707z), f10, f11, fallbackTint);
    }

    public C20705x(float f10, int i10, long j10, List list) {
        this((i10 & 1) != 0 ? C7017y.f23612i : j10, list, (i10 & 4) != 0 ? Float.NaN : f10, (i10 & 8) != 0 ? -1.0f : 0.0f, C20707z.f67275d);
    }
}
