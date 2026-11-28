package p230Kh;

import java.util.NoSuchElementException;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25925k;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3339t<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25923i f11272a;

    /* JADX INFO: renamed from: b */
    public final Boolean f11273b;

    /* JADX INFO: renamed from: Kh.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25925k<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f11274a;

        /* JADX INFO: renamed from: b */
        public final Boolean f11275b;

        /* JADX INFO: renamed from: c */
        public InterfaceC0136b f11276c;

        /* JADX INFO: renamed from: d */
        public T f11277d;

        /* JADX INFO: renamed from: e */
        public boolean f11278e;

        public a(InterfaceC25929o interfaceC25929o, Boolean bool) {
            this.f11274a = interfaceC25929o;
            this.f11275b = bool;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11276c, interfaceC0136b)) {
                this.f11276c = interfaceC0136b;
                this.f11274a.mo1545a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11278e) {
                return;
            }
            this.f11278e = true;
            Boolean bool = this.f11277d;
            this.f11277d = null;
            if (bool == null) {
                bool = this.f11275b;
            }
            InterfaceC25929o<? super T> interfaceC25929o = this.f11274a;
            if (bool != null) {
                interfaceC25929o.onSuccess(bool);
            } else {
                interfaceC25929o.onError(new NoSuchElementException());
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f11278e) {
                return;
            }
            if (this.f11277d == null) {
                this.f11277d = t9;
                return;
            }
            this.f11278e = true;
            this.f11276c.dispose();
            this.f11274a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11276c.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11276c.mo318e();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            if (this.f11278e) {
                C7220a.m9702a(th2);
            } else {
                this.f11278e = true;
                this.f11274a.onError(th2);
            }
        }
    }

    public C3339t(AbstractC25923i abstractC25923i, Boolean bool) {
        this.f11272a = abstractC25923i;
        this.f11273b = bool;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        this.f11272a.mo32274d(new a(interfaceC25929o, this.f11273b));
    }
}
