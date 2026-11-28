package p230Kh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p000A.C0003d;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0877i;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25924j;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1102c;
import p415Th.InterfaceC6486b;

/* JADX INFO: renamed from: Kh.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3338s {

    /* JADX INFO: renamed from: Kh.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicInteger implements InterfaceC6486b<T>, Runnable {
        private static final long serialVersionUID = 3880992722410194083L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11268a;

        /* JADX INFO: renamed from: b */
        public final T f11269b;

        public a(InterfaceC25925k<? super T> interfaceC25925k, T t9) {
            this.f11268a = interfaceC25925k;
            this.f11269b = t9;
        }

        @Override // p415Th.InterfaceC6491g
        public final void clear() {
            lazySet(3);
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            set(3);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return get() == 3;
        }

        @Override // p415Th.InterfaceC6487c
        /* JADX INFO: renamed from: g */
        public final int mo1814g(int i10) {
            lazySet(1);
            return 1;
        }

        @Override // p415Th.InterfaceC6491g
        public final boolean isEmpty() {
            return get() != 1;
        }

        @Override // p415Th.InterfaceC6491g
        public final boolean offer(T t9) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f11269b;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                InterfaceC25925k<? super T> interfaceC25925k = this.f11268a;
                interfaceC25925k.mo1744c(this.f11269b);
                if (get() == 2) {
                    lazySet(3);
                    interfaceC25925k.mo1743b();
                }
            }
        }
    }

    /* JADX INFO: renamed from: Kh.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> extends AbstractC25923i<R> {

        /* JADX INFO: renamed from: a */
        public final T f11270a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends R>> f11271b;

        public b(T t9, InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends R>> interfaceC0875g) {
            this.f11270a = t9;
            this.f11271b = interfaceC0875g;
        }

        @Override // p1000zh.AbstractC25923i
        /* JADX INFO: renamed from: k */
        public final void mo5204k(InterfaceC25925k<? super R> interfaceC25925k) {
            try {
                InterfaceC25924j<? extends R> interfaceC25924jMo32311apply = this.f11271b.mo32311apply(this.f11270a);
                Objects.requireNonNull(interfaceC25924jMo32311apply, "The mapper returned a null ObservableSource");
                InterfaceC25924j<? extends R> interfaceC25924j = interfaceC25924jMo32311apply;
                if (!(interfaceC25924j instanceof InterfaceC0877i)) {
                    interfaceC25924j.mo32274d(interfaceC25925k);
                    return;
                }
                try {
                    Object obj = ((InterfaceC0877i) interfaceC25924j).get();
                    if (obj == null) {
                        interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
                        interfaceC25925k.mo1743b();
                    } else {
                        a aVar = new a(interfaceC25925k, obj);
                        interfaceC25925k.mo1742a(aVar);
                        aVar.run();
                    }
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
                    interfaceC25925k.onError(th2);
                }
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
                interfaceC25925k.onError(th3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T, R> boolean m5215a(InterfaceC25924j<T> interfaceC25924j, InterfaceC25925k<? super R> interfaceC25925k, InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends R>> interfaceC0875g) {
        if (!(interfaceC25924j instanceof InterfaceC0877i)) {
            return false;
        }
        try {
            C0003d.c cVar = (Object) ((InterfaceC0877i) interfaceC25924j).get();
            if (cVar == null) {
                interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
                interfaceC25925k.mo1743b();
                return true;
            }
            try {
                InterfaceC25924j<? extends R> interfaceC25924jMo32311apply = interfaceC0875g.mo32311apply(cVar);
                Objects.requireNonNull(interfaceC25924jMo32311apply, "The mapper returned a null ObservableSource");
                InterfaceC25924j<? extends R> interfaceC25924j2 = interfaceC25924jMo32311apply;
                if (!(interfaceC25924j2 instanceof InterfaceC0877i)) {
                    interfaceC25924j2.mo32274d(interfaceC25925k);
                    return true;
                }
                try {
                    Object obj = ((InterfaceC0877i) interfaceC25924j2).get();
                    if (obj == null) {
                        interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
                        interfaceC25925k.mo1743b();
                        return true;
                    }
                    a aVar = new a(interfaceC25925k, obj);
                    interfaceC25925k.mo1742a(aVar);
                    aVar.run();
                    return true;
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
                    interfaceC25925k.onError(th2);
                    return true;
                }
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
                interfaceC25925k.onError(th3);
            }
        } catch (Throwable th4) {
            C0404b.m729j(th4);
            interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
            interfaceC25925k.onError(th4);
        }
    }
}
