package p331q0;

import C4.f;
import Ck.h0;
import F7.v;
import I.R0;
import K.O0;
import K.k1;
import Nj.H;
import O4.C;
import Sb.N2;
import kotlin.Unit;
import p020ai.r;
import p042bi.y;
import p129fi.a;
import p150gi.c;
import p308oi.l;
import p506z0.C0;
import p506z0.C7012z0;
import p506z0.G1;
import p506z0.M;

/* JADX INFO: renamed from: q0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5765j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N2 f69201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f69202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<T, Boolean> f69203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C5756e0 f69204d = new C5756e0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f69205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M f69206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C7012z0 f69207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C7012z0 f69208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0 f69209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0 f69210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C5759g f69211k;

    public C5765j(N n10, N2 n11, h0 h0Var, R0 r10, l lVar) {
        this.f69201a = n11;
        this.f69202b = h0Var;
        this.f69203c = lVar;
        new C5763i(this);
        this.f69205e = f.h(n10);
        int i10 = 6;
        f.f(new C(this, i10));
        this.f69206f = f.f(new v(this, i10));
        this.f69207g = new C7012z0(Float.NaN);
        f.g(new k1(this, 8), G1.f85886a);
        this.f69208h = new C7012z0(0.0f);
        this.f69209i = f.h(null);
        this.f69210j = f.h(new C5760g0(y.f36259a));
        this.f69211k = new C5759g(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(O0 o10, C5761h c5761h, c cVar) {
        C5755e c5755e;
        if (cVar instanceof C5755e) {
            c5755e = (C5755e) cVar;
            int i10 = c5755e.f69139c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5755e.f69139c = i10 - Integer.MIN_VALUE;
            } else {
                c5755e = new C5755e(this, cVar);
            }
        } else {
            c5755e = new C5755e(this, cVar);
        }
        Object obj = c5755e.f69137a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c5755e.f69139c;
        l<T, Boolean> lVar = this.f69203c;
        C7012z0 c7012z0 = this.f69207g;
        try {
            if (i11 == 0) {
                r.b(obj);
                C5756e0 c5756e0 = this.f69204d;
                C5757f c5757f = new C5757f(null, c5761h, this);
                c5755e.f69139c = 1;
                c5756e0.getClass();
                if (H.e(new C5758f0(o10, c5756e0, c5757f, null), c5755e) == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            T tB = b().b(c7012z0.a());
            if (tB != null && Math.abs(c7012z0.a() - b().c(tB)) <= 0.5f && lVar.invoke(tB).booleanValue()) {
                c(tB);
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            T tB2 = b().b(c7012z0.a());
            if (tB2 != null && Math.abs(c7012z0.a() - b().c(tB2)) <= 0.5f && lVar.invoke(tB2).booleanValue()) {
                c(tB2);
            }
            throw th2;
        }
    }

    public final J<T> b() {
        return (J) this.f69210j.getValue();
    }

    public final void c(T t9) {
        this.f69205e.setValue(t9);
    }
}
