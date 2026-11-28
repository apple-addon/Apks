package p439V1;

import java.util.Arrays;
import p000A.C0002c;
import p133G3.C1491f;

/* JADX INFO: renamed from: V1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7019a implements C7020b.a {

    /* JADX INFO: renamed from: b */
    public final C7020b f23617b;

    /* JADX INFO: renamed from: c */
    public final C7021c f23618c;

    /* JADX INFO: renamed from: a */
    public int f23616a = 0;

    /* JADX INFO: renamed from: d */
    public int f23619d = 8;

    /* JADX INFO: renamed from: e */
    public int[] f23620e = new int[8];

    /* JADX INFO: renamed from: f */
    public int[] f23621f = new int[8];

    /* JADX INFO: renamed from: g */
    public float[] f23622g = new float[8];

    /* JADX INFO: renamed from: h */
    public int f23623h = -1;

    /* JADX INFO: renamed from: i */
    public int f23624i = -1;

    /* JADX INFO: renamed from: j */
    public boolean f23625j = false;

    public C7019a(C7020b c7020b, C7021c c7021c) {
        this.f23617b = c7020b;
        this.f23618c = c7021c;
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: a */
    public final C7025g mo9479a(int i10) {
        int i11 = this.f23623h;
        for (int i12 = 0; i11 != -1 && i12 < this.f23616a; i12++) {
            if (i12 == i10) {
                return this.f23618c.f23633c[this.f23620e[i11]];
            }
            i11 = this.f23621f[i11];
        }
        return null;
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: b */
    public final void mo9480b() {
        int i10 = this.f23623h;
        for (int i11 = 0; i10 != -1 && i11 < this.f23616a; i11++) {
            float[] fArr = this.f23622g;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f23621f[i10];
        }
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: c */
    public final float mo9481c(C7025g c7025g, boolean z10) {
        int i10 = this.f23623h;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f23616a) {
            if (this.f23620e[i10] == c7025g.f23660b) {
                if (i10 == this.f23623h) {
                    this.f23623h = this.f23621f[i10];
                } else {
                    int[] iArr = this.f23621f;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    c7025g.m9523e(this.f23617b);
                }
                c7025g.f23670x--;
                this.f23616a--;
                this.f23620e[i10] = -1;
                if (this.f23625j) {
                    this.f23624i = i10;
                }
                return this.f23622g[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f23621f[i10];
        }
        return 0.0f;
    }

    @Override // p439V1.C7020b.a
    public final void clear() {
        int i10 = this.f23623h;
        for (int i11 = 0; i10 != -1 && i11 < this.f23616a; i11++) {
            C7025g c7025g = this.f23618c.f23633c[this.f23620e[i10]];
            if (c7025g != null) {
                c7025g.m9523e(this.f23617b);
            }
            i10 = this.f23621f[i10];
        }
        this.f23623h = -1;
        this.f23624i = -1;
        this.f23625j = false;
        this.f23616a = 0;
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: d */
    public final float mo9482d(C7020b c7020b, boolean z10) {
        float fMo9486h = mo9486h(c7020b.f23626a);
        mo9481c(c7020b.f23626a, z10);
        C7020b.a aVar = c7020b.f23629d;
        int iMo9483e = aVar.mo9483e();
        for (int i10 = 0; i10 < iMo9483e; i10++) {
            C7025g c7025gMo9479a = aVar.mo9479a(i10);
            mo9484f(c7025gMo9479a, aVar.mo9486h(c7025gMo9479a) * fMo9486h, z10);
        }
        return fMo9486h;
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: e */
    public final int mo9483e() {
        return this.f23616a;
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: f */
    public final void mo9484f(C7025g c7025g, float f10, boolean z10) {
        if (f10 <= -0.001f || f10 >= 0.001f) {
            int i10 = this.f23623h;
            C7020b c7020b = this.f23617b;
            if (i10 == -1) {
                this.f23623h = 0;
                this.f23622g[0] = f10;
                this.f23620e[0] = c7025g.f23660b;
                this.f23621f[0] = -1;
                c7025g.f23670x++;
                c7025g.m9522a(c7020b);
                this.f23616a++;
                if (this.f23625j) {
                    return;
                }
                int i11 = this.f23624i + 1;
                this.f23624i = i11;
                int[] iArr = this.f23620e;
                if (i11 >= iArr.length) {
                    this.f23625j = true;
                    this.f23624i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f23616a; i13++) {
                int i14 = this.f23620e[i10];
                int i15 = c7025g.f23660b;
                if (i14 == i15) {
                    float[] fArr = this.f23622g;
                    float f11 = fArr[i10] + f10;
                    if (f11 > -0.001f && f11 < 0.001f) {
                        f11 = 0.0f;
                    }
                    fArr[i10] = f11;
                    if (f11 == 0.0f) {
                        if (i10 == this.f23623h) {
                            this.f23623h = this.f23621f[i10];
                        } else {
                            int[] iArr2 = this.f23621f;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            c7025g.m9523e(c7020b);
                        }
                        if (this.f23625j) {
                            this.f23624i = i10;
                        }
                        c7025g.f23670x--;
                        this.f23616a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f23621f[i10];
            }
            int length = this.f23624i;
            int i16 = length + 1;
            if (this.f23625j) {
                int[] iArr3 = this.f23620e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f23620e;
            if (length >= iArr4.length && this.f23616a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f23620e;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f23620e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f23619d * 2;
                this.f23619d = i18;
                this.f23625j = false;
                this.f23624i = length - 1;
                this.f23622g = Arrays.copyOf(this.f23622g, i18);
                this.f23620e = Arrays.copyOf(this.f23620e, this.f23619d);
                this.f23621f = Arrays.copyOf(this.f23621f, this.f23619d);
            }
            this.f23620e[length] = c7025g.f23660b;
            this.f23622g[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f23621f;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f23621f[length] = this.f23623h;
                this.f23623h = length;
            }
            c7025g.f23670x++;
            c7025g.m9522a(c7020b);
            this.f23616a++;
            if (!this.f23625j) {
                this.f23624i++;
            }
            int i19 = this.f23624i;
            int[] iArr8 = this.f23620e;
            if (i19 >= iArr8.length) {
                this.f23625j = true;
                this.f23624i = iArr8.length - 1;
            }
        }
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: g */
    public final float mo9485g(int i10) {
        int i11 = this.f23623h;
        for (int i12 = 0; i11 != -1 && i12 < this.f23616a; i12++) {
            if (i12 == i10) {
                return this.f23622g[i11];
            }
            i11 = this.f23621f[i11];
        }
        return 0.0f;
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: h */
    public final float mo9486h(C7025g c7025g) {
        int i10 = this.f23623h;
        for (int i11 = 0; i10 != -1 && i11 < this.f23616a; i11++) {
            if (this.f23620e[i10] == c7025g.f23660b) {
                return this.f23622g[i10];
            }
            i10 = this.f23621f[i10];
        }
        return 0.0f;
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: i */
    public final boolean mo9487i(C7025g c7025g) {
        int i10 = this.f23623h;
        if (i10 != -1) {
            for (int i11 = 0; i10 != -1 && i11 < this.f23616a; i11++) {
                if (this.f23620e[i10] == c7025g.f23660b) {
                    return true;
                }
                i10 = this.f23621f[i10];
            }
        }
        return false;
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: j */
    public final void mo9488j(C7025g c7025g, float f10) {
        if (f10 == 0.0f) {
            mo9481c(c7025g, true);
            return;
        }
        int i10 = this.f23623h;
        C7020b c7020b = this.f23617b;
        if (i10 == -1) {
            this.f23623h = 0;
            this.f23622g[0] = f10;
            this.f23620e[0] = c7025g.f23660b;
            this.f23621f[0] = -1;
            c7025g.f23670x++;
            c7025g.m9522a(c7020b);
            this.f23616a++;
            if (this.f23625j) {
                return;
            }
            int i11 = this.f23624i + 1;
            this.f23624i = i11;
            int[] iArr = this.f23620e;
            if (i11 >= iArr.length) {
                this.f23625j = true;
                this.f23624i = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f23616a; i13++) {
            int i14 = this.f23620e[i10];
            int i15 = c7025g.f23660b;
            if (i14 == i15) {
                this.f23622g[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f23621f[i10];
        }
        int length = this.f23624i;
        int i16 = length + 1;
        if (this.f23625j) {
            int[] iArr2 = this.f23620e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f23620e;
        if (length >= iArr3.length && this.f23616a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f23620e;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f23620e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f23619d * 2;
            this.f23619d = i18;
            this.f23625j = false;
            this.f23624i = length - 1;
            this.f23622g = Arrays.copyOf(this.f23622g, i18);
            this.f23620e = Arrays.copyOf(this.f23620e, this.f23619d);
            this.f23621f = Arrays.copyOf(this.f23621f, this.f23619d);
        }
        this.f23620e[length] = c7025g.f23660b;
        this.f23622g[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f23621f;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f23621f[length] = this.f23623h;
            this.f23623h = length;
        }
        c7025g.f23670x++;
        c7025g.m9522a(c7020b);
        int i19 = this.f23616a + 1;
        this.f23616a = i19;
        if (!this.f23625j) {
            this.f23624i++;
        }
        int[] iArr7 = this.f23620e;
        if (i19 >= iArr7.length) {
            this.f23625j = true;
        }
        if (this.f23624i >= iArr7.length) {
            this.f23625j = true;
            this.f23624i = iArr7.length - 1;
        }
    }

    @Override // p439V1.C7020b.a
    /* JADX INFO: renamed from: k */
    public final void mo9489k(float f10) {
        int i10 = this.f23623h;
        for (int i11 = 0; i10 != -1 && i11 < this.f23616a; i11++) {
            float[] fArr = this.f23622g;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f23621f[i10];
        }
    }

    public final String toString() {
        int i10 = this.f23623h;
        String string = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f23616a; i11++) {
            StringBuilder sbM2562c = C1491f.m2562c(C0002c.m10d(string, " -> "));
            sbM2562c.append(this.f23622g[i10]);
            sbM2562c.append(" : ");
            StringBuilder sbM2562c2 = C1491f.m2562c(sbM2562c.toString());
            sbM2562c2.append(this.f23618c.f23633c[this.f23620e[i10]]);
            string = sbM2562c2.toString();
            i10 = this.f23621f[i10];
        }
        return string;
    }
}
