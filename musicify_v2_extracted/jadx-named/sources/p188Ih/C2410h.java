package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p000A.C0003d;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p039Bh.C0408f;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0877i;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25949a;
import p1003zk.InterfaceC25951c;
import p353Qh.C4808e;
import p353Qh.EnumC4807d;
import p353Qh.EnumC4810g;
import p374Rh.C5431c;
import p415Th.C6492h;
import p415Th.C6493i;
import p415Th.InterfaceC6488d;
import p415Th.InterfaceC6490f;
import p415Th.InterfaceC6491g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Ih.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2410h<T, U> extends AbstractC2404b<T, U> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC0875g<? super T, ? extends InterfaceC25949a<? extends U>> f7791c;

    /* JADX INFO: renamed from: d */
    public final int f7792d;

    /* JADX INFO: renamed from: e */
    public final int f7793e;

    /* JADX INFO: renamed from: Ih.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends AtomicReference<InterfaceC25951c> implements InterfaceC25920f<U>, InterfaceC0136b {
        private static final long serialVersionUID = -4606175640614850599L;

        /* JADX INFO: renamed from: a */
        public final long f7794a;

        /* JADX INFO: renamed from: b */
        public final b<T, U> f7795b;

        /* JADX INFO: renamed from: c */
        public final int f7796c;

        /* JADX INFO: renamed from: d */
        public final int f7797d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f7798e;

        /* JADX INFO: renamed from: f */
        public volatile InterfaceC6491g<U> f7799f;

        /* JADX INFO: renamed from: g */
        public long f7800g;

        /* JADX INFO: renamed from: h */
        public int f7801h;

        public a(b<T, U> bVar, int i10, long j10) {
            this.f7794a = j10;
            this.f7795b = bVar;
            this.f7797d = i10;
            this.f7796c = i10 >> 2;
        }

        /* JADX INFO: renamed from: a */
        public final void m3802a(long j10) {
            if (this.f7801h != 1) {
                long j11 = this.f7800g + j10;
                if (j11 < this.f7796c) {
                    this.f7800g = j11;
                } else {
                    this.f7800g = 0L;
                    get().mo3783s(j11);
                }
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() throws Throwable {
            this.f7798e = true;
            this.f7795b.m3804e();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(U u9) throws Throwable {
            if (this.f7801h == 2) {
                this.f7795b.m3804e();
                return;
            }
            b<T, U> bVar = this.f7795b;
            if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                long j10 = bVar.f7816k.get();
                InterfaceC6491g c6492h = this.f7799f;
                if (j10 == 0 || !(c6492h == null || c6492h.isEmpty())) {
                    if (c6492h == null) {
                        c6492h = new C6492h(bVar.f7810d);
                        this.f7799f = c6492h;
                    }
                    if (!c6492h.offer(u9)) {
                        bVar.onError(new C0408f());
                    }
                } else {
                    bVar.f7807a.mo3785c(u9);
                    if (j10 != Long.MAX_VALUE) {
                        bVar.f7816k.decrementAndGet();
                    }
                    m3802a(1L);
                }
                if (bVar.decrementAndGet() == 0) {
                    return;
                }
            } else {
                InterfaceC6491g c6492h2 = this.f7799f;
                if (c6492h2 == null) {
                    c6492h2 = new C6492h(bVar.f7810d);
                    this.f7799f = c6492h2;
                }
                if (!c6492h2.offer(u9)) {
                    bVar.onError(new C0408f());
                    return;
                } else if (bVar.getAndIncrement() != 0) {
                    return;
                }
            }
            bVar.m3805g();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) throws Throwable {
            if (EnumC4810g.m7089e(this, interfaceC25951c)) {
                if (interfaceC25951c instanceof InterfaceC6488d) {
                    InterfaceC6488d interfaceC6488d = (InterfaceC6488d) interfaceC25951c;
                    int iMo1814g = interfaceC6488d.mo1814g(7);
                    if (iMo1814g == 1) {
                        this.f7801h = iMo1814g;
                        this.f7799f = interfaceC6488d;
                        this.f7798e = true;
                        this.f7795b.m3804e();
                        return;
                    }
                    if (iMo1814g == 2) {
                        this.f7801h = iMo1814g;
                        this.f7799f = interfaceC6488d;
                    }
                }
                interfaceC25951c.mo3783s(this.f7797d);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            EnumC4810g.m7088a(this);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return get() == EnumC4810g.CANCELLED;
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) throws Throwable {
            lazySet(EnumC4810g.CANCELLED);
            b<T, U> bVar = this.f7795b;
            if (bVar.f7813g.m8056c(th2)) {
                this.f7798e = true;
                bVar.f7817l.cancel();
                for (a<?, ?> aVar : bVar.f7815j.getAndSet(b.f7803T)) {
                    aVar.getClass();
                    EnumC4810g.m7088a(aVar);
                }
                bVar.m3804e();
            }
        }
    }

    /* JADX INFO: renamed from: Ih.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U> extends AtomicInteger implements InterfaceC25920f<T>, InterfaceC25951c {

        /* JADX INFO: renamed from: Q */
        public static final a<?, ?>[] f7802Q = new a[0];

        /* JADX INFO: renamed from: T */
        public static final a<?, ?>[] f7803T = new a[0];
        private static final long serialVersionUID = -2117620485640801370L;

        /* JADX INFO: renamed from: H */
        public int f7804H;

        /* JADX INFO: renamed from: L */
        public int f7805L;

        /* JADX INFO: renamed from: M */
        public final int f7806M;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25920f f7807a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super T, ? extends InterfaceC25949a<? extends U>> f7808b;

        /* JADX INFO: renamed from: c */
        public final int f7809c;

        /* JADX INFO: renamed from: d */
        public final int f7810d;

        /* JADX INFO: renamed from: e */
        public volatile InterfaceC6490f<U> f7811e;

        /* JADX INFO: renamed from: f */
        public volatile boolean f7812f;

        /* JADX INFO: renamed from: g */
        public final C5431c f7813g = new C5431c();

        /* JADX INFO: renamed from: h */
        public volatile boolean f7814h;

        /* JADX INFO: renamed from: j */
        public final AtomicReference<a<?, ?>[]> f7815j;

        /* JADX INFO: renamed from: k */
        public final AtomicLong f7816k;

        /* JADX INFO: renamed from: l */
        public InterfaceC25951c f7817l;

        /* JADX INFO: renamed from: x */
        public long f7818x;

        /* JADX INFO: renamed from: y */
        public long f7819y;

        public b(InterfaceC25920f interfaceC25920f, InterfaceC0875g interfaceC0875g, int i10, int i11) {
            AtomicReference<a<?, ?>[]> atomicReference = new AtomicReference<>();
            this.f7815j = atomicReference;
            this.f7816k = new AtomicLong();
            this.f7807a = interfaceC25920f;
            this.f7808b = interfaceC0875g;
            this.f7809c = i10;
            this.f7810d = i11;
            this.f7806M = Math.max(1, i10 >> 1);
            atomicReference.lazySet(f7802Q);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m3803a() {
            if (this.f7814h) {
                InterfaceC6490f<U> interfaceC6490f = this.f7811e;
                if (interfaceC6490f != null) {
                    interfaceC6490f.clear();
                }
                return true;
            }
            if (this.f7813g.get() == null) {
                return false;
            }
            InterfaceC6490f<U> interfaceC6490f2 = this.f7811e;
            if (interfaceC6490f2 != null) {
                interfaceC6490f2.clear();
            }
            this.f7813g.m8059f(this.f7807a);
            return true;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() throws Throwable {
            if (this.f7812f) {
                return;
            }
            this.f7812f = true;
            m3804e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) throws Throwable {
            if (this.f7812f) {
                return;
            }
            try {
                InterfaceC25949a<? extends U> interfaceC25949aMo32311apply = this.f7808b.mo32311apply(t9);
                Objects.requireNonNull(interfaceC25949aMo32311apply, "The mapper returned a null Publisher");
                InterfaceC25949a<? extends U> interfaceC25949a = interfaceC25949aMo32311apply;
                if (interfaceC25949a instanceof InterfaceC0877i) {
                    try {
                        Object obj = ((InterfaceC0877i) interfaceC25949a).get();
                        if (obj == null) {
                            if (this.f7809c == Integer.MAX_VALUE || this.f7814h) {
                                return;
                            }
                            int i10 = this.f7805L + 1;
                            this.f7805L = i10;
                            int i11 = this.f7806M;
                            if (i10 == i11) {
                                this.f7805L = 0;
                                this.f7817l.mo3783s(i11);
                                return;
                            }
                            return;
                        }
                        if (get() == 0 && compareAndSet(0, 1)) {
                            long j10 = this.f7816k.get();
                            InterfaceC6490f<U> interfaceC6490f = this.f7811e;
                            if (j10 == 0 || !(interfaceC6490f == 0 || interfaceC6490f.isEmpty())) {
                                if (interfaceC6490f == 0) {
                                    interfaceC6490f = (InterfaceC6490f<U>) m3806h();
                                }
                                if (!interfaceC6490f.offer(obj)) {
                                    onError(new C0408f());
                                }
                            } else {
                                this.f7807a.mo3785c(obj);
                                if (j10 != Long.MAX_VALUE) {
                                    this.f7816k.decrementAndGet();
                                }
                                if (this.f7809c != Integer.MAX_VALUE && !this.f7814h) {
                                    int i12 = this.f7805L + 1;
                                    this.f7805L = i12;
                                    int i13 = this.f7806M;
                                    if (i12 == i13) {
                                        this.f7805L = 0;
                                        this.f7817l.mo3783s(i13);
                                    }
                                }
                            }
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } else if (!m3806h().offer(obj)) {
                            onError(new C0408f());
                            return;
                        } else if (getAndIncrement() != 0) {
                            return;
                        }
                        m3805g();
                        return;
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        this.f7813g.m8056c(th2);
                        m3804e();
                        return;
                    }
                }
                int i14 = this.f7810d;
                long j11 = this.f7818x;
                this.f7818x = 1 + j11;
                a<?, ?> aVar = new a<>(this, i14, j11);
                while (true) {
                    AtomicReference<a<?, ?>[]> atomicReference = this.f7815j;
                    a<?, ?>[] aVarArr = atomicReference.get();
                    if (aVarArr == f7803T) {
                        EnumC4810g.m7088a(aVar);
                        return;
                    }
                    int length = aVarArr.length;
                    a<?, ?>[] aVarArr2 = new a[length + 1];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                    aVarArr2[length] = aVar;
                    do {
                        if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                            interfaceC25949a.mo32265a(aVar);
                            return;
                        }
                    } while (atomicReference.get() == aVarArr);
                }
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                this.f7817l.cancel();
                onError(th3);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            InterfaceC6490f<U> interfaceC6490f;
            if (this.f7814h) {
                return;
            }
            this.f7814h = true;
            this.f7817l.cancel();
            AtomicReference<a<?, ?>[]> atomicReference = this.f7815j;
            a<?, ?>[] aVarArr = f7803T;
            a<?, ?>[] andSet = atomicReference.getAndSet(aVarArr);
            if (andSet != aVarArr) {
                for (a<?, ?> aVar : andSet) {
                    aVar.getClass();
                    EnumC4810g.m7088a(aVar);
                }
                this.f7813g.m8057d();
            }
            if (getAndIncrement() != 0 || (interfaceC6490f = this.f7811e) == null) {
                return;
            }
            interfaceC6490f.clear();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f7817l, interfaceC25951c)) {
                this.f7817l = interfaceC25951c;
                this.f7807a.mo3781d(this);
                if (this.f7814h) {
                    return;
                }
                int i10 = this.f7809c;
                if (i10 == Integer.MAX_VALUE) {
                    interfaceC25951c.mo3783s(Long.MAX_VALUE);
                } else {
                    interfaceC25951c.mo3783s(i10);
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m3804e() throws Throwable {
            if (getAndIncrement() == 0) {
                m3805g();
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
        /* JADX INFO: renamed from: g */
        public final void m3805g() throws Throwable {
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
            InterfaceC6491g<U> interfaceC6491g;
            int i13;
            boolean z13;
            long j13;
            long jAddAndGet;
            InterfaceC25920f interfaceC25920f = this.f7807a;
            int iAddAndGet = 1;
            while (!m3803a()) {
                InterfaceC6490f<U> interfaceC6490f = this.f7811e;
                long jAddAndGet2 = this.f7816k.get();
                boolean z14 = jAddAndGet2 == Long.MAX_VALUE;
                if (interfaceC6490f != null) {
                    long j14 = 0;
                    j10 = 0;
                    while (true) {
                        if (jAddAndGet2 == 0) {
                            z10 = true;
                            break;
                        }
                        z10 = true;
                        U uPoll2 = interfaceC6490f.poll();
                        if (m3803a()) {
                            return;
                        }
                        if (uPoll2 == null) {
                            break;
                        }
                        interfaceC25920f.mo3785c(uPoll2);
                        j10++;
                        j14++;
                        jAddAndGet2--;
                    }
                    if (j14 != 0) {
                        jAddAndGet2 = z14 ? Long.MAX_VALUE : this.f7816k.addAndGet(-j14);
                    }
                } else {
                    z10 = true;
                    j10 = 0;
                }
                boolean z15 = this.f7812f;
                InterfaceC6490f<U> interfaceC6490f2 = this.f7811e;
                a<?, ?>[] aVarArr = this.f7815j.get();
                int length = aVarArr.length;
                if (z15 && ((interfaceC6490f2 == null || interfaceC6490f2.isEmpty()) && length == 0)) {
                    this.f7813g.m8059f(this.f7807a);
                    return;
                }
                if (length != 0) {
                    long j15 = this.f7819y;
                    int i14 = this.f7804H;
                    if (length > i14) {
                        j11 = 0;
                        if (aVarArr[i14].f7794a != j15) {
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
                            if (m3803a()) {
                                return;
                            }
                            aVar = aVarArr[i12];
                            uPoll = null;
                            while (true) {
                                interfaceC6491g = aVar.f7799f;
                                if (interfaceC6491g != null) {
                                    i10 = iAddAndGet;
                                    i11 = i11;
                                    aVarArr = aVarArr;
                                    break;
                                }
                                i10 = iAddAndGet;
                                j13 = j11;
                                while (j12 != j11) {
                                    if (m3803a()) {
                                        return;
                                    }
                                    try {
                                        uPoll = interfaceC6491g.poll();
                                        if (uPoll == null) {
                                            break;
                                        }
                                        interfaceC25920f.mo3785c(uPoll);
                                        j12--;
                                        j13++;
                                    } catch (Throwable th2) {
                                        C0404b.m729j(th2);
                                        EnumC4810g.m7088a(aVar);
                                        this.f7813g.m8056c(th2);
                                        this.f7817l.cancel();
                                        if (m3803a()) {
                                            return;
                                        }
                                        m3807i(aVar);
                                        i13 = i11 + 1;
                                        aVarArr = aVarArr;
                                        z12 = z10;
                                    }
                                }
                                if (j13 != j11) {
                                    if (z14) {
                                        jAddAndGet = Long.MAX_VALUE;
                                    } else {
                                        jAddAndGet = this.f7816k.addAndGet(-j13);
                                    }
                                    aVar.m3802a(j13);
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
                            z13 = aVar.f7798e;
                            InterfaceC6491g<U> interfaceC6491g2 = aVar.f7799f;
                            if (z13 && (interfaceC6491g2 == null || interfaceC6491g2.isEmpty())) {
                                m3807i(aVar);
                                if (m3803a()) {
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
                        this.f7804H = i12;
                        this.f7819y = aVarArr[i12].f7794a;
                    } else {
                        j11 = 0;
                    }
                    if (length <= i14) {
                        i14 = 0;
                    }
                    for (int i15 = 0; i15 < length && aVarArr[i14].f7794a != j15; i15++) {
                        i14++;
                        if (i14 == length) {
                            i14 = 0;
                        }
                    }
                    this.f7804H = i14;
                    this.f7819y = aVarArr[i14].f7794a;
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
                        if (m3803a()) {
                            return;
                        }
                        aVar = aVarArr[i12];
                        uPoll = null;
                        while (true) {
                            interfaceC6491g = aVar.f7799f;
                            if (interfaceC6491g != null) {
                                i10 = iAddAndGet;
                                j13 = j11;
                                while (j12 != j11) {
                                    if (m3803a()) {
                                        return;
                                    }
                                    uPoll = interfaceC6491g.poll();
                                    if (uPoll == null) {
                                        break;
                                        break;
                                    } else {
                                        interfaceC25920f.mo3785c(uPoll);
                                        j12--;
                                        j13++;
                                    }
                                }
                                if (j13 != j11) {
                                    if (z14) {
                                        jAddAndGet = this.f7816k.addAndGet(-j13);
                                    } else {
                                        jAddAndGet = Long.MAX_VALUE;
                                    }
                                    aVar.m3802a(j13);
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
                        z13 = aVar.f7798e;
                        InterfaceC6491g<U> interfaceC6491g3 = aVar.f7799f;
                        if (z13) {
                            m3807i(aVar);
                            if (m3803a()) {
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
                    this.f7804H = i12;
                    this.f7819y = aVarArr[i12].f7794a;
                } else {
                    i10 = iAddAndGet;
                    j11 = 0;
                    z11 = false;
                }
                long j16 = j10;
                if (j16 != j11 && !this.f7814h) {
                    this.f7817l.mo3783s(j16);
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

        /* JADX INFO: renamed from: h */
        public final InterfaceC6490f m3806h() {
            InterfaceC6490f<U> c6493i = this.f7811e;
            if (c6493i == null) {
                c6493i = this.f7809c == Integer.MAX_VALUE ? new C6493i<>(this.f7810d) : new C6492h<>(this.f7809c);
                this.f7811e = c6493i;
            }
            return c6493i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: i */
        public final void m3807i(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            while (true) {
                AtomicReference<a<?, ?>[]> atomicReference = this.f7815j;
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
                    aVarArr = f7802Q;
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

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) throws Throwable {
            if (this.f7812f) {
                C7220a.m9702a(th2);
                return;
            }
            if (this.f7813g.m8056c(th2)) {
                this.f7812f = true;
                for (a<?, ?> aVar : this.f7815j.getAndSet(f7803T)) {
                    aVar.getClass();
                    EnumC4810g.m7088a(aVar);
                }
                m3804e();
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) throws Throwable {
            if (EnumC4810g.m7090g(j10)) {
                C13019q.m16756d(this.f7816k, j10);
                m3804e();
            }
        }
    }

    public C2410h(AbstractC25917c abstractC25917c, InterfaceC0875g interfaceC0875g, int i10, int i11) {
        super(abstractC25917c);
        this.f7791c = interfaceC0875g;
        this.f7792d = i10;
        this.f7793e = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        AbstractC25917c<T> abstractC25917c = this.f7721b;
        boolean z10 = abstractC25917c instanceof InterfaceC0877i;
        InterfaceC0875g<? super T, ? extends InterfaceC25949a<? extends U>> interfaceC0875g = this.f7791c;
        if (!z10) {
            abstractC25917c.m32270g(new b(interfaceC25920f, interfaceC0875g, this.f7792d, this.f7793e));
            return;
        }
        try {
            C0003d.c cVar = (Object) ((InterfaceC0877i) abstractC25917c).get();
            if (cVar == null) {
                interfaceC25920f.mo3781d(EnumC4807d.INSTANCE);
                interfaceC25920f.mo3780b();
                return;
            }
            try {
                InterfaceC25949a<? extends U> interfaceC25949aMo32311apply = interfaceC0875g.mo32311apply(cVar);
                Objects.requireNonNull(interfaceC25949aMo32311apply, "The mapper returned a null Publisher");
                InterfaceC25949a<? extends U> interfaceC25949a = interfaceC25949aMo32311apply;
                if (!(interfaceC25949a instanceof InterfaceC0877i)) {
                    interfaceC25949a.mo32265a(interfaceC25920f);
                    return;
                }
                try {
                    Object obj = ((InterfaceC0877i) interfaceC25949a).get();
                    if (obj != null) {
                        interfaceC25920f.mo3781d(new C4808e(interfaceC25920f, obj));
                    } else {
                        interfaceC25920f.mo3781d(EnumC4807d.INSTANCE);
                        interfaceC25920f.mo3780b();
                    }
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    EnumC4807d.m7085a(th2, interfaceC25920f);
                }
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                EnumC4807d.m7085a(th3, interfaceC25920f);
            }
        } catch (Throwable th4) {
            C0404b.m729j(th4);
            EnumC4807d.m7085a(th4, interfaceC25920f);
        }
    }
}
