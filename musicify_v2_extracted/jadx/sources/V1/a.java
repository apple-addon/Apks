package V1;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f23316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f23317c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23315a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23318d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f23319e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f23320f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f23321g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23322h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23323i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f23324j = false;

    public a(b bVar, c cVar) {
        this.f23316b = bVar;
        this.f23317c = cVar;
    }

    @Override // V1.b.a
    public final g a(int i10) {
        int i11 = this.f23322h;
        for (int i12 = 0; i11 != -1 && i12 < this.f23315a; i12++) {
            if (i12 == i10) {
                return this.f23317c.f23332c[this.f23319e[i11]];
            }
            i11 = this.f23320f[i11];
        }
        return null;
    }

    @Override // V1.b.a
    public final void b() {
        int i10 = this.f23322h;
        for (int i11 = 0; i10 != -1 && i11 < this.f23315a; i11++) {
            float[] fArr = this.f23321g;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f23320f[i10];
        }
    }

    @Override // V1.b.a
    public final float c(g gVar, boolean z10) {
        int i10 = this.f23322h;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f23315a) {
            if (this.f23319e[i10] == gVar.f23358b) {
                if (i10 == this.f23322h) {
                    this.f23322h = this.f23320f[i10];
                } else {
                    int[] iArr = this.f23320f;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    gVar.e(this.f23316b);
                }
                gVar.f23367x--;
                this.f23315a--;
                this.f23319e[i10] = -1;
                if (this.f23324j) {
                    this.f23323i = i10;
                }
                return this.f23321g[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f23320f[i10];
        }
        return 0.0f;
    }

    @Override // V1.b.a
    public final void clear() {
        int i10 = this.f23322h;
        for (int i11 = 0; i10 != -1 && i11 < this.f23315a; i11++) {
            g gVar = this.f23317c.f23332c[this.f23319e[i10]];
            if (gVar != null) {
                gVar.e(this.f23316b);
            }
            i10 = this.f23320f[i10];
        }
        this.f23322h = -1;
        this.f23323i = -1;
        this.f23324j = false;
        this.f23315a = 0;
    }

    @Override // V1.b.a
    public final float d(b bVar, boolean z10) {
        float fH = h(bVar.f23325a);
        c(bVar.f23325a, z10);
        b.a aVar = bVar.f23328d;
        int iE = aVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            g gVarA = aVar.a(i10);
            f(gVarA, aVar.h(gVarA) * fH, z10);
        }
        return fH;
    }

    @Override // V1.b.a
    public final int e() {
        return this.f23315a;
    }

    @Override // V1.b.a
    public final void f(g gVar, float f10, boolean z10) {
        if (f10 <= -0.001f || f10 >= 0.001f) {
            int i10 = this.f23322h;
            b bVar = this.f23316b;
            if (i10 == -1) {
                this.f23322h = 0;
                this.f23321g[0] = f10;
                this.f23319e[0] = gVar.f23358b;
                this.f23320f[0] = -1;
                gVar.f23367x++;
                gVar.a(bVar);
                this.f23315a++;
                if (this.f23324j) {
                    return;
                }
                int i11 = this.f23323i + 1;
                this.f23323i = i11;
                int[] iArr = this.f23319e;
                if (i11 >= iArr.length) {
                    this.f23324j = true;
                    this.f23323i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f23315a; i13++) {
                int i14 = this.f23319e[i10];
                int i15 = gVar.f23358b;
                if (i14 == i15) {
                    float[] fArr = this.f23321g;
                    float f11 = fArr[i10] + f10;
                    if (f11 > -0.001f && f11 < 0.001f) {
                        f11 = 0.0f;
                    }
                    fArr[i10] = f11;
                    if (f11 == 0.0f) {
                        if (i10 == this.f23322h) {
                            this.f23322h = this.f23320f[i10];
                        } else {
                            int[] iArr2 = this.f23320f;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            gVar.e(bVar);
                        }
                        if (this.f23324j) {
                            this.f23323i = i10;
                        }
                        gVar.f23367x--;
                        this.f23315a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f23320f[i10];
            }
            int length = this.f23323i;
            int i16 = length + 1;
            if (this.f23324j) {
                int[] iArr3 = this.f23319e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f23319e;
            if (length >= iArr4.length && this.f23315a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f23319e;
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
            int[] iArr6 = this.f23319e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f23318d * 2;
                this.f23318d = i18;
                this.f23324j = false;
                this.f23323i = length - 1;
                this.f23321g = Arrays.copyOf(this.f23321g, i18);
                this.f23319e = Arrays.copyOf(this.f23319e, this.f23318d);
                this.f23320f = Arrays.copyOf(this.f23320f, this.f23318d);
            }
            this.f23319e[length] = gVar.f23358b;
            this.f23321g[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f23320f;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f23320f[length] = this.f23322h;
                this.f23322h = length;
            }
            gVar.f23367x++;
            gVar.a(bVar);
            this.f23315a++;
            if (!this.f23324j) {
                this.f23323i++;
            }
            int i19 = this.f23323i;
            int[] iArr8 = this.f23319e;
            if (i19 >= iArr8.length) {
                this.f23324j = true;
                this.f23323i = iArr8.length - 1;
            }
        }
    }

    @Override // V1.b.a
    public final float g(int i10) {
        int i11 = this.f23322h;
        for (int i12 = 0; i11 != -1 && i12 < this.f23315a; i12++) {
            if (i12 == i10) {
                return this.f23321g[i11];
            }
            i11 = this.f23320f[i11];
        }
        return 0.0f;
    }

    @Override // V1.b.a
    public final float h(g gVar) {
        int i10 = this.f23322h;
        for (int i11 = 0; i10 != -1 && i11 < this.f23315a; i11++) {
            if (this.f23319e[i10] == gVar.f23358b) {
                return this.f23321g[i10];
            }
            i10 = this.f23320f[i10];
        }
        return 0.0f;
    }

    @Override // V1.b.a
    public final boolean i(g gVar) {
        int i10 = this.f23322h;
        if (i10 != -1) {
            for (int i11 = 0; i10 != -1 && i11 < this.f23315a; i11++) {
                if (this.f23319e[i10] == gVar.f23358b) {
                    return true;
                }
                i10 = this.f23320f[i10];
            }
        }
        return false;
    }

    @Override // V1.b.a
    public final void j(g gVar, float f10) {
        if (f10 == 0.0f) {
            c(gVar, true);
            return;
        }
        int i10 = this.f23322h;
        b bVar = this.f23316b;
        if (i10 == -1) {
            this.f23322h = 0;
            this.f23321g[0] = f10;
            this.f23319e[0] = gVar.f23358b;
            this.f23320f[0] = -1;
            gVar.f23367x++;
            gVar.a(bVar);
            this.f23315a++;
            if (this.f23324j) {
                return;
            }
            int i11 = this.f23323i + 1;
            this.f23323i = i11;
            int[] iArr = this.f23319e;
            if (i11 >= iArr.length) {
                this.f23324j = true;
                this.f23323i = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f23315a; i13++) {
            int i14 = this.f23319e[i10];
            int i15 = gVar.f23358b;
            if (i14 == i15) {
                this.f23321g[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f23320f[i10];
        }
        int length = this.f23323i;
        int i16 = length + 1;
        if (this.f23324j) {
            int[] iArr2 = this.f23319e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f23319e;
        if (length >= iArr3.length && this.f23315a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f23319e;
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
        int[] iArr5 = this.f23319e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f23318d * 2;
            this.f23318d = i18;
            this.f23324j = false;
            this.f23323i = length - 1;
            this.f23321g = Arrays.copyOf(this.f23321g, i18);
            this.f23319e = Arrays.copyOf(this.f23319e, this.f23318d);
            this.f23320f = Arrays.copyOf(this.f23320f, this.f23318d);
        }
        this.f23319e[length] = gVar.f23358b;
        this.f23321g[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f23320f;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f23320f[length] = this.f23322h;
            this.f23322h = length;
        }
        gVar.f23367x++;
        gVar.a(bVar);
        int i19 = this.f23315a + 1;
        this.f23315a = i19;
        if (!this.f23324j) {
            this.f23323i++;
        }
        int[] iArr7 = this.f23319e;
        if (i19 >= iArr7.length) {
            this.f23324j = true;
        }
        if (this.f23323i >= iArr7.length) {
            this.f23324j = true;
            this.f23323i = iArr7.length - 1;
        }
    }

    @Override // V1.b.a
    public final void k(float f10) {
        int i10 = this.f23322h;
        for (int i11 = 0; i10 != -1 && i11 < this.f23315a; i11++) {
            float[] fArr = this.f23321g;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f23320f[i10];
        }
    }

    public final String toString() {
        int i10 = this.f23322h;
        String string = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f23315a; i11++) {
            StringBuilder sbC = G3.f.c(A.c.d(string, " -> "));
            sbC.append(this.f23321g[i10]);
            sbC.append(" : ");
            StringBuilder sbC2 = G3.f.c(sbC.toString());
            sbC2.append(this.f23317c.f23332c[this.f23319e[i10]]);
            string = sbC2.toString();
            i10 = this.f23320f[i10];
        }
        return string;
    }
}
