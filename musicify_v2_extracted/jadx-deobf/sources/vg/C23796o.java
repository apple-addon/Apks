package vg;

import java.util.Arrays;
import p082Dg.C0860d;
import p452Ve.AbstractC7201k;
import p452Ve.C7204n;
import p452Ve.InterfaceC7200j;

/* JADX INFO: renamed from: vg.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23796o implements InterfaceC7200j<C0860d, Void> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CallableC23797p f79588a;

    public C23796o(CallableC23797p callableC23797p, String str) {
        this.f79588a = callableC23797p;
    }

    @Override // p452Ve.InterfaceC7200j
    /* JADX INFO: renamed from: a */
    public final AbstractC7201k<Void> mo1523a(C0860d c0860d) throws Exception {
        if (c0860d == null) {
            return C7204n.m9693e(null);
        }
        C23802u c23802u = this.f79588a.f79593e;
        return C7204n.m9694f(Arrays.asList(C23802u.m30161a(c23802u), c23802u.f79612m.m30144f(null, c23802u.f79604e.f84182a)));
    }
}
