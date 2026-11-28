package Ri;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p503yi.C6951y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18444b;

    public /* synthetic */ x(Object obj, int i10) {
        this.f18443a = i10;
        this.f18444b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f18443a) {
            case 0:
                ((z) this.f18444b).f18448g.getClass();
                p042bi.x xVar = p042bi.x.f36258a;
                ArrayList arrayList = new ArrayList(p042bi.p.A(xVar, 10));
                Iterator<E> it = xVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Ui.t) it.next()).c());
                }
                return arrayList;
            default:
                C6951y.a aVar = (C6951y.a) this.f18444b;
                aVar.getClass();
                p445vi.l<Object>[] lVarArr = C6951y.a.f85801n;
                p445vi.l<Object> lVar = lVarArr[10];
                Object objInvoke = aVar.f85808i.invoke();
                kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
                p445vi.l<Object> lVar2 = lVarArr[12];
                Object objInvoke2 = aVar.f85810k.invoke();
                kotlin.jvm.internal.l.f(objInvoke2, "getValue(...)");
                return p042bi.v.u0((Collection) objInvoke2, (Collection) objInvoke);
        }
    }
}
