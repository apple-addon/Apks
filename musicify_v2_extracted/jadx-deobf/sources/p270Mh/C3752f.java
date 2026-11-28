package p270Mh;

import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1102c;
import p136G6.C1570i;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Mh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3752f<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12693a;

    /* JADX INFO: renamed from: b */
    public final C1570i f12694b;

    /* JADX INFO: renamed from: Mh.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25929o<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f12695a;

        /* JADX INFO: renamed from: b */
        public final C1570i f12696b;

        /* JADX INFO: renamed from: c */
        public boolean f12697c;

        public a(InterfaceC25929o interfaceC25929o, C1570i c1570i) {
            this.f12695a = interfaceC25929o;
            this.f12696b = c1570i;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            InterfaceC25929o<? super T> interfaceC25929o = this.f12695a;
            try {
                this.f12696b.accept(interfaceC0136b);
                interfaceC25929o.mo1545a(interfaceC0136b);
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                this.f12697c = true;
                interfaceC0136b.dispose();
                interfaceC25929o.mo1545a(EnumC1102c.INSTANCE);
                interfaceC25929o.onError(th2);
            }
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            if (this.f12697c) {
                C7220a.m9702a(th2);
            } else {
                this.f12695a.onError(th2);
            }
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            if (this.f12697c) {
                return;
            }
            this.f12695a.onSuccess(t9);
        }
    }

    public C3752f(AbstractC25927m abstractC25927m, C1570i c1570i) {
        this.f12693a = abstractC25927m;
        this.f12694b = c1570i;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        this.f12693a.mo32290b(new a(interfaceC25929o, this.f12694b));
    }
}
