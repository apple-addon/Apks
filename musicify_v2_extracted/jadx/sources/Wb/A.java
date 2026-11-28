package Wb;

import Ck.F;
import Ck.G;
import I.C1231c;
import I.C1235e;
import I.C1255o;
import Nj.H;
import Nj.J0;
import Sa.C2141o;
import Sa.C2142p;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.A0;
import p506z0.C0;
import p506z0.C7012z0;
import p506z0.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f24843n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2668b f24844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0 f24845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0 f24846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C7012z0 f24847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C7012z0 f24848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M f24849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M f24850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M f24851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M f24852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final M f24853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0 f24854k;
    public final C1231c<Float, C1255o> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public J0 f24855m;

    public A(int i10, int i11, C2668b config) {
        kotlin.jvm.internal.l.g(config, "config");
        this.f24844a = config;
        this.f24845b = new A0(i10);
        this.f24846c = new A0(i11);
        this.f24847d = new C7012z0(0.0f);
        this.f24848e = new C7012z0(0.0f);
        int i12 = 2;
        this.f24849f = C4.f.f(new F(this, i12));
        this.f24850g = C4.f.f(new G(this, i12));
        this.f24851h = C4.f.f(new E5.a(this, 3));
        this.f24852i = C4.f.f(new C2141o(this, 2));
        this.f24853j = C4.f.f(new C2142p(this, 1));
        this.f24854k = C4.f.h(null);
        this.l = C1235e.a(0.0f);
    }

    public final int a(C c10) {
        return c10 == C.Start ? this.f24845b.p() : this.f24846c.p();
    }

    public final void b(float f10) {
        float fE;
        J0 j10 = this.f24855m;
        if (j10 != null) {
            j10.a(null);
        }
        this.f24855m = null;
        this.f24854k.setValue(null);
        C7012z0 c7012z0 = this.f24847d;
        if (c7012z0.a() <= 0.0f) {
            return;
        }
        C side = C.End;
        kotlin.jvm.internal.l.g(side, "side");
        float f11 = a(side) > 0 ? -c7012z0.a() : 0.0f;
        C side2 = C.Start;
        kotlin.jvm.internal.l.g(side2, "side");
        float fA = a(side2) > 0 ? c7012z0.a() : 0.0f;
        C.a aVar = C.Companion;
        C7012z0 c7012z1 = this.f24848e;
        float fA2 = c7012z1.a();
        aVar.getClass();
        C cA = C.a.a(fA2);
        if (cA != null) {
            fE = e() * a(cA);
        } else {
            fE = 0.0f;
        }
        boolean z10 = true;
        boolean z11 = d() >= e() && d() < fE;
        if ((f10 <= 0.0f || c7012z1.a() < 0.0f) && (f10 >= 0.0f || c7012z1.a() > 0.0f)) {
            z10 = false;
        }
        if (z11 && z10) {
            f10 *= this.f24844a.f24870i;
        }
        c7012z1.o(p425ui.j.g(c7012z1.a() + f10, f11, fA));
    }

    public final float c(C c10) {
        float fE = e() * a(c10);
        float fE2 = e() * a(c10);
        float fA = ((this.f24847d.a() - fE2) * this.f24844a.f24864c) + fE2;
        if (fA <= fE) {
            return d() > fE ? 1.0f : 0.0f;
        }
        return p425ui.j.g((d() - fE) / (fA - fE), 0.0f, 1.0f);
    }

    public final float d() {
        return ((Number) this.f24849f.getValue()).floatValue();
    }

    public final float e() {
        float fA = this.f24847d.a() * this.f24844a.f24863b;
        if (fA < 0.0f) {
            return 0.0f;
        }
        return fA;
    }

    public final int f(C c10, int i10) {
        return c10 == C.Start ? i10 : (a(c10) - 1) - i10;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object g(float f10, p150gi.c cVar) {
        z zVar;
        float f11;
        float fE;
        int iSignum;
        float fH;
        boolean z10;
        A a10 = this;
        if (cVar instanceof z) {
            zVar = (z) cVar;
            int i10 = zVar.f24987e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zVar.f24987e = i10 - Integer.MIN_VALUE;
            } else {
                zVar = new z(a10, cVar);
            }
        } else {
            zVar = new z(a10, cVar);
        }
        Object obj = zVar.f24985c;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = zVar.f24987e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            C7012z0 c7012z0 = a10.f24848e;
            float fA = c7012z0.a();
            C.Companion.getClass();
            C cA = C.a.a(fA);
            C2668b c2668b = a10.f24844a;
            C7012z0 c7012z1 = a10.f24847d;
            f11 = 0.0f;
            if (cA != null) {
                float fSignum = Math.signum(fA);
                float fAbs = Math.abs(fA);
                float fAbs2 = Math.abs(f10);
                if (c2668b.f24862a != x.RevealOnly) {
                    float fE2 = a10.e() * a10.a(cA);
                    boolean z11 = fAbs >= ((c7012z1.a() - fE2) * c2668b.f24864c) + fE2;
                    float f12 = c2668b.f24865d;
                    if (f12 > 0.0f) {
                        if (fAbs <= a10.e() * a10.a(cA) * c2668b.f24866e || fAbs2 <= c7012z1.a() * f12 || Math.signum(f10) != fSignum) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    } else {
                        z10 = false;
                    }
                    if (z11 || z10) {
                        fH = c7012z1.a();
                    } else {
                        if (c2668b.f24862a != x.FullSwipeOnly) {
                            fE = a10.e();
                            if (fE > 0.0f) {
                                int iA = a10.a(cA);
                                if (fAbs2 > c2668b.f24869h * fE) {
                                    iSignum = (int) (Math.signum(f10) * fSignum);
                                } else {
                                    iSignum = 0;
                                }
                                fH = p425ui.j.h(((int) ((1.0f - c2668b.f24867f) + (fAbs / fE))) + iSignum, 0, iA) * fE;
                            }
                        }
                    }
                    f11 = fH * fSignum;
                } else {
                    if (c2668b.f24862a != x.FullSwipeOnly) {
                        fE = a10.e();
                        if (fE > 0.0f) {
                            int iA2 = a10.a(cA);
                            if (fAbs2 > c2668b.f24869h * fE) {
                                iSignum = (int) (Math.signum(f10) * fSignum);
                            } else {
                                iSignum = 0;
                            }
                            fH = p425ui.j.h(((int) ((1.0f - c2668b.f24867f) + (fAbs / fE))) + iSignum, 0, iA2) * fE;
                            f11 = fH * fSignum;
                        }
                    }
                }
            }
            c7012z0.a();
            a10.e();
            c7012z1.a();
            zVar.f24983a = a10;
            zVar.f24984b = f11;
            zVar.f24987e = 1;
            Object objE = H.e(new y(a10, f11, c2668b.f24871j, null), zVar);
            if (objE != obj2) {
                objE = Unit.f62964a;
            }
            if (objE == obj2) {
                return obj2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            float f13 = zVar.f24984b;
            A a11 = zVar.f24983a;
            p020ai.r.b(obj);
            f11 = f13;
            a10 = a11;
        }
        if (a10.f24844a.f24862a != x.RevealOnly && Math.abs(f11) >= a10.f24847d.a()) {
            C.Companion.getClass();
            a10.f24854k.setValue(C.a.a(f11));
        }
        return Unit.f62964a;
    }

    public final Object h(Continuation<? super Unit> continuation) {
        Object objE = H.e(new y(this, 0.0f, this.f24844a.f24872k, null), continuation);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (objE != aVar) {
            objE = Unit.f62964a;
        }
        return objE == aVar ? objE : Unit.f62964a;
    }
}
