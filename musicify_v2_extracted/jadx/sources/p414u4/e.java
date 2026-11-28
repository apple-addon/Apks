package p414u4;

import C3.K;
import F3.m;
import Z3.C2802j;
import java.io.EOFException;
import java.io.IOException;
import p509z3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f76444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f76448f = new int[255];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K f76449g = new K(255);

    public final boolean a(C2802j c2802j, boolean z10) throws IOException {
        boolean zPeekFully;
        boolean zPeekFully2;
        this.f76443a = 0;
        this.f76444b = 0L;
        this.f76445c = 0;
        this.f76446d = 0;
        this.f76447e = 0;
        K k10 = this.f76449g;
        k10.K(27);
        try {
            zPeekFully = c2802j.peekFully(k10.f1638a, 0, 27, z10);
        } catch (EOFException e10) {
            if (!z10) {
                throw e10;
            }
            zPeekFully = false;
        }
        if (zPeekFully && k10.C() == 1332176723) {
            if (k10.A() == 0) {
                this.f76443a = k10.A();
                this.f76444b = k10.p();
                k10.r();
                k10.r();
                k10.r();
                int iA = k10.A();
                this.f76445c = iA;
                this.f76446d = iA + 27;
                k10.K(iA);
                try {
                    zPeekFully2 = c2802j.peekFully(k10.f1638a, 0, this.f76445c, z10);
                } catch (EOFException e11) {
                    if (!z10) {
                        throw e11;
                    }
                    zPeekFully2 = false;
                }
                if (zPeekFully2) {
                    for (int i10 = 0; i10 < this.f76445c; i10++) {
                        int iA2 = k10.A();
                        this.f76448f[i10] = iA2;
                        this.f76447e += iA2;
                    }
                    return true;
                }
            } else if (!z10) {
                throw B.c("unsupported bit stream revision");
            }
        }
        return false;
    }

    public final boolean b(C2802j c2802j, long j10) throws IOException {
        boolean zPeekFully;
        m.n(c2802j.f28092d == c2802j.getPeekPosition());
        K k10 = this.f76449g;
        k10.K(4);
        while (true) {
            if (j10 != -1 && c2802j.f28092d + 4 >= j10) {
                break;
            }
            try {
                zPeekFully = c2802j.peekFully(k10.f1638a, 0, 4, true);
            } catch (EOFException unused) {
                zPeekFully = false;
            }
            if (!zPeekFully) {
                break;
            }
            k10.N(0);
            if (k10.C() == 1332176723) {
                c2802j.f28094f = 0;
                return true;
            }
            c2802j.h(1, false);
        }
        do {
            if (j10 != -1 && c2802j.f28092d >= j10) {
                break;
            }
        } while (c2802j.g(1) != -1);
        return false;
    }
}
