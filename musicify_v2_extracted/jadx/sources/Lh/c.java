package Lh;

import Oh.f;
import Qh.g;
import Th.h;
import com.apple.android.music.library3.librarypin.q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p082de.AbstractC4927f;
import p522zh.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lh.a f11792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f11793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11794d;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> extends AtomicInteger implements p522zh.f<T>, zk.c, Runnable {
        private static final long serialVersionUID = 9222303586456402150L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h<T> f11797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final l.b f11798d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public zk.c f11799e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f11800f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Throwable f11801g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AtomicLong f11802h = new AtomicLong();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f11803j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f11804k;

        public a(int i10, h<T> hVar, l.b bVar) {
            this.f11795a = i10;
            this.f11797c = hVar;
            this.f11796b = i10 - (i10 >> 2);
            this.f11798d = bVar;
        }

        @Override // zk.b
        public final void b() {
            if (this.f11800f) {
                return;
            }
            this.f11800f = true;
            if (getAndIncrement() == 0) {
                this.f11798d.b(this);
            }
        }

        @Override // zk.b
        public final void c(T t9) {
            if (this.f11800f) {
                return;
            }
            if (!this.f11797c.offer(t9)) {
                this.f11799e.cancel();
                onError(new Bh.f());
            } else if (getAndIncrement() == 0) {
                this.f11798d.b(this);
            }
        }

        @Override // zk.c
        public final void cancel() {
            if (this.f11803j) {
                return;
            }
            this.f11803j = true;
            this.f11799e.cancel();
            this.f11798d.dispose();
            if (getAndIncrement() == 0) {
                this.f11797c.clear();
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            if (this.f11800f) {
                Vh.a.a(th2);
                return;
            }
            this.f11801g = th2;
            this.f11800f = true;
            if (getAndIncrement() == 0) {
                this.f11798d.b(this);
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            if (g.g(j10)) {
                q.d(this.f11802h, j10);
                if (getAndIncrement() == 0) {
                    this.f11798d.b(this);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zk.b<? super T>[] f11805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final zk.b<T>[] f11806b;

        public b(zk.b<? super T>[] bVarArr, zk.b<T>[] bVarArr2) {
            this.f11805a = bVarArr;
            this.f11806b = bVarArr2;
        }
    }

    /* JADX INFO: renamed from: Lh.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0106c<T> extends a<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        public final Th.a<? super T> l;

        public C0106c(Th.a<? super T> aVar, int i10, h<T> hVar, l.b bVar) {
            super(i10, hVar, bVar);
            this.l = aVar;
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (g.n(this.f11799e, cVar)) {
                this.f11799e = cVar;
                this.l.d(this);
                cVar.s(this.f11795a);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2;
            int i10 = this.f11804k;
            h<T> hVar = this.f11797c;
            Th.a<? super T> aVar = this.l;
            int i11 = this.f11796b;
            int iAddAndGet = 1;
            do {
                long j10 = this.f11802h.get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f11803j) {
                        hVar.clear();
                        return;
                    }
                    boolean z10 = this.f11800f;
                    if (z10 && (th2 = this.f11801g) != null) {
                        hVar.clear();
                        aVar.onError(th2);
                        this.f11798d.dispose();
                        return;
                    }
                    T tPoll = hVar.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        aVar.b();
                        this.f11798d.dispose();
                        return;
                    } else {
                        if (z11) {
                            break;
                        }
                        if (aVar.f(tPoll)) {
                            j11++;
                        }
                        i10++;
                        if (i10 == i11) {
                            this.f11799e.s(i10);
                            i10 = 0;
                        }
                    }
                }
                if (j11 == j10) {
                    if (this.f11803j) {
                        hVar.clear();
                        return;
                    }
                    if (this.f11800f) {
                        Throwable th3 = this.f11801g;
                        if (th3 != null) {
                            hVar.clear();
                            aVar.onError(th3);
                            this.f11798d.dispose();
                            return;
                        } else if (hVar.isEmpty()) {
                            aVar.b();
                            this.f11798d.dispose();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    q.m(this.f11802h, j11);
                }
                this.f11804k = i10;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends a<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        public final zk.b<? super T> l;

        public d(zk.b<? super T> bVar, int i10, h<T> hVar, l.b bVar2) {
            super(i10, hVar, bVar2);
            this.l = bVar;
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (g.n(this.f11799e, cVar)) {
                this.f11799e = cVar;
                this.l.d(this);
                cVar.s(this.f11795a);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2;
            int i10 = this.f11804k;
            h<T> hVar = this.f11797c;
            zk.b<? super T> bVar = this.l;
            int i11 = this.f11796b;
            int iAddAndGet = 1;
            while (true) {
                long j10 = this.f11802h.get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f11803j) {
                        hVar.clear();
                        return;
                    }
                    boolean z10 = this.f11800f;
                    if (z10 && (th2 = this.f11801g) != null) {
                        hVar.clear();
                        bVar.onError(th2);
                        this.f11798d.dispose();
                        return;
                    }
                    T tPoll = hVar.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        bVar.b();
                        this.f11798d.dispose();
                        return;
                    } else {
                        if (z11) {
                            break;
                        }
                        bVar.c(tPoll);
                        j11++;
                        i10++;
                        if (i10 == i11) {
                            this.f11799e.s(i10);
                            i10 = 0;
                        }
                    }
                }
                if (j11 == j10) {
                    if (this.f11803j) {
                        hVar.clear();
                        return;
                    }
                    if (this.f11800f) {
                        Throwable th3 = this.f11801g;
                        if (th3 != null) {
                            hVar.clear();
                            bVar.onError(th3);
                            this.f11798d.dispose();
                            return;
                        } else if (hVar.isEmpty()) {
                            bVar.b();
                            this.f11798d.dispose();
                            return;
                        }
                    }
                }
                if (j11 != 0 && j10 != Long.MAX_VALUE) {
                    this.f11802h.addAndGet(-j11);
                }
                int i12 = get();
                if (i12 == iAddAndGet) {
                    this.f11804k = i10;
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

    public c(Lh.a aVar, f fVar, int i10) {
        super(6);
        this.f11792b = aVar;
        this.f11793c = fVar;
        this.f11794d = i10;
    }

    @Override // p082de.AbstractC4927f
    public final int a1() {
        return this.f11792b.f11761c;
    }

    public final void h1(int i10, zk.b<? super T>[] bVarArr, zk.b<T>[] bVarArr2, l.b bVar) {
        zk.b<? super T> bVar2 = bVarArr[i10];
        int i11 = this.f11794d;
        h hVar = new h(i11);
        if (bVar2 instanceof Th.a) {
            bVarArr2[i10] = new C0106c((Th.a) bVar2, i11, hVar, bVar);
        } else {
            bVarArr2[i10] = new d(bVar2, i11, hVar, bVar);
        }
    }
}
