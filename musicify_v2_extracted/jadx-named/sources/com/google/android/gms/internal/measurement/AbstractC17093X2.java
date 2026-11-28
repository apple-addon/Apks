package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import la.C20236f0;
import p000A.C0002c;
import p195J3.C2446B;
import p195J3.C2456G;
import p195J3.C2519q;
import p195J3.C2521r;
import p731k8.C19754V;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.X2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17093X2 implements Serializable, Iterable<Byte> {

    /* JADX INFO: renamed from: b */
    public static final C17131c3 f55096b = new C17131c3(C17268v3.f55347b);

    /* JADX INFO: renamed from: c */
    public static final C19754V f55097c = new C19754V(8);

    /* JADX INFO: renamed from: a */
    public int f55098a = 0;

    /* JADX INFO: renamed from: e */
    public static int m21377e(int i10, int i11, int i12) {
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

    /* JADX INFO: renamed from: g */
    public static C17131c3 m21378g(byte[] bArr, int i10, int i11) {
        m21377e(i10, i10 + i11, bArr.length);
        f55097c.getClass();
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C17131c3(bArr2);
    }

    /* JADX INFO: renamed from: d */
    public abstract byte mo21379d(int i10);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract C17131c3 mo21380f();

    public final int hashCode() {
        int iMo21384s = this.f55098a;
        if (iMo21384s == 0) {
            int iMo21383r = mo21383r();
            iMo21384s = mo21384s(iMo21383r, iMo21383r);
            if (iMo21384s == 0) {
                iMo21384s = 1;
            }
            this.f55098a = iMo21384s;
        }
        return iMo21384s;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new C17107Z2(this);
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo21381n(AbstractC17147e3.a aVar) throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract byte mo21382q(int i10);

    /* JADX INFO: renamed from: r */
    public abstract int mo21383r();

    /* JADX INFO: renamed from: s */
    public abstract int mo21384s(int i10, int i11);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return C2446B.m3847a(C2456G.m3869c("<ByteString@", mo21383r(), hexString, " size=", " contents=\""), mo21383r() <= 50 ? C20236f0.m26719J(this) : C0002c.m10d(C20236f0.m26719J(mo21380f()), "..."), "\">");
    }
}
