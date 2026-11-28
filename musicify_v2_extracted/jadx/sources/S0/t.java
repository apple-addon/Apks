package S0;

import F.H;
import F.Q;
import V0.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H<Y0.e> f18952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f18953b;

    @Override // V0.I
    public final void a(Y0.e eVar) {
        I i10 = this.f18953b;
        if (i10 != null) {
            i10.a(eVar);
        }
    }

    @Override // V0.I
    public final p004a1.k b() {
        I i10 = this.f18953b;
        if (i10 == null) {
            p234l1.a.b("GraphicsContext not provided");
        }
        return i10.b();
    }

    @Override // V0.I
    public final Y0.e c() {
        I i10 = this.f18953b;
        if (i10 == null) {
            p234l1.a.b("GraphicsContext not provided");
        }
        Y0.e eVarC = i10.c();
        H<Y0.e> h3 = this.f18952a;
        if (h3 != null) {
            h3.g(eVarC);
            return eVarC;
        }
        Object[] objArr = Q.f3529a;
        H<Y0.e> h10 = new H<>(1);
        h10.g(eVarC);
        this.f18952a = h10;
        return eVarC;
    }

    public final void d() {
        H<Y0.e> h3 = this.f18952a;
        if (h3 != null) {
            Object[] objArr = h3.f3526a;
            int i10 = h3.f3527b;
            for (int i11 = 0; i11 < i10; i11++) {
                a((Y0.e) objArr[i11]);
            }
            h3.j();
        }
    }
}
