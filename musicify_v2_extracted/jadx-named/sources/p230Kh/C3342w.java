package p230Kh;

import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p105Eh.EnumC1102c;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3342w<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final long f11301b;

    /* JADX INFO: renamed from: Kh.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25925k<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11302a;

        /* JADX INFO: renamed from: b */
        public boolean f11303b;

        /* JADX INFO: renamed from: c */
        public InterfaceC0136b f11304c;

        /* JADX INFO: renamed from: d */
        public long f11305d;

        public a(InterfaceC25925k<? super T> interfaceC25925k, long j10) {
            this.f11302a = interfaceC25925k;
            this.f11305d = j10;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11304c, interfaceC0136b)) {
                this.f11304c = interfaceC0136b;
                long j10 = this.f11305d;
                InterfaceC25925k<? super T> interfaceC25925k = this.f11302a;
                if (j10 != 0) {
                    interfaceC25925k.mo1742a(this);
                    return;
                }
                this.f11303b = true;
                interfaceC0136b.dispose();
                interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
                interfaceC25925k.mo1743b();
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11303b) {
                return;
            }
            this.f11303b = true;
            this.f11304c.dispose();
            this.f11302a.mo1743b();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f11303b) {
                return;
            }
            long j10 = this.f11305d;
            long j11 = j10 - 1;
            this.f11305d = j11;
            if (j10 > 0) {
                boolean z10 = j11 == 0;
                this.f11302a.mo1744c(t9);
                if (z10) {
                    mo1743b();
                }
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11304c.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11304c.mo318e();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            if (this.f11303b) {
                C7220a.m9702a(th2);
                return;
            }
            this.f11303b = true;
            this.f11304c.dispose();
            this.f11302a.onError(th2);
        }
    }

    public C3342w(AbstractC25923i abstractC25923i) {
        super(abstractC25923i);
        this.f11301b = 1L;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f11150a.mo32274d(new a(interfaceC25925k, this.f11301b));
    }
}
