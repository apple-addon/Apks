package p507z1;

import F9.g;
import F9.h;
import O1.p;
import O1.q;
import O1.r;
import X0.f;
import X0.i;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7021i implements C7015c.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f86368g = q.p(8589934592L, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C7021i f86369h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7024l f86370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f86371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f86373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f86374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f86375f;

    static {
        float f10 = (float) 0.25d;
        long jP = q.p(8589934592L, f10);
        f86369h = new C7021i(jP, jP, q.p(8589934592L, f10));
    }

    public C7021i(long j10, long j11, long j12) {
        C7024l c7024l = C7024l.f86380a;
        i iVar = i.f25382a;
        this.f86370a = c7024l;
        this.f86371b = j10;
        this.f86372c = j11;
        this.f86373d = j12;
        this.f86374e = Float.NaN;
        this.f86375f = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C7021i)) {
            return false;
        }
        C7021i c7021i = (C7021i) obj;
        return l.c(this.f86370a, c7021i.f86370a) && p.a(this.f86371b, c7021i.f86371b) && p.a(this.f86372c, c7021i.f86372c) && p.a(this.f86373d, c7021i.f86373d) && this.f86374e == c7021i.f86374e && l.c(this.f86375f, c7021i.f86375f);
    }

    public final int hashCode() {
        int iHashCode = this.f86370a.hashCode() * 31;
        r[] rVarArr = p.f14408b;
        return this.f86375f.hashCode() + g.b(this.f86374e, h.b(h.b(h.b(iHashCode, 31, this.f86371b), 31, this.f86372c), 961, this.f86373d), 31);
    }

    public final String toString() {
        return "Bullet(shape=" + this.f86370a + ", size=(" + ((Object) p.e(this.f86371b)) + ", " + ((Object) p.e(this.f86372c)) + "), padding=" + ((Object) p.e(this.f86373d)) + ", brush=null, alpha=" + this.f86374e + ", drawStyle=" + this.f86375f + ')';
    }
}
