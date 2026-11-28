package p230Kh;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0877i;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25924j;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p374Rh.C5431c;
import p415Th.C6492h;
import p415Th.C6493i;
import p415Th.InterfaceC6486b;
import p415Th.InterfaceC6490f;
import p415Th.InterfaceC6491g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3330k<T, U> extends AbstractC3320a<T, U> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends U>> f11208b;

    /* JADX INFO: renamed from: c */
    public final int f11209c;

    /* JADX INFO: renamed from: d */
    public final int f11210d;

    /* JADX INFO: renamed from: Kh.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends AtomicReference<InterfaceC0136b> implements InterfaceC25925k<U> {
        private static final long serialVersionUID = -4606175640614850599L;

        /* JADX INFO: renamed from: a */
        public final b<T, U> f11211a;

        /* JADX INFO: renamed from: b */
        public volatile boolean f11212b;

        /* JADX INFO: renamed from: c */
        public volatile InterfaceC6491g<U> f11213c;

        /* JADX INFO: renamed from: d */
        public int f11214d;

        public a(b bVar) {
            this.f11211a = bVar;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) throws Throwable {
            if (EnumC1101b.m1812o(this, interfaceC0136b) && (interfaceC0136b instanceof InterfaceC6486b)) {
                InterfaceC6486b interfaceC6486b = (InterfaceC6486b) interfaceC0136b;
                int iMo1814g = interfaceC6486b.mo1814g(7);
                if (iMo1814g == 1) {
                    this.f11214d = iMo1814g;
                    this.f11213c = interfaceC6486b;
                    this.f11212b = true;
                    this.f11211a.m5208g();
                    return;
                }
                if (iMo1814g == 2) {
                    this.f11214d = iMo1814g;
                    this.f11213c = interfaceC6486b;
                }
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() throws Throwable {
            this.f11212b = true;
            this.f11211a.m5208g();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(U u9) throws Throwable {
            if (this.f11214d != 0) {
                this.f11211a.m5208g();
                return;
            }
            b<T, U> bVar = this.f11211a;
            if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                bVar.f11218a.mo1744c(u9);
                if (bVar.decrementAndGet() == 0) {
                    return;
                }
            } else {
                InterfaceC6491g c6493i = this.f11213c;
                if (c6493i == null) {
                    c6493i = new C6493i(bVar.f11221d);
                    this.f11213c = c6493i;
                }
                c6493i.offer(u9);
                if (bVar.getAndIncrement() != 0) {
                    return;
                }
            }
            bVar.m5209h();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) throws Throwable {
            if (this.f11211a.f11224g.m8056c(th2)) {
                b<T, U> bVar = this.f11211a;
                bVar.getClass();
                bVar.m5207f();
                this.f11212b = true;
                this.f11211a.m5208g();
            }
        }
    }

    /* JADX INFO: renamed from: Kh.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U> extends AtomicInteger implements InterfaceC0136b, InterfaceC25925k<T> {

        /* JADX INFO: renamed from: L */
        public static final a<?, ?>[] f11215L = new a[0];

        /* JADX INFO: renamed from: M */
        public static final a<?, ?>[] f11216M = new a[0];
        private static final long serialVersionUID = -2117620485640801370L;

        /* JADX INFO: renamed from: H */
        public int f11217H;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super U> f11218a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends U>> f11219b;

        /* JADX INFO: renamed from: c */
        public final int f11220c;

        /* JADX INFO: renamed from: d */
        public final int f11221d;

        /* JADX INFO: renamed from: e */
        public volatile InterfaceC6490f<U> f11222e;

        /* JADX INFO: renamed from: f */
        public volatile boolean f11223f;

        /* JADX INFO: renamed from: g */
        public final C5431c f11224g = new C5431c();

        /* JADX INFO: renamed from: h */
        public volatile boolean f11225h;

        /* JADX INFO: renamed from: j */
        public final AtomicReference<a<?, ?>[]> f11226j;

        /* JADX INFO: renamed from: k */
        public InterfaceC0136b f11227k;

        /* JADX INFO: renamed from: l */
        public long f11228l;

        /* JADX INFO: renamed from: x */
        public int f11229x;

        /* JADX INFO: renamed from: y */
        public final ArrayDeque f11230y;

        public b(InterfaceC25925k interfaceC25925k, InterfaceC0875g interfaceC0875g, int i10, int i11) {
            this.f11218a = interfaceC25925k;
            this.f11219b = interfaceC0875g;
            this.f11220c = i10;
            this.f11221d = i11;
            if (i10 != Integer.MAX_VALUE) {
                this.f11230y = new ArrayDeque(i10);
            }
            this.f11226j = new AtomicReference<>(f11215L);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11227k, interfaceC0136b)) {
                this.f11227k = interfaceC0136b;
                this.f11218a.mo1742a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() throws Throwable {
            if (this.f11223f) {
                return;
            }
            this.f11223f = true;
            m5208g();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) throws Throwable {
            if (this.f11223f) {
                return;
            }
            try {
                InterfaceC25924j<? extends U> interfaceC25924jMo32311apply = this.f11219b.mo32311apply(t9);
                Objects.requireNonNull(interfaceC25924jMo32311apply, "The mapper returned a null ObservableSource");
                InterfaceC25924j<? extends U> interfaceC25924j = interfaceC25924jMo32311apply;
                if (this.f11220c != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i10 = this.f11217H;
                            if (i10 == this.f11220c) {
                                this.f11230y.offer(interfaceC25924j);
                                return;
                            }
                            this.f11217H = i10 + 1;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                m5211j(interfaceC25924j);
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                this.f11227k.dispose();
                onError(th3);
            }
        }

        /* JADX INFO: renamed from: d */
        public final boolean m5206d() {
            if (this.f11225h) {
                return true;
            }
            if (this.f11224g.get() == null) {
                return false;
            }
            m5207f();
            this.f11224g.m8058e(this.f11218a);
            return true;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11225h = true;
            if (m5207f()) {
                this.f11224g.m8057d();
            }
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11225h;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m5207f() {
            this.f11227k.dispose();
            AtomicReference<a<?, ?>[]> atomicReference = this.f11226j;
            a<?, ?>[] aVarArr = f11216M;
            a<?, ?>[] andSet = atomicReference.getAndSet(aVarArr);
            if (andSet == aVarArr) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.getClass();
                EnumC1101b.m1809a(aVar);
            }
            return true;
        }

        /* JADX INFO: renamed from: g */
        public final void m5208g() throws Throwable {
            if (getAndIncrement() == 0) {
                m5209h();
            }
        }

        /* JADX WARN: Code duplicated, block: B:104:0x00c7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x00c6 A[PHI: r4
          0x00c6: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:57:0x00ac, B:66:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: h */
        public final void m5209h() throws Throwable {
            int size;
            boolean z10;
            InterfaceC25925k<? super U> interfaceC25925k = this.f11218a;
            int iAddAndGet = 1;
            while (!m5206d()) {
                InterfaceC6490f<U> interfaceC6490f = this.f11222e;
                int i10 = 0;
                if (interfaceC6490f != null) {
                    while (!m5206d()) {
                        U uPoll = interfaceC6490f.poll();
                        if (uPoll != null) {
                            interfaceC25925k.mo1744c(uPoll);
                            i10++;
                        }
                    }
                    return;
                }
                if (i10 == 0) {
                    boolean z11 = this.f11223f;
                    InterfaceC6490f<U> interfaceC6490f2 = this.f11222e;
                    a<?, ?>[] aVarArr = this.f11226j.get();
                    int length = aVarArr.length;
                    if (this.f11220c != Integer.MAX_VALUE) {
                        synchronized (this) {
                            size = this.f11230y.size();
                        }
                    } else {
                        size = 0;
                    }
                    if (z11 && ((interfaceC6490f2 == null || interfaceC6490f2.isEmpty()) && length == 0 && size == 0)) {
                        this.f11224g.m8058e(this.f11218a);
                        return;
                    }
                    if (length != 0) {
                        int iMin = Math.min(length - 1, this.f11229x);
                        for (int i11 = 0; i11 < length; i11++) {
                            if (m5206d()) {
                                return;
                            }
                            a<T, U> aVar = aVarArr[iMin];
                            InterfaceC6491g<U> interfaceC6491g = aVar.f11213c;
                            if (interfaceC6491g != null) {
                                do {
                                    try {
                                        U uPoll2 = interfaceC6491g.poll();
                                        if (uPoll2 == null) {
                                            z10 = aVar.f11212b;
                                            InterfaceC6491g<U> interfaceC6491g2 = aVar.f11213c;
                                            if (z10 && (interfaceC6491g2 == null || interfaceC6491g2.isEmpty())) {
                                                m5210i(aVar);
                                                i10++;
                                            }
                                            iMin++;
                                            if (iMin == length) {
                                                iMin = 0;
                                            }
                                        } else {
                                            interfaceC25925k.mo1744c(uPoll2);
                                        }
                                    } catch (Throwable th2) {
                                        C0404b.m729j(th2);
                                        EnumC1101b.m1809a(aVar);
                                        this.f11224g.m8056c(th2);
                                        if (m5206d()) {
                                            return;
                                        }
                                        m5210i(aVar);
                                        i10++;
                                        iMin++;
                                        if (iMin == length) {
                                        }
                                    }
                                } while (!m5206d());
                                return;
                            }
                            z10 = aVar.f11212b;
                            InterfaceC6491g<U> interfaceC6491g3 = aVar.f11213c;
                            if (z10) {
                                m5210i(aVar);
                                i10++;
                            }
                            iMin++;
                            if (iMin == length) {
                                iMin = 0;
                            }
                        }
                        this.f11229x = iMin;
                    }
                    if (i10 == 0) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else if (this.f11220c != Integer.MAX_VALUE) {
                        m5212k(i10);
                    }
                } else if (this.f11220c != Integer.MAX_VALUE) {
                    m5212k(i10);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: i */
        public final void m5210i(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            while (true) {
                AtomicReference<a<?, ?>[]> atomicReference = this.f11226j;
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
                    aVarArr = f11215L;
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
        /* JADX INFO: renamed from: j */
        public final void m5211j(InterfaceC25924j<? extends U> interfaceC25924j) throws Throwable {
            boolean z10;
            do {
                z10 = false;
                if (interfaceC25924j instanceof InterfaceC0877i) {
                    try {
                        Object obj = ((InterfaceC0877i) interfaceC25924j).get();
                        if (obj != null) {
                            if (get() == 0 && compareAndSet(0, 1)) {
                                this.f11218a.mo1744c(obj);
                                if (decrementAndGet() != 0) {
                                }
                            } else {
                                InterfaceC6490f<U> interfaceC6490f = this.f11222e;
                                ?? r10 = interfaceC6490f;
                                if (interfaceC6490f == false) {
                                    InterfaceC6490f<U> c6493i = this.f11220c == Integer.MAX_VALUE ? new C6493i(this.f11221d) : new C6492h(this.f11220c);
                                    this.f11222e = c6493i;
                                    r10 = c6493i;
                                }
                                r10.offer(obj);
                                if (getAndIncrement() != 0) {
                                    return;
                                }
                            }
                            m5209h();
                        }
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        this.f11224g.m8056c(th2);
                        m5208g();
                    }
                    if (this.f11220c == Integer.MAX_VALUE) {
                        return;
                    }
                    synchronized (this) {
                        try {
                            interfaceC25924j = (InterfaceC25924j) this.f11230y.poll();
                            if (interfaceC25924j == null) {
                                this.f11217H--;
                                z10 = true;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } else {
                    this.f11228l++;
                    a<?, ?> aVar = new a<>(this);
                    while (true) {
                        AtomicReference<a<?, ?>[]> atomicReference = this.f11226j;
                        a<?, ?>[] aVarArr = atomicReference.get();
                        if (aVarArr == f11216M) {
                            EnumC1101b.m1809a(aVar);
                            return;
                        }
                        int length = aVarArr.length;
                        a<?, ?>[] aVarArr2 = new a[length + 1];
                        System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                        aVarArr2[length] = aVar;
                        do {
                            if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                                interfaceC25924j.mo32274d(aVar);
                                return;
                            }
                        } while (atomicReference.get() == aVarArr);
                    }
                }
            } while (!z10);
            m5208g();
        }

        /* JADX INFO: renamed from: k */
        public final void m5212k(int i10) throws Throwable {
            while (true) {
                int i11 = i10 - 1;
                if (i10 == 0) {
                    return;
                }
                synchronized (this) {
                    try {
                        InterfaceC25924j<? extends U> interfaceC25924j = (InterfaceC25924j) this.f11230y.poll();
                        if (interfaceC25924j == null) {
                            this.f11217H--;
                        } else {
                            m5211j(interfaceC25924j);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                i10 = i11;
            }
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) throws Throwable {
            if (this.f11223f) {
                C7220a.m9702a(th2);
            } else if (this.f11224g.m8056c(th2)) {
                this.f11223f = true;
                m5208g();
            }
        }
    }

    public C3330k(AbstractC25923i abstractC25923i, InterfaceC0875g interfaceC0875g, int i10, int i11) {
        super(abstractC25923i);
        this.f11208b = interfaceC0875g;
        this.f11209c = i10;
        this.f11210d = i11;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super U> interfaceC25925k) {
        InterfaceC25924j<T> interfaceC25924j = this.f11150a;
        InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends U>> interfaceC0875g = this.f11208b;
        if (C3338s.m5215a(interfaceC25924j, interfaceC25925k, interfaceC0875g)) {
            return;
        }
        interfaceC25924j.mo32274d(new b(interfaceC25925k, interfaceC0875g, this.f11209c, this.f11210d));
    }
}
