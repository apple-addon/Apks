package p230Kh;

import java.util.Objects;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25925k;
import p167Hh.AbstractC1968a;

/* JADX INFO: renamed from: Kh.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3334o<T, U> extends AbstractC3320a<T, U> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super T, ? extends U> f11239b;

    /* JADX INFO: renamed from: Kh.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends AbstractC1968a<T, U> {

        /* JADX INFO: renamed from: e */
        public final InterfaceC0875g<? super T, ? extends U> f11240e;

        public a(InterfaceC25925k<? super U> interfaceC25925k, InterfaceC0875g<? super T, ? extends U> interfaceC0875g) {
            super(interfaceC25925k);
            this.f11240e = interfaceC0875g;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f6367d) {
                return;
            }
            InterfaceC25925k<? super R> interfaceC25925k = this.f6364a;
            try {
                U uMo32311apply = this.f11240e.mo32311apply(t9);
                Objects.requireNonNull(uMo32311apply, "The mapper function returned a null value.");
                interfaceC25925k.mo1744c((Object) uMo32311apply);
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
        public final U poll() throws Throwable {
            T tPoll = this.f6366c.poll();
            if (tPoll == null) {
                return null;
            }
            U uMo32311apply = this.f11240e.mo32311apply(tPoll);
            Objects.requireNonNull(uMo32311apply, "The mapper function returned a null value.");
            return uMo32311apply;
        }
    }

    public C3334o(AbstractC25923i abstractC25923i, InterfaceC0875g interfaceC0875g) {
        super(abstractC25923i);
        this.f11239b = interfaceC0875g;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super U> interfaceC25925k) {
        this.f11150a.mo32274d(new a(interfaceC25925k, this.f11239b));
    }
}
