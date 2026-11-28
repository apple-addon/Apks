package J4;

import C3.C1004w;
import android.os.Looper;
import android.os.RemoteException;
import android.view.Surface;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C4189v0;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements C1391e1.c, C1004w.a, BinderC1495z1.a, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8219b;

    public /* synthetic */ P(Object obj, Object obj2) {
        this.f8218a = obj;
        this.f8219b = obj2;
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        rVar.V(((C1391e1) this.f8218a).f8499c, i10, (Surface) this.f8219b);
    }

    @Override // J4.BinderC1495z1.a
    public void f(C1391e1 c1391e1) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (c1391e1.k()) {
            z3.F.a aVar = c1391e1.f8518x;
            z3.F.a aVar2 = (z3.F.a) this.f8219b;
            boolean zEquals = Objects.equals(aVar, aVar2);
            s4 s4Var = c1391e1.w;
            s4 s4Var2 = (s4) this.f8218a;
            boolean zEquals2 = Objects.equals(s4Var, s4Var2);
            if (zEquals && zEquals2) {
                return;
            }
            c1391e1.w = s4Var2;
            if (zEquals) {
                z10 = false;
            } else {
                c1391e1.f8518x = aVar2;
                z3.F.a aVar3 = c1391e1.f8520z;
                z3.F.a aVarE = c1391e1.e(aVar2, c1391e1.f8519y);
                c1391e1.f8520z = aVarE;
                z10 = !aVarE.equals(aVar3);
            }
            if (!zEquals2 || z10) {
                Uf.l0 l0Var = c1391e1.f8516u;
                Uf.l0 l0Var2 = c1391e1.f8517v;
                Uf.l0 l0VarL0 = C1391e1.L0(c1391e1.f8515t, c1391e1.f8514s, s4Var2, c1391e1.f8520z, c1391e1.f8496I);
                c1391e1.f8516u = l0VarL0;
                c1391e1.f8517v = C1391e1.K0(l0VarL0, c1391e1.f8514s, c1391e1.f8496I, s4Var2, c1391e1.f8520z, c1391e1.x0());
                z11 = !c1391e1.f8516u.equals(l0Var);
                z12 = !c1391e1.f8517v.equals(l0Var2);
            } else {
                z11 = false;
                z12 = false;
            }
            if (z10) {
                c1391e1.f8505i.f(13, new K(c1391e1, 0));
            }
            if (!zEquals2) {
                B bT0 = c1391e1.t0();
                bT0.getClass();
                F3.m.y(Looper.myLooper() == bT0.f7998e.getLooper());
                bT0.f7997d.y();
            }
            if (z12) {
                B bT1 = c1391e1.t0();
                bT1.getClass();
                F3.m.y(Looper.myLooper() == bT1.f7998e.getLooper());
                bT1.f7997d.getClass();
            }
            if (z11) {
                B bT2 = c1391e1.t0();
                bT2.getClass();
                F3.m.y(Looper.myLooper() == bT2.f7998e.getLooper());
                bT2.f7997d.j();
            }
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        m4 m4Var = (m4) this.f8218a;
        ((z3.F.c) obj).onPositionDiscontinuity(m4Var.f8800d, m4Var.f8801e, ((Integer) this.f8219b).intValue());
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        ManageCollabEpoxyController.buildModels$lambda$25$lambda$24$lambda$23((ManageCollabEpoxyController) this.f8218a, (MediaEntity) this.f8219b, (C4189v0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
