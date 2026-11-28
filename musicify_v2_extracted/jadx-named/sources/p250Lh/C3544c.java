package p250Lh;

import com.apple.android.music.library3.librarypin.C13019q;
import de.AbstractC18125f;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p039Bh.C0408f;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25950b;
import p1003zk.InterfaceC25951c;
import p311Oh.C4509f;
import p353Qh.EnumC4810g;
import p415Th.C6492h;
import p415Th.InterfaceC6485a;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Lh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3544c<T> extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final C3542a f11929b;

    /* JADX INFO: renamed from: c */
    public final C4509f f11930c;

    /* JADX INFO: renamed from: d */
    public final int f11931d;

    /* JADX INFO: renamed from: Lh.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> extends AtomicInteger implements InterfaceC25920f<T>, InterfaceC25951c, Runnable {
        private static final long serialVersionUID = 9222303586456402150L;

        /* JADX INFO: renamed from: a */
        public final int f11932a;

        /* JADX INFO: renamed from: b */
        public final int f11933b;

        /* JADX INFO: renamed from: c */
        public final C6492h<T> f11934c;

        /* JADX INFO: renamed from: d */
        public final AbstractC25926l.b f11935d;

        /* JADX INFO: renamed from: e */
        public InterfaceC25951c f11936e;

        /* JADX INFO: renamed from: f */
        public volatile boolean f11937f;

        /* JADX INFO: renamed from: g */
        public Throwable f11938g;

        /* JADX INFO: renamed from: h */
        public final AtomicLong f11939h = new AtomicLong();

        /* JADX INFO: renamed from: j */
        public volatile boolean f11940j;

        /* JADX INFO: renamed from: k */
        public int f11941k;

        public a(int i10, C6492h<T> c6492h, AbstractC25926l.b bVar) {
            this.f11932a = i10;
            this.f11934c = c6492h;
            this.f11933b = i10 - (i10 >> 2);
            this.f11935d = bVar;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            if (this.f11937f) {
                return;
            }
            this.f11937f = true;
            if (getAndIncrement() == 0) {
                this.f11935d.mo6837b(this);
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (this.f11937f) {
                return;
            }
            if (!this.f11934c.offer(t9)) {
                this.f11936e.cancel();
                onError(new C0408f());
            } else if (getAndIncrement() == 0) {
                this.f11935d.mo6837b(this);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            if (this.f11940j) {
                return;
            }
            this.f11940j = true;
            this.f11936e.cancel();
            this.f11935d.dispose();
            if (getAndIncrement() == 0) {
                this.f11934c.clear();
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            if (this.f11937f) {
                C7220a.m9702a(th2);
                return;
            }
            this.f11938g = th2;
            this.f11937f = true;
            if (getAndIncrement() == 0) {
                this.f11935d.mo6837b(this);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10)) {
                C13019q.m16756d(this.f11939h, j10);
                if (getAndIncrement() == 0) {
                    this.f11935d.mo6837b(this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Lh.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25950b<? super T>[] f11942a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC25950b<T>[] f11943b;

        public b(InterfaceC25950b<? super T>[] interfaceC25950bArr, InterfaceC25950b<T>[] interfaceC25950bArr2) {
            this.f11942a = interfaceC25950bArr;
            this.f11943b = interfaceC25950bArr2;
        }
    }

    /* JADX INFO: renamed from: Lh.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = 1075119423897941642L;

        /* JADX INFO: renamed from: l */
        public final InterfaceC6485a<? super T> f11945l;

        public c(InterfaceC6485a<? super T> interfaceC6485a, int i10, C6492h<T> c6492h, AbstractC25926l.b bVar) {
            super(i10, c6492h, bVar);
            this.f11945l = interfaceC6485a;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f11936e, interfaceC25951c)) {
                this.f11936e = interfaceC25951c;
                this.f11945l.mo3781d(this);
                interfaceC25951c.mo3783s(this.f11932a);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2;
            int i10 = this.f11941k;
            C6492h<T> c6492h = this.f11934c;
            InterfaceC6485a<? super T> interfaceC6485a = this.f11945l;
            int i11 = this.f11933b;
            int iAddAndGet = 1;
            do {
                long j10 = this.f11939h.get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f11940j) {
                        c6492h.clear();
                        return;
                    }
                    boolean z10 = this.f11937f;
                    if (z10 && (th2 = this.f11938g) != null) {
                        c6492h.clear();
                        interfaceC6485a.onError(th2);
                        this.f11935d.dispose();
                        return;
                    }
                    T tPoll = c6492h.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        interfaceC6485a.mo3780b();
                        this.f11935d.dispose();
                        return;
                    } else {
                        if (z11) {
                            break;
                        }
                        if (interfaceC6485a.mo3801f(tPoll)) {
                            j11++;
                        }
                        i10++;
                        if (i10 == i11) {
                            this.f11936e.mo3783s(i10);
                            i10 = 0;
                        }
                    }
                }
                if (j11 == j10) {
                    if (this.f11940j) {
                        c6492h.clear();
                        return;
                    }
                    if (this.f11937f) {
                        Throwable th3 = this.f11938g;
                        if (th3 != null) {
                            c6492h.clear();
                            interfaceC6485a.onError(th3);
                            this.f11935d.dispose();
                            return;
                        } else if (c6492h.isEmpty()) {
                            interfaceC6485a.mo3780b();
                            this.f11935d.dispose();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    C13019q.m16765m(this.f11939h, j11);
                }
                this.f11941k = i10;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: renamed from: Lh.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends a<T> {
        private static final long serialVersionUID = 1075119423897941642L;

        /* JADX INFO: renamed from: l */
        public final InterfaceC25950b<? super T> f11946l;

        public d(InterfaceC25950b<? super T> interfaceC25950b, int i10, C6492h<T> c6492h, AbstractC25926l.b bVar) {
            super(i10, c6492h, bVar);
            this.f11946l = interfaceC25950b;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f11936e, interfaceC25951c)) {
                this.f11936e = interfaceC25951c;
                this.f11946l.mo3781d(this);
                interfaceC25951c.mo3783s(this.f11932a);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2;
            int i10 = this.f11941k;
            C6492h<T> c6492h = this.f11934c;
            InterfaceC25950b<? super T> interfaceC25950b = this.f11946l;
            int i11 = this.f11933b;
            int iAddAndGet = 1;
            while (true) {
                long j10 = this.f11939h.get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f11940j) {
                        c6492h.clear();
                        return;
                    }
                    boolean z10 = this.f11937f;
                    if (z10 && (th2 = this.f11938g) != null) {
                        c6492h.clear();
                        interfaceC25950b.onError(th2);
                        this.f11935d.dispose();
                        return;
                    }
                    T tPoll = c6492h.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        interfaceC25950b.mo3780b();
                        this.f11935d.dispose();
                        return;
                    } else {
                        if (z11) {
                            break;
                        }
                        interfaceC25950b.mo3785c(tPoll);
                        j11++;
                        i10++;
                        if (i10 == i11) {
                            this.f11936e.mo3783s(i10);
                            i10 = 0;
                        }
                    }
                }
                if (j11 == j10) {
                    if (this.f11940j) {
                        c6492h.clear();
                        return;
                    }
                    if (this.f11937f) {
                        Throwable th3 = this.f11938g;
                        if (th3 != null) {
                            c6492h.clear();
                            interfaceC25950b.onError(th3);
                            this.f11935d.dispose();
                            return;
                        } else if (c6492h.isEmpty()) {
                            interfaceC25950b.mo3780b();
                            this.f11935d.dispose();
                            return;
                        }
                    }
                }
                if (j11 != 0 && j10 != Long.MAX_VALUE) {
                    this.f11939h.addAndGet(-j11);
                }
                int i12 = get();
                if (i12 == iAddAndGet) {
                    this.f11941k = i10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i12;
                }
            }
        }
    }

    public C3544c(C3542a c3542a, C4509f c4509f, int i10) {
        super(6);
        this.f11929b = c3542a;
        this.f11930c = c4509f;
        this.f11931d = i10;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: a1 */
    public final int mo5472a1() {
        return this.f11929b.f11897c;
    }

    /* JADX INFO: renamed from: h1 */
    public final void m5475h1(int i10, InterfaceC25950b<? super T>[] interfaceC25950bArr, InterfaceC25950b<T>[] interfaceC25950bArr2, AbstractC25926l.b bVar) {
        InterfaceC25950b<? super T> interfaceC25950b = interfaceC25950bArr[i10];
        int i11 = this.f11931d;
        C6492h c6492h = new C6492h(i11);
        if (interfaceC25950b instanceof InterfaceC6485a) {
            interfaceC25950bArr2[i10] = new c((InterfaceC6485a) interfaceC25950b, i11, c6492h, bVar);
        } else {
            interfaceC25950bArr2[i10] = new d(interfaceC25950b, i11, c6492h, bVar);
        }
    }
}
