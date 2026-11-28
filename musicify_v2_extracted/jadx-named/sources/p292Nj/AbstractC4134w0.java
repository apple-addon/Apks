package p292Nj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C19981l;
import p436Uj.C6886m;
import p436Uj.C6892s;

/* JADX INFO: renamed from: Nj.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4134w0 extends C6886m implements InterfaceC4090a0, InterfaceC4114m0 {

    /* JADX INFO: renamed from: d */
    public C4136x0 f13838d;

    @Override // p292Nj.InterfaceC4114m0
    /* JADX INFO: renamed from: b */
    public final C4043B0 mo6122b() {
        return null;
    }

    @Override // p292Nj.InterfaceC4090a0
    public final void dispose() {
        C4136x0 c4136x0M6275h = m6275h();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4136x0.f13840a;
            Object obj = atomicReferenceFieldUpdater.get(c4136x0M6275h);
            if (obj instanceof AbstractC4134w0) {
                if (obj != this) {
                    return;
                }
                C4096d0 c4096d0 = C4138y0.f13859g;
                while (!atomicReferenceFieldUpdater.compareAndSet(c4136x0M6275h, obj, c4096d0)) {
                    if (atomicReferenceFieldUpdater.get(c4136x0M6275h) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof InterfaceC4114m0) || ((InterfaceC4114m0) obj).mo6122b() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C6886m.f23235a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof C6892s) {
                    C6886m c6886m = ((C6892s) obj2).f23251a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                C6886m c6886m2 = (C6886m) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C6886m.f23237c;
                C6892s c6892s = (C6892s) atomicReferenceFieldUpdater3.get(c6886m2);
                if (c6892s == null) {
                    c6892s = new C6892s(c6886m2);
                    atomicReferenceFieldUpdater3.set(c6886m2, c6892s);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, c6892s)) {
                        c6886m2.m9257d();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    public InterfaceC4124r0 getParent() {
        return m6275h();
    }

    /* JADX INFO: renamed from: h */
    public final C4136x0 m6275h() {
        C4136x0 c4136x0 = this.f13838d;
        if (c4136x0 != null) {
            return c4136x0;
        }
        C19981l.m26531m("job");
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo6140i();

    @Override // p292Nj.InterfaceC4114m0
    public final boolean isActive() {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo6141j(Throwable th2);

    @Override // p436Uj.C6886m
    public final String toString() {
        return getClass().getSimpleName() + '@' + C4060K.m6153e(this) + "[job@" + C4060K.m6153e(m6275h()) + ']';
    }
}
