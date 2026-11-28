package p290o0;

import F9.k;
import H1.d;
import O1.a;
import O1.b;
import O1.n;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.l;
import p024b0.C3021l1;
import p042bi.x;
import p252m1.InterfaceC5474v;
import p507z1.C7014b;
import p507z1.InterfaceC7034w;
import p507z1.X;
import p507z1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f66339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X f66340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public D1.f.a f66341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f66345g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC5474v f66347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C7014b f66348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66349k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f66350m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public InterfaceC7034w f66351n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public n f66352o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f66356s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f66346h = a.f66311a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f66353p = b.h(0, 0, 0, 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f66354q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f66355r = -1;

    public f(String str, X x10, D1.f.a aVar, int i10, boolean z10, int i11, int i12) {
        this.f66339a = str;
        this.f66340b = x10;
        this.f66341c = aVar;
        this.f66342d = i10;
        this.f66343e = z10;
        this.f66344f = i11;
        this.f66345g = i12;
        long j10 = 0;
        this.l = (j10 & 4294967295L) | (j10 << 32);
    }

    public static long f(f fVar, long j10, n nVar) {
        X x10 = fVar.f66340b;
        c cVar = fVar.f66350m;
        InterfaceC5474v interfaceC5474v = fVar.f66347i;
        l.d(interfaceC5474v);
        c cVarA = c.a.a(cVar, nVar, x10, interfaceC5474v, fVar.f66341c);
        fVar.f66350m = cVarA;
        return cVarA.a(fVar.f66345g, j10);
    }

    public final int a(int i10, n nVar) {
        int i11 = this.f66354q;
        int i12 = this.f66355r;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long jA = b.a(0, i10, 0, Log.LOG_LEVEL_OFF);
        if (this.f66345g > 1) {
            jA = f(this, jA, nVar);
        }
        InterfaceC7034w interfaceC7034wE = e(nVar);
        long jA2 = b.a(interfaceC7034wE.b(), this.f66342d, jA, this.f66343e);
        boolean z10 = this.f66343e;
        int i13 = this.f66342d;
        int i14 = this.f66344f;
        int iA = C3021l1.a(new C7014b((d) interfaceC7034wE, ((z10 || !(i13 == 2 || i13 == 4 || i13 == 5)) && i14 >= 1) ? i14 : 1, i13, jA2).d());
        int i15 = a.i(jA);
        if (iA < i15) {
            iA = i15;
        }
        this.f66354q = i10;
        this.f66355r = iA;
        return iA;
    }

    public final boolean b(long j10, n nVar) {
        InterfaceC7034w interfaceC7034w;
        this.f66356s = (this.f66356s << 2) | 3;
        boolean z10 = true;
        long jF = this.f66345g > 1 ? f(this, j10, nVar) : j10;
        C7014b c7014b = this.f66348j;
        boolean z11 = false;
        if (c7014b != null && (interfaceC7034w = this.f66351n) != null && !interfaceC7034w.a() && nVar == this.f66352o && (a.b(jF, this.f66353p) || (a.h(jF) == a.h(this.f66353p) && a.j(jF) == a.j(this.f66353p) && a.g(jF) >= c7014b.d() && !c7014b.f86340d.f122d))) {
            if (!a.b(jF, this.f66353p)) {
                C7014b c7014b2 = this.f66348j;
                l.d(c7014b2);
                long jD = b.d(jF, (((long) C3021l1.a(Math.min(c7014b2.f86337a.f5983i.c(), c7014b2.i()))) << 32) | (((long) C3021l1.a(c7014b2.d())) & 4294967295L));
                this.l = jD;
                if (this.f66342d == 3 || (((int) (jD >> 32)) >= c7014b2.i() && ((int) (4294967295L & jD)) >= c7014b2.d())) {
                    z10 = false;
                }
                this.f66349k = z10;
                this.f66353p = jF;
            }
            return false;
        }
        InterfaceC7034w interfaceC7034wE = e(nVar);
        long jA = b.a(interfaceC7034wE.b(), this.f66342d, jF, this.f66343e);
        boolean z12 = this.f66343e;
        int i10 = this.f66342d;
        int i11 = this.f66344f;
        C7014b c7014b3 = new C7014b((d) interfaceC7034wE, ((z12 || !(i10 == 2 || i10 == 4 || i10 == 5)) && i11 >= 1) ? i11 : 1, i10, jA);
        this.f66353p = jF;
        long jD2 = b.d(jF, (((long) C3021l1.a(c7014b3.d())) & 4294967295L) | (((long) C3021l1.a(c7014b3.i())) << 32));
        this.l = jD2;
        if (this.f66342d != 3 && (((int) (jD2 >> 32)) < c7014b3.i() || ((int) (jD2 & 4294967295L)) < c7014b3.d())) {
            z11 = true;
        }
        this.f66349k = z11;
        this.f66348j = c7014b3;
        return true;
    }

    public final void c() {
        this.f66348j = null;
        this.f66351n = null;
        this.f66352o = null;
        this.f66354q = -1;
        this.f66355r = -1;
        this.f66353p = b.h(0, 0, 0, 0);
        long j10 = 0;
        this.l = (j10 & 4294967295L) | (j10 << 32);
        this.f66349k = false;
    }

    public final void d(InterfaceC5474v interfaceC5474v) {
        long jA;
        InterfaceC5474v interfaceC5474v2 = this.f66347i;
        if (interfaceC5474v != null) {
            int i10 = a.f66312b;
            jA = a.a(interfaceC5474v.getDensity(), interfaceC5474v.y1());
        } else {
            jA = a.f66311a;
        }
        if (interfaceC5474v2 == null) {
            this.f66347i = interfaceC5474v;
            this.f66346h = jA;
        } else if (interfaceC5474v == null || this.f66346h != jA) {
            this.f66347i = interfaceC5474v;
            this.f66346h = jA;
            this.f66356s = (this.f66356s << 2) | 1;
            c();
        }
    }

    public final InterfaceC7034w e(n nVar) {
        InterfaceC7034w dVar = this.f66351n;
        if (dVar == null || nVar != this.f66352o || dVar.a()) {
            this.f66352o = nVar;
            String str = this.f66339a;
            X xA = Y.a(this.f66340b, nVar);
            x xVar = x.f36258a;
            InterfaceC5474v interfaceC5474v = this.f66347i;
            l.d(interfaceC5474v);
            dVar = new d(str, xA, xVar, xVar, this.f66341c, interfaceC5474v);
        }
        this.f66351n = dVar;
        return dVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb2.append(this.f66348j != null ? "<paragraph>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) a.b(this.f66346h));
        sb2.append(", history=");
        return k.b(this.f66356s, ", constraints=$)", sb2);
    }
}
