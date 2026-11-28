package p521Z3;

import java.io.EOFException;
import p047C3.C0497K;
import p773n4.C20742g;
import p987z3.C25747z;

/* JADX INFO: renamed from: Z3.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8172B {

    /* JADX INFO: renamed from: a */
    public final C0497K f28352a = new C0497K(10);

    /* JADX INFO: renamed from: a */
    public final C25747z m10693a(C8196j c8196j, C20742g.a aVar, int i10) throws Throwable {
        C0497K c0497k;
        int i11;
        C25747z c25747zM27332h1 = null;
        int i12 = 0;
        while (true) {
            int i13 = 0;
            while (true) {
                int i14 = i13 % 10;
                int i15 = i14 + 10;
                c0497k = this.f28352a;
                if (i14 == 0 && i13 != 0) {
                    byte[] bArr = c0497k.f1631a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i16 = i13 == 0 ? 10 : 1;
                try {
                    c8196j.peekFully(c0497k.f1631a, i15 - i16, i16, false);
                    c0497k.m883N(i14);
                    c0497k.m882M(i15);
                    if (c0497k.m885a() < 3) {
                        throw new IndexOutOfBoundsException("position=" + c0497k.f1632b + ", limit=" + c0497k.f1633c);
                    }
                    int iM873D = c0497k.m873D();
                    i11 = c0497k.f1632b - 3;
                    c0497k.f1632b = i11;
                    if (iM873D == 4801587) {
                        break;
                    }
                    if (C8174D.m10694a(c0497k.m890i()) == -1) {
                        if (i13 == 0) {
                            c0497k.m886c(20);
                        }
                        i13++;
                        if (i13 > i10) {
                        }
                    }
                    c8196j.f28491f = 0;
                    c8196j.m10725c(i12, false);
                    return c25747zM27332h1;
                } catch (EOFException unused) {
                }
            }
            c0497k.m884O(6);
            int iM907z = c0497k.m907z();
            int i17 = iM907z + 10;
            if (c25747zM27332h1 == null) {
                byte[] bArr2 = new byte[i17];
                System.arraycopy(c0497k.f1631a, i11, bArr2, 0, 10);
                c8196j.peekFully(bArr2, 10, iM907z, false);
                c25747zM27332h1 = new C20742g(aVar).m27332h1(i17, bArr2);
            } else {
                c8196j.m10725c(iM907z, false);
            }
            i12 += i17;
        }
    }
}
