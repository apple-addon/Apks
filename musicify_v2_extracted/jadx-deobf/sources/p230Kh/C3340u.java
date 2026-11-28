package p230Kh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p311Oh.C4509f;

/* JADX INFO: renamed from: Kh.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3340u<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final C4509f f11279b;

    /* JADX INFO: renamed from: Kh.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25925k<T>, InterfaceC0136b {
        private static final long serialVersionUID = 8094547886072529208L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11280a;

        /* JADX INFO: renamed from: b */
        public final AtomicReference<InterfaceC0136b> f11281b = new AtomicReference<>();

        public a(InterfaceC25925k<? super T> interfaceC25925k) {
            this.f11280a = interfaceC25925k;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            EnumC1101b.m1812o(this.f11281b, interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            this.f11280a.mo1743b();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            this.f11280a.mo1744c(t9);
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            EnumC1101b.m1809a(this.f11281b);
            EnumC1101b.m1809a(this);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return EnumC1101b.m1810g(get());
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            this.f11280a.onError(th2);
        }
    }

    /* JADX INFO: renamed from: Kh.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final a<T> f11282a;

        public b(a<T> aVar) {
            this.f11282a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3340u.this.f11150a.mo32274d(this.f11282a);
        }
    }

    public C3340u(AbstractC25923i abstractC25923i, C4509f c4509f) {
        super(abstractC25923i);
        this.f11279b = c4509f;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        a aVar = new a(interfaceC25925k);
        interfaceC25925k.mo1742a(aVar);
        EnumC1101b.m1812o(aVar, this.f11279b.mo6840c(new b(aVar)));
    }
}
