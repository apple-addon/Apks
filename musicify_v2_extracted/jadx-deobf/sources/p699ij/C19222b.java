package p699ij;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p106Ei.InterfaceC1108D;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: ij.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19222b extends AbstractC19227g<List<? extends AbstractC19227g<?>>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<InterfaceC1108D, AbstractC23607z> f61470b;

    /* JADX WARN: Multi-variable type inference failed */
    public C19222b(List<? extends AbstractC19227g<?>> list, InterfaceC21233l<? super InterfaceC1108D, ? extends AbstractC23607z> interfaceC21233l) {
        super(list);
        this.f61470b = interfaceC21233l;
    }

    @Override // p699ij.AbstractC19227g
    /* JADX INFO: renamed from: a */
    public final AbstractC23607z mo25599a(InterfaceC1108D module) {
        C19981l.m26525g(module, "module");
        AbstractC23607z abstractC23607zInvoke = this.f61470b.invoke(module);
        if (!AbstractC0422m.m770z(abstractC23607zInvoke) && !AbstractC0422m.m760G(abstractC23607zInvoke) && !AbstractC0422m.m756C(abstractC23607zInvoke, C0428s.a.f1504W.f58406a) && !AbstractC0422m.m756C(abstractC23607zInvoke, C0428s.a.f1505X.f58406a) && !AbstractC0422m.m756C(abstractC23607zInvoke, C0428s.a.f1506Y.f58406a)) {
            AbstractC0422m.m756C(abstractC23607zInvoke, C0428s.a.f1507Z.f58406a);
        }
        return abstractC23607zInvoke;
    }
}
