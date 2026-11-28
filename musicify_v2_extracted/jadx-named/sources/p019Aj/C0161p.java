package p019Aj;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1157n0;
import p333Pi.C4672e;
import p738kj.C19955d;

/* JADX INFO: renamed from: Aj.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0161p implements InterfaceC0151f {

    /* JADX INFO: renamed from: a */
    public static final C0161p f501a = new C0161p();

    @Override // p019Aj.InterfaceC0151f
    /* JADX INFO: renamed from: a */
    public final String mo329a(C4672e c4672e) {
        return InterfaceC0151f.a.m336a(this, c4672e);
    }

    @Override // p019Aj.InterfaceC0151f
    /* JADX INFO: renamed from: b */
    public final boolean mo330b(C4672e c4672e) {
        List<InterfaceC1157n0> listMo1855g = c4672e.mo1855g();
        C19981l.m26524f(listMo1855g, "getValueParameters(...)");
        List<InterfaceC1157n0> list = listMo1855g;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (InterfaceC1157n0 interfaceC1157n0 : list) {
            C19981l.m26522d(interfaceC1157n0);
            if (C19955d.m26447a(interfaceC1157n0) || interfaceC1157n0.mo1907t0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // p019Aj.InterfaceC0151f
    public final String getDescription() {
        return "should not have varargs or parameters with default values";
    }
}
