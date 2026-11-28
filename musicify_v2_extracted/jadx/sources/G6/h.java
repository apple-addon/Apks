package G6;

import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Dh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D6.a<?> f5061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E6.a f5062b;

    public h(D6.a<?> aVar, E6.a aVar2) {
        this.f5061a = aVar;
        this.f5062b = aVar2;
    }

    @Override // Dh.a
    public final void run() throws Exception {
        this.f5061a.p();
        D6.a<?> aVar = this.f5061a;
        E6.a aVar2 = this.f5062b;
        synchronized (aVar2) {
            HashSet hashSet = (HashSet) aVar2.f3198a;
            if (hashSet.contains(aVar)) {
                hashSet.remove(aVar);
            }
            aVar.p();
            synchronized (aVar2) {
                ((HashSet) aVar2.f3198a).size();
            }
        }
    }
}
