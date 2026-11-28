package com.google.android.gms.internal.play_billing;

import J3.C1358q;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class U0 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T0 f54039b = new T0(C4825v1.f54174a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54040a = 0;

    static {
        int i10 = M0.f53976a;
    }

    public static int s(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(C1358q.d(i10, "Beginning index: ", " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, i11, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(J3.r.d(i11, i12, "End index: ", " >= "));
    }

    public static T0 u(byte[] bArr, int i10, int i11) {
        try {
            s(i10, i10 + i11, bArr.length);
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return new T0(bArr2);
        } catch (B1 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    public static /* bridge */ /* synthetic */ boolean y(int i10, byte[] bArr, int i11, byte[] bArr2, int i12) {
        int i13 = i10 + i12;
        s(i10, i13, bArr.length);
        s(i11, i12 + i11, bArr2.length);
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public abstract byte d(int i10);

    public abstract int e(int i10, int i11);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof U0)) {
            return false;
        }
        U0 u9 = (U0) obj;
        int iF = f();
        if (iF != u9.f()) {
            return false;
        }
        if (iF == 0) {
            return true;
        }
        int i10 = this.f54040a;
        int i11 = u9.f54040a;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return r(u9);
        }
        return false;
    }

    public abstract int f();

    public abstract S0 g(int i10, int i11);

    public final int hashCode() {
        int iE = this.f54040a;
        if (iE == 0) {
            int iF = f();
            iE = e(iF, iF);
            if (iE == 0) {
                iE = 1;
            }
            this.f54040a = iE;
        }
        return iE;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new Q0(this);
    }

    public abstract void n(int i10, byte[] bArr);

    public abstract void q(W0 w10) throws IOException;

    public abstract boolean r(U0 u9);

    public final String toString() {
        byte[] bArr;
        String strConcat;
        byte[] bArr2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iF = f();
        if (f() <= 50) {
            int iF2 = f();
            if (iF2 == 0) {
                bArr2 = C4825v1.f54174a;
            } else {
                byte[] bArr3 = new byte[iF2];
                n(iF2, bArr3);
                bArr2 = bArr3;
            }
            strConcat = Gj.p.j(bArr2);
        } else {
            S0 s0G = g(0, 47);
            int iF3 = s0G.f();
            if (iF3 == 0) {
                bArr = C4825v1.f54174a;
            } else {
                byte[] bArr4 = new byte[iF3];
                s0G.n(iF3, bArr4);
                bArr = bArr4;
            }
            strConcat = Gj.p.j(bArr).concat("...");
        }
        return J3.B.a(J3.G.c("<ByteString@", iF, hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
