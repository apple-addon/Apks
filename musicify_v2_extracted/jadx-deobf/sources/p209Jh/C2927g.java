package p209Jh;

import java.util.Objects;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25921g;
import p1000zh.InterfaceC25922h;
import p105Eh.EnumC1101b;

/* JADX INFO: renamed from: Jh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2927g<T, R> extends AbstractC2921a<T, R> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super T, ? extends R> f9509b;

    /* JADX INFO: renamed from: Jh.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements InterfaceC25922h<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final Object f9510a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super T, ? extends R> f9511b;

        /* JADX INFO: renamed from: c */
        public InterfaceC0136b f9512c;

        public a(InterfaceC25922h<? super R> interfaceC25922h, InterfaceC0875g<? super T, ? extends R> interfaceC0875g) {
            this.f9510a = interfaceC25922h;
            this.f9511b = interfaceC0875g;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25922h
        /* JADX INFO: renamed from: a */
        public final void mo4747a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f9512c, interfaceC0136b)) {
                this.f9512c = interfaceC0136b;
                this.f9510a.mo4747a(this);
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25922h
        /* JADX INFO: renamed from: b */
        public final void mo3272b() {
            this.f9510a.mo3272b();
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            InterfaceC0136b interfaceC0136b = this.f9512c;
            this.f9512c = EnumC1101b.DISPOSED;
            interfaceC0136b.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f9512c.mo318e();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25922h
        public final void onError(Throwable th2) {
            this.f9510a.onError(th2);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25922h
        public final void onSuccess(T t9) {
            ?? r10 = this.f9510a;
            try {
                R rMo32311apply = this.f9511b.mo32311apply(t9);
                Objects.requireNonNull(rMo32311apply, "The mapper returned a null item");
                r10.onSuccess(rMo32311apply);
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                r10.onError(th2);
            }
        }
    }

    public C2927g(AbstractC25921g abstractC25921g, InterfaceC0875g interfaceC0875g) {
        super(abstractC25921g);
        this.f9509b = interfaceC0875g;
    }

    @Override // p1000zh.AbstractC25921g
    /* JADX INFO: renamed from: c */
    public final void mo4748c(InterfaceC25922h<? super R> interfaceC25922h) {
        this.f9495a.m32272b(new a(interfaceC25922h, this.f9509b));
    }
}
