package Ri;

import Ei.g0;
import Ei.k0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p348qj.C6247j;
import p503yi.AbstractC6943p;
import p503yi.f0;

/* JADX INFO: renamed from: Ri.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2034m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18403b;

    public /* synthetic */ C2034m(Object obj, int i10) {
        this.f18402a = i10;
        this.f18403b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f18402a) {
            case 0:
                return k0.g((C2035n) this.f18403b);
            case 1:
                Set setKeySet = ((p348qj.p) this.f18403b).f74472j.f74391d.keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setKeySet) {
                    p087dj.b bVar = (p087dj.b) obj;
                    if (!bVar.g() && !C6247j.f74435c.contains(bVar)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((p087dj.b) it.next()).f());
                }
                return arrayList2;
            default:
                AbstractC6943p abstractC6943p = (AbstractC6943p) this.f18403b;
                List<g0> typeParameters = abstractC6943p.r().getTypeParameters();
                kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
                List<g0> list = typeParameters;
                ArrayList arrayList3 = new ArrayList(p042bi.p.A(list, 10));
                for (g0 g0Var : list) {
                    kotlin.jvm.internal.l.d(g0Var);
                    arrayList3.add(new f0(abstractC6943p, g0Var));
                }
                return arrayList3;
        }
    }
}
