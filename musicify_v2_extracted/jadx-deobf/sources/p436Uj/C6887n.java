package p436Uj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Uj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6887n<E> {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23238a = AtomicReferenceFieldUpdater.newUpdater(C6887n.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new C6888o(8, false);

    /* JADX INFO: renamed from: a */
    public final boolean m9260a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23238a;
            C6888o c6888o = (C6888o) atomicReferenceFieldUpdater.get(this);
            int iM9264a = c6888o.m9264a(runnable);
            if (iM9264a == 0) {
                return true;
            }
            if (iM9264a == 1) {
                C6888o<E> c6888oM9266c = c6888o.m9266c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c6888o, c6888oM9266c) && atomicReferenceFieldUpdater.get(this) == c6888o) {
                }
            } else if (iM9264a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9261b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23238a;
            C6888o c6888o = (C6888o) atomicReferenceFieldUpdater.get(this);
            if (c6888o.m9265b()) {
                return;
            }
            C6888o<E> c6888oM9266c = c6888o.m9266c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c6888o, c6888oM9266c) && atomicReferenceFieldUpdater.get(this) == c6888o) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m9262c() {
        C6888o c6888o = (C6888o) f23238a.get(this);
        c6888o.getClass();
        long j10 = C6888o.f23240f.get(c6888o);
        return 1073741823 & (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10)));
    }

    /* JADX INFO: renamed from: d */
    public final E m9263d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23238a;
            C6888o c6888o = (C6888o) atomicReferenceFieldUpdater.get(this);
            E e10 = (E) c6888o.m9267d();
            if (e10 != C6888o.f23241g) {
                return e10;
            }
            C6888o<E> c6888oM9266c = c6888o.m9266c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c6888o, c6888oM9266c) && atomicReferenceFieldUpdater.get(this) == c6888o) {
            }
        }
    }
}
