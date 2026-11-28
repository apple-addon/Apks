package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p039Bh.C0408f;
import p061Ch.AbstractC0643a;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p353Qh.EnumC4810g;
import p374Rh.C5434f;
import p415Th.C6492h;
import p415Th.InterfaceC6488d;
import p415Th.InterfaceC6491g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Ih.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2420r<T> extends AbstractC0643a<T> {

    /* JADX INFO: renamed from: b */
    public final AbstractC25917c f7871b;

    /* JADX INFO: renamed from: c */
    public final int f7872c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<b<T>> f7873d = new AtomicReference<>();

    /* JADX INFO: renamed from: Ih.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicLong implements InterfaceC25951c {
        private static final long serialVersionUID = 2845000326761540265L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25920f f7874a;

        /* JADX INFO: renamed from: b */
        public final b<T> f7875b;

        /* JADX INFO: renamed from: c */
        public long f7876c;

        public a(InterfaceC25920f interfaceC25920f, b bVar) {
            this.f7874a = interfaceC25920f;
            this.f7875b = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m3819a() {
            return get() == Long.MIN_VALUE;
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                b<T> bVar = this.f7875b;
                bVar.m3822h(this);
                bVar.m3821g();
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            long j11;
            if (EnumC4810g.m7090g(j10)) {
                do {
                    j11 = get();
                    if (j11 == Long.MIN_VALUE || j11 == Long.MAX_VALUE) {
                        break;
                    }
                } while (!compareAndSet(j11, C13019q.m16757e(j11, j10)));
                this.f7875b.m3821g();
            }
        }
    }

    /* JADX INFO: renamed from: Ih.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AtomicInteger implements InterfaceC25920f<T>, InterfaceC0136b {
        private static final long serialVersionUID = -1672047311619175801L;

        /* JADX INFO: renamed from: a */
        public final AtomicReference<b<T>> f7879a;

        /* JADX INFO: renamed from: b */
        public final AtomicReference<InterfaceC25951c> f7880b = new AtomicReference<>();

        /* JADX INFO: renamed from: c */
        public final AtomicBoolean f7881c = new AtomicBoolean();

        /* JADX INFO: renamed from: d */
        public final AtomicReference<a<T>[]> f7882d = new AtomicReference<>(f7877l);

        /* JADX INFO: renamed from: e */
        public final int f7883e;

        /* JADX INFO: renamed from: f */
        public volatile InterfaceC6491g<T> f7884f;

        /* JADX INFO: renamed from: g */
        public int f7885g;

        /* JADX INFO: renamed from: h */
        public volatile boolean f7886h;

        /* JADX INFO: renamed from: j */
        public Throwable f7887j;

        /* JADX INFO: renamed from: k */
        public int f7888k;

        /* JADX INFO: renamed from: l */
        public static final a[] f7877l = new a[0];

        /* JADX INFO: renamed from: x */
        public static final a[] f7878x = new a[0];

        public b(AtomicReference<b<T>> atomicReference, int i10) {
            this.f7879a = atomicReference;
            this.f7883e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m3820a(boolean z10, boolean z11) {
            if (!z10 || !z11) {
                return false;
            }
            Throwable th2 = this.f7887j;
            if (th2 != null) {
                m3823i(th2);
                return true;
            }
            for (a<T> aVar : this.f7882d.getAndSet(f7878x)) {
                if (!aVar.m3819a()) {
                    aVar.f7874a.mo3780b();
                }
            }
            return true;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            this.f7886h = true;
            m3821g();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (this.f7885g != 0 || this.f7884f.offer(t9)) {
                m3821g();
            } else {
                onError(new C0408f());
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7089e(this.f7880b, interfaceC25951c)) {
                if (interfaceC25951c instanceof InterfaceC6488d) {
                    InterfaceC6488d interfaceC6488d = (InterfaceC6488d) interfaceC25951c;
                    int iMo1814g = interfaceC6488d.mo1814g(7);
                    if (iMo1814g == 1) {
                        this.f7885g = iMo1814g;
                        this.f7884f = interfaceC6488d;
                        this.f7886h = true;
                        m3821g();
                        return;
                    }
                    if (iMo1814g == 2) {
                        this.f7885g = iMo1814g;
                        this.f7884f = interfaceC6488d;
                        interfaceC25951c.mo3783s(this.f7883e);
                        return;
                    }
                }
                this.f7884f = new C6492h(this.f7883e);
                interfaceC25951c.mo3783s(this.f7883e);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            AtomicReference<b<T>> atomicReference;
            this.f7882d.getAndSet(f7878x);
            do {
                atomicReference = this.f7879a;
                if (atomicReference.compareAndSet(this, null)) {
                    break;
                }
            } while (atomicReference.get() == this);
            EnumC4810g.m7088a(this.f7880b);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f7882d.get() == f7878x;
        }

        /* JADX INFO: renamed from: g */
        public final void m3821g() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC6491g<T> interfaceC6491g = this.f7884f;
            int i10 = this.f7888k;
            int i11 = this.f7883e;
            int i12 = i11 - (i11 >> 2);
            boolean z10 = this.f7885g != 1;
            InterfaceC6491g<T> interfaceC6491g2 = interfaceC6491g;
            int i13 = i10;
            int iAddAndGet = 1;
            while (true) {
                if (interfaceC6491g2 != null) {
                    a<T>[] aVarArr = this.f7882d.get();
                    long jMin = Long.MAX_VALUE;
                    boolean z11 = false;
                    for (a<T> aVar : aVarArr) {
                        long j10 = aVar.get();
                        if (j10 != Long.MIN_VALUE) {
                            jMin = Math.min(j10 - aVar.f7876c, jMin);
                            z11 = true;
                        }
                    }
                    long j11 = 0;
                    if (!z11) {
                        jMin = 0;
                    }
                    while (true) {
                        if (jMin != j11) {
                            boolean z12 = this.f7886h;
                            try {
                                T tPoll = interfaceC6491g2.poll();
                                boolean z13 = tPoll == null;
                                if (m3820a(z12, z13)) {
                                    return;
                                }
                                if (!z13) {
                                    for (a<T> aVar2 : aVarArr) {
                                        if (!aVar2.m3819a()) {
                                            aVar2.f7874a.mo3785c(tPoll);
                                            aVar2.f7876c++;
                                        }
                                    }
                                    if (z10 && (i13 = i13 + 1) == i12) {
                                        this.f7880b.get().mo3783s(i12);
                                        i13 = 0;
                                    }
                                    jMin--;
                                    if (aVarArr == this.f7882d.get()) {
                                        j11 = 0;
                                    }
                                }
                            } catch (Throwable th2) {
                                C0404b.m729j(th2);
                                this.f7880b.get().cancel();
                                interfaceC6491g2.clear();
                                this.f7886h = true;
                                m3823i(th2);
                                return;
                            }
                        }
                        if (m3820a(this.f7886h, interfaceC6491g2.isEmpty())) {
                            return;
                        }
                    }
                }
                this.f7888k = i13;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (interfaceC6491g2 == null) {
                    interfaceC6491g2 = this.f7884f;
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m3822h(a<T> aVar) {
            a<T>[] aVarArr;
            while (true) {
                AtomicReference<a<T>[]> atomicReference = this.f7882d;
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
                    aVarArr = f7877l;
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

        /* JADX INFO: renamed from: i */
        public final void m3823i(Throwable th2) {
            for (a<T> aVar : this.f7882d.getAndSet(f7878x)) {
                if (!aVar.m3819a()) {
                    aVar.f7874a.onError(th2);
                }
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            if (this.f7886h) {
                C7220a.m9702a(th2);
                return;
            }
            this.f7887j = th2;
            this.f7886h = true;
            m3821g();
        }
    }

    public C2420r(AbstractC25917c abstractC25917c, int i10) {
        this.f7871b = abstractC25917c;
        this.f7872c = i10;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        b<T> bVar;
        loop0: while (true) {
            AtomicReference<b<T>> atomicReference = this.f7873d;
            bVar = atomicReference.get();
            if (bVar != null) {
                break;
            }
            b<T> bVar2 = new b<>(atomicReference, this.f7872c);
            do {
                if (atomicReference.compareAndSet(bVar, bVar2)) {
                    bVar = bVar2;
                    break loop0;
                }
            } while (atomicReference.get() == bVar);
        }
        a<T> aVar = new a<>(interfaceC25920f, bVar);
        interfaceC25920f.mo3781d(aVar);
        while (true) {
            AtomicReference<a<T>[]> atomicReference2 = bVar.f7882d;
            a<T>[] aVarArr = atomicReference2.get();
            if (aVarArr == b.f7878x) {
                Throwable th2 = bVar.f7887j;
                InterfaceC25920f interfaceC25920f2 = aVar.f7874a;
                if (th2 != null) {
                    interfaceC25920f2.onError(th2);
                    return;
                } else {
                    interfaceC25920f2.mo3780b();
                    return;
                }
            }
            int length = aVarArr.length;
            a<T>[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
            do {
                if (atomicReference2.compareAndSet(aVarArr, aVarArr2)) {
                    if (aVar.m3819a()) {
                        bVar.m3822h(aVar);
                        return;
                    } else {
                        bVar.m3821g();
                        return;
                    }
                }
            } while (atomicReference2.get() == aVarArr);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3817i(InterfaceC0873e<? super InterfaceC0136b> interfaceC0873e) {
        b<T> bVar;
        loop0: while (true) {
            AtomicReference<b<T>> atomicReference = this.f7873d;
            bVar = atomicReference.get();
            if (bVar != null && !bVar.mo318e()) {
                break;
            }
            b<T> bVar2 = new b<>(atomicReference, this.f7872c);
            do {
                if (atomicReference.compareAndSet(bVar, bVar2)) {
                    bVar = bVar2;
                    break loop0;
                }
            } while (atomicReference.get() == bVar);
        }
        AtomicBoolean atomicBoolean = bVar.f7881c;
        boolean z10 = false;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            interfaceC0873e.accept(bVar);
            if (z10) {
                this.f7871b.mo32265a(bVar);
            }
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            throw C5434f.m8062c(th2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3818j() {
        AtomicReference<b<T>> atomicReference = this.f7873d;
        b<T> bVar = atomicReference.get();
        if (bVar == null || !bVar.mo318e()) {
            return;
        }
        while (!atomicReference.compareAndSet(bVar, null) && atomicReference.get() == bVar) {
        }
    }
}
