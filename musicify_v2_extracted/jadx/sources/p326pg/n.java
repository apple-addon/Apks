package p326pg;

import Mg.b;
import Mg.c;
import Mg.d;
import com.google.firebase.messaging.k;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p345qg.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f68591a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f68592b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f68593c;

    public n(p pVar) {
        this.f68593c = pVar;
    }

    @Override // Mg.d
    public final synchronized void a(b bVar) {
        bVar.getClass();
        if (this.f68591a.containsKey(p229kg.b.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f68591a.get(p229kg.b.class);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.f68591a.remove(p229kg.b.class);
            }
        }
    }

    @Override // Mg.d
    public final synchronized void b(Executor executor, b bVar) {
        try {
            executor.getClass();
            if (!this.f68591a.containsKey(p229kg.b.class)) {
                this.f68591a.put(p229kg.b.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f68591a.get(p229kg.b.class)).put(bVar, executor);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // Mg.d
    public final void c(k kVar) {
        b(this.f68593c, kVar);
    }
}
