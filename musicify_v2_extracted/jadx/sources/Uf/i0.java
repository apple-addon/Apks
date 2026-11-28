package Uf;

import J3.C1358q;
import com.google.android.exoplayer2.util.Log;
import java.util.Arrays;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object[] f22793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f22794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f22795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient int f22796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f22797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient long[] f22798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient float f22799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f22800h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends g0.a<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f22801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22802b;

        public a(int i10) {
            this.f22801a = (K) i0.this.f22793a[i10];
            this.f22802b = i10;
        }

        @Override // Uf.f0.a
        public final K a() {
            return this.f22801a;
        }

        @Override // Uf.f0.a
        public final int getCount() {
            int i10 = this.f22802b;
            i0 i0Var = i0.this;
            K k10 = this.f22801a;
            if (i10 == -1 || i10 >= i0Var.f22795c || !C5335f0.r(k10, i0Var.f22793a[i10])) {
                this.f22802b = i0Var.d(k10);
            }
            int i11 = this.f22802b;
            if (i11 == -1) {
                return 0;
            }
            return i0Var.f22794b[i11];
        }
    }

    public final void a(int i10) {
        if (i10 > this.f22798f.length) {
            h(i10);
        }
        if (i10 >= this.f22800h) {
            i(Math.max(2, Integer.highestOneBit(i10 - 1) << 1));
        }
    }

    public final int b(Object obj) {
        int iD = d(obj);
        if (iD == -1) {
            return 0;
        }
        return this.f22794b[iD];
    }

    public final int c(int i10) {
        F3.m.s(i10, this.f22795c);
        return this.f22794b[i10];
    }

    public final int d(Object obj) {
        int iO = Bd.c.o(obj);
        int[] iArr = this.f22797e;
        int i10 = iArr[(iArr.length - 1) & iO];
        while (i10 != -1) {
            long j10 = this.f22798f[i10];
            if (((int) (j10 >>> 32)) == iO && C5335f0.r(obj, this.f22793a[i10])) {
                return i10;
            }
            i10 = (int) j10;
        }
        return -1;
    }

    public final void e(int i10) {
        F3.m.m("Initial capacity must be non-negative", i10 >= 0);
        int iMax = Math.max(i10, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (((double) 1.0f) * ((double) iHighestOneBit))) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
            iHighestOneBit = com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED;
        }
        int[] iArr = new int[iHighestOneBit];
        Arrays.fill(iArr, -1);
        this.f22797e = iArr;
        this.f22799g = 1.0f;
        this.f22793a = new Object[i10];
        this.f22794b = new int[i10];
        long[] jArr = new long[i10];
        Arrays.fill(jArr, -1L);
        this.f22798f = jArr;
        this.f22800h = Math.max(1, (int) (iHighestOneBit * 1.0f));
    }

    public final void f(int i10, Object obj) {
        long j10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(C1358q.b(43, i10, "count must be positive but was: "));
        }
        long[] jArr = this.f22798f;
        Object[] objArr = this.f22793a;
        int[] iArr = this.f22794b;
        int iO = Bd.c.o(obj);
        int[] iArr2 = this.f22797e;
        int length = (iArr2.length - 1) & iO;
        int i11 = this.f22795c;
        int i12 = iArr2[length];
        if (i12 == -1) {
            iArr2[length] = i11;
            j10 = 4294967295L;
        } else {
            while (true) {
                long j11 = jArr[i12];
                j10 = 4294967295L;
                if (((int) (j11 >>> 32)) == iO && C5335f0.r(obj, objArr[i12])) {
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
        int length2 = this.f22798f.length;
        if (i16 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            if (iMax >= 0) {
                i15 = iMax;
            }
            if (i15 != length2) {
                h(i15);
            }
        }
        this.f22798f[i11] = (((long) iO) << 32) | j10;
        this.f22793a[i11] = obj;
        this.f22794b[i11] = i10;
        this.f22795c = i16;
        if (i11 >= this.f22800h) {
            i(this.f22797e.length * 2);
        }
        this.f22796d++;
    }

    public final int g(int i10) {
        long[] jArr;
        long j10;
        Object obj = this.f22793a[i10];
        char c10 = ' ';
        int i11 = (int) (this.f22798f[i10] >>> 32);
        int[] iArr = this.f22797e;
        int length = (iArr.length - 1) & i11;
        int i12 = iArr[length];
        if (i12 != -1) {
            int i13 = -1;
            while (true) {
                if (((int) (this.f22798f[i12] >>> c10)) == i11 && C5335f0.r(obj, this.f22793a[i12])) {
                    int[] iArr2 = this.f22794b;
                    int i14 = iArr2[i12];
                    if (i13 == -1) {
                        this.f22797e[length] = (int) this.f22798f[i12];
                    } else {
                        long[] jArr2 = this.f22798f;
                        jArr2[i13] = (((long) ((int) jArr2[i12])) & 4294967295L) | (jArr2[i13] & (-4294967296L));
                    }
                    int i15 = this.f22795c - 1;
                    if (i12 < i15) {
                        Object[] objArr = this.f22793a;
                        objArr[i12] = objArr[i15];
                        iArr2[i12] = iArr2[i15];
                        objArr[i15] = null;
                        iArr2[i15] = 0;
                        long[] jArr3 = this.f22798f;
                        long j11 = jArr3[i15];
                        jArr3[i12] = j11;
                        jArr3[i15] = -1;
                        int i16 = (int) (j11 >>> c10);
                        int[] iArr3 = this.f22797e;
                        int length2 = i16 & (iArr3.length - 1);
                        int i17 = iArr3[length2];
                        if (i17 == i15) {
                            iArr3[length2] = i12;
                        } else {
                            while (true) {
                                jArr = this.f22798f;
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
                        this.f22793a[i12] = null;
                        iArr2[i12] = 0;
                        this.f22798f[i12] = -1;
                    }
                    this.f22795c--;
                    this.f22796d++;
                    return i14;
                }
                char c11 = c10;
                int i19 = (int) this.f22798f[i12];
                if (i19 != -1) {
                    i13 = i12;
                    i12 = i19;
                    c10 = c11;
                }
            }
        }
        return 0;
    }

    public final void h(int i10) {
        this.f22793a = Arrays.copyOf(this.f22793a, i10);
        this.f22794b = Arrays.copyOf(this.f22794b, i10);
        long[] jArr = this.f22798f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
        if (i10 > length) {
            Arrays.fill(jArrCopyOf, length, i10, -1L);
        }
        this.f22798f = jArrCopyOf;
    }

    public final void i(int i10) {
        if (this.f22797e.length >= 1073741824) {
            this.f22800h = Log.LOG_LEVEL_OFF;
            return;
        }
        int i11 = ((int) (i10 * this.f22799g)) + 1;
        int[] iArr = new int[i10];
        Arrays.fill(iArr, -1);
        long[] jArr = this.f22798f;
        int i12 = i10 - 1;
        for (int i13 = 0; i13 < this.f22795c; i13++) {
            int i14 = (int) (jArr[i13] >>> 32);
            int i15 = i14 & i12;
            int i16 = iArr[i15];
            iArr[i15] = i13;
            jArr[i13] = (((long) i14) << 32) | (((long) i16) & 4294967295L);
        }
        this.f22800h = i11;
        this.f22797e = iArr;
    }
}
