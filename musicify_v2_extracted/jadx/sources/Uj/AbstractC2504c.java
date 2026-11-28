package Uj;

import Uj.AbstractC2504c;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Uj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2504c<N extends AbstractC2504c<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22921a = AtomicReferenceFieldUpdater.newUpdater(AbstractC2504c.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22922b = AtomicReferenceFieldUpdater.newUpdater(AbstractC2504c.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC2504c(v vVar) {
        this._prev$volatile = vVar;
    }

    public final void b() {
        f22922b.set(this, null);
    }

    public final N c() {
        Object obj = f22921a.get(this);
        if (obj == C2503b.f22920a) {
            return null;
        }
        return (N) obj;
    }

    public abstract boolean d();

    public final void e() {
        AbstractC2504c abstractC2504cC;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22922b;
            AbstractC2504c abstractC2504c = (AbstractC2504c) atomicReferenceFieldUpdater.get(this);
            while (abstractC2504c != null && abstractC2504c.d()) {
                abstractC2504c = (AbstractC2504c) atomicReferenceFieldUpdater.get(abstractC2504c);
            }
            AbstractC2504c abstractC2504cC2 = c();
            kotlin.jvm.internal.l.d(abstractC2504cC2);
            while (abstractC2504cC2.d() && (abstractC2504cC = abstractC2504cC2.c()) != null) {
                abstractC2504cC2 = abstractC2504cC;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(abstractC2504cC2);
                AbstractC2504c abstractC2504c2 = ((AbstractC2504c) obj) == null ? null : abstractC2504c;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC2504cC2, obj, abstractC2504c2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(abstractC2504cC2) != obj) {
                    }
                }
            }
            if (abstractC2504c != null) {
                f22921a.set(abstractC2504c, abstractC2504cC2);
            }
            if (!abstractC2504cC2.d() || abstractC2504cC2.c() == null) {
                if (abstractC2504c == null || !abstractC2504c.d()) {
                    return;
                }
            }
        }
    }
}
