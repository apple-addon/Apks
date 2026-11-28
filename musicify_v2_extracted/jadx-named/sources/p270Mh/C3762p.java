package p270Mh;

import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25917c;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25920f;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;
import p353Qh.C4806c;

/* JADX INFO: renamed from: Mh.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3762p<T> extends AbstractC25917c<T> {

    /* JADX INFO: renamed from: b */
    public final AbstractC25927m f12730b;

    /* JADX INFO: renamed from: Mh.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends C4806c<T> implements InterfaceC25929o<T> {
        private static final long serialVersionUID = 187782011903685568L;

        /* JADX INFO: renamed from: c */
        public InterfaceC0136b f12731c;

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f12731c, interfaceC0136b)) {
                this.f12731c = interfaceC0136b;
                this.f16055a.mo3781d(this);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            set(4);
            this.f16056b = null;
            this.f12731c.dispose();
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            this.f16055a.onError(th2);
        }
    }

    public C3762p(AbstractC25927m abstractC25927m) {
        this.f12730b = abstractC25927m;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        this.f12730b.mo32290b(new a(interfaceC25920f));
    }
}
