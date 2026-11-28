package Ri;

import Ei.InterfaceC1072e;
import java.util.Collection;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S extends Dj.a.b<InterfaceC1072e, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2035n f18359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set<Object> f18360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p288nj.l, Collection<Object>> f18361c;

    public S(C2035n c2035n, Set set, p308oi.l lVar) {
        this.f18359a = c2035n;
        this.f18360b = set;
        this.f18361c = lVar;
    }

    @Override // Dj.a.d
    public final /* bridge */ /* synthetic */ Object a() {
        return Unit.f62964a;
    }

    @Override // Dj.a.d
    public final boolean c(Object obj) {
        InterfaceC1072e current = (InterfaceC1072e) obj;
        kotlin.jvm.internal.l.g(current, "current");
        if (current == this.f18359a) {
            return true;
        }
        p288nj.l lVarJ0 = current.j0();
        kotlin.jvm.internal.l.f(lVarJ0, "getStaticScope(...)");
        if (!(lVarJ0 instanceof U)) {
            return true;
        }
        this.f18360b.addAll(this.f18361c.invoke(lVarJ0));
        return false;
    }
}
