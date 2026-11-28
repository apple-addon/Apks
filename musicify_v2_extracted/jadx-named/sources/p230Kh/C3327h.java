package p230Kh;

import java.util.NoSuchElementException;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25925k;
import p1000zh.InterfaceC25929o;
import p105Eh.EnumC1101b;
import p147Gh.InterfaceC1703c;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3327h<T> extends AbstractC25927m<T> implements InterfaceC1703c<T> {

    /* JADX INFO: renamed from: a */
    public final C3329j f11200a;

    /* JADX INFO: renamed from: Kh.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25925k<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super T> f11201a;

        /* JADX INFO: renamed from: b */
        public InterfaceC0136b f11202b;

        /* JADX INFO: renamed from: c */
        public long f11203c;

        /* JADX INFO: renamed from: d */
        public boolean f11204d;

        public a(InterfaceC25929o interfaceC25929o) {
            this.f11201a = interfaceC25929o;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11202b, interfaceC0136b)) {
                this.f11202b = interfaceC0136b;
                this.f11201a.mo1545a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11204d) {
                return;
            }
            this.f11204d = true;
            this.f11201a.onError(new NoSuchElementException());
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f11204d) {
                return;
            }
            long j10 = this.f11203c;
            if (j10 != 0) {
                this.f11203c = j10 + 1;
                return;
            }
            this.f11204d = true;
            this.f11202b.dispose();
            this.f11201a.onSuccess(t9);
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11202b.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11202b.mo318e();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            if (this.f11204d) {
                C7220a.m9702a(th2);
            } else {
                this.f11204d = true;
                this.f11201a.onError(th2);
            }
        }
    }

    public C3327h(C3329j c3329j) {
        this.f11200a = c3329j;
    }

    @Override // p147Gh.InterfaceC1703c
    /* JADX INFO: renamed from: a */
    public final C3326g mo2848a() {
        return new C3326g(this.f11200a);
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        this.f11200a.mo32274d(new a(interfaceC25929o));
    }
}
