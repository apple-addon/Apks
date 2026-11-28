package Ih;

import I3.C1283d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends p522zh.c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.e<T> f7685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p522zh.a f7686c;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7687a;

        static {
            int[] iArr = new int[p522zh.a.values().length];
            f7687a = iArr;
            try {
                iArr[p522zh.a.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7687a[p522zh.a.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7687a[p522zh.a.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7687a[p522zh.a.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends b<T> {
        private static final long serialVersionUID = 2427151001689639875L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Th.i<T> f7690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Throwable f7691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f7692e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicInteger f7693f;

        public c(p522zh.f fVar, int i10) {
            super(fVar);
            this.f7690c = new Th.i<>(i10);
            this.f7693f = new AtomicInteger();
        }

        @Override // Ih.e.b, p522zh.b
        public final void b() {
            this.f7692e = true;
            i();
        }

        @Override // p522zh.b
        public final void c(T t9) {
            if (this.f7692e || this.f7689b.e()) {
                return;
            }
            if (t9 == null) {
                e(Rh.f.a("onNext called with a null value."));
            } else {
                this.f7690c.offer(t9);
                i();
            }
        }

        @Override // Ih.e.b
        public final void f() {
            i();
        }

        @Override // Ih.e.b
        public final void g() {
            if (this.f7693f.getAndIncrement() == 0) {
                this.f7690c.clear();
            }
        }

        @Override // Ih.e.b
        public final boolean h(Throwable th2) {
            if (this.f7692e || this.f7689b.e()) {
                return false;
            }
            this.f7691d = th2;
            this.f7692e = true;
            i();
            return true;
        }

        public final void i() {
            if (this.f7693f.getAndIncrement() != 0) {
                return;
            }
            p522zh.f fVar = this.f7688a;
            Th.i<T> iVar = this.f7690c;
            int iAddAndGet = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f7689b.e()) {
                        iVar.clear();
                        return;
                    }
                    boolean z10 = this.f7692e;
                    T tPoll = iVar.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        Throwable th2 = this.f7691d;
                        if (th2 != null) {
                            d(th2);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    fVar.c(tPoll);
                    j11++;
                }
                if (j11 == j10) {
                    if (this.f7689b.e()) {
                        iVar.clear();
                        return;
                    }
                    boolean z12 = this.f7692e;
                    boolean zIsEmpty = iVar.isEmpty();
                    if (z12 && zIsEmpty) {
                        Throwable th3 = this.f7691d;
                        if (th3 != null) {
                            d(th3);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    com.apple.android.music.library3.librarypin.q.m(this, j11);
                }
                iAddAndGet = this.f7693f.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: renamed from: Ih.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0070e<T> extends h<T> {
        private static final long serialVersionUID = 338953216916120960L;

        @Override // Ih.e.h
        public final void i() {
            e(new Bh.c("create: Could not emit value due to lack of requests"));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> extends b<T> {
        private static final long serialVersionUID = 4023437720691792495L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReference<T> f7694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Throwable f7695d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f7696e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicInteger f7697f;

        public f(p522zh.f fVar) {
            super(fVar);
            this.f7694c = new AtomicReference<>();
            this.f7697f = new AtomicInteger();
        }

        @Override // Ih.e.b, p522zh.b
        public final void b() {
            this.f7696e = true;
            i();
        }

        @Override // p522zh.b
        public final void c(T t9) {
            if (this.f7696e || this.f7689b.e()) {
                return;
            }
            if (t9 == null) {
                e(Rh.f.a("onNext called with a null value."));
            } else {
                this.f7694c.set(t9);
                i();
            }
        }

        @Override // Ih.e.b
        public final void f() {
            i();
        }

        @Override // Ih.e.b
        public final void g() {
            if (this.f7697f.getAndIncrement() == 0) {
                this.f7694c.lazySet(null);
            }
        }

        @Override // Ih.e.b
        public final boolean h(Throwable th2) {
            if (this.f7696e || this.f7689b.e()) {
                return false;
            }
            this.f7695d = th2;
            this.f7696e = true;
            i();
            return true;
        }

        public final void i() {
            if (this.f7697f.getAndIncrement() != 0) {
                return;
            }
            p522zh.f fVar = this.f7688a;
            AtomicReference<T> atomicReference = this.f7694c;
            int iAddAndGet = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        break;
                    }
                    if (this.f7689b.e()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z10 = this.f7696e;
                    T andSet = atomicReference.getAndSet(null);
                    boolean z11 = andSet == null;
                    if (z10 && z11) {
                        Throwable th2 = this.f7695d;
                        if (th2 != null) {
                            d(th2);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    fVar.c(andSet);
                    j11++;
                }
                if (j11 == j10) {
                    if (this.f7689b.e()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z12 = this.f7696e;
                    boolean z13 = atomicReference.get() == null;
                    if (z12 && z13) {
                        Throwable th3 = this.f7695d;
                        if (th3 != null) {
                            d(th3);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    com.apple.android.music.library3.librarypin.q.m(this, j11);
                }
                iAddAndGet = this.f7697f.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> extends b<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        @Override // p522zh.b
        public final void c(T t9) {
            long j10;
            if (this.f7689b.e()) {
                return;
            }
            if (t9 == null) {
                e(Rh.f.a("onNext called with a null value."));
                return;
            }
            this.f7688a.c(t9);
            do {
                j10 = get();
                if (j10 == 0) {
                    return;
                }
            } while (!compareAndSet(j10, j10 - 1));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h<T> extends b<T> {
        private static final long serialVersionUID = 4127754106204442833L;

        @Override // p522zh.b
        public final void c(T t9) {
            if (this.f7689b.e()) {
                return;
            }
            if (t9 == null) {
                e(Rh.f.a("onNext called with a null value."));
            } else if (get() == 0) {
                i();
            } else {
                this.f7688a.c(t9);
                com.apple.android.music.library3.librarypin.q.m(this, 1L);
            }
        }

        public abstract void i();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T> extends AtomicInteger implements p522zh.d<T> {
        private static final long serialVersionUID = 4883307006032401862L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T> f7698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rh.c f7699b = new Rh.c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Th.i f7700c = new Th.i(16);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f7701d;

        public i(b<T> bVar) {
            this.f7698a = bVar;
        }

        public final void a() {
            b<T> bVar = this.f7698a;
            Th.i iVar = this.f7700c;
            Rh.c cVar = this.f7699b;
            int iAddAndGet = 1;
            while (!bVar.f7689b.e()) {
                if (cVar.get() != null) {
                    iVar.clear();
                    Throwable thA = cVar.a();
                    if (thA == null) {
                        bVar.b();
                        return;
                    } else {
                        if (thA != Rh.f.f18301a) {
                            bVar.e(thA);
                            return;
                        }
                        return;
                    }
                }
                boolean z10 = this.f7701d;
                Object objPoll = iVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    bVar.b();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    bVar.c((T) objPoll);
                }
            }
            iVar.clear();
        }

        @Override // p522zh.b
        public final void b() {
            if (this.f7698a.f7689b.e() || this.f7701d) {
                return;
            }
            this.f7701d = true;
            if (getAndIncrement() == 0) {
                a();
            }
        }

        @Override // p522zh.b
        public final void c(T t9) {
            if (this.f7698a.f7689b.e() || this.f7701d) {
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f7698a.c(t9);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                Th.i iVar = this.f7700c;
                synchronized (iVar) {
                    iVar.offer(t9);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            a();
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public final String toString() {
            return this.f7698a.toString();
        }
    }

    public e(p522zh.e<T> eVar, p522zh.a aVar) {
        this.f7685b = eVar;
        this.f7686c = aVar;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        b gVar;
        int i10 = a.f7687a[this.f7686c.ordinal()];
        if (i10 == 1) {
            gVar = new g(fVar);
        } else if (i10 == 2) {
            gVar = new C0070e(fVar);
        } else if (i10 != 3) {
            gVar = i10 != 4 ? new c(fVar, p522zh.c.f87519a) : new f(fVar);
        } else {
            gVar = new d(fVar);
        }
        fVar.d(gVar);
        try {
            this.f7685b.d(gVar);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            gVar.e(th2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> extends AtomicLong implements p522zh.d<T>, zk.c {
        private static final long serialVersionUID = 7326289992464377023L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Eh.e f7689b = new Eh.e();

        public b(p522zh.f fVar) {
            this.f7688a = fVar;
        }

        public final void a() {
            Eh.e eVar = this.f7689b;
            if (eVar.e()) {
                return;
            }
            try {
                this.f7688a.b();
            } finally {
                Eh.b.a(eVar);
            }
        }

        @Override // p522zh.b
        public void b() {
            a();
        }

        @Override // zk.c
        public final void cancel() {
            Eh.e eVar = this.f7689b;
            eVar.getClass();
            Eh.b.a(eVar);
            g();
        }

        public final boolean d(Throwable th2) {
            Eh.e eVar = this.f7689b;
            if (eVar.e()) {
                return false;
            }
            try {
                this.f7688a.onError(th2);
                return true;
            } finally {
                Eh.b.a(eVar);
            }
        }

        public final void e(Throwable th2) {
            if (h(th2)) {
                return;
            }
            Vh.a.a(th2);
        }

        public boolean h(Throwable th2) {
            return d(th2);
        }

        @Override // zk.c
        public final void s(long j10) {
            if (Qh.g.g(j10)) {
                com.apple.android.music.library3.librarypin.q.d(this, j10);
                f();
            }
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public final String toString() {
            return C1283d.d(getClass().getSimpleName(), "{", super.toString(), "}");
        }

        public void f() {
        }

        public void g() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends h<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        @Override // Ih.e.h
        public final void i() {
        }
    }
}
