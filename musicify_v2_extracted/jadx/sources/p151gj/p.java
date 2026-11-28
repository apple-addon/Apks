package p151gj;

import A.d;
import Dj.e;
import Ei.InterfaceC1068a;
import Vi.G;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import p042bi.v;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <H> Collection<H> a(Collection<? extends H> collection, l<? super H, ? extends InterfaceC1068a> lVar) {
        kotlin.jvm.internal.l.g(collection, "<this>");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        e eVar = new e();
        while (!linkedList.isEmpty()) {
            Object objB0 = v.b0(linkedList);
            e eVar2 = new e();
            ArrayList<d.C0001d> arrayListG = l.g(objB0, linkedList, lVar, new G(eVar2, 2));
            if (arrayListG.size() == 1 && eVar2.isEmpty()) {
                Object objY0 = v.y0(arrayListG);
                kotlin.jvm.internal.l.f(objY0, "single(...)");
                eVar.add(objY0);
            } else {
                A.e eVar3 = (Object) l.s(arrayListG, lVar);
                InterfaceC1068a interfaceC1068aInvoke = lVar.invoke(eVar3);
                for (d.C0001d c0001d : arrayListG) {
                    kotlin.jvm.internal.l.d(c0001d);
                    if (!l.k(interfaceC1068aInvoke, lVar.invoke(c0001d))) {
                        eVar2.add(c0001d);
                    }
                }
                if (!eVar2.isEmpty()) {
                    eVar.addAll(eVar2);
                }
                eVar.add(eVar3);
            }
        }
        return eVar;
    }
}
