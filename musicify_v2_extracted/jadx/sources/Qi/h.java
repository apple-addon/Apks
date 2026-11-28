package Qi;

import Ei.O;
import Ki.D;
import Ri.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f15905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.a<p087dj.c, z> f15906b;

    public h(c cVar) {
        this.f15905a = new i(cVar, k.a.f15916a, new p020ai.g(null));
        this.f15906b = cVar.f15874a.d();
    }

    @Override // Ei.O
    public final boolean a(p087dj.c fqName) {
        l.g(fqName, "fqName");
        this.f15905a.f15907a.f15875b.getClass();
        new D(fqName);
        return false;
    }

    @Override // Ei.J
    @InterfaceC2824d
    public final List<z> b(p087dj.c fqName) {
        l.g(fqName, "fqName");
        return Bd.c.l(d(fqName));
    }

    @Override // Ei.O
    public final void c(p087dj.c fqName, ArrayList arrayList) {
        l.g(fqName, "fqName");
        arrayList.add(d(fqName));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final z d(p087dj.c fqName) throws Throwable {
        this.f15905a.f15907a.f15875b.getClass();
        l.g(fqName, "fqName");
        g gVar = new g(this, new D(fqName));
        tj.c.b bVar = (tj.c.b) this.f15906b;
        bVar.getClass();
        V vInvoke = bVar.invoke(new tj.c.e(fqName, gVar));
        if (vInvoke != 0) {
            return (z) vInvoke;
        }
        tj.c.b.a(3);
        throw null;
    }

    @Override // Ei.J
    public final Collection s(p087dj.c fqName, p308oi.l lVar) {
        l.g(fqName, "fqName");
        List<p087dj.c> listInvoke = d(fqName).f18452x.invoke();
        if (listInvoke == null) {
            listInvoke = x.f36258a;
        }
        return listInvoke;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f15905a.f15907a.f15887o;
    }
}
