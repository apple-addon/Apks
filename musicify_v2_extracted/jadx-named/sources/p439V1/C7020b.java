package p439V1;

import java.util.ArrayList;
import p000A.C0002c;
import p133G3.C1491f;

/* JADX INFO: renamed from: V1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7020b implements C7022d.a {

    /* JADX INFO: renamed from: d */
    public final a f23629d;

    /* JADX INFO: renamed from: a */
    public C7025g f23626a = null;

    /* JADX INFO: renamed from: b */
    public float f23627b = 0.0f;

    /* JADX INFO: renamed from: c */
    public final ArrayList<C7025g> f23628c = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    public boolean f23630e = false;

    /* JADX INFO: renamed from: V1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        C7025g mo9479a(int i10);

        /* JADX INFO: renamed from: b */
        void mo9480b();

        /* JADX INFO: renamed from: c */
        float mo9481c(C7025g c7025g, boolean z10);

        void clear();

        /* JADX INFO: renamed from: d */
        float mo9482d(C7020b c7020b, boolean z10);

        /* JADX INFO: renamed from: e */
        int mo9483e();

        /* JADX INFO: renamed from: f */
        void mo9484f(C7025g c7025g, float f10, boolean z10);

        /* JADX INFO: renamed from: g */
        float mo9485g(int i10);

        /* JADX INFO: renamed from: h */
        float mo9486h(C7025g c7025g);

        /* JADX INFO: renamed from: i */
        boolean mo9487i(C7025g c7025g);

        /* JADX INFO: renamed from: j */
        void mo9488j(C7025g c7025g, float f10);

        /* JADX INFO: renamed from: k */
        void mo9489k(float f10);
    }

    public C7020b() {
    }

    @Override // p439V1.C7022d.a
    /* JADX INFO: renamed from: a */
    public C7025g mo9490a(boolean[] zArr) {
        return m9495f(zArr, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m9491b(C7022d c7022d, int i10) {
        this.f23629d.mo9488j(c7022d.m9509j(i10), 1.0f);
        this.f23629d.mo9488j(c7022d.m9509j(i10), -1.0f);
    }

    /* JADX INFO: renamed from: c */
    public final void m9492c(C7025g c7025g, C7025g c7025g2, C7025g c7025g3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f23627b = i10;
        }
        if (z10) {
            this.f23629d.mo9488j(c7025g, 1.0f);
            this.f23629d.mo9488j(c7025g2, -1.0f);
            this.f23629d.mo9488j(c7025g3, -1.0f);
        } else {
            this.f23629d.mo9488j(c7025g, -1.0f);
            this.f23629d.mo9488j(c7025g2, 1.0f);
            this.f23629d.mo9488j(c7025g3, 1.0f);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9493d(C7025g c7025g, C7025g c7025g2, C7025g c7025g3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f23627b = i10;
        }
        if (z10) {
            this.f23629d.mo9488j(c7025g, 1.0f);
            this.f23629d.mo9488j(c7025g2, -1.0f);
            this.f23629d.mo9488j(c7025g3, 1.0f);
        } else {
            this.f23629d.mo9488j(c7025g, -1.0f);
            this.f23629d.mo9488j(c7025g2, 1.0f);
            this.f23629d.mo9488j(c7025g3, -1.0f);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean mo9494e() {
        return this.f23626a == null && this.f23627b == 0.0f && this.f23629d.mo9483e() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final C7025g m9495f(boolean[] zArr, C7025g c7025g) {
        C7025g.a aVar;
        int iMo9483e = this.f23629d.mo9483e();
        C7025g c7025g2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iMo9483e; i10++) {
            float fMo9485g = this.f23629d.mo9485g(i10);
            if (fMo9485g < 0.0f) {
                C7025g c7025gMo9479a = this.f23629d.mo9479a(i10);
                if ((zArr == null || !zArr[c7025gMo9479a.f23660b]) && c7025gMo9479a != c7025g && (((aVar = c7025gMo9479a.f23667j) == C7025g.a.SLACK || aVar == C7025g.a.ERROR) && fMo9485g < f10)) {
                    f10 = fMo9485g;
                    c7025g2 = c7025gMo9479a;
                }
            }
        }
        return c7025g2;
    }

    /* JADX INFO: renamed from: g */
    public final void m9496g(C7025g c7025g) {
        C7025g c7025g2 = this.f23626a;
        if (c7025g2 != null) {
            this.f23629d.mo9488j(c7025g2, -1.0f);
            this.f23626a.f23661c = -1;
            this.f23626a = null;
        }
        float fMo9481c = this.f23629d.mo9481c(c7025g, true) * (-1.0f);
        this.f23626a = c7025g;
        if (fMo9481c == 1.0f) {
            return;
        }
        this.f23627b /= fMo9481c;
        this.f23629d.mo9489k(fMo9481c);
    }

    /* JADX INFO: renamed from: h */
    public final void m9497h(C7022d c7022d, C7025g c7025g, boolean z10) {
        if (c7025g == null || !c7025g.f23664f) {
            return;
        }
        float fMo9486h = this.f23629d.mo9486h(c7025g);
        this.f23627b = (c7025g.f23663e * fMo9486h) + this.f23627b;
        this.f23629d.mo9481c(c7025g, z10);
        if (z10) {
            c7025g.m9523e(this);
        }
        if (this.f23629d.mo9483e() == 0) {
            this.f23630e = true;
            c7022d.f23636b = true;
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo9498i(C7022d c7022d, C7020b c7020b, boolean z10) {
        float fMo9482d = this.f23629d.mo9482d(c7020b, z10);
        this.f23627b = (c7020b.f23627b * fMo9482d) + this.f23627b;
        if (z10) {
            c7020b.f23626a.m9523e(this);
        }
        if (this.f23626a == null || this.f23629d.mo9483e() != 0) {
            return;
        }
        this.f23630e = true;
        c7022d.f23636b = true;
    }

    public String toString() {
        boolean z10;
        String strM10d = C0002c.m10d(this.f23626a == null ? "0" : "" + this.f23626a, " = ");
        if (this.f23627b != 0.0f) {
            StringBuilder sbM2562c = C1491f.m2562c(strM10d);
            sbM2562c.append(this.f23627b);
            strM10d = sbM2562c.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int iMo9483e = this.f23629d.mo9483e();
        for (int i10 = 0; i10 < iMo9483e; i10++) {
            C7025g c7025gMo9479a = this.f23629d.mo9479a(i10);
            if (c7025gMo9479a != null) {
                float fMo9485g = this.f23629d.mo9485g(i10);
                if (fMo9485g != 0.0f) {
                    String string = c7025gMo9479a.toString();
                    if (z10) {
                        if (fMo9485g > 0.0f) {
                            strM10d = C0002c.m10d(strM10d, " + ");
                        } else {
                            strM10d = C0002c.m10d(strM10d, " - ");
                            fMo9485g *= -1.0f;
                        }
                    } else if (fMo9485g < 0.0f) {
                        strM10d = C0002c.m10d(strM10d, "- ");
                        fMo9485g *= -1.0f;
                    }
                    strM10d = fMo9485g == 1.0f ? C0002c.m10d(strM10d, string) : strM10d + fMo9485g + " " + string;
                    z10 = true;
                }
            }
        }
        return !z10 ? C0002c.m10d(strM10d, "0.0") : strM10d;
    }

    public C7020b(C7021c c7021c) {
        this.f23629d = new C7019a(this, c7021c);
    }
}
