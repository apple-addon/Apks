package p230Kh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p000A.C0004e;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25924j;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p374Rh.C5431c;
import p415Th.C6493i;
import p415Th.InterfaceC6486b;
import p415Th.InterfaceC6491g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3341v<T, R> extends AbstractC3320a<T, R> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends R>> f11284b;

    /* JADX INFO: renamed from: c */
    public final int f11285c;

    /* JADX INFO: renamed from: Kh.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends AtomicReference<InterfaceC0136b> implements InterfaceC25925k<R> {
        private static final long serialVersionUID = 3837284832786408377L;

        /* JADX INFO: renamed from: a */
        public final b<T, R> f11286a;

        /* JADX INFO: renamed from: b */
        public final long f11287b;

        /* JADX INFO: renamed from: c */
        public final int f11288c;

        /* JADX INFO: renamed from: d */
        public volatile InterfaceC6491g<R> f11289d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f11290e;

        public a(b<T, R> bVar, long j10, int i10) {
            this.f11286a = bVar;
            this.f11287b = j10;
            this.f11288c = i10;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1812o(this, interfaceC0136b)) {
                if (interfaceC0136b instanceof InterfaceC6486b) {
                    InterfaceC6486b interfaceC6486b = (InterfaceC6486b) interfaceC0136b;
                    int iMo1814g = interfaceC6486b.mo1814g(7);
                    if (iMo1814g == 1) {
                        this.f11289d = interfaceC6486b;
                        this.f11290e = true;
                        this.f11286a.m5216d();
                        return;
                    } else if (iMo1814g == 2) {
                        this.f11289d = interfaceC6486b;
                        return;
                    }
                }
                this.f11289d = new C6493i(this.f11288c);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11287b == this.f11286a.f11300j) {
                this.f11290e = true;
                this.f11286a.m5216d();
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(R r10) {
            InterfaceC6491g<R> interfaceC6491g = this.f11289d;
            if (this.f11287b != this.f11286a.f11300j || interfaceC6491g == null) {
                return;
            }
            if (r10 != null) {
                interfaceC6491g.offer(r10);
            }
            this.f11286a.m5216d();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            b<T, R> bVar = this.f11286a;
            bVar.getClass();
            if (this.f11287b != bVar.f11300j || !bVar.f11295d.m8055b(th2)) {
                C7220a.m9702a(th2);
                return;
            }
            bVar.f11298g.dispose();
            bVar.f11296e = true;
            this.f11290e = true;
            bVar.m5216d();
        }
    }

    /* JADX INFO: renamed from: Kh.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> extends AtomicInteger implements InterfaceC25925k<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: k */
        public static final a<Object, Object> f11291k;
        private static final long serialVersionUID = -3491074160481096299L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super R> f11292a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends R>> f11293b;

        /* JADX INFO: renamed from: c */
        public final int f11294c;

        /* JADX INFO: renamed from: e */
        public volatile boolean f11296e;

        /* JADX INFO: renamed from: f */
        public volatile boolean f11297f;

        /* JADX INFO: renamed from: g */
        public InterfaceC0136b f11298g;

        /* JADX INFO: renamed from: j */
        public volatile long f11300j;

        /* JADX INFO: renamed from: h */
        public final AtomicReference<a<T, R>> f11299h = new AtomicReference<>();

        /* JADX INFO: renamed from: d */
        public final C5431c f11295d = new C5431c();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            f11291k = aVar;
            EnumC1101b.m1809a(aVar);
        }

        public b(InterfaceC25925k interfaceC25925k, InterfaceC0875g interfaceC0875g, int i10) {
            this.f11292a = interfaceC25925k;
            this.f11293b = interfaceC0875g;
            this.f11294c = i10;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11298g, interfaceC0136b)) {
                this.f11298g = interfaceC0136b;
                this.f11292a.mo1742a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11296e) {
                return;
            }
            this.f11296e = true;
            m5216d();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            long j10 = this.f11300j + 1;
            this.f11300j = j10;
            a<T, R> aVar = this.f11299h.get();
            if (aVar != null) {
                EnumC1101b.m1809a(aVar);
            }
            try {
                InterfaceC25924j<? extends R> interfaceC25924jMo32311apply = this.f11293b.mo32311apply(t9);
                Objects.requireNonNull(interfaceC25924jMo32311apply, "The ObservableSource returned is null");
                InterfaceC25924j<? extends R> interfaceC25924j = interfaceC25924jMo32311apply;
                a<T, R> aVar2 = new a<>(this, j10, this.f11294c);
                while (true) {
                    a<T, R> aVar3 = this.f11299h.get();
                    if (aVar3 == f11291k) {
                        return;
                    }
                    AtomicReference<a<T, R>> atomicReference = this.f11299h;
                    do {
                        if (atomicReference.compareAndSet(aVar3, aVar2)) {
                            interfaceC25924j.mo32274d(aVar2);
                            return;
                        }
                    } while (atomicReference.get() == aVar3);
                }
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                this.f11298g.dispose();
                onError(th2);
            }
        }

        /* JADX WARN: Code duplicated, block: B:78:0x00ba A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x000e A[SYNTHETIC] */
        /* JADX INFO: renamed from: d */
        public final void m5216d() {
            InterfaceC6491g<R> interfaceC6491g;
            C0004e c0004ePoll;
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC25925k<? super R> interfaceC25925k = this.f11292a;
            AtomicReference<a<T, R>> atomicReference = this.f11299h;
            int iAddAndGet = 1;
            while (!this.f11297f) {
                if (this.f11296e) {
                    boolean z10 = atomicReference.get() == null;
                    if (this.f11295d.get() != null) {
                        this.f11295d.m8058e(interfaceC25925k);
                        return;
                    } else if (z10) {
                        interfaceC25925k.mo1743b();
                        return;
                    }
                }
                a<T, R> aVar = atomicReference.get();
                if (aVar != null && (interfaceC6491g = aVar.f11289d) != null) {
                    boolean z11 = false;
                    while (!this.f11297f) {
                        if (aVar == atomicReference.get()) {
                            if (this.f11295d.get() != null) {
                                this.f11295d.m8058e(interfaceC25925k);
                                return;
                            }
                            boolean z12 = aVar.f11290e;
                            try {
                                c0004ePoll = interfaceC6491g.poll();
                            } catch (Throwable th2) {
                                C0404b.m729j(th2);
                                this.f11295d.m8056c(th2);
                                while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                                }
                                a<T, R> andSet = this.f11299h.getAndSet((a<T, R>) f11291k);
                                if (andSet != null) {
                                    EnumC1101b.m1809a(andSet);
                                }
                                this.f11298g.dispose();
                                this.f11296e = true;
                                z11 = true;
                                c0004ePoll = null;
                            }
                            boolean z13 = c0004ePoll == null;
                            if (z12 && z13) {
                                while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                                }
                            } else if (!z13) {
                                interfaceC25925k.mo1744c(c0004ePoll);
                            }
                            if (z11) {
                                continue;
                            }
                        }
                        z11 = true;
                        if (z11) {
                            continue;
                        }
                    }
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f11297f) {
                return;
            }
            this.f11297f = true;
            this.f11298g.dispose();
            a<T, R> andSet = this.f11299h.getAndSet((a<T, R>) f11291k);
            if (andSet != null) {
                EnumC1101b.m1809a(andSet);
            }
            this.f11295d.m8057d();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11297f;
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            if (this.f11296e || !this.f11295d.m8055b(th2)) {
                C7220a.m9702a(th2);
                return;
            }
            a<T, R> andSet = this.f11299h.getAndSet((a<T, R>) f11291k);
            if (andSet != null) {
                EnumC1101b.m1809a(andSet);
            }
            this.f11296e = true;
            m5216d();
        }
    }

    public C3341v(AbstractC25923i abstractC25923i, InterfaceC0875g interfaceC0875g, int i10) {
        super(abstractC25923i);
        this.f11284b = interfaceC0875g;
        this.f11285c = i10;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super R> interfaceC25925k) {
        InterfaceC25924j<T> interfaceC25924j = this.f11150a;
        InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends R>> interfaceC0875g = this.f11284b;
        if (C3338s.m5215a(interfaceC25924j, interfaceC25925k, interfaceC0875g)) {
            return;
        }
        interfaceC25924j.mo32274d(new b(interfaceC25925k, interfaceC0875g, this.f11285c));
    }
}
