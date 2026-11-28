package I;

import com.apple.android.music.playback.BR;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: I.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1239g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1250l0<Float> f6765a = C1251m.e(0.0f, 0.0f, null, 7);

    static {
        Object obj = x1.f6938a;
        new O1.f(0.4f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
    }

    public static final D1 a(float f10, E e10, String str, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        if ((i11 & 4) != 0) {
            str = "DpAnimation";
        }
        return c(new O1.f(f10), i1.f6770c, e10, null, str, interfaceC6988n, ((i10 << 3) & 896) | ((i10 << 6) & 57344), 8);
    }

    public static final D1 b(float f10, E e10, String str, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12 = i11 & 2;
        C1250l0<Float> c1250l0 = f6765a;
        if (i12 != 0) {
            e10 = c1250l0;
        }
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (e10 == c1250l0) {
            interfaceC6988n.P(1144089983);
            boolean z10 = (((i10 & 896) ^ BR.showDescription) > 256 && interfaceC6988n.d(0.01f)) || (i10 & BR.showDescription) == 256;
            Object objA = interfaceC6988n.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = C1251m.e(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                interfaceC6988n.t(objA);
            }
            e10 = (C1250l0) objA;
            interfaceC6988n.J();
        } else {
            interfaceC6988n.P(1144199909);
            interfaceC6988n.J();
        }
        E e11 = e10;
        int i13 = i10 << 3;
        return c(Float.valueOf(f10), i1.f6768a, e11, Float.valueOf(0.01f), str2, interfaceC6988n, (i10 & 14) | (i13 & 7168) | (57344 & i13) | (i13 & 458752), 0);
    }

    public static final D1 c(Object obj, S0 s10, E e10, Float f10, String str, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        E c1250l0 = e10;
        int i12 = 1;
        Object obj2 = InterfaceC6988n.a.f86081a;
        Float f11 = (i11 & 8) != 0 ? null : f10;
        Object objA = interfaceC6988n.A();
        if (objA == obj2) {
            objA = C4.f.h(null);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj2) {
            objA2 = new C1231c(obj, s10, f11);
            interfaceC6988n.t(objA2);
        }
        C1231c c1231c = (C1231c) objA2;
        InterfaceC7000t0 interfaceC7000t0J = C4.f.j(null, interfaceC6988n);
        if (f11 != null && (c1250l0 instanceof C1250l0)) {
            C1250l0 c1250l1 = (C1250l0) c1250l0;
            if (!kotlin.jvm.internal.l.c(c1250l1.f6795c, f11)) {
                c1250l0 = new C1250l0(c1250l1.f6793a, c1250l1.f6794b, f11);
            }
        }
        InterfaceC7000t0 interfaceC7000t0J2 = C4.f.j(c1250l0, interfaceC6988n);
        Object objA3 = interfaceC6988n.A();
        if (objA3 == obj2) {
            objA3 = Pj.k.a(-1, 6, null);
            interfaceC6988n.t(objA3);
        }
        Pj.h hVar = (Pj.h) objA3;
        boolean zC = interfaceC6988n.C(hVar) | ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.C(obj)) || (i10 & 6) == 4);
        Object objA4 = interfaceC6988n.A();
        if (zC || objA4 == obj2) {
            objA4 = new Gj.m(hVar, i12, obj);
            interfaceC6988n.t(objA4);
        }
        p506z0.S s11 = p506z0.V.f85954a;
        interfaceC6988n.D((p308oi.a) objA4);
        boolean zC2 = interfaceC6988n.C(hVar) | interfaceC6988n.C(c1231c) | interfaceC6988n.O(interfaceC7000t0J2) | interfaceC6988n.O(interfaceC7000t0J);
        Object objA5 = interfaceC6988n.A();
        if (zC2 || objA5 == obj2) {
            Object c1237f = new C1237f(hVar, c1231c, interfaceC7000t0J2, interfaceC7000t0J, null);
            interfaceC6988n.t(c1237f);
            objA5 = c1237f;
        }
        p506z0.V.g(hVar, (p308oi.p) objA5, interfaceC6988n);
        D1 d10 = (D1) interfaceC7000t0.getValue();
        return d10 == null ? c1231c.f6717c : d10;
    }
}
