package p985z1;

import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1362h;
import p295O1.C4302p;
import p295O1.C4303q;
import p295O1.C4304r;
import p478X0.AbstractC7569f;
import p478X0.C7572i;

/* JADX INFO: renamed from: z1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25678i implements C25672c.a {

    /* JADX INFO: renamed from: g */
    public static final long f88286g = C4303q.m6517p(8589934592L, 1);

    /* JADX INFO: renamed from: h */
    public static final C25678i f88287h;

    /* JADX INFO: renamed from: a */
    public final C25681l f88288a;

    /* JADX INFO: renamed from: b */
    public final long f88289b;

    /* JADX INFO: renamed from: c */
    public final long f88290c;

    /* JADX INFO: renamed from: d */
    public final long f88291d;

    /* JADX INFO: renamed from: e */
    public final float f88292e;

    /* JADX INFO: renamed from: f */
    public final AbstractC7569f f88293f;

    static {
        float f10 = (float) 0.25d;
        long jM6517p = C4303q.m6517p(8589934592L, f10);
        f88287h = new C25678i(jM6517p, jM6517p, C4303q.m6517p(8589934592L, f10));
    }

    public C25678i(long j10, long j11, long j12) {
        C25681l c25681l = C25681l.f88298a;
        C7572i c7572i = C7572i.f25725a;
        this.f88288a = c25681l;
        this.f88289b = j10;
        this.f88290c = j11;
        this.f88291d = j12;
        this.f88292e = Float.NaN;
        this.f88293f = c7572i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C25678i)) {
            return false;
        }
        C25678i c25678i = (C25678i) obj;
        return C19981l.m26521c(this.f88288a, c25678i.f88288a) && C4302p.m6498a(this.f88289b, c25678i.f88289b) && C4302p.m6498a(this.f88290c, c25678i.f88290c) && C4302p.m6498a(this.f88291d, c25678i.f88291d) && this.f88292e == c25678i.f88292e && C19981l.m26521c(this.f88293f, c25678i.f88293f);
    }

    public final int hashCode() {
        int iHashCode = this.f88288a.hashCode() * 31;
        C4304r[] c4304rArr = C4302p.f14591b;
        return this.f88293f.hashCode() + C1361g.m2290b(this.f88292e, C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(iHashCode, 31, this.f88289b), 31, this.f88290c), 961, this.f88291d), 31);
    }

    public final String toString() {
        return "Bullet(shape=" + this.f88288a + ", size=(" + ((Object) C4302p.m6502e(this.f88289b)) + ", " + ((Object) C4302p.m6502e(this.f88290c)) + "), padding=" + ((Object) C4302p.m6502e(this.f88291d)) + ", brush=null, alpha=" + this.f88292e + ", drawStyle=" + this.f88293f + ')';
    }
}
