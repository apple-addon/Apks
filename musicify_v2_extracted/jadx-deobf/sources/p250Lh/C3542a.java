package p250Lh;

import com.apple.android.music.library3.librarypin.C13019q;
import de.AbstractC18125f;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import p039Bh.C0404b;
import p039Bh.C0408f;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25950b;
import p1003zk.InterfaceC25951c;
import p188Ih.C2412j;
import p353Qh.EnumC4810g;
import p415Th.C6492h;
import p415Th.InterfaceC6488d;
import p415Th.InterfaceC6491g;

/* JADX INFO: renamed from: Lh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3542a<T> extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final C2412j f11896b;

    /* JADX INFO: renamed from: c */
    public final int f11897c;

    /* JADX INFO: renamed from: d */
    public final int f11898d;

    /* JADX INFO: renamed from: Lh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicInteger implements InterfaceC25920f<T> {
        private static final long serialVersionUID = -4470634016609963609L;

        /* JADX INFO: renamed from: H */
        public int f11899H;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25950b<? super T>[] f11900a;

        /* JADX INFO: renamed from: b */
        public final AtomicLongArray f11901b;

        /* JADX INFO: renamed from: c */
        public final long[] f11902c;

        /* JADX INFO: renamed from: d */
        public final int f11903d;

        /* JADX INFO: renamed from: e */
        public final int f11904e;

        /* JADX INFO: renamed from: f */
        public InterfaceC25951c f11905f;

        /* JADX INFO: renamed from: g */
        public InterfaceC6491g<T> f11906g;

        /* JADX INFO: renamed from: h */
        public Throwable f11907h;

        /* JADX INFO: renamed from: j */
        public volatile boolean f11908j;

        /* JADX INFO: renamed from: k */
        public int f11909k;

        /* JADX INFO: renamed from: l */
        public volatile boolean f11910l;

        /* JADX INFO: renamed from: x */
        public final AtomicInteger f11911x = new AtomicInteger();

        /* JADX INFO: renamed from: y */
        public int f11912y;

        /* JADX INFO: renamed from: Lh.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C25982a implements InterfaceC25951c {

            /* JADX INFO: renamed from: a */
            public final int f11913a;

            /* JADX INFO: renamed from: b */
            public final int f11914b;

            public C25982a(int i10, int i11) {
                this.f11913a = i10;
                this.f11914b = i11;
            }

            @Override // p1003zk.InterfaceC25951c
            public final void cancel() {
                if (a.this.f11901b.compareAndSet(this.f11913a + this.f11914b, 0L, 1L)) {
                    a aVar = a.this;
                    int i10 = this.f11914b;
                    if (aVar.f11901b.decrementAndGet(i10 + i10) == 0) {
                        aVar.f11910l = true;
                        aVar.f11905f.cancel();
                        if (aVar.getAndIncrement() == 0) {
                            aVar.f11906g.clear();
                        }
                    }
                }
            }

            @Override // p1003zk.InterfaceC25951c
            /* JADX INFO: renamed from: s */
            public final void mo3783s(long j10) {
                long j11;
                if (EnumC4810g.m7090g(j10)) {
                    a aVar = a.this;
                    AtomicLongArray atomicLongArray = aVar.f11901b;
                    do {
                        j11 = atomicLongArray.get(this.f11913a);
                        if (j11 == Long.MAX_VALUE) {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.f11913a, j11, C13019q.m16757e(j11, j10)));
                    if (aVar.f11911x.get() == this.f11914b) {
                        aVar.m5473a();
                    }
                }
            }
        }

        public a(InterfaceC25950b<? super T>[] interfaceC25950bArr, int i10) {
            this.f11900a = interfaceC25950bArr;
            this.f11903d = i10;
            this.f11904e = i10 - (i10 >> 2);
            int length = interfaceC25950bArr.length;
            int i11 = length + length;
            AtomicLongArray atomicLongArray = new AtomicLongArray(i11 + 1);
            this.f11901b = atomicLongArray;
            atomicLongArray.lazySet(i11, length);
            this.f11902c = new long[length];
        }

        /* JADX INFO: renamed from: a */
        public final void m5473a() {
            long j10;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            boolean z10 = true;
            long j11 = 1;
            int i10 = 0;
            if (this.f11899H == 1) {
                InterfaceC6491g<T> interfaceC6491g = this.f11906g;
                InterfaceC25950b<? super T>[] interfaceC25950bArr = this.f11900a;
                AtomicLongArray atomicLongArray = this.f11901b;
                long[] jArr = this.f11902c;
                int length = jArr.length;
                int i11 = this.f11909k;
                int iAddAndGet = 1;
                while (true) {
                    int i12 = 0;
                    do {
                        if (this.f11910l) {
                            interfaceC6491g.clear();
                            return;
                        }
                        if (interfaceC6491g.isEmpty()) {
                            int length2 = interfaceC25950bArr.length;
                            while (i10 < length2) {
                                interfaceC25950bArr[i10].mo3780b();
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
                                T tPoll = interfaceC6491g.poll();
                                if (tPoll == null) {
                                    int length3 = interfaceC25950bArr.length;
                                    while (i10 < length3) {
                                        interfaceC25950bArr[i10].mo3780b();
                                        i10++;
                                    }
                                    return;
                                }
                                interfaceC25950bArr[i11].mo3785c(tPoll);
                                jArr[i11] = j13 + 1;
                                i12 = 0;
                            } catch (Throwable th3) {
                                C0404b.m729j(th3);
                                this.f11905f.cancel();
                                int length4 = interfaceC25950bArr.length;
                                while (i10 < length4) {
                                    interfaceC25950bArr[i10].onError(th3);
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
                        this.f11909k = i11;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i13;
                    }
                }
            } else {
                InterfaceC6491g<T> interfaceC6491g2 = this.f11906g;
                InterfaceC25950b<? super T>[] interfaceC25950bArr2 = this.f11900a;
                AtomicLongArray atomicLongArray2 = this.f11901b;
                long[] jArr2 = this.f11902c;
                int length5 = jArr2.length;
                int i14 = this.f11909k;
                int i15 = this.f11912y;
                int i16 = 1;
                while (true) {
                    boolean z11 = z10;
                    int i17 = 0;
                    while (true) {
                        if (this.f11910l) {
                            interfaceC6491g2.clear();
                            return;
                        }
                        boolean z12 = this.f11908j;
                        j10 = j11;
                        if (z12 && (th2 = this.f11907h) != null) {
                            interfaceC6491g2.clear();
                            int length6 = interfaceC25950bArr2.length;
                            while (i10 < length6) {
                                interfaceC25950bArr2[i10].onError(th2);
                                i10++;
                            }
                            return;
                        }
                        boolean zIsEmpty = interfaceC6491g2.isEmpty();
                        if (z12 && zIsEmpty) {
                            int length7 = interfaceC25950bArr2.length;
                            while (i10 < length7) {
                                interfaceC25950bArr2[i10].mo3780b();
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
                                T tPoll2 = interfaceC6491g2.poll();
                                if (tPoll2 == null) {
                                    break;
                                }
                                interfaceC25950bArr2[i14].mo3785c(tPoll2);
                                jArr2[i14] = j15 + j10;
                                i15++;
                                if (i15 == this.f11904e) {
                                    this.f11905f.mo3783s(i15);
                                    i15 = 0;
                                }
                                i17 = 0;
                            } catch (Throwable th4) {
                                C0404b.m729j(th4);
                                this.f11905f.cancel();
                                int length8 = interfaceC25950bArr2.length;
                                while (i10 < length8) {
                                    interfaceC25950bArr2[i10].onError(th4);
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
                        this.f11909k = i14;
                        this.f11912y = i15;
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

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            this.f11908j = true;
            m5473a();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (this.f11899H != 0 || this.f11906g.offer(t9)) {
                m5473a();
            } else {
                this.f11905f.cancel();
                onError(new C0408f());
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f11905f, interfaceC25951c)) {
                this.f11905f = interfaceC25951c;
                if (interfaceC25951c instanceof InterfaceC6488d) {
                    InterfaceC6488d interfaceC6488d = (InterfaceC6488d) interfaceC25951c;
                    int iMo1814g = interfaceC6488d.mo1814g(7);
                    if (iMo1814g == 1) {
                        this.f11899H = iMo1814g;
                        this.f11906g = interfaceC6488d;
                        this.f11908j = true;
                        m5474e();
                        m5473a();
                        return;
                    }
                    if (iMo1814g == 2) {
                        this.f11899H = iMo1814g;
                        this.f11906g = interfaceC6488d;
                        m5474e();
                        interfaceC25951c.mo3783s(this.f11903d);
                        return;
                    }
                }
                this.f11906g = new C6492h(this.f11903d);
                m5474e();
                interfaceC25951c.mo3783s(this.f11903d);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m5474e() {
            InterfaceC25950b<? super T>[] interfaceC25950bArr = this.f11900a;
            int length = interfaceC25950bArr.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                this.f11911x.lazySet(i11);
                interfaceC25950bArr[i10].mo3781d(new C25982a(i10, length));
                i10 = i11;
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            this.f11907h = th2;
            this.f11908j = true;
            m5473a();
        }
    }

    public C3542a(C2412j c2412j, int i10, int i11) {
        super(6);
        this.f11896b = c2412j;
        this.f11897c = i10;
        this.f11898d = i11;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: a1 */
    public final int mo5472a1() {
        return this.f11897c;
    }
}
