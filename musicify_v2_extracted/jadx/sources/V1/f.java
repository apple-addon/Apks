package V1;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends V1.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g[] f23351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g[] f23352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f23354i;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Comparator<g> {
        @Override // java.util.Comparator
        public final int compare(g gVar, g gVar2) {
            return gVar.f23358b - gVar2.f23358b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f23355a;

        public b() {
        }

        public final String toString() {
            String string = "[ ";
            if (this.f23355a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    StringBuilder sbC = G3.f.c(string);
                    sbC.append(this.f23355a.f23364h[i10]);
                    sbC.append(" ");
                    string = sbC.toString();
                }
            }
            StringBuilder sbE = A.e.e(string, "] ");
            sbE.append(this.f23355a);
            return sbE.toString();
        }
    }

    @Override // V1.b, V1.d.a
    public final g a(boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f23353h; i11++) {
            g[] gVarArr = this.f23351f;
            g gVar = gVarArr[i11];
            if (!zArr[gVar.f23358b]) {
                b bVar = this.f23354i;
                bVar.f23355a = gVar;
                int i12 = 8;
                if (i10 != -1) {
                    g gVar2 = gVarArr[i10];
                    while (i12 >= 0) {
                        float f10 = gVar2.f23364h[i12];
                        float f11 = bVar.f23355a.f23364h[i12];
                        if (f11 != f10) {
                            if (f11 >= f10) {
                                break;
                            }
                            i10 = i11;
                            break;
                            break;
                        }
                        i12--;
                    }
                } else {
                    while (i12 >= 0) {
                        float f12 = bVar.f23355a.f23364h[i12];
                        if (f12 > 0.0f) {
                            break;
                        }
                        if (f12 < 0.0f) {
                            i10 = i11;
                            break;
                        }
                        i12--;
                    }
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f23351f[i10];
    }

    @Override // V1.b
    public final boolean e() {
        return this.f23353h == 0;
    }

    @Override // V1.b
    public final void i(d dVar, V1.b bVar, boolean z10) {
        g gVar = bVar.f23325a;
        if (gVar == null) {
            return;
        }
        V1.b.a aVar = bVar.f23328d;
        int iE = aVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            g gVarA = aVar.a(i10);
            float fG = aVar.g(i10);
            b bVar2 = this.f23354i;
            bVar2.f23355a = gVarA;
            boolean z11 = gVarA.f23357a;
            float[] fArr = gVar.f23364h;
            if (z11) {
                boolean z12 = true;
                for (int i11 = 0; i11 < 9; i11++) {
                    float[] fArr2 = bVar2.f23355a.f23364h;
                    float f10 = (fArr[i11] * fG) + fArr2[i11];
                    fArr2[i11] = f10;
                    if (Math.abs(f10) < 1.0E-4f) {
                        bVar2.f23355a.f23364h[i11] = 0.0f;
                    } else {
                        z12 = false;
                    }
                }
                if (z12) {
                    f.this.k(bVar2.f23355a);
                }
            } else {
                for (int i12 = 0; i12 < 9; i12++) {
                    float f11 = fArr[i12];
                    if (f11 != 0.0f) {
                        float f12 = f11 * fG;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        bVar2.f23355a.f23364h[i12] = f12;
                    } else {
                        bVar2.f23355a.f23364h[i12] = 0.0f;
                    }
                }
                j(gVarA);
            }
            this.f23326b = (bVar.f23326b * fG) + this.f23326b;
        }
        k(gVar);
    }

    public final void j(g gVar) {
        int i10;
        int i11 = this.f23353h + 1;
        g[] gVarArr = this.f23351f;
        if (i11 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.f23351f = gVarArr2;
            this.f23352g = (g[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        g[] gVarArr3 = this.f23351f;
        int i12 = this.f23353h;
        gVarArr3[i12] = gVar;
        int i13 = i12 + 1;
        this.f23353h = i13;
        if (i13 > 1 && gVarArr3[i12].f23358b > gVar.f23358b) {
            int i14 = 0;
            while (true) {
                i10 = this.f23353h;
                if (i14 >= i10) {
                    break;
                }
                this.f23352g[i14] = this.f23351f[i14];
                i14++;
            }
            Arrays.sort(this.f23352g, 0, i10, new a());
            for (int i15 = 0; i15 < this.f23353h; i15++) {
                this.f23351f[i15] = this.f23352g[i15];
            }
        }
        gVar.f23357a = true;
        gVar.a(this);
    }

    public final void k(g gVar) {
        int i10 = 0;
        while (i10 < this.f23353h) {
            if (this.f23351f[i10] == gVar) {
                while (true) {
                    int i11 = this.f23353h;
                    if (i10 >= i11 - 1) {
                        this.f23353h = i11 - 1;
                        gVar.f23357a = false;
                        return;
                    } else {
                        g[] gVarArr = this.f23351f;
                        int i12 = i10 + 1;
                        gVarArr[i10] = gVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // V1.b
    public final String toString() {
        String str = " goal -> (" + this.f23326b + ") : ";
        for (int i10 = 0; i10 < this.f23353h; i10++) {
            g gVar = this.f23351f[i10];
            b bVar = this.f23354i;
            bVar.f23355a = gVar;
            str = str + bVar + " ";
        }
        return str;
    }
}
