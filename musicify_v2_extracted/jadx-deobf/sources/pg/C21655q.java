package pg;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p331Pg.InterfaceC4662b;

/* JADX INFO: renamed from: pg.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21655q<T> implements InterfaceC4662b<Set<T>> {

    /* JADX INFO: renamed from: a */
    public volatile Set<InterfaceC4662b<T>> f70288a;

    /* JADX INFO: renamed from: b */
    public volatile Set<T> f70289b;

    public C21655q() {
        throw null;
    }

    @Override // p331Pg.InterfaceC4662b
    public final Object get() {
        if (this.f70289b == null) {
            synchronized (this) {
                try {
                    if (this.f70289b == null) {
                        this.f70289b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            try {
                                Iterator<InterfaceC4662b<T>> it = this.f70288a.iterator();
                                while (it.hasNext()) {
                                    this.f70289b.add(it.next().get());
                                }
                                this.f70288a = null;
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
        return Collections.unmodifiableSet(this.f70289b);
    }
}
