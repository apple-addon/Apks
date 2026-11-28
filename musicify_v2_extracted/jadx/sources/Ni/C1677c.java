package Ni;

import Ei.InterfaceC1072e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p190ij.C5079b;

/* JADX INFO: renamed from: Ni.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1677c extends AbstractC1675a<Fi.b> {
    public static List k(p190ij.g gVar) {
        if (!(gVar instanceof C5079b)) {
            return gVar instanceof p190ij.j ? Bd.c.l(((p190ij.j) gVar).f59908c.g()) : p042bi.x.f36258a;
        }
        Iterable iterable = (Iterable) ((C5079b) gVar).f59905a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            p042bi.s.D(k((p190ij.g) it.next()), arrayList);
        }
        return arrayList;
    }

    @Override // Ni.AbstractC1675a
    public final ArrayList a(Object obj, boolean z10) {
        Fi.b bVar = (Fi.b) obj;
        kotlin.jvm.internal.l.g(bVar, "<this>");
        Map<p087dj.f, p190ij.g<?>> mapA = bVar.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<p087dj.f, p190ij.g<?>> entry : mapA.entrySet()) {
            p042bi.s.D((!z10 || kotlin.jvm.internal.l.c(entry.getKey(), B.f13454b)) ? k(entry.getValue()) : p042bi.x.f36258a, arrayList);
        }
        return arrayList;
    }

    @Override // Ni.AbstractC1675a
    public final p087dj.c d(Fi.b bVar) {
        Fi.b bVar2 = bVar;
        kotlin.jvm.internal.l.g(bVar2, "<this>");
        return bVar2.c();
    }

    @Override // Ni.AbstractC1675a
    public final InterfaceC1072e e(Object obj) {
        Fi.b bVar = (Fi.b) obj;
        kotlin.jvm.internal.l.g(bVar, "<this>");
        InterfaceC1072e interfaceC1072eD = p232kj.d.d(bVar);
        kotlin.jvm.internal.l.d(interfaceC1072eD);
        return interfaceC1072eD;
    }

    @Override // Ni.AbstractC1675a
    public final Iterable<Fi.b> f(Fi.b bVar) {
        Fi.g annotations;
        Fi.b bVar2 = bVar;
        kotlin.jvm.internal.l.g(bVar2, "<this>");
        InterfaceC1072e interfaceC1072eD = p232kj.d.d(bVar2);
        return (interfaceC1072eD == null || (annotations = interfaceC1072eD.getAnnotations()) == null) ? p042bi.x.f36258a : annotations;
    }
}
