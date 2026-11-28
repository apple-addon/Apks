package p170I;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p170I.C2069O.a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: I.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2082V {
    /* JADX INFO: renamed from: a */
    public static final C2069O.a m3467a(C2069O c2069o, float f10, float f11, C2065M c2065m, String str, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        return m3468b(c2069o, Float.valueOf(f10), Float.valueOf(f11), C2118i1.f6833a, c2065m, str, interfaceC25604n, (i10 & 1022) | 32768 | ((i10 << 3) & 458752), 0);
    }

    /* JADX INFO: renamed from: b */
    public static final C2069O.a m3468b(C2069O c2069o, Number number, Number number2, C2079T0 c2079t0, C2065M c2065m, String str, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        C2069O c2069o2;
        final Number number3;
        final Number number4;
        final C2065M c2065m2;
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            c2069o2 = c2069o;
            number3 = number;
            number4 = number2;
            c2065m2 = c2065m;
            C2069O.a aVar = c2069o2.new a(number3, number4, c2079t0, c2065m2);
            interfaceC25604n.mo31830t(aVar);
            objMo31795A = aVar;
        } else {
            c2069o2 = c2069o;
            number3 = number;
            number4 = number2;
            c2065m2 = c2065m;
        }
        final C2069O.a aVar2 = (C2069O.a) objMo31795A;
        boolean z10 = true;
        boolean z11 = ((((i10 & 112) ^ 48) > 32 && interfaceC25604n.mo31797C(number3)) || (i10 & 48) == 32) | ((((i10 & 896) ^ C13449BR.showDescription) > 256 && interfaceC25604n.mo31797C(number4)) || (i10 & C13449BR.showDescription) == 256);
        if ((((57344 & i10) ^ 24576) <= 16384 || !interfaceC25604n.mo31797C(c2065m2)) && (i10 & 24576) != 16384) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (z12 || objMo31795A2 == c26305a) {
            objMo31795A2 = new InterfaceC21222a() { // from class: I.S
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    C2069O.a aVar3 = aVar2;
                    Number number5 = aVar3.f6707a;
                    Number number6 = number3;
                    boolean zEquals = number6.equals(number5);
                    Number number7 = number4;
                    if (!zEquals || !number7.equals(aVar3.f6708b)) {
                        aVar3.f6707a = number6;
                        aVar3.f6708b = number7;
                        C2065M c2065m3 = c2065m2;
                        aVar3.f6711e = c2065m3;
                        aVar3.f6712f = new C2159w0<>(c2065m3, aVar3.f6709c, number6, number7, null);
                        C2069O c2069o3 = C2069O.this;
                        c2069o3.f6704b.setValue(Boolean.TRUE);
                        aVar3.f6713g = false;
                        aVar3.f6714h = true;
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25549S c25549s = C25555V.f87862a;
        interfaceC25604n.mo31798D((InterfaceC21222a) objMo31795A2);
        boolean zMo31797C = interfaceC25604n.mo31797C(c2069o2);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A3 == c26305a) {
            objMo31795A3 = new C2078T(c2069o2, 0, aVar2);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        C25555V.m31750c(aVar2, (InterfaceC21233l) objMo31795A3, interfaceC25604n);
        return aVar2;
    }

    /* JADX INFO: renamed from: c */
    public static final C2069O m3469c(String str, InterfaceC25604n interfaceC25604n, int i10) {
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C2069O();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C2069O c2069o = (C2069O) objMo31795A;
        c2069o.m3417a(interfaceC25604n, 0);
        return c2069o;
    }
}
