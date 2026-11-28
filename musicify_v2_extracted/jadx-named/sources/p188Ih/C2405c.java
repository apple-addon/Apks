package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p039Bh.C0405c;
import p1000zh.AbstractC25917c;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p105Eh.EnumC1101b;
import p290Nh.C4001a;
import p311Oh.C4505b;
import p332Ph.AbstractC4666d;
import p349Qd.C4787b;
import p353Qh.EnumC4807d;
import p353Qh.EnumC4810g;
import p374Rh.EnumC5430b;
import p514Yh.C7995a;

/* JADX INFO: renamed from: Ih.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2405c<T, U extends Collection<? super T>> extends AbstractC2404b<T, U> {

    /* JADX INFO: renamed from: c */
    public final long f7722c;

    /* JADX INFO: renamed from: d */
    public final long f7723d;

    /* JADX INFO: renamed from: e */
    public final TimeUnit f7724e;

    /* JADX INFO: renamed from: f */
    public final C4505b f7725f;

    /* JADX INFO: renamed from: g */
    public final EnumC5430b f7726g;

    /* JADX INFO: renamed from: h */
    public final int f7727h;

    /* JADX INFO: renamed from: Ih.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U extends Collection<? super T>> extends AbstractC4666d<T, U, U> implements InterfaceC25951c, Runnable, InterfaceC0136b {

        /* JADX INFO: renamed from: H */
        public InterfaceC0136b f7728H;

        /* JADX INFO: renamed from: L */
        public InterfaceC25951c f7729L;

        /* JADX INFO: renamed from: M */
        public long f7730M;

        /* JADX INFO: renamed from: Q */
        public long f7731Q;

        /* JADX INFO: renamed from: h */
        public final EnumC5430b f7732h;

        /* JADX INFO: renamed from: j */
        public final long f7733j;

        /* JADX INFO: renamed from: k */
        public final TimeUnit f7734k;

        /* JADX INFO: renamed from: l */
        public final int f7735l;

        /* JADX INFO: renamed from: x */
        public final AbstractC25926l.b f7736x;

        /* JADX INFO: renamed from: y */
        public U f7737y;

        public a(C7995a c7995a, EnumC5430b enumC5430b, long j10, TimeUnit timeUnit, int i10, AbstractC25926l.b bVar) {
            super(c7995a, new C4001a());
            this.f7732h = enumC5430b;
            this.f7733j = j10;
            this.f7734k = timeUnit;
            this.f7735l = i10;
            this.f7736x = bVar;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            U u9;
            synchronized (this) {
                u9 = this.f7737y;
                this.f7737y = null;
            }
            if (u9 != null) {
                this.f15671e.offer(u9);
                this.f15673g = true;
                if (m6918t()) {
                    C4787b.m7062f(this.f15671e, this.f15670d, this, this);
                }
                this.f7736x.dispose();
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            synchronized (this) {
                try {
                    U u9 = this.f7737y;
                    if (u9 == null) {
                        return;
                    }
                    u9.add(t9);
                    if (u9.size() < this.f7735l) {
                        return;
                    }
                    this.f7737y = null;
                    this.f7730M++;
                    m6919u(u9, this);
                    try {
                        this.f7732h.getClass();
                        ArrayList arrayList = new ArrayList();
                        synchronized (this) {
                            this.f7737y = arrayList;
                            this.f7731Q++;
                        }
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        cancel();
                        this.f15670d.onError(th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            if (this.f15672f) {
                return;
            }
            this.f15672f = true;
            dispose();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            C7995a c7995a = this.f15670d;
            if (EnumC4810g.m7091n(this.f7729L, interfaceC25951c)) {
                this.f7729L = interfaceC25951c;
                try {
                    this.f7732h.getClass();
                    this.f7737y = new ArrayList();
                    c7995a.mo3781d(this);
                    TimeUnit timeUnit = this.f7734k;
                    AbstractC25926l.b bVar = this.f7736x;
                    long j10 = this.f7733j;
                    this.f7728H = bVar.m32285d(this, j10, j10, timeUnit);
                    interfaceC25951c.mo3783s(Long.MAX_VALUE);
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    this.f7736x.dispose();
                    interfaceC25951c.cancel();
                    EnumC4807d.m7085a(th2, c7995a);
                }
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            synchronized (this) {
                this.f7737y = null;
            }
            this.f7729L.cancel();
            this.f7736x.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f7736x.mo318e();
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            synchronized (this) {
                this.f7737y = null;
            }
            this.f15670d.onError(th2);
            this.f7736x.dispose();
        }

        @Override // p332Ph.AbstractC4666d
        /* JADX INFO: renamed from: r */
        public final void mo3786r(C7995a c7995a, Object obj) {
            c7995a.mo3785c((Collection) obj);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f7732h.getClass();
                ArrayList arrayList = new ArrayList();
                synchronized (this) {
                    U u9 = this.f7737y;
                    if (u9 != null && this.f7730M == this.f7731Q) {
                        this.f7737y = arrayList;
                        m6919u(u9, this);
                    }
                }
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                cancel();
                this.f15670d.onError(th2);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10)) {
                C13019q.m16756d(this.f15669c, j10);
            }
        }
    }

    /* JADX INFO: renamed from: Ih.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U extends Collection<? super T>> extends AbstractC4666d<T, U, U> implements InterfaceC25951c, Runnable, InterfaceC0136b {

        /* JADX INFO: renamed from: H */
        public final AtomicReference<InterfaceC0136b> f7738H;

        /* JADX INFO: renamed from: h */
        public final EnumC5430b f7739h;

        /* JADX INFO: renamed from: j */
        public final long f7740j;

        /* JADX INFO: renamed from: k */
        public final TimeUnit f7741k;

        /* JADX INFO: renamed from: l */
        public final C4505b f7742l;

        /* JADX INFO: renamed from: x */
        public InterfaceC25951c f7743x;

        /* JADX INFO: renamed from: y */
        public U f7744y;

        public b(C7995a c7995a, EnumC5430b enumC5430b, long j10, TimeUnit timeUnit, C4505b c4505b) {
            super(c7995a, new C4001a());
            this.f7738H = new AtomicReference<>();
            this.f7739h = enumC5430b;
            this.f7740j = j10;
            this.f7741k = timeUnit;
            this.f7742l = c4505b;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            EnumC1101b.m1809a(this.f7738H);
            synchronized (this) {
                try {
                    U u9 = this.f7744y;
                    if (u9 == null) {
                        return;
                    }
                    this.f7744y = null;
                    this.f15671e.offer(u9);
                    this.f15673g = true;
                    if (m6918t()) {
                        C4787b.m7062f(this.f15671e, this.f15670d, null, this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            synchronized (this) {
                try {
                    U u9 = this.f7744y;
                    if (u9 != null) {
                        u9.add(t9);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            this.f15672f = true;
            this.f7743x.cancel();
            EnumC1101b.m1809a(this.f7738H);
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f7743x, interfaceC25951c)) {
                this.f7743x = interfaceC25951c;
                try {
                    this.f7739h.getClass();
                    this.f7744y = new ArrayList();
                    this.f15670d.mo3781d(this);
                    if (this.f15672f) {
                        return;
                    }
                    interfaceC25951c.mo3783s(Long.MAX_VALUE);
                    C4505b c4505b = this.f7742l;
                    long j10 = this.f7740j;
                    InterfaceC0136b interfaceC0136bM6836e = c4505b.m6836e(this, j10, j10, this.f7741k);
                    AtomicReference<InterfaceC0136b> atomicReference = this.f7738H;
                    while (!atomicReference.compareAndSet(null, interfaceC0136bM6836e)) {
                        if (atomicReference.get() != null) {
                            interfaceC0136bM6836e.dispose();
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    cancel();
                    EnumC4807d.m7085a(th2, this.f15670d);
                }
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            cancel();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f7738H.get() == EnumC1101b.DISPOSED;
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            EnumC1101b.m1809a(this.f7738H);
            synchronized (this) {
                this.f7744y = null;
            }
            this.f15670d.onError(th2);
        }

        @Override // p332Ph.AbstractC4666d
        /* JADX INFO: renamed from: r */
        public final void mo3786r(C7995a c7995a, Object obj) {
            this.f15670d.mo3785c((Collection) obj);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f7739h.getClass();
                ArrayList arrayList = new ArrayList();
                synchronized (this) {
                    try {
                        U u9 = this.f7744y;
                        if (u9 == null) {
                            return;
                        }
                        this.f7744y = arrayList;
                        AtomicInteger atomicInteger = this.f15668b;
                        boolean z10 = false;
                        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
                            z10 = true;
                        }
                        C7995a c7995a = this.f15670d;
                        C4001a c4001a = this.f15671e;
                        if (z10) {
                            long j10 = this.f15669c.get();
                            if (j10 == 0) {
                                cancel();
                                c7995a.onError(new C0405c("Could not emit value due to lack of requests"));
                                return;
                            } else {
                                mo3786r(c7995a, u9);
                                if (j10 != Long.MAX_VALUE) {
                                    this.f15669c.addAndGet(-1L);
                                }
                                if (this.f15668b.addAndGet(-1) == 0) {
                                    return;
                                }
                            }
                        } else {
                            c4001a.offer(u9);
                            if (!m6918t()) {
                                return;
                            }
                        }
                        C4787b.m7062f(c4001a, c7995a, this, this);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                cancel();
                this.f15670d.onError(th3);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10)) {
                C13019q.m16756d(this.f15669c, j10);
            }
        }
    }

    /* JADX INFO: renamed from: Ih.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T, U extends Collection<? super T>> extends AbstractC4666d<T, U, U> implements InterfaceC25951c, Runnable {

        /* JADX INFO: renamed from: H */
        public InterfaceC25951c f7745H;

        /* JADX INFO: renamed from: h */
        public final EnumC5430b f7746h;

        /* JADX INFO: renamed from: j */
        public final long f7747j;

        /* JADX INFO: renamed from: k */
        public final long f7748k;

        /* JADX INFO: renamed from: l */
        public final TimeUnit f7749l;

        /* JADX INFO: renamed from: x */
        public final AbstractC25926l.b f7750x;

        /* JADX INFO: renamed from: y */
        public final LinkedList f7751y;

        /* JADX INFO: renamed from: Ih.c$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final U f7752a;

            public a(U u9) {
                this.f7752a = u9;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (c.this) {
                    c.this.f7751y.remove(this.f7752a);
                }
                c cVar = c.this;
                cVar.m6919u(this.f7752a, cVar.f7750x);
            }
        }

        public c(C7995a c7995a, EnumC5430b enumC5430b, long j10, long j11, TimeUnit timeUnit, AbstractC25926l.b bVar) {
            super(c7995a, new C4001a());
            this.f7746h = enumC5430b;
            this.f7747j = j10;
            this.f7748k = j11;
            this.f7749l = timeUnit;
            this.f7750x = bVar;
            this.f7751y = new LinkedList();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f7751y);
                this.f7751y.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f15671e.offer((Collection) it.next());
            }
            this.f15673g = true;
            if (m6918t()) {
                C4787b.m7062f(this.f15671e, this.f15670d, this.f7750x, this);
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            synchronized (this) {
                try {
                    Iterator it = this.f7751y.iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(t9);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            this.f15672f = true;
            this.f7745H.cancel();
            this.f7750x.dispose();
            synchronized (this) {
                this.f7751y.clear();
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            AbstractC25926l.b bVar = this.f7750x;
            C7995a c7995a = this.f15670d;
            if (EnumC4810g.m7091n(this.f7745H, interfaceC25951c)) {
                this.f7745H = interfaceC25951c;
                try {
                    this.f7746h.getClass();
                    ArrayList arrayList = new ArrayList();
                    this.f7751y.add(arrayList);
                    c7995a.mo3781d(this);
                    interfaceC25951c.mo3783s(Long.MAX_VALUE);
                    TimeUnit timeUnit = this.f7749l;
                    AbstractC25926l.b bVar2 = this.f7750x;
                    long j10 = this.f7748k;
                    bVar2.m32285d(this, j10, j10, timeUnit);
                    bVar.mo6838c(new a(arrayList), this.f7747j, this.f7749l);
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    bVar.dispose();
                    interfaceC25951c.cancel();
                    EnumC4807d.m7085a(th2, c7995a);
                }
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            this.f15673g = true;
            this.f7750x.dispose();
            synchronized (this) {
                this.f7751y.clear();
            }
            this.f15670d.onError(th2);
        }

        @Override // p332Ph.AbstractC4666d
        /* JADX INFO: renamed from: r */
        public final void mo3786r(C7995a c7995a, Object obj) {
            c7995a.mo3785c((Collection) obj);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f15672f) {
                return;
            }
            try {
                this.f7746h.getClass();
                ArrayList arrayList = new ArrayList();
                synchronized (this) {
                    try {
                        if (this.f15672f) {
                            return;
                        }
                        this.f7751y.add(arrayList);
                        this.f7750x.mo6838c(new a(arrayList), this.f7747j, this.f7749l);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                cancel();
                this.f15670d.onError(th3);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10)) {
                C13019q.m16756d(this.f15669c, j10);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2405c(AbstractC25917c abstractC25917c, long j10, long j11, C4505b c4505b, EnumC5430b enumC5430b) {
        super(abstractC25917c);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f7722c = j10;
        this.f7723d = j11;
        this.f7724e = timeUnit;
        this.f7725f = c4505b;
        this.f7726g = enumC5430b;
        this.f7727h = Log.LOG_LEVEL_OFF;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        long j10 = this.f7722c;
        long j11 = this.f7723d;
        AbstractC25917c<T> abstractC25917c = this.f7721b;
        if (j10 == j11 && this.f7727h == Integer.MAX_VALUE) {
            abstractC25917c.m32270g(new b(new C7995a(interfaceC25920f), this.f7726g, j10, this.f7724e, this.f7725f));
            return;
        }
        AbstractC25926l.b bVarMo6834b = this.f7725f.mo6834b();
        long j12 = this.f7722c;
        long j13 = this.f7723d;
        if (j12 == j13) {
            abstractC25917c.m32270g(new a(new C7995a(interfaceC25920f), this.f7726g, j12, this.f7724e, this.f7727h, bVarMo6834b));
        } else {
            abstractC25917c.m32270g(new c(new C7995a(interfaceC25920f), this.f7726g, j12, j13, this.f7724e, bVarMo6834b));
        }
    }
}
