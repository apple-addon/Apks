package Aj;

import Ei.C1087u;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1088v;
import Ei.X;
import Ei.f0;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f536a = new u();

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean zR;
        p087dj.b bVarF;
        AbstractC6333z returnType;
        boolean zR2;
        InterfaceC1088v Checks = (InterfaceC1088v) obj;
        v vVar = v.f537a;
        kotlin.jvm.internal.l.g(Checks, "$this$Checks");
        X xL = Checks.L();
        if (xL == null) {
            xL = Checks.O();
        }
        boolean z10 = false;
        if (xL != null) {
            AbstractC6333z returnType2 = Checks.getReturnType();
            if (returnType2 != null) {
                AbstractC6333z type = xL.getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                zR = D1.c.r(returnType2, type);
            } else {
                zR = false;
            }
            if (zR) {
                z10 = true;
            } else {
                v.f537a.getClass();
                p309oj.f value = xL.getValue();
                kotlin.jvm.internal.l.f(value, "getValue(...)");
                if (value instanceof p309oj.d) {
                    InterfaceC1072e interfaceC1072e = ((p309oj.d) value).f67428a;
                    if (interfaceC1072e.h0() && (bVarF = p232kj.d.f(interfaceC1072e)) != null) {
                        InterfaceC1075h interfaceC1075hB = C1087u.b(p232kj.d.j(interfaceC1072e), bVarF);
                        f0 f0Var = interfaceC1075hB instanceof f0 ? (f0) interfaceC1075hB : null;
                        if (f0Var == null || (returnType = Checks.getReturnType()) == null) {
                            zR2 = false;
                        } else {
                            zR2 = D1.c.r(returnType, f0Var.H());
                        }
                    } else {
                        zR2 = false;
                    }
                } else {
                    zR2 = false;
                }
                if (zR2) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }
}
