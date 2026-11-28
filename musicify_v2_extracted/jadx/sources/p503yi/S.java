package p503yi;

import Ji.f;
import Yi.k;
import kotlin.Pair;
import p020ai.u;
import p065cj.h;
import p109ej.j;
import p308oi.a;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.a f85674a;

    public S(U.a aVar) {
        this.f85674a = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() throws j {
        Xi.a aVar;
        String[] strArr;
        String[] strArr2;
        U.a aVar2 = this.f85674a;
        aVar2.getClass();
        l<Object> lVar = U.a.f85679g[0];
        f fVar = (f) aVar2.f85680c.invoke();
        if (fVar == null || (aVar = fVar.f9413b) == null || (strArr = aVar.f26435c) == null || (strArr2 = aVar.f26437e) == null) {
            return null;
        }
        Pair<p065cj.f, k> pairH = h.h(strArr, strArr2);
        return new u(pairH.component1(), pairH.component2(), aVar.f26434b);
    }
}
