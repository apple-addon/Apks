package Z3;

import java.io.EOFException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f27956a = new C3.K(10);

    public final p509z3.z a(C2802j c2802j, n4.g.a aVar, int i10) throws Throwable {
        C3.K k10;
        int i11;
        p509z3.z zVarH1 = null;
        int i12 = 0;
        while (true) {
            int i13 = 0;
            while (true) {
                int i14 = i13 % 10;
                int i15 = i14 + 10;
                k10 = this.f27956a;
                if (i14 == 0 && i13 != 0) {
                    byte[] bArr = k10.f1638a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i16 = i13 == 0 ? 10 : 1;
                try {
                    c2802j.peekFully(k10.f1638a, i15 - i16, i16, false);
                    k10.N(i14);
                    k10.M(i15);
                    if (k10.a() < 3) {
                        throw new IndexOutOfBoundsException("position=" + k10.f1639b + ", limit=" + k10.f1640c);
                    }
                    int iD = k10.D();
                    i11 = k10.f1639b - 3;
                    k10.f1639b = i11;
                    if (iD == 4801587) {
                        break;
                    }
                    if (D.a(k10.i()) == -1) {
                        if (i13 == 0) {
                            k10.c(20);
                        }
                        i13++;
                        if (i13 > i10) {
                        }
                    }
                    c2802j.f28094f = 0;
                    c2802j.c(i12, false);
                    return zVarH1;
                } catch (EOFException unused) {
                }
            }
            k10.O(6);
            int iZ = k10.z();
            int i17 = iZ + 10;
            if (zVarH1 == null) {
                byte[] bArr2 = new byte[i17];
                System.arraycopy(k10.f1638a, i11, bArr2, 0, 10);
                c2802j.peekFully(bArr2, 10, iZ, false);
                zVarH1 = new p274n4.g(aVar).h1(i17, bArr2);
            } else {
                c2802j.c(iZ, false);
            }
            i12 += i17;
        }
    }
}
