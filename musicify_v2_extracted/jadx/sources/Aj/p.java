package Aj;

import Ei.n0;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f529a = new p();

    @Override // Aj.f
    public final String a(Pi.e eVar) {
        return f.a.a(this, eVar);
    }

    @Override // Aj.f
    public final boolean b(Pi.e eVar) {
        List<n0> listG = eVar.g();
        kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
        List<n0> list = listG;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (n0 n0Var : list) {
            kotlin.jvm.internal.l.d(n0Var);
            if (p232kj.d.a(n0Var) || n0Var.t0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // Aj.f
    public final String getDescription() {
        return "should not have varargs or parameters with default values";
    }
}
