package Je;

import Ei.k0;
import J3.C1358q;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class K implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J f9339b = new J(M.f9343a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9340a = 0;

    static {
        int i10 = F.f9332a;
    }

    public static int r(int i10, int i11, int i12) {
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

    public static J s(int i10, byte[] bArr) {
        r(0, i10, bArr.length);
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return new J(bArr2);
    }

    public abstract byte d(int i10);

    public abstract byte e(int i10);

    public abstract int f();

    public abstract void g(int i10, byte[] bArr);

    public final int hashCode() {
        int iN = this.f9340a;
        if (iN == 0) {
            int iF = f();
            iN = n(iF, iF);
            if (iN == 0) {
                iN = 1;
            }
            this.f9340a = iN;
        }
        return iN;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new G(this);
    }

    public abstract int n(int i10, int i11);

    public abstract J q();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return J3.B.a(J3.G.c("<ByteString@", f(), hexString, " size=", " contents=\""), f() <= 50 ? k0.l(this) : k0.l(q()).concat("..."), "\">");
    }

    public final byte[] u() {
        int iF = f();
        if (iF == 0) {
            return M.f9343a;
        }
        byte[] bArr = new byte[iF];
        g(iF, bArr);
        return bArr;
    }
}
