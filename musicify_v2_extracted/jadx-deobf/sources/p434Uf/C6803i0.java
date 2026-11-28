package p434Uf;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.util.Arrays;
import la.C20236f0;
import p035Bd.C0354c;
import p112F3.C1255m;
import p195J3.C2519q;

/* JADX INFO: renamed from: Uf.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6803i0<K> {

    /* JADX INFO: renamed from: a */
    public transient Object[] f23085a;

    /* JADX INFO: renamed from: b */
    public transient int[] f23086b;

    /* JADX INFO: renamed from: c */
    public transient int f23087c;

    /* JADX INFO: renamed from: d */
    public transient int f23088d;

    /* JADX INFO: renamed from: e */
    public transient int[] f23089e;

    /* JADX INFO: renamed from: f */
    public transient long[] f23090f;

    /* JADX INFO: renamed from: g */
    public transient float f23091g;

    /* JADX INFO: renamed from: h */
    public transient int f23092h;

    /* JADX INFO: renamed from: Uf.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C6799g0.a<K> {

        /* JADX INFO: renamed from: a */
        public final K f23093a;

        /* JADX INFO: renamed from: b */
        public int f23094b;

        public a(int i10) {
            this.f23093a = (K) C6803i0.this.f23085a[i10];
            this.f23094b = i10;
        }

        @Override // p434Uf.InterfaceC6797f0.a
        /* JADX INFO: renamed from: a */
        public final K mo9183a() {
            return this.f23093a;
        }

        @Override // p434Uf.InterfaceC6797f0.a
        public final int getCount() {
            int i10 = this.f23094b;
            C6803i0 c6803i0 = C6803i0.this;
            K k10 = this.f23093a;
            if (i10 == -1 || i10 >= c6803i0.f23087c || !C20236f0.m26736r(k10, c6803i0.f23085a[i10])) {
                this.f23094b = c6803i0.m9192d(k10);
            }
            int i11 = this.f23094b;
            if (i11 == -1) {
                return 0;
            }
            return c6803i0.f23086b[i11];
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m9189a(int i10) {
        if (i10 > this.f23090f.length) {
            m9196h(i10);
        }
        if (i10 >= this.f23092h) {
            m9197i(Math.max(2, Integer.highestOneBit(i10 - 1) << 1));
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m9190b(Object obj) {
        int iM9192d = m9192d(obj);
        if (iM9192d == -1) {
            return 0;
        }
        return this.f23086b[iM9192d];
    }

    /* JADX INFO: renamed from: c */
    public final int m9191c(int i10) {
        C1255m.m2205s(i10, this.f23087c);
        return this.f23086b[i10];
    }

    /* JADX INFO: renamed from: d */
    public final int m9192d(Object obj) {
        int iM571o = C0354c.m571o(obj);
        int[] iArr = this.f23089e;
        int i10 = iArr[(iArr.length - 1) & iM571o];
        while (i10 != -1) {
            long j10 = this.f23090f[i10];
            if (((int) (j10 >>> 32)) == iM571o && C20236f0.m26736r(obj, this.f23085a[i10])) {
                return i10;
            }
            i10 = (int) j10;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m9193e(int i10) {
        C1255m.m2199m("Initial capacity must be non-negative", i10 >= 0);
        int iMax = Math.max(i10, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (((double) 1.0f) * ((double) iHighestOneBit))) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
            iHighestOneBit = C16311C.BUFFER_FLAG_ENCRYPTED;
        }
        int[] iArr = new int[iHighestOneBit];
        Arrays.fill(iArr, -1);
        this.f23089e = iArr;
        this.f23091g = 1.0f;
        this.f23085a = new Object[i10];
        this.f23086b = new int[i10];
        long[] jArr = new long[i10];
        Arrays.fill(jArr, -1L);
        this.f23090f = jArr;
        this.f23092h = Math.max(1, (int) (iHighestOneBit * 1.0f));
    }

    /* JADX INFO: renamed from: f */
    public final void m9194f(int i10, Object obj) {
        long j10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(C2519q.m4020b(43, i10, "count must be positive but was: "));
        }
        long[] jArr = this.f23090f;
        Object[] objArr = this.f23085a;
        int[] iArr = this.f23086b;
        int iM571o = C0354c.m571o(obj);
        int[] iArr2 = this.f23089e;
        int length = (iArr2.length - 1) & iM571o;
        int i11 = this.f23087c;
        int i12 = iArr2[length];
        if (i12 == -1) {
            iArr2[length] = i11;
            j10 = 4294967295L;
        } else {
            while (true) {
                long j11 = jArr[i12];
                j10 = 4294967295L;
                if (((int) (j11 >>> 32)) == iM571o && C20236f0.m26736r(obj, objArr[i12])) {
                    int i13 = iArr[i12];
                    iArr[i12] = i10;
                    return;
                } else {
                    int i14 = (int) j11;
                    if (i14 == -1) {
                        jArr[i12] = ((-4294967296L) & j11) | (((long) i11) & 4294967295L);
                        break;
                    }
                    i12 = i14;
                }
            }
        }
        int i15 = Log.LOG_LEVEL_OFF;
        if (i11 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i16 = i11 + 1;
        int length2 = this.f23090f.length;
        if (i16 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            if (iMax >= 0) {
                i15 = iMax;
            }
            if (i15 != length2) {
                m9196h(i15);
            }
        }
        this.f23090f[i11] = (((long) iM571o) << 32) | j10;
        this.f23085a[i11] = obj;
        this.f23086b[i11] = i10;
        this.f23087c = i16;
        if (i11 >= this.f23092h) {
            m9197i(this.f23089e.length * 2);
        }
        this.f23088d++;
    }

    /* JADX INFO: renamed from: g */
    public final int m9195g(int i10) {
        long[] jArr;
        long j10;
        Object obj = this.f23085a[i10];
        char c10 = ' ';
        int i11 = (int) (this.f23090f[i10] >>> 32);
        int[] iArr = this.f23089e;
        int length = (iArr.length - 1) & i11;
        int i12 = iArr[length];
        if (i12 != -1) {
            int i13 = -1;
            while (true) {
                if (((int) (this.f23090f[i12] >>> c10)) == i11 && C20236f0.m26736r(obj, this.f23085a[i12])) {
                    int[] iArr2 = this.f23086b;
                    int i14 = iArr2[i12];
                    if (i13 == -1) {
                        this.f23089e[length] = (int) this.f23090f[i12];
                    } else {
                        long[] jArr2 = this.f23090f;
                        jArr2[i13] = (((long) ((int) jArr2[i12])) & 4294967295L) | (jArr2[i13] & (-4294967296L));
                    }
                    int i15 = this.f23087c - 1;
                    if (i12 < i15) {
                        Object[] objArr = this.f23085a;
                        objArr[i12] = objArr[i15];
                        iArr2[i12] = iArr2[i15];
                        objArr[i15] = null;
                        iArr2[i15] = 0;
                        long[] jArr3 = this.f23090f;
                        long j11 = jArr3[i15];
                        jArr3[i12] = j11;
                        jArr3[i15] = -1;
                        int i16 = (int) (j11 >>> c10);
                        int[] iArr3 = this.f23089e;
                        int length2 = i16 & (iArr3.length - 1);
                        int i17 = iArr3[length2];
                        if (i17 == i15) {
                            iArr3[length2] = i12;
                        } else {
                            while (true) {
                                jArr = this.f23090f;
                                j10 = jArr[i17];
                                int i18 = (int) j10;
                                if (i18 == i15) {
                                    break;
                                }
                                i17 = i18;
                            }
                            jArr[i17] = (j10 & (-4294967296L)) | (((long) i12) & 4294967295L);
                        }
                    } else {
                        this.f23085a[i12] = null;
                        iArr2[i12] = 0;
                        this.f23090f[i12] = -1;
                    }
                    this.f23087c--;
                    this.f23088d++;
                    return i14;
                }
                char c11 = c10;
                int i19 = (int) this.f23090f[i12];
                if (i19 != -1) {
                    i13 = i12;
                    i12 = i19;
                    c10 = c11;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m9196h(int i10) {
        this.f23085a = Arrays.copyOf(this.f23085a, i10);
        this.f23086b = Arrays.copyOf(this.f23086b, i10);
        long[] jArr = this.f23090f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
        if (i10 > length) {
            Arrays.fill(jArrCopyOf, length, i10, -1L);
        }
        this.f23090f = jArrCopyOf;
    }

    /* JADX INFO: renamed from: i */
    public final void m9197i(int i10) {
        if (this.f23089e.length >= 1073741824) {
            this.f23092h = Log.LOG_LEVEL_OFF;
            return;
        }
        int i11 = ((int) (i10 * this.f23091g)) + 1;
        int[] iArr = new int[i10];
        Arrays.fill(iArr, -1);
        long[] jArr = this.f23090f;
        int i12 = i10 - 1;
        for (int i13 = 0; i13 < this.f23087c; i13++) {
            int i14 = (int) (jArr[i13] >>> 32);
            int i15 = i14 & i12;
            int i16 = iArr[i15];
            iArr[i15] = i13;
            jArr[i13] = (((long) i14) << 32) | (((long) i16) & 4294967295L);
        }
        this.f23092h = i11;
        this.f23089e = iArr;
    }
}
