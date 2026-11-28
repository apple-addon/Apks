package p230Kh;

import p039Bh.C0404b;
import p083Dh.InterfaceC0876h;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25925k;
import p167Hh.AbstractC1968a;

/* JADX INFO: renamed from: Kh.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3329j<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0876h<? super T> f11206b;

    /* JADX INFO: renamed from: Kh.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC1968a<T, T> {

        /* JADX INFO: renamed from: e */
        public final InterfaceC0876h<? super T> f11207e;

        public a(InterfaceC25925k<? super T> interfaceC25925k, InterfaceC0876h<? super T> interfaceC0876h) {
            super(interfaceC25925k);
            this.f11207e = interfaceC0876h;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            InterfaceC25925k<? super R> interfaceC25925k = this.f6364a;
            try {
                if (this.f11207e.test(t9)) {
                    interfaceC25925k.mo1744c((Object) t9);
                }
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                this.f6365b.dispose();
                onError(th2);
            }
        }

        @Override // p415Th.InterfaceC6487c
        /* JADX INFO: renamed from: g */
        public final int mo1814g(int i10) {
            return 0;
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() throws Throwable {
            T tPoll;
            do {
                tPoll = this.f6366c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f11207e.test(tPoll));
            return tPoll;
        }
    }

    public C3329j(AbstractC25923i abstractC25923i, InterfaceC0876h interfaceC0876h) {
        super(abstractC25923i);
        this.f11206b = interfaceC0876h;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f11150a.mo32274d(new a(interfaceC25925k, this.f11206b));
    }
}
