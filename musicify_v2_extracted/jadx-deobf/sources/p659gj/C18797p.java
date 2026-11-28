package p659gj;

import bi.C10083v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.jvm.internal.C19981l;
import p000A.C0003d;
import p000A.C0004e;
import p085Dj.C0908e;
import p106Ei.InterfaceC1130a;
import p456Vi.C7227G;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: gj.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18797p {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <H> Collection<H> m25046a(Collection<? extends H> collection, InterfaceC21233l<? super H, ? extends InterfaceC1130a> interfaceC21233l) {
        C19981l.m26525g(collection, "<this>");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        C0908e c0908e = new C0908e();
        while (!linkedList.isEmpty()) {
            Object objM14446b0 = C10083v.m14446b0(linkedList);
            C0908e c0908e2 = new C0908e();
            ArrayList<C0003d.d> arrayListM24960g = C18793l.m24960g(objM14446b0, linkedList, interfaceC21233l, new C7227G(c0908e2, 2));
            if (arrayListM24960g.size() == 1 && c0908e2.isEmpty()) {
                Object objM14469y0 = C10083v.m14469y0(arrayListM24960g);
                C19981l.m26524f(objM14469y0, "single(...)");
                c0908e.add(objM14469y0);
            } else {
                C0004e c0004e = (Object) C18793l.m24968s(arrayListM24960g, interfaceC21233l);
                InterfaceC1130a interfaceC1130aInvoke = interfaceC21233l.invoke(c0004e);
                for (C0003d.d dVar : arrayListM24960g) {
                    C19981l.m26522d(dVar);
                    if (!C18793l.m24963k(interfaceC1130aInvoke, interfaceC21233l.invoke(dVar))) {
                        c0908e2.add(dVar);
                    }
                }
                if (!c0908e2.isEmpty()) {
                    c0908e.addAll(c0908e2);
                }
                c0908e.add(c0004e);
            }
        }
        return c0908e;
    }
}
