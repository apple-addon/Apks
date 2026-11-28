package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import p149Gj.C1725p;
import p195J3.C2446B;
import p195J3.C2456G;
import p195J3.C2519q;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17379U0 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final C17375T0 f55484b = new C17375T0(C17506v1.f55619a);

    /* JADX INFO: renamed from: a */
    public int f55485a = 0;

    static {
        int i10 = C17348M0.f55421a;
    }

    /* JADX INFO: renamed from: s */
    public static int m21932s(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(C2519q.m4021d(i10, "Beginning index: ", " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(C2521r.m4025d(i11, i12, "End index: ", " >= "));
    }

    /* JADX INFO: renamed from: u */
    public static C17375T0 m21933u(byte[] bArr, int i10, int i11) {
        try {
            m21932s(i10, i10 + i11, bArr.length);
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return new C17375T0(bArr2);
        } catch (C17305B1 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    /* JADX INFO: renamed from: y */
    public static /* bridge */ /* synthetic */ boolean m21934y(int i10, byte[] bArr, int i11, byte[] bArr2, int i12) {
        int i13 = i10 + i12;
        m21932s(i10, i13, bArr.length);
        m21932s(i11, i12 + i11, bArr2.length);
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public abstract byte mo21924d(int i10);

    /* JADX INFO: renamed from: e */
    public abstract int mo21925e(int i10, int i11);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC17379U0)) {
            return false;
        }
        AbstractC17379U0 abstractC17379U0 = (AbstractC17379U0) obj;
        int iMo21926f = mo21926f();
        if (iMo21926f != abstractC17379U0.mo21926f()) {
            return false;
        }
        if (iMo21926f == 0) {
            return true;
        }
        int i10 = this.f55485a;
        int i11 = abstractC17379U0.f55485a;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return mo21930r(abstractC17379U0);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo21926f();

    /* JADX INFO: renamed from: g */
    public abstract AbstractC17371S0 mo21927g(int i10, int i11);

    public final int hashCode() {
        int iMo21925e = this.f55485a;
        if (iMo21925e == 0) {
            int iMo21926f = mo21926f();
            iMo21925e = mo21925e(iMo21926f, iMo21926f);
            if (iMo21925e == 0) {
                iMo21925e = 1;
            }
            this.f55485a = iMo21925e;
        }
        return iMo21925e;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C17364Q0(this);
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo21928n(int i10, byte[] bArr);

    /* JADX INFO: renamed from: q */
    public abstract void mo21929q(C17387W0 c17387w0) throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract boolean mo21930r(AbstractC17379U0 abstractC17379U0);

    public final String toString() {
        byte[] bArr;
        String strConcat;
        byte[] bArr2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iMo21926f = mo21926f();
        if (mo21926f() <= 50) {
            int iMo21926f2 = mo21926f();
            if (iMo21926f2 == 0) {
                bArr2 = C17506v1.f55619a;
            } else {
                byte[] bArr3 = new byte[iMo21926f2];
                mo21928n(iMo21926f2, bArr3);
                bArr2 = bArr3;
            }
            strConcat = C1725p.m2950j(bArr2);
        } else {
            AbstractC17371S0 abstractC17371S0Mo21927g = mo21927g(0, 47);
            int iMo21926f3 = abstractC17371S0Mo21927g.mo21926f();
            if (iMo21926f3 == 0) {
                bArr = C17506v1.f55619a;
            } else {
                byte[] bArr4 = new byte[iMo21926f3];
                abstractC17371S0Mo21927g.mo21928n(iMo21926f3, bArr4);
                bArr = bArr4;
            }
            strConcat = C1725p.m2950j(bArr).concat("...");
        }
        return C2446B.m3847a(C2456G.m3869c("<ByteString@", iMo21926f, hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
