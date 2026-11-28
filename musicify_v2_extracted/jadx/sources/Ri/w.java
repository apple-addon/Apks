package Ri;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import p503yi.AbstractC6943p;
import p503yi.C6951y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18442b;

    public /* synthetic */ w(Object obj, int i10) {
        this.f18441a = i10;
        this.f18442b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f18441a) {
            case 0:
                z zVar = (z) this.f18442b;
                zVar.f18449h.f15907a.l.a(zVar.f6418e.f56897a.f56900a);
                ArrayList arrayList = new ArrayList();
                p042bi.w wVar = p042bi.w.f36257a;
                while (wVar.hasNext()) {
                    String str = (String) wVar.next();
                    p087dj.c cVar = new p087dj.c(p249lj.b.c(str).f64547a.replace('/', '.'));
                    Wi.u uVarA = Wi.t.a(zVar.f18449h.f15907a.f15876c, new p087dj.b(cVar.b(), cVar.f56897a.f()), zVar.f18450j);
                    Pair pair = uVarA != null ? new Pair(str, uVarA) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return p042bi.H.y(arrayList);
            default:
                C6951y.a aVar = (C6951y.a) this.f18442b;
                Collection<AbstractC6943p<?>> collectionA = aVar.a();
                p445vi.l<Object> lVar = C6951y.a.f85801n[11];
                Object objInvoke = aVar.f85809j.invoke();
                kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
                return p042bi.v.u0((Collection) objInvoke, collectionA);
        }
    }
}
