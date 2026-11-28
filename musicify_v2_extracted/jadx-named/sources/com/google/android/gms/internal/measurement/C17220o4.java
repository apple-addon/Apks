package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;
import p195J3.C2503i;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17220o4 {

    /* JADX INFO: renamed from: f */
    public static final C17220o4 f55276f = new C17220o4(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f55277a;

    /* JADX INFO: renamed from: b */
    public int[] f55278b;

    /* JADX INFO: renamed from: c */
    public Object[] f55279c;

    /* JADX INFO: renamed from: d */
    public int f55280d;

    /* JADX INFO: renamed from: e */
    public boolean f55281e;

    public C17220o4() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final int m21625a() {
        int iM21425m1;
        int iM21423k1;
        int i10 = this.f55280d;
        if (i10 != -1) {
            return i10;
        }
        int iM3994a = 0;
        for (int i11 = 0; i11 < this.f55277a; i11++) {
            int i12 = this.f55278b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 == 1) {
                    ((Long) this.f55279c[i11]).getClass();
                    iM3994a = C2503i.m3994a(i13 << 3, 8, iM3994a);
                } else if (i14 == 2) {
                    iM3994a = AbstractC17147e3.m21422j1(i13, (AbstractC17093X2) this.f55279c[i11]) + iM3994a;
                } else if (i14 == 3) {
                    iM21425m1 = AbstractC17147e3.m21424l1(i13) << 1;
                    iM21423k1 = ((C17220o4) this.f55279c[i11]).m21625a();
                } else {
                    if (i14 != 5) {
                        int i15 = C16941B3.f54832a;
                        throw new IllegalStateException(new C16962E3("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f55279c[i11]).getClass();
                    iM3994a = C2503i.m3994a(i13 << 3, 4, iM3994a);
                }
            } else {
                long jLongValue = ((Long) this.f55279c[i11]).longValue();
                iM21425m1 = AbstractC17147e3.m21425m1(i13 << 3);
                iM21423k1 = AbstractC17147e3.m21423k1(jLongValue);
            }
            iM3994a = iM21423k1 + iM21425m1 + iM3994a;
        }
        this.f55280d = iM3994a;
        return iM3994a;
    }

    /* JADX INFO: renamed from: b */
    public final void m21626b(int i10) {
        int[] iArr = this.f55278b;
        if (i10 > iArr.length) {
            int i11 = this.f55277a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f55278b = Arrays.copyOf(iArr, i10);
            this.f55279c = Arrays.copyOf(this.f55279c, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m21627c(int i10, Object obj) {
        if (!this.f55281e) {
            throw new UnsupportedOperationException();
        }
        m21626b(this.f55277a + 1);
        int[] iArr = this.f55278b;
        int i11 = this.f55277a;
        iArr[i11] = i10;
        this.f55279c[i11] = obj;
        this.f55277a = i11 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m21628d(InterfaceC16956D4 interfaceC16956D4) throws IOException {
        if (this.f55277a == 0) {
            return;
        }
        interfaceC16956D4.getClass();
        for (int i10 = 0; i10 < this.f55277a; i10++) {
            int i11 = this.f55278b[i10];
            Object obj = this.f55279c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                ((C17163g3) interfaceC16956D4).f55198a.m21429C1(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                ((C17163g3) interfaceC16956D4).f55198a.m21438u1(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                ((C17163g3) interfaceC16956D4).f55198a.m21439v1(i12, (AbstractC17093X2) obj);
            } else if (i13 == 3) {
                AbstractC17147e3.a aVar = ((C17163g3) interfaceC16956D4).f55198a;
                aVar.m21432F1(i12, 3);
                ((C17220o4) obj).m21628d(interfaceC16956D4);
                aVar.m21432F1(i12, 4);
            } else {
                if (i13 != 5) {
                    int i14 = C16941B3.f54832a;
                    throw new RuntimeException(new C16962E3("Protocol message tag had invalid wire type."));
                }
                ((C17163g3) interfaceC16956D4).f55198a.m21437t1(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C17220o4)) {
            return false;
        }
        C17220o4 c17220o4 = (C17220o4) obj;
        int i10 = this.f55277a;
        if (i10 == c17220o4.f55277a) {
            int[] iArr = this.f55278b;
            int[] iArr2 = c17220o4.f55278b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f55279c;
            Object[] objArr2 = c17220o4.f55279c;
            int i12 = this.f55277a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f55277a;
        int i11 = (i10 + 527) * 31;
        int[] iArr = this.f55278b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f55279c;
        int i15 = this.f55277a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public C17220o4(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f55280d = -1;
        this.f55277a = i10;
        this.f55278b = iArr;
        this.f55279c = objArr;
        this.f55281e = z10;
    }
}
