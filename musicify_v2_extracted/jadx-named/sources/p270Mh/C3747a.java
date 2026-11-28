package p270Mh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0872d;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25929o;
import p1000zh.InterfaceC25930p;
import p105Eh.C1100a;
import p105Eh.EnumC1101b;
import p174I3.C2212d;
import p374Rh.C5434f;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Mh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3747a<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25930p<T> f12677a;

    /* JADX INFO: renamed from: Mh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25928n<T>, InterfaceC0136b {
        private static final long serialVersionUID = -2467358622224974244L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f12678a;

        public a(InterfaceC25929o<? super T> interfaceC25929o) {
            this.f12678a = interfaceC25929o;
        }

        /* JADX INFO: renamed from: a */
        public final void m5758a(T t9) {
            InterfaceC0136b andSet;
            InterfaceC0136b interfaceC0136b = get();
            EnumC1101b enumC1101b = EnumC1101b.DISPOSED;
            if (interfaceC0136b == enumC1101b || (andSet = getAndSet(enumC1101b)) == enumC1101b) {
                return;
            }
            InterfaceC25929o<? super T> interfaceC25929o = this.f12678a;
            try {
                if (t9 == null) {
                    interfaceC25929o.onError(C5434f.m8060a("onSuccess called with a null value."));
                } else {
                    interfaceC25929o.onSuccess(t9);
                }
                if (andSet != null) {
                    andSet.dispose();
                }
            } catch (Throwable th2) {
                if (andSet != null) {
                    andSet.dispose();
                }
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m5759b(InterfaceC0872d interfaceC0872d) {
            C1100a c1100a = new C1100a(interfaceC0872d);
            while (true) {
                InterfaceC0136b interfaceC0136b = get();
                if (interfaceC0136b == EnumC1101b.DISPOSED) {
                    c1100a.dispose();
                    return;
                }
                do {
                    if (compareAndSet(interfaceC0136b, c1100a)) {
                        if (interfaceC0136b != null) {
                            interfaceC0136b.dispose();
                            return;
                        }
                        return;
                    }
                } while (get() == interfaceC0136b);
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m5760c(Throwable th2) {
            InterfaceC0136b andSet;
            InterfaceC0136b interfaceC0136b = get();
            EnumC1101b enumC1101b = EnumC1101b.DISPOSED;
            if (interfaceC0136b == enumC1101b || (andSet = getAndSet(enumC1101b)) == enumC1101b) {
                return false;
            }
            try {
                this.f12678a.onError(th2);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            EnumC1101b.m1809a(this);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return EnumC1101b.m1810g(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return C2212d.m3577d(a.class.getSimpleName(), "{", super.toString(), "}");
        }
    }

    public C3747a(InterfaceC25930p<T> interfaceC25930p) {
        this.f12677a = interfaceC25930p;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        a aVar = new a(interfaceC25929o);
        interfaceC25929o.mo1545a(aVar);
        try {
            this.f12677a.subscribe(aVar);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            if (aVar.m5760c(th2)) {
                return;
            }
            C7220a.m9702a(th2);
        }
    }
}
