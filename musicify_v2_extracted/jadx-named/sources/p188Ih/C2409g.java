package p188Ih;

import p039Bh.C0404b;
import p083Dh.InterfaceC0876h;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p332Ph.AbstractC4663a;
import p332Ph.AbstractC4664b;
import p415Th.InterfaceC6485a;
import p415Th.InterfaceC6488d;

/* JADX INFO: renamed from: Ih.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2409g<T> extends AbstractC2404b<T, T> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC0876h<? super T> f7788c;

    /* JADX INFO: renamed from: Ih.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC4663a<T, T> {

        /* JADX INFO: renamed from: f */
        public final InterfaceC0876h<? super T> f7789f;

        public a(InterfaceC6485a<? super T> interfaceC6485a, InterfaceC0876h<? super T> interfaceC0876h) {
            super(interfaceC6485a);
            this.f7789f = interfaceC0876h;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (mo3801f(t9)) {
                return;
            }
            this.f15652b.mo3783s(1L);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p415Th.InterfaceC6485a
        /* JADX INFO: renamed from: f */
        public final boolean mo3801f(T t9) {
            if (this.f15654d) {
                return false;
            }
            int i10 = this.f15655e;
            InterfaceC6485a<? super R> interfaceC6485a = this.f15651a;
            if (i10 != 0) {
                return interfaceC6485a.mo3801f(null);
            }
            try {
                return this.f7789f.test(t9) && interfaceC6485a.mo3801f((Object) t9);
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                this.f15652b.cancel();
                onError(th2);
                return true;
            }
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() throws Throwable {
            InterfaceC6488d<T> interfaceC6488d = this.f15653c;
            while (true) {
                T tPoll = interfaceC6488d.poll();
                if (tPoll == null) {
                    return null;
                }
                if (this.f7789f.test(tPoll)) {
                    return tPoll;
                }
                if (this.f15655e == 2) {
                    interfaceC6488d.mo3783s(1L);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ih.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AbstractC4664b<T, T> implements InterfaceC6485a<T> {

        /* JADX INFO: renamed from: f */
        public final InterfaceC0876h<? super T> f7790f;

        public b(InterfaceC25920f interfaceC25920f, InterfaceC0876h interfaceC0876h) {
            super(interfaceC25920f);
            this.f7790f = interfaceC0876h;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (mo3801f(t9)) {
                return;
            }
            this.f15657b.mo3783s(1L);
        }

        @Override // p415Th.InterfaceC6485a
        /* JADX INFO: renamed from: f */
        public final boolean mo3801f(T t9) {
            if (this.f15659d) {
                return false;
            }
            int i10 = this.f15660e;
            InterfaceC25920f interfaceC25920f = this.f15656a;
            if (i10 != 0) {
                interfaceC25920f.mo3785c(null);
                return true;
            }
            try {
                boolean zTest = this.f7790f.test(t9);
                if (zTest) {
                    interfaceC25920f.mo3785c(t9);
                }
                return zTest;
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                this.f15657b.cancel();
                onError(th2);
                return true;
            }
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() throws Throwable {
            InterfaceC6488d<T> interfaceC6488d = this.f15658c;
            while (true) {
                T tPoll = interfaceC6488d.poll();
                if (tPoll == null) {
                    return null;
                }
                if (this.f7790f.test(tPoll)) {
                    return tPoll;
                }
                if (this.f15660e == 2) {
                    interfaceC6488d.mo3783s(1L);
                }
            }
        }
    }

    public C2409g(AbstractC25917c<T> abstractC25917c, InterfaceC0876h<? super T> interfaceC0876h) {
        super(abstractC25917c);
        this.f7788c = interfaceC0876h;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        boolean z10 = interfaceC25920f instanceof InterfaceC6485a;
        InterfaceC0876h<? super T> interfaceC0876h = this.f7788c;
        AbstractC25917c<T> abstractC25917c = this.f7721b;
        if (z10) {
            abstractC25917c.m32270g(new a((InterfaceC6485a) interfaceC25920f, interfaceC0876h));
        } else {
            abstractC25917c.m32270g(new b(interfaceC25920f, interfaceC0876h));
        }
    }
}
