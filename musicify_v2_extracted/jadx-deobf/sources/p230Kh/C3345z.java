package p230Kh;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25924j;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p105Eh.EnumC1102c;
import p415Th.C6493i;

/* JADX INFO: renamed from: Kh.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3345z<T, R> extends AbstractC25923i<R> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25924j<? extends T>[] f11326a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super Object[], ? extends R> f11327b;

    /* JADX INFO: renamed from: c */
    public final int f11328c;

    /* JADX INFO: renamed from: Kh.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC0136b {
        private static final long serialVersionUID = 2983708048395377667L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super R> f11329a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super Object[], ? extends R> f11330b;

        /* JADX INFO: renamed from: c */
        public final b<T, R>[] f11331c;

        /* JADX INFO: renamed from: d */
        public final T[] f11332d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f11333e;

        public a(InterfaceC25925k interfaceC25925k, InterfaceC0875g interfaceC0875g, int i10) {
            this.f11329a = interfaceC25925k;
            this.f11330b = interfaceC0875g;
            this.f11331c = new b[i10];
            this.f11332d = (T[]) new Object[i10];
        }

        /* JADX INFO: renamed from: a */
        public final void m5218a() {
            b<T, R>[] bVarArr = this.f11331c;
            for (b<T, R> bVar : bVarArr) {
                bVar.f11335b.clear();
            }
            for (b<T, R> bVar2 : bVarArr) {
                EnumC1101b.m1809a(bVar2.f11338e);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m5219b() {
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T, R>[] bVarArr = this.f11331c;
            InterfaceC25925k<? super R> interfaceC25925k = this.f11329a;
            T[] tArr = this.f11332d;
            int iAddAndGet = 1;
            while (true) {
                int i10 = 0;
                int i11 = 0;
                for (b<T, R> bVar : bVarArr) {
                    if (tArr[i11] == null) {
                        boolean z10 = bVar.f11336c;
                        T tPoll = bVar.f11335b.poll();
                        boolean z11 = tPoll == null;
                        if (this.f11333e) {
                            m5218a();
                            return;
                        }
                        if (z10) {
                            Throwable th3 = bVar.f11337d;
                            if (th3 != null) {
                                this.f11333e = true;
                                m5218a();
                                interfaceC25925k.onError(th3);
                                return;
                            } else if (z11) {
                                this.f11333e = true;
                                m5218a();
                                interfaceC25925k.mo1743b();
                                return;
                            }
                        }
                        if (z11) {
                            i10++;
                        } else {
                            tArr[i11] = tPoll;
                        }
                    } else if (bVar.f11336c && (th2 = bVar.f11337d) != null) {
                        this.f11333e = true;
                        m5218a();
                        interfaceC25925k.onError(th2);
                        return;
                    }
                    i11++;
                }
                if (i10 != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rMo32311apply = this.f11330b.mo32311apply(tArr.clone());
                        Objects.requireNonNull(rMo32311apply, "The zipper returned a null value");
                        interfaceC25925k.mo1744c(rMo32311apply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th4) {
                        C0404b.m729j(th4);
                        m5218a();
                        interfaceC25925k.onError(th4);
                        return;
                    }
                }
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f11333e) {
                return;
            }
            this.f11333e = true;
            for (b<T, R> bVar : this.f11331c) {
                EnumC1101b.m1809a(bVar.f11338e);
            }
            if (getAndIncrement() == 0) {
                for (b<T, R> bVar2 : this.f11331c) {
                    bVar2.f11335b.clear();
                }
            }
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11333e;
        }
    }

    /* JADX INFO: renamed from: Kh.z$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> implements InterfaceC25925k<T> {

        /* JADX INFO: renamed from: a */
        public final a<T, R> f11334a;

        /* JADX INFO: renamed from: b */
        public final C6493i<T> f11335b;

        /* JADX INFO: renamed from: c */
        public volatile boolean f11336c;

        /* JADX INFO: renamed from: d */
        public Throwable f11337d;

        /* JADX INFO: renamed from: e */
        public final AtomicReference<InterfaceC0136b> f11338e = new AtomicReference<>();

        public b(a<T, R> aVar, int i10) {
            this.f11334a = aVar;
            this.f11335b = new C6493i<>(i10);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            EnumC1101b.m1812o(this.f11338e, interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            this.f11336c = true;
            this.f11334a.m5219b();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            this.f11335b.offer(t9);
            this.f11334a.m5219b();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            this.f11337d = th2;
            this.f11336c = true;
            this.f11334a.m5219b();
        }
    }

    public C3345z(InterfaceC25924j[] interfaceC25924jArr, InterfaceC0875g interfaceC0875g, int i10) {
        this.f11326a = interfaceC25924jArr;
        this.f11327b = interfaceC0875g;
        this.f11328c = i10;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super R> interfaceC25925k) {
        InterfaceC25924j<? extends T>[] interfaceC25924jArr = this.f11326a;
        interfaceC25924jArr.getClass();
        int length = interfaceC25924jArr.length;
        if (length == 0) {
            interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
            interfaceC25925k.mo1743b();
            return;
        }
        a aVar = new a(interfaceC25925k, this.f11327b, length);
        int i10 = this.f11328c;
        b<T, R>[] bVarArr = aVar.f11331c;
        int length2 = bVarArr.length;
        for (int i11 = 0; i11 < length2; i11++) {
            bVarArr[i11] = new b<>(aVar, i10);
        }
        aVar.lazySet(0);
        aVar.f11329a.mo1742a(aVar);
        for (int i12 = 0; i12 < length2 && !aVar.f11333e; i12++) {
            interfaceC25924jArr[i12].mo32274d(bVarArr[i12]);
        }
    }
}
