package Ih;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T, U> extends Ih.b<T, U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super T, ? extends zk.a<? extends U>> f7706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7708e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends AtomicReference<zk.c> implements p522zh.f<U>, Ah.b {
        private static final long serialVersionUID = -4606175640614850599L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f7709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T, U> f7710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f7712d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f7713e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile Th.g<U> f7714f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f7715g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f7716h;

        public a(b<T, U> bVar, int i10, long j10) {
            this.f7709a = j10;
            this.f7710b = bVar;
            this.f7712d = i10;
            this.f7711c = i10 >> 2;
        }

        public final void a(long j10) {
            if (this.f7716h != 1) {
                long j11 = this.f7715g + j10;
                if (j11 < this.f7711c) {
                    this.f7715g = j11;
                } else {
                    this.f7715g = 0L;
                    get().s(j11);
                }
            }
        }

        @Override // zk.b
        public final void b() throws Throwable {
            this.f7713e = true;
            this.f7710b.e();
        }

        @Override // zk.b
        public final void c(U u9) throws Throwable {
            if (this.f7716h == 2) {
                this.f7710b.e();
                return;
            }
            b<T, U> bVar = this.f7710b;
            if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                long j10 = bVar.f7731k.get();
                Th.g hVar = this.f7714f;
                if (j10 == 0 || !(hVar == null || hVar.isEmpty())) {
                    if (hVar == null) {
                        hVar = new Th.h(bVar.f7725d);
                        this.f7714f = hVar;
                    }
                    if (!hVar.offer(u9)) {
                        bVar.onError(new Bh.f());
                    }
                } else {
                    bVar.f7722a.c(u9);
                    if (j10 != Long.MAX_VALUE) {
                        bVar.f7731k.decrementAndGet();
                    }
                    a(1L);
                }
                if (bVar.decrementAndGet() == 0) {
                    return;
                }
            } else {
                Th.g hVar2 = this.f7714f;
                if (hVar2 == null) {
                    hVar2 = new Th.h(bVar.f7725d);
                    this.f7714f = hVar2;
                }
                if (!hVar2.offer(u9)) {
                    bVar.onError(new Bh.f());
                    return;
                } else if (bVar.getAndIncrement() != 0) {
                    return;
                }
            }
            bVar.g();
        }

        @Override // zk.b
        public final void d(zk.c cVar) throws Throwable {
            if (Qh.g.e(this, cVar)) {
                if (cVar instanceof Th.d) {
                    Th.d dVar = (Th.d) cVar;
                    int iG = dVar.g(7);
                    if (iG == 1) {
                        this.f7716h = iG;
                        this.f7714f = dVar;
                        this.f7713e = true;
                        this.f7710b.e();
                        return;
                    }
                    if (iG == 2) {
                        this.f7716h = iG;
                        this.f7714f = dVar;
                    }
                }
                cVar.s(this.f7712d);
            }
        }

        @Override // Ah.b
        public final void dispose() {
            Qh.g.a(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return get() == Qh.g.CANCELLED;
        }

        @Override // zk.b
        public final void onError(Throwable th2) throws Throwable {
            lazySet(Qh.g.CANCELLED);
            b<T, U> bVar = this.f7710b;
            if (bVar.f7728g.c(th2)) {
                this.f7713e = true;
                bVar.l.cancel();
                for (a<?, ?> aVar : bVar.f7730j.getAndSet(b.f7718T)) {
                    aVar.getClass();
                    Qh.g.a(aVar);
                }
                bVar.e();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U> extends AtomicInteger implements p522zh.f<T>, zk.c {

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public static final a<?, ?>[] f7717Q = new a[0];

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public static final a<?, ?>[] f7718T = new a[0];
        private static final long serialVersionUID = -2117620485640801370L;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f7719H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f7720L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final int f7721M;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends zk.a<? extends U>> f7723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f7725d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile Th.f<U> f7726e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f7727f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Rh.c f7728g = new Rh.c();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f7729h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AtomicReference<a<?, ?>[]> f7730j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final AtomicLong f7731k;
        public zk.c l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public long f7732x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public long f7733y;

        public b(p522zh.f fVar, Dh.g gVar, int i10, int i11) {
            AtomicReference<a<?, ?>[]> atomicReference = new AtomicReference<>();
            this.f7730j = atomicReference;
            this.f7731k = new AtomicLong();
            this.f7722a = fVar;
            this.f7723b = gVar;
            this.f7724c = i10;
            this.f7725d = i11;
            this.f7721M = Math.max(1, i10 >> 1);
            atomicReference.lazySet(f7717Q);
        }

        public final boolean a() {
            if (this.f7729h) {
                Th.f<U> fVar = this.f7726e;
                if (fVar != null) {
                    fVar.clear();
                }
                return true;
            }
            if (this.f7728g.get() == null) {
                return false;
            }
            Th.f<U> fVar2 = this.f7726e;
            if (fVar2 != null) {
                fVar2.clear();
            }
            this.f7728g.f(this.f7722a);
            return true;
        }

        @Override // zk.b
        public final void b() throws Throwable {
            if (this.f7727f) {
                return;
            }
            this.f7727f = true;
            e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zk.b
        public final void c(T t9) throws Throwable {
            if (this.f7727f) {
                return;
            }
            try {
                zk.a<? extends U> aVarMo3apply = this.f7723b.mo3apply(t9);
                Objects.requireNonNull(aVarMo3apply, "The mapper returned a null Publisher");
                zk.a<? extends U> aVar = aVarMo3apply;
                if (aVar instanceof Dh.i) {
                    try {
                        Object obj = ((Dh.i) aVar).get();
                        if (obj == null) {
                            if (this.f7724c == Integer.MAX_VALUE || this.f7729h) {
                                return;
                            }
                            int i10 = this.f7720L + 1;
                            this.f7720L = i10;
                            int i11 = this.f7721M;
                            if (i10 == i11) {
                                this.f7720L = 0;
                                this.l.s(i11);
                                return;
                            }
                            return;
                        }
                        if (get() == 0 && compareAndSet(0, 1)) {
                            long j10 = this.f7731k.get();
                            Th.f<U> fVar = this.f7726e;
                            if (j10 == 0 || !(fVar == 0 || fVar.isEmpty())) {
                                if (fVar == 0) {
                                    fVar = (Th.f<U>) h();
                                }
                                if (!fVar.offer(obj)) {
                                    onError(new Bh.f());
                                }
                            } else {
                                this.f7722a.c(obj);
                                if (j10 != Long.MAX_VALUE) {
                                    this.f7731k.decrementAndGet();
                                }
                                if (this.f7724c != Integer.MAX_VALUE && !this.f7729h) {
                                    int i12 = this.f7720L + 1;
                                    this.f7720L = i12;
                                    int i13 = this.f7721M;
                                    if (i12 == i13) {
                                        this.f7720L = 0;
                                        this.l.s(i13);
                                    }
                                }
                            }
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } else if (!h().offer(obj)) {
                            onError(new Bh.f());
                            return;
                        } else if (getAndIncrement() != 0) {
                            return;
                        }
                        g();
                        return;
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        this.f7728g.c(th2);
                        e();
                        return;
                    }
                }
                int i14 = this.f7725d;
                long j11 = this.f7732x;
                this.f7732x = 1 + j11;
                a<?, ?> aVar2 = new a<>(this, i14, j11);
                while (true) {
                    AtomicReference<a<?, ?>[]> atomicReference = this.f7730j;
                    a<?, ?>[] aVarArr = atomicReference.get();
                    if (aVarArr == f7718T) {
                        Qh.g.a(aVar2);
                        return;
                    }
                    int length = aVarArr.length;
                    a<?, ?>[] aVarArr2 = new a[length + 1];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                    aVarArr2[length] = aVar2;
                    do {
                        if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                            aVar.a(aVar2);
                            return;
                        }
                    } while (atomicReference.get() == aVarArr);
                }
            } catch (Throwable th3) {
                Bh.b.j(th3);
                this.l.cancel();
                onError(th3);
            }
        }

        @Override // zk.c
        public final void cancel() {
            Th.f<U> fVar;
            if (this.f7729h) {
                return;
            }
            this.f7729h = true;
            this.l.cancel();
            AtomicReference<a<?, ?>[]> atomicReference = this.f7730j;
            a<?, ?>[] aVarArr = f7718T;
            a<?, ?>[] andSet = atomicReference.getAndSet(aVarArr);
            if (andSet != aVarArr) {
                for (a<?, ?> aVar : andSet) {
                    aVar.getClass();
                    Qh.g.a(aVar);
                }
                this.f7728g.d();
            }
            if (getAndIncrement() != 0 || (fVar = this.f7726e) == null) {
                return;
            }
            fVar.clear();
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.l, cVar)) {
                this.l = cVar;
                this.f7722a.d(this);
                if (this.f7729h) {
                    return;
                }
                int i10 = this.f7724c;
                if (i10 == Integer.MAX_VALUE) {
                    cVar.s(Long.MAX_VALUE);
                } else {
                    cVar.s(i10);
                }
            }
        }

        public final void e() throws Throwable {
            if (getAndIncrement() == 0) {
                g();
            }
        }

        /* JADX WARN: Code duplicated, block: B:103:0x0163  */
        /* JADX WARN: Code duplicated, block: B:105:0x0169  */
        /* JADX WARN: Code duplicated, block: B:121:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:126:0x01a1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:127:0x01a1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:129:0x01a1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:138:0x0161 A[EDGE_INSN: B:138:0x0161->B:102:0x0161 BREAK  A[LOOP:2: B:56:0x00b9->B:106:0x016a], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:139:0x0171 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:142:0x016a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x00ca A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:147:0x0113 A[EDGE_INSN: B:147:0x0113->B:79:0x0113 BREAK  A[LOOP:4: B:65:0x00d5->B:73:0x00e8], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:67:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:73:0x00e8 A[LOOP:4: B:65:0x00d5->B:73:0x00e8, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:81:0x0117 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:82:0x0119  */
        /* JADX WARN: Code duplicated, block: B:83:0x0124  */
        /* JADX WARN: Code duplicated, block: B:85:0x0131  */
        /* JADX WARN: Code duplicated, block: B:99:0x0159  */
        /* JADX WARN: Multi-variable type inference failed */
        public final void g() throws Throwable {
            boolean z10;
            long j10;
            int i10;
            long j11;
            boolean z11;
            long j12;
            int i11;
            int i12;
            boolean z12;
            a<T, U> aVar;
            U uPoll;
            Th.g<U> gVar;
            int i13;
            boolean z13;
            long j13;
            long jAddAndGet;
            p522zh.f fVar = this.f7722a;
            int iAddAndGet = 1;
            while (!a()) {
                Th.f<U> fVar2 = this.f7726e;
                long jAddAndGet2 = this.f7731k.get();
                boolean z14 = jAddAndGet2 == Long.MAX_VALUE;
                if (fVar2 != null) {
                    long j14 = 0;
                    j10 = 0;
                    while (true) {
                        if (jAddAndGet2 == 0) {
                            z10 = true;
                            break;
                        }
                        z10 = true;
                        U uPoll2 = fVar2.poll();
                        if (a()) {
                            return;
                        }
                        if (uPoll2 == null) {
                            break;
                        }
                        fVar.c(uPoll2);
                        j10++;
                        j14++;
                        jAddAndGet2--;
                    }
                    if (j14 != 0) {
                        jAddAndGet2 = z14 ? Long.MAX_VALUE : this.f7731k.addAndGet(-j14);
                    }
                } else {
                    z10 = true;
                    j10 = 0;
                }
                boolean z15 = this.f7727f;
                Th.f<U> fVar3 = this.f7726e;
                a<?, ?>[] aVarArr = this.f7730j.get();
                int length = aVarArr.length;
                if (z15 && ((fVar3 == null || fVar3.isEmpty()) && length == 0)) {
                    this.f7728g.f(this.f7722a);
                    return;
                }
                if (length != 0) {
                    long j15 = this.f7733y;
                    int i14 = this.f7719H;
                    if (length > i14) {
                        j11 = 0;
                        if (aVarArr[i14].f7709a != j15) {
                        }
                        j12 = jAddAndGet2;
                        i11 = 0;
                        i12 = i14;
                        z12 = false;
                        while (true) {
                            if (i11 < length) {
                                i10 = iAddAndGet;
                                aVarArr = aVarArr;
                                break;
                            }
                            if (a()) {
                                return;
                            }
                            aVar = aVarArr[i12];
                            uPoll = null;
                            while (true) {
                                gVar = aVar.f7714f;
                                if (gVar != null) {
                                    i10 = iAddAndGet;
                                    i11 = i11;
                                    aVarArr = aVarArr;
                                    break;
                                }
                                i10 = iAddAndGet;
                                j13 = j11;
                                while (j12 != j11) {
                                    if (a()) {
                                        return;
                                    }
                                    try {
                                        uPoll = gVar.poll();
                                        if (uPoll == null) {
                                            break;
                                        }
                                        fVar.c(uPoll);
                                        j12--;
                                        j13++;
                                    } catch (Throwable th2) {
                                        Bh.b.j(th2);
                                        Qh.g.a(aVar);
                                        this.f7728g.c(th2);
                                        this.l.cancel();
                                        if (a()) {
                                            return;
                                        }
                                        i(aVar);
                                        i13 = i11 + 1;
                                        aVarArr = aVarArr;
                                        z12 = z10;
                                    }
                                }
                                if (j13 != j11) {
                                    if (z14) {
                                        jAddAndGet = Long.MAX_VALUE;
                                    } else {
                                        jAddAndGet = this.f7731k.addAndGet(-j13);
                                    }
                                    aVar.a(j13);
                                    j12 = jAddAndGet;
                                } else {
                                    i11 = i11;
                                    aVarArr = aVarArr;
                                }
                                if (j12 == j11 || uPoll == null) {
                                    break;
                                }
                                aVarArr = aVarArr;
                                iAddAndGet = i10;
                                i11 = i11;
                            }
                            z13 = aVar.f7713e;
                            Th.g<U> gVar2 = aVar.f7714f;
                            if (z13 && (gVar2 == null || gVar2.isEmpty())) {
                                i(aVar);
                                if (a()) {
                                    return;
                                }
                                j10++;
                                z12 = z10;
                            }
                            if (j12 == j11) {
                                break;
                            }
                            i12++;
                            i13 = i11;
                            if (i12 == length) {
                                i12 = 0;
                            }
                            i11 = i13 + 1;
                            aVarArr = aVarArr;
                            iAddAndGet = i10;
                        }
                        z11 = z12;
                        this.f7719H = i12;
                        this.f7733y = aVarArr[i12].f7709a;
                    } else {
                        j11 = 0;
                    }
                    if (length <= i14) {
                        i14 = 0;
                    }
                    for (int i15 = 0; i15 < length && aVarArr[i14].f7709a != j15; i15++) {
                        i14++;
                        if (i14 == length) {
                            i14 = 0;
                        }
                    }
                    this.f7719H = i14;
                    this.f7733y = aVarArr[i14].f7709a;
                    j12 = jAddAndGet2;
                    i11 = 0;
                    i12 = i14;
                    z12 = false;
                    while (true) {
                        if (i11 < length) {
                            i10 = iAddAndGet;
                            aVarArr = aVarArr;
                            break;
                        }
                        if (a()) {
                            return;
                        }
                        aVar = aVarArr[i12];
                        uPoll = null;
                        while (true) {
                            gVar = aVar.f7714f;
                            if (gVar != null) {
                                i10 = iAddAndGet;
                                j13 = j11;
                                while (j12 != j11) {
                                    if (a()) {
                                        return;
                                    }
                                    uPoll = gVar.poll();
                                    if (uPoll == null) {
                                        break;
                                        break;
                                    } else {
                                        fVar.c(uPoll);
                                        j12--;
                                        j13++;
                                    }
                                }
                                if (j13 != j11) {
                                    if (z14) {
                                        jAddAndGet = this.f7731k.addAndGet(-j13);
                                    } else {
                                        jAddAndGet = Long.MAX_VALUE;
                                    }
                                    aVar.a(j13);
                                    j12 = jAddAndGet;
                                } else {
                                    i11 = i11;
                                    aVarArr = aVarArr;
                                }
                                if (j12 == j11) {
                                    break;
                                }
                                break;
                                break;
                            }
                            i10 = iAddAndGet;
                            i11 = i11;
                            aVarArr = aVarArr;
                            break;
                            aVarArr = aVarArr;
                            iAddAndGet = i10;
                            i11 = i11;
                        }
                        z13 = aVar.f7713e;
                        Th.g<U> gVar3 = aVar.f7714f;
                        if (z13) {
                            i(aVar);
                            if (a()) {
                                return;
                            }
                            j10++;
                            z12 = z10;
                        }
                        if (j12 == j11) {
                            break;
                            break;
                        }
                        i12++;
                        i13 = i11;
                        if (i12 == length) {
                            i12 = 0;
                        }
                        i11 = i13 + 1;
                        aVarArr = aVarArr;
                        iAddAndGet = i10;
                    }
                    z11 = z12;
                    this.f7719H = i12;
                    this.f7733y = aVarArr[i12].f7709a;
                } else {
                    i10 = iAddAndGet;
                    j11 = 0;
                    z11 = false;
                }
                long j16 = j10;
                if (j16 != j11 && !this.f7729h) {
                    this.l.s(j16);
                }
                if (z11) {
                    iAddAndGet = i10;
                } else {
                    iAddAndGet = addAndGet(-i10);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        public final Th.f h() {
            Th.f<U> iVar = this.f7726e;
            if (iVar == null) {
                iVar = this.f7724c == Integer.MAX_VALUE ? new Th.i<>(this.f7725d) : new Th.h<>(this.f7724c);
                this.f7726e = iVar;
            }
            return iVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void i(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            while (true) {
                AtomicReference<a<?, ?>[]> atomicReference = this.f7730j;
                a<?, ?>[] aVarArr2 = atomicReference.get();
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
                    aVarArr = f7717Q;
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

        @Override // zk.b
        public final void onError(Throwable th2) throws Throwable {
            if (this.f7727f) {
                Vh.a.a(th2);
                return;
            }
            if (this.f7728g.c(th2)) {
                this.f7727f = true;
                for (a<?, ?> aVar : this.f7730j.getAndSet(f7718T)) {
                    aVar.getClass();
                    Qh.g.a(aVar);
                }
                e();
            }
        }

        @Override // zk.c
        public final void s(long j10) throws Throwable {
            if (Qh.g.g(j10)) {
                com.apple.android.music.library3.librarypin.q.d(this.f7731k, j10);
                e();
            }
        }
    }

    public h(p522zh.c cVar, Dh.g gVar, int i10, int i11) {
        super(cVar);
        this.f7706c = gVar;
        this.f7707d = i10;
        this.f7708e = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        p522zh.c<T> cVar = this.f7640b;
        boolean z10 = cVar instanceof Dh.i;
        Dh.g<? super T, ? extends zk.a<? extends U>> gVar = this.f7706c;
        if (!z10) {
            cVar.g(new b(fVar, gVar, this.f7707d, this.f7708e));
            return;
        }
        try {
            A.d.c cVar2 = (Object) ((Dh.i) cVar).get();
            if (cVar2 == null) {
                fVar.d(Qh.d.INSTANCE);
                fVar.b();
                return;
            }
            try {
                zk.a<? extends U> aVarMo3apply = gVar.mo3apply(cVar2);
                Objects.requireNonNull(aVarMo3apply, "The mapper returned a null Publisher");
                zk.a<? extends U> aVar = aVarMo3apply;
                if (!(aVar instanceof Dh.i)) {
                    aVar.a(fVar);
                    return;
                }
                try {
                    Object obj = ((Dh.i) aVar).get();
                    if (obj != null) {
                        fVar.d(new Qh.e(fVar, obj));
                    } else {
                        fVar.d(Qh.d.INSTANCE);
                        fVar.b();
                    }
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    Qh.d.a(th2, fVar);
                }
            } catch (Throwable th3) {
                Bh.b.j(th3);
                Qh.d.a(th3, fVar);
            }
        } catch (Throwable th4) {
            Bh.b.j(th4);
            Qh.d.a(th4, fVar);
        }
    }
}
