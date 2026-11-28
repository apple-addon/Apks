package Kh;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<T, U> extends Kh.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends p522zh.j<? extends U>> f11083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11085d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends AtomicReference<Ah.b> implements p522zh.k<U> {
        private static final long serialVersionUID = -4606175640614850599L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T, U> f11086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f11087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Th.g<U> f11088c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11089d;

        public a(b bVar) {
            this.f11086a = bVar;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) throws Throwable {
            if (Eh.b.o(this, bVar) && (bVar instanceof Th.b)) {
                Th.b bVar2 = (Th.b) bVar;
                int iG = bVar2.g(7);
                if (iG == 1) {
                    this.f11089d = iG;
                    this.f11088c = bVar2;
                    this.f11087b = true;
                    this.f11086a.g();
                    return;
                }
                if (iG == 2) {
                    this.f11089d = iG;
                    this.f11088c = bVar2;
                }
            }
        }

        @Override // p522zh.k
        public final void b() throws Throwable {
            this.f11087b = true;
            this.f11086a.g();
        }

        @Override // p522zh.k
        public final void c(U u9) throws Throwable {
            if (this.f11089d != 0) {
                this.f11086a.g();
                return;
            }
            b<T, U> bVar = this.f11086a;
            if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                bVar.f11093a.c(u9);
                if (bVar.decrementAndGet() == 0) {
                    return;
                }
            } else {
                Th.g iVar = this.f11088c;
                if (iVar == null) {
                    iVar = new Th.i(bVar.f11096d);
                    this.f11088c = iVar;
                }
                iVar.offer(u9);
                if (bVar.getAndIncrement() != 0) {
                    return;
                }
            }
            bVar.h();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) throws Throwable {
            if (this.f11086a.f11099g.c(th2)) {
                b<T, U> bVar = this.f11086a;
                bVar.getClass();
                bVar.f();
                this.f11087b = true;
                this.f11086a.g();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U> extends AtomicInteger implements Ah.b, p522zh.k<T> {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public static final a<?, ?>[] f11090L = new a[0];

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public static final a<?, ?>[] f11091M = new a[0];
        private static final long serialVersionUID = -2117620485640801370L;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f11092H;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super U> f11093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends p522zh.j<? extends U>> f11094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11096d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile Th.f<U> f11097e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f11098f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Rh.c f11099g = new Rh.c();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f11100h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AtomicReference<a<?, ?>[]> f11101j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Ah.b f11102k;
        public long l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f11103x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final ArrayDeque f11104y;

        public b(p522zh.k kVar, Dh.g gVar, int i10, int i11) {
            this.f11093a = kVar;
            this.f11094b = gVar;
            this.f11095c = i10;
            this.f11096d = i11;
            if (i10 != Integer.MAX_VALUE) {
                this.f11104y = new ArrayDeque(i10);
            }
            this.f11101j = new AtomicReference<>(f11090L);
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11102k, bVar)) {
                this.f11102k = bVar;
                this.f11093a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() throws Throwable {
            if (this.f11098f) {
                return;
            }
            this.f11098f = true;
            g();
        }

        @Override // p522zh.k
        public final void c(T t9) throws Throwable {
            if (this.f11098f) {
                return;
            }
            try {
                p522zh.j<? extends U> jVarMo3apply = this.f11094b.mo3apply(t9);
                Objects.requireNonNull(jVarMo3apply, "The mapper returned a null ObservableSource");
                p522zh.j<? extends U> jVar = jVarMo3apply;
                if (this.f11095c != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i10 = this.f11092H;
                            if (i10 == this.f11095c) {
                                this.f11104y.offer(jVar);
                                return;
                            }
                            this.f11092H = i10 + 1;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                j(jVar);
            } catch (Throwable th3) {
                Bh.b.j(th3);
                this.f11102k.dispose();
                onError(th3);
            }
        }

        public final boolean d() {
            if (this.f11100h) {
                return true;
            }
            if (this.f11099g.get() == null) {
                return false;
            }
            f();
            this.f11099g.e(this.f11093a);
            return true;
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11100h = true;
            if (f()) {
                this.f11099g.d();
            }
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11100h;
        }

        public final boolean f() {
            this.f11102k.dispose();
            AtomicReference<a<?, ?>[]> atomicReference = this.f11101j;
            a<?, ?>[] aVarArr = f11091M;
            a<?, ?>[] andSet = atomicReference.getAndSet(aVarArr);
            if (andSet == aVarArr) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.getClass();
                Eh.b.a(aVar);
            }
            return true;
        }

        public final void g() throws Throwable {
            if (getAndIncrement() == 0) {
                h();
            }
        }

        /* JADX WARN: Code duplicated, block: B:104:0x00c7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x00c6 A[PHI: r4
          0x00c6: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:57:0x00ac, B:66:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Multi-variable type inference failed */
        public final void h() throws Throwable {
            int size;
            boolean z10;
            p522zh.k<? super U> kVar = this.f11093a;
            int iAddAndGet = 1;
            while (!d()) {
                Th.f<U> fVar = this.f11097e;
                int i10 = 0;
                if (fVar != null) {
                    while (!d()) {
                        U uPoll = fVar.poll();
                        if (uPoll != null) {
                            kVar.c(uPoll);
                            i10++;
                        }
                    }
                    return;
                }
                if (i10 == 0) {
                    boolean z11 = this.f11098f;
                    Th.f<U> fVar2 = this.f11097e;
                    a<?, ?>[] aVarArr = this.f11101j.get();
                    int length = aVarArr.length;
                    if (this.f11095c != Integer.MAX_VALUE) {
                        synchronized (this) {
                            size = this.f11104y.size();
                        }
                    } else {
                        size = 0;
                    }
                    if (z11 && ((fVar2 == null || fVar2.isEmpty()) && length == 0 && size == 0)) {
                        this.f11099g.e(this.f11093a);
                        return;
                    }
                    if (length != 0) {
                        int iMin = Math.min(length - 1, this.f11103x);
                        for (int i11 = 0; i11 < length; i11++) {
                            if (d()) {
                                return;
                            }
                            a<T, U> aVar = aVarArr[iMin];
                            Th.g<U> gVar = aVar.f11088c;
                            if (gVar != null) {
                                do {
                                    try {
                                        U uPoll2 = gVar.poll();
                                        if (uPoll2 == null) {
                                            z10 = aVar.f11087b;
                                            Th.g<U> gVar2 = aVar.f11088c;
                                            if (z10 && (gVar2 == null || gVar2.isEmpty())) {
                                                i(aVar);
                                                i10++;
                                            }
                                            iMin++;
                                            if (iMin == length) {
                                                iMin = 0;
                                            }
                                        } else {
                                            kVar.c(uPoll2);
                                        }
                                    } catch (Throwable th2) {
                                        Bh.b.j(th2);
                                        Eh.b.a(aVar);
                                        this.f11099g.c(th2);
                                        if (d()) {
                                            return;
                                        }
                                        i(aVar);
                                        i10++;
                                        iMin++;
                                        if (iMin == length) {
                                        }
                                    }
                                } while (!d());
                                return;
                            }
                            z10 = aVar.f11087b;
                            Th.g<U> gVar3 = aVar.f11088c;
                            if (z10) {
                                i(aVar);
                                i10++;
                            }
                            iMin++;
                            if (iMin == length) {
                                iMin = 0;
                            }
                        }
                        this.f11103x = iMin;
                    }
                    if (i10 == 0) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else if (this.f11095c != Integer.MAX_VALUE) {
                        k(i10);
                    }
                } else if (this.f11095c != Integer.MAX_VALUE) {
                    k(i10);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void i(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            while (true) {
                AtomicReference<a<?, ?>[]> atomicReference = this.f11101j;
                a<?, ?>[] aVarArr2 = atomicReference.get();
                int length = aVarArr2.length;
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
                    aVarArr = f11090L;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v5, types: [Th.g] */
        public final void j(p522zh.j<? extends U> jVar) throws Throwable {
            boolean z10;
            do {
                z10 = false;
                if (jVar instanceof Dh.i) {
                    try {
                        Object obj = ((Dh.i) jVar).get();
                        if (obj != null) {
                            if (get() == 0 && compareAndSet(0, 1)) {
                                this.f11093a.c(obj);
                                if (decrementAndGet() != 0) {
                                }
                            } else {
                                Th.f<U> fVar = this.f11097e;
                                ?? r10 = fVar;
                                if (fVar == false) {
                                    Th.f<U> iVar = this.f11095c == Integer.MAX_VALUE ? new Th.i(this.f11096d) : new Th.h(this.f11095c);
                                    this.f11097e = iVar;
                                    r10 = iVar;
                                }
                                r10.offer(obj);
                                if (getAndIncrement() != 0) {
                                    return;
                                }
                            }
                            h();
                        }
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        this.f11099g.c(th2);
                        g();
                    }
                    if (this.f11095c == Integer.MAX_VALUE) {
                        return;
                    }
                    synchronized (this) {
                        try {
                            jVar = (p522zh.j) this.f11104y.poll();
                            if (jVar == null) {
                                this.f11092H--;
                                z10 = true;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } else {
                    this.l++;
                    a<?, ?> aVar = new a<>(this);
                    while (true) {
                        AtomicReference<a<?, ?>[]> atomicReference = this.f11101j;
                        a<?, ?>[] aVarArr = atomicReference.get();
                        if (aVarArr == f11091M) {
                            Eh.b.a(aVar);
                            return;
                        }
                        int length = aVarArr.length;
                        a<?, ?>[] aVarArr2 = new a[length + 1];
                        System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                        aVarArr2[length] = aVar;
                        do {
                            if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                                jVar.d(aVar);
                                return;
                            }
                        } while (atomicReference.get() == aVarArr);
                    }
                }
            } while (!z10);
            g();
        }

        public final void k(int i10) throws Throwable {
            while (true) {
                int i11 = i10 - 1;
                if (i10 == 0) {
                    return;
                }
                synchronized (this) {
                    try {
                        p522zh.j<? extends U> jVar = (p522zh.j) this.f11104y.poll();
                        if (jVar == null) {
                            this.f11092H--;
                        } else {
                            j(jVar);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                i10 = i11;
            }
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) throws Throwable {
            if (this.f11098f) {
                Vh.a.a(th2);
            } else if (this.f11099g.c(th2)) {
                this.f11098f = true;
                g();
            }
        }
    }

    public k(p522zh.i iVar, Dh.g gVar, int i10, int i11) {
        super(iVar);
        this.f11083b = gVar;
        this.f11084c = i10;
        this.f11085d = i11;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super U> kVar) {
        p522zh.j<T> jVar = this.f11025a;
        Dh.g<? super T, ? extends p522zh.j<? extends U>> gVar = this.f11083b;
        if (s.a(jVar, kVar, gVar)) {
            return;
        }
        jVar.d(new b(kVar, gVar, this.f11084c, this.f11085d));
    }
}
