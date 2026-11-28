package Xh;

import Dh.h;
import Rh.f;
import Rh.g;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends d<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0279a[] f26392g = new C0279a[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0279a[] f26393h = new C0279a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<Object> f26394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<C0279a<T>[]> f26395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lock f26396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lock f26397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference<Throwable> f26398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f26399f;

    /* JADX INFO: renamed from: Xh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0279a<T> implements Ah.b, h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k<? super T> f26400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a<T> f26401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f26402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f26403d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Rh.a<Object> f26404e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f26405f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f26406g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f26407h;

        public C0279a(k<? super T> kVar, a<T> aVar) {
            this.f26400a = kVar;
            this.f26401b = aVar;
        }

        public final void a(long j10, Object obj) {
            if (this.f26406g) {
                return;
            }
            if (!this.f26405f) {
                synchronized (this) {
                    try {
                        if (this.f26406g) {
                            return;
                        }
                        if (this.f26407h == j10) {
                            return;
                        }
                        if (this.f26403d) {
                            Rh.a<Object> aVar = this.f26404e;
                            if (aVar == null) {
                                aVar = new Rh.a<>();
                                this.f26404e = aVar;
                            }
                            aVar.a(obj);
                            return;
                        }
                        this.f26402c = true;
                        this.f26405f = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            test(obj);
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f26406g) {
                return;
            }
            this.f26406g = true;
            this.f26401b.p(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f26406g;
        }

        @Override // Dh.h
        public final boolean test(Object obj) {
            if (this.f26406g) {
                return true;
            }
            k<? super T> kVar = this.f26400a;
            if (obj == g.COMPLETE) {
                kVar.b();
                return true;
            }
            if (obj instanceof g.b) {
                kVar.onError(((g.b) obj).f18302a);
                return true;
            }
            kVar.c(obj);
            return false;
        }
    }

    public a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f26396c = reentrantReadWriteLock.readLock();
        this.f26397d = reentrantReadWriteLock.writeLock();
        this.f26395b = new AtomicReference<>(f26392g);
        this.f26394a = new AtomicReference<>(null);
        this.f26398e = new AtomicReference<>();
    }

    @Override // p522zh.k
    public final void a(Ah.b bVar) {
        if (this.f26398e.get() != null) {
            bVar.dispose();
        }
    }

    @Override // p522zh.k
    public final void b() {
        AtomicReference<Throwable> atomicReference = this.f26398e;
        f.a aVar = f.f18301a;
        while (!atomicReference.compareAndSet(null, aVar)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        g gVar = g.COMPLETE;
        Lock lock = this.f26397d;
        lock.lock();
        this.f26399f++;
        this.f26394a.lazySet(gVar);
        lock.unlock();
        for (C0279a<T> c0279a : this.f26395b.getAndSet(f26393h)) {
            c0279a.a(this.f26399f, gVar);
        }
    }

    @Override // p522zh.k
    public final void c(T t9) {
        f.b(t9, "onNext called with a null value.");
        if (this.f26398e.get() != null) {
            return;
        }
        Lock lock = this.f26397d;
        lock.lock();
        this.f26399f++;
        this.f26394a.lazySet(t9);
        lock.unlock();
        for (C0279a<T> c0279a : this.f26395b.get()) {
            c0279a.a(this.f26399f, t9);
        }
    }

    @Override // p522zh.i
    public final void k(k<? super T> kVar) {
        Rh.a<Object> aVar;
        Object[] objArr;
        C0279a<T> c0279a = new C0279a<>(kVar, this);
        kVar.a(c0279a);
        while (true) {
            AtomicReference<C0279a<T>[]> atomicReference = this.f26395b;
            C0279a<T>[] c0279aArr = atomicReference.get();
            if (c0279aArr == f26393h) {
                Throwable th2 = this.f26398e.get();
                if (th2 == f.f18301a) {
                    kVar.b();
                    return;
                } else {
                    kVar.onError(th2);
                    return;
                }
            }
            int length = c0279aArr.length;
            C0279a<T>[] c0279aArr2 = new C0279a[length + 1];
            System.arraycopy(c0279aArr, 0, c0279aArr2, 0, length);
            c0279aArr2[length] = c0279a;
            do {
                if (atomicReference.compareAndSet(c0279aArr, c0279aArr2)) {
                    if (c0279a.f26406g) {
                        p(c0279a);
                        return;
                    }
                    if (c0279a.f26406g) {
                        return;
                    }
                    synchronized (c0279a) {
                        try {
                            if (c0279a.f26406g) {
                                return;
                            }
                            if (c0279a.f26402c) {
                                return;
                            }
                            a<T> aVar2 = c0279a.f26401b;
                            Lock lock = aVar2.f26396c;
                            lock.lock();
                            c0279a.f26407h = aVar2.f26399f;
                            Object obj = aVar2.f26394a.get();
                            lock.unlock();
                            c0279a.f26403d = obj != null;
                            c0279a.f26402c = true;
                            if (obj == null || c0279a.test(obj)) {
                                return;
                            }
                            while (!c0279a.f26406g) {
                                synchronized (c0279a) {
                                    try {
                                        aVar = c0279a.f26404e;
                                        if (aVar == null) {
                                            c0279a.f26403d = false;
                                            return;
                                        }
                                        c0279a.f26404e = null;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                                for (Object[] objArr2 = aVar.f18297a; objArr2 != null; objArr2 = objArr2[4]) {
                                    for (int i10 = 0; i10 < 4 && (objArr = objArr2[i10]) != null; i10++) {
                                        if (c0279a.test(objArr)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            return;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            } while (atomicReference.get() == c0279aArr);
        }
    }

    @Override // p522zh.k
    public final void onError(Throwable th2) {
        f.b(th2, "onError called with a null Throwable.");
        AtomicReference<Throwable> atomicReference = this.f26398e;
        while (!atomicReference.compareAndSet(null, th2)) {
            if (atomicReference.get() != null) {
                Vh.a.a(th2);
                return;
            }
        }
        g.b bVar = new g.b(th2);
        Lock lock = this.f26397d;
        lock.lock();
        this.f26399f++;
        this.f26394a.lazySet(bVar);
        lock.unlock();
        for (C0279a<T> c0279a : this.f26395b.getAndSet(f26393h)) {
            c0279a.a(this.f26399f, bVar);
        }
    }

    public final void p(C0279a<T> c0279a) {
        C0279a<T>[] c0279aArr;
        while (true) {
            AtomicReference<C0279a<T>[]> atomicReference = this.f26395b;
            C0279a<T>[] c0279aArr2 = atomicReference.get();
            int length = c0279aArr2.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (c0279aArr2[i10] == c0279a) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                c0279aArr = f26392g;
            } else {
                C0279a<T>[] c0279aArr3 = new C0279a[length - 1];
                System.arraycopy(c0279aArr2, 0, c0279aArr3, 0, i10);
                System.arraycopy(c0279aArr2, i10 + 1, c0279aArr3, i10, (length - i10) - 1);
                c0279aArr = c0279aArr3;
            }
            while (!atomicReference.compareAndSet(c0279aArr2, c0279aArr)) {
                if (atomicReference.get() != c0279aArr2) {
                }
            }
            return;
        }
    }
}
