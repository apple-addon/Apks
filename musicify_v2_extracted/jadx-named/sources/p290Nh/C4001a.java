package p290Nh;

import java.util.concurrent.atomic.AtomicReference;
import p415Th.InterfaceC6490f;

/* JADX INFO: renamed from: Nh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4001a<T> implements InterfaceC6490f<T> {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<a<T>> f13618a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference<a<T>> f13619b;

    /* JADX INFO: renamed from: Nh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<E> extends AtomicReference<a<E>> {
        private static final long serialVersionUID = 2404266111789071508L;

        /* JADX INFO: renamed from: a */
        public E f13620a;
    }

    public C4001a() {
        AtomicReference<a<T>> atomicReference = new AtomicReference<>();
        this.f13618a = atomicReference;
        AtomicReference<a<T>> atomicReference2 = new AtomicReference<>();
        this.f13619b = atomicReference2;
        a<T> aVar = new a<>();
        atomicReference2.lazySet(aVar);
        atomicReference.getAndSet(aVar);
    }

    @Override // p415Th.InterfaceC6491g
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean isEmpty() {
        return this.f13619b.get() == this.f13618a.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p415Th.InterfaceC6491g
    public final boolean offer(T t9) {
        if (t9 == 0) {
            throw new NullPointerException("Null is not a valid element");
        }
        a<T> aVar = new a<>();
        aVar.f13620a = t9;
        this.f13618a.getAndSet(aVar).lazySet(aVar);
        return true;
    }

    @Override // p415Th.InterfaceC6491g
    public final T poll() {
        a<T> aVar;
        AtomicReference<a<T>> atomicReference = this.f13619b;
        a<T> aVar2 = atomicReference.get();
        a<T> aVar3 = (a) aVar2.get();
        if (aVar3 != null) {
            T t9 = aVar3.f13620a;
            aVar3.f13620a = null;
            atomicReference.lazySet(aVar3);
            return t9;
        }
        if (aVar2 == this.f13618a.get()) {
            return null;
        }
        do {
            aVar = (a) aVar2.get();
        } while (aVar == null);
        T t10 = aVar.f13620a;
        aVar.f13620a = null;
        atomicReference.lazySet(aVar);
        return t10;
    }
}
