package p436Uj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C19981l;
import p436Uj.AbstractC6876c;

/* JADX INFO: renamed from: Uj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6876c<N extends AbstractC6876c<N>> {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23213a = AtomicReferenceFieldUpdater.newUpdater(AbstractC6876c.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23214b = AtomicReferenceFieldUpdater.newUpdater(AbstractC6876c.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC6876c(AbstractC6895v abstractC6895v) {
        this._prev$volatile = abstractC6895v;
    }

    /* JADX INFO: renamed from: b */
    public final void m9245b() {
        f23214b.set(this, null);
    }

    /* JADX INFO: renamed from: c */
    public final N m9246c() {
        Object obj = f23213a.get(this);
        if (obj == C6875b.f23212a) {
            return null;
        }
        return (N) obj;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo9247d();

    /* JADX INFO: renamed from: e */
    public final void m9248e() {
        AbstractC6876c abstractC6876cM9246c;
        if (m9246c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23214b;
            AbstractC6876c abstractC6876c = (AbstractC6876c) atomicReferenceFieldUpdater.get(this);
            while (abstractC6876c != null && abstractC6876c.mo9247d()) {
                abstractC6876c = (AbstractC6876c) atomicReferenceFieldUpdater.get(abstractC6876c);
            }
            AbstractC6876c abstractC6876cM9246c2 = m9246c();
            C19981l.m26522d(abstractC6876cM9246c2);
            while (abstractC6876cM9246c2.mo9247d() && (abstractC6876cM9246c = abstractC6876cM9246c2.m9246c()) != null) {
                abstractC6876cM9246c2 = abstractC6876cM9246c;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(abstractC6876cM9246c2);
                AbstractC6876c abstractC6876c2 = ((AbstractC6876c) obj) == null ? null : abstractC6876c;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC6876cM9246c2, obj, abstractC6876c2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(abstractC6876cM9246c2) != obj) {
                    }
                }
            }
            if (abstractC6876c != null) {
                f23213a.set(abstractC6876c, abstractC6876cM9246c2);
            }
            if (!abstractC6876cM9246c2.mo9247d() || abstractC6876cM9246c2.m9246c() == null) {
                if (abstractC6876c == null || !abstractC6876c.mo9247d()) {
                    return;
                }
            }
        }
    }
}
