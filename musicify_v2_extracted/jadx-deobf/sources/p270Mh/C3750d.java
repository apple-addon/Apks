package p270Mh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0869a;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Mh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3750d<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12685a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0869a f12686b;

    /* JADX INFO: renamed from: Mh.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<InterfaceC0869a> implements InterfaceC25929o<T>, InterfaceC0136b {
        private static final long serialVersionUID = -8583764624474935784L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f12687a;

        /* JADX INFO: renamed from: b */
        public InterfaceC0136b f12688b;

        public a(InterfaceC25929o<? super T> interfaceC25929o, InterfaceC0869a interfaceC0869a) {
            this.f12687a = interfaceC25929o;
            lazySet(interfaceC0869a);
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f12688b, interfaceC0136b)) {
                this.f12688b = interfaceC0136b;
                this.f12687a.mo1545a(this);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            InterfaceC0869a andSet = getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.run();
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    C7220a.m9702a(th2);
                }
                this.f12688b.dispose();
            }
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f12688b.mo318e();
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            this.f12687a.onError(th2);
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            this.f12687a.onSuccess(t9);
        }
    }

    public C3750d(AbstractC25927m abstractC25927m, InterfaceC0869a interfaceC0869a) {
        this.f12685a = abstractC25927m;
        this.f12686b = interfaceC0869a;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        this.f12685a.mo32290b(new a(interfaceC25929o, this.f12686b));
    }
}
