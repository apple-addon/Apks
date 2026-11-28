package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n0 f31348f = new n0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f31350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f31351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31353e;

    public n0() {
        this(0, new int[8], new Object[8], true);
    }

    public final void a(int i10) {
        int[] iArr = this.f31350b;
        if (i10 > iArr.length) {
            int i11 = this.f31349a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f31350b = Arrays.copyOf(iArr, i10);
            this.f31351c = Arrays.copyOf(this.f31351c, i10);
        }
    }

    public final int b() {
        int iH;
        int iJ;
        int iH2;
        int i10 = this.f31352d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f31349a; i12++) {
            int i13 = this.f31350b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f31351c[i12]).getClass();
                    iH2 = AbstractC2889l.h(i14) + 8;
                } else if (i15 == 2) {
                    iH2 = AbstractC2889l.b(i14, (AbstractC2886i) this.f31351c[i12]);
                } else if (i15 == 3) {
                    iH = AbstractC2889l.h(i14) * 2;
                    iJ = ((n0) this.f31351c[i12]).b();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(A.c());
                    }
                    ((Integer) this.f31351c[i12]).getClass();
                    iH2 = AbstractC2889l.h(i14) + 4;
                }
                i11 = iH2 + i11;
            } else {
                long jLongValue = ((Long) this.f31351c[i12]).longValue();
                iH = AbstractC2889l.h(i14);
                iJ = AbstractC2889l.j(jLongValue);
            }
            i11 = iJ + iH + i11;
        }
        this.f31352d = i11;
        return i11;
    }

    public final void c(int i10, Object obj) {
        if (!this.f31353e) {
            throw new UnsupportedOperationException();
        }
        a(this.f31349a + 1);
        int[] iArr = this.f31350b;
        int i11 = this.f31349a;
        iArr[i11] = i10;
        this.f31351c[i11] = obj;
        this.f31349a = i11 + 1;
    }

    public final void d(t0 t0Var) throws IOException {
        if (this.f31349a == 0) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        for (int i10 = 0; i10 < this.f31349a; i10++) {
            int i11 = this.f31350b[i10];
            Object obj = this.f31351c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c2890m.f31345a.B(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c2890m.f31345a.q(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c2890m.a(i12, (AbstractC2886i) obj);
            } else if (i13 == 3) {
                c2890m.getClass();
                AbstractC2889l abstractC2889l = c2890m.f31345a;
                abstractC2889l.y(i12, 3);
                ((n0) obj).d(t0Var);
                abstractC2889l.y(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(A.c());
                }
                c2890m.f31345a.o(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        int i10 = this.f31349a;
        if (i10 == n0Var.f31349a) {
            int[] iArr = this.f31350b;
            int[] iArr2 = n0Var.f31350b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f31351c;
            Object[] objArr2 = n0Var.f31351c;
            int i12 = this.f31349a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f31349a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f31350b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f31351c;
        int i15 = this.f31349a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public n0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f31352d = -1;
        this.f31349a = i10;
        this.f31350b = iArr;
        this.f31351c = objArr;
        this.f31353e = z10;
    }
}
