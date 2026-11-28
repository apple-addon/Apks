package Nh;

import Th.f;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<C0133a<T>> f13448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<C0133a<T>> f13449b;

    /* JADX INFO: renamed from: Nh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0133a<E> extends AtomicReference<C0133a<E>> {
        private static final long serialVersionUID = 2404266111789071508L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public E f13450a;
    }

    public a() {
        AtomicReference<C0133a<T>> atomicReference = new AtomicReference<>();
        this.f13448a = atomicReference;
        AtomicReference<C0133a<T>> atomicReference2 = new AtomicReference<>();
        this.f13449b = atomicReference2;
        C0133a<T> c0133a = new C0133a<>();
        atomicReference2.lazySet(c0133a);
        atomicReference.getAndSet(c0133a);
    }

    @Override // Th.g
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // Th.g
    public final boolean isEmpty() {
        return this.f13449b.get() == this.f13448a.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Th.g
    public final boolean offer(T t9) {
        if (t9 == 0) {
            throw new NullPointerException("Null is not a valid element");
        }
        C0133a<T> c0133a = new C0133a<>();
        c0133a.f13450a = t9;
        this.f13448a.getAndSet(c0133a).lazySet(c0133a);
        return true;
    }

    @Override // Th.g
    public final T poll() {
        C0133a<T> c0133a;
        AtomicReference<C0133a<T>> atomicReference = this.f13449b;
        C0133a<T> c0133a2 = atomicReference.get();
        C0133a<T> c0133a3 = (C0133a) c0133a2.get();
        if (c0133a3 != null) {
            T t9 = c0133a3.f13450a;
            c0133a3.f13450a = null;
            atomicReference.lazySet(c0133a3);
            return t9;
        }
        if (c0133a2 == this.f13448a.get()) {
            return null;
        }
        do {
            c0133a = (C0133a) c0133a2.get();
        } while (c0133a == null);
        T t10 = c0133a.f13450a;
        c0133a.f13450a = null;
        atomicReference.lazySet(c0133a);
        return t10;
    }
}
