package p128Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1458g<T> implements InterfaceC1460i<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21222a<T> f4503a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<T, T> f4504b;

    /* JADX INFO: renamed from: Fj.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public T f4505a;

        /* JADX INFO: renamed from: b */
        public int f4506b = -2;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1458g<T> f4507c;

        public a(C1458g<T> c1458g) {
            this.f4507c = c1458g;
        }

        /* JADX INFO: renamed from: a */
        public final void m2500a() {
            T tInvoke;
            int i10 = this.f4506b;
            C1458g<T> c1458g = this.f4507c;
            if (i10 == -2) {
                tInvoke = c1458g.f4503a.invoke();
            } else {
                InterfaceC21233l<T, T> interfaceC21233l = c1458g.f4504b;
                T t9 = this.f4505a;
                C19981l.m26522d(t9);
                tInvoke = interfaceC21233l.invoke(t9);
            }
            this.f4505a = tInvoke;
            this.f4506b = tInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f4506b < 0) {
                m2500a();
            }
            return this.f4506b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f4506b < 0) {
                m2500a();
            }
            if (this.f4506b == 0) {
                throw new NoSuchElementException();
            }
            T t9 = this.f4505a;
            C19981l.m26523e(t9, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f4506b = -1;
            return t9;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1458g(InterfaceC21222a<? extends T> getInitialValue, InterfaceC21233l<? super T, ? extends T> getNextValue) {
        C19981l.m26525g(getInitialValue, "getInitialValue");
        C19981l.m26525g(getNextValue, "getNextValue");
        this.f4503a = getInitialValue;
        this.f4504b = getNextValue;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
