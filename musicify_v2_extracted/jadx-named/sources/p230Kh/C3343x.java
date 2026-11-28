package p230Kh;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p311Oh.C4505b;
import p394Sh.C6207c;

/* JADX INFO: renamed from: Kh.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3343x<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final long f11306b;

    /* JADX INFO: renamed from: c */
    public final TimeUnit f11307c;

    /* JADX INFO: renamed from: d */
    public final C4505b f11308d;

    /* JADX INFO: renamed from: Kh.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25925k<T>, InterfaceC0136b, Runnable {
        private static final long serialVersionUID = 786994795061867455L;

        /* JADX INFO: renamed from: a */
        public final C6207c f11309a;

        /* JADX INFO: renamed from: b */
        public final long f11310b;

        /* JADX INFO: renamed from: c */
        public final TimeUnit f11311c;

        /* JADX INFO: renamed from: d */
        public final AbstractC25926l.b f11312d;

        /* JADX INFO: renamed from: e */
        public InterfaceC0136b f11313e;

        /* JADX INFO: renamed from: f */
        public volatile boolean f11314f;

        public a(C6207c c6207c, long j10, TimeUnit timeUnit, AbstractC25926l.b bVar) {
            this.f11309a = c6207c;
            this.f11310b = j10;
            this.f11311c = timeUnit;
            this.f11312d = bVar;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11313e, interfaceC0136b)) {
                this.f11313e = interfaceC0136b;
                this.f11309a.mo1742a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            this.f11309a.mo1743b();
            this.f11312d.dispose();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f11314f) {
                return;
            }
            this.f11314f = true;
            this.f11309a.mo1744c(t9);
            InterfaceC0136b interfaceC0136b = get();
            if (interfaceC0136b != null) {
                interfaceC0136b.dispose();
            }
            EnumC1101b.m1811n(this, this.f11312d.mo6838c(this, this.f11310b, this.f11311c));
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11313e.dispose();
            this.f11312d.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11312d.mo318e();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            this.f11309a.onError(th2);
            this.f11312d.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f11314f = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3343x(AbstractC25923i abstractC25923i, C4505b c4505b) {
        super(abstractC25923i);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f11306b = 5L;
        this.f11307c = timeUnit;
        this.f11308d = c4505b;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f11150a.mo32274d(new a(new C6207c(interfaceC25925k), this.f11306b, this.f11307c, this.f11308d.mo6834b()));
    }
}
