package Lh;

import Ih.j;
import Th.d;
import Th.g;
import Th.h;
import com.apple.android.music.library3.librarypin.q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import p082de.AbstractC4927f;
import p522zh.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f11760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11762d;

    /* JADX INFO: renamed from: Lh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0104a<T> extends AtomicInteger implements f<T> {
        private static final long serialVersionUID = -4470634016609963609L;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f11763H;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zk.b<? super T>[] f11764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicLongArray f11765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long[] f11766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11768e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public zk.c f11769f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public g<T> f11770g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Throwable f11771h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f11772j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f11773k;
        public volatile boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final AtomicInteger f11774x = new AtomicInteger();

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f11775y;

        /* JADX INFO: renamed from: Lh.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0105a implements zk.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f11776a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f11777b;

            public C0105a(int i10, int i11) {
                this.f11776a = i10;
                this.f11777b = i11;
            }

            @Override // zk.c
            public final void cancel() {
                if (C0104a.this.f11765b.compareAndSet(this.f11776a + this.f11777b, 0L, 1L)) {
                    C0104a c0104a = C0104a.this;
                    int i10 = this.f11777b;
                    if (c0104a.f11765b.decrementAndGet(i10 + i10) == 0) {
                        c0104a.l = true;
                        c0104a.f11769f.cancel();
                        if (c0104a.getAndIncrement() == 0) {
                            c0104a.f11770g.clear();
                        }
                    }
                }
            }

            @Override // zk.c
            public final void s(long j10) {
                long j11;
                if (Qh.g.g(j10)) {
                    C0104a c0104a = C0104a.this;
                    AtomicLongArray atomicLongArray = c0104a.f11765b;
                    do {
                        j11 = atomicLongArray.get(this.f11776a);
                        if (j11 == Long.MAX_VALUE) {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.f11776a, j11, q.e(j11, j10)));
                    if (c0104a.f11774x.get() == this.f11777b) {
                        c0104a.a();
                    }
                }
            }
        }

        public C0104a(zk.b<? super T>[] bVarArr, int i10) {
            this.f11764a = bVarArr;
            this.f11767d = i10;
            this.f11768e = i10 - (i10 >> 2);
            int length = bVarArr.length;
            int i11 = length + length;
            AtomicLongArray atomicLongArray = new AtomicLongArray(i11 + 1);
            this.f11765b = atomicLongArray;
            atomicLongArray.lazySet(i11, length);
            this.f11766c = new long[length];
        }

        public final void a() {
            long j10;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            boolean z10 = true;
            long j11 = 1;
            int i10 = 0;
            if (this.f11763H == 1) {
                g<T> gVar = this.f11770g;
                zk.b<? super T>[] bVarArr = this.f11764a;
                AtomicLongArray atomicLongArray = this.f11765b;
                long[] jArr = this.f11766c;
                int length = jArr.length;
                int i11 = this.f11773k;
                int iAddAndGet = 1;
                while (true) {
                    int i12 = 0;
                    do {
                        if (this.l) {
                            gVar.clear();
                            return;
                        }
                        if (gVar.isEmpty()) {
                            int length2 = bVarArr.length;
                            while (i10 < length2) {
                                bVarArr[i10].b();
                                i10++;
                            }
                            return;
                        }
                        long j12 = atomicLongArray.get(i11);
                        long j13 = jArr[i11];
                        if (j12 == j13 || atomicLongArray.get(length + i11) != 0) {
                            i12++;
                        } else {
                            try {
                                T tPoll = gVar.poll();
                                if (tPoll == null) {
                                    int length3 = bVarArr.length;
                                    while (i10 < length3) {
                                        bVarArr[i10].b();
                                        i10++;
                                    }
                                    return;
                                }
                                bVarArr[i11].c(tPoll);
                                jArr[i11] = j13 + 1;
                                i12 = 0;
                            } catch (Throwable th3) {
                                Bh.b.j(th3);
                                this.f11769f.cancel();
                                int length4 = bVarArr.length;
                                while (i10 < length4) {
                                    bVarArr[i10].onError(th3);
                                    i10++;
                                }
                                return;
                            }
                        }
                        i11++;
                        if (i11 == length) {
                            i11 = 0;
                        }
                    } while (i12 != length);
                    int i13 = get();
                    if (i13 == iAddAndGet) {
                        this.f11773k = i11;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i13;
                    }
                }
            } else {
                g<T> gVar2 = this.f11770g;
                zk.b<? super T>[] bVarArr2 = this.f11764a;
                AtomicLongArray atomicLongArray2 = this.f11765b;
                long[] jArr2 = this.f11766c;
                int length5 = jArr2.length;
                int i14 = this.f11773k;
                int i15 = this.f11775y;
                int i16 = 1;
                while (true) {
                    boolean z11 = z10;
                    int i17 = 0;
                    while (true) {
                        if (this.l) {
                            gVar2.clear();
                            return;
                        }
                        boolean z12 = this.f11772j;
                        j10 = j11;
                        if (z12 && (th2 = this.f11771h) != null) {
                            gVar2.clear();
                            int length6 = bVarArr2.length;
                            while (i10 < length6) {
                                bVarArr2[i10].onError(th2);
                                i10++;
                            }
                            return;
                        }
                        boolean zIsEmpty = gVar2.isEmpty();
                        if (z12 && zIsEmpty) {
                            int length7 = bVarArr2.length;
                            while (i10 < length7) {
                                bVarArr2[i10].b();
                                i10++;
                            }
                            return;
                        }
                        if (zIsEmpty) {
                            break;
                        }
                        long j14 = atomicLongArray2.get(i14);
                        long j15 = jArr2[i14];
                        if (j14 == j15 || atomicLongArray2.get(length5 + i14) != 0) {
                            i17++;
                        } else {
                            try {
                                T tPoll2 = gVar2.poll();
                                if (tPoll2 == null) {
                                    break;
                                }
                                bVarArr2[i14].c(tPoll2);
                                jArr2[i14] = j15 + j10;
                                i15++;
                                if (i15 == this.f11768e) {
                                    this.f11769f.s(i15);
                                    i15 = 0;
                                }
                                i17 = 0;
                            } catch (Throwable th4) {
                                Bh.b.j(th4);
                                this.f11769f.cancel();
                                int length8 = bVarArr2.length;
                                while (i10 < length8) {
                                    bVarArr2[i10].onError(th4);
                                    i10++;
                                }
                                return;
                            }
                        }
                        i14++;
                        if (i14 == length5) {
                            i14 = 0;
                        }
                        if (i17 == length5) {
                            break;
                        } else {
                            j11 = j10;
                        }
                    }
                    int iAddAndGet2 = get();
                    if (iAddAndGet2 == i16) {
                        this.f11773k = i14;
                        this.f11775y = i15;
                        iAddAndGet2 = addAndGet(-i16);
                        if (iAddAndGet2 == 0) {
                            return;
                        }
                    }
                    i16 = iAddAndGet2;
                    z10 = z11;
                    j11 = j10;
                }
            }
        }

        @Override // zk.b
        public final void b() {
            this.f11772j = true;
            a();
        }

        @Override // zk.b
        public final void c(T t9) {
            if (this.f11763H != 0 || this.f11770g.offer(t9)) {
                a();
            } else {
                this.f11769f.cancel();
                onError(new Bh.f());
            }
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.f11769f, cVar)) {
                this.f11769f = cVar;
                if (cVar instanceof d) {
                    d dVar = (d) cVar;
                    int iG = dVar.g(7);
                    if (iG == 1) {
                        this.f11763H = iG;
                        this.f11770g = dVar;
                        this.f11772j = true;
                        e();
                        a();
                        return;
                    }
                    if (iG == 2) {
                        this.f11763H = iG;
                        this.f11770g = dVar;
                        e();
                        cVar.s(this.f11767d);
                        return;
                    }
                }
                this.f11770g = new h(this.f11767d);
                e();
                cVar.s(this.f11767d);
            }
        }

        public final void e() {
            zk.b<? super T>[] bVarArr = this.f11764a;
            int length = bVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                this.f11774x.lazySet(i11);
                bVarArr[i10].d(new C0105a(i10, length));
                i10 = i11;
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            this.f11771h = th2;
            this.f11772j = true;
            a();
        }
    }

    public a(j jVar, int i10, int i11) {
        super(6);
        this.f11760b = jVar;
        this.f11761c = i10;
        this.f11762d = i11;
    }

    @Override // p082de.AbstractC4927f
    public final int a1() {
        return this.f11761c;
    }
}
