package K;

import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p1 implements O.e1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final L0.u f9758j = new L0.u(new o1(0), new I.b1(1));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.A0 f9759a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9764f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.M f9766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.M f9767i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.A0 f9760b = new p506z0.A0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.A0 f9761c = new p506z0.A0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q.l f9762d = new Q.l();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.A0 f9763e = new p506z0.A0(Log.LOG_LEVEL_OFF);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O.D f9765g = new O.D(new n1(this, 0));

    public p1(int i10) {
        this.f9759a = new p506z0.A0(i10);
        int i11 = 2;
        this.f9766h = C4.f.f(new Aa.f(this, i11));
        this.f9767i = C4.f.f(new Ba.A(this, i11));
    }

    @Override // O.e1
    public final Object a(O0 o10, p308oi.p<? super O.O0, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super Unit> continuation) {
        Object objA = this.f9765g.a(o10, pVar, continuation);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    @Override // O.e1
    public final boolean b() {
        return this.f9765g.b();
    }

    @Override // O.e1
    public final boolean c() {
        return ((Boolean) this.f9767i.getValue()).booleanValue();
    }

    @Override // O.e1
    public final boolean d() {
        return ((Boolean) this.f9766h.getValue()).booleanValue();
    }

    @Override // O.e1
    public final float e(float f10) {
        return this.f9765g.e(f10);
    }

    public final void f(int i10) {
        p506z0.A0 a10 = this.f9759a;
        this.f9763e.f(i10);
        M0.g gVarA = M0.g.a.a();
        p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        M0.g gVarB = M0.g.a.b(gVarA);
        try {
            if (a10.p() > i10) {
                a10.f(i10);
            }
            Unit unit = Unit.f62964a;
        } finally {
            M0.g.a.d(gVarA, gVarB, lVarE);
        }
    }
}
