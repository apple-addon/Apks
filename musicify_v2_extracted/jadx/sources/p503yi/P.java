package p503yi;

import Bf.d;
import Ei.D;
import Hi.C1221u;
import Ji.f;
import Ji.j;
import Ki.C1633f;
import Wi.m;
import Wi.t;
import Wi.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p042bi.v;
import p042bi.x;
import p087dj.b;
import p087dj.c;
import p242la.C5335f0;
import p308oi.a;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.a f85671a;

    public P(U.a aVar) {
        this.f85671a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // p308oi.a
    public final Object invoke() {
        ?? L5;
        U.a aVar = this.f85671a;
        aVar.getClass();
        l<Object> lVar = U.a.f85679g[0];
        f fVar = (f) aVar.f85680c.invoke();
        if (fVar == null) {
            return nj.l.b.f66134b;
        }
        l<Object> lVar2 = E.a.f85648b[0];
        Object objInvoke = aVar.f85649a.invoke();
        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
        Ji.a aVar2 = ((j) objInvoke).f9419b;
        ConcurrentHashMap<b, p288nj.l> concurrentHashMap = aVar2.f9408c;
        Class<?> cls = fVar.f9412a;
        b bVarA = C1633f.a(cls);
        p288nj.l lVar3 = concurrentHashMap.get(bVarA);
        if (lVar3 == null) {
            b bVarA2 = C1633f.a(cls);
            Xi.a aVar3 = fVar.f9413b;
            Xi.a.EnumC0281a enumC0281a = aVar3.f26433a;
            Xi.a.EnumC0281a enumC0281a2 = Xi.a.EnumC0281a.MULTIFILE_CLASS;
            m mVar = aVar2.f9406a;
            if (enumC0281a == enumC0281a2) {
                String[] strArr = enumC0281a == enumC0281a2 ? aVar3.f26435c : null;
                List listD = strArr != null ? C5335f0.d(strArr) : null;
                if (listD == null) {
                    listD = x.f36258a;
                }
                L5 = new ArrayList();
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    c cVar = new c(p249lj.b.c((String) it.next()).f64547a.replace('/', '.'));
                    u uVarA = t.a(aVar2.f9407b, new b(cVar.b(), cVar.f56897a.f()), d.d(mVar.c().f74443c));
                    if (uVarA != null) {
                        L5.add(uVarA);
                    }
                }
            } else {
                L5 = Bd.c.l(fVar);
            }
            D d10 = mVar.c().f74442b;
            c cVar2 = bVarA2.f56893a;
            C1221u c1221u = new C1221u(d10, cVar2);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((Iterable) L5).iterator();
            while (it2.hasNext()) {
                p388sj.t tVarA = mVar.a(c1221u, (u) it2.next());
                if (tVarA != null) {
                    arrayList.add(tVarA);
                }
            }
            p288nj.l lVarA = nj.b.a.a("package " + cVar2 + " (" + fVar + ')', v.M0(arrayList));
            p288nj.l lVarPutIfAbsent = concurrentHashMap.putIfAbsent(bVarA, lVarA);
            lVar3 = lVarPutIfAbsent == null ? lVarA : lVarPutIfAbsent;
        }
        kotlin.jvm.internal.l.f(lVar3, "getOrPut(...)");
        return lVar3;
    }
}
