package Vi;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Unit;

/* JADX INFO: renamed from: Vi.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2622t implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24334b;

    public /* synthetic */ C2622t(Object obj, int i10) {
        this.f24333a = i10;
        this.f24334b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f24333a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) this.f24334b, Q.f24269b);
                return Unit.f62964a;
            default:
                p087dj.f it = (p087dj.f) obj;
                kotlin.jvm.internal.l.g(it, "it");
                sj.q.b bVar = (sj.q.b) this.f24334b;
                LinkedHashMap linkedHashMap = bVar.f75761a;
                Yi.h.a PARSER = Yi.h.f27161X;
                kotlin.jvm.internal.l.f(PARSER, "PARSER");
                byte[] bArr = (byte[]) linkedHashMap.get(it);
                p388sj.q qVar = bVar.f75769i;
                Collection<Yi.h> collectionM = bArr != null ? Fj.t.M(Fj.p.w(new sj.q.b.a(PARSER, new ByteArrayInputStream(bArr), qVar))) : p042bi.x.f36258a;
                ArrayList arrayList = new ArrayList(collectionM.size());
                for (Yi.h hVar : collectionM) {
                    p348qj.E e10 = qVar.f75756b.f74469i;
                    kotlin.jvm.internal.l.d(hVar);
                    p388sj.v vVarE = e10.e(hVar);
                    if (!qVar.r(vVarE)) {
                        vVarE = null;
                    }
                    if (vVarE != null) {
                        arrayList.add(vVarE);
                    }
                }
                qVar.j(it, arrayList);
                return B3.h.h(arrayList);
        }
    }
}
