package p270Mh;

import p017Ah.InterfaceC0136b;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: Mh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3751e<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12689a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0873e<? super Throwable> f12690b;

    /* JADX INFO: renamed from: Mh.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC25929o<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f12691a;

        public a(InterfaceC25929o<? super T> interfaceC25929o) {
            this.f12691a = interfaceC25929o;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            this.f12691a.mo1545a(interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            try {
                C3751e.this.f12690b.accept(th2);
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                th2 = new C0403a(th2, th3);
            }
            this.f12691a.onError(th2);
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            this.f12691a.onSuccess(t9);
        }
    }

    public C3751e(AbstractC25927m abstractC25927m, InterfaceC0873e interfaceC0873e) {
        this.f12689a = abstractC25927m;
        this.f12690b = interfaceC0873e;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        this.f12689a.mo32290b(new a(interfaceC25929o));
    }
}
