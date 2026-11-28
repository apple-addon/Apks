package Ih;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<T> extends Ch.a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.c f7783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<b<T>> f7785d = new AtomicReference<>();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicLong implements zk.c {
        private static final long serialVersionUID = 2845000326761540265L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T> f7787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f7788c;

        public a(p522zh.f fVar, b bVar) {
            this.f7786a = fVar;
            this.f7787b = bVar;
        }

        public final boolean a() {
            return get() == Long.MIN_VALUE;
        }

        @Override // zk.c
        public final void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                b<T> bVar = this.f7787b;
                bVar.h(this);
                bVar.g();
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            long j11;
            if (Qh.g.g(j10)) {
                do {
                    j11 = get();
                    if (j11 == Long.MIN_VALUE || j11 == Long.MAX_VALUE) {
                        break;
                    }
                } while (!compareAndSet(j11, com.apple.android.music.library3.librarypin.q.e(j11, j10)));
                this.f7787b.g();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AtomicInteger implements p522zh.f<T>, Ah.b {
        private static final long serialVersionUID = -1672047311619175801L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReference<b<T>> f7790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<zk.c> f7791b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicBoolean f7792c = new AtomicBoolean();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<a<T>[]> f7793d = new AtomicReference<>(l);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f7794e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile Th.g<T> f7795f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f7796g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f7797h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Throwable f7798j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f7799k;
        public static final a[] l = new a[0];

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a[] f7789x = new a[0];

        public b(AtomicReference<b<T>> atomicReference, int i10) {
            this.f7790a = atomicReference;
            this.f7794e = i10;
        }

        public final boolean a(boolean z10, boolean z11) {
            if (!z10 || !z11) {
                return false;
            }
            Throwable th2 = this.f7798j;
            if (th2 != null) {
                i(th2);
                return true;
            }
            for (a<T> aVar : this.f7793d.getAndSet(f7789x)) {
                if (!aVar.a()) {
                    aVar.f7786a.b();
                }
            }
            return true;
        }

        @Override // zk.b
        public final void b() {
            this.f7797h = true;
            g();
        }

        @Override // zk.b
        public final void c(T t9) {
            if (this.f7796g != 0 || this.f7795f.offer(t9)) {
                g();
            } else {
                onError(new Bh.f());
            }
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.e(this.f7791b, cVar)) {
                if (cVar instanceof Th.d) {
                    Th.d dVar = (Th.d) cVar;
                    int iG = dVar.g(7);
                    if (iG == 1) {
                        this.f7796g = iG;
                        this.f7795f = dVar;
                        this.f7797h = true;
                        g();
                        return;
                    }
                    if (iG == 2) {
                        this.f7796g = iG;
                        this.f7795f = dVar;
                        cVar.s(this.f7794e);
                        return;
                    }
                }
                this.f7795f = new Th.h(this.f7794e);
                cVar.s(this.f7794e);
            }
        }

        @Override // Ah.b
        public final void dispose() {
            AtomicReference<b<T>> atomicReference;
            this.f7793d.getAndSet(f7789x);
            do {
                atomicReference = this.f7790a;
                if (atomicReference.compareAndSet(this, null)) {
                    break;
                }
            } while (atomicReference.get() == this);
            Qh.g.a(this.f7791b);
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f7793d.get() == f7789x;
        }

        public final void g() {
            if (getAndIncrement() != 0) {
                return;
            }
            Th.g<T> gVar = this.f7795f;
            int i10 = this.f7799k;
            int i11 = this.f7794e;
            int i12 = i11 - (i11 >> 2);
            boolean z10 = this.f7796g != 1;
            Th.g<T> gVar2 = gVar;
            int i13 = i10;
            int iAddAndGet = 1;
            while (true) {
                if (gVar2 != null) {
                    a<T>[] aVarArr = this.f7793d.get();
                    long jMin = Long.MAX_VALUE;
                    boolean z11 = false;
                    for (a<T> aVar : aVarArr) {
                        long j10 = aVar.get();
                        if (j10 != Long.MIN_VALUE) {
                            jMin = Math.min(j10 - aVar.f7788c, jMin);
                            z11 = true;
                        }
                    }
                    long j11 = 0;
                    if (!z11) {
                        jMin = 0;
                    }
                    while (true) {
                        if (jMin != j11) {
                            boolean z12 = this.f7797h;
                            try {
                                T tPoll = gVar2.poll();
                                boolean z13 = tPoll == null;
                                if (a(z12, z13)) {
                                    return;
                                }
                                if (!z13) {
                                    for (a<T> aVar2 : aVarArr) {
                                        if (!aVar2.a()) {
                                            aVar2.f7786a.c(tPoll);
                                            aVar2.f7788c++;
                                        }
                                    }
                                    if (z10 && (i13 = i13 + 1) == i12) {
                                        this.f7791b.get().s(i12);
                                        i13 = 0;
                                    }
                                    jMin--;
                                    if (aVarArr == this.f7793d.get()) {
                                        j11 = 0;
                                    }
                                }
                            } catch (Throwable th2) {
                                Bh.b.j(th2);
                                this.f7791b.get().cancel();
                                gVar2.clear();
                                this.f7797h = true;
                                i(th2);
                                return;
                            }
                        }
                        if (a(this.f7797h, gVar2.isEmpty())) {
                            return;
                        }
                    }
                }
                this.f7799k = i13;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (gVar2 == null) {
                    gVar2 = this.f7795f;
                }
            }
        }

        public final void h(a<T> aVar) {
            a<T>[] aVarArr;
            while (true) {
                AtomicReference<a<T>[]> atomicReference = this.f7793d;
                a<T>[] aVarArr2 = atomicReference.get();
                int length = aVarArr2.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (aVarArr2[i10] == aVar) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr = l;
                } else {
                    a<T>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr2, 0, aVarArr3, 0, i10);
                    System.arraycopy(aVarArr2, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                    aVarArr = aVarArr3;
                }
                while (!atomicReference.compareAndSet(aVarArr2, aVarArr)) {
                    if (atomicReference.get() != aVarArr2) {
                    }
                }
                return;
            }
        }

        public final void i(Throwable th2) {
            for (a<T> aVar : this.f7793d.getAndSet(f7789x)) {
                if (!aVar.a()) {
                    aVar.f7786a.onError(th2);
                }
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            if (this.f7797h) {
                Vh.a.a(th2);
                return;
            }
            this.f7798j = th2;
            this.f7797h = true;
            g();
        }
    }

    public r(p522zh.c cVar, int i10) {
        this.f7783b = cVar;
        this.f7784c = i10;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        b<T> bVar;
        loop0: while (true) {
            AtomicReference<b<T>> atomicReference = this.f7785d;
            bVar = atomicReference.get();
            if (bVar != null) {
                break;
            }
            b<T> bVar2 = new b<>(atomicReference, this.f7784c);
            do {
                if (atomicReference.compareAndSet(bVar, bVar2)) {
                    bVar = bVar2;
                    break loop0;
                }
            } while (atomicReference.get() == bVar);
        }
        a<T> aVar = new a<>(fVar, bVar);
        fVar.d(aVar);
        while (true) {
            AtomicReference<a<T>[]> atomicReference2 = bVar.f7793d;
            a<T>[] aVarArr = atomicReference2.get();
            if (aVarArr == b.f7789x) {
                Throwable th2 = bVar.f7798j;
                p522zh.f fVar2 = aVar.f7786a;
                if (th2 != null) {
                    fVar2.onError(th2);
                    return;
                } else {
                    fVar2.b();
                    return;
                }
            }
            int length = aVarArr.length;
            a<T>[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
            do {
                if (atomicReference2.compareAndSet(aVarArr, aVarArr2)) {
                    if (aVar.a()) {
                        bVar.h(aVar);
                        return;
                    } else {
                        bVar.g();
                        return;
                    }
                }
            } while (atomicReference2.get() == aVarArr);
        }
    }

    public final void i(Dh.e<? super Ah.b> eVar) {
        b<T> bVar;
        loop0: while (true) {
            AtomicReference<b<T>> atomicReference = this.f7785d;
            bVar = atomicReference.get();
            if (bVar != null && !bVar.e()) {
                break;
            }
            b<T> bVar2 = new b<>(atomicReference, this.f7784c);
            do {
                if (atomicReference.compareAndSet(bVar, bVar2)) {
                    bVar = bVar2;
                    break loop0;
                }
            } while (atomicReference.get() == bVar);
        }
        AtomicBoolean atomicBoolean = bVar.f7792c;
        boolean z10 = false;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            eVar.accept(bVar);
            if (z10) {
                this.f7783b.a(bVar);
            }
        } catch (Throwable th2) {
            Bh.b.j(th2);
            throw Rh.f.c(th2);
        }
    }

    public final void j() {
        AtomicReference<b<T>> atomicReference = this.f7785d;
        b<T> bVar = atomicReference.get();
        if (bVar == null || !bVar.e()) {
            return;
        }
        while (!atomicReference.compareAndSet(bVar, null) && atomicReference.get() == bVar) {
        }
    }
}
