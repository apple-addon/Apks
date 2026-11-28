package p891u4;

import java.io.EOFException;
import java.io.IOException;
import p047C3.C0497K;
import p112F3.C1255m;
import p521Z3.C8196j;
import p987z3.C25701B;

/* JADX INFO: renamed from: u4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23416e {

    /* JADX INFO: renamed from: a */
    public int f78190a;

    /* JADX INFO: renamed from: b */
    public long f78191b;

    /* JADX INFO: renamed from: c */
    public int f78192c;

    /* JADX INFO: renamed from: d */
    public int f78193d;

    /* JADX INFO: renamed from: e */
    public int f78194e;

    /* JADX INFO: renamed from: f */
    public final int[] f78195f = new int[255];

    /* JADX INFO: renamed from: g */
    public final C0497K f78196g = new C0497K(255);

    /* JADX INFO: renamed from: a */
    public final boolean m29709a(C8196j c8196j, boolean z10) throws IOException {
        boolean zPeekFully;
        boolean zPeekFully2;
        this.f78190a = 0;
        this.f78191b = 0L;
        this.f78192c = 0;
        this.f78193d = 0;
        this.f78194e = 0;
        C0497K c0497k = this.f78196g;
        c0497k.m880K(27);
        try {
            zPeekFully = c8196j.peekFully(c0497k.f1631a, 0, 27, z10);
        } catch (EOFException e10) {
            if (!z10) {
                throw e10;
            }
            zPeekFully = false;
        }
        if (zPeekFully && c0497k.m872C() == 1332176723) {
            if (c0497k.m870A() == 0) {
                this.f78190a = c0497k.m870A();
                this.f78191b = c0497k.m897p();
                c0497k.m899r();
                c0497k.m899r();
                c0497k.m899r();
                int iM870A = c0497k.m870A();
                this.f78192c = iM870A;
                this.f78193d = iM870A + 27;
                c0497k.m880K(iM870A);
                try {
                    zPeekFully2 = c8196j.peekFully(c0497k.f1631a, 0, this.f78192c, z10);
                } catch (EOFException e11) {
                    if (!z10) {
                        throw e11;
                    }
                    zPeekFully2 = false;
                }
                if (zPeekFully2) {
                    for (int i10 = 0; i10 < this.f78192c; i10++) {
                        int iM870A2 = c0497k.m870A();
                        this.f78195f[i10] = iM870A2;
                        this.f78194e += iM870A2;
                    }
                    return true;
                }
            } else if (!z10) {
                throw C25701B.m32073c("unsupported bit stream revision");
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29710b(C8196j c8196j, long j10) throws IOException {
        boolean zPeekFully;
        C1255m.m2200n(c8196j.f28489d == c8196j.getPeekPosition());
        C0497K c0497k = this.f78196g;
        c0497k.m880K(4);
        while (true) {
            if (j10 != -1 && c8196j.f28489d + 4 >= j10) {
                break;
            }
            try {
                zPeekFully = c8196j.peekFully(c0497k.f1631a, 0, 4, true);
            } catch (EOFException unused) {
                zPeekFully = false;
            }
            if (!zPeekFully) {
                break;
            }
            c0497k.m883N(0);
            if (c0497k.m872C() == 1332176723) {
                c8196j.f28491f = 0;
                return true;
            }
            c8196j.m10730h(1, false);
        }
        do {
            if (j10 != -1 && c8196j.f28489d >= j10) {
                break;
            }
        } while (c8196j.m10729g(1) != -1);
        return false;
    }
}
