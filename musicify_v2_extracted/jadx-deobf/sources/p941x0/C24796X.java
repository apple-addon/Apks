package p941x0;

import bi.C10086y;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4298l;
import p537Zj.C8348c;
import p558b0.C9730w1;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.InterfaceC20950B;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: x0.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24796X<T> extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public C24841v<T> f84412L;

    /* JADX INFO: renamed from: M */
    public InterfaceC21237p<? super C4298l, ? super C4287a, ? extends Pair<? extends InterfaceC24794V<T>, ? extends T>> f84413M;

    /* JADX INFO: renamed from: Q */
    public EnumC4150D0 f84414Q;

    /* JADX INFO: renamed from: T */
    public boolean f84415T;

    public C24796X() {
        throw null;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        this.f84415T = false;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        if (!interfaceC20514d0.mo9773k0() || !this.f84415T) {
            Pair<? extends InterfaceC24794V<T>, ? extends T> pairInvoke = this.f84413M.invoke(new C4298l((((long) abstractC20556y0Mo27057z.f66671b) & 4294967295L) | (((long) abstractC20556y0Mo27057z.f66670a) << 32)), new C4287a(j10));
            C24841v<T> c24841v = this.f84412L;
            InterfaceC24794V<T> first = pairInvoke.getFirst();
            T second = pairInvoke.getSecond();
            if (!C19981l.m26521c(c24841v.m30891e(), first)) {
                c24841v.f84568m.setValue(first);
                C8348c c8348c = c24841v.f84560e.f84440b;
                boolean zM10876f = c8348c.m10876f();
                if (zM10876f) {
                    try {
                        C24835s c24835s = c24841v.f84569n;
                        float fMo30878c = c24841v.m30891e().mo30878c(second);
                        if (!Float.isNaN(fMo30878c)) {
                            c24835s.mo30884a(fMo30878c, 0.0f);
                            c24841v.m30895i(null);
                        }
                        c24841v.m30894h(second);
                        Unit unit = Unit.f64582a;
                        c8348c.mo10874b(null);
                    } catch (Throwable th2) {
                        c8348c.mo10874b(null);
                        throw th2;
                    }
                }
                if (!zM10876f) {
                    c24841v.m30895i(second);
                }
            }
        }
        this.f84415T = interfaceC20514d0.mo9773k0() || this.f84415T;
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C9730w1(interfaceC20514d0, this, abstractC20556y0Mo27057z, 2));
    }
}
