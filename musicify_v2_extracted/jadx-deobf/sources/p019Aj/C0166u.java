package p019Aj;

import dj.C18163b;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p106Ei.C1167u;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1168v;
import p738kj.C19955d;
import p803oi.InterfaceC21233l;
import p804oj.C21248d;
import p804oj.InterfaceC21250f;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Aj.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0166u implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public static final C0166u f508a = new C0166u();

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean zM1377r;
        C18163b c18163bM26452f;
        AbstractC23607z returnType;
        boolean zM1377r2;
        InterfaceC1168v Checks = (InterfaceC1168v) obj;
        C0167v c0167v = C0167v.f509a;
        C19981l.m26525g(Checks, "$this$Checks");
        InterfaceC1127X interfaceC1127XMo1852L = Checks.mo1852L();
        if (interfaceC1127XMo1852L == null) {
            interfaceC1127XMo1852L = Checks.mo1853O();
        }
        boolean z10 = false;
        if (interfaceC1127XMo1852L != null) {
            AbstractC23607z returnType2 = Checks.getReturnType();
            if (returnType2 != null) {
                AbstractC23607z type = interfaceC1127XMo1852L.getType();
                C19981l.m26524f(type, "getType(...)");
                zM1377r = C0748c.m1377r(returnType2, type);
            } else {
                zM1377r = false;
            }
            if (zM1377r) {
                z10 = true;
            } else {
                C0167v.f509a.getClass();
                InterfaceC21250f value = interfaceC1127XMo1852L.getValue();
                C19981l.m26524f(value, "getValue(...)");
                if (value instanceof C21248d) {
                    InterfaceC1138e interfaceC1138e = ((C21248d) value).f69106a;
                    if (interfaceC1138e.mo1226h0() && (c18163bM26452f = C19955d.m26452f(interfaceC1138e)) != null) {
                        InterfaceC1144h interfaceC1144hM1965b = C1167u.m1965b(C19955d.m26456j(interfaceC1138e), c18163bM26452f);
                        InterfaceC1141f0 interfaceC1141f0 = interfaceC1144hM1965b instanceof InterfaceC1141f0 ? (InterfaceC1141f0) interfaceC1144hM1965b : null;
                        if (interfaceC1141f0 == null || (returnType = Checks.getReturnType()) == null) {
                            zM1377r2 = false;
                        } else {
                            zM1377r2 = C0748c.m1377r(returnType, interfaceC1141f0.mo1874H());
                        }
                    } else {
                        zM1377r2 = false;
                    }
                } else {
                    zM1377r2 = false;
                }
                if (zM1377r2) {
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
