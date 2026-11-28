package Fi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p426uj.j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f4462b;

    public o() {
        throw null;
    }

    public o(g gVar, j0 j0Var) {
        this.f4461a = gVar;
        this.f4462b = j0Var;
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        if (((Boolean) this.f4462b.invoke(fqName)).booleanValue()) {
            return this.f4461a.c0(fqName);
        }
        return false;
    }

    @Override // Fi.g
    public final boolean isEmpty() {
        g gVar = this.f4461a;
        if ((gVar instanceof Collection) && ((Collection) gVar).isEmpty()) {
            return false;
        }
        Iterator<b> it = gVar.iterator();
        while (it.hasNext()) {
            p087dj.c cVarC = it.next().c();
            if (cVarC != null && ((Boolean) this.f4462b.invoke(cVarC)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<b> iterator() {
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.f4461a) {
            p087dj.c cVarC = bVar.c();
            if (cVarC != null && ((Boolean) this.f4462b.invoke(cVarC)).booleanValue()) {
                arrayList.add(bVar);
            }
        }
        return arrayList.iterator();
    }

    @Override // Fi.g
    public final b x(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        if (((Boolean) this.f4462b.invoke(fqName)).booleanValue()) {
            return this.f4461a.x(fqName);
        }
        return null;
    }
}
