package p439V1;

import java.util.Arrays;
import java.util.Comparator;
import p000A.C0004e;
import p133G3.C1491f;

/* JADX INFO: renamed from: V1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7024f extends C7020b {

    /* JADX INFO: renamed from: f */
    public C7025g[] f23653f;

    /* JADX INFO: renamed from: g */
    public C7025g[] f23654g;

    /* JADX INFO: renamed from: h */
    public int f23655h;

    /* JADX INFO: renamed from: i */
    public b f23656i;

    /* JADX INFO: renamed from: V1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Comparator<C7025g> {
        @Override // java.util.Comparator
        public final int compare(C7025g c7025g, C7025g c7025g2) {
            return c7025g.f23660b - c7025g2.f23660b;
        }
    }

    /* JADX INFO: renamed from: V1.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a */
        public C7025g f23657a;

        public b() {
        }

        public final String toString() {
            String string = "[ ";
            if (this.f23657a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    StringBuilder sbM2562c = C1491f.m2562c(string);
                    sbM2562c.append(this.f23657a.f23666h[i10]);
                    sbM2562c.append(" ");
                    string = sbM2562c.toString();
                }
            }
            StringBuilder sbM32e = C0004e.m32e(string, "] ");
            sbM32e.append(this.f23657a);
            return sbM32e.toString();
        }
    }

    @Override // p439V1.C7020b, p439V1.C7022d.a
    /* JADX INFO: renamed from: a */
    public final C7025g mo9490a(boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f23655h; i11++) {
            C7025g[] c7025gArr = this.f23653f;
            C7025g c7025g = c7025gArr[i11];
            if (!zArr[c7025g.f23660b]) {
                b bVar = this.f23656i;
                bVar.f23657a = c7025g;
                int i12 = 8;
                if (i10 != -1) {
                    C7025g c7025g2 = c7025gArr[i10];
                    while (i12 >= 0) {
                        float f10 = c7025g2.f23666h[i12];
                        float f11 = bVar.f23657a.f23666h[i12];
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
                        float f12 = bVar.f23657a.f23666h[i12];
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
        return this.f23653f[i10];
    }

    @Override // p439V1.C7020b
    /* JADX INFO: renamed from: e */
    public final boolean mo9494e() {
        return this.f23655h == 0;
    }

    @Override // p439V1.C7020b
    /* JADX INFO: renamed from: i */
    public final void mo9498i(C7022d c7022d, C7020b c7020b, boolean z10) {
        C7025g c7025g = c7020b.f23626a;
        if (c7025g == null) {
            return;
        }
        C7020b.a aVar = c7020b.f23629d;
        int iMo9483e = aVar.mo9483e();
        for (int i10 = 0; i10 < iMo9483e; i10++) {
            C7025g c7025gMo9479a = aVar.mo9479a(i10);
            float fMo9485g = aVar.mo9485g(i10);
            b bVar = this.f23656i;
            bVar.f23657a = c7025gMo9479a;
            boolean z11 = c7025gMo9479a.f23659a;
            float[] fArr = c7025g.f23666h;
            if (z11) {
                boolean z12 = true;
                for (int i11 = 0; i11 < 9; i11++) {
                    float[] fArr2 = bVar.f23657a.f23666h;
                    float f10 = (fArr[i11] * fMo9485g) + fArr2[i11];
                    fArr2[i11] = f10;
                    if (Math.abs(f10) < 1.0E-4f) {
                        bVar.f23657a.f23666h[i11] = 0.0f;
                    } else {
                        z12 = false;
                    }
                }
                if (z12) {
                    C7024f.this.m9521k(bVar.f23657a);
                }
            } else {
                for (int i12 = 0; i12 < 9; i12++) {
                    float f11 = fArr[i12];
                    if (f11 != 0.0f) {
                        float f12 = f11 * fMo9485g;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        bVar.f23657a.f23666h[i12] = f12;
                    } else {
                        bVar.f23657a.f23666h[i12] = 0.0f;
                    }
                }
                m9520j(c7025gMo9479a);
            }
            this.f23627b = (c7020b.f23627b * fMo9485g) + this.f23627b;
        }
        m9521k(c7025g);
    }

    /* JADX INFO: renamed from: j */
    public final void m9520j(C7025g c7025g) {
        int i10;
        int i11 = this.f23655h + 1;
        C7025g[] c7025gArr = this.f23653f;
        if (i11 > c7025gArr.length) {
            C7025g[] c7025gArr2 = (C7025g[]) Arrays.copyOf(c7025gArr, c7025gArr.length * 2);
            this.f23653f = c7025gArr2;
            this.f23654g = (C7025g[]) Arrays.copyOf(c7025gArr2, c7025gArr2.length * 2);
        }
        C7025g[] c7025gArr3 = this.f23653f;
        int i12 = this.f23655h;
        c7025gArr3[i12] = c7025g;
        int i13 = i12 + 1;
        this.f23655h = i13;
        if (i13 > 1 && c7025gArr3[i12].f23660b > c7025g.f23660b) {
            int i14 = 0;
            while (true) {
                i10 = this.f23655h;
                if (i14 >= i10) {
                    break;
                }
                this.f23654g[i14] = this.f23653f[i14];
                i14++;
            }
            Arrays.sort(this.f23654g, 0, i10, new a());
            for (int i15 = 0; i15 < this.f23655h; i15++) {
                this.f23653f[i15] = this.f23654g[i15];
            }
        }
        c7025g.f23659a = true;
        c7025g.m9522a(this);
    }

    /* JADX INFO: renamed from: k */
    public final void m9521k(C7025g c7025g) {
        int i10 = 0;
        while (i10 < this.f23655h) {
            if (this.f23653f[i10] == c7025g) {
                while (true) {
                    int i11 = this.f23655h;
                    if (i10 >= i11 - 1) {
                        this.f23655h = i11 - 1;
                        c7025g.f23659a = false;
                        return;
                    } else {
                        C7025g[] c7025gArr = this.f23653f;
                        int i12 = i10 + 1;
                        c7025gArr[i10] = c7025gArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // p439V1.C7020b
    public final String toString() {
        String str = " goal -> (" + this.f23627b + ") : ";
        for (int i10 = 0; i10 < this.f23655h; i10++) {
            C7025g c7025g = this.f23653f[i10];
            b bVar = this.f23656i;
            bVar.f23657a = c7025g;
            str = str + bVar + " ";
        }
        return str;
    }
}
