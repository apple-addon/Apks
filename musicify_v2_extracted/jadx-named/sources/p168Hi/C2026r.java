package p168Hi;

import ai.InterfaceC8527d;
import bi.C10083v;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1114J;
import p106Ei.InterfaceC1119O;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Hi.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2026r implements InterfaceC1119O {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC1114J> f6596a;

    /* JADX INFO: renamed from: b */
    public final String f6597b;

    /* JADX WARN: Multi-variable type inference failed */
    public C2026r(List<? extends InterfaceC1114J> list, String debugName) {
        C19981l.m26525g(debugName, "debugName");
        this.f6596a = list;
        this.f6597b = debugName;
        list.size();
        C10083v.m14433R0(list).size();
    }

    @Override // p106Ei.InterfaceC1119O
    /* JADX INFO: renamed from: a */
    public final boolean mo1826a(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        List<InterfaceC1114J> list = this.f6596a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!C1118N.m1832e((InterfaceC1114J) it.next(), fqName)) {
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
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC1114J> it = this.f6596a.iterator();
        while (it.hasNext()) {
            C1118N.m1830c(it.next(), fqName, arrayList);
        }
        return C10083v.m14426M0(arrayList);
    }

    @Override // p106Ei.InterfaceC1119O
    /* JADX INFO: renamed from: c */
    public final void mo1827c(C18164c fqName, ArrayList arrayList) {
        C19981l.m26525g(fqName, "fqName");
        Iterator<InterfaceC1114J> it = this.f6596a.iterator();
        while (it.hasNext()) {
            C1118N.m1830c(it.next(), fqName, arrayList);
        }
    }

    @Override // p106Ei.InterfaceC1114J
    /* JADX INFO: renamed from: s */
    public final Collection<C18164c> mo1825s(C18164c fqName, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(fqName, "fqName");
        HashSet hashSet = new HashSet();
        Iterator<InterfaceC1114J> it = this.f6596a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().mo1825s(fqName, interfaceC21233l));
        }
        return hashSet;
    }

    public final String toString() {
        return this.f6597b;
    }
}
