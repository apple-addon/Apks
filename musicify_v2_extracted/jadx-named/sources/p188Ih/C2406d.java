package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25949a;
import p1003zk.InterfaceC25951c;
import p332Ph.C4665c;
import p353Qh.EnumC4810g;
import p374Rh.C5431c;
import p374Rh.EnumC5433e;
import p415Th.C6493i;
import p415Th.InterfaceC6491g;

/* JADX INFO: renamed from: Ih.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2406d<T, R> extends AbstractC2404b<T, R> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC0875g<? super T, ? extends InterfaceC25949a<? extends R>> f7754c;

    /* JADX INFO: renamed from: d */
    public final int f7755d;

    /* JADX INFO: renamed from: e */
    public final int f7756e;

    /* JADX INFO: renamed from: f */
    public final EnumC5433e f7757f;

    /* JADX INFO: renamed from: Ih.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC25920f<T>, InterfaceC25951c {
        private static final long serialVersionUID = -4255299542215038287L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25920f f7758a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super T, ? extends InterfaceC25949a<? extends R>> f7759b;

        /* JADX INFO: renamed from: c */
        public final int f7760c;

        /* JADX INFO: renamed from: d */
        public final int f7761d;

        /* JADX INFO: renamed from: e */
        public final EnumC5433e f7762e;

        /* JADX INFO: renamed from: f */
        public final C5431c f7763f = new C5431c();

        /* JADX INFO: renamed from: g */
        public final AtomicLong f7764g = new AtomicLong();

        /* JADX INFO: renamed from: h */
        public final C6493i<C4665c<R>> f7765h;

        /* JADX INFO: renamed from: j */
        public InterfaceC25951c f7766j;

        /* JADX INFO: renamed from: k */
        public volatile boolean f7767k;

        /* JADX INFO: renamed from: l */
        public volatile boolean f7768l;

        /* JADX INFO: renamed from: x */
        public volatile C4665c<R> f7769x;

        public a(InterfaceC25920f interfaceC25920f, InterfaceC0875g interfaceC0875g, int i10, int i11, EnumC5433e enumC5433e) {
            this.f7758a = interfaceC25920f;
            this.f7759b = interfaceC0875g;
            this.f7760c = i10;
            this.f7761d = i11;
            this.f7762e = enumC5433e;
            this.f7765h = new C6493i<>(Math.min(i11, i10));
        }

        /* JADX INFO: renamed from: a */
        public final void m3787a() {
            C4665c<R> c4665c = this.f7769x;
            this.f7769x = null;
            if (c4665c != null) {
                EnumC4810g.m7088a(c4665c);
            }
            while (true) {
                C4665c<R> c4665cPoll = this.f7765h.poll();
                if (c4665cPoll == null) {
                    return;
                } else {
                    EnumC4810g.m7088a(c4665cPoll);
                }
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            this.f7768l = true;
            m3788e();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            try {
                InterfaceC25949a<? extends R> interfaceC25949aMo32311apply = this.f7759b.mo32311apply(t9);
                Objects.requireNonNull(interfaceC25949aMo32311apply, "The mapper returned a null Publisher");
                InterfaceC25949a<? extends R> interfaceC25949a = interfaceC25949aMo32311apply;
                C4665c<R> c4665c = new C4665c<>(this, this.f7761d);
                if (this.f7767k) {
                    return;
                }
                this.f7765h.offer(c4665c);
                interfaceC25949a.mo32265a(c4665c);
                if (this.f7767k) {
                    EnumC4810g.m7088a(c4665c);
                    if (getAndIncrement() == 0) {
                        do {
                            m3787a();
                        } while (decrementAndGet() != 0);
                    }
                }
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                this.f7766j.cancel();
                onError(th2);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            if (this.f7767k) {
                return;
            }
            this.f7767k = true;
            this.f7766j.cancel();
            this.f7763f.m8057d();
            if (getAndIncrement() == 0) {
                do {
                    m3787a();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f7766j, interfaceC25951c)) {
                this.f7766j = interfaceC25951c;
                this.f7758a.mo3781d(this);
                int i10 = this.f7760c;
                interfaceC25951c.mo3783s(i10 == Integer.MAX_VALUE ? Long.MAX_VALUE : i10);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m3788e() {
            C4665c<R> c4665cPoll;
            long j10;
            long j11;
            boolean z10;
            InterfaceC6491g<R> interfaceC6491g;
            if (getAndIncrement() != 0) {
                return;
            }
            C4665c<R> c4665c = this.f7769x;
            InterfaceC25920f interfaceC25920f = this.f7758a;
            EnumC5433e enumC5433e = this.f7762e;
            int iAddAndGet = 1;
            while (true) {
                long j12 = this.f7764g.get();
                if (c4665c != null) {
                    c4665cPoll = c4665c;
                } else {
                    if (enumC5433e != EnumC5433e.END && this.f7763f.get() != null) {
                        m3787a();
                        this.f7763f.m8059f(this.f7758a);
                        return;
                    }
                    boolean z11 = this.f7768l;
                    c4665cPoll = this.f7765h.poll();
                    if (z11 && c4665cPoll == null) {
                        this.f7763f.m8059f(this.f7758a);
                        return;
                    } else if (c4665cPoll != null) {
                        this.f7769x = c4665cPoll;
                    }
                }
                if (c4665cPoll == null || (interfaceC6491g = c4665cPoll.f15664d) == null) {
                    j10 = 0;
                    j11 = 0;
                    z10 = false;
                } else {
                    j11 = 0;
                    while (true) {
                        if (j11 == j12) {
                            j10 = 0;
                        } else {
                            if (this.f7767k) {
                                m3787a();
                                return;
                            }
                            if (enumC5433e == EnumC5433e.IMMEDIATE && this.f7763f.get() != null) {
                                this.f7769x = null;
                                EnumC4810g.m7088a(c4665cPoll);
                                m3787a();
                                this.f7763f.m8059f(this.f7758a);
                                return;
                            }
                            boolean z12 = c4665cPoll.f15665e;
                            j10 = 0;
                            try {
                                R rPoll = interfaceC6491g.poll();
                                boolean z13 = rPoll == null;
                                if (z12 && z13) {
                                    this.f7769x = null;
                                    this.f7766j.mo3783s(1L);
                                    c4665cPoll = null;
                                    z10 = true;
                                    break;
                                }
                                if (!z13) {
                                    interfaceC25920f.mo3785c(rPoll);
                                    j11++;
                                    c4665cPoll.mo3783s(1L);
                                }
                            } catch (Throwable th2) {
                                C0404b.m729j(th2);
                                this.f7769x = null;
                                EnumC4810g.m7088a(c4665cPoll);
                                m3787a();
                                interfaceC25920f.onError(th2);
                                return;
                            }
                        }
                        z10 = false;
                        break;
                    }
                    if (j11 == j12) {
                        if (this.f7767k) {
                            m3787a();
                            return;
                        }
                        if (enumC5433e == EnumC5433e.IMMEDIATE && this.f7763f.get() != null) {
                            this.f7769x = null;
                            c4665cPoll.getClass();
                            EnumC4810g.m7088a(c4665cPoll);
                            m3787a();
                            this.f7763f.m8059f(this.f7758a);
                            return;
                        }
                        boolean z14 = c4665cPoll.f15665e;
                        boolean zIsEmpty = interfaceC6491g.isEmpty();
                        if (z14 && zIsEmpty) {
                            this.f7769x = null;
                            this.f7766j.mo3783s(1L);
                            c4665cPoll = null;
                            z10 = true;
                        }
                    }
                }
                if (j11 != j10 && j12 != Long.MAX_VALUE) {
                    this.f7764g.addAndGet(-j11);
                }
                if (!z10 && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                    return;
                } else {
                    c4665c = c4665cPoll;
                }
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            if (this.f7763f.m8056c(th2)) {
                this.f7768l = true;
                m3788e();
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10)) {
                C13019q.m16756d(this.f7764g, j10);
                m3788e();
            }
        }
    }

    public C2406d(AbstractC25917c abstractC25917c, InterfaceC0875g interfaceC0875g, EnumC5433e enumC5433e) {
        super(abstractC25917c);
        this.f7754c = interfaceC0875g;
        this.f7755d = 8;
        this.f7756e = 1;
        this.f7757f = enumC5433e;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        this.f7721b.m32270g(new a(interfaceC25920f, this.f7754c, this.f7755d, this.f7756e, this.f7757f));
    }
}
