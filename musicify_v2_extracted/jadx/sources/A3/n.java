package A3;

import com.apple.android.music.playback.BR;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b<?> f224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f226k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f228n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f229o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f230p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f231q;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements b<float[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float[] f232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f235d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f236e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f237f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f238g;

        public a() {
            int i10 = n.this.f223h;
            this.f232a = new float[i10];
            int i11 = n.this.f217b;
            this.f233b = new float[i10 * i11];
            this.f234c = new float[i10 * i11];
            this.f235d = new float[i10 * i11];
        }

        @Override // A3.n.b
        public final void a(int i10, ByteBuffer byteBuffer) {
            FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
            float[] fArr = this.f233b;
            n nVar = n.this;
            floatBufferAsFloatBuffer.get(fArr, nVar.f225j * nVar.f217b, i10 / 4);
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // A3.n.b
        public final void b(int i10, ByteBuffer byteBuffer) {
            FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
            float[] fArr = this.f234c;
            n nVar = n.this;
            floatBufferAsFloatBuffer.put(fArr, 0, nVar.f217b * i10);
            byteBuffer.position((i10 * 4 * nVar.f217b) + byteBuffer.position());
        }

        @Override // A3.n.b
        public final void c(int i10, int i11) {
            for (int i12 = 0; i12 < n.this.f217b * i11; i12++) {
                this.f233b[i10 + i12] = 0.0f;
            }
        }

        @Override // A3.n.b
        public final void d(int i10, int i11) {
            n nVar = n.this;
            int i12 = nVar.f223h / i11;
            int i13 = nVar.f217b;
            int i14 = i11 * i13;
            int i15 = i10 * i13;
            for (int i16 = 0; i16 < i12; i16++) {
                double d10 = 0.0d;
                for (int i17 = 0; i17 < i14; i17++) {
                    d10 += (double) this.f233b[(i16 * i14) + i15 + i17];
                }
                this.f232a[i16] = (float) (d10 / ((double) i14));
            }
        }

        @Override // A3.n.b
        public final int e(int i10, int i11, int i12) {
            return s(i10, i11, i12, this.f233b);
        }

        @Override // A3.n.b
        public final void f(int i10) {
            this.f234c = r(this.f234c, n.this.f226k, i10);
        }

        @Override // A3.n.b
        public final void flush() {
            this.f238g = 0.0d;
            this.f236e = 0.0d;
            this.f237f = 0.0d;
        }

        @Override // A3.n.b
        public final boolean g() {
            double d10 = this.f236e;
            return d10 != 0.0d && n.this.f230p != 0 && this.f237f <= d10 * 3.0d && d10 * 2.0d > this.f238g * 3.0d;
        }

        @Override // A3.n.b
        public final void h(int i10, int i11, int i12, int i13, int i14) {
            float[] fArr = this.f234c;
            float[] fArr2 = this.f233b;
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = (i12 * i11) + i15;
                int i17 = (i14 * i11) + i15;
                int i18 = (i13 * i11) + i15;
                for (int i19 = 0; i19 < i10; i19++) {
                    fArr[i16] = ((fArr2[i17] * i19) + (fArr2[i18] * (i10 - i19))) / i10;
                    i16 += i11;
                    i18 += i11;
                    i17 += i11;
                }
            }
        }

        @Override // A3.n.b
        public final void i(int i10) {
            this.f233b = r(this.f233b, n.this.f225j, i10);
        }

        @Override // A3.n.b
        public final int j(int i10, int i11) {
            return s(0, i10, i11, this.f232a);
        }

        @Override // A3.n.b
        public final void k(int i10, long j10, long j11) {
            int i11 = 0;
            while (true) {
                n nVar = n.this;
                int i12 = nVar.f217b;
                if (i11 >= i12) {
                    return;
                }
                float[] fArr = this.f234c;
                int i13 = (nVar.f226k * i12) + i11;
                float[] fArr2 = this.f235d;
                int i14 = (i10 * i12) + i11;
                float f10 = fArr2[i14];
                float f11 = fArr2[i14 + i12];
                long j12 = ((long) nVar.f228n) * j10;
                int i15 = nVar.f227m;
                long j13 = ((long) (i15 + 1)) * j11;
                long j14 = j13 - j12;
                long j15 = j13 - (((long) i15) * j11);
                fArr[i13] = (((j15 - j14) * f11) + (j14 * f10)) / j15;
                i11++;
            }
        }

        @Override // A3.n.b
        public final void l() {
            this.f238g = this.f236e;
        }

        @Override // A3.n.b
        public final float[] m() {
            return this.f233b;
        }

        @Override // A3.n.b
        public final float[] n() {
            return this.f234c;
        }

        @Override // A3.n.b
        public final float[] o() {
            return this.f235d;
        }

        @Override // A3.n.b
        public final void p(int i10) {
            this.f235d = r(this.f235d, n.this.l, i10);
        }

        @Override // A3.n.b
        public final int q() {
            return 4;
        }

        public final float[] r(float[] fArr, int i10, int i11) {
            int length = fArr.length;
            int i12 = n.this.f217b;
            int i13 = length / i12;
            return i10 + i11 <= i13 ? fArr : Arrays.copyOf(fArr, (((i13 * 3) / 2) + i11) * i12);
        }

        public final int s(int i10, int i11, int i12, float[] fArr) {
            int i13 = n.this.f217b * i10;
            double d10 = 1.0d;
            int i14 = 0;
            double d11 = 0.0d;
            int i15 = 255;
            int i16 = i11;
            while (i16 <= i12) {
                double dAbs = 0.0d;
                for (int i17 = 0; i17 < i16; i17++) {
                    dAbs += (double) Math.abs(fArr[i13 + i17] - fArr[(i13 + i16) + i17]);
                }
                int i18 = i13;
                double d12 = i16;
                if (((double) i14) * dAbs < d10 * d12) {
                    i14 = i16;
                    d10 = dAbs;
                }
                if (((double) i15) * dAbs > d12 * d11) {
                    i15 = i16;
                    d11 = dAbs;
                }
                i16++;
                i13 = i18;
            }
            this.f236e = d10 / ((double) i14);
            this.f237f = d11 / ((double) i15);
            return i14;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        void a(int i10, ByteBuffer byteBuffer);

        void b(int i10, ByteBuffer byteBuffer);

        void c(int i10, int i11);

        void d(int i10, int i11);

        int e(int i10, int i11, int i12);

        void f(int i10);

        void flush();

        boolean g();

        void h(int i10, int i11, int i12, int i13, int i14);

        void i(int i10);

        int j(int i10, int i11);

        void k(int i10, long j10, long j11);

        void l();

        T m();

        T n();

        T o();

        void p(int i10);

        int q();
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements b<short[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final short[] f240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public short[] f241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public short[] f242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public short[] f243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f244e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f245f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f246g;

        public c() {
            int i10 = n.this.f223h;
            this.f240a = new short[i10];
            int i11 = n.this.f217b;
            this.f241b = new short[i10 * i11];
            this.f242c = new short[i10 * i11];
            this.f243d = new short[i10 * i11];
        }

        @Override // A3.n.b
        public final void a(int i10, ByteBuffer byteBuffer) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            short[] sArr = this.f241b;
            n nVar = n.this;
            shortBufferAsShortBuffer.get(sArr, nVar.f225j * nVar.f217b, i10 / 2);
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // A3.n.b
        public final void b(int i10, ByteBuffer byteBuffer) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            short[] sArr = this.f242c;
            n nVar = n.this;
            shortBufferAsShortBuffer.put(sArr, 0, nVar.f217b * i10);
            byteBuffer.position((i10 * 2 * nVar.f217b) + byteBuffer.position());
        }

        @Override // A3.n.b
        public final void c(int i10, int i11) {
            for (int i12 = 0; i12 < n.this.f217b * i11; i12++) {
                this.f241b[i10 + i12] = 0;
            }
        }

        @Override // A3.n.b
        public final void d(int i10, int i11) {
            short[] sArr = this.f241b;
            n nVar = n.this;
            int i12 = nVar.f223h / i11;
            int i13 = nVar.f217b;
            int i14 = i11 * i13;
            int i15 = i10 * i13;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = 0;
                for (int i18 = 0; i18 < i14; i18++) {
                    i17 += sArr[(i16 * i14) + i15 + i18];
                }
                this.f240a[i16] = (short) (i17 / i14);
            }
        }

        @Override // A3.n.b
        public final int e(int i10, int i11, int i12) {
            return s(this.f241b, i10, i11, i12);
        }

        @Override // A3.n.b
        public final void f(int i10) {
            this.f242c = r(this.f242c, n.this.f226k, i10);
        }

        @Override // A3.n.b
        public final void flush() {
            this.f246g = 0;
            this.f244e = 0;
            this.f245f = 0;
        }

        @Override // A3.n.b
        public final boolean g() {
            int i10 = this.f244e;
            return i10 != 0 && n.this.f230p != 0 && this.f245f <= i10 * 3 && i10 * 2 > this.f246g * 3;
        }

        @Override // A3.n.b
        public final void h(int i10, int i11, int i12, int i13, int i14) {
            short[] sArr = this.f242c;
            short[] sArr2 = this.f241b;
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = (i12 * i11) + i15;
                int i17 = (i14 * i11) + i15;
                int i18 = (i13 * i11) + i15;
                for (int i19 = 0; i19 < i10; i19++) {
                    sArr[i16] = (short) (((sArr2[i17] * i19) + ((i10 - i19) * sArr2[i18])) / i10);
                    i16 += i11;
                    i18 += i11;
                    i17 += i11;
                }
            }
        }

        @Override // A3.n.b
        public final void i(int i10) {
            this.f241b = r(this.f241b, n.this.f225j, i10);
        }

        @Override // A3.n.b
        public final int j(int i10, int i11) {
            return s(this.f240a, 0, i10, i11);
        }

        @Override // A3.n.b
        public final void k(int i10, long j10, long j11) {
            int i11 = 0;
            while (true) {
                n nVar = n.this;
                int i12 = nVar.f217b;
                if (i11 >= i12) {
                    return;
                }
                short[] sArr = this.f242c;
                int i13 = (nVar.f226k * i12) + i11;
                short[] sArr2 = this.f243d;
                int i14 = (i10 * i12) + i11;
                short s10 = sArr2[i14];
                short s11 = sArr2[i14 + i12];
                long j12 = ((long) nVar.f228n) * j10;
                int i15 = nVar.f227m;
                long j13 = ((long) (i15 + 1)) * j11;
                long j14 = j13 - j12;
                long j15 = j13 - (((long) i15) * j11);
                sArr[i13] = (short) ((((j15 - j14) * ((long) s11)) + (((long) s10) * j14)) / j15);
                i11++;
            }
        }

        @Override // A3.n.b
        public final void l() {
            this.f246g = this.f244e;
        }

        @Override // A3.n.b
        public final short[] m() {
            return this.f241b;
        }

        @Override // A3.n.b
        public final short[] n() {
            return this.f242c;
        }

        @Override // A3.n.b
        public final short[] o() {
            return this.f243d;
        }

        @Override // A3.n.b
        public final void p(int i10) {
            this.f243d = r(this.f243d, n.this.l, i10);
        }

        @Override // A3.n.b
        public final int q() {
            return 2;
        }

        public final short[] r(short[] sArr, int i10, int i11) {
            int length = sArr.length;
            int i12 = n.this.f217b;
            int i13 = length / i12;
            return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
        }

        public final int s(short[] sArr, int i10, int i11, int i12) {
            int i13 = i10 * n.this.f217b;
            int i14 = 255;
            int i15 = 1;
            int i16 = 0;
            int i17 = 0;
            while (i11 <= i12) {
                int iAbs = 0;
                for (int i18 = 0; i18 < i11; i18++) {
                    iAbs += Math.abs(sArr[i13 + i18] - sArr[(i13 + i11) + i18]);
                }
                if (iAbs * i16 < i15 * i11) {
                    i16 = i11;
                    i15 = iAbs;
                }
                if (iAbs * i14 > i17 * i11) {
                    i14 = i11;
                    i17 = iAbs;
                }
                i11++;
            }
            this.f244e = i15 / i16;
            this.f245f = i17 / i14;
            return i16;
        }
    }

    public n(int i10, int i11, float f10, float f11, int i12, boolean z10) {
        this.f216a = i10;
        this.f217b = i11;
        this.f218c = f10;
        this.f219d = f11;
        this.f220e = i10 / i12;
        this.f221f = i10 / BR.sidePadding;
        int i13 = i10 / 65;
        this.f222g = i13;
        this.f223h = i13 * 2;
        this.f224i = z10 ? new a() : new c();
    }

    public final void a(int i10, int i11) {
        b<?> bVar = this.f224i;
        bVar.f(i11);
        Object objM = bVar.m();
        int i12 = this.f217b;
        System.arraycopy(objM, i10 * i12, bVar.n(), this.f226k * i12, i12 * i11);
        this.f226k += i11;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0238 A[LOOP:3: B:13:0x003d->B:90:0x0238, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0174 A[EDGE_INSN: B:99:0x0174->B:56:0x0174 BREAK  A[LOOP:3: B:13:0x003d->B:90:0x0238], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        float f10;
        int iJ;
        double d10;
        int i10;
        int i11;
        int i12;
        int i13;
        long j10;
        long j11;
        int i14 = this.f226k;
        float f11 = this.f218c;
        float f12 = this.f219d;
        double d11 = f11 / f12;
        float f13 = this.f220e * f12;
        b<?> bVar = this.f224i;
        int i15 = this.f216a;
        int i16 = this.f217b;
        int i17 = 1;
        if (d11 > 1.0000100135803223d || d11 < 0.9999899864196777d) {
            int i18 = this.f225j;
            int i19 = this.f223h;
            if (i18 >= i19) {
                int i20 = 0;
                while (true) {
                    int i21 = this.f229o;
                    if (i21 > 0) {
                        int iMin = Math.min(i19, i21);
                        a(i20, iMin);
                        this.f229o -= iMin;
                        i20 += iMin;
                        f10 = f13;
                        d10 = d11;
                    } else {
                        int i22 = i15 > 4000 ? i15 / 4000 : i17;
                        int i23 = this.f222g;
                        int i24 = this.f221f;
                        if (i16 == i17 && i22 == i17) {
                            iJ = bVar.e(i20, i24, i23);
                            f10 = f13;
                        } else {
                            bVar.d(i20, i22);
                            f10 = f13;
                            int iJ2 = bVar.j(i24 / i22, i23 / i22);
                            if (i22 != i17) {
                                int i25 = iJ2 * i22;
                                int i26 = i22 * 4;
                                int i27 = i25 - i26;
                                int i28 = i25 + i26;
                                if (i27 >= i24) {
                                    i24 = i27;
                                }
                                if (i28 <= i23) {
                                    i23 = i28;
                                }
                                if (i16 == i17) {
                                    iJ = bVar.e(i20, i24, i23);
                                } else {
                                    bVar.d(i20, i17);
                                    iJ = bVar.j(i24, i23);
                                }
                            } else {
                                iJ = iJ2;
                            }
                        }
                        int i29 = bVar.g() ? this.f230p : iJ;
                        bVar.l();
                        this.f230p = iJ;
                        if (d11 > 1.0d) {
                            if (d11 >= 2.0d) {
                                d10 = d11;
                                double d12 = (((double) i29) / (d11 - 1.0d)) + this.f231q;
                                int iRound = (int) Math.round(d12);
                                this.f231q = d12 - ((double) iRound);
                                i11 = iRound;
                            } else {
                                d10 = d11;
                                double d13 = (((2.0d - d10) * ((double) i29)) / (d10 - 1.0d)) + this.f231q;
                                int iRound2 = (int) Math.round(d13);
                                this.f229o = iRound2;
                                this.f231q = d13 - ((double) iRound2);
                                i11 = i29;
                            }
                            bVar.f(i11);
                            bVar.h(i11, this.f217b, this.f226k, i20, i20 + i29);
                            this.f226k += i11;
                            i20 = i29 + i11 + i20;
                        } else {
                            d10 = d11;
                            i19 = i19;
                            if (d10 < 0.5d) {
                                double d14 = ((((double) i29) * d10) / (1.0d - d10)) + this.f231q;
                                int iRound3 = (int) Math.round(d14);
                                this.f231q = d14 - ((double) iRound3);
                                i10 = iRound3;
                            } else {
                                double d15 = ((((d10 * 2.0d) - 1.0d) * ((double) i29)) / (1.0d - d10)) + this.f231q;
                                int iRound4 = (int) Math.round(d15);
                                this.f229o = iRound4;
                                this.f231q = d15 - ((double) iRound4);
                                i10 = i29;
                            }
                            int i30 = i29 + i10;
                            bVar.f(i30);
                            System.arraycopy(bVar.m(), i20 * i16, bVar.n(), this.f226k * i16, i29 * i16);
                            int i31 = i20;
                            bVar.h(i10, this.f217b, this.f226k + i29, i29 + i20, i31);
                            this.f226k += i30;
                            i20 = i31 + i10;
                        }
                        if (i20 + i19 > i18) {
                            break;
                        }
                        i19 = i19;
                        f13 = f10;
                        i17 = i17;
                        d11 = d10;
                    }
                    if (i20 + i19 > i18) {
                        break;
                        break;
                    }
                    i19 = i19;
                    f13 = f10;
                    i17 = i17;
                    d11 = d10;
                }
                int i32 = this.f225j - i20;
                System.arraycopy(bVar.m(), i20 * i16, bVar.m(), 0, i32 * i16);
                this.f225j = i32;
            }
            if (f10 != 1.0f || this.f226k == i14) {
            }
            long j12 = (long) (i15 / f10);
            long j13 = i15;
            while (j12 != 0 && j13 != 0 && j12 % 2 == 0 && j13 % 2 == 0) {
                j12 /= 2;
                j13 /= 2;
            }
            int i33 = this.f226k - i14;
            bVar.p(i33);
            System.arraycopy(bVar.n(), i14 * i16, bVar.o(), this.l * i16, i33 * i16);
            this.f226k = i14;
            this.l += i33;
            int i34 = 0;
            while (true) {
                i12 = this.l - 1;
                if (i34 >= i12) {
                    break;
                }
                while (true) {
                    i13 = this.f227m + 1;
                    j10 = i13;
                    long j14 = j10 * j12;
                    j11 = this.f228n;
                    if (j14 <= j11 * j13) {
                        break;
                    }
                    int i35 = i17;
                    bVar.f(i35);
                    bVar.k(i34, j13, j12);
                    this.f228n += i35;
                    this.f226k += i35;
                }
                int i36 = i17;
                this.f227m = i13;
                if (j10 == j13) {
                    this.f227m = 0;
                    F3.m.y(j11 == j12 ? i36 : 0);
                    this.f228n = 0;
                }
                i34++;
                i17 = i36;
            }
            if (i12 == 0) {
                return;
            }
            System.arraycopy(bVar.o(), i12 * i16, bVar.o(), 0, (this.l - i12) * i16);
            this.l -= i12;
            return;
        }
        a(0, this.f225j);
        this.f225j = 0;
        f10 = f13;
        i17 = 1;
        if (f10 != 1.0f) {
        }
    }
}
