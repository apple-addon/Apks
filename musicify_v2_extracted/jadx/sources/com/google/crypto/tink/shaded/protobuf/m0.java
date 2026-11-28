package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m0 f55493f = new m0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f55495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f55496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f55498e;

    public m0() {
        this(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iQ1;
        int iU1;
        int iK1;
        int i10 = this.f55497d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f55494a; i12++) {
            int i13 = this.f55495b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f55496c[i12]).getClass();
                    iK1 = AbstractC4860k.k1(i14);
                } else if (i15 == 2) {
                    iK1 = AbstractC4860k.h1(i14, (AbstractC4857h) this.f55496c[i12]);
                } else if (i15 == 3) {
                    iQ1 = AbstractC4860k.q1(i14) * 2;
                    iU1 = ((m0) this.f55496c[i12]).a();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(C4874z.b());
                    }
                    ((Integer) this.f55496c[i12]).getClass();
                    iK1 = AbstractC4860k.j1(i14);
                }
                i11 = iK1 + i11;
            } else {
                long jLongValue = ((Long) this.f55496c[i12]).longValue();
                iQ1 = AbstractC4860k.q1(i14);
                iU1 = AbstractC4860k.u1(jLongValue);
            }
            i11 = iU1 + iQ1 + i11;
        }
        this.f55497d = i11;
        return i11;
    }

    public final void b(int i10, Object obj) {
        if (!this.f55498e) {
            throw new UnsupportedOperationException();
        }
        int i11 = this.f55494a;
        int[] iArr = this.f55495b;
        if (i11 == iArr.length) {
            int i12 = i11 + (i11 < 4 ? 8 : i11 >> 1);
            this.f55495b = Arrays.copyOf(iArr, i12);
            this.f55496c = Arrays.copyOf(this.f55496c, i12);
        }
        int[] iArr2 = this.f55495b;
        int i13 = this.f55494a;
        iArr2[i13] = i10;
        this.f55496c[i13] = obj;
        this.f55494a = i13 + 1;
    }

    public final void c(t0 t0Var) throws IOException {
        if (this.f55494a == 0) {
            return;
        }
        C4861l c4861l = (C4861l) t0Var;
        c4861l.getClass();
        for (int i10 = 0; i10 < this.f55494a; i10++) {
            int i11 = this.f55495b[i10];
            Object obj = this.f55496c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c4861l.j(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c4861l.f(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c4861l.b(i12, (AbstractC4857h) obj);
            } else if (i13 == 3) {
                c4861l.getClass();
                AbstractC4860k.a aVar = c4861l.f55490a;
                aVar.H1(i12, 3);
                ((m0) obj).c(t0Var);
                aVar.H1(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(C4874z.b());
                }
                c4861l.e(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        int i10 = this.f55494a;
        if (i10 == m0Var.f55494a) {
            int[] iArr = this.f55495b;
            int[] iArr2 = m0Var.f55495b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f55496c;
            Object[] objArr2 = m0Var.f55496c;
            int i12 = this.f55494a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f55494a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f55495b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f55496c;
        int i15 = this.f55494a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public m0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f55497d = -1;
        this.f55494a = i10;
        this.f55495b = iArr;
        this.f55496c = objArr;
        this.f55498e = z10;
    }
}
