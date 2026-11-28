package p270Mh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p1000zh.InterfaceC25931q;
import p105Eh.EnumC1101b;

/* JADX INFO: renamed from: Mh.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3755i<T, R> extends AbstractC25927m<R> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12703a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super T, ? extends InterfaceC25931q<? extends R>> f12704b;

    /* JADX INFO: renamed from: Mh.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends AtomicReference<InterfaceC0136b> implements InterfaceC25929o<T>, InterfaceC0136b {
        private static final long serialVersionUID = 3258103020495908596L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super R> f12705a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super T, ? extends InterfaceC25931q<? extends R>> f12706b;

        /* JADX INFO: renamed from: Mh.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25985a<R> implements InterfaceC25929o<R> {

            /* JADX INFO: renamed from: a */
            public final a f12707a;

            /* JADX INFO: renamed from: b */
            public final InterfaceC25929o<? super R> f12708b;

            public C25985a(a aVar, InterfaceC25929o interfaceC25929o) {
                this.f12707a = aVar;
                this.f12708b = interfaceC25929o;
            }

            @Override // p1000zh.InterfaceC25929o
            /* JADX INFO: renamed from: a */
            public final void mo1545a(InterfaceC0136b interfaceC0136b) {
                EnumC1101b.m1811n(this.f12707a, interfaceC0136b);
            }

            @Override // p1000zh.InterfaceC25929o
            public final void onError(Throwable th2) {
                this.f12708b.onError(th2);
            }

            @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
            public final void onSuccess(R r10) {
                this.f12708b.onSuccess(r10);
            }
        }

        public a(InterfaceC25929o<? super R> interfaceC25929o, InterfaceC0875g<? super T, ? extends InterfaceC25931q<? extends R>> interfaceC0875g) {
            this.f12705a = interfaceC25929o;
            this.f12706b = interfaceC0875g;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1812o(this, interfaceC0136b)) {
                this.f12705a.mo1545a(this);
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

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            this.f12705a.onError(th2);
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            InterfaceC25929o<? super R> interfaceC25929o = this.f12705a;
            try {
                InterfaceC25931q<? extends R> interfaceC25931qMo32311apply = this.f12706b.mo32311apply(t9);
                Objects.requireNonNull(interfaceC25931qMo32311apply, "The single returned by the mapper is null");
                InterfaceC25931q<? extends R> interfaceC25931q = interfaceC25931qMo32311apply;
                if (mo318e()) {
                    return;
                }
                interfaceC25931q.mo32290b(new C25985a(this, interfaceC25929o));
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                interfaceC25929o.onError(th2);
            }
        }
    }

    public C3755i(AbstractC25927m abstractC25927m, InterfaceC0875g interfaceC0875g) {
        this.f12704b = interfaceC0875g;
        this.f12703a = abstractC25927m;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super R> interfaceC25929o) {
        this.f12703a.mo32290b(new a(interfaceC25929o, this.f12704b));
    }
}
