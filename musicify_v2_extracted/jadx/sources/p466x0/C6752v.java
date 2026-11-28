package p466x0;

import C4.f;
import Ck.C;
import Ck.D;
import I.A0;
import K.C1524b;
import K.O0;
import Nj.H;
import kotlin.Unit;
import p020ai.r;
import p035bb.a;
import p042bi.y;
import p150gi.c;
import p308oi.l;
import p425ui.j;
import p446w0.EnumC6468o4;
import p506z0.C0;
import p506z0.C7012z0;
import p506z0.G1;
import p506z0.M;

/* JADX INFO: renamed from: x0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6752v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f82709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<Float> f82710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0 f82711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<T, Boolean> f82712d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f82715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M f82716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M f82717i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C7012z0 f82719k;
    public final C0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0 f82720m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C6749s f82721n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C6729d0 f82713e = new C6729d0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C6751u f82714f = new C6751u(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C7012z0 f82718j = new C7012z0(Float.NaN);

    public C6752v(EnumC6468o4 enumC6468o4, a aVar, p308oi.a aVar2, A0 a10, l lVar) {
        this.f82709a = aVar;
        this.f82710b = aVar2;
        this.f82711c = a10;
        this.f82712d = lVar;
        this.f82715g = f.h(enumC6468o4);
        int i10 = 8;
        this.f82716h = f.f(new C(this, i10));
        this.f82717i = f.f(new D(this, i10));
        f.g(new C1524b(this, 6), G1.f85886a);
        this.f82719k = new C7012z0(0.0f);
        this.l = f.h(null);
        this.f82720m = f.h(new C6733f0(y.f36259a));
        this.f82721n = new C6749s(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(O0 o10, C6750t c6750t, c cVar) {
        C6746o c6746o;
        if (cVar instanceof C6746o) {
            c6746o = (C6746o) cVar;
            int i10 = c6746o.f82655c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6746o.f82655c = i10 - Integer.MIN_VALUE;
            } else {
                c6746o = new C6746o(this, cVar);
            }
        } else {
            c6746o = new C6746o(this, cVar);
        }
        Object obj = c6746o.f82653a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c6746o.f82655c;
        l<T, Boolean> lVar = this.f82712d;
        C7012z0 c7012z0 = this.f82718j;
        try {
            if (i11 == 0) {
                r.b(obj);
                C6729d0 c6729d0 = this.f82713e;
                C6747p c6747p = new C6747p(null, c6750t, this);
                c6746o.f82655c = 1;
                c6729d0.getClass();
                if (H.e(new C6731e0(o10, c6729d0, c6747p, null), c6746o) == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            T tB = e().b(c7012z0.a());
            if (tB != null && Math.abs(c7012z0.a() - e().c(tB)) <= 0.5f && lVar.invoke(tB).booleanValue()) {
                h(tB);
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            T tB2 = e().b(c7012z0.a());
            if (tB2 != null && Math.abs(c7012z0.a() - e().c(tB2)) <= 0.5f && lVar.invoke(tB2).booleanValue()) {
                h(tB2);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(Object obj, O0 o10, p308oi.r rVar, c cVar) {
        C6748q c6748q;
        if (cVar instanceof C6748q) {
            c6748q = (C6748q) cVar;
            int i10 = c6748q.f82669c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6748q.f82669c = i10 - Integer.MIN_VALUE;
            } else {
                c6748q = new C6748q(this, cVar);
            }
        } else {
            c6748q = new C6748q(this, cVar);
        }
        Object obj2 = c6748q.f82667a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c6748q.f82669c;
        l<T, Boolean> lVar = this.f82712d;
        C7012z0 c7012z0 = this.f82718j;
        try {
            if (i11 == 0) {
                r.b(obj2);
                if (e().f(obj)) {
                    C6729d0 c6729d0 = this.f82713e;
                    r rVar2 = new r(this, obj, rVar, null);
                    c6748q.f82669c = 1;
                    c6729d0.getClass();
                    if (H.e(new C6731e0(o10, c6729d0, rVar2, null), c6748q) == aVar) {
                        return aVar;
                    }
                } else {
                    h(obj);
                }
                return Unit.f62964a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj2);
            i(null);
            T tB = e().b(c7012z0.a());
            if (tB != null && Math.abs(c7012z0.a() - e().c(tB)) <= 0.5f && lVar.invoke(tB).booleanValue()) {
                h(tB);
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            i(null);
            T tB2 = e().b(c7012z0.a());
            if (tB2 != null && Math.abs(c7012z0.a() - e().c(tB2)) <= 0.5f && lVar.invoke(tB2).booleanValue()) {
                h(tB2);
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object c(float f10, float f11, Object obj) {
        V<T> vE = e();
        float fC = vE.c(obj);
        float fFloatValue = this.f82710b.invoke().floatValue();
        if (fC != f10 && !Float.isNaN(fC)) {
            a aVar = this.f82709a;
            if (fC < f10) {
                if (f11 >= fFloatValue) {
                    T tA = vE.a(f10, true);
                    kotlin.jvm.internal.l.d(tA);
                    return tA;
                }
                T tA2 = vE.a(f10, true);
                kotlin.jvm.internal.l.d(tA2);
                if (f10 >= Math.abs(Math.abs(((Number) aVar.invoke(Float.valueOf(Math.abs(vE.c(tA2) - fC)))).floatValue()) + fC)) {
                    return tA2;
                }
            } else {
                if (f11 <= (-fFloatValue)) {
                    T tA3 = vE.a(f10, false);
                    kotlin.jvm.internal.l.d(tA3);
                    return tA3;
                }
                T tA4 = vE.a(f10, false);
                kotlin.jvm.internal.l.d(tA4);
                float fAbs = Math.abs(fC - Math.abs(((Number) aVar.invoke(Float.valueOf(Math.abs(fC - vE.c(tA4))))).floatValue()));
                if (f10 >= 0.0f ? f10 <= fAbs : Math.abs(f10) >= fAbs) {
                    return tA4;
                }
            }
        }
        return obj;
    }

    public final float d(float f10) {
        float f11 = f(f10);
        C7012z0 c7012z0 = this.f82718j;
        float fA = Float.isNaN(c7012z0.a()) ? 0.0f : c7012z0.a();
        c7012z0.o(f11);
        return f11 - fA;
    }

    public final V<T> e() {
        return (V) this.f82720m.getValue();
    }

    public final float f(float f10) {
        C7012z0 c7012z0 = this.f82718j;
        return j.g((Float.isNaN(c7012z0.a()) ? 0.0f : c7012z0.a()) + f10, e().d(), e().e());
    }

    public final float g() {
        C7012z0 c7012z0 = this.f82718j;
        if (Float.isNaN(c7012z0.a())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return c7012z0.a();
    }

    public final void h(T t9) {
        this.f82715g.setValue(t9);
    }

    public final void i(T t9) {
        this.l.setValue(t9);
    }
}
