package X;

import O.D0;
import java.util.List;
import p252m1.y0;

/* JADX INFO: renamed from: X.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2685l implements InterfaceC2686m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<y0> f25316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f25317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f25318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O0.e.a f25319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O0.e.b f25320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O1.n f25321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f25322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f25323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f25324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25325k;
    public int l;

    public C2685l() {
        throw null;
    }

    public C2685l(int i10, int i11, List list, long j10, Object obj, D0 d10, O0.e.b bVar, O1.n nVar) {
        O0.e.a aVar = O0.c.a.f14351n;
        this.f25315a = i10;
        this.f25316b = list;
        this.f25317c = j10;
        this.f25318d = obj;
        this.f25319e = aVar;
        this.f25320f = bVar;
        this.f25321g = nVar;
        this.f25322h = d10 == D0.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            y0 y0Var = (y0) list.get(i12);
            iMax = Math.max(iMax, !this.f25322h ? y0Var.f65020b : y0Var.f65019a);
        }
        this.f25323i = iMax;
        this.f25324j = new int[this.f25316b.size() * 2];
        this.l = Integer.MIN_VALUE;
    }

    @Override // X.InterfaceC2686m
    public final int a() {
        return this.f25325k;
    }

    public final void b(int i10) {
        this.f25325k += i10;
        int[] iArr = this.f25324j;
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolean z10 = this.f25322h;
            if ((z10 && i11 % 2 == 1) || (!z10 && i11 % 2 == 0)) {
                iArr[i11] = iArr[i11] + i10;
            }
        }
    }

    public final void c(int i10, int i11, int i12) {
        int i13;
        this.f25325k = i10;
        boolean z10 = this.f25322h;
        this.l = z10 ? i12 : i11;
        List<y0> list = this.f25316b;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            y0 y0Var = list.get(i14);
            int i15 = i14 * 2;
            int[] iArr = this.f25324j;
            if (z10) {
                O0.e.a aVar = this.f25319e;
                if (aVar == null) {
                    R.d.b("null horizontalAlignment");
                    throw new p020ai.h();
                }
                iArr[i15] = aVar.a(y0Var.f65019a, i11, this.f25321g);
                iArr[i15 + 1] = i10;
                i13 = y0Var.f65020b;
            } else {
                iArr[i15] = i10;
                int i16 = i15 + 1;
                O0.e.b bVar = this.f25320f;
                if (bVar == null) {
                    R.d.b("null verticalAlignment");
                    throw new p020ai.h();
                }
                iArr[i16] = bVar.a(y0Var.f65020b, i12);
                i13 = y0Var.f65019a;
            }
            i10 += i13;
        }
    }

    @Override // X.InterfaceC2686m
    public final int getIndex() {
        return this.f25315a;
    }
}
