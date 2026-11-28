package J4;

import C3.C1004w;
import C3.C1005x;
import C3.InterfaceC0997o;
import android.os.RemoteException;
import com.apple.android.music.pushnotifications.InappQueryResultAddOn;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements C1004w.a, BinderC1495z1.a, G2.e, i4.f, Pd.b.a, Dh.g, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8116a;

    public /* synthetic */ H0(Object obj) {
        this.f8116a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.music.settings.fragment.e eVar = (com.apple.android.music.settings.fragment.e) this.f8116a;
        eVar.f49185g.t((com.apple.android.medialibrary.results.l) obj, 6);
        eVar.u1();
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return ((InappQueryResultAddOn) this.f8116a).lambda$performAddOn$0((p076d8.a) obj);
    }

    @Override // J4.G2.e
    public void c(C1452q2.d dVar, int i10) throws RemoteException {
        dVar.h(i10, (z3.F.a) this.f8116a);
    }

    @Override // Pd.b.a
    public Object d() {
        ((Nd.l) this.f8116a).f13416i.a();
        return null;
    }

    @Override // J4.BinderC1495z1.a
    public void f(C1391e1 c1391e1) {
        if (c1391e1.k() && c1391e1.f8507k.isEmpty()) {
            u4 u4Var = c1391e1.f8512q.f8799c;
            long j10 = u4Var.f9052c;
            u4 u4Var2 = (u4) this.f8116a;
            if (j10 >= u4Var2.f9052c || !k4.a(u4Var2, u4Var)) {
                return;
            }
            c1391e1.f8512q = c1391e1.f8512q.j(u4Var2);
        }
    }

    @Override // J4.i4.f
    public Object g(G2 g10, final C1452q2.e eVar, final int i10) {
        return i4.j1((C1377b2) g10, eVar, i10, (i4.f) this.f8116a, new InterfaceC0997o() { // from class: J4.Z3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                C1468u<?> c1468uB;
                C1452q2.e eVar2 = eVar;
                int i11 = i10;
                try {
                    c1468uB = (C1468u) ((Zf.q) obj).get();
                    F3.m.u(c1468uB, "LibraryResult must not be null");
                } catch (InterruptedException | ExecutionException e10) {
                    C1005x.h("Library operation failed", e10);
                    c1468uB = C1468u.b(-1);
                } catch (CancellationException e11) {
                    C1005x.h("Library operation cancelled", e11);
                    c1468uB = C1468u.b(1);
                }
                try {
                    C1452q2.d dVar = eVar2.f8960d;
                    dVar.getClass();
                    dVar.k(i11, c1468uB);
                } catch (RemoteException e12) {
                    C1005x.h("Failed to send result to browser " + eVar2, e12);
                }
            }
        });
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onPlaybackParametersChanged(((m4) this.f8116a).f8803g);
    }
}
