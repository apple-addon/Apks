package O;

import I.InterfaceC1274y;
import Sb.C2223k0;
import Sb.C2255o4;
import Sb.C4;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p506z0.C7012z0;
import p506z0.G1;

/* JADX INFO: renamed from: O.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1768p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<? super T, Boolean> f14160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2223k0 f14161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2255o4 f14162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I.R0 f14163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC1274y<Float> f14164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K.Q0 f14165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f14166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f14167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.M f14168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C7012z0 f14169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C7012z0 f14170k;
    public final p506z0.C0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p506z0.C0 f14171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C1766o f14172n;

    public C1768p() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC2824d
    public C1768p(C4 c10, C1787z c1787z, E7.b bVar) {
        this.f14160a = new E7.b(1);
        K.Q0 q2 = new K.Q0();
        this.f14165f = q2;
        p506z0.C0 c0H = C4.f.h(c10);
        this.f14166g = c0H;
        p506z0.C0 c0H2 = C4.f.h(c10);
        this.f14167h = c0H2;
        this.f14168i = C4.f.f(new C1760l(this, 0));
        this.f14169j = new C7012z0(Float.NaN);
        C4.f.g(new Ck.d0(this, 1), G1.f85886a);
        this.f14170k = new C7012z0(0.0f);
        p506z0.C0 c0H3 = C4.f.h(null);
        this.l = c0H3;
        p506z0.C0 c0H4 = C4.f.h(new C1787z(p042bi.x.f36258a, new float[0]));
        this.f14171m = c0H4;
        C1766o c1766o = new C1766o(this);
        this.f14172n = c1766o;
        this.f14160a = bVar;
        c0H4.setValue(c1787z);
        Zj.c cVar = q2.f9521b;
        if (cVar.f()) {
            try {
                float fC = c().c(c10);
                if (!Float.isNaN(fC)) {
                    c1766o.a(fC, 0.0f);
                    c0H3.setValue(null);
                }
                c0H.setValue(c10);
                c0H2.setValue(c10);
            } finally {
                cVar.b(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(Object obj, K.O0 o10, p308oi.r rVar, p150gi.c cVar) {
        C1762m c1762m;
        if (cVar instanceof C1762m) {
            c1762m = (C1762m) cVar;
            int i10 = c1762m.f14087c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1762m.f14087c = i10 - Integer.MIN_VALUE;
            } else {
                c1762m = new C1762m(this, cVar);
            }
        } else {
            c1762m = new C1762m(this, cVar);
        }
        Object obj2 = c1762m.f14085a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1762m.f14087c;
        p506z0.C0 c10 = this.l;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj2);
                if (c().d(obj)) {
                    K.Q0 q2 = this.f14165f;
                    C1764n c1764n = new C1764n(this, obj, rVar, null);
                    c1762m.f14087c = 1;
                    q2.getClass();
                    if (Nj.H.e(new K.R0(o10, q2, c1764n, null), c1762m) == aVar) {
                        return aVar;
                    }
                } else if (this.f14160a.invoke(obj).booleanValue()) {
                    this.f14167h.setValue(obj);
                    this.f14166g.setValue(obj);
                }
                return Unit.f62964a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj2);
            c10.setValue(null);
            return Unit.f62964a;
        } catch (Throwable th2) {
            c10.setValue(null);
            throw th2;
        }
    }

    public final void b(float f10) {
        C7012z0 c7012z0 = this.f14169j;
        float fG = p425ui.j.g((Float.isNaN(c7012z0.a()) ? 0.0f : c7012z0.a()) + f10, c().e(), c().f());
        e();
        this.f14172n.a(fG, 0.0f);
    }

    public final Y<T> c() {
        return (Y) this.f14171m.getValue();
    }

    public final boolean d() {
        return (this.f14161b == null || this.f14162c == null || this.f14163d == null || this.f14164e == null) ? false : true;
    }

    public final float e() {
        C7012z0 c7012z0 = this.f14169j;
        if (Float.isNaN(c7012z0.a())) {
            R.d.c("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return c7012z0.a();
    }
}
