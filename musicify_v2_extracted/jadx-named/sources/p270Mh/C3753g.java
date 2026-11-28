package p270Mh;

import p017Ah.InterfaceC0136b;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p136G6.C1571j;

/* JADX INFO: renamed from: Mh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3753g<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12698a;

    /* JADX INFO: renamed from: b */
    public final C1571j f12699b;

    /* JADX INFO: renamed from: Mh.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC25929o<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f12700a;

        public a(InterfaceC25929o<? super T> interfaceC25929o) {
            this.f12700a = interfaceC25929o;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            this.f12700a.mo1545a(interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            try {
                C3753g.this.f12699b.run();
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                th2 = new C0403a(th2, th3);
            }
            this.f12700a.onError(th2);
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            InterfaceC25929o<? super T> interfaceC25929o = this.f12700a;
            try {
                C3753g.this.f12699b.run();
                interfaceC25929o.onSuccess(t9);
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                interfaceC25929o.onError(th2);
            }
        }
    }

    public C3753g(AbstractC25927m abstractC25927m, C1571j c1571j) {
        this.f12698a = abstractC25927m;
        this.f12699b = c1571j;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        this.f12698a.mo32290b(new a(interfaceC25929o));
    }
}
