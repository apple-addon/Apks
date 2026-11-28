package p270Mh;

import p017Ah.InterfaceC0136b;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: Mh.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3760n<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12721a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super Throwable, ? extends T> f12722b;

    /* JADX INFO: renamed from: Mh.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC25929o<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f12723a;

        public a(InterfaceC25929o<? super T> interfaceC25929o) {
            this.f12723a = interfaceC25929o;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            this.f12723a.mo1545a(interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            T tMo32311apply;
            InterfaceC0875g<? super Throwable, ? extends T> interfaceC0875g = C3760n.this.f12722b;
            InterfaceC25929o<? super T> interfaceC25929o = this.f12723a;
            if (interfaceC0875g != null) {
                try {
                    tMo32311apply = interfaceC0875g.mo32311apply(th2);
                } catch (Throwable th3) {
                    C0404b.m729j(th3);
                    interfaceC25929o.onError(new C0403a(th2, th3));
                    return;
                }
            } else {
                tMo32311apply = null;
            }
            if (tMo32311apply != null) {
                interfaceC25929o.onSuccess(tMo32311apply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th2);
            interfaceC25929o.onError(nullPointerException);
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            this.f12723a.onSuccess(t9);
        }
    }

    public C3760n(AbstractC25927m abstractC25927m, InterfaceC0875g interfaceC0875g) {
        this.f12721a = abstractC25927m;
        this.f12722b = interfaceC0875g;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        this.f12721a.mo32290b(new a(interfaceC25929o));
    }
}
