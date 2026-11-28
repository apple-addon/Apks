package V1;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f23328d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f23325a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23326b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<g> f23327c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23329e = false;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        g a(int i10);

        void b();

        float c(g gVar, boolean z10);

        void clear();

        float d(b bVar, boolean z10);

        int e();

        void f(g gVar, float f10, boolean z10);

        float g(int i10);

        float h(g gVar);

        boolean i(g gVar);

        void j(g gVar, float f10);

        void k(float f10);
    }

    public b() {
    }

    @Override // V1.d.a
    public g a(boolean[] zArr) {
        return f(zArr, null);
    }

    public final void b(d dVar, int i10) {
        this.f23328d.j(dVar.j(i10), 1.0f);
        this.f23328d.j(dVar.j(i10), -1.0f);
    }

    public final void c(g gVar, g gVar2, g gVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f23326b = i10;
        }
        if (z10) {
            this.f23328d.j(gVar, 1.0f);
            this.f23328d.j(gVar2, -1.0f);
            this.f23328d.j(gVar3, -1.0f);
        } else {
            this.f23328d.j(gVar, -1.0f);
            this.f23328d.j(gVar2, 1.0f);
            this.f23328d.j(gVar3, 1.0f);
        }
    }

    public final void d(g gVar, g gVar2, g gVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f23326b = i10;
        }
        if (z10) {
            this.f23328d.j(gVar, 1.0f);
            this.f23328d.j(gVar2, -1.0f);
            this.f23328d.j(gVar3, 1.0f);
        } else {
            this.f23328d.j(gVar, -1.0f);
            this.f23328d.j(gVar2, 1.0f);
            this.f23328d.j(gVar3, -1.0f);
        }
    }

    public boolean e() {
        return this.f23325a == null && this.f23326b == 0.0f && this.f23328d.e() == 0;
    }

    public final g f(boolean[] zArr, g gVar) {
        g.a aVar;
        int iE = this.f23328d.e();
        g gVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iE; i10++) {
            float fG = this.f23328d.g(i10);
            if (fG < 0.0f) {
                g gVarA = this.f23328d.a(i10);
                if ((zArr == null || !zArr[gVarA.f23358b]) && gVarA != gVar && (((aVar = gVarA.f23365j) == g.a.SLACK || aVar == g.a.ERROR) && fG < f10)) {
                    f10 = fG;
                    gVar2 = gVarA;
                }
            }
        }
        return gVar2;
    }

    public final void g(g gVar) {
        g gVar2 = this.f23325a;
        if (gVar2 != null) {
            this.f23328d.j(gVar2, -1.0f);
            this.f23325a.f23359c = -1;
            this.f23325a = null;
        }
        float fC = this.f23328d.c(gVar, true) * (-1.0f);
        this.f23325a = gVar;
        if (fC == 1.0f) {
            return;
        }
        this.f23326b /= fC;
        this.f23328d.k(fC);
    }

    public final void h(d dVar, g gVar, boolean z10) {
        if (gVar == null || !gVar.f23362f) {
            return;
        }
        float fH = this.f23328d.h(gVar);
        this.f23326b = (gVar.f23361e * fH) + this.f23326b;
        this.f23328d.c(gVar, z10);
        if (z10) {
            gVar.e(this);
        }
        if (this.f23328d.e() == 0) {
            this.f23329e = true;
            dVar.f23335b = true;
        }
    }

    public void i(d dVar, b bVar, boolean z10) {
        float fD = this.f23328d.d(bVar, z10);
        this.f23326b = (bVar.f23326b * fD) + this.f23326b;
        if (z10) {
            bVar.f23325a.e(this);
        }
        if (this.f23325a == null || this.f23328d.e() != 0) {
            return;
        }
        this.f23329e = true;
        dVar.f23335b = true;
    }

    public String toString() {
        boolean z10;
        String strD = A.c.d(this.f23325a == null ? "0" : "" + this.f23325a, " = ");
        if (this.f23326b != 0.0f) {
            StringBuilder sbC = G3.f.c(strD);
            sbC.append(this.f23326b);
            strD = sbC.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int iE = this.f23328d.e();
        for (int i10 = 0; i10 < iE; i10++) {
            g gVarA = this.f23328d.a(i10);
            if (gVarA != null) {
                float fG = this.f23328d.g(i10);
                if (fG != 0.0f) {
                    String string = gVarA.toString();
                    if (z10) {
                        if (fG > 0.0f) {
                            strD = A.c.d(strD, " + ");
                        } else {
                            strD = A.c.d(strD, " - ");
                            fG *= -1.0f;
                        }
                    } else if (fG < 0.0f) {
                        strD = A.c.d(strD, "- ");
                        fG *= -1.0f;
                    }
                    strD = fG == 1.0f ? A.c.d(strD, string) : strD + fG + " " + string;
                    z10 = true;
                }
            }
        }
        return !z10 ? A.c.d(strD, "0.0") : strD;
    }

    public b(c cVar) {
        this.f23328d = new V1.a(this, cVar);
    }
}
