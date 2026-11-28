package G4;

import Re.Q;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class L implements Q {
    public static final X2.s b(X2.s sVar, Y2.a aVar) {
        return sVar.d(new Y2.b(aVar));
    }

    public static final InterfaceC7000t0 c(Q.k kVar, InterfaceC6988n interfaceC6988n, int i10) {
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        boolean z10 = (((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(kVar)) || (i10 & 6) == 4;
        Object objA2 = interfaceC6988n.A();
        if (z10 || objA2 == c0912a) {
            objA2 = new Q.f(kVar, interfaceC7000t0, null);
            interfaceC6988n.t(objA2);
        }
        V.g(kVar, (p308oi.p) objA2, interfaceC6988n);
        return interfaceC7000t0;
    }

    public static final boolean d(String method) {
        kotlin.jvm.internal.l.g(method, "method");
        return (method.equals("GET") || method.equals("HEAD")) ? false : true;
    }

    public static long e(C3.K k10, int i10, int i11) {
        k10.N(i10);
        if (k10.a() < 5) {
            return com.google.android.exoplayer2.C.TIME_UNSET;
        }
        int iM = k10.m();
        if ((8388608 & iM) != 0 || ((2096896 & iM) >> 8) != i11 || (iM & 32) == 0 || k10.A() < 7 || k10.a() < 7 || (k10.A() & 16) != 16) {
            return com.google.android.exoplayer2.C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        k10.k(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static final String f(float f10) {
        if (Float.isNaN(f10)) {
            return "NaN";
        }
        if (Float.isInfinite(f10)) {
            return f10 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f11 = f10 * fPow;
        int i10 = (int) f11;
        if (f11 - i10 >= 0.5f) {
            i10++;
        }
        float f12 = i10 / fPow;
        return iMax > 0 ? String.valueOf(f12) : String.valueOf((int) f12);
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).o0());
    }
}
