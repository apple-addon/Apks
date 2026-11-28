package p270Mh;

import java.util.Objects;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: Mh.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3758l<T, R> extends AbstractC25927m<R> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12711a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super T, ? extends R> f12712b;

    /* JADX INFO: renamed from: Mh.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements InterfaceC25929o<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super R> f12713a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super T, ? extends R> f12714b;

        public a(InterfaceC25929o<? super R> interfaceC25929o, InterfaceC0875g<? super T, ? extends R> interfaceC0875g) {
            this.f12713a = interfaceC25929o;
            this.f12714b = interfaceC0875g;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            this.f12713a.mo1545a(interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            this.f12713a.onError(th2);
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            try {
                R rMo32311apply = this.f12714b.mo32311apply(t9);
                Objects.requireNonNull(rMo32311apply, "The mapper function returned a null value.");
                this.f12713a.onSuccess(rMo32311apply);
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                onError(th2);
            }
        }
    }

    public C3758l(AbstractC25927m abstractC25927m, InterfaceC0875g interfaceC0875g) {
        this.f12711a = abstractC25927m;
        this.f12712b = interfaceC0875g;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super R> interfaceC25929o) {
        this.f12711a.mo32290b(new a(interfaceC25929o, this.f12712b));
    }
}
