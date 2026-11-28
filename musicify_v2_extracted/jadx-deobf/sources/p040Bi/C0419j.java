package p040Bi;

import bi.C10083v;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p375Ri.C5479v;
import p803oi.InterfaceC21222a;
import p980yi.AbstractC25488p;
import p980yi.C25489p0;
import vi.InterfaceC23822k;

/* JADX INFO: renamed from: Bi.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0419j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1443a;

    /* JADX INFO: renamed from: b */
    public final Object f1444b;

    public /* synthetic */ C0419j(Object obj, int i10) {
        this.f1443a = i10;
        this.f1444b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10 = false;
        Object obj = this.f1444b;
        switch (this.f1443a) {
            case 0:
                AbstractC0422m abstractC0422m = (AbstractC0422m) obj;
                return Arrays.asList(abstractC0422m.m780l().mo1817o0(C0428s.f1476l), abstractC0422m.m780l().mo1817o0(C0428s.f1478n), abstractC0422m.m780l().mo1817o0(C0428s.f1479o), abstractC0422m.m780l().mo1817o0(C0428s.f1477m));
            case 1:
                return C10083v.m14433R0(((C5479v) obj).f18674o.mo5254t());
            default:
                List<InterfaceC23822k> parameters = ((AbstractC25488p) obj).getParameters();
                if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                    Iterator<T> it = parameters.iterator();
                    while (it.hasNext()) {
                        if (C25489p0.m31629h(((InterfaceC23822k) it.next()).getType())) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
