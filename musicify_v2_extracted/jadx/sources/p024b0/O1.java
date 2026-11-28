package p024b0;

import U0.d;
import p252m1.A;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f34333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A f34334b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A f34335c;

    public O1(A a10, Q q2) {
        this.f34333a = q2;
        this.f34335c = a10;
    }

    public final long a(long j10) {
        d dVarN;
        A a10 = this.f34334b;
        d dVar = d.f21744e;
        if (a10 != null) {
            if (a10.b()) {
                A a11 = this.f34335c;
                dVarN = a11 != null ? a11.N(a10, true) : null;
            } else {
                dVarN = dVar;
            }
            if (dVarN != null) {
                dVar = dVarN;
            }
        }
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i10);
        float fIntBitsToFloat2 = dVar.f21745a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
            fIntBitsToFloat2 = dVar.f21747c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i10);
            }
        }
        int i11 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i11);
        float fIntBitsToFloat5 = dVar.f21746b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i11);
            fIntBitsToFloat5 = dVar.f21748d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i11);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public final int b(long j10, boolean z10) {
        if (z10) {
            j10 = a(j10);
        }
        return this.f34333a.f86314b.g(d(j10));
    }

    public final boolean c(long j10) {
        long jD = d(a(j10));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        Q q2 = this.f34333a;
        int iE = q2.f86314b.e(fIntBitsToFloat);
        int i10 = (int) (jD >> 32);
        return Float.intBitsToFloat(i10) >= q2.f(iE) && Float.intBitsToFloat(i10) <= q2.g(iE);
    }

    public final long d(long j10) {
        A a10;
        A a11 = this.f34334b;
        if (a11 != null) {
            if (!a11.b()) {
                a11 = null;
            }
            if (a11 != null && (a10 = this.f34335c) != null) {
                A a12 = a10.b() ? a10 : null;
                if (a12 != null) {
                    return a11.q(a12, j10);
                }
            }
        }
        return j10;
    }

    public final long e(long j10) {
        A a10;
        A a11 = this.f34334b;
        if (a11 != null) {
            if (!a11.b()) {
                a11 = null;
            }
            if (a11 != null && (a10 = this.f34335c) != null) {
                A a12 = a10.b() ? a10 : null;
                if (a12 != null) {
                    return a12.q(a11, j10);
                }
            }
        }
        return j10;
    }
}
