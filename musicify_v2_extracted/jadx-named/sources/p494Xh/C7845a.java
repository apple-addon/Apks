package p494Xh;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0876h;
import p1000zh.InterfaceC25925k;
import p374Rh.C5429a;
import p374Rh.C5434f;
import p374Rh.EnumC5435g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Xh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7845a<T> extends AbstractC7848d<T> {

    /* JADX INFO: renamed from: g */
    public static final a[] f26745g = new a[0];

    /* JADX INFO: renamed from: h */
    public static final a[] f26746h = new a[0];

    /* JADX INFO: renamed from: a */
    public final AtomicReference<Object> f26747a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference<a<T>[]> f26748b;

    /* JADX INFO: renamed from: c */
    public final Lock f26749c;

    /* JADX INFO: renamed from: d */
    public final Lock f26750d;

    /* JADX INFO: renamed from: e */
    public final AtomicReference<Throwable> f26751e;

    /* JADX INFO: renamed from: f */
    public long f26752f;

    /* JADX INFO: renamed from: Xh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC0136b, InterfaceC0876h {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f26753a;

        /* JADX INFO: renamed from: b */
        public final C7845a<T> f26754b;

        /* JADX INFO: renamed from: c */
        public boolean f26755c;

        /* JADX INFO: renamed from: d */
        public boolean f26756d;

        /* JADX INFO: renamed from: e */
        public C5429a<Object> f26757e;

        /* JADX INFO: renamed from: f */
        public boolean f26758f;

        /* JADX INFO: renamed from: g */
        public volatile boolean f26759g;

        /* JADX INFO: renamed from: h */
        public long f26760h;

        public a(InterfaceC25925k<? super T> interfaceC25925k, C7845a<T> c7845a) {
            this.f26753a = interfaceC25925k;
            this.f26754b = c7845a;
        }

        /* JADX INFO: renamed from: a */
        public final void m10287a(long j10, Object obj) {
            if (this.f26759g) {
                return;
            }
            if (!this.f26758f) {
                synchronized (this) {
                    try {
                        if (this.f26759g) {
                            return;
                        }
                        if (this.f26760h == j10) {
                            return;
                        }
                        if (this.f26756d) {
                            C5429a<Object> c5429a = this.f26757e;
                            if (c5429a == null) {
                                c5429a = new C5429a<>();
                                this.f26757e = c5429a;
                            }
                            c5429a.m8053a(obj);
                            return;
                        }
                        this.f26755c = true;
                        this.f26758f = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            test(obj);
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f26759g) {
                return;
            }
            this.f26759g = true;
            this.f26754b.m10286p(this);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f26759g;
        }

        @Override // p083Dh.InterfaceC0876h
        public final boolean test(Object obj) {
            if (this.f26759g) {
                return true;
            }
            InterfaceC25925k<? super T> interfaceC25925k = this.f26753a;
            if (obj == EnumC5435g.COMPLETE) {
                interfaceC25925k.mo1743b();
                return true;
            }
            if (obj instanceof EnumC5435g.b) {
                interfaceC25925k.onError(((EnumC5435g.b) obj).f18539a);
                return true;
            }
            interfaceC25925k.mo1744c(obj);
            return false;
        }
    }

    public C7845a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f26749c = reentrantReadWriteLock.readLock();
        this.f26750d = reentrantReadWriteLock.writeLock();
        this.f26748b = new AtomicReference<>(f26745g);
        this.f26747a = new AtomicReference<>(null);
        this.f26751e = new AtomicReference<>();
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
        if (this.f26751e.get() != null) {
            interfaceC0136b.dispose();
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        AtomicReference<Throwable> atomicReference = this.f26751e;
        C5434f.a aVar = C5434f.f18538a;
        while (!atomicReference.compareAndSet(null, aVar)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        EnumC5435g enumC5435g = EnumC5435g.COMPLETE;
        Lock lock = this.f26750d;
        lock.lock();
        this.f26752f++;
        this.f26747a.lazySet(enumC5435g);
        lock.unlock();
        for (a<T> aVar2 : this.f26748b.getAndSet(f26746h)) {
            aVar2.m10287a(this.f26752f, enumC5435g);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(T t9) {
        C5434f.m8061b(t9, "onNext called with a null value.");
        if (this.f26751e.get() != null) {
            return;
        }
        Lock lock = this.f26750d;
        lock.lock();
        this.f26752f++;
        this.f26747a.lazySet(t9);
        lock.unlock();
        for (a<T> aVar : this.f26748b.get()) {
            aVar.m10287a(this.f26752f, t9);
        }
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        C5429a<Object> c5429a;
        Object[] objArr;
        a<T> aVar = new a<>(interfaceC25925k, this);
        interfaceC25925k.mo1742a(aVar);
        while (true) {
            AtomicReference<a<T>[]> atomicReference = this.f26748b;
            a<T>[] aVarArr = atomicReference.get();
            if (aVarArr == f26746h) {
                Throwable th2 = this.f26751e.get();
                if (th2 == C5434f.f18538a) {
                    interfaceC25925k.mo1743b();
                    return;
                } else {
                    interfaceC25925k.onError(th2);
                    return;
                }
            }
            int length = aVarArr.length;
            a<T>[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
            do {
                if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                    if (aVar.f26759g) {
                        m10286p(aVar);
                        return;
                    }
                    if (aVar.f26759g) {
                        return;
                    }
                    synchronized (aVar) {
                        try {
                            if (aVar.f26759g) {
                                return;
                            }
                            if (aVar.f26755c) {
                                return;
                            }
                            C7845a<T> c7845a = aVar.f26754b;
                            Lock lock = c7845a.f26749c;
                            lock.lock();
                            aVar.f26760h = c7845a.f26752f;
                            Object obj = c7845a.f26747a.get();
                            lock.unlock();
                            aVar.f26756d = obj != null;
                            aVar.f26755c = true;
                            if (obj == null || aVar.test(obj)) {
                                return;
                            }
                            while (!aVar.f26759g) {
                                synchronized (aVar) {
                                    try {
                                        c5429a = aVar.f26757e;
                                        if (c5429a == null) {
                                            aVar.f26756d = false;
                                            return;
                                        }
                                        aVar.f26757e = null;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                                for (Object[] objArr2 = c5429a.f18534a; objArr2 != null; objArr2 = objArr2[4]) {
                                    for (int i10 = 0; i10 < 4 && (objArr = objArr2[i10]) != null; i10++) {
                                        if (aVar.test(objArr)) {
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
            } while (atomicReference.get() == aVarArr);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
        C5434f.m8061b(th2, "onError called with a null Throwable.");
        AtomicReference<Throwable> atomicReference = this.f26751e;
        while (!atomicReference.compareAndSet(null, th2)) {
            if (atomicReference.get() != null) {
                C7220a.m9702a(th2);
                return;
            }
        }
        EnumC5435g.b bVar = new EnumC5435g.b(th2);
        Lock lock = this.f26750d;
        lock.lock();
        this.f26752f++;
        this.f26747a.lazySet(bVar);
        lock.unlock();
        for (a<T> aVar : this.f26748b.getAndSet(f26746h)) {
            aVar.m10287a(this.f26752f, bVar);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m10286p(a<T> aVar) {
        a<T>[] aVarArr;
        while (true) {
            AtomicReference<a<T>[]> atomicReference = this.f26748b;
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
                aVarArr = f26745g;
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
}
