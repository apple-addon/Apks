package Vi;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Unit;
import p426uj.AbstractC6333z;
import p426uj.p0;

/* JADX INFO: renamed from: Vi.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2623u implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24336b;

    public /* synthetic */ C2623u(Object obj, int i10) {
        this.f24335a = i10;
        this.f24336b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f24335a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) this.f24336b, Q.f24269b);
                return Unit.f62964a;
            case 1:
                p426uj.d0 it = (p426uj.d0) obj;
                kotlin.jvm.internal.l.g(it, "it");
                if (it.b()) {
                    return "*";
                }
                AbstractC6333z type = it.getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                String strY = ((p130fj.q) this.f24336b).Y(type);
                if (it.c() == p0.INVARIANT) {
                    return strY;
                }
                return it.c() + ' ' + strY;
            default:
                p087dj.f it2 = (p087dj.f) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                sj.q.b bVar = (sj.q.b) this.f24336b;
                LinkedHashMap linkedHashMap = bVar.f75762b;
                Yi.m.a PARSER = Yi.m.f27225X;
                kotlin.jvm.internal.l.f(PARSER, "PARSER");
                byte[] bArr = (byte[]) linkedHashMap.get(it2);
                p388sj.q qVar = bVar.f75769i;
                Collection<Yi.m> collectionM = bArr != null ? Fj.t.M(Fj.p.w(new sj.q.b.a(PARSER, new ByteArrayInputStream(bArr), qVar))) : p042bi.x.f36258a;
                ArrayList arrayList = new ArrayList(collectionM.size());
                for (Yi.m mVar : collectionM) {
                    p348qj.E e10 = qVar.f75756b.f74469i;
                    kotlin.jvm.internal.l.d(mVar);
                    arrayList.add(e10.f(mVar));
                }
                qVar.k(it2, arrayList);
                return B3.h.h(arrayList);
        }
    }
}
