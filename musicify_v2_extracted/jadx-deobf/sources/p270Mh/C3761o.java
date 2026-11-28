package p270Mh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25926l;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p105Eh.C1104e;
import p105Eh.EnumC1101b;

/* JADX INFO: renamed from: Mh.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3761o<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f12725a;

    /* JADX INFO: renamed from: b */
    public final AbstractC25926l f12726b;

    /* JADX INFO: renamed from: Mh.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25929o<T>, InterfaceC0136b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f12727a;

        /* JADX INFO: renamed from: b */
        public final C1104e f12728b = new C1104e();

        /* JADX INFO: renamed from: c */
        public final AbstractC25927m f12729c;

        public a(InterfaceC25929o interfaceC25929o, AbstractC25927m abstractC25927m) {
            this.f12727a = interfaceC25929o;
            this.f12729c = abstractC25927m;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            EnumC1101b.m1812o(this, interfaceC0136b);
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            EnumC1101b.m1809a(this);
            C1104e c1104e = this.f12728b;
            c1104e.getClass();
            EnumC1101b.m1809a(c1104e);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return EnumC1101b.m1810g(get());
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            this.f12727a.onError(th2);
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            this.f12727a.onSuccess(t9);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f12729c.mo32290b(this);
        }
    }

    public C3761o(AbstractC25927m abstractC25927m, AbstractC25926l abstractC25926l) {
        this.f12725a = abstractC25927m;
        this.f12726b = abstractC25926l;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        a aVar = new a(interfaceC25929o, this.f12725a);
        interfaceC25929o.mo1545a(aVar);
        InterfaceC0136b interfaceC0136bMo6840c = this.f12726b.mo6840c(aVar);
        C1104e c1104e = aVar.f12728b;
        c1104e.getClass();
        EnumC1101b.m1811n(c1104e, interfaceC0136bMo6840c);
    }
}
