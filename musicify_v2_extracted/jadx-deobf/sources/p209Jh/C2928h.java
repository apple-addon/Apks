package p209Jh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25921g;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25922h;
import p105Eh.EnumC1101b;

/* JADX INFO: renamed from: Jh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2928h<T> extends AbstractC2921a<T, T> {

    /* JADX INFO: renamed from: b */
    public final AbstractC25926l f9513b;

    /* JADX INFO: renamed from: Jh.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25922h<T>, InterfaceC0136b, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;

        /* JADX INFO: renamed from: a */
        public final Object f9514a;

        /* JADX INFO: renamed from: b */
        public final AbstractC25926l f9515b;

        /* JADX INFO: renamed from: c */
        public T f9516c;

        /* JADX INFO: renamed from: d */
        public Throwable f9517d;

        public a(InterfaceC25922h<? super T> interfaceC25922h, AbstractC25926l abstractC25926l) {
            this.f9514a = interfaceC25922h;
            this.f9515b = abstractC25926l;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, zh.h] */
        @Override // p1000zh.InterfaceC25922h
        /* JADX INFO: renamed from: a */
        public final void mo4747a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1812o(this, interfaceC0136b)) {
                this.f9514a.mo4747a(this);
            }
        }

        @Override // p1000zh.InterfaceC25922h
        /* JADX INFO: renamed from: b */
        public final void mo3272b() {
            EnumC1101b.m1811n(this, this.f9515b.mo6840c(this));
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            EnumC1101b.m1809a(this);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return EnumC1101b.m1810g(get());
        }

        @Override // p1000zh.InterfaceC25922h
        public final void onError(Throwable th2) {
            this.f9517d = th2;
            EnumC1101b.m1811n(this, this.f9515b.mo6840c(this));
        }

        @Override // p1000zh.InterfaceC25922h
        public final void onSuccess(T t9) {
            this.f9516c = t9;
            EnumC1101b.m1811n(this, this.f9515b.mo6840c(this));
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, zh.h] */
        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2 = this.f9517d;
            ?? r10 = this.f9514a;
            if (th2 != null) {
                this.f9517d = null;
                r10.onError(th2);
                return;
            }
            T t9 = this.f9516c;
            if (t9 == null) {
                r10.mo3272b();
            } else {
                this.f9516c = null;
                r10.onSuccess(t9);
            }
        }
    }

    public C2928h(AbstractC25921g abstractC25921g, AbstractC25926l abstractC25926l) {
        super(abstractC25921g);
        this.f9513b = abstractC25926l;
    }

    @Override // p1000zh.AbstractC25921g
    /* JADX INFO: renamed from: c */
    public final void mo4748c(InterfaceC25922h<? super T> interfaceC25922h) {
        this.f9495a.m32272b(new a(interfaceC25922h, this.f9513b));
    }
}
