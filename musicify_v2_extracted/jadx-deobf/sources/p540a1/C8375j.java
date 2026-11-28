package p540a1;

import p118F9.C1361g;
import p118F9.C1362h;
import p170I.C2084W;
import p195J3.C2519q;
import p295O1.C4292f;
import p295O1.C4293g;
import p438V0.C7009q;
import p438V0.C7017y;
import p902ui.C23539j;

/* JADX INFO: renamed from: a1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8375j {

    /* JADX INFO: renamed from: a */
    public final float f29074a;

    /* JADX INFO: renamed from: b */
    public final float f29075b;

    /* JADX INFO: renamed from: c */
    public final long f29076c;

    /* JADX INFO: renamed from: d */
    public final int f29077d;

    /* JADX INFO: renamed from: e */
    public final long f29078e;

    /* JADX INFO: renamed from: f */
    public final float f29079f;

    public C8375j(float f10, float f11, long j10, long j11, float f12, int i10) {
        this.f29074a = f10;
        this.f29075b = f11;
        this.f29076c = j10;
        this.f29077d = i10;
        this.f29078e = j11;
        this.f29079f = C23539j.m29859g(f12, 0.0f, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8375j) {
            C8375j c8375j = (C8375j) obj;
            if (C4292f.m6472e(this.f29074a, c8375j.f29074a) && C4292f.m6472e(this.f29075b, c8375j.f29075b) && this.f29076c == c8375j.f29076c && this.f29079f == c8375j.f29079f && this.f29077d == c8375j.f29077d && C7017y.m9470c(this.f29078e, c8375j.f29078e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM3470a = C2084W.m3470a(this.f29077d, C1361g.m2290b(this.f29079f, C1362h.m2292b(C1361g.m2290b(this.f29075b, Float.hashCode(this.f29074a) * 31, 31), 31, this.f29076c), 31), 31);
        int i10 = C7017y.f23613j;
        return C1362h.m2292b(iM3470a, 31, this.f29078e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(radius=");
        C2519q.m4022e(this.f29074a, ", spread=", sb2);
        C2519q.m4022e(this.f29075b, ", offset=", sb2);
        sb2.append((Object) C4293g.m6474a(this.f29076c));
        sb2.append(", alpha=");
        sb2.append(this.f29079f);
        sb2.append(", blendMode=");
        sb2.append((Object) C7009q.m9457b(this.f29077d));
        sb2.append(", color=");
        sb2.append((Object) C7017y.m9476i(this.f29078e));
        sb2.append(", brush=null)");
        return sb2.toString();
    }

    public C8375j(float f10, long j10, float f11, long j11, float f12) {
        this(f10, f11, j11, j10 == 16 ? C7017y.f23605b : j10, f12, 3);
    }
}
