package Hi;

import Ei.InterfaceC1088v;
import java.util.Collection;
import java.util.Iterator;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p308oi.a<Collection<InterfaceC1088v>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f6331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f6332b;

    public B(D d10, k0 k0Var) {
        this.f6332b = d10;
        this.f6331a = k0Var;
    }

    @Override // p308oi.a
    public final Collection<InterfaceC1088v> invoke() {
        Dj.d dVar = new Dj.d();
        Iterator<? extends InterfaceC1088v> it = this.f6332b.k().iterator();
        while (it.hasNext()) {
            dVar.add(it.next().b(this.f6331a));
        }
        return dVar;
    }
}
