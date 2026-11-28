package Y5;

import V0.C2559z;
import android.os.SystemClock;
import p252m1.InterfaceC5453k;
import p506z0.A0;
import p506z0.C0;
import p506z0.C7012z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends Z0.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z0.c f26771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Z0.c f26772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC5453k f26773h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f26774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f26775k;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f26777y;
    public final A0 l = new A0(0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f26776x = -1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C7012z0 f26769H = new C7012z0(1.0f);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C0 f26770L = C4.f.h(null);

    public l(Z0.c cVar, Z0.c cVar2, InterfaceC5453k interfaceC5453k, int i10, boolean z10) {
        this.f26771f = cVar;
        this.f26772g = cVar2;
        this.f26773h = interfaceC5453k;
        this.f26774j = i10;
        this.f26775k = z10;
    }

    @Override // Z0.c
    public final boolean a(float f10) {
        this.f26769H.o(f10);
        return true;
    }

    @Override // Z0.c
    public final boolean b(C2559z c2559z) {
        this.f26770L.setValue(c2559z);
        return true;
    }

    @Override // Z0.c
    public final long h() {
        Z0.c cVar = this.f26771f;
        long jH = cVar != null ? cVar.h() : 0L;
        Z0.c cVar2 = this.f26772g;
        long jH2 = cVar2 != null ? cVar2.h() : 0L;
        boolean z10 = jH != 9205357640488583168L;
        boolean z11 = jH2 != 9205357640488583168L;
        if (z10 && z11) {
            return J2.a.b(Math.max(U0.f.d(jH), U0.f.d(jH2)), Math.max(U0.f.b(jH), U0.f.b(jH2)));
        }
        return 9205357640488583168L;
    }

    @Override // Z0.c
    public final void i(X0.e eVar) {
        boolean z10 = this.f26777y;
        Z0.c cVar = this.f26772g;
        C7012z0 c7012z0 = this.f26769H;
        if (z10) {
            j(eVar, cVar, c7012z0.a());
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f26776x == -1) {
            this.f26776x = jUptimeMillis;
        }
        float f10 = (jUptimeMillis - this.f26776x) / this.f26774j;
        float fA = c7012z0.a() * p425ui.j.g(f10, 0.0f, 1.0f);
        float fA2 = this.f26775k ? c7012z0.a() - fA : c7012z0.a();
        this.f26777y = f10 >= 1.0f;
        j(eVar, this.f26771f, fA2);
        j(eVar, cVar, fA);
        if (this.f26777y) {
            this.f26771f = null;
        } else {
            A0 a10 = this.l;
            a10.f(a10.p() + 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(X0.e eVar, Z0.c cVar, float f10) {
        if (cVar == null || f10 <= 0.0f) {
            return;
        }
        long jC = eVar.c();
        long jH = cVar.h();
        long jO = (jH == 9205357640488583168L || U0.f.e(jH) || jC == 9205357640488583168L || U0.f.e(jC)) ? jC : F2.a.o(jH, this.f26773h.a(jH, jC));
        C0 c10 = this.f26770L;
        if (jC == 9205357640488583168L || U0.f.e(jC)) {
            cVar.g(eVar, jO, f10, (C2559z) c10.getValue());
            return;
        }
        float f11 = 2;
        float fD = (U0.f.d(jC) - U0.f.d(jO)) / f11;
        float fB = (U0.f.b(jC) - U0.f.b(jO)) / f11;
        eVar.E1().f25374a.h(fD, fB, fD, fB);
        cVar.g(eVar, jO, f10, (C2559z) c10.getValue());
        X0.b bVar = eVar.E1().f25374a;
        float f12 = -fD;
        float f13 = -fB;
        bVar.h(f12, f13, f12, f13);
    }
}
