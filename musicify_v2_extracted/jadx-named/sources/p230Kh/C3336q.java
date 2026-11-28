package p230Kh;

import p017Ah.InterfaceC0136b;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25924j;
import p1000zh.InterfaceC25925k;
import p105Eh.C1104e;
import p105Eh.EnumC1101b;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3336q<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super Throwable, ? extends InterfaceC25924j<? extends T>> f11253b;

    /* JADX INFO: renamed from: Kh.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25925k<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11254a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super Throwable, ? extends InterfaceC25924j<? extends T>> f11255b;

        /* JADX INFO: renamed from: c */
        public final C1104e f11256c = new C1104e();

        /* JADX INFO: renamed from: d */
        public boolean f11257d;

        /* JADX INFO: renamed from: e */
        public boolean f11258e;

        public a(InterfaceC25925k<? super T> interfaceC25925k, InterfaceC0875g<? super Throwable, ? extends InterfaceC25924j<? extends T>> interfaceC0875g) {
            this.f11254a = interfaceC25925k;
            this.f11255b = interfaceC0875g;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            C1104e c1104e = this.f11256c;
            c1104e.getClass();
            EnumC1101b.m1811n(c1104e, interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11258e) {
                return;
            }
            this.f11258e = true;
            this.f11257d = true;
            this.f11254a.mo1743b();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f11258e) {
                return;
            }
            this.f11254a.mo1744c(t9);
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            boolean z10 = this.f11257d;
            InterfaceC25925k<? super T> interfaceC25925k = this.f11254a;
            if (z10) {
                if (this.f11258e) {
                    C7220a.m9702a(th2);
                    return;
                } else {
                    interfaceC25925k.onError(th2);
                    return;
                }
            }
            this.f11257d = true;
            try {
                InterfaceC25924j<? extends T> interfaceC25924jMo32311apply = this.f11255b.mo32311apply(th2);
                if (interfaceC25924jMo32311apply != null) {
                    interfaceC25924jMo32311apply.mo32274d(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th2);
                interfaceC25925k.onError(nullPointerException);
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                interfaceC25925k.onError(new C0403a(th2, th3));
            }
        }
    }

    public C3336q(AbstractC25923i abstractC25923i, InterfaceC0875g interfaceC0875g) {
        super(abstractC25923i);
        this.f11253b = interfaceC0875g;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        a aVar = new a(interfaceC25925k, this.f11253b);
        interfaceC25925k.mo1742a(aVar.f11256c);
        this.f11150a.mo32274d(aVar);
    }
}
