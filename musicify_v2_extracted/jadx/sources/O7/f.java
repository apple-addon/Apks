package O7;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Dh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f14787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f14788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f14789c;

    public /* synthetic */ f(g gVar, AtomicInteger atomicInteger, List list) {
        this.f14787a = gVar;
        this.f14788b = atomicInteger;
        this.f14789c = list;
    }

    @Override // Dh.a
    public final void run() {
        g gVar = this.f14787a;
        gVar.getClass();
        if (this.f14788b.decrementAndGet() <= 0) {
            p080dc.c.c(new a("REPAIRED " + this.f14789c.size() + " artwork instances"));
            gVar.f14794d = 4;
            gVar.f14795e.c(new d(4));
        }
    }
}
