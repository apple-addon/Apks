package p270Mh;

import java.util.concurrent.atomic.AtomicInteger;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0869a;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Mh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3749c<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12680a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0869a f12681b;

    /* JADX INFO: renamed from: Mh.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicInteger implements InterfaceC25929o<T>, InterfaceC0136b {
        private static final long serialVersionUID = 4109457741734051389L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f12682a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0869a f12683b;

        /* JADX INFO: renamed from: c */
        public InterfaceC0136b f12684c;

        public a(InterfaceC25929o<? super T> interfaceC25929o, InterfaceC0869a interfaceC0869a) {
            this.f12682a = interfaceC25929o;
            this.f12683b = interfaceC0869a;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f12684c, interfaceC0136b)) {
                this.f12684c = interfaceC0136b;
                this.f12682a.mo1545a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m5761b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f12683b.run();
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    C7220a.m9702a(th2);
                }
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f12684c.dispose();
            m5761b();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f12684c.mo318e();
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            this.f12682a.onError(th2);
            m5761b();
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            this.f12682a.onSuccess(t9);
            m5761b();
        }
    }

    public C3749c(AbstractC25927m abstractC25927m, InterfaceC0869a interfaceC0869a) {
        this.f12680a = abstractC25927m;
        this.f12681b = interfaceC0869a;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        this.f12680a.mo32290b(new a(interfaceC25929o, this.f12681b));
    }
}
