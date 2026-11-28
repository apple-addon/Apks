package Ei;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3417a;

    public M(ArrayList arrayList) {
        this.f3417a = arrayList;
    }

    @Override // Ei.O
    public final boolean a(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        ArrayList arrayList = this.f3417a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.c(((I) it.next()).c(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // Ei.J
    @InterfaceC2824d
    public final List<I> b(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        ArrayList arrayList = this.f3417a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (kotlin.jvm.internal.l.c(((I) obj).c(), fqName)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Override // Ei.O
    public final void c(p087dj.c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        for (Object obj : this.f3417a) {
            if (kotlin.jvm.internal.l.c(((I) obj).c(), fqName)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // Ei.J
    public final Collection<p087dj.c> s(p087dj.c fqName, p308oi.l<? super p087dj.f, Boolean> lVar) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return Fj.t.M(new Fj.e(Fj.t.H(p042bi.v.Q(this.f3417a), K.f3414a), true, new L(fqName, 0)));
    }
}
