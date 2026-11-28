package p230Kh;

import java.util.NoSuchElementException;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3326g<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final boolean f11194b;

    /* JADX INFO: renamed from: Kh.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25925k<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11195a;

        /* JADX INFO: renamed from: b */
        public final boolean f11196b;

        /* JADX INFO: renamed from: c */
        public InterfaceC0136b f11197c;

        /* JADX INFO: renamed from: d */
        public long f11198d;

        /* JADX INFO: renamed from: e */
        public boolean f11199e;

        public a(InterfaceC25925k interfaceC25925k, boolean z10) {
            this.f11195a = interfaceC25925k;
            this.f11196b = z10;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11197c, interfaceC0136b)) {
                this.f11197c = interfaceC0136b;
                this.f11195a.mo1742a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11199e) {
                return;
            }
            this.f11199e = true;
            InterfaceC25925k<? super T> interfaceC25925k = this.f11195a;
            if (this.f11196b) {
                interfaceC25925k.onError(new NoSuchElementException());
            } else {
                interfaceC25925k.mo1743b();
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f11199e) {
                return;
            }
            long j10 = this.f11198d;
            if (j10 != 0) {
                this.f11198d = j10 + 1;
                return;
            }
            this.f11199e = true;
            this.f11197c.dispose();
            InterfaceC25925k<? super T> interfaceC25925k = this.f11195a;
            interfaceC25925k.mo1744c(t9);
            interfaceC25925k.mo1743b();
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11197c.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11197c.mo318e();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            if (this.f11199e) {
                C7220a.m9702a(th2);
            } else {
                this.f11199e = true;
                this.f11195a.onError(th2);
            }
        }
    }

    public C3326g(C3329j c3329j) {
        super(c3329j);
        this.f11194b = true;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f11150a.mo32274d(new a(interfaceC25925k, this.f11194b));
    }
}
