package V1;

import V1.f.b;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f23333q = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f23337d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f23345m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f23348p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23334a = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23335b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23336c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23338e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23339f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f23341h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean[] f23342i = new boolean[32];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f23343j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f23344k = 0;
    public int l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g[] f23346n = new g[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f23347o = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b[] f23340g = new b[32];

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        g a(boolean[] zArr);
    }

    public d() {
        s();
        c cVar = new c();
        cVar.f23330a = new e();
        cVar.f23331b = new e();
        cVar.f23332c = new g[32];
        this.f23345m = cVar;
        f fVar = new f(cVar);
        fVar.f23351f = new g[128];
        fVar.f23352g = new g[128];
        fVar.f23353h = 0;
        fVar.f23354i = fVar.new b();
        this.f23337d = fVar;
        this.f23348p = new b(cVar);
    }

    public static int n(Object obj) {
        g gVar = ((p048c2.d) obj).f36400i;
        if (gVar != null) {
            return (int) (gVar.f23361e + 0.5f);
        }
        return 0;
    }

    public final g a(g.a aVar) {
        e eVar = this.f23345m.f23331b;
        int i10 = eVar.f23350b;
        Object obj = null;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr = eVar.f23349a;
            Object obj2 = objArr[i11];
            objArr[i11] = null;
            eVar.f23350b = i11;
            obj = obj2;
        }
        g gVar = (g) obj;
        if (gVar == null) {
            gVar = new g(aVar);
            gVar.f23365j = aVar;
        } else {
            gVar.g();
            gVar.f23365j = aVar;
        }
        int i12 = this.f23347o;
        int i13 = this.f23334a;
        if (i12 >= i13) {
            int i14 = i13 * 2;
            this.f23334a = i14;
            this.f23346n = (g[]) Arrays.copyOf(this.f23346n, i14);
        }
        g[] gVarArr = this.f23346n;
        int i15 = this.f23347o;
        this.f23347o = i15 + 1;
        gVarArr[i15] = gVar;
        return gVar;
    }

    public final void b(g gVar, g gVar2, int i10, float f10, g gVar3, g gVar4, int i11, int i12) {
        b bVarL = l();
        if (gVar2 == gVar3) {
            bVarL.f23328d.j(gVar, 1.0f);
            bVarL.f23328d.j(gVar4, 1.0f);
            bVarL.f23328d.j(gVar2, -2.0f);
        } else if (f10 == 0.5f) {
            bVarL.f23328d.j(gVar, 1.0f);
            bVarL.f23328d.j(gVar2, -1.0f);
            bVarL.f23328d.j(gVar3, -1.0f);
            bVarL.f23328d.j(gVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                bVarL.f23326b = (-i10) + i11;
            }
        } else if (f10 <= 0.0f) {
            bVarL.f23328d.j(gVar, -1.0f);
            bVarL.f23328d.j(gVar2, 1.0f);
            bVarL.f23326b = i10;
        } else if (f10 >= 1.0f) {
            bVarL.f23328d.j(gVar4, -1.0f);
            bVarL.f23328d.j(gVar3, 1.0f);
            bVarL.f23326b = -i11;
        } else {
            float f11 = 1.0f - f10;
            bVarL.f23328d.j(gVar, f11 * 1.0f);
            bVarL.f23328d.j(gVar2, f11 * (-1.0f));
            bVarL.f23328d.j(gVar3, (-1.0f) * f10);
            bVarL.f23328d.j(gVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                bVarL.f23326b = (i11 * f10) + ((-i10) * f11);
            }
        }
        if (i12 != 8) {
            bVarL.b(this, i12);
        }
        c(bVarL);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e3  */
    public final void c(b bVar) {
        boolean z10;
        boolean z11;
        g gVarF;
        ArrayList<g> arrayList;
        boolean z12 = true;
        if (this.f23344k + 1 >= this.l || this.f23343j + 1 >= this.f23339f) {
            o();
        }
        if (bVar.f23329e) {
            z10 = false;
        } else {
            if (this.f23340g.length != 0) {
                boolean z13 = false;
                while (!z13) {
                    int iE = bVar.f23328d.e();
                    int i10 = 0;
                    while (true) {
                        arrayList = bVar.f23327c;
                        if (i10 >= iE) {
                            break;
                        }
                        g gVarA = bVar.f23328d.a(i10);
                        if (gVarA.f23359c != -1 || gVarA.f23362f) {
                            arrayList.add(gVarA);
                        }
                        i10++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i11 = 0; i11 < size; i11++) {
                            g gVar = arrayList.get(i11);
                            if (gVar.f23362f) {
                                bVar.h(this, gVar, true);
                            } else {
                                bVar.i(this, this.f23340g[gVar.f23359c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z13 = true;
                    }
                }
                if (bVar.f23325a != null && bVar.f23328d.e() == 0) {
                    bVar.f23329e = true;
                    this.f23335b = true;
                }
            }
            if (bVar.e()) {
                return;
            }
            float f10 = bVar.f23326b;
            float f11 = 0.0f;
            if (f10 < 0.0f) {
                bVar.f23326b = f10 * (-1.0f);
                bVar.f23328d.b();
            }
            int iE2 = bVar.f23328d.e();
            float f12 = 0.0f;
            float f13 = 0.0f;
            g gVar2 = null;
            g gVar3 = null;
            int i12 = 0;
            boolean z14 = false;
            boolean z15 = false;
            while (i12 < iE2) {
                float fG = bVar.f23328d.g(i12);
                g gVarA2 = bVar.f23328d.a(i12);
                float f14 = f11;
                if (gVarA2.f23365j == g.a.UNRESTRICTED) {
                    if (gVar2 == null) {
                        if (gVarA2.f23367x <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        gVar2 = gVarA2;
                        f12 = fG;
                    } else {
                        if (f12 > fG) {
                            if (gVarA2.f23367x > 1) {
                                z14 = false;
                            }
                            gVar2 = gVarA2;
                            f12 = fG;
                        } else if (z14 || gVarA2.f23367x > 1) {
                        }
                        z14 = true;
                        gVar2 = gVarA2;
                        f12 = fG;
                    }
                } else if (gVar2 == null && fG < f14) {
                    if (gVar3 == null) {
                        if (gVarA2.f23367x <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        gVar3 = gVarA2;
                        f13 = fG;
                    } else {
                        if (f13 > fG) {
                            if (gVarA2.f23367x > 1) {
                                z15 = false;
                            }
                            gVar3 = gVarA2;
                            f13 = fG;
                        } else if (z15 || gVarA2.f23367x > 1) {
                        }
                        z15 = true;
                        gVar3 = gVarA2;
                        f13 = fG;
                    }
                }
                i12++;
                f11 = f14;
            }
            float f15 = f11;
            if (gVar2 == null) {
                gVar2 = gVar3;
            }
            if (gVar2 == null) {
                z11 = true;
            } else {
                bVar.g(gVar2);
                z11 = false;
            }
            if (bVar.f23328d.e() == 0) {
                bVar.f23329e = true;
            }
            if (z11) {
                if (this.f23343j + 1 >= this.f23339f) {
                    o();
                }
                g gVarA3 = a(g.a.SLACK);
                int i13 = this.f23336c + 1;
                this.f23336c = i13;
                this.f23343j++;
                gVarA3.f23358b = i13;
                c cVar = this.f23345m;
                cVar.f23332c[i13] = gVarA3;
                bVar.f23325a = gVarA3;
                int i14 = this.f23344k;
                h(bVar);
                if (this.f23344k == i14 + 1) {
                    b bVar2 = this.f23348p;
                    bVar2.getClass();
                    bVar2.f23325a = null;
                    bVar2.f23328d.clear();
                    for (int i15 = 0; i15 < bVar.f23328d.e(); i15++) {
                        bVar2.f23328d.f(bVar.f23328d.a(i15), bVar.f23328d.g(i15), true);
                    }
                    r(this.f23348p);
                    if (gVarA3.f23359c == -1) {
                        if (bVar.f23325a == gVarA3 && (gVarF = bVar.f(null, gVarA3)) != null) {
                            bVar.g(gVarF);
                        }
                        if (!bVar.f23329e) {
                            bVar.f23325a.o(this, bVar);
                        }
                        cVar.f23330a.a(bVar);
                        this.f23344k--;
                    }
                } else {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
            g gVar4 = bVar.f23325a;
            if (gVar4 == null) {
                return;
            }
            if (gVar4.f23365j != g.a.UNRESTRICTED && bVar.f23326b < f15) {
                return;
            } else {
                z10 = z12;
            }
        }
        if (z10) {
            return;
        }
        h(bVar);
    }

    public final void d(g gVar, int i10) {
        int i11 = gVar.f23359c;
        if (i11 == -1) {
            gVar.n(this, i10);
            for (int i12 = 0; i12 < this.f23336c + 1; i12++) {
                g gVar2 = this.f23345m.f23332c[i12];
            }
            return;
        }
        if (i11 == -1) {
            b bVarL = l();
            bVarL.f23325a = gVar;
            float f10 = i10;
            gVar.f23361e = f10;
            bVarL.f23326b = f10;
            bVarL.f23329e = true;
            c(bVarL);
            return;
        }
        b bVar = this.f23340g[i11];
        if (bVar.f23329e) {
            bVar.f23326b = i10;
            return;
        }
        if (bVar.f23328d.e() == 0) {
            bVar.f23329e = true;
            bVar.f23326b = i10;
            return;
        }
        b bVarL2 = l();
        if (i10 < 0) {
            bVarL2.f23326b = i10 * (-1);
            bVarL2.f23328d.j(gVar, 1.0f);
        } else {
            bVarL2.f23326b = i10;
            bVarL2.f23328d.j(gVar, -1.0f);
        }
        c(bVarL2);
    }

    public final void e(g gVar, g gVar2, int i10, int i11) {
        if (i11 == 8 && gVar2.f23362f && gVar.f23359c == -1) {
            gVar.n(this, gVar2.f23361e + i10);
            return;
        }
        b bVarL = l();
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            bVarL.f23326b = i10;
        }
        if (z10) {
            bVarL.f23328d.j(gVar, 1.0f);
            bVarL.f23328d.j(gVar2, -1.0f);
        } else {
            bVarL.f23328d.j(gVar, -1.0f);
            bVarL.f23328d.j(gVar2, 1.0f);
        }
        if (i11 != 8) {
            bVarL.b(this, i11);
        }
        c(bVarL);
    }

    public final void f(g gVar, g gVar2, int i10, int i11) {
        b bVarL = l();
        g gVarM = m();
        gVarM.f23360d = 0;
        bVarL.c(gVar, gVar2, gVarM, i10);
        if (i11 != 8) {
            bVarL.f23328d.j(j(i11), (int) (bVarL.f23328d.h(gVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void g(g gVar, g gVar2, int i10, int i11) {
        b bVarL = l();
        g gVarM = m();
        gVarM.f23360d = 0;
        bVarL.d(gVar, gVar2, gVarM, i10);
        if (i11 != 8) {
            bVarL.f23328d.j(j(i11), (int) (bVarL.f23328d.h(gVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void h(b bVar) {
        int i10;
        if (bVar.f23329e) {
            bVar.f23325a.n(this, bVar.f23326b);
        } else {
            b[] bVarArr = this.f23340g;
            int i11 = this.f23344k;
            bVarArr[i11] = bVar;
            g gVar = bVar.f23325a;
            gVar.f23359c = i11;
            this.f23344k = i11 + 1;
            gVar.o(this, bVar);
        }
        if (this.f23335b) {
            int i12 = 0;
            while (i12 < this.f23344k) {
                if (this.f23340g[i12] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f23340g[i12];
                if (bVar2 != null && bVar2.f23329e) {
                    bVar2.f23325a.n(this, bVar2.f23326b);
                    this.f23345m.f23330a.a(bVar2);
                    this.f23340g[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f23344k;
                        if (i13 >= i10) {
                            break;
                        }
                        b[] bVarArr2 = this.f23340g;
                        int i15 = i13 - 1;
                        b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        g gVar2 = bVar3.f23325a;
                        if (gVar2.f23359c == i13) {
                            gVar2.f23359c = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f23340g[i14] = null;
                    }
                    this.f23344k = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f23335b = false;
        }
    }

    public final void i() {
        for (int i10 = 0; i10 < this.f23344k; i10++) {
            b bVar = this.f23340g[i10];
            bVar.f23325a.f23361e = bVar.f23326b;
        }
    }

    public final g j(int i10) {
        if (this.f23343j + 1 >= this.f23339f) {
            o();
        }
        g gVarA = a(g.a.ERROR);
        int i11 = this.f23336c + 1;
        this.f23336c = i11;
        this.f23343j++;
        gVarA.f23358b = i11;
        gVarA.f23360d = i10;
        this.f23345m.f23332c[i11] = gVarA;
        f fVar = this.f23337d;
        fVar.f23354i.f23355a = gVarA;
        float[] fArr = gVarA.f23364h;
        Arrays.fill(fArr, 0.0f);
        fArr[gVarA.f23360d] = 1.0f;
        fVar.j(gVarA);
        return gVarA;
    }

    public final g k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f23343j + 1 >= this.f23339f) {
            o();
        }
        if (!(obj instanceof p048c2.d)) {
            return null;
        }
        p048c2.d dVar = (p048c2.d) obj;
        g gVar = dVar.f36400i;
        if (gVar == null) {
            dVar.k();
            gVar = dVar.f36400i;
        }
        int i10 = gVar.f23358b;
        c cVar = this.f23345m;
        if (i10 != -1 && i10 <= this.f23336c && cVar.f23332c[i10] != null) {
            return gVar;
        }
        if (i10 != -1) {
            gVar.g();
        }
        int i11 = this.f23336c + 1;
        this.f23336c = i11;
        this.f23343j++;
        gVar.f23358b = i11;
        gVar.f23365j = g.a.UNRESTRICTED;
        cVar.f23332c[i11] = gVar;
        return gVar;
    }

    public final b l() {
        Object obj;
        c cVar = this.f23345m;
        e eVar = cVar.f23330a;
        int i10 = eVar.f23350b;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr = eVar.f23349a;
            obj = objArr[i11];
            objArr[i11] = null;
            eVar.f23350b = i11;
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            return new b(cVar);
        }
        bVar.f23325a = null;
        bVar.f23328d.clear();
        bVar.f23326b = 0.0f;
        bVar.f23329e = false;
        return bVar;
    }

    public final g m() {
        if (this.f23343j + 1 >= this.f23339f) {
            o();
        }
        g gVarA = a(g.a.SLACK);
        int i10 = this.f23336c + 1;
        this.f23336c = i10;
        this.f23343j++;
        gVarA.f23358b = i10;
        this.f23345m.f23332c[i10] = gVarA;
        return gVarA;
    }

    public final void o() {
        int i10 = this.f23338e * 2;
        this.f23338e = i10;
        this.f23340g = (b[]) Arrays.copyOf(this.f23340g, i10);
        c cVar = this.f23345m;
        cVar.f23332c = (g[]) Arrays.copyOf(cVar.f23332c, this.f23338e);
        int i11 = this.f23338e;
        this.f23342i = new boolean[i11];
        this.f23339f = i11;
        this.l = i11;
    }

    public final void p() throws Exception {
        f fVar = this.f23337d;
        if (fVar.e()) {
            i();
            return;
        }
        if (!this.f23341h) {
            q(fVar);
            return;
        }
        for (int i10 = 0; i10 < this.f23344k; i10++) {
            if (!this.f23340g[i10].f23329e) {
                q(fVar);
                return;
            }
        }
        i();
    }

    public final void q(f fVar) throws Exception {
        for (int i10 = 0; i10 < this.f23344k; i10++) {
            b bVar = this.f23340g[i10];
            if (bVar.f23325a.f23365j != g.a.UNRESTRICTED) {
                float f10 = 0.0f;
                if (bVar.f23326b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f11 = Float.MAX_VALUE;
                        int i12 = -1;
                        int i13 = -1;
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < this.f23344k) {
                            b bVar2 = this.f23340g[i14];
                            if (bVar2.f23325a.f23365j != g.a.UNRESTRICTED && !bVar2.f23329e && bVar2.f23326b < f10) {
                                int iE = bVar2.f23328d.e();
                                int i16 = 0;
                                while (i16 < iE) {
                                    g gVarA = bVar2.f23328d.a(i16);
                                    float fH = bVar2.f23328d.h(gVarA);
                                    if (fH > f10) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f12 = gVarA.f23363g[i17] / fH;
                                            if ((f12 < f11 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i13 = gVarA.f23358b;
                                                i12 = i14;
                                                f11 = f12;
                                            }
                                        }
                                    }
                                    i16++;
                                    f10 = 0.0f;
                                }
                            }
                            i14++;
                            f10 = 0.0f;
                        }
                        if (i12 != -1) {
                            b bVar3 = this.f23340g[i12];
                            bVar3.f23325a.f23359c = -1;
                            bVar3.g(this.f23345m.f23332c[i13]);
                            g gVar = bVar3.f23325a;
                            gVar.f23359c = i12;
                            gVar.o(this, bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f23343j / 2) {
                            z10 = true;
                        }
                        f10 = 0.0f;
                    }
                    break;
                }
            }
        }
        r(fVar);
        i();
    }

    public final void r(b bVar) {
        for (int i10 = 0; i10 < this.f23343j; i10++) {
            this.f23342i[i10] = false;
        }
        boolean z10 = false;
        int i11 = 0;
        while (!z10) {
            i11++;
            if (i11 >= this.f23343j * 2) {
                return;
            }
            g gVar = bVar.f23325a;
            if (gVar != null) {
                this.f23342i[gVar.f23358b] = true;
            }
            g gVarA = bVar.a(this.f23342i);
            if (gVarA != null) {
                boolean[] zArr = this.f23342i;
                int i12 = gVarA.f23358b;
                if (zArr[i12]) {
                    return;
                } else {
                    zArr[i12] = true;
                }
            }
            if (gVarA != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f23344k; i14++) {
                    b bVar2 = this.f23340g[i14];
                    if (bVar2.f23325a.f23365j != g.a.UNRESTRICTED && !bVar2.f23329e && bVar2.f23328d.i(gVarA)) {
                        float fH = bVar2.f23328d.h(gVarA);
                        if (fH < 0.0f) {
                            float f11 = (-bVar2.f23326b) / fH;
                            if (f11 < f10) {
                                i13 = i14;
                                f10 = f11;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    b bVar3 = this.f23340g[i13];
                    bVar3.f23325a.f23359c = -1;
                    bVar3.g(gVarA);
                    g gVar2 = bVar3.f23325a;
                    gVar2.f23359c = i13;
                    gVar2.o(this, bVar3);
                }
            } else {
                z10 = true;
            }
        }
    }

    public final void s() {
        for (int i10 = 0; i10 < this.f23344k; i10++) {
            b bVar = this.f23340g[i10];
            if (bVar != null) {
                this.f23345m.f23330a.a(bVar);
            }
            this.f23340g[i10] = null;
        }
    }

    public final void t() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f23345m;
            g[] gVarArr = cVar.f23332c;
            if (i10 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i10];
            if (gVar != null) {
                gVar.g();
            }
            i10++;
        }
        e eVar = cVar.f23331b;
        g[] gVarArr2 = this.f23346n;
        int length = this.f23347o;
        eVar.getClass();
        if (length > gVarArr2.length) {
            length = gVarArr2.length;
        }
        for (int i11 = 0; i11 < length; i11++) {
            g gVar2 = gVarArr2[i11];
            int i12 = eVar.f23350b;
            Object[] objArr = eVar.f23349a;
            if (i12 < objArr.length) {
                objArr[i12] = gVar2;
                eVar.f23350b = i12 + 1;
            }
        }
        this.f23347o = 0;
        Arrays.fill(cVar.f23332c, (Object) null);
        this.f23336c = 0;
        f fVar = this.f23337d;
        fVar.f23353h = 0;
        fVar.f23326b = 0.0f;
        this.f23343j = 1;
        for (int i13 = 0; i13 < this.f23344k; i13++) {
            b bVar = this.f23340g[i13];
        }
        s();
        this.f23344k = 0;
        this.f23348p = new b(cVar);
    }
}
