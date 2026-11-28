package p230Kh;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25925k;
import p105Eh.C1104e;
import p105Eh.EnumC1101b;
import p311Oh.C4505b;
import p374Rh.C5434f;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3344y<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final long f11315b;

    /* JADX INFO: renamed from: c */
    public final TimeUnit f11316c;

    /* JADX INFO: renamed from: d */
    public final C4505b f11317d;

    /* JADX INFO: renamed from: Kh.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicLong implements InterfaceC25925k<T>, InterfaceC0136b, b {
        private static final long serialVersionUID = 3764492702657003550L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11318a;

        /* JADX INFO: renamed from: b */
        public final long f11319b;

        /* JADX INFO: renamed from: c */
        public final TimeUnit f11320c;

        /* JADX INFO: renamed from: d */
        public final AbstractC25926l.b f11321d;

        /* JADX INFO: renamed from: e */
        public final C1104e f11322e = new C1104e();

        /* JADX INFO: renamed from: f */
        public final AtomicReference<InterfaceC0136b> f11323f = new AtomicReference<>();

        public a(InterfaceC25925k<? super T> interfaceC25925k, long j10, TimeUnit timeUnit, AbstractC25926l.b bVar) {
            this.f11318a = interfaceC25925k;
            this.f11319b = j10;
            this.f11320c = timeUnit;
            this.f11321d = bVar;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            EnumC1101b.m1812o(this.f11323f, interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                C1104e c1104e = this.f11322e;
                c1104e.getClass();
                EnumC1101b.m1809a(c1104e);
                this.f11318a.mo1743b();
                this.f11321d.dispose();
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    C1104e c1104e = this.f11322e;
                    c1104e.get().dispose();
                    this.f11318a.mo1744c(t9);
                    InterfaceC0136b interfaceC0136bMo6838c = this.f11321d.mo6838c(new c(j11, this), this.f11319b, this.f11320c);
                    c1104e.getClass();
                    EnumC1101b.m1811n(c1104e, interfaceC0136bMo6838c);
                }
            }
        }

        @Override // p230Kh.C3344y.b
        /* JADX INFO: renamed from: d */
        public final void mo5217d(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                EnumC1101b.m1809a(this.f11323f);
                C5434f.a aVar = C5434f.f18538a;
                this.f11318a.onError(new TimeoutException("The source did not signal an event for " + this.f11319b + " " + this.f11320c.toString().toLowerCase() + " and has been terminated."));
                this.f11321d.dispose();
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            EnumC1101b.m1809a(this.f11323f);
            this.f11321d.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return EnumC1101b.m1810g(this.f11323f.get());
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C7220a.m9702a(th2);
                return;
            }
            C1104e c1104e = this.f11322e;
            c1104e.getClass();
            EnumC1101b.m1809a(c1104e);
            this.f11318a.onError(th2);
            this.f11321d.dispose();
        }
    }

    /* JADX INFO: renamed from: Kh.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: d */
        void mo5217d(long j10);
    }

    /* JADX INFO: renamed from: Kh.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Object f11324a;

        /* JADX INFO: renamed from: b */
        public final long f11325b;

        public c(long j10, b bVar) {
            this.f11325b = j10;
            this.f11324a = bVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [Kh.y$b, java.lang.Object] */
        @Override // java.lang.Runnable
        public final void run() {
            this.f11324a.mo5217d(this.f11325b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3344y(AbstractC25923i abstractC25923i, long j10, C4505b c4505b) {
        super(abstractC25923i);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f11315b = j10;
        this.f11316c = timeUnit;
        this.f11317d = c4505b;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        a aVar = new a(interfaceC25925k, this.f11315b, this.f11316c, this.f11317d.mo6834b());
        interfaceC25925k.mo1742a(aVar);
        InterfaceC0136b interfaceC0136bMo6838c = aVar.f11321d.mo6838c(new c(0L, aVar), aVar.f11319b, aVar.f11320c);
        C1104e c1104e = aVar.f11322e;
        c1104e.getClass();
        EnumC1101b.m1811n(c1104e, interfaceC0136bMo6838c);
        this.f11150a.mo32274d(aVar);
    }
}
