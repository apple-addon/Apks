package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9105n0 {

    /* JADX INFO: renamed from: f */
    public static final C9105n0 f31813f = new C9105n0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f31814a;

    /* JADX INFO: renamed from: b */
    public int[] f31815b;

    /* JADX INFO: renamed from: c */
    public Object[] f31816c;

    /* JADX INFO: renamed from: d */
    public int f31817d;

    /* JADX INFO: renamed from: e */
    public boolean f31818e;

    public C9105n0() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final void m12675a(int i10) {
        int[] iArr = this.f31815b;
        if (i10 > iArr.length) {
            int i11 = this.f31814a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f31815b = Arrays.copyOf(iArr, i10);
            this.f31816c = Arrays.copyOf(this.f31816c, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m12676b() {
        int iM12621h;
        int iM12623j;
        int iM12621h2;
        int i10 = this.f31817d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f31814a; i12++) {
            int i13 = this.f31815b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f31816c[i12]).getClass();
                    iM12621h2 = AbstractC9100l.m12621h(i14) + 8;
                } else if (i15 == 2) {
                    iM12621h2 = AbstractC9100l.m12615b(i14, (AbstractC9094i) this.f31816c[i12]);
                } else if (i15 == 3) {
                    iM12621h = AbstractC9100l.m12621h(i14) * 2;
                    iM12623j = ((C9105n0) this.f31816c[i12]).m12676b();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(C9053A.m12377c());
                    }
                    ((Integer) this.f31816c[i12]).getClass();
                    iM12621h2 = AbstractC9100l.m12621h(i14) + 4;
                }
                i11 = iM12621h2 + i11;
            } else {
                long jLongValue = ((Long) this.f31816c[i12]).longValue();
                iM12621h = AbstractC9100l.m12621h(i14);
                iM12623j = AbstractC9100l.m12623j(jLongValue);
            }
            i11 = iM12623j + iM12621h + i11;
        }
        this.f31817d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public final void m12677c(int i10, Object obj) {
        if (!this.f31818e) {
            throw new UnsupportedOperationException();
        }
        m12675a(this.f31814a + 1);
        int[] iArr = this.f31815b;
        int i11 = this.f31814a;
        iArr[i11] = i10;
        this.f31816c[i11] = obj;
        this.f31814a = i11 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m12678d(InterfaceC9117t0 interfaceC9117t0) throws IOException {
        if (this.f31814a == 0) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        for (int i10 = 0; i10 < this.f31814a; i10++) {
            int i11 = this.f31815b[i10];
            Object obj = this.f31816c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c9102m.f31810a.mo12625B(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c9102m.f31810a.mo12633q(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c9102m.m12652a(i12, (AbstractC9094i) obj);
            } else if (i13 == 3) {
                c9102m.getClass();
                AbstractC9100l abstractC9100l = c9102m.f31810a;
                abstractC9100l.mo12641y(i12, 3);
                ((C9105n0) obj).m12678d(interfaceC9117t0);
                abstractC9100l.mo12641y(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(C9053A.m12377c());
                }
                c9102m.f31810a.mo12631o(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C9105n0)) {
            return false;
        }
        C9105n0 c9105n0 = (C9105n0) obj;
        int i10 = this.f31814a;
        if (i10 == c9105n0.f31814a) {
            int[] iArr = this.f31815b;
            int[] iArr2 = c9105n0.f31815b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f31816c;
            Object[] objArr2 = c9105n0.f31816c;
            int i12 = this.f31814a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f31814a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f31815b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f31816c;
        int i15 = this.f31814a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public C9105n0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f31817d = -1;
        this.f31814a = i10;
        this.f31815b = iArr;
        this.f31816c = objArr;
        this.f31818e = z10;
    }
}
