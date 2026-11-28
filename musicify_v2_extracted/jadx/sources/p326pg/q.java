package p326pg;

import Pg.b;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<T> implements b<Set<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Set<b<T>> f68597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Set<T> f68598b;

    public q() {
        throw null;
    }

    @Override // Pg.b
    public final Object get() {
        if (this.f68598b == null) {
            synchronized (this) {
                try {
                    if (this.f68598b == null) {
                        this.f68598b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            try {
                                Iterator<b<T>> it = this.f68597a.iterator();
                                while (it.hasNext()) {
                                    this.f68598b.add(it.next().get());
                                }
                                this.f68597a = null;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return Collections.unmodifiableSet(this.f68598b);
    }
}
