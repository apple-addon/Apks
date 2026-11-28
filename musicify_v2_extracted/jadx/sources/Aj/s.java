package Aj;

import Ei.InterfaceC1088v;
import Ei.n0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f534a = new s();

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        InterfaceC1088v Checks = (InterfaceC1088v) obj;
        v vVar = v.f537a;
        kotlin.jvm.internal.l.g(Checks, "$this$Checks");
        List<n0> listG = Checks.g();
        kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
        n0 n0Var = (n0) p042bi.v.m0(listG);
        if (n0Var == null || p232kj.d.a(n0Var) || n0Var.t0() != null) {
            return "last parameter should not have a default value or be a vararg";
        }
        return null;
    }
}
