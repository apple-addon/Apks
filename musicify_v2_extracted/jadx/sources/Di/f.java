package Di;

import Ei.D;
import Ei.I;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f2919a = new f();

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        D module = (D) obj;
        g.a aVar = g.f2920d;
        kotlin.jvm.internal.l.g(module, "module");
        List<I> listF0 = module.o0(g.f2922f).f0();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listF0) {
            if (obj2 instanceof Bi.c) {
                arrayList.add(obj2);
            }
        }
        return (Bi.c) p042bi.v.b0(arrayList);
    }
}
