package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17956N0 {

    /* JADX INFO: renamed from: f */
    public static final C17956N0 f57269f = new C17956N0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f57270a;

    /* JADX INFO: renamed from: b */
    public int[] f57271b;

    /* JADX INFO: renamed from: c */
    public Object[] f57272c;

    /* JADX INFO: renamed from: d */
    public int f57273d;

    /* JADX INFO: renamed from: e */
    public boolean f57274e;

    public C17956N0() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final void m23329a(int i10) {
        int[] iArr = this.f57271b;
        if (i10 > iArr.length) {
            int i11 = this.f57270a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f57271b = Arrays.copyOf(iArr, i10);
            this.f57272c = Arrays.copyOf(this.f57272c, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m23330b() {
        int iM23577t;
        int i10 = this.f57273d;
        if (i10 != -1) {
            return i10;
        }
        int iM23330b = 0;
        for (int i11 = 0; i11 < this.f57270a; i11++) {
            int i12 = this.f57271b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                iM23577t = AbstractC17995k.m23577t(i13, ((Long) this.f57272c[i11]).longValue());
            } else if (i14 == 1) {
                ((Long) this.f57272c[i11]).getClass();
                iM23577t = AbstractC17995k.m23565h(i13);
            } else if (i14 != 2) {
                if (i14 == 3) {
                    iM23330b = ((C17956N0) this.f57272c[i11]).m23330b() + (AbstractC17995k.m23574q(i13) * 2) + iM23330b;
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(C17951L.m23286d());
                    }
                    ((Integer) this.f57272c[i11]).getClass();
                    iM23577t = AbstractC17995k.m23564g(i13);
                }
            } else {
                iM23577t = AbstractC17995k.m23560c(i13, (AbstractC17989h) this.f57272c[i11]);
            }
            iM23330b = iM23577t + iM23330b;
        }
        this.f57273d = iM23330b;
        return iM23330b;
    }

    /* JADX INFO: renamed from: c */
    public final void m23331c(int i10, Object obj) {
        if (!this.f57274e) {
            throw new UnsupportedOperationException();
        }
        m23329a(this.f57270a + 1);
        int[] iArr = this.f57271b;
        int i11 = this.f57270a;
        iArr[i11] = i10;
        this.f57272c[i11] = obj;
        this.f57270a = i11 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m23332d(InterfaceC17969U0 interfaceC17969U0) throws IOException {
        if (this.f57270a == 0) {
            return;
        }
        C17997l c17997l = (C17997l) interfaceC17969U0;
        c17997l.getClass();
        for (int i10 = 0; i10 < this.f57270a; i10++) {
            int i11 = this.f57271b[i10];
            Object obj = this.f57272c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c17997l.m23639l(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c17997l.m23634g(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c17997l.m23629b(i12, (AbstractC17989h) obj);
            } else if (i13 == 3) {
                c17997l.getClass();
                AbstractC17995k abstractC17995k = c17997l.f57388a;
                abstractC17995k.mo23595Q(i12, 3);
                ((C17956N0) obj).m23332d(interfaceC17969U0);
                abstractC17995k.mo23595Q(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(C17951L.m23286d());
                }
                c17997l.m23632e(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C17956N0)) {
            return false;
        }
        C17956N0 c17956n0 = (C17956N0) obj;
        int i10 = this.f57270a;
        if (i10 == c17956n0.f57270a) {
            int[] iArr = this.f57271b;
            int[] iArr2 = c17956n0.f57271b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f57272c;
            Object[] objArr2 = c17956n0.f57272c;
            int i12 = this.f57270a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f57270a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f57271b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f57272c;
        int i15 = this.f57270a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public C17956N0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f57273d = -1;
        this.f57270a = i10;
        this.f57271b = iArr;
        this.f57272c = objArr;
        this.f57274e = z10;
    }
}
