package p019Aj;

import bi.C10083v;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p738kj.C19955d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Aj.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0164s implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public static final C0164s f506a = new C0164s();

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC1168v Checks = (InterfaceC1168v) obj;
        C0167v c0167v = C0167v.f509a;
        C19981l.m26525g(Checks, "$this$Checks");
        List<InterfaceC1157n0> listMo1855g = Checks.mo1855g();
        C19981l.m26524f(listMo1855g, "getValueParameters(...)");
        InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) C10083v.m14457m0(listMo1855g);
        if (interfaceC1157n0 == null || C19955d.m26447a(interfaceC1157n0) || interfaceC1157n0.mo1907t0() != null) {
            return "last parameter should not have a default value or be a vararg";
        }
        return null;
    }
}
