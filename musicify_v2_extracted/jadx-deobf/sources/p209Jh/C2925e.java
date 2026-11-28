package p209Jh;

import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0876h;
import p1000zh.AbstractC25921g;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25922h;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;

/* JADX INFO: renamed from: Jh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2925e<T> extends AbstractC25921g<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25927m f9501a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0876h<? super T> f9502b;

    /* JADX INFO: renamed from: Jh.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25929o<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final Object f9503a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0876h<? super T> f9504b;

        /* JADX INFO: renamed from: c */
        public InterfaceC0136b f9505c;

        public a(InterfaceC25922h<? super T> interfaceC25922h, InterfaceC0876h<? super T> interfaceC0876h) {
            this.f9503a = interfaceC25922h;
            this.f9504b = interfaceC0876h;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f9505c, interfaceC0136b)) {
                this.f9505c = interfaceC0136b;
                this.f9503a.mo4747a(this);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            InterfaceC0136b interfaceC0136b = this.f9505c;
            this.f9505c = EnumC1101b.DISPOSED;
            interfaceC0136b.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f9505c.mo318e();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            this.f9503a.onError(th2);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            ?? r10 = this.f9503a;
            try {
                if (this.f9504b.test(t9)) {
                    r10.onSuccess(t9);
                } else {
                    r10.mo3272b();
                }
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                r10.onError(th2);
            }
        }
    }

    public C2925e(AbstractC25927m abstractC25927m, InterfaceC0876h interfaceC0876h) {
        this.f9501a = abstractC25927m;
        this.f9502b = interfaceC0876h;
    }

    @Override // p1000zh.AbstractC25921g
    /* JADX INFO: renamed from: c */
    public final void mo4748c(InterfaceC25922h<? super T> interfaceC25922h) {
        this.f9501a.mo32290b(new a(interfaceC25922h, this.f9502b));
    }
}
