package p466x0;

import O.D0;
import O0.i;
import O1.a;
import O1.l;
import Zj.c;
import kotlin.Pair;
import kotlin.Unit;
import p024b0.C3053w1;
import p042bi.y;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p291o1.B;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X<T> extends i.c implements B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C6752v<T> f82567L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p<? super l, ? super a, ? extends Pair<? extends V<T>, ? extends T>> f82568M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public D0 f82569Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f82570T;

    public X() {
        throw null;
    }

    @Override // O0.i.c
    public final void k2() {
        this.f82570T = false;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        y0 y0VarZ = z10.z(j10);
        if (!interfaceC5440d0.k0() || !this.f82570T) {
            Pair<? extends V<T>, ? extends T> pairInvoke = this.f82568M.invoke(new l((((long) y0VarZ.f65020b) & 4294967295L) | (((long) y0VarZ.f65019a) << 32)), new a(j10));
            C6752v<T> c6752v = this.f82567L;
            V<T> first = pairInvoke.getFirst();
            T second = pairInvoke.getSecond();
            if (!kotlin.jvm.internal.l.c(c6752v.e(), first)) {
                c6752v.f82720m.setValue(first);
                c cVar = c6752v.f82713e.f82594b;
                boolean zF = cVar.f();
                if (zF) {
                    try {
                        C6749s c6749s = c6752v.f82721n;
                        float fC = c6752v.e().c(second);
                        if (!Float.isNaN(fC)) {
                            c6749s.a(fC, 0.0f);
                            c6752v.i(null);
                        }
                        c6752v.h(second);
                        Unit unit = Unit.f62964a;
                        cVar.b(null);
                    } catch (Throwable th2) {
                        cVar.b(null);
                        throw th2;
                    }
                }
                if (!zF) {
                    c6752v.i(second);
                }
            }
        }
        this.f82570T = interfaceC5440d0.k0() || this.f82570T;
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, y.f36259a, new C3053w1(interfaceC5440d0, this, y0VarZ, 2));
    }
}
