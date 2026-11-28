package p003A3;

import com.apple.android.music.playback.C13449BR;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import p112F3.C1255m;

/* JADX INFO: renamed from: A3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0059n {

    /* JADX INFO: renamed from: a */
    public final int f177a;

    /* JADX INFO: renamed from: b */
    public final int f178b;

    /* JADX INFO: renamed from: c */
    public final float f179c;

    /* JADX INFO: renamed from: d */
    public final float f180d;

    /* JADX INFO: renamed from: e */
    public final float f181e;

    /* JADX INFO: renamed from: f */
    public final int f182f;

    /* JADX INFO: renamed from: g */
    public final int f183g;

    /* JADX INFO: renamed from: h */
    public final int f184h;

    /* JADX INFO: renamed from: i */
    public final b<?> f185i;

    /* JADX INFO: renamed from: j */
    public int f186j;

    /* JADX INFO: renamed from: k */
    public int f187k;

    /* JADX INFO: renamed from: l */
    public int f188l;

    /* JADX INFO: renamed from: m */
    public int f189m;

    /* JADX INFO: renamed from: n */
    public int f190n;

    /* JADX INFO: renamed from: o */
    public int f191o;

    /* JADX INFO: renamed from: p */
    public int f192p;

    /* JADX INFO: renamed from: q */
    public double f193q;

    /* JADX INFO: renamed from: A3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements b<float[]> {

        /* JADX INFO: renamed from: a */
        public final float[] f194a;

        /* JADX INFO: renamed from: b */
        public float[] f195b;

        /* JADX INFO: renamed from: c */
        public float[] f196c;

        /* JADX INFO: renamed from: d */
        public float[] f197d;

        /* JADX INFO: renamed from: e */
        public double f198e;

        /* JADX INFO: renamed from: f */
        public double f199f;

        /* JADX INFO: renamed from: g */
        public double f200g;

        public a() {
            int i10 = C0059n.this.f184h;
            this.f194a = new float[i10];
            int i11 = C0059n.this.f178b;
            this.f195b = new float[i10 * i11];
            this.f196c = new float[i10 * i11];
            this.f197d = new float[i10 * i11];
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: a */
        public final void mo158a(int i10, ByteBuffer byteBuffer) {
            FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
            float[] fArr = this.f195b;
            C0059n c0059n = C0059n.this;
            floatBufferAsFloatBuffer.get(fArr, c0059n.f186j * c0059n.f178b, i10 / 4);
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: b */
        public final void mo159b(int i10, ByteBuffer byteBuffer) {
            FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
            float[] fArr = this.f196c;
            C0059n c0059n = C0059n.this;
            floatBufferAsFloatBuffer.put(fArr, 0, c0059n.f178b * i10);
            byteBuffer.position((i10 * 4 * c0059n.f178b) + byteBuffer.position());
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: c */
        public final void mo160c(int i10, int i11) {
            for (int i12 = 0; i12 < C0059n.this.f178b * i11; i12++) {
                this.f195b[i10 + i12] = 0.0f;
            }
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: d */
        public final void mo161d(int i10, int i11) {
            C0059n c0059n = C0059n.this;
            int i12 = c0059n.f184h / i11;
            int i13 = c0059n.f178b;
            int i14 = i11 * i13;
            int i15 = i10 * i13;
            for (int i16 = 0; i16 < i12; i16++) {
                double d10 = 0.0d;
                for (int i17 = 0; i17 < i14; i17++) {
                    d10 += (double) this.f195b[(i16 * i14) + i15 + i17];
                }
                this.f194a[i16] = (float) (d10 / ((double) i14));
            }
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: e */
        public final int mo162e(int i10, int i11, int i12) {
            return m176s(i10, i11, i12, this.f195b);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: f */
        public final void mo163f(int i10) {
            this.f196c = m175r(this.f196c, C0059n.this.f187k, i10);
        }

        @Override // p003A3.C0059n.b
        public final void flush() {
            this.f200g = 0.0d;
            this.f198e = 0.0d;
            this.f199f = 0.0d;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: g */
        public final boolean mo164g() {
            double d10 = this.f198e;
            return d10 != 0.0d && C0059n.this.f192p != 0 && this.f199f <= d10 * 3.0d && d10 * 2.0d > this.f200g * 3.0d;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: h */
        public final void mo165h(int i10, int i11, int i12, int i13, int i14) {
            float[] fArr = this.f196c;
            float[] fArr2 = this.f195b;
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

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: i */
        public final void mo166i(int i10) {
            this.f195b = m175r(this.f195b, C0059n.this.f186j, i10);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: j */
        public final int mo167j(int i10, int i11) {
            return m176s(0, i10, i11, this.f194a);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: k */
        public final void mo168k(int i10, long j10, long j11) {
            int i11 = 0;
            while (true) {
                C0059n c0059n = C0059n.this;
                int i12 = c0059n.f178b;
                if (i11 >= i12) {
                    return;
                }
                float[] fArr = this.f196c;
                int i13 = (c0059n.f187k * i12) + i11;
                float[] fArr2 = this.f197d;
                int i14 = (i10 * i12) + i11;
                float f10 = fArr2[i14];
                float f11 = fArr2[i14 + i12];
                long j12 = ((long) c0059n.f190n) * j10;
                int i15 = c0059n.f189m;
                long j13 = ((long) (i15 + 1)) * j11;
                long j14 = j13 - j12;
                long j15 = j13 - (((long) i15) * j11);
                fArr[i13] = (((j15 - j14) * f11) + (j14 * f10)) / j15;
                i11++;
            }
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: l */
        public final void mo169l() {
            this.f200g = this.f198e;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: m */
        public final float[] mo170m() {
            return this.f195b;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: n */
        public final float[] mo171n() {
            return this.f196c;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: o */
        public final float[] mo172o() {
            return this.f197d;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: p */
        public final void mo173p(int i10) {
            this.f197d = m175r(this.f197d, C0059n.this.f188l, i10);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: q */
        public final int mo174q() {
            return 4;
        }

        /* JADX INFO: renamed from: r */
        public final float[] m175r(float[] fArr, int i10, int i11) {
            int length = fArr.length;
            int i12 = C0059n.this.f178b;
            int i13 = length / i12;
            return i10 + i11 <= i13 ? fArr : Arrays.copyOf(fArr, (((i13 * 3) / 2) + i11) * i12);
        }

        /* JADX INFO: renamed from: s */
        public final int m176s(int i10, int i11, int i12, float[] fArr) {
            int i13 = C0059n.this.f178b * i10;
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
            this.f198e = d10 / ((double) i14);
            this.f199f = d11 / ((double) i15);
            return i14;
        }
    }

    /* JADX INFO: renamed from: A3.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo158a(int i10, ByteBuffer byteBuffer);

        /* JADX INFO: renamed from: b */
        void mo159b(int i10, ByteBuffer byteBuffer);

        /* JADX INFO: renamed from: c */
        void mo160c(int i10, int i11);

        /* JADX INFO: renamed from: d */
        void mo161d(int i10, int i11);

        /* JADX INFO: renamed from: e */
        int mo162e(int i10, int i11, int i12);

        /* JADX INFO: renamed from: f */
        void mo163f(int i10);

        void flush();

        /* JADX INFO: renamed from: g */
        boolean mo164g();

        /* JADX INFO: renamed from: h */
        void mo165h(int i10, int i11, int i12, int i13, int i14);

        /* JADX INFO: renamed from: i */
        void mo166i(int i10);

        /* JADX INFO: renamed from: j */
        int mo167j(int i10, int i11);

        /* JADX INFO: renamed from: k */
        void mo168k(int i10, long j10, long j11);

        /* JADX INFO: renamed from: l */
        void mo169l();

        /* JADX INFO: renamed from: m */
        T mo170m();

        /* JADX INFO: renamed from: n */
        T mo171n();

        /* JADX INFO: renamed from: o */
        T mo172o();

        /* JADX INFO: renamed from: p */
        void mo173p(int i10);

        /* JADX INFO: renamed from: q */
        int mo174q();
    }

    /* JADX INFO: renamed from: A3.n$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements b<short[]> {

        /* JADX INFO: renamed from: a */
        public final short[] f202a;

        /* JADX INFO: renamed from: b */
        public short[] f203b;

        /* JADX INFO: renamed from: c */
        public short[] f204c;

        /* JADX INFO: renamed from: d */
        public short[] f205d;

        /* JADX INFO: renamed from: e */
        public int f206e;

        /* JADX INFO: renamed from: f */
        public int f207f;

        /* JADX INFO: renamed from: g */
        public int f208g;

        public c() {
            int i10 = C0059n.this.f184h;
            this.f202a = new short[i10];
            int i11 = C0059n.this.f178b;
            this.f203b = new short[i10 * i11];
            this.f204c = new short[i10 * i11];
            this.f205d = new short[i10 * i11];
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: a */
        public final void mo158a(int i10, ByteBuffer byteBuffer) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            short[] sArr = this.f203b;
            C0059n c0059n = C0059n.this;
            shortBufferAsShortBuffer.get(sArr, c0059n.f186j * c0059n.f178b, i10 / 2);
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: b */
        public final void mo159b(int i10, ByteBuffer byteBuffer) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            short[] sArr = this.f204c;
            C0059n c0059n = C0059n.this;
            shortBufferAsShortBuffer.put(sArr, 0, c0059n.f178b * i10);
            byteBuffer.position((i10 * 2 * c0059n.f178b) + byteBuffer.position());
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: c */
        public final void mo160c(int i10, int i11) {
            for (int i12 = 0; i12 < C0059n.this.f178b * i11; i12++) {
                this.f203b[i10 + i12] = 0;
            }
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: d */
        public final void mo161d(int i10, int i11) {
            short[] sArr = this.f203b;
            C0059n c0059n = C0059n.this;
            int i12 = c0059n.f184h / i11;
            int i13 = c0059n.f178b;
            int i14 = i11 * i13;
            int i15 = i10 * i13;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = 0;
                for (int i18 = 0; i18 < i14; i18++) {
                    i17 += sArr[(i16 * i14) + i15 + i18];
                }
                this.f202a[i16] = (short) (i17 / i14);
            }
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: e */
        public final int mo162e(int i10, int i11, int i12) {
            return m178s(this.f203b, i10, i11, i12);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: f */
        public final void mo163f(int i10) {
            this.f204c = m177r(this.f204c, C0059n.this.f187k, i10);
        }

        @Override // p003A3.C0059n.b
        public final void flush() {
            this.f208g = 0;
            this.f206e = 0;
            this.f207f = 0;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: g */
        public final boolean mo164g() {
            int i10 = this.f206e;
            return i10 != 0 && C0059n.this.f192p != 0 && this.f207f <= i10 * 3 && i10 * 2 > this.f208g * 3;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: h */
        public final void mo165h(int i10, int i11, int i12, int i13, int i14) {
            short[] sArr = this.f204c;
            short[] sArr2 = this.f203b;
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

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: i */
        public final void mo166i(int i10) {
            this.f203b = m177r(this.f203b, C0059n.this.f186j, i10);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: j */
        public final int mo167j(int i10, int i11) {
            return m178s(this.f202a, 0, i10, i11);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: k */
        public final void mo168k(int i10, long j10, long j11) {
            int i11 = 0;
            while (true) {
                C0059n c0059n = C0059n.this;
                int i12 = c0059n.f178b;
                if (i11 >= i12) {
                    return;
                }
                short[] sArr = this.f204c;
                int i13 = (c0059n.f187k * i12) + i11;
                short[] sArr2 = this.f205d;
                int i14 = (i10 * i12) + i11;
                short s10 = sArr2[i14];
                short s11 = sArr2[i14 + i12];
                long j12 = ((long) c0059n.f190n) * j10;
                int i15 = c0059n.f189m;
                long j13 = ((long) (i15 + 1)) * j11;
                long j14 = j13 - j12;
                long j15 = j13 - (((long) i15) * j11);
                sArr[i13] = (short) ((((j15 - j14) * ((long) s11)) + (((long) s10) * j14)) / j15);
                i11++;
            }
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: l */
        public final void mo169l() {
            this.f208g = this.f206e;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: m */
        public final short[] mo170m() {
            return this.f203b;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: n */
        public final short[] mo171n() {
            return this.f204c;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: o */
        public final short[] mo172o() {
            return this.f205d;
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: p */
        public final void mo173p(int i10) {
            this.f205d = m177r(this.f205d, C0059n.this.f188l, i10);
        }

        @Override // p003A3.C0059n.b
        /* JADX INFO: renamed from: q */
        public final int mo174q() {
            return 2;
        }

        /* JADX INFO: renamed from: r */
        public final short[] m177r(short[] sArr, int i10, int i11) {
            int length = sArr.length;
            int i12 = C0059n.this.f178b;
            int i13 = length / i12;
            return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
        }

        /* JADX INFO: renamed from: s */
        public final int m178s(short[] sArr, int i10, int i11, int i12) {
            int i13 = i10 * C0059n.this.f178b;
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
            this.f206e = i15 / i16;
            this.f207f = i17 / i14;
            return i16;
        }
    }

    public C0059n(int i10, int i11, float f10, float f11, int i12, boolean z10) {
        this.f177a = i10;
        this.f178b = i11;
        this.f179c = f10;
        this.f180d = f11;
        this.f181e = i10 / i12;
        this.f182f = i10 / C13449BR.sidePadding;
        int i13 = i10 / 65;
        this.f183g = i13;
        this.f184h = i13 * 2;
        this.f185i = z10 ? new a() : new c();
    }

    /* JADX INFO: renamed from: a */
    public final void m156a(int i10, int i11) {
        b<?> bVar = this.f185i;
        bVar.mo163f(i11);
        Object objMo170m = bVar.mo170m();
        int i12 = this.f178b;
        System.arraycopy(objMo170m, i10 * i12, bVar.mo171n(), this.f187k * i12, i12 * i11);
        this.f187k += i11;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0238 A[LOOP:3: B:13:0x003d->B:90:0x0238, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0174 A[EDGE_INSN: B:99:0x0174->B:56:0x0174 BREAK  A[LOOP:3: B:13:0x003d->B:90:0x0238], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m157b() {
        float f10;
        int iMo167j;
        double d10;
        int i10;
        int i11;
        int i12;
        int i13;
        long j10;
        long j11;
        int i14 = this.f187k;
        float f11 = this.f179c;
        float f12 = this.f180d;
        double d11 = f11 / f12;
        float f13 = this.f181e * f12;
        b<?> bVar = this.f185i;
        int i15 = this.f177a;
        int i16 = this.f178b;
        int i17 = 1;
        if (d11 > 1.0000100135803223d || d11 < 0.9999899864196777d) {
            int i18 = this.f186j;
            int i19 = this.f184h;
            if (i18 >= i19) {
                int i20 = 0;
                while (true) {
                    int i21 = this.f191o;
                    if (i21 > 0) {
                        int iMin = Math.min(i19, i21);
                        m156a(i20, iMin);
                        this.f191o -= iMin;
                        i20 += iMin;
                        f10 = f13;
                        d10 = d11;
                    } else {
                        int i22 = i15 > 4000 ? i15 / 4000 : i17;
                        int i23 = this.f183g;
                        int i24 = this.f182f;
                        if (i16 == i17 && i22 == i17) {
                            iMo167j = bVar.mo162e(i20, i24, i23);
                            f10 = f13;
                        } else {
                            bVar.mo161d(i20, i22);
                            f10 = f13;
                            int iMo167j2 = bVar.mo167j(i24 / i22, i23 / i22);
                            if (i22 != i17) {
                                int i25 = iMo167j2 * i22;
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
                                    iMo167j = bVar.mo162e(i20, i24, i23);
                                } else {
                                    bVar.mo161d(i20, i17);
                                    iMo167j = bVar.mo167j(i24, i23);
                                }
                            } else {
                                iMo167j = iMo167j2;
                            }
                        }
                        int i29 = bVar.mo164g() ? this.f192p : iMo167j;
                        bVar.mo169l();
                        this.f192p = iMo167j;
                        if (d11 > 1.0d) {
                            if (d11 >= 2.0d) {
                                d10 = d11;
                                double d12 = (((double) i29) / (d11 - 1.0d)) + this.f193q;
                                int iRound = (int) Math.round(d12);
                                this.f193q = d12 - ((double) iRound);
                                i11 = iRound;
                            } else {
                                d10 = d11;
                                double d13 = (((2.0d - d10) * ((double) i29)) / (d10 - 1.0d)) + this.f193q;
                                int iRound2 = (int) Math.round(d13);
                                this.f191o = iRound2;
                                this.f193q = d13 - ((double) iRound2);
                                i11 = i29;
                            }
                            bVar.mo163f(i11);
                            bVar.mo165h(i11, this.f178b, this.f187k, i20, i20 + i29);
                            this.f187k += i11;
                            i20 = i29 + i11 + i20;
                        } else {
                            d10 = d11;
                            i19 = i19;
                            if (d10 < 0.5d) {
                                double d14 = ((((double) i29) * d10) / (1.0d - d10)) + this.f193q;
                                int iRound3 = (int) Math.round(d14);
                                this.f193q = d14 - ((double) iRound3);
                                i10 = iRound3;
                            } else {
                                double d15 = ((((d10 * 2.0d) - 1.0d) * ((double) i29)) / (1.0d - d10)) + this.f193q;
                                int iRound4 = (int) Math.round(d15);
                                this.f191o = iRound4;
                                this.f193q = d15 - ((double) iRound4);
                                i10 = i29;
                            }
                            int i30 = i29 + i10;
                            bVar.mo163f(i30);
                            System.arraycopy(bVar.mo170m(), i20 * i16, bVar.mo171n(), this.f187k * i16, i29 * i16);
                            int i31 = i20;
                            bVar.mo165h(i10, this.f178b, this.f187k + i29, i29 + i20, i31);
                            this.f187k += i30;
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
                int i32 = this.f186j - i20;
                System.arraycopy(bVar.mo170m(), i20 * i16, bVar.mo170m(), 0, i32 * i16);
                this.f186j = i32;
            }
            if (f10 != 1.0f || this.f187k == i14) {
            }
            long j12 = (long) (i15 / f10);
            long j13 = i15;
            while (j12 != 0 && j13 != 0 && j12 % 2 == 0 && j13 % 2 == 0) {
                j12 /= 2;
                j13 /= 2;
            }
            int i33 = this.f187k - i14;
            bVar.mo173p(i33);
            System.arraycopy(bVar.mo171n(), i14 * i16, bVar.mo172o(), this.f188l * i16, i33 * i16);
            this.f187k = i14;
            this.f188l += i33;
            int i34 = 0;
            while (true) {
                i12 = this.f188l - 1;
                if (i34 >= i12) {
                    break;
                }
                while (true) {
                    i13 = this.f189m + 1;
                    j10 = i13;
                    long j14 = j10 * j12;
                    j11 = this.f190n;
                    if (j14 <= j11 * j13) {
                        break;
                    }
                    int i35 = i17;
                    bVar.mo163f(i35);
                    bVar.mo168k(i34, j13, j12);
                    this.f190n += i35;
                    this.f187k += i35;
                }
                int i36 = i17;
                this.f189m = i13;
                if (j10 == j13) {
                    this.f189m = 0;
                    C1255m.m2211y(j11 == j12 ? i36 : 0);
                    this.f190n = 0;
                }
                i34++;
                i17 = i36;
            }
            if (i12 == 0) {
                return;
            }
            System.arraycopy(bVar.mo172o(), i12 * i16, bVar.mo172o(), 0, (this.f188l - i12) * i16);
            this.f188l -= i12;
            return;
        }
        m156a(0, this.f186j);
        this.f186j = 0;
        f10 = f13;
        i17 = 1;
        if (f10 != 1.0f) {
        }
    }
}
