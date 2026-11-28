package p230Kh;

import java.util.concurrent.TimeUnit;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p311Oh.C4505b;
import p394Sh.C6207c;

/* JADX INFO: renamed from: Kh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3323d<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final long f11168b;

    /* JADX INFO: renamed from: c */
    public final TimeUnit f11169c;

    /* JADX INFO: renamed from: d */
    public final C4505b f11170d;

    /* JADX INFO: renamed from: Kh.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25925k<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11171a;

        /* JADX INFO: renamed from: b */
        public final long f11172b;

        /* JADX INFO: renamed from: c */
        public final TimeUnit f11173c;

        /* JADX INFO: renamed from: d */
        public final AbstractC25926l.b f11174d;

        /* JADX INFO: renamed from: e */
        public InterfaceC0136b f11175e;

        /* JADX INFO: renamed from: Kh.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class RunnableC25980a implements Runnable {
            public RunnableC25980a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                try {
                    aVar.f11171a.mo1743b();
                } finally {
                    aVar.f11174d.dispose();
                }
            }
        }

        /* JADX INFO: renamed from: Kh.d$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public final class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final Throwable f11177a;

            public b(Throwable th2) {
                this.f11177a = th2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                try {
                    aVar.f11171a.onError(this.f11177a);
                } finally {
                    aVar.f11174d.dispose();
                }
            }
        }

        /* JADX INFO: renamed from: Kh.d$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public final class c implements Runnable {

            /* JADX INFO: renamed from: a */
            public final T f11179a;

            public c(T t9) {
                this.f11179a = t9;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.f11171a.mo1744c(this.f11179a);
            }
        }

        public a(InterfaceC25925k interfaceC25925k, long j10, TimeUnit timeUnit, AbstractC25926l.b bVar) {
            this.f11171a = interfaceC25925k;
            this.f11172b = j10;
            this.f11173c = timeUnit;
            this.f11174d = bVar;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11175e, interfaceC0136b)) {
                this.f11175e = interfaceC0136b;
                this.f11171a.mo1742a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            this.f11174d.mo6838c(new RunnableC25980a(), this.f11172b, this.f11173c);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            this.f11174d.mo6838c(new c(t9), this.f11172b, this.f11173c);
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11175e.dispose();
            this.f11174d.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11174d.mo318e();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            this.f11174d.mo6838c(new b(th2), 0L, this.f11173c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3323d(C3333n c3333n, C4505b c4505b) {
        super(c3333n);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f11168b = 10L;
        this.f11169c = timeUnit;
        this.f11170d = c4505b;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        C6207c c6207c = new C6207c(interfaceC25925k);
        AbstractC25926l.b bVarMo6834b = this.f11170d.mo6834b();
        this.f11150a.mo32274d(new a(c6207c, this.f11168b, this.f11169c, bVarMo6834b));
    }
}
