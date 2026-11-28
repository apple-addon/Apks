package Vi;

import Ei.g0;
import J3.C1330c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p426uj.AbstractC6333z;
import p426uj.o0;

/* JADX INFO: renamed from: Vi.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2606c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24300b;

    public /* synthetic */ C2606c(Object obj, int i10) {
        this.f24299a = i10;
        this.f24300b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        p426uj.Y yP0;
        AbstractC2607d.a aVar;
        switch (this.f24299a) {
            case 0:
                vj.r rVar = vj.r.f77928a;
                AbstractC2607d.a it = (AbstractC2607d.a) obj;
                kotlin.jvm.internal.l.g(it, "it");
                AbstractC2607d abstractC2607d = (AbstractC2607d) this.f24300b;
                boolean z10 = ((a0) abstractC2607d).f24295e;
                p484xj.f receiver = it.f24302a;
                if (z10 && receiver != null) {
                    kotlin.jvm.internal.l.g(receiver, "$receiver");
                    if (!(receiver instanceof AbstractC6333z)) {
                        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb2.append(receiver);
                        sb2.append(", ");
                        throw new IllegalArgumentException(C1330c.c(kotlin.jvm.internal.G.f62970a, receiver.getClass(), sb2).toString());
                    }
                    if (receiver instanceof Si.i) {
                        return null;
                    }
                }
                if (receiver == null || (yP0 = rVar.p0(receiver)) == null) {
                    return null;
                }
                if (!(yP0 instanceof p426uj.Y)) {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(yP0);
                    sb3.append(", ");
                    throw new IllegalArgumentException(C1330c.c(kotlin.jvm.internal.G.f62970a, yP0.getClass(), sb3).toString());
                }
                List<g0> parameters = yP0.getParameters();
                kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
                List<g0> list = parameters;
                kotlin.jvm.internal.l.g(receiver, "$receiver");
                if (!(receiver instanceof AbstractC6333z)) {
                    StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb4.append(receiver);
                    sb4.append(", ");
                    throw new IllegalArgumentException(C1330c.c(kotlin.jvm.internal.G.f62970a, receiver.getClass(), sb4).toString());
                }
                List<p426uj.d0> listY = ((AbstractC6333z) receiver).y();
                Iterator<T> it2 = list.iterator();
                Iterator<T> it3 = listY.iterator();
                ArrayList arrayList = new ArrayList(Math.min(p042bi.p.A(list, 10), p042bi.p.A(listY, 10)));
                while (it2.hasNext() && it3.hasNext()) {
                    p484xj.l lVar = (p484xj.l) it2.next();
                    o0 o0VarO = vj.b.a.o(rVar, (p484xj.j) it3.next());
                    Ni.x xVar = it.f24303b;
                    if (o0VarO == null) {
                        aVar = new AbstractC2607d.a(null, xVar, lVar);
                    } else {
                        abstractC2607d.getClass();
                        aVar = new AbstractC2607d.a(o0VarO, ((a0) abstractC2607d).e().b(xVar, o0VarO.getAnnotations()), lVar);
                    }
                    arrayList.add(aVar);
                }
                return arrayList;
            default:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                Y0.g.a(record, (Y0.e) this.f24300b);
                return Unit.f62964a;
        }
    }
}
