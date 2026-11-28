package p270Mh;

import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25925k;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;
import p167Hh.C1974g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Mh.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3763q<T> extends AbstractC25923i<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12732a;

    /* JADX INFO: renamed from: Mh.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends C1974g<T> implements InterfaceC25929o<T> {
        private static final long serialVersionUID = 3786543492451018833L;

        /* JADX INFO: renamed from: c */
        public InterfaceC0136b f12733c;

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f12733c, interfaceC0136b)) {
                this.f12733c = interfaceC0136b;
                this.f6375a.mo1742a(this);
            }
        }

        @Override // p167Hh.C1974g, p017Ah.InterfaceC0136b
        public final void dispose() {
            super.dispose();
            this.f12733c.dispose();
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            if ((get() & 54) != 0) {
                C7220a.m9702a(th2);
            } else {
                lazySet(2);
                this.f6375a.onError(th2);
            }
        }
    }

    public C3763q(AbstractC25927m abstractC25927m) {
        this.f12732a = abstractC25927m;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f12732a.mo32290b(new a(interfaceC25925k));
    }
}
