package p270Mh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25926l;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;

/* JADX INFO: renamed from: Mh.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3759m<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12715a;

    /* JADX INFO: renamed from: b */
    public final AbstractC25926l f12716b;

    /* JADX INFO: renamed from: Mh.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25929o<T>, InterfaceC0136b, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f12717a;

        /* JADX INFO: renamed from: b */
        public final AbstractC25926l f12718b;

        /* JADX INFO: renamed from: c */
        public T f12719c;

        /* JADX INFO: renamed from: d */
        public Throwable f12720d;

        public a(InterfaceC25929o<? super T> interfaceC25929o, AbstractC25926l abstractC25926l) {
            this.f12717a = interfaceC25929o;
            this.f12718b = abstractC25926l;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1812o(this, interfaceC0136b)) {
                this.f12717a.mo1545a(this);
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
            this.f12720d = th2;
            EnumC1101b.m1811n(this, this.f12718b.mo6840c(this));
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            this.f12719c = t9;
            EnumC1101b.m1811n(this, this.f12718b.mo6840c(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2 = this.f12720d;
            InterfaceC25929o<? super T> interfaceC25929o = this.f12717a;
            if (th2 != null) {
                interfaceC25929o.onError(th2);
            } else {
                interfaceC25929o.onSuccess(this.f12719c);
            }
        }
    }

    public C3759m(AbstractC25927m abstractC25927m, AbstractC25926l abstractC25926l) {
        this.f12715a = abstractC25927m;
        this.f12716b = abstractC25926l;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        this.f12715a.mo32290b(new a(interfaceC25929o, this.f12716b));
    }
}
