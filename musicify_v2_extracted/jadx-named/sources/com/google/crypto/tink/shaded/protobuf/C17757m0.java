package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17757m0 {

    /* JADX INFO: renamed from: f */
    public static final C17757m0 f56967f = new C17757m0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f56968a;

    /* JADX INFO: renamed from: b */
    public int[] f56969b;

    /* JADX INFO: renamed from: c */
    public Object[] f56970c;

    /* JADX INFO: renamed from: d */
    public int f56971d;

    /* JADX INFO: renamed from: e */
    public boolean f56972e;

    public C17757m0() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final int m22924a() {
        int iM22865q1;
        int iM22868u1;
        int iM22860k1;
        int i10 = this.f56971d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f56968a; i12++) {
            int i13 = this.f56969b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f56970c[i12]).getClass();
                    iM22860k1 = AbstractC17752k.m22860k1(i14);
                } else if (i15 == 2) {
                    iM22860k1 = AbstractC17752k.m22857h1(i14, (AbstractC17746h) this.f56970c[i12]);
                } else if (i15 == 3) {
                    iM22865q1 = AbstractC17752k.m22865q1(i14) * 2;
                    iM22868u1 = ((C17757m0) this.f56970c[i12]).m22924a();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(C17777z.m23017b());
                    }
                    ((Integer) this.f56970c[i12]).getClass();
                    iM22860k1 = AbstractC17752k.m22859j1(i14);
                }
                i11 = iM22860k1 + i11;
            } else {
                long jLongValue = ((Long) this.f56970c[i12]).longValue();
                iM22865q1 = AbstractC17752k.m22865q1(i14);
                iM22868u1 = AbstractC17752k.m22868u1(jLongValue);
            }
            i11 = iM22868u1 + iM22865q1 + i11;
        }
        this.f56971d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public final void m22925b(int i10, Object obj) {
        if (!this.f56972e) {
            throw new UnsupportedOperationException();
        }
        int i11 = this.f56968a;
        int[] iArr = this.f56969b;
        if (i11 == iArr.length) {
            int i12 = i11 + (i11 < 4 ? 8 : i11 >> 1);
            this.f56969b = Arrays.copyOf(iArr, i12);
            this.f56970c = Arrays.copyOf(this.f56970c, i12);
        }
        int[] iArr2 = this.f56969b;
        int i13 = this.f56968a;
        iArr2[i13] = i10;
        this.f56970c[i13] = obj;
        this.f56968a = i13 + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m22926c(InterfaceC17771t0 interfaceC17771t0) throws IOException {
        if (this.f56968a == 0) {
            return;
        }
        C17754l c17754l = (C17754l) interfaceC17771t0;
        c17754l.getClass();
        for (int i10 = 0; i10 < this.f56968a; i10++) {
            int i11 = this.f56969b[i10];
            Object obj = this.f56970c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c17754l.m22895j(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c17754l.m22891f(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c17754l.m22887b(i12, (AbstractC17746h) obj);
            } else if (i13 == 3) {
                c17754l.getClass();
                AbstractC17752k.a aVar = c17754l.f56964a;
                aVar.m22876H1(i12, 3);
                ((C17757m0) obj).m22926c(interfaceC17771t0);
                aVar.m22876H1(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(C17777z.m23017b());
                }
                c17754l.m22890e(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C17757m0)) {
            return false;
        }
        C17757m0 c17757m0 = (C17757m0) obj;
        int i10 = this.f56968a;
        if (i10 == c17757m0.f56968a) {
            int[] iArr = this.f56969b;
            int[] iArr2 = c17757m0.f56969b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f56970c;
            Object[] objArr2 = c17757m0.f56970c;
            int i12 = this.f56968a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f56968a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f56969b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f56970c;
        int i15 = this.f56968a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public C17757m0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f56971d = -1;
        this.f56968a = i10;
        this.f56969b = iArr;
        this.f56970c = objArr;
        this.f56972e = z10;
    }
}
