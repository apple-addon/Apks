package K;

import android.view.View;
import kotlin.Metadata;
import p033b9.C3099m;
import p291o1.C5571k;
import p291o1.C5573l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/J0;", "Lo1/Y;", "LK/M0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class J0 extends p291o1.Y<M0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3099m f9463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.X0 f9464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9470h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c1 f9471j;

    public J0() {
        throw null;
    }

    public J0(C3099m c3099m, O.X0 x10, c1 c1Var) {
        this.f9463a = c3099m;
        this.f9464b = x10;
        this.f9465c = Float.NaN;
        this.f9466d = true;
        this.f9467e = 9205357640488583168L;
        this.f9468f = Float.NaN;
        this.f9469g = Float.NaN;
        this.f9470h = true;
        this.f9471j = c1Var;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new M0(this.f9463a, this.f9464b, this.f9465c, this.f9466d, this.f9467e, this.f9468f, this.f9469g, this.f9470h, this.f9471j);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        M0 m10 = (M0) cVar;
        float f10 = m10.f9488Q;
        long j10 = m10.f9490U;
        float f11 = m10.f9491V;
        boolean z10 = m10.f9489T;
        float f12 = m10.f9492W;
        boolean z11 = m10.f9493X;
        c1 c1Var = m10.f9494Y;
        View view = m10.f9495Z;
        O1.c cVar2 = m10.f9496a0;
        m10.f9486L = this.f9463a;
        float f13 = this.f9465c;
        m10.f9488Q = f13;
        boolean z12 = this.f9466d;
        m10.f9489T = z12;
        long j11 = this.f9467e;
        m10.f9490U = j11;
        float f14 = this.f9468f;
        m10.f9491V = f14;
        float f15 = this.f9469g;
        m10.f9492W = f15;
        boolean z13 = this.f9470h;
        m10.f9493X = z13;
        m10.f9487M = this.f9464b;
        c1 c1Var2 = this.f9471j;
        m10.f9494Y = c1Var2;
        View viewA = C5573l.a(m10);
        O1.c cVar3 = C5571k.g(m10).f66481b0;
        if (m10.f9497b0 != null) {
            p447w1.K<p308oi.a<U0.c>> k10 = N0.f9509a;
            if (((!Float.isNaN(f13) || !Float.isNaN(f10)) && f13 != f10 && !c1Var2.b()) || j11 != j10 || !O1.f.e(f14, f11) || !O1.f.e(f15, f12) || z12 != z10 || z13 != z11 || !kotlin.jvm.internal.l.c(c1Var2, c1Var) || !viewA.equals(view) || !kotlin.jvm.internal.l.c(cVar3, cVar2)) {
                m10.s2();
            }
        }
        m10.t2();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J0) {
            J0 j10 = (J0) obj;
            if (this.f9463a == j10.f9463a && this.f9465c == j10.f9465c && this.f9466d == j10.f9466d && this.f9467e == j10.f9467e && O1.f.e(this.f9468f, j10.f9468f) && O1.f.e(this.f9469g, j10.f9469g) && this.f9470h == j10.f9470h && this.f9464b == j10.f9464b && kotlin.jvm.internal.l.c(this.f9471j, j10.f9471j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = F9.j.b(F9.g.b(this.f9469g, F9.g.b(this.f9468f, F9.h.b(F9.j.b(F9.g.b(this.f9465c, this.f9463a.hashCode() * 961, 31), 31, this.f9466d), 31, this.f9467e), 31), 31), 31, this.f9470h);
        O.X0 x10 = this.f9464b;
        return this.f9471j.hashCode() + ((iB + (x10 != null ? x10.hashCode() : 0)) * 31);
    }
}
