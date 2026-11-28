package p209Jh;

import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25921g;
import p1000zh.InterfaceC25922h;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;
import p270Mh.C3747a;

/* JADX INFO: renamed from: Jh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2926f<T> extends AbstractC25921g<T> {

    /* JADX INFO: renamed from: a */
    public final C3747a f9506a;

    /* JADX INFO: renamed from: Jh.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25929o<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final Object f9507a;

        /* JADX INFO: renamed from: b */
        public InterfaceC0136b f9508b;

        public a(InterfaceC25922h<? super T> interfaceC25922h) {
            this.f9507a = interfaceC25922h;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f9508b, interfaceC0136b)) {
                this.f9508b = interfaceC0136b;
                this.f9507a.mo4747a(this);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f9508b.dispose();
            this.f9508b = EnumC1101b.DISPOSED;
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f9508b.mo318e();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            this.f9508b = EnumC1101b.DISPOSED;
            this.f9507a.onError(th2);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            this.f9508b = EnumC1101b.DISPOSED;
            this.f9507a.onSuccess(t9);
        }
    }

    public C2926f(C3747a c3747a) {
        this.f9506a = c3747a;
    }

    @Override // p1000zh.AbstractC25921g
    /* JADX INFO: renamed from: c */
    public final void mo4748c(InterfaceC25922h<? super T> interfaceC25922h) {
        this.f9506a.mo32290b(new a(interfaceC25922h));
    }
}
