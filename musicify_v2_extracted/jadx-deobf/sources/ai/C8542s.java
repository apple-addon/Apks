package ai;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: ai.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8542s<T> implements InterfaceC8534k<T>, Serializable {

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater<C8542s<?>, Object> f29527c = AtomicReferenceFieldUpdater.newUpdater(C8542s.class, Object.class, "b");

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC21222a<? extends T> f29528a;

    /* JADX INFO: renamed from: b */
    public volatile Object f29529b;

    public C8542s() {
        throw null;
    }

    private final Object writeReplace() {
        return new C8530g(getValue());
    }

    @Override // ai.InterfaceC8534k
    public final T getValue() {
        T t9 = (T) this.f29529b;
        C8519B c8519b = C8519B.f29506a;
        if (t9 != c8519b) {
            return t9;
        }
        InterfaceC21222a<? extends T> interfaceC21222a = this.f29528a;
        if (interfaceC21222a != null) {
            T tInvoke = interfaceC21222a.invoke();
            AtomicReferenceFieldUpdater<C8542s<?>, Object> atomicReferenceFieldUpdater = f29527c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c8519b, tInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != c8519b) {
                }
            }
            this.f29528a = null;
            return tInvoke;
        }
        return (T) this.f29529b;
    }

    @Override // ai.InterfaceC8534k
    public final boolean isInitialized() {
        return this.f29529b != C8519B.f29506a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
