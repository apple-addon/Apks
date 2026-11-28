package p230Kh;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p311Oh.C4505b;
import p394Sh.C6207c;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3322c<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final long f11153b;

    /* JADX INFO: renamed from: c */
    public final TimeUnit f11154c;

    /* JADX INFO: renamed from: d */
    public final C4505b f11155d;

    /* JADX INFO: renamed from: Kh.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<InterfaceC0136b> implements Runnable, InterfaceC0136b {
        private static final long serialVersionUID = 6812032969491025141L;

        /* JADX INFO: renamed from: a */
        public final T f11156a;

        /* JADX INFO: renamed from: b */
        public final long f11157b;

        /* JADX INFO: renamed from: c */
        public final b<T> f11158c;

        /* JADX INFO: renamed from: d */
        public final AtomicBoolean f11159d = new AtomicBoolean();

        public a(T t9, long j10, b<T> bVar) {
            this.f11156a = t9;
            this.f11157b = j10;
            this.f11158c = bVar;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            EnumC1101b.m1809a(this);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return get() == EnumC1101b.DISPOSED;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f11159d.compareAndSet(false, true)) {
                b<T> bVar = this.f11158c;
                long j10 = this.f11157b;
                T t9 = this.f11156a;
                if (j10 == bVar.f11166g) {
                    bVar.f11160a.mo1744c(t9);
                    EnumC1101b.m1809a(this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Kh.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC25925k<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final C6207c f11160a;

        /* JADX INFO: renamed from: b */
        public final long f11161b;

        /* JADX INFO: renamed from: c */
        public final TimeUnit f11162c;

        /* JADX INFO: renamed from: d */
        public final AbstractC25926l.b f11163d;

        /* JADX INFO: renamed from: e */
        public InterfaceC0136b f11164e;

        /* JADX INFO: renamed from: f */
        public a<T> f11165f;

        /* JADX INFO: renamed from: g */
        public volatile long f11166g;

        /* JADX INFO: renamed from: h */
        public boolean f11167h;

        public b(C6207c c6207c, long j10, TimeUnit timeUnit, AbstractC25926l.b bVar) {
            this.f11160a = c6207c;
            this.f11161b = j10;
            this.f11162c = timeUnit;
            this.f11163d = bVar;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11164e, interfaceC0136b)) {
                this.f11164e = interfaceC0136b;
                this.f11160a.mo1742a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11167h) {
                return;
            }
            this.f11167h = true;
            a<T> aVar = this.f11165f;
            if (aVar != null) {
                EnumC1101b.m1809a(aVar);
            }
            if (aVar != null) {
                aVar.run();
            }
            this.f11160a.mo1743b();
            this.f11163d.dispose();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f11167h) {
                return;
            }
            long j10 = this.f11166g + 1;
            this.f11166g = j10;
            a<T> aVar = this.f11165f;
            if (aVar != null) {
                EnumC1101b.m1809a(aVar);
            }
            a<T> aVar2 = new a<>(t9, j10, this);
            this.f11165f = aVar2;
            EnumC1101b.m1811n(aVar2, this.f11163d.mo6838c(aVar2, this.f11161b, this.f11162c));
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11164e.dispose();
            this.f11163d.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11163d.mo318e();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            if (this.f11167h) {
                C7220a.m9702a(th2);
                return;
            }
            a<T> aVar = this.f11165f;
            if (aVar != null) {
                EnumC1101b.m1809a(aVar);
            }
            this.f11167h = true;
            this.f11160a.onError(th2);
            this.f11163d.dispose();
        }
    }

    public C3322c(AbstractC25923i abstractC25923i, long j10, TimeUnit timeUnit, C4505b c4505b) {
        super(abstractC25923i);
        this.f11153b = j10;
        this.f11154c = timeUnit;
        this.f11155d = c4505b;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f11150a.mo32274d(new b(new C6207c(interfaceC25925k), this.f11153b, this.f11154c, this.f11155d.mo6834b()));
    }
}
