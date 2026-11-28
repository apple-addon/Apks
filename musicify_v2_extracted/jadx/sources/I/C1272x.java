package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1272x<T, V extends AbstractC1262s> implements InterfaceC1241h<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1 f6928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S0<T, V> f6929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f6930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f6931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V f6932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V f6933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T f6934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6935h;

    public C1272x(InterfaceC1274y<T> interfaceC1274y, S0<T, V> s10, T t9, V v9) {
        q1 q1VarA = interfaceC1274y.a();
        this.f6928a = q1VarA;
        this.f6929b = s10;
        this.f6930c = t9;
        V vInvoke = s10.a().invoke(t9);
        this.f6931d = vInvoke;
        this.f6932e = (V) Gj.r.e(v9);
        this.f6934g = (T) s10.b().invoke(q1VarA.b(vInvoke, v9));
        if (q1VarA.f6837c == null) {
            q1VarA.f6837c = (V) vInvoke.c();
        }
        V v10 = q1VarA.f6837c;
        if (v10 == null) {
            kotlin.jvm.internal.l.m("velocityVector");
            throw null;
        }
        int iB = v10.b();
        long jMax = 0;
        for (int i10 = 0; i10 < iB; i10++) {
            vInvoke.getClass();
            jMax = Math.max(jMax, q1VarA.f6835a.c(v9.a(i10)));
        }
        this.f6935h = jMax;
        V v11 = (V) Gj.r.e(q1VarA.c(jMax, vInvoke, v9));
        this.f6933f = v11;
        int iB2 = v11.b();
        for (int i11 = 0; i11 < iB2; i11++) {
            V v12 = this.f6933f;
            v12.e(p425ui.j.g(v12.a(i11), -this.f6928a.a(), this.f6928a.a()), i11);
        }
    }

    @Override // I.InterfaceC1241h
    public final boolean a() {
        return false;
    }

    @Override // I.InterfaceC1241h
    public final V b(long j10) {
        if (c(j10)) {
            return this.f6933f;
        }
        return (V) this.f6928a.c(j10, this.f6931d, this.f6932e);
    }

    @Override // I.InterfaceC1241h
    public final long d() {
        return this.f6935h;
    }

    @Override // I.InterfaceC1241h
    public final S0<T, V> e() {
        return this.f6929b;
    }

    @Override // I.InterfaceC1241h
    public final T f(long j10) {
        if (c(j10)) {
            return this.f6934g;
        }
        p308oi.l<V, T> lVarB = this.f6929b.b();
        V v9 = this.f6932e;
        q1 q1Var = this.f6928a;
        V v10 = this.f6931d;
        if (q1Var.f6836b == null) {
            q1Var.f6836b = (V) v10.c();
        }
        V v11 = q1Var.f6836b;
        if (v11 == null) {
            kotlin.jvm.internal.l.m("valueVector");
            throw null;
        }
        int iB = v11.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v12 = q1Var.f6836b;
            if (v12 == null) {
                kotlin.jvm.internal.l.m("valueVector");
                throw null;
            }
            v12.e(q1Var.f6835a.a(v10.a(i10), v9.a(i10), j10), i10);
        }
        V v13 = q1Var.f6836b;
        if (v13 != null) {
            return lVarB.invoke(v13);
        }
        kotlin.jvm.internal.l.m("valueVector");
        throw null;
    }

    @Override // I.InterfaceC1241h
    public final T g() {
        return this.f6934g;
    }
}
