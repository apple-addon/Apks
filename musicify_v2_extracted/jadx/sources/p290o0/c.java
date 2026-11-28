package p290o0;

import D1.f;
import O1.b;
import O1.d;
import O1.n;
import p507z1.C7035x;
import p507z1.X;
import p507z1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static c f66313h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f66314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f66315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f66316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f.a f66317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X f66318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f66319f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f66320g = Float.NaN;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static c a(c cVar, n nVar, X x10, O1.c cVar2, f.a aVar) {
            if (cVar != null && nVar == cVar.f66314a && Y.a(x10, nVar).equals(cVar.f66315b) && cVar2.getDensity() == cVar.f66316c.f14392a && aVar == cVar.f66317d) {
                return cVar;
            }
            c cVar3 = c.f66313h;
            if (cVar3 != null && nVar == cVar3.f66314a && Y.a(x10, nVar).equals(cVar3.f66315b) && cVar2.getDensity() == cVar3.f66316c.f14392a && aVar == cVar3.f66317d) {
                return cVar3;
            }
            c cVar4 = new c(nVar, Y.a(x10, nVar), new d(cVar2.getDensity(), cVar2.y1()), aVar);
            c.f66313h = cVar4;
            return cVar4;
        }
    }

    public c(n nVar, X x10, d dVar, f.a aVar) {
        this.f66314a = nVar;
        this.f66315b = x10;
        this.f66316c = dVar;
        this.f66317d = aVar;
        this.f66318e = Y.a(x10, nVar);
    }

    public final long a(int i10, long j10) {
        int i11;
        float f10 = this.f66320g;
        float f11 = this.f66319f;
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            String str = d.f66321a;
            long jB = b.b(0, 0, 15);
            d dVar = this.f66316c;
            float fD = C7035x.a(str, this.f66318e, jB, dVar, this.f66317d, 1, 96).d();
            float fD2 = C7035x.a(d.f66322b, this.f66318e, b.b(0, 0, 15), dVar, this.f66317d, 2, 96).d() - fD;
            this.f66320g = fD;
            this.f66319f = fD2;
            f11 = fD2;
            f10 = fD;
        }
        if (i10 != 1) {
            int iRound = Math.round((f11 * (i10 - 1)) + f10);
            i11 = iRound >= 0 ? iRound : 0;
            int iG = O1.a.g(j10);
            if (i11 > iG) {
                i11 = iG;
            }
        } else {
            i11 = O1.a.i(j10);
        }
        return b.a(O1.a.j(j10), O1.a.h(j10), i11, O1.a.g(j10));
    }
}
