package Nj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Nj.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1731w0 extends Uj.m implements InterfaceC1688a0, InterfaceC1712m0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1733x0 f13664d;

    @Override // Nj.InterfaceC1712m0
    public final B0 b() {
        return null;
    }

    @Override // Nj.InterfaceC1688a0
    public final void dispose() {
        C1733x0 c1733x0H = h();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1733x0.f13666a;
            Object obj = atomicReferenceFieldUpdater.get(c1733x0H);
            if (obj instanceof AbstractC1731w0) {
                if (obj != this) {
                    return;
                }
                C1694d0 c1694d0 = y0.f13685g;
                while (!atomicReferenceFieldUpdater.compareAndSet(c1733x0H, obj, c1694d0)) {
                    if (atomicReferenceFieldUpdater.get(c1733x0H) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof InterfaceC1712m0) || ((InterfaceC1712m0) obj).b() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Uj.m.f22943a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof Uj.s) {
                    Uj.m mVar = ((Uj.s) obj2).f22959a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                Uj.m mVar2 = (Uj.m) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = Uj.m.f22945c;
                Uj.s sVar = (Uj.s) atomicReferenceFieldUpdater3.get(mVar2);
                if (sVar == null) {
                    sVar = new Uj.s(mVar2);
                    atomicReferenceFieldUpdater3.set(mVar2, sVar);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, sVar)) {
                        mVar2.d();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    public InterfaceC1721r0 getParent() {
        return h();
    }

    public final C1733x0 h() {
        C1733x0 c1733x0 = this.f13664d;
        if (c1733x0 != null) {
            return c1733x0;
        }
        kotlin.jvm.internal.l.m("job");
        throw null;
    }

    public abstract boolean i();

    @Override // Nj.InterfaceC1712m0
    public final boolean isActive() {
        return true;
    }

    public abstract void j(Throwable th2);

    @Override // Uj.m
    public final String toString() {
        return getClass().getSimpleName() + '@' + K.e(this) + "[job@" + K.e(h()) + ']';
    }
}
