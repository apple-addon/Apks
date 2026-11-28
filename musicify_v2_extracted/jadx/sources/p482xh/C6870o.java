package p482xh;

import C4.f;
import I.InterfaceC1249l;
import K.O0;
import K.Q0;
import K.R0;
import Nj.H;
import O.C1743c0;
import O.InterfaceC1747e0;
import O.T;
import O.X;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p020ai.r;
import p042bi.y;
import p150gi.i;
import p308oi.l;
import p425ui.j;
import p506z0.C0;
import p506z0.C7012z0;
import p506z0.G1;
import p506z0.M;

/* JADX INFO: renamed from: xh.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6870o<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<Float, Float> f84066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<Float> f84067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1249l<Float> f84068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<T, Boolean> f84069d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f84072g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C7012z0 f84076k;
    public final C0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0 f84077m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f84078n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q0 f84070e = new Q0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f84071f = new c(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M f84073h = f.f(new e(this));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M f84074i = f.f(new b(this));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C7012z0 f84075j = new C7012z0(Float.NaN);

    /* JADX INFO: renamed from: xh.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC6857b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6870o<T> f84079a;

        public a(C6870o<T> c6870o) {
            this.f84079a = c6870o;
        }

        @Override // p482xh.InterfaceC6857b
        public final void a(float f10, float f11) {
            C6870o<T> c6870o = this.f84079a;
            c6870o.f84075j.o(f10);
            c6870o.f84076k.o(f11);
        }
    }

    /* JADX INFO: renamed from: xh.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6870o<T> f84080a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C6870o<T> c6870o) {
            super(0);
            this.f84080a = c6870o;
        }

        @Override // p308oi.a
        public final T invoke() {
            C6870o<T> c6870o = this.f84080a;
            T value = c6870o.l.getValue();
            if (value != null) {
                return value;
            }
            float fA = c6870o.f84075j.a();
            boolean zIsNaN = Float.isNaN(fA);
            C0 c10 = c6870o.f84072g;
            if (zIsNaN) {
                return c10.getValue();
            }
            T value2 = c10.getValue();
            Y<T> yE = c6870o.e();
            float fC = yE.c(value2);
            if (fC != fA && !Float.isNaN(fC)) {
                T tA = yE.a(fA, fA - fC > 0.0f);
                if (tA != null) {
                    return tA;
                }
            }
            return value2;
        }
    }

    /* JADX INFO: renamed from: xh.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC1747e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f84081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C6870o<T> f84082b;

        /* JADX INFO: renamed from: xh.o$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements X {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C6870o<T> f84083a;

            public a(C6870o<T> c6870o) {
                this.f84083a = c6870o;
            }

            @Override // O.X
            public final void a(float f10) {
                C6870o<T> c6870o = this.f84083a;
                c6870o.f84078n.a(c6870o.f(f10), 0.0f);
            }
        }

        public c(C6870o<T> c6870o) {
            this.f84082b = c6870o;
            this.f84081a = new a(c6870o);
        }

        @Override // O.InterfaceC1747e0
        public final Object a(O0 o10, C1743c0 c1743c0, T.b bVar) {
            Object objA = this.f84082b.a(o10, new C6871p(this, c1743c0, null), bVar);
            return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: xh.o$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6870o<T> f84084a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C6870o<T> c6870o) {
            super(0);
            this.f84084a = c6870o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.a
        public final Float invoke() {
            C6870o<T> c6870o = this.f84084a;
            float fC = c6870o.e().c(c6870o.f84072g.getValue());
            float fC2 = c6870o.e().c(c6870o.f84074i.getValue()) - fC;
            float fAbs = Math.abs(fC2);
            float f10 = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fG = (c6870o.g() - fC) / fC2;
                if (fG < 1.0E-6f) {
                    f10 = 0.0f;
                } else if (fG <= 0.999999f) {
                    f10 = fG;
                }
            }
            return Float.valueOf(f10);
        }
    }

    /* JADX INFO: renamed from: xh.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6870o<T> f84085a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C6870o<T> c6870o) {
            super(0);
            this.f84085a = c6870o;
        }

        @Override // p308oi.a
        public final T invoke() {
            C6870o<T> c6870o = this.f84085a;
            T value = c6870o.l.getValue();
            if (value != null) {
                return value;
            }
            float fA = c6870o.f84075j.a();
            boolean zIsNaN = Float.isNaN(fA);
            C0 c10 = c6870o.f84072g;
            return !zIsNaN ? (T) c6870o.c(fA, 0.0f, c10.getValue()) : c10.getValue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6870o(T t9, l<? super Float, Float> lVar, p308oi.a<Float> aVar, InterfaceC1249l<Float> interfaceC1249l, l<? super T, Boolean> lVar2) {
        this.f84066a = lVar;
        this.f84067b = aVar;
        this.f84068c = interfaceC1249l;
        this.f84069d = lVar2;
        this.f84072g = f.h(t9);
        f.g(new d(this), G1.f85886a);
        this.f84076k = new C7012z0(0.0f);
        this.l = f.h(null);
        this.f84077m = f.h(new a0(y.f36259a));
        this.f84078n = new a(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(O0 o10, C6871p c6871p, p150gi.c cVar) {
        C6866k c6866k;
        if (cVar instanceof C6866k) {
            c6866k = (C6866k) cVar;
            int i10 = c6866k.f84044d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6866k.f84044d = i10 - Integer.MIN_VALUE;
            } else {
                c6866k = new C6866k(this, cVar);
            }
        } else {
            c6866k = new C6866k(this, cVar);
        }
        Object obj = c6866k.f84042b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c6866k.f84044d;
        try {
            if (i11 == 0) {
                r.b(obj);
                Q0 q2 = this.f84070e;
                C6867l c6867l = new C6867l(null, c6871p, this);
                c6866k.f84041a = this;
                c6866k.f84044d = 1;
                q2.getClass();
                if (H.e(new R0(o10, q2, c6867l, null), c6866k) == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c6866k.f84041a;
                r.b(obj);
            }
            Y<T> yE = this.e();
            C7012z0 c7012z0 = this.f84075j;
            T tB = yE.b(c7012z0.a());
            if (tB != null && Math.abs(c7012z0.a() - this.e().c(tB)) <= 0.5f && this.f84069d.invoke(tB).booleanValue()) {
                this.h(tB);
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            Y<T> yE2 = this.e();
            C7012z0 c7012z1 = this.f84075j;
            T tB2 = yE2.b(c7012z1.a());
            if (tB2 != null && Math.abs(c7012z1.a() - this.e().c(tB2)) <= 0.5f && this.f84069d.invoke(tB2).booleanValue()) {
                this.h(tB2);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(Object obj, O0 o10, C6861f c6861f, p150gi.c cVar) {
        C6868m c6868m;
        if (cVar instanceof C6868m) {
            c6868m = (C6868m) cVar;
            int i10 = c6868m.f84056d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6868m.f84056d = i10 - Integer.MIN_VALUE;
            } else {
                c6868m = new C6868m(this, cVar);
            }
        } else {
            c6868m = new C6868m(this, cVar);
        }
        Object obj2 = c6868m.f84054b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c6868m.f84056d;
        try {
            if (i11 == 0) {
                r.b(obj2);
                if (e().f(obj)) {
                    Q0 q2 = this.f84070e;
                    C6869n c6869n = new C6869n(this, obj, c6861f, null);
                    c6868m.f84053a = this;
                    c6868m.f84056d = 1;
                    q2.getClass();
                    if (H.e(new R0(o10, q2, c6869n, null), c6868m) == aVar) {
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
            this = c6868m.f84053a;
            r.b(obj2);
            this.l.setValue(null);
            Y<T> yE = this.e();
            C7012z0 c7012z0 = this.f84075j;
            T tB = yE.b(c7012z0.a());
            if (tB != null && Math.abs(c7012z0.a() - this.e().c(tB)) <= 0.5f && this.f84069d.invoke(tB).booleanValue()) {
                this.h(tB);
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            this.l.setValue(null);
            Y<T> yE2 = this.e();
            C7012z0 c7012z1 = this.f84075j;
            T tB2 = yE2.b(c7012z1.a());
            if (tB2 != null && Math.abs(c7012z1.a() - this.e().c(tB2)) <= 0.5f && this.f84069d.invoke(tB2).booleanValue()) {
                this.h(tB2);
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object c(float f10, float f11, Object obj) {
        Y<T> yE = e();
        float fC = yE.c(obj);
        float fFloatValue = this.f84067b.invoke().floatValue();
        if (fC != f10 && !Float.isNaN(fC)) {
            if (Math.abs(f11) >= Math.abs(fFloatValue)) {
                T tA = yE.a(f10, f10 - fC > 0.0f);
                kotlin.jvm.internal.l.d(tA);
                return tA;
            }
            T tA2 = yE.a(f10, f10 - fC > 0.0f);
            kotlin.jvm.internal.l.d(tA2);
            if (Math.abs(fC - f10) > Math.abs(this.f84066a.invoke(Float.valueOf(Math.abs(fC - yE.c(tA2)))).floatValue())) {
                return tA2;
            }
        }
        return obj;
    }

    public final float d(float f10) {
        float f11 = f(f10);
        C7012z0 c7012z0 = this.f84075j;
        float fA = Float.isNaN(c7012z0.a()) ? 0.0f : c7012z0.a();
        c7012z0.o(f11);
        return f11 - fA;
    }

    public final Y<T> e() {
        return (Y) this.f84077m.getValue();
    }

    public final float f(float f10) {
        C7012z0 c7012z0 = this.f84075j;
        return j.g((Float.isNaN(c7012z0.a()) ? 0.0f : c7012z0.a()) + f10, e().d(), e().e());
    }

    public final float g() {
        C7012z0 c7012z0 = this.f84075j;
        if (Float.isNaN(c7012z0.a())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return c7012z0.a();
    }

    public final void h(T t9) {
        this.f84072g.setValue(t9);
    }

    public final Object i(float f10, i iVar) {
        T value = this.f84072g.getValue();
        Object objC = c(g(), f10, value);
        if (this.f84069d.invoke((T) objC).booleanValue()) {
            Object objC2 = C4609h0.c(this, objC, f10, iVar);
            return objC2 == p129fi.a.COROUTINE_SUSPENDED ? objC2 : Unit.f62964a;
        }
        Object objC3 = C4609h0.c(this, value, f10, iVar);
        return objC3 == p129fi.a.COROUTINE_SUSPENDED ? objC3 : Unit.f62964a;
    }

    public final void j(Y<T> newAnchors, T t9) {
        kotlin.jvm.internal.l.g(newAnchors, "newAnchors");
        if (kotlin.jvm.internal.l.c(e(), newAnchors)) {
            return;
        }
        this.f84077m.setValue(newAnchors);
        Q0 q2 = this.f84070e;
        Zj.c cVar = q2.f9521b;
        Zj.c cVar2 = q2.f9521b;
        boolean zF = cVar.f();
        C0 c10 = this.l;
        if (zF) {
            try {
                a aVar = this.f84078n;
                float fC = e().c(t9);
                if (!Float.isNaN(fC)) {
                    aVar.a(fC, 0.0f);
                    c10.setValue(null);
                }
                h(t9);
                cVar2.b(null);
            } catch (Throwable th2) {
                cVar2.b(null);
                throw th2;
            }
        }
        if (zF) {
            return;
        }
        c10.setValue(t9);
    }
}
