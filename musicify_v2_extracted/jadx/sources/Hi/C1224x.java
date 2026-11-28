package Hi;

import Ei.InterfaceC1078k;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: renamed from: Hi.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1224x implements p308oi.a<Collection<InterfaceC1078k>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1226z.a f6539a;

    public C1224x(C1226z.a aVar) {
        this.f6539a = aVar;
    }

    @Override // p308oi.a
    public final Collection<InterfaceC1078k> invoke() {
        C1226z.a aVar = this.f6539a;
        aVar.getClass();
        HashSet hashSet = new HashSet();
        for (p087dj.f fVar : aVar.f6548e.f6543j.invoke()) {
            Mi.c cVar = Mi.c.FOR_NON_TRACKED_SCOPE;
            hashSet.addAll(aVar.f(fVar, cVar));
            hashSet.addAll(aVar.b(fVar, cVar));
        }
        return hashSet;
    }
}
