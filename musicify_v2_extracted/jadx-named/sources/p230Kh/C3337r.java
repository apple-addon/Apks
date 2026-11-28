package p230Kh;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p311Oh.C4505b;
import p394Sh.C6207c;

/* JADX INFO: renamed from: Kh.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3337r<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final long f11259b;

    /* JADX INFO: renamed from: c */
    public final TimeUnit f11260c;

    /* JADX INFO: renamed from: d */
    public final C4505b f11261d;

    /* JADX INFO: renamed from: Kh.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends b<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        @Override // p230Kh.C3337r.b
        /* JADX INFO: renamed from: d */
        public final void mo5214d() {
            this.f11262a.mo1743b();
        }

        @Override // java.lang.Runnable
        public final void run() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f11262a.mo1744c(andSet);
            }
        }
    }

    /* JADX INFO: renamed from: Kh.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> extends AtomicReference<T> implements InterfaceC25925k<T>, InterfaceC0136b, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;

        /* JADX INFO: renamed from: a */
        public final C6207c f11262a;

        /* JADX INFO: renamed from: b */
        public final long f11263b;

        /* JADX INFO: renamed from: c */
        public final TimeUnit f11264c;

        /* JADX INFO: renamed from: d */
        public final C4505b f11265d;

        /* JADX INFO: renamed from: e */
        public final AtomicReference<InterfaceC0136b> f11266e = new AtomicReference<>();

        /* JADX INFO: renamed from: f */
        public InterfaceC0136b f11267f;

        public b(C6207c c6207c, long j10, TimeUnit timeUnit, C4505b c4505b) {
            this.f11262a = c6207c;
            this.f11263b = j10;
            this.f11264c = timeUnit;
            this.f11265d = c4505b;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11267f, interfaceC0136b)) {
                this.f11267f = interfaceC0136b;
                this.f11262a.mo1742a(this);
                TimeUnit timeUnit = this.f11264c;
                C4505b c4505b = this.f11265d;
                long j10 = this.f11263b;
                EnumC1101b.m1811n(this.f11266e, c4505b.m6836e(this, j10, j10, timeUnit));
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            EnumC1101b.m1809a(this.f11266e);
            mo5214d();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            getAndSet(t9);
        }

        /* JADX INFO: renamed from: d */
        public abstract void mo5214d();

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            EnumC1101b.m1809a(this.f11266e);
            this.f11267f.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11267f.mo318e();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            EnumC1101b.m1809a(this.f11266e);
            this.f11262a.onError(th2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3337r(AbstractC25923i abstractC25923i, C4505b c4505b) {
        super(abstractC25923i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f11259b = 250L;
        this.f11260c = timeUnit;
        this.f11261d = c4505b;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f11150a.mo32274d(new a(new C6207c(interfaceC25925k), this.f11259b, this.f11260c, this.f11261d));
    }
}
