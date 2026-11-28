package U;

import O.D0;
import W.C2659s;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p252m1.AbstractC5433a;
import p252m1.H0;
import p252m1.InterfaceC5436b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z implements w, InterfaceC5436b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f21723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC5436b0 f21727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f21728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Nj.G f21730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final O1.c f21731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f21732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f21733k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f21734m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f21735n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final D0 f21736o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f21737p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f21738q;

    public z() {
        throw null;
    }

    public z(A a10, int i10, boolean z10, float f10, InterfaceC5436b0 interfaceC5436b0, float f11, boolean z11, Nj.G g10, O1.c cVar, long j10, List list, int i11, int i12, int i13, D0 d10, int i14, int i15) {
        this.f21723a = a10;
        this.f21724b = i10;
        this.f21725c = z10;
        this.f21726d = f10;
        this.f21727e = interfaceC5436b0;
        this.f21728f = f11;
        this.f21729g = z11;
        this.f21730h = g10;
        this.f21731i = cVar;
        this.f21732j = j10;
        this.f21733k = list;
        this.l = i11;
        this.f21734m = i12;
        this.f21735n = i13;
        this.f21736o = d10;
        this.f21737p = i14;
        this.f21738q = i15;
    }

    @Override // U.w
    public final D0 a() {
        return this.f21736o;
    }

    @Override // U.w
    public final boolean b() {
        return false;
    }

    @Override // U.w
    public final long c() {
        InterfaceC5436b0 interfaceC5436b0 = this.f21727e;
        return (((long) interfaceC5436b0.g()) << 32) | (((long) interfaceC5436b0.e()) & 4294967295L);
    }

    @Override // U.w
    public final int d() {
        return -this.l;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int e() {
        return this.f21727e.e();
    }

    @Override // U.w
    public final int f() {
        return this.f21737p;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int g() {
        return this.f21727e.g();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<U.A>] */
    @Override // U.w
    public final List<A> h() {
        return this.f21733k;
    }

    @Override // U.w
    public final int i() {
        return this.f21734m;
    }

    @Override // p252m1.InterfaceC5436b0
    public final Map<AbstractC5433a, Integer> j() {
        return this.f21727e.j();
    }

    @Override // U.w
    public final int k() {
        return this.f21735n;
    }

    @Override // U.w
    public final int l() {
        return this.f21738q;
    }

    @Override // U.w
    public final int m() {
        return this.l;
    }

    @Override // p252m1.InterfaceC5436b0
    public final void n() {
        this.f21727e.n();
    }

    @Override // p252m1.InterfaceC5436b0
    public final p308oi.l<H0, Unit> o() {
        return this.f21727e.o();
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, java.util.List] */
    public final z p(int i10, boolean z10) {
        A a10;
        int i11;
        boolean z11;
        int i12;
        int i13;
        if (this.f21729g) {
            return null;
        }
        ?? r15 = this.f21733k;
        if (r15.isEmpty() || (a10 = this.f21723a) == null || (i11 = this.f21724b - i10) < 0 || i11 >= a10.f21575r) {
            return null;
        }
        A a11 = (A) p042bi.v.b0(r15);
        A a12 = (A) p042bi.v.l0(r15);
        if (a11.f21577t || a12.f21577t) {
            return null;
        }
        int i14 = this.f21734m;
        int i15 = this.l;
        if (i10 < 0) {
            if (Math.min((a11.f21572o + a11.f21575r) - i15, (a12.f21572o + a12.f21575r) - i14) <= (-i10)) {
                return null;
            }
        } else if (Math.min(i15 - a11.f21572o, i14 - a12.f21572o) <= i10) {
            return null;
        }
        int size = ((Collection) r15).size();
        int i16 = 0;
        while (i16 < size) {
            A a13 = (A) r15.get(i16);
            if (!a13.f21577t) {
                a13.f21572o += i10;
                int[] iArr = a13.f21580x;
                int length = iArr.length;
                int i17 = 0;
                while (true) {
                    z11 = a13.f21561c;
                    if (i17 >= length) {
                        break;
                    }
                    int i18 = i17 & 1;
                    if ((z11 && i18 != 0) || (!z11 && i18 == 0)) {
                        iArr[i17] = iArr[i17] + i10;
                    }
                    i17++;
                }
                if (z10) {
                    int size2 = a13.f21560b.size();
                    int i19 = 0;
                    while (i19 < size2) {
                        C2659s c2659sA = a13.f21570m.a(i19, a13.f21569k);
                        if (c2659sA != null) {
                            long j10 = c2659sA.l;
                            if (z11) {
                                i12 = (int) (j10 >> 32);
                                i13 = ((int) (j10 & 4294967295L)) + i10;
                            } else {
                                i12 = ((int) (j10 >> 32)) + i10;
                                i13 = (int) (j10 & 4294967295L);
                            }
                            c2659sA.l = (((long) i13) & 4294967295L) | (((long) i12) << 32);
                        } else {
                            i16 = i16;
                        }
                        i19++;
                        i16 = i16;
                    }
                }
            }
            i16++;
        }
        return new z(this.f21723a, i11, this.f21725c || i10 > 0, i10, this.f21727e, this.f21728f, this.f21729g, this.f21730h, this.f21731i, this.f21732j, r15, this.l, this.f21734m, this.f21735n, this.f21736o, this.f21737p, this.f21738q);
    }
}
