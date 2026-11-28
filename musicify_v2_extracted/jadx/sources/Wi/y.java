package Wi;

import Ei.InterfaceC1068a;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.V;
import Ei.X;
import Ei.a0;
import Ei.n0;
import java.util.Iterator;
import p426uj.AbstractC6333z;
import p426uj.m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y {
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    public static String a(InterfaceC1088v interfaceC1088v, int i10) {
        String strE;
        boolean z10 = (i10 & 1) != 0;
        boolean z11 = (i10 & 2) != 0;
        kotlin.jvm.internal.l.g(interfaceC1088v, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (interfaceC1088v instanceof InterfaceC1077j) {
                strE = "<init>";
            } else {
                strE = interfaceC1088v.getName().e();
                kotlin.jvm.internal.l.f(strE, "asString(...)");
            }
            sb2.append(strE);
        }
        sb2.append("(");
        X xO = interfaceC1088v.O();
        Dj.c cVar = Dj.c.f2977a;
        if (xO != null) {
            AbstractC6333z type = xO.getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            sb2.append((q) Bd.c.m(type, D.f25070k, cVar));
        }
        Iterator<n0> it = interfaceC1088v.g().iterator();
        while (it.hasNext()) {
            AbstractC6333z type2 = it.next().getType();
            kotlin.jvm.internal.l.f(type2, "getType(...)");
            sb2.append((q) Bd.c.m(type2, D.f25070k, cVar));
        }
        sb2.append(")");
        if (z10) {
            if (interfaceC1088v instanceof InterfaceC1077j) {
                sb2.append("V");
            } else {
                AbstractC6333z returnType = interfaceC1088v.getReturnType();
                kotlin.jvm.internal.l.d(returnType);
                p087dj.f fVar = Bi.m.f1460e;
                if (Bi.m.E(returnType, Bi.s.a.f1525d)) {
                    AbstractC6333z returnType2 = interfaceC1088v.getReturnType();
                    kotlin.jvm.internal.l.d(returnType2);
                    if (!m0.e(returnType2) && !(interfaceC1088v instanceof V)) {
                        sb2.append("V");
                    }
                }
                AbstractC6333z returnType3 = interfaceC1088v.getReturnType();
                kotlin.jvm.internal.l.d(returnType3);
                sb2.append((q) Bd.c.m(returnType3, D.f25070k, cVar));
            }
        }
        return sb2.toString();
    }

    public static final String b(InterfaceC1068a interfaceC1068a) {
        kotlin.jvm.internal.l.g(interfaceC1068a, "<this>");
        if (!p151gj.h.o(interfaceC1068a)) {
            InterfaceC1078k interfaceC1078kD = interfaceC1068a.d();
            InterfaceC1072e interfaceC1072e = interfaceC1078kD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078kD : null;
            if (interfaceC1072e != null && !interfaceC1072e.getName().f56906b) {
                InterfaceC1068a interfaceC1068aA = interfaceC1068a.a();
                a0 a0Var = interfaceC1068aA instanceof a0 ? (a0) interfaceC1068aA : null;
                if (a0Var != null) {
                    return com.apple.android.music.library3.librarypin.p.p(interfaceC1072e, a(a0Var, 3));
                }
            }
        }
        return null;
    }
}
