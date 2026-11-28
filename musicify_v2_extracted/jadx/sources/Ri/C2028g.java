package Ri;

import Ei.C1087u;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.a0;
import Ui.InterfaceC2500a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p348qj.C6251n;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Ri.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2028g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18384b;

    public /* synthetic */ C2028g(Object obj, int i10) {
        this.f18383a = i10;
        this.f18384b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f18383a) {
            case 0:
                C2030i c2030i = (C2030i) this.f18384b;
                p087dj.c cVarC = c2030i.c();
                InterfaceC2500a interfaceC2500a = c2030i.f18389b;
                if (cVarC == null) {
                    return wj.l.c(wj.k.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, interfaceC2500a.toString());
                }
                Qi.i iVar = c2030i.f18388a;
                InterfaceC1072e interfaceC1072eB = Di.d.b(cVarC, iVar.f15907a.f15887o.f6405d);
                if (interfaceC1072eB == null) {
                    Ki.t tVarP = interfaceC2500a.p();
                    Qi.c cVar = iVar.f15907a;
                    interfaceC1072eB = cVar.f15884k.d(tVarP);
                    if (interfaceC1072eB == null) {
                        interfaceC1072eB = C1087u.c(cVar.f15887o, new p087dj.b(cVarC.b(), cVarC.f56897a.f()), cVar.f15877d.c().l);
                    }
                }
                return interfaceC1072eB.m();
            default:
                sj.j.c cVar2 = (sj.j.c) this.f18384b;
                cVar2.getClass();
                HashSet hashSet = new HashSet();
                p388sj.j jVar = p388sj.j.this;
                Iterator<AbstractC6333z> it = jVar.f75722H.b().iterator();
                while (it.hasNext()) {
                    for (InterfaceC1078k interfaceC1078k : nj.o.a.a(it.next().l(), null, 3)) {
                        if ((interfaceC1078k instanceof a0) || (interfaceC1078k instanceof Ei.U)) {
                            hashSet.add(((InterfaceC1069b) interfaceC1078k).getName());
                        }
                    }
                }
                Yi.b bVar = jVar.f75733e;
                List<Yi.h> list = bVar.f27041Q;
                kotlin.jvm.internal.l.f(list, "getFunctionList(...)");
                Iterator<T> it2 = list.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    C6251n c6251n = jVar.f75739x;
                    if (!zHasNext) {
                        List<Yi.m> list2 = bVar.f27042T;
                        kotlin.jvm.internal.l.f(list2, "getPropertyList(...)");
                        Iterator<T> it3 = list2.iterator();
                        while (it3.hasNext()) {
                            hashSet.add(p348qj.F.b(c6251n.f74462b, ((Yi.m) it3.next()).f27237f));
                        }
                        return p042bi.L.u(hashSet, hashSet);
                    }
                    hashSet.add(p348qj.F.b(c6251n.f74462b, ((Yi.h) it2.next()).f27173f));
                }
                break;
        }
    }
}
