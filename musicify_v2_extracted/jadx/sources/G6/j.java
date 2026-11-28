package G6;

import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Dh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D6.a<?> f5065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E6.a f5066b;

    public j(D6.a<?> aVar, E6.a aVar2) {
        this.f5065a = aVar;
        this.f5066b = aVar2;
    }

    @Override // Dh.a
    public final void run() throws Exception {
        this.f5065a.p();
        D6.a<?> aVar = this.f5065a;
        E6.a aVar2 = this.f5066b;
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
