package M5;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.g0;
import Re.Q;
import Z3.C2804l;
import Z3.InterfaceC2808p;
import Z3.M;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import com.google.android.gms.internal.measurement.S4;
import com.google.android.gms.internal.measurement.T4;
import fk.j0;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: M5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1643c implements Q, Xc.d, InterfaceC2808p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12253a;

    public /* synthetic */ C1643c(int i10) {
        this.f12253a = i10;
    }

    public static final p445vi.d e(p088dk.e eVar) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        if (eVar instanceof p088dk.b) {
            return ((p088dk.b) eVar).f56948b;
        }
        if (eVar instanceof j0) {
            return e(((j0) eVar).f58325a);
        }
        return null;
    }

    public static final boolean f(AbstractC6333z abstractC6333z) {
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        if (interfaceC1075hD != null && ((p151gj.j.b(interfaceC1075hD) && p151gj.j.f(interfaceC1075hD) && !p232kj.d.g((InterfaceC1072e) interfaceC1075hD).equals(Bi.s.f1484h)) || p151gj.j.h(abstractC6333z))) {
            return true;
        }
        InterfaceC1075h interfaceC1075hD2 = abstractC6333z.n0().d();
        g0 g0Var = interfaceC1075hD2 instanceof g0 ? (g0) interfaceC1075hD2 : null;
        return g0Var != null && f(D1.c.n(g0Var));
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f12253a) {
            case 1:
                return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).f());
            default:
                return Boolean.valueOf(((S4) T4.f53605b.get()).a());
        }
    }

    @Override // Xc.d
    public void c(Xc.f fVar) {
        fVar.k();
    }

    @Override // Z3.InterfaceC2808p
    public M track(int i10, int i11) {
        return new C2804l();
    }

    @Override // Z3.InterfaceC2808p
    public void endTracks() {
    }

    @Override // Z3.InterfaceC2808p
    public void b(Z3.F f10) {
    }

    @Override // Xc.d
    public void d(Xc.f fVar) {
    }
}
