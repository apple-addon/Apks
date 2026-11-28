package p020ai;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s<T> implements k<T>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<s<?>, Object> f29113c = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "b");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile a<? extends T> f29114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f29115b;

    public s() {
        throw null;
    }

    private final Object writeReplace() {
        return new g(getValue());
    }

    @Override // p020ai.k
    public final T getValue() {
        T t9 = (T) this.f29115b;
        B b10 = B.f29092a;
        if (t9 != b10) {
            return t9;
        }
        a<? extends T> aVar = this.f29114a;
        if (aVar != null) {
            T tInvoke = aVar.invoke();
            AtomicReferenceFieldUpdater<s<?>, Object> atomicReferenceFieldUpdater = f29113c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, b10, tInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != b10) {
                }
            }
            this.f29114a = null;
            return tInvoke;
        }
        return (T) this.f29115b;
    }

    @Override // p020ai.k
    public final boolean isInitialized() {
        return this.f29115b != B.f29092a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
