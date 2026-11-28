package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.concurrent.atomic.AtomicLong;
import p039Bh.C0404b;
import p039Bh.C0408f;
import p1000zh.AbstractC25917c;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25950b;
import p1003zk.InterfaceC25951c;
import p353Qh.AbstractC4804a;
import p353Qh.EnumC4810g;
import p415Th.C6492h;
import p415Th.InterfaceC6485a;
import p415Th.InterfaceC6488d;
import p415Th.InterfaceC6491g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Ih.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2416n<T> extends AbstractC2404b<T, T> {

    /* JADX INFO: renamed from: c */
    public final AbstractC25926l f7843c;

    /* JADX INFO: renamed from: d */
    public final int f7844d;

    /* JADX INFO: renamed from: Ih.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> extends AbstractC4804a<T> implements InterfaceC25920f<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;

        /* JADX INFO: renamed from: a */
        public final AbstractC25926l.b f7845a;

        /* JADX INFO: renamed from: b */
        public final int f7846b;

        /* JADX INFO: renamed from: c */
        public final int f7847c;

        /* JADX INFO: renamed from: d */
        public final AtomicLong f7848d = new AtomicLong();

        /* JADX INFO: renamed from: e */
        public InterfaceC25951c f7849e;

        /* JADX INFO: renamed from: f */
        public InterfaceC6491g<T> f7850f;

        /* JADX INFO: renamed from: g */
        public volatile boolean f7851g;

        /* JADX INFO: renamed from: h */
        public volatile boolean f7852h;

        /* JADX INFO: renamed from: j */
        public Throwable f7853j;

        /* JADX INFO: renamed from: k */
        public int f7854k;

        /* JADX INFO: renamed from: l */
        public long f7855l;

        /* JADX INFO: renamed from: x */
        public boolean f7856x;

        public a(AbstractC25926l.b bVar, int i10) {
            this.f7845a = bVar;
            this.f7846b = i10;
            this.f7847c = i10 - (i10 >> 2);
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            if (this.f7852h) {
                return;
            }
            this.f7852h = true;
            m3816k();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (this.f7852h) {
                return;
            }
            if (this.f7854k == 2) {
                m3816k();
                return;
            }
            if (!this.f7850f.offer(t9)) {
                this.f7849e.cancel();
                this.f7853j = new C0408f();
                this.f7852h = true;
            }
            m3816k();
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            if (this.f7851g) {
                return;
            }
            this.f7851g = true;
            this.f7849e.cancel();
            this.f7845a.dispose();
            if (this.f7856x || getAndIncrement() != 0) {
                return;
            }
            this.f7850f.clear();
        }

        @Override // p415Th.InterfaceC6491g
        public final void clear() {
            this.f7850f.clear();
        }

        /* JADX INFO: renamed from: e */
        public final boolean m3812e(boolean z10, boolean z11, InterfaceC25950b<?> interfaceC25950b) {
            if (this.f7851g) {
                clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th2 = this.f7853j;
            if (th2 != null) {
                this.f7851g = true;
                clear();
                interfaceC25950b.onError(th2);
                this.f7845a.dispose();
                return true;
            }
            if (!z11) {
                return false;
            }
            this.f7851g = true;
            interfaceC25950b.mo3780b();
            this.f7845a.dispose();
            return true;
        }

        @Override // p415Th.InterfaceC6487c
        /* JADX INFO: renamed from: g */
        public final int mo1814g(int i10) {
            this.f7856x = true;
            return 2;
        }

        /* JADX INFO: renamed from: h */
        public abstract void mo3813h();

        /* JADX INFO: renamed from: i */
        public abstract void mo3814i();

        @Override // p415Th.InterfaceC6491g
        public final boolean isEmpty() {
            return this.f7850f.isEmpty();
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo3815j();

        /* JADX INFO: renamed from: k */
        public final void m3816k() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.f7845a.mo6837b(this);
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            if (this.f7852h) {
                C7220a.m9702a(th2);
                return;
            }
            this.f7853j = th2;
            this.f7852h = true;
            m3816k();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f7856x) {
                mo3814i();
            } else if (this.f7854k == 1) {
                mo3815j();
            } else {
                mo3813h();
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10)) {
                C13019q.m16756d(this.f7848d, j10);
                m3816k();
            }
        }
    }

    /* JADX INFO: renamed from: Ih.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends a<T> {
        private static final long serialVersionUID = 644624475404284533L;

        /* JADX INFO: renamed from: H */
        public long f7857H;

        /* JADX INFO: renamed from: y */
        public final InterfaceC6485a<? super T> f7858y;

        public b(InterfaceC6485a interfaceC6485a, AbstractC25926l.b bVar, int i10) {
            super(bVar, i10);
            this.f7858y = interfaceC6485a;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f7849e, interfaceC25951c)) {
                this.f7849e = interfaceC25951c;
                if (interfaceC25951c instanceof InterfaceC6488d) {
                    InterfaceC6488d interfaceC6488d = (InterfaceC6488d) interfaceC25951c;
                    int iMo1814g = interfaceC6488d.mo1814g(7);
                    if (iMo1814g == 1) {
                        this.f7854k = 1;
                        this.f7850f = interfaceC6488d;
                        this.f7852h = true;
                        this.f7858y.mo3781d(this);
                        return;
                    }
                    if (iMo1814g == 2) {
                        this.f7854k = 2;
                        this.f7850f = interfaceC6488d;
                        this.f7858y.mo3781d(this);
                        interfaceC25951c.mo3783s(this.f7846b);
                        return;
                    }
                }
                this.f7850f = new C6492h(this.f7846b);
                this.f7858y.mo3781d(this);
                interfaceC25951c.mo3783s(this.f7846b);
            }
        }

        @Override // p188Ih.C2416n.a
        /* JADX INFO: renamed from: h */
        public final void mo3813h() {
            InterfaceC6485a<? super T> interfaceC6485a = this.f7858y;
            InterfaceC6491g<T> interfaceC6491g = this.f7850f;
            long j10 = this.f7855l;
            long j11 = this.f7857H;
            int iAddAndGet = 1;
            do {
                long j12 = this.f7848d.get();
                while (j10 != j12) {
                    boolean z10 = this.f7852h;
                    try {
                        T tPoll = interfaceC6491g.poll();
                        boolean z11 = tPoll == null;
                        if (m3812e(z10, z11, interfaceC6485a)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        if (interfaceC6485a.mo3801f(tPoll)) {
                            j10++;
                        }
                        j11++;
                        if (j11 == this.f7847c) {
                            this.f7849e.mo3783s(j11);
                            j11 = 0;
                        }
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        this.f7851g = true;
                        this.f7849e.cancel();
                        interfaceC6491g.clear();
                        interfaceC6485a.onError(th2);
                        this.f7845a.dispose();
                        return;
                    }
                }
                if (j10 == j12 && m3812e(this.f7852h, interfaceC6491g.isEmpty(), interfaceC6485a)) {
                    return;
                }
                this.f7855l = j10;
                this.f7857H = j11;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // p188Ih.C2416n.a
        /* JADX INFO: renamed from: i */
        public final void mo3814i() {
            int iAddAndGet = 1;
            while (!this.f7851g) {
                boolean z10 = this.f7852h;
                this.f7858y.mo3785c(null);
                if (z10) {
                    this.f7851g = true;
                    Throwable th2 = this.f7853j;
                    if (th2 != null) {
                        this.f7858y.onError(th2);
                    } else {
                        this.f7858y.mo3780b();
                    }
                    this.f7845a.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // p188Ih.C2416n.a
        /* JADX INFO: renamed from: j */
        public final void mo3815j() {
            InterfaceC6485a<? super T> interfaceC6485a = this.f7858y;
            InterfaceC6491g<T> interfaceC6491g = this.f7850f;
            long j10 = this.f7855l;
            int iAddAndGet = 1;
            do {
                long j11 = this.f7848d.get();
                while (j10 != j11) {
                    try {
                        T tPoll = interfaceC6491g.poll();
                        if (this.f7851g) {
                            return;
                        }
                        if (tPoll == null) {
                            this.f7851g = true;
                            interfaceC6485a.mo3780b();
                            this.f7845a.dispose();
                            return;
                        } else if (interfaceC6485a.mo3801f(tPoll)) {
                            j10++;
                        }
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        this.f7851g = true;
                        this.f7849e.cancel();
                        interfaceC6485a.onError(th2);
                        this.f7845a.dispose();
                        return;
                    }
                }
                if (this.f7851g) {
                    return;
                }
                if (interfaceC6491g.isEmpty()) {
                    this.f7851g = true;
                    interfaceC6485a.mo3780b();
                    this.f7845a.dispose();
                    return;
                }
                this.f7855l = j10;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() throws Throwable {
            T tPoll = this.f7850f.poll();
            if (tPoll != null && this.f7854k != 1) {
                long j10 = this.f7857H + 1;
                if (j10 == this.f7847c) {
                    this.f7857H = 0L;
                    this.f7849e.mo3783s(j10);
                    return tPoll;
                }
                this.f7857H = j10;
            }
            return tPoll;
        }
    }

    /* JADX INFO: renamed from: Ih.n$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = -4547113800637756442L;

        /* JADX INFO: renamed from: y */
        public final InterfaceC25920f f7859y;

        public c(InterfaceC25920f interfaceC25920f, AbstractC25926l.b bVar, int i10) {
            super(bVar, i10);
            this.f7859y = interfaceC25920f;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f7849e, interfaceC25951c)) {
                this.f7849e = interfaceC25951c;
                if (interfaceC25951c instanceof InterfaceC6488d) {
                    InterfaceC6488d interfaceC6488d = (InterfaceC6488d) interfaceC25951c;
                    int iMo1814g = interfaceC6488d.mo1814g(7);
                    if (iMo1814g == 1) {
                        this.f7854k = 1;
                        this.f7850f = interfaceC6488d;
                        this.f7852h = true;
                        this.f7859y.mo3781d(this);
                        return;
                    }
                    if (iMo1814g == 2) {
                        this.f7854k = 2;
                        this.f7850f = interfaceC6488d;
                        this.f7859y.mo3781d(this);
                        interfaceC25951c.mo3783s(this.f7846b);
                        return;
                    }
                }
                this.f7850f = new C6492h(this.f7846b);
                this.f7859y.mo3781d(this);
                interfaceC25951c.mo3783s(this.f7846b);
            }
        }

        @Override // p188Ih.C2416n.a
        /* JADX INFO: renamed from: h */
        public final void mo3813h() {
            InterfaceC25920f interfaceC25920f = this.f7859y;
            InterfaceC6491g<T> interfaceC6491g = this.f7850f;
            long j10 = this.f7855l;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.f7848d.get();
                while (j10 != jAddAndGet) {
                    boolean z10 = this.f7852h;
                    try {
                        T tPoll = interfaceC6491g.poll();
                        boolean z11 = tPoll == null;
                        if (m3812e(z10, z11, interfaceC25920f)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        interfaceC25920f.mo3785c(tPoll);
                        j10++;
                        if (j10 == this.f7847c) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.f7848d.addAndGet(-j10);
                            }
                            this.f7849e.mo3783s(j10);
                            j10 = 0;
                        }
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        this.f7851g = true;
                        this.f7849e.cancel();
                        interfaceC6491g.clear();
                        interfaceC25920f.onError(th2);
                        this.f7845a.dispose();
                        return;
                    }
                }
                if (j10 == jAddAndGet && m3812e(this.f7852h, interfaceC6491g.isEmpty(), interfaceC25920f)) {
                    return;
                }
                int i10 = get();
                if (iAddAndGet == i10) {
                    this.f7855l = j10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i10;
                }
            }
        }

        @Override // p188Ih.C2416n.a
        /* JADX INFO: renamed from: i */
        public final void mo3814i() {
            int iAddAndGet = 1;
            while (!this.f7851g) {
                boolean z10 = this.f7852h;
                this.f7859y.mo3785c(null);
                if (z10) {
                    this.f7851g = true;
                    Throwable th2 = this.f7853j;
                    if (th2 != null) {
                        this.f7859y.onError(th2);
                    } else {
                        this.f7859y.mo3780b();
                    }
                    this.f7845a.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // p188Ih.C2416n.a
        /* JADX INFO: renamed from: j */
        public final void mo3815j() {
            InterfaceC25920f interfaceC25920f = this.f7859y;
            InterfaceC6491g<T> interfaceC6491g = this.f7850f;
            long j10 = this.f7855l;
            int iAddAndGet = 1;
            do {
                long j11 = this.f7848d.get();
                while (j10 != j11) {
                    try {
                        T tPoll = interfaceC6491g.poll();
                        if (this.f7851g) {
                            return;
                        }
                        if (tPoll == null) {
                            this.f7851g = true;
                            interfaceC25920f.mo3780b();
                            this.f7845a.dispose();
                            return;
                        }
                        interfaceC25920f.mo3785c(tPoll);
                        j10++;
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        this.f7851g = true;
                        this.f7849e.cancel();
                        interfaceC25920f.onError(th2);
                        this.f7845a.dispose();
                        return;
                    }
                }
                if (this.f7851g) {
                    return;
                }
                if (interfaceC6491g.isEmpty()) {
                    this.f7851g = true;
                    interfaceC25920f.mo3780b();
                    this.f7845a.dispose();
                    return;
                }
                this.f7855l = j10;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() throws Throwable {
            T tPoll = this.f7850f.poll();
            if (tPoll != null && this.f7854k != 1) {
                long j10 = this.f7855l + 1;
                if (j10 == this.f7847c) {
                    this.f7855l = 0L;
                    this.f7849e.mo3783s(j10);
                    return tPoll;
                }
                this.f7855l = j10;
            }
            return tPoll;
        }
    }

    public C2416n(AbstractC25917c abstractC25917c, AbstractC25926l abstractC25926l, int i10) {
        super(abstractC25917c);
        this.f7843c = abstractC25926l;
        this.f7844d = i10;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        AbstractC25926l.b bVarMo6834b = this.f7843c.mo6834b();
        boolean z10 = interfaceC25920f instanceof InterfaceC6485a;
        int i10 = this.f7844d;
        AbstractC25917c<T> abstractC25917c = this.f7721b;
        if (z10) {
            abstractC25917c.m32270g(new b((InterfaceC6485a) interfaceC25920f, bVarMo6834b, i10));
        } else {
            abstractC25917c.m32270g(new c(interfaceC25920f, bVarMo6834b, i10));
        }
    }
}
