package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p039Bh.C0404b;
import p039Bh.C0405c;
import p1000zh.AbstractC25917c;
import p1000zh.EnumC25915a;
import p1000zh.InterfaceC25918d;
import p1000zh.InterfaceC25919e;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p105Eh.C1104e;
import p105Eh.EnumC1101b;
import p174I3.C2212d;
import p353Qh.EnumC4810g;
import p374Rh.C5431c;
import p374Rh.C5434f;
import p415Th.C6493i;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Ih.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2407e<T> extends AbstractC25917c<T> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC25919e<T> f7770b;

    /* JADX INFO: renamed from: c */
    public final EnumC25915a f7771c;

    /* JADX INFO: renamed from: Ih.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7772a;

        static {
            int[] iArr = new int[EnumC25915a.values().length];
            f7772a = iArr;
            try {
                iArr[EnumC25915a.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7772a[EnumC25915a.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7772a[EnumC25915a.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7772a[EnumC25915a.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: Ih.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends b<T> {
        private static final long serialVersionUID = 2427151001689639875L;

        /* JADX INFO: renamed from: c */
        public final C6493i<T> f7775c;

        /* JADX INFO: renamed from: d */
        public Throwable f7776d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f7777e;

        /* JADX INFO: renamed from: f */
        public final AtomicInteger f7778f;

        public c(InterfaceC25920f interfaceC25920f, int i10) {
            super(interfaceC25920f);
            this.f7775c = new C6493i<>(i10);
            this.f7778f = new AtomicInteger();
        }

        @Override // p188Ih.C2407e.b, p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: b */
        public final void mo3790b() {
            this.f7777e = true;
            m3797i();
        }

        @Override // p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: c */
        public final void mo3796c(T t9) {
            if (this.f7777e || this.f7774b.mo318e()) {
                return;
            }
            if (t9 == null) {
                m3792e(C5434f.m8060a("onNext called with a null value."));
            } else {
                this.f7775c.offer(t9);
                m3797i();
            }
        }

        @Override // p188Ih.C2407e.b
        /* JADX INFO: renamed from: f */
        public final void mo3793f() {
            m3797i();
        }

        @Override // p188Ih.C2407e.b
        /* JADX INFO: renamed from: g */
        public final void mo3794g() {
            if (this.f7778f.getAndIncrement() == 0) {
                this.f7775c.clear();
            }
        }

        @Override // p188Ih.C2407e.b
        /* JADX INFO: renamed from: h */
        public final boolean mo3795h(Throwable th2) {
            if (this.f7777e || this.f7774b.mo318e()) {
                return false;
            }
            this.f7776d = th2;
            this.f7777e = true;
            m3797i();
            return true;
        }

        /* JADX INFO: renamed from: i */
        public final void m3797i() {
            if (this.f7778f.getAndIncrement() != 0) {
                return;
            }
            InterfaceC25920f interfaceC25920f = this.f7773a;
            C6493i<T> c6493i = this.f7775c;
            int iAddAndGet = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f7774b.mo318e()) {
                        c6493i.clear();
                        return;
                    }
                    boolean z10 = this.f7777e;
                    T tPoll = c6493i.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        Throwable th2 = this.f7776d;
                        if (th2 != null) {
                            m3791d(th2);
                            return;
                        } else {
                            m3789a();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    interfaceC25920f.mo3785c(tPoll);
                    j11++;
                }
                if (j11 == j10) {
                    if (this.f7774b.mo318e()) {
                        c6493i.clear();
                        return;
                    }
                    boolean z12 = this.f7777e;
                    boolean zIsEmpty = c6493i.isEmpty();
                    if (z12 && zIsEmpty) {
                        Throwable th3 = this.f7776d;
                        if (th3 != null) {
                            m3791d(th3);
                            return;
                        } else {
                            m3789a();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    C13019q.m16765m(this, j11);
                }
                iAddAndGet = this.f7778f.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: renamed from: Ih.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends h<T> {
        private static final long serialVersionUID = 338953216916120960L;

        @Override // p188Ih.C2407e.h
        /* JADX INFO: renamed from: i */
        public final void mo3798i() {
            m3792e(new C0405c("create: Could not emit value due to lack of requests"));
        }
    }

    /* JADX INFO: renamed from: Ih.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> extends b<T> {
        private static final long serialVersionUID = 4023437720691792495L;

        /* JADX INFO: renamed from: c */
        public final AtomicReference<T> f7779c;

        /* JADX INFO: renamed from: d */
        public Throwable f7780d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f7781e;

        /* JADX INFO: renamed from: f */
        public final AtomicInteger f7782f;

        public f(InterfaceC25920f interfaceC25920f) {
            super(interfaceC25920f);
            this.f7779c = new AtomicReference<>();
            this.f7782f = new AtomicInteger();
        }

        @Override // p188Ih.C2407e.b, p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: b */
        public final void mo3790b() {
            this.f7781e = true;
            m3799i();
        }

        @Override // p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: c */
        public final void mo3796c(T t9) {
            if (this.f7781e || this.f7774b.mo318e()) {
                return;
            }
            if (t9 == null) {
                m3792e(C5434f.m8060a("onNext called with a null value."));
            } else {
                this.f7779c.set(t9);
                m3799i();
            }
        }

        @Override // p188Ih.C2407e.b
        /* JADX INFO: renamed from: f */
        public final void mo3793f() {
            m3799i();
        }

        @Override // p188Ih.C2407e.b
        /* JADX INFO: renamed from: g */
        public final void mo3794g() {
            if (this.f7782f.getAndIncrement() == 0) {
                this.f7779c.lazySet(null);
            }
        }

        @Override // p188Ih.C2407e.b
        /* JADX INFO: renamed from: h */
        public final boolean mo3795h(Throwable th2) {
            if (this.f7781e || this.f7774b.mo318e()) {
                return false;
            }
            this.f7780d = th2;
            this.f7781e = true;
            m3799i();
            return true;
        }

        /* JADX INFO: renamed from: i */
        public final void m3799i() {
            if (this.f7782f.getAndIncrement() != 0) {
                return;
            }
            InterfaceC25920f interfaceC25920f = this.f7773a;
            AtomicReference<T> atomicReference = this.f7779c;
            int iAddAndGet = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        break;
                    }
                    if (this.f7774b.mo318e()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z10 = this.f7781e;
                    T andSet = atomicReference.getAndSet(null);
                    boolean z11 = andSet == null;
                    if (z10 && z11) {
                        Throwable th2 = this.f7780d;
                        if (th2 != null) {
                            m3791d(th2);
                            return;
                        } else {
                            m3789a();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    interfaceC25920f.mo3785c(andSet);
                    j11++;
                }
                if (j11 == j10) {
                    if (this.f7774b.mo318e()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z12 = this.f7781e;
                    boolean z13 = atomicReference.get() == null;
                    if (z12 && z13) {
                        Throwable th3 = this.f7780d;
                        if (th3 != null) {
                            m3791d(th3);
                            return;
                        } else {
                            m3789a();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    C13019q.m16765m(this, j11);
                }
                iAddAndGet = this.f7782f.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: renamed from: Ih.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> extends b<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        @Override // p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: c */
        public final void mo3796c(T t9) {
            long j10;
            if (this.f7774b.mo318e()) {
                return;
            }
            if (t9 == null) {
                m3792e(C5434f.m8060a("onNext called with a null value."));
                return;
            }
            this.f7773a.mo3785c(t9);
            do {
                j10 = get();
                if (j10 == 0) {
                    return;
                }
            } while (!compareAndSet(j10, j10 - 1));
        }
    }

    /* JADX INFO: renamed from: Ih.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h<T> extends b<T> {
        private static final long serialVersionUID = 4127754106204442833L;

        @Override // p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: c */
        public final void mo3796c(T t9) {
            if (this.f7774b.mo318e()) {
                return;
            }
            if (t9 == null) {
                m3792e(C5434f.m8060a("onNext called with a null value."));
            } else if (get() == 0) {
                mo3798i();
            } else {
                this.f7773a.mo3785c(t9);
                C13019q.m16765m(this, 1L);
            }
        }

        /* JADX INFO: renamed from: i */
        public abstract void mo3798i();
    }

    /* JADX INFO: renamed from: Ih.e$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T> extends AtomicInteger implements InterfaceC25918d<T> {
        private static final long serialVersionUID = 4883307006032401862L;

        /* JADX INFO: renamed from: a */
        public final b<T> f7783a;

        /* JADX INFO: renamed from: b */
        public final C5431c f7784b = new C5431c();

        /* JADX INFO: renamed from: c */
        public final C6493i f7785c = new C6493i(16);

        /* JADX INFO: renamed from: d */
        public volatile boolean f7786d;

        public i(b<T> bVar) {
            this.f7783a = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m3800a() {
            b<T> bVar = this.f7783a;
            C6493i c6493i = this.f7785c;
            C5431c c5431c = this.f7784b;
            int iAddAndGet = 1;
            while (!bVar.f7774b.mo318e()) {
                if (c5431c.get() != null) {
                    c6493i.clear();
                    Throwable thM8054a = c5431c.m8054a();
                    if (thM8054a == null) {
                        bVar.mo3790b();
                        return;
                    } else {
                        if (thM8054a != C5434f.f18538a) {
                            bVar.m3792e(thM8054a);
                            return;
                        }
                        return;
                    }
                }
                boolean z10 = this.f7786d;
                Object objPoll = c6493i.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    bVar.mo3790b();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    bVar.mo3796c((T) objPoll);
                }
            }
            c6493i.clear();
        }

        @Override // p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: b */
        public final void mo3790b() {
            if (this.f7783a.f7774b.mo318e() || this.f7786d) {
                return;
            }
            this.f7786d = true;
            if (getAndIncrement() == 0) {
                m3800a();
            }
        }

        @Override // p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: c */
        public final void mo3796c(T t9) {
            if (this.f7783a.f7774b.mo318e() || this.f7786d) {
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f7783a.mo3796c(t9);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                C6493i c6493i = this.f7785c;
                synchronized (c6493i) {
                    c6493i.offer(t9);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m3800a();
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public final String toString() {
            return this.f7783a.toString();
        }
    }

    public C2407e(InterfaceC25919e<T> interfaceC25919e, EnumC25915a enumC25915a) {
        this.f7770b = interfaceC25919e;
        this.f7771c = enumC25915a;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        b gVar;
        int i10 = a.f7772a[this.f7771c.ordinal()];
        if (i10 == 1) {
            gVar = new g(interfaceC25920f);
        } else if (i10 == 2) {
            gVar = new e(interfaceC25920f);
        } else if (i10 != 3) {
            gVar = i10 != 4 ? new c(interfaceC25920f, AbstractC25917c.f89470a) : new f(interfaceC25920f);
        } else {
            gVar = new d(interfaceC25920f);
        }
        interfaceC25920f.mo3781d(gVar);
        try {
            this.f7770b.mo217d(gVar);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            gVar.m3792e(th2);
        }
    }

    /* JADX INFO: renamed from: Ih.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> extends AtomicLong implements InterfaceC25918d<T>, InterfaceC25951c {
        private static final long serialVersionUID = 7326289992464377023L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25920f f7773a;

        /* JADX INFO: renamed from: b */
        public final C1104e f7774b = new C1104e();

        public b(InterfaceC25920f interfaceC25920f) {
            this.f7773a = interfaceC25920f;
        }

        /* JADX INFO: renamed from: a */
        public final void m3789a() {
            C1104e c1104e = this.f7774b;
            if (c1104e.mo318e()) {
                return;
            }
            try {
                this.f7773a.mo3780b();
            } finally {
                EnumC1101b.m1809a(c1104e);
            }
        }

        @Override // p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: b */
        public void mo3790b() {
            m3789a();
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            C1104e c1104e = this.f7774b;
            c1104e.getClass();
            EnumC1101b.m1809a(c1104e);
            mo3794g();
        }

        /* JADX INFO: renamed from: d */
        public final boolean m3791d(Throwable th2) {
            C1104e c1104e = this.f7774b;
            if (c1104e.mo318e()) {
                return false;
            }
            try {
                this.f7773a.onError(th2);
                return true;
            } finally {
                EnumC1101b.m1809a(c1104e);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m3792e(Throwable th2) {
            if (mo3795h(th2)) {
                return;
            }
            C7220a.m9702a(th2);
        }

        /* JADX INFO: renamed from: h */
        public boolean mo3795h(Throwable th2) {
            return m3791d(th2);
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10)) {
                C13019q.m16756d(this, j10);
                mo3793f();
            }
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public final String toString() {
            return C2212d.m3577d(getClass().getSimpleName(), "{", super.toString(), "}");
        }

        /* JADX INFO: renamed from: f */
        public void mo3793f() {
        }

        /* JADX INFO: renamed from: g */
        public void mo3794g() {
        }
    }

    /* JADX INFO: renamed from: Ih.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends h<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        @Override // p188Ih.C2407e.h
        /* JADX INFO: renamed from: i */
        public final void mo3798i() {
        }
    }
}
