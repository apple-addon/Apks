package p206Je;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import p106Ei.C1151k0;
import p195J3.C2446B;
import p195J3.C2456G;
import p195J3.C2519q;
import p195J3.C2521r;

/* JADX INFO: renamed from: Je.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2876K implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final C2875J f9451b = new C2875J(C2878M.f9455a);

    /* JADX INFO: renamed from: a */
    public int f9452a = 0;

    static {
        int i10 = C2871F.f9444a;
    }

    /* JADX INFO: renamed from: r */
    public static int m4723r(int i10, int i11, int i12) {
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

    /* JADX INFO: renamed from: s */
    public static C2875J m4724s(int i10, byte[] bArr) {
        m4723r(0, i10, bArr.length);
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return new C2875J(bArr2);
    }

    /* JADX INFO: renamed from: d */
    public abstract byte mo4716d(int i10);

    /* JADX INFO: renamed from: e */
    public abstract byte mo4717e(int i10);

    /* JADX INFO: renamed from: f */
    public abstract int mo4718f();

    /* JADX INFO: renamed from: g */
    public abstract void mo4719g(int i10, byte[] bArr);

    public final int hashCode() {
        int iMo4721n = this.f9452a;
        if (iMo4721n == 0) {
            int iMo4718f = mo4718f();
            iMo4721n = mo4721n(iMo4718f, iMo4718f);
            if (iMo4721n == 0) {
                iMo4721n = 1;
            }
            this.f9452a = iMo4721n;
        }
        return iMo4721n;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new C2872G(this);
    }

    /* JADX INFO: renamed from: n */
    public abstract int mo4721n(int i10, int i11);

    /* JADX INFO: renamed from: q */
    public abstract C2875J mo4722q();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return C2446B.m3847a(C2456G.m3869c("<ByteString@", mo4718f(), hexString, " size=", " contents=\""), mo4718f() <= 50 ? C1151k0.m1889l(this) : C1151k0.m1889l(mo4722q()).concat("..."), "\">");
    }

    /* JADX INFO: renamed from: u */
    public final byte[] m4725u() {
        int iMo4718f = mo4718f();
        if (iMo4718f == 0) {
            return C2878M.f9455a;
        }
        byte[] bArr = new byte[iMo4718f];
        mo4719g(iMo4718f, bArr);
        return bArr;
    }
}
