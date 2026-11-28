package p230Kh;

import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25924j;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p167Hh.AbstractC1969b;
import p311Oh.C4519p;
import p415Th.C6493i;
import p415Th.InterfaceC6486b;
import p415Th.InterfaceC6491g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3335p<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final AbstractC25926l f11241b;

    /* JADX INFO: renamed from: c */
    public final int f11242c;

    /* JADX INFO: renamed from: Kh.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC1969b<T> implements InterfaceC25925k<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11243a;

        /* JADX INFO: renamed from: b */
        public final AbstractC25926l.b f11244b;

        /* JADX INFO: renamed from: c */
        public final int f11245c;

        /* JADX INFO: renamed from: d */
        public InterfaceC6491g<T> f11246d;

        /* JADX INFO: renamed from: e */
        public InterfaceC0136b f11247e;

        /* JADX INFO: renamed from: f */
        public Throwable f11248f;

        /* JADX INFO: renamed from: g */
        public volatile boolean f11249g;

        /* JADX INFO: renamed from: h */
        public volatile boolean f11250h;

        /* JADX INFO: renamed from: j */
        public int f11251j;

        /* JADX INFO: renamed from: k */
        public boolean f11252k;

        public a(InterfaceC25925k interfaceC25925k, AbstractC25926l.b bVar, int i10) {
            this.f11243a = interfaceC25925k;
            this.f11244b = bVar;
            this.f11245c = i10;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11247e, interfaceC0136b)) {
                this.f11247e = interfaceC0136b;
                if (interfaceC0136b instanceof InterfaceC6486b) {
                    InterfaceC6486b interfaceC6486b = (InterfaceC6486b) interfaceC0136b;
                    int iMo1814g = interfaceC6486b.mo1814g(7);
                    if (iMo1814g == 1) {
                        this.f11251j = iMo1814g;
                        this.f11246d = interfaceC6486b;
                        this.f11249g = true;
                        this.f11243a.mo1742a(this);
                        if (getAndIncrement() == 0) {
                            this.f11244b.mo6837b(this);
                            return;
                        }
                        return;
                    }
                    if (iMo1814g == 2) {
                        this.f11251j = iMo1814g;
                        this.f11246d = interfaceC6486b;
                        this.f11243a.mo1742a(this);
                        return;
                    }
                }
                this.f11246d = new C6493i(this.f11245c);
                this.f11243a.mo1742a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11249g) {
                return;
            }
            this.f11249g = true;
            if (getAndIncrement() == 0) {
                this.f11244b.mo6837b(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f11249g) {
                return;
            }
            if (this.f11251j != 2) {
                this.f11246d.offer(t9);
            }
            if (getAndIncrement() == 0) {
                this.f11244b.mo6837b(this);
            }
        }

        @Override // p415Th.InterfaceC6491g
        public final void clear() {
            this.f11246d.clear();
        }

        /* JADX INFO: renamed from: d */
        public final boolean m5213d(boolean z10, boolean z11, InterfaceC25925k<? super T> interfaceC25925k) {
            if (this.f11250h) {
                this.f11246d.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th2 = this.f11248f;
            if (th2 != null) {
                this.f11250h = true;
                this.f11246d.clear();
                interfaceC25925k.onError(th2);
                this.f11244b.dispose();
                return true;
            }
            if (!z11) {
                return false;
            }
            this.f11250h = true;
            interfaceC25925k.mo1743b();
            this.f11244b.dispose();
            return true;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f11250h) {
                return;
            }
            this.f11250h = true;
            this.f11247e.dispose();
            this.f11244b.dispose();
            if (this.f11252k || getAndIncrement() != 0) {
                return;
            }
            this.f11246d.clear();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11250h;
        }

        @Override // p415Th.InterfaceC6487c
        /* JADX INFO: renamed from: g */
        public final int mo1814g(int i10) {
            this.f11252k = true;
            return 2;
        }

        @Override // p415Th.InterfaceC6491g
        public final boolean isEmpty() {
            return this.f11246d.isEmpty();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            if (this.f11249g) {
                C7220a.m9702a(th2);
                return;
            }
            this.f11248f = th2;
            this.f11249g = true;
            if (getAndIncrement() == 0) {
                this.f11244b.mo6837b(this);
            }
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() throws Throwable {
            return this.f11246d.poll();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f11252k) {
                int iAddAndGet = 1;
                while (!this.f11250h) {
                    boolean z10 = this.f11249g;
                    Throwable th2 = this.f11248f;
                    if (z10 && th2 != null) {
                        this.f11250h = true;
                        this.f11243a.onError(this.f11248f);
                        this.f11244b.dispose();
                        return;
                    }
                    this.f11243a.mo1744c(null);
                    if (z10) {
                        this.f11250h = true;
                        Throwable th3 = this.f11248f;
                        if (th3 != null) {
                            this.f11243a.onError(th3);
                        } else {
                            this.f11243a.mo1743b();
                        }
                        this.f11244b.dispose();
                        return;
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                return;
            }
            InterfaceC6491g<T> interfaceC6491g = this.f11246d;
            InterfaceC25925k<? super T> interfaceC25925k = this.f11243a;
            int iAddAndGet2 = 1;
            while (!m5213d(this.f11249g, interfaceC6491g.isEmpty(), interfaceC25925k)) {
                while (true) {
                    boolean z11 = this.f11249g;
                    try {
                        T tPoll = interfaceC6491g.poll();
                        boolean z12 = tPoll == null;
                        if (m5213d(z11, z12, interfaceC25925k)) {
                            return;
                        }
                        if (z12) {
                            break;
                        } else {
                            interfaceC25925k.mo1744c(tPoll);
                        }
                    } catch (Throwable th4) {
                        C0404b.m729j(th4);
                        this.f11250h = true;
                        this.f11247e.dispose();
                        interfaceC6491g.clear();
                        interfaceC25925k.onError(th4);
                        this.f11244b.dispose();
                        return;
                    }
                }
                iAddAndGet2 = addAndGet(-iAddAndGet2);
                if (iAddAndGet2 == 0) {
                    return;
                }
            }
        }
    }

    public C3335p(AbstractC25923i abstractC25923i, AbstractC25926l abstractC25926l, int i10) {
        super(abstractC25923i);
        this.f11241b = abstractC25926l;
        this.f11242c = i10;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        AbstractC25926l abstractC25926l = this.f11241b;
        boolean z10 = abstractC25926l instanceof C4519p;
        InterfaceC25924j<T> interfaceC25924j = this.f11150a;
        if (z10) {
            interfaceC25924j.mo32274d(interfaceC25925k);
        } else {
            interfaceC25924j.mo32274d(new a(interfaceC25925k, abstractC25926l.mo6834b(), this.f11242c));
        }
    }
}
