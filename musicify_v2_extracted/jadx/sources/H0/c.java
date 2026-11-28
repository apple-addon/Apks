package H0;

import F.H;
import H0.c.a;
import kotlin.Unit;
import kotlin.jvm.internal.D;
import p506z0.InterfaceC6968f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c<A extends a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f5916b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5915a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H0.a f5917c = new H0.a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public H<A> f5918d = new H<>((Object) null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public H<A> f5919e = new H<>((Object) null);

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public abstract void a();

        public abstract void b(Throwable th2);
    }

    public final InterfaceC6968f a(A a10, p308oi.a<Unit> aVar) {
        int i10;
        int i11;
        int i12;
        D d10 = new D();
        d10.f62967a = -1;
        synchronized (this.f5915a) {
            Throwable th2 = this.f5916b;
            if (th2 != null) {
                a10.b(th2);
                return InterfaceC6968f.a.f86024a;
            }
            H0.a aVar2 = this.f5917c;
            do {
                i10 = aVar2.get();
                i11 = i10 + 1;
            } while (!aVar2.compareAndSet(i10, i11));
            boolean z10 = (134217727 & i11) == 1;
            d10.f62967a = (i11 >>> 27) & 15;
            this.f5918d.g(a10);
            if (z10 && aVar != null) {
                try {
                    aVar.invoke();
                } catch (Throwable th3) {
                    synchronized (this.f5915a) {
                        try {
                            if (this.f5916b == null) {
                                this.f5916b = th3;
                                H<A> h3 = this.f5918d;
                                Object[] objArr = h3.f3526a;
                                int i13 = h3.f3527b;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    ((a) objArr[i14]).b(th3);
                                }
                                this.f5918d.j();
                                H0.a aVar3 = this.f5917c;
                                do {
                                    i12 = aVar3.get();
                                } while (!aVar3.compareAndSet(i12, ((((i12 >>> 27) & 15) + 1) & 15) << 27));
                                Unit unit = Unit.f62964a;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
            return new p253m2.f(new b(a10, this, d10));
        }
    }

    public final void b(p308oi.l<? super A, Unit> lVar) {
        int i10;
        synchronized (this.f5915a) {
            try {
                H<A> h3 = this.f5918d;
                this.f5918d = this.f5919e;
                this.f5919e = h3;
                H0.a aVar = this.f5917c;
                do {
                    i10 = aVar.get();
                } while (!aVar.compareAndSet(i10, ((((i10 >>> 27) & 15) + 1) & 15) << 27));
                int i11 = h3.f3527b;
                for (int i12 = 0; i12 < i11; i12++) {
                    lVar.invoke(h3.b(i12));
                }
                h3.j();
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
