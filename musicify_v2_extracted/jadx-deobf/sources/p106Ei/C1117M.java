package p106Ei;

import ai.InterfaceC8527d;
import bi.C10083v;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1456e;
import p128Fj.C1471t;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ei.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1117M implements InterfaceC1119O {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3425a;

    public C1117M(ArrayList arrayList) {
        this.f3425a = arrayList;
    }

    @Override // p106Ei.InterfaceC1119O
    /* JADX INFO: renamed from: a */
    public final boolean mo1826a(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        ArrayList arrayList = this.f3425a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (C19981l.m26521c(((InterfaceC1113I) it.next()).mo1823c(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p106Ei.InterfaceC1114J
    @InterfaceC8527d
    /* JADX INFO: renamed from: b */
    public final List<InterfaceC1113I> mo1824b(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        ArrayList arrayList = this.f3425a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (C19981l.m26521c(((InterfaceC1113I) obj).mo1823c(), fqName)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Override // p106Ei.InterfaceC1119O
    /* JADX INFO: renamed from: c */
    public final void mo1827c(C18164c fqName, ArrayList arrayList) {
        C19981l.m26525g(fqName, "fqName");
        for (Object obj : this.f3425a) {
            if (C19981l.m26521c(((InterfaceC1113I) obj).mo1823c(), fqName)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // p106Ei.InterfaceC1114J
    /* JADX INFO: renamed from: s */
    public final Collection<C18164c> mo1825s(C18164c fqName, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(fqName, "fqName");
        return C1471t.m2521M(new C1456e(C1471t.m2516H(C10083v.m14430Q(this.f3425a), C1115K.f3422a), true, new C1116L(fqName, 0)));
    }
}
