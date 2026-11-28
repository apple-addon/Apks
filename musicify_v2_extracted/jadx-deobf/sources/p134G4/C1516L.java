package p134G4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import kotlin.jvm.internal.C19981l;
import p047C3.C0497K;
import p048C4.C0558f;
import p335Q.C4704f;
import p335Q.InterfaceC4709k;
import p371Re.InterfaceC5193Q;
import p480X2.InterfaceC7616s;
import p500Y2.C7897b;
import p500Y2.InterfaceC7896a;
import p803oi.InterfaceC21237p;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: G4.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1516L implements InterfaceC5193Q {
    /* JADX INFO: renamed from: b */
    public static final InterfaceC7616s m2613b(InterfaceC7616s interfaceC7616s, InterfaceC7896a interfaceC7896a) {
        return interfaceC7616s.mo10110d(new C7897b(interfaceC7896a));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC25623t0 m2614c(InterfaceC4709k interfaceC4709k, InterfaceC25604n interfaceC25604n, int i10) {
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        boolean z10 = (((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(interfaceC4709k)) || (i10 & 6) == 4;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (z10 || objMo31795A2 == c26305a) {
            objMo31795A2 = new C4704f(interfaceC4709k, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        return interfaceC25623t0;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m2615d(String method) {
        C19981l.m26525g(method, "method");
        return (method.equals("GET") || method.equals("HEAD")) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static long m2616e(C0497K c0497k, int i10, int i11) {
        c0497k.m883N(i10);
        if (c0497k.m885a() < 5) {
            return C16311C.TIME_UNSET;
        }
        int iM894m = c0497k.m894m();
        if ((8388608 & iM894m) != 0 || ((2096896 & iM894m) >> 8) != i11 || (iM894m & 32) == 0 || c0497k.m870A() < 7 || c0497k.m885a() < 7 || (c0497k.m870A() & 16) != 16) {
            return C16311C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        c0497k.m892k(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    /* JADX INFO: renamed from: f */
    public static final String m2617f(float f10) {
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

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20942o0());
    }
}
