package p558b0;

import p419U0.C6544d;
import p757m1.InterfaceC20458A;
import p985z1.C25659Q;

/* JADX INFO: renamed from: b0.O1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9625O1 {

    /* JADX INFO: renamed from: a */
    public final C25659Q f34860a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20458A f34861b = null;

    /* JADX INFO: renamed from: c */
    public InterfaceC20458A f34862c;

    public C9625O1(InterfaceC20458A interfaceC20458A, C25659Q c25659q) {
        this.f34860a = c25659q;
        this.f34862c = interfaceC20458A;
    }

    /* JADX INFO: renamed from: a */
    public final long m13982a(long j10) {
        C6544d c6544dMo26996N;
        InterfaceC20458A interfaceC20458A = this.f34861b;
        C6544d c6544d = C6544d.f22020e;
        if (interfaceC20458A != null) {
            if (interfaceC20458A.mo26998b()) {
                InterfaceC20458A interfaceC20458A2 = this.f34862c;
                c6544dMo26996N = interfaceC20458A2 != null ? interfaceC20458A2.mo26996N(interfaceC20458A, true) : null;
            } else {
                c6544dMo26996N = c6544d;
            }
            if (c6544dMo26996N != null) {
                c6544d = c6544dMo26996N;
            }
        }
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i10);
        float fIntBitsToFloat2 = c6544d.f22021a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
            fIntBitsToFloat2 = c6544d.f22023c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i10);
            }
        }
        int i11 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i11);
        float fIntBitsToFloat5 = c6544d.f22022b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i11);
            fIntBitsToFloat5 = c6544d.f22024d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i11);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    /* JADX INFO: renamed from: b */
    public final int m13983b(long j10, boolean z10) {
        if (z10) {
            j10 = m13982a(j10);
        }
        return this.f34860a.f88232b.m32042g(m13985d(j10));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13984c(long j10) {
        long jM13985d = m13985d(m13982a(j10));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jM13985d));
        C25659Q c25659q = this.f34860a;
        int iM32040e = c25659q.f88232b.m32040e(fIntBitsToFloat);
        int i10 = (int) (jM13985d >> 32);
        return Float.intBitsToFloat(i10) >= c25659q.m31975f(iM32040e) && Float.intBitsToFloat(i10) <= c25659q.m31976g(iM32040e);
    }

    /* JADX INFO: renamed from: d */
    public final long m13985d(long j10) {
        InterfaceC20458A interfaceC20458A;
        InterfaceC20458A interfaceC20458A2 = this.f34861b;
        if (interfaceC20458A2 != null) {
            if (!interfaceC20458A2.mo26998b()) {
                interfaceC20458A2 = null;
            }
            if (interfaceC20458A2 != null && (interfaceC20458A = this.f34862c) != null) {
                InterfaceC20458A interfaceC20458A3 = interfaceC20458A.mo26998b() ? interfaceC20458A : null;
                if (interfaceC20458A3 != null) {
                    return interfaceC20458A2.mo27002q(interfaceC20458A3, j10);
                }
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public final long m13986e(long j10) {
        InterfaceC20458A interfaceC20458A;
        InterfaceC20458A interfaceC20458A2 = this.f34861b;
        if (interfaceC20458A2 != null) {
            if (!interfaceC20458A2.mo26998b()) {
                interfaceC20458A2 = null;
            }
            if (interfaceC20458A2 != null && (interfaceC20458A = this.f34862c) != null) {
                InterfaceC20458A interfaceC20458A3 = interfaceC20458A.mo26998b() ? interfaceC20458A : null;
                if (interfaceC20458A3 != null) {
                    return interfaceC20458A3.mo27002q(interfaceC20458A2, j10);
                }
            }
        }
        return j10;
    }
}
