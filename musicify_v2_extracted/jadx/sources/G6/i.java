package G6;

import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Dh.e<Ah.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D6.a<?> f5063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E6.a f5064b;

    public i(D6.a<?> aVar, E6.a aVar2) {
        this.f5063a = aVar;
        this.f5064b = aVar2;
    }

    @Override // Dh.e
    public final void accept(Ah.b bVar) throws Throwable {
        this.f5063a.p();
        this.f5063a.s(bVar);
        E6.a aVar = this.f5064b;
        D6.a<?> aVar2 = this.f5063a;
        synchronized (aVar) {
            if (!((HashSet) aVar.f3198a).contains(aVar2)) {
                ((HashSet) aVar.f3198a).add(aVar2);
            }
        }
    }
}
