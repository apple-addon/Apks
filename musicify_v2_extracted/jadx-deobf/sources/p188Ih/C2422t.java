package p188Ih;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p105Eh.EnumC1101b;
import p353Qh.EnumC4810g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Ih.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2422t<T> extends AbstractC25917c<T> {

    /* JADX INFO: renamed from: b */
    public final C2420r f7895b;

    /* JADX INFO: renamed from: c */
    public final int f7896c;

    /* JADX INFO: renamed from: d */
    public a f7897d;

    /* JADX INFO: renamed from: Ih.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AtomicReference<InterfaceC0136b> implements Runnable, InterfaceC0873e<InterfaceC0136b> {
        private static final long serialVersionUID = -4552101107598366241L;

        /* JADX INFO: renamed from: a */
        public final C2422t<?> f7898a;

        /* JADX INFO: renamed from: b */
        public long f7899b;

        /* JADX INFO: renamed from: c */
        public boolean f7900c;

        /* JADX INFO: renamed from: d */
        public boolean f7901d;

        public a(C2422t<?> c2422t) {
            this.f7898a = c2422t;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(InterfaceC0136b interfaceC0136b) throws Throwable {
            EnumC1101b.m1811n(this, interfaceC0136b);
            synchronized (this.f7898a) {
                try {
                    if (this.f7901d) {
                        this.f7898a.f7895b.m3818j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f7898a.m3827j(this);
        }
    }

    /* JADX INFO: renamed from: Ih.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AtomicBoolean implements InterfaceC25920f<T>, InterfaceC25951c {
        private static final long serialVersionUID = -7419642935409022375L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25920f f7902a;

        /* JADX INFO: renamed from: b */
        public final C2422t<T> f7903b;

        /* JADX INFO: renamed from: c */
        public final a f7904c;

        /* JADX INFO: renamed from: d */
        public InterfaceC25951c f7905d;

        public b(InterfaceC25920f interfaceC25920f, C2422t c2422t, a aVar) {
            this.f7902a = interfaceC25920f;
            this.f7903b = c2422t;
            this.f7904c = aVar;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            if (compareAndSet(false, true)) {
                this.f7903b.m3826i(this.f7904c);
                this.f7902a.mo3780b();
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            this.f7902a.mo3785c(t9);
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            this.f7905d.cancel();
            if (compareAndSet(false, true)) {
                C2422t<T> c2422t = this.f7903b;
                a aVar = this.f7904c;
                synchronized (c2422t) {
                    try {
                        a aVar2 = c2422t.f7897d;
                        if (aVar2 != null && aVar2 == aVar) {
                            long j10 = aVar.f7899b - 1;
                            aVar.f7899b = j10;
                            if (j10 == 0 && aVar.f7900c) {
                                c2422t.m3827j(aVar);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f7905d, interfaceC25951c)) {
                this.f7905d = interfaceC25951c;
                this.f7902a.mo3781d(this);
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            if (!compareAndSet(false, true)) {
                C7220a.m9702a(th2);
            } else {
                this.f7903b.m3826i(this.f7904c);
                this.f7902a.onError(th2);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            this.f7905d.mo3783s(j10);
        }
    }

    public C2422t(C2420r c2420r) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.f7895b = c2420r;
        this.f7896c = 1;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        a aVar;
        boolean z10;
        synchronized (this) {
            try {
                aVar = this.f7897d;
                if (aVar == null) {
                    aVar = new a(this);
                    this.f7897d = aVar;
                }
                long j10 = aVar.f7899b + 1;
                aVar.f7899b = j10;
                if (aVar.f7900c || j10 != this.f7896c) {
                    z10 = false;
                } else {
                    z10 = true;
                    aVar.f7900c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f7895b.m32270g(new b(interfaceC25920f, this, aVar));
        if (z10) {
            this.f7895b.m3817i(aVar);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3826i(a aVar) {
        synchronized (this) {
            try {
                if (this.f7897d == aVar) {
                    aVar.getClass();
                    long j10 = aVar.f7899b - 1;
                    aVar.f7899b = j10;
                    if (j10 == 0) {
                        this.f7897d = null;
                        this.f7895b.m3818j();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3827j(a aVar) {
        synchronized (this) {
            try {
                if (aVar.f7899b == 0 && aVar == this.f7897d) {
                    this.f7897d = null;
                    InterfaceC0136b interfaceC0136b = aVar.get();
                    EnumC1101b.m1809a(aVar);
                    if (interfaceC0136b == null) {
                        aVar.f7901d = true;
                    } else {
                        this.f7895b.m3818j();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
