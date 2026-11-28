package Ni;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p348qj.C6249l;
import p348qj.C6251n;
import p503yi.a0;
import p503yi.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13552b;

    public /* synthetic */ y(Object obj, int i10) {
        this.f13551a = i10;
        this.f13552b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f13551a) {
            case 0:
                p064ci.b bVarI = Bd.c.i();
                z zVar = (z) this.f13552b;
                bVarI.add(zVar.f13553a.getDescription());
                F f10 = zVar.f13554b;
                if (f10 != null) {
                    bVarI.add("under-migration:" + f10.getDescription());
                }
                for (Map.Entry<p087dj.c, F> entry : zVar.f13555c.entrySet()) {
                    bVarI.add("@" + entry.getKey() + ':' + entry.getValue().getDescription());
                }
                return (String[]) Bd.c.d(bVarI).toArray(new String[0]);
            case 1:
                p388sj.j jVar = (p388sj.j) this.f13552b;
                jVar.getClass();
                Ei.B b10 = Ei.B.SEALED;
                p042bi.x xVar = p042bi.x.f36258a;
                Ei.B b11 = jVar.f75737j;
                if (b11 != b10) {
                    return xVar;
                }
                List<Integer> list = jVar.f75733e.f27045W;
                kotlin.jvm.internal.l.d(list);
                if (list.isEmpty()) {
                    if (b11 != b10) {
                        return xVar;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    InterfaceC1078k interfaceC1078k = jVar.f75725Q;
                    if (interfaceC1078k instanceof Ei.I) {
                        p151gj.b.h1(jVar, linkedHashSet, ((Ei.I) interfaceC1078k).l(), false);
                    }
                    p288nj.l lVarS = jVar.S();
                    kotlin.jvm.internal.l.f(lVarS, "getUnsubstitutedInnerClassesScope(...)");
                    p151gj.b.h1(jVar, linkedHashSet, lVarS, true);
                    return p042bi.v.E0(linkedHashSet, new p151gj.a());
                }
                ArrayList arrayList = new ArrayList();
                for (Integer num : list) {
                    C6251n c6251n = jVar.f75739x;
                    C6249l c6249l = c6251n.f74461a;
                    kotlin.jvm.internal.l.d(num);
                    InterfaceC1072e interfaceC1072eB = c6249l.b(p348qj.F.a(c6251n.f74462b, num.intValue()));
                    if (interfaceC1072eB != null) {
                        arrayList.add(interfaceC1072eB);
                    }
                }
                return arrayList;
            default:
                return b0.a((a0.b) this.f13552b, true);
        }
    }
}
