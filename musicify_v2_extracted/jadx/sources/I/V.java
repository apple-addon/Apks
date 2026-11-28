package I;

import I.O.a;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {
    public static final O.a a(O o10, float f10, float f11, M m10, String str, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        return b(o10, Float.valueOf(f10), Float.valueOf(f11), i1.f6768a, m10, str, interfaceC6988n, (i10 & 1022) | 32768 | ((i10 << 3) & 458752), 0);
    }

    public static final O.a b(O o10, Number number, Number number2, T0 t9, M m10, String str, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        O o11;
        final Number number3;
        final Number number4;
        final M m11;
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            o11 = o10;
            number3 = number;
            number4 = number2;
            m11 = m10;
            O.a aVar = o11.new a(number3, number4, t9, m11);
            interfaceC6988n.t(aVar);
            objA = aVar;
        } else {
            o11 = o10;
            number3 = number;
            number4 = number2;
            m11 = m10;
        }
        final O.a aVar2 = (O.a) objA;
        boolean z10 = true;
        boolean z11 = ((((i10 & 112) ^ 48) > 32 && interfaceC6988n.C(number3)) || (i10 & 48) == 32) | ((((i10 & 896) ^ BR.showDescription) > 256 && interfaceC6988n.C(number4)) || (i10 & BR.showDescription) == 256);
        if ((((57344 & i10) ^ 24576) <= 16384 || !interfaceC6988n.C(m11)) && (i10 & 24576) != 16384) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objA2 = interfaceC6988n.A();
        if (z12 || objA2 == c0912a) {
            objA2 = new p308oi.a() { // from class: I.S
                @Override // p308oi.a
                public final Object invoke() {
                    O.a aVar3 = aVar2;
                    Number number5 = aVar3.f6642a;
                    Number number6 = number3;
                    boolean zEquals = number6.equals(number5);
                    Number number7 = number4;
                    if (!zEquals || !number7.equals(aVar3.f6643b)) {
                        aVar3.f6642a = number6;
                        aVar3.f6643b = number7;
                        M m12 = m11;
                        aVar3.f6646e = m12;
                        aVar3.f6647f = new C1271w0<>(m12, aVar3.f6644c, number6, number7, null);
                        O o12 = O.this;
                        o12.f6639b.setValue(Boolean.TRUE);
                        aVar3.f6648g = false;
                        aVar3.f6649h = true;
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA2);
        }
        p506z0.S s10 = p506z0.V.f85954a;
        interfaceC6988n.D((p308oi.a) objA2);
        boolean zC = interfaceC6988n.C(o11);
        Object objA3 = interfaceC6988n.A();
        if (zC || objA3 == c0912a) {
            objA3 = new T(o11, 0, aVar2);
            interfaceC6988n.t(objA3);
        }
        p506z0.V.c(aVar2, (p308oi.l) objA3, interfaceC6988n);
        return aVar2;
    }

    public static final O c(String str, InterfaceC6988n interfaceC6988n, int i10) {
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = new O();
            interfaceC6988n.t(objA);
        }
        O o10 = (O) objA;
        o10.a(interfaceC6988n, 0);
        return o10;
    }
}
