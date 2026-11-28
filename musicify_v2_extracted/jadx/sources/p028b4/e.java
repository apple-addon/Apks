package p028b4;

import C3.d0;
import F3.m;
import Z3.F;
import Z3.G;
import Z3.M;
import java.math.RoundingMode;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f35057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f35058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35067k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long[] f35068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f35069n;

    public e(int i10, d dVar, M m10) {
        this.f35057a = dVar;
        int iA = dVar.a();
        boolean z10 = true;
        if (iA != 1 && iA != 2) {
            z10 = false;
        }
        m.n(z10);
        int i11 = (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48);
        this.f35059c = (iA == 2 ? 1667497984 : 1651965952) | i11;
        int i12 = dVar.f35054d;
        long j10 = ((long) dVar.f35052b) * 1000000;
        long j11 = dVar.f35053c;
        int i13 = d0.f1720a;
        this.f35061e = d0.V(i12, j10, j11, RoundingMode.DOWN);
        this.f35058b = m10;
        this.f35060d = iA == 2 ? i11 | 1650720768 : -1;
        this.l = -1L;
        this.f35068m = new long[512];
        this.f35069n = new int[512];
        this.f35062f = i12;
    }

    public final G a(int i10) {
        return new G(((this.f35061e * ((long) 1)) / ((long) this.f35062f)) * ((long) this.f35069n[i10]), this.f35068m[i10]);
    }

    public final F.a b(long j10) {
        if (this.f35067k == 0) {
            G g10 = new G(0L, this.l);
            return new F.a(g10, g10);
        }
        int i10 = (int) (j10 / ((this.f35061e * ((long) 1)) / ((long) this.f35062f)));
        int iE = d0.e(this.f35069n, i10, true, true);
        if (this.f35069n[iE] == i10) {
            G gA = a(iE);
            return new F.a(gA, gA);
        }
        G gA2 = a(iE);
        int i11 = iE + 1;
        return i11 < this.f35068m.length ? new F.a(gA2, a(i11)) : new F.a(gA2, gA2);
    }
}
