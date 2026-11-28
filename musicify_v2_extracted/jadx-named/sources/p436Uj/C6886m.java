package p436Uj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19991v;
import p292Nj.C4060K;

/* JADX INFO: renamed from: Uj.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6886m {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23235a = AtomicReferenceFieldUpdater.newUpdater(C6886m.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23236b = AtomicReferenceFieldUpdater.newUpdater(C6886m.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23237c = AtomicReferenceFieldUpdater.newUpdater(C6886m.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: Uj.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19991v {
        @Override // kotlin.jvm.internal.C19991v, vi.InterfaceC23824m
        public final Object get() {
            return this.receiver.getClass().getSimpleName();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9256c(C6886m c6886m, int i10) {
        while (true) {
            C6886m c6886mM9257d = m9257d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23236b;
            if (c6886mM9257d == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    c6886mM9257d = (C6886m) obj;
                    if (!c6886mM9257d.mo9255g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c6886mM9257d);
                }
            }
            if (c6886mM9257d instanceof C6884k) {
                return (((C6884k) c6886mM9257d).f23234d & i10) == 0 && c6886mM9257d.m9256c(c6886m, i10);
            }
            atomicReferenceFieldUpdater.set(c6886m, c6886mM9257d);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f23235a;
            atomicReferenceFieldUpdater2.set(c6886m, this);
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(c6886mM9257d, this, c6886m)) {
                    c6886m.m9258e(this);
                    return true;
                }
            } while (atomicReferenceFieldUpdater2.get(c6886mM9257d) == this);
        }
    }

    /* JADX INFO: renamed from: d */
    public final C6886m m9257d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f23236b;
            C6886m c6886m = (C6886m) atomicReferenceFieldUpdater2.get(this);
            C6886m c6886m2 = c6886m;
            while (true) {
                C6886m c6886m3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f23235a;
                    obj = atomicReferenceFieldUpdater.get(c6886m2);
                    if (obj == this) {
                        if (c6886m == c6886m2) {
                            return c6886m2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, c6886m, c6886m2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != c6886m) {
                                break;
                            }
                        }
                        return c6886m2;
                    }
                    if (mo9255g()) {
                        return null;
                    }
                    if (!(obj instanceof C6892s)) {
                        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        c6886m3 = c6886m2;
                        c6886m2 = (C6886m) obj;
                    } else {
                        if (c6886m3 != null) {
                            break;
                        }
                        c6886m2 = (C6886m) atomicReferenceFieldUpdater2.get(c6886m2);
                    }
                }
                C6886m c6886m4 = ((C6892s) obj).f23251a;
                while (!atomicReferenceFieldUpdater.compareAndSet(c6886m3, c6886m2, c6886m4)) {
                    if (atomicReferenceFieldUpdater.get(c6886m3) != c6886m2) {
                        break;
                    }
                }
                c6886m2 = c6886m3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m9258e(C6886m c6886m) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23236b;
            C6886m c6886m2 = (C6886m) atomicReferenceFieldUpdater.get(c6886m);
            if (f23235a.get(this) != c6886m) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(c6886m, c6886m2, this)) {
                    if (mo9255g()) {
                        c6886m.m9257d();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(c6886m) == c6886m2);
        }
    }

    /* JADX INFO: renamed from: f */
    public final C6886m m9259f() {
        C6886m c6886m;
        Object obj = f23235a.get(this);
        C6892s c6892s = obj instanceof C6892s ? (C6892s) obj : null;
        if (c6892s != null && (c6886m = c6892s.f23251a) != null) {
            return c6886m;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C6886m) obj;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo9255g() {
        return f23235a.get(this) instanceof C6892s;
    }

    public String toString() {
        return new a(this, C4060K.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + C4060K.m6153e(this);
    }
}
