package p188Ih;

import java.util.Objects;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p332Ph.AbstractC4663a;
import p332Ph.AbstractC4664b;
import p415Th.InterfaceC6485a;

/* JADX INFO: renamed from: Ih.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2415m<T, U> extends AbstractC2404b<T, U> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC0875g<? super T, ? extends U> f7840c;

    /* JADX INFO: renamed from: Ih.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends AbstractC4663a<T, U> {

        /* JADX INFO: renamed from: f */
        public final InterfaceC0875g<? super T, ? extends U> f7841f;

        public a(InterfaceC6485a<? super U> interfaceC6485a, InterfaceC0875g<? super T, ? extends U> interfaceC0875g) {
            super(interfaceC6485a);
            this.f7841f = interfaceC0875g;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (this.f15654d) {
                return;
            }
            int i10 = this.f15655e;
            InterfaceC6485a<? super R> interfaceC6485a = this.f15651a;
            if (i10 != 0) {
                interfaceC6485a.mo3785c(null);
                return;
            }
            try {
                U uMo32311apply = this.f7841f.mo32311apply(t9);
                Objects.requireNonNull(uMo32311apply, "The mapper function returned a null value.");
                interfaceC6485a.mo3785c((Object) uMo32311apply);
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                this.f15652b.cancel();
                onError(th2);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p415Th.InterfaceC6485a
        /* JADX INFO: renamed from: f */
        public final boolean mo3801f(T t9) {
            if (!this.f15654d) {
                int i10 = this.f15655e;
                InterfaceC6485a<? super R> interfaceC6485a = this.f15651a;
                if (i10 != 0) {
                    interfaceC6485a.mo3801f(null);
                    return true;
                }
                try {
                    U uMo32311apply = this.f7841f.mo32311apply(t9);
                    Objects.requireNonNull(uMo32311apply, "The mapper function returned a null value.");
                    return interfaceC6485a.mo3801f((Object) uMo32311apply);
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    this.f15652b.cancel();
                    onError(th2);
                }
            }
            return true;
        }

        @Override // p415Th.InterfaceC6491g
        public final U poll() throws Throwable {
            T tPoll = this.f15653c.poll();
            if (tPoll == null) {
                return null;
            }
            U uMo32311apply = this.f7841f.mo32311apply(tPoll);
            Objects.requireNonNull(uMo32311apply, "The mapper function returned a null value.");
            return uMo32311apply;
        }
    }

    /* JADX INFO: renamed from: Ih.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U> extends AbstractC4664b<T, U> {

        /* JADX INFO: renamed from: f */
        public final InterfaceC0875g<? super T, ? extends U> f7842f;

        public b(InterfaceC25920f interfaceC25920f, InterfaceC0875g interfaceC0875g) {
            super(interfaceC25920f);
            this.f7842f = interfaceC0875g;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (this.f15659d) {
                return;
            }
            int i10 = this.f15660e;
            InterfaceC25920f interfaceC25920f = this.f15656a;
            if (i10 != 0) {
                interfaceC25920f.mo3785c(null);
                return;
            }
            try {
                U uMo32311apply = this.f7842f.mo32311apply(t9);
                Objects.requireNonNull(uMo32311apply, "The mapper function returned a null value.");
                interfaceC25920f.mo3785c(uMo32311apply);
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                this.f15657b.cancel();
                onError(th2);
            }
        }

        @Override // p415Th.InterfaceC6491g
        public final U poll() throws Throwable {
            T tPoll = this.f15658c.poll();
            if (tPoll == null) {
                return null;
            }
            U uMo32311apply = this.f7842f.mo32311apply(tPoll);
            Objects.requireNonNull(uMo32311apply, "The mapper function returned a null value.");
            return uMo32311apply;
        }
    }

    public C2415m(AbstractC25917c<T> abstractC25917c, InterfaceC0875g<? super T, ? extends U> interfaceC0875g) {
        super(abstractC25917c);
        this.f7840c = interfaceC0875g;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        boolean z10 = interfaceC25920f instanceof InterfaceC6485a;
        InterfaceC0875g<? super T, ? extends U> interfaceC0875g = this.f7840c;
        AbstractC25917c<T> abstractC25917c = this.f7721b;
        if (z10) {
            abstractC25917c.m32270g(new a((InterfaceC6485a) interfaceC25920f, interfaceC0875g));
        } else {
            abstractC25917c.m32270g(new b(interfaceC25920f, interfaceC0875g));
        }
    }
}
