package J4;

import C3.C1004w;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3613k0;
import com.apple.android.music.R;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C4153i;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements C1391e1.c, C1004w.a, BinderC1495z1.a, W0.i, Dh.g, com.airbnb.epoxy.b0, Predicate, com.apple.android.music.settings.fragment.p.a, Pg.a.InterfaceC0161a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8282a;

    public /* synthetic */ U(Object obj) {
        this.f8282a = obj;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        ((com.apple.android.music.common.N) this.f8282a).getClass();
        int i10 = p522zh.c.f87519a;
        return Ih.f.f7702b;
    }

    @Override // com.apple.android.music.settings.fragment.p.a
    public void b(View view, boolean z10) {
        if (z10) {
            if (p202ja.L0.f()) {
                Context context = view.getContext();
                kotlin.jvm.internal.l.f(context, "getContext(...)");
                M9.p.d(context, R.id.action_settings, null, 6);
                return;
            }
            BagConfig bagConfig = (BagConfig) this.f8282a;
            if (bagConfig != null) {
                bagConfig.getIsExplicitOffCountryFlag();
            }
            if (bagConfig != null && bagConfig.getIsExplicitOffCountryFlag()) {
                p202ja.U.d(true);
            }
            p202ja.L0.g(true);
            C4153i.A(view.getContext(), true);
        }
    }

    @Override // Pg.a.InterfaceC0161a
    public void d(Pg.b bVar) {
        p385sg.c cVar = (p385sg.c) this.f8282a;
        cVar.getClass();
        Log.isLoggable("FirebaseCrashlytics", 3);
        cVar.f75693b.set((p385sg.a) bVar.get());
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        rVar.f0(((C1391e1) this.f8282a).f8499c, i10);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return ((PlayerTrackSelector) this.f8282a).isDolbyAudioStream((Format) obj);
    }

    @Override // J4.BinderC1495z1.a
    public void f(C1391e1 c1391e1) {
        if (c1391e1.k()) {
            Uf.l0 l0Var = c1391e1.f8516u;
            Uf.l0 l0Var2 = c1391e1.f8517v;
            Bundle bundle = (Bundle) this.f8282a;
            c1391e1.f8496I = bundle;
            Uf.l0 l0VarL0 = C1391e1.L0(c1391e1.f8515t, c1391e1.f8514s, c1391e1.w, c1391e1.f8520z, bundle);
            c1391e1.f8516u = l0VarL0;
            c1391e1.f8517v = C1391e1.K0(l0VarL0, c1391e1.f8514s, c1391e1.f8496I, c1391e1.w, c1391e1.f8520z, c1391e1.x0());
            boolean zEquals = c1391e1.f8516u.equals(l0Var);
            c1391e1.f8517v.equals(l0Var2);
            B bT0 = c1391e1.t0();
            bT0.getClass();
            F3.m.y(Looper.myLooper() == bT0.f7998e.getLooper());
            B bT1 = c1391e1.t0();
            B.a aVar = bT0.f7997d;
            aVar.u(bT1, bundle);
            if (zEquals) {
                return;
            }
            aVar.j();
        }
    }

    @Override // W0.i
    public double h(double d10) {
        W0.p pVar = (W0.p) this.f8282a;
        return d10 >= pVar.f24724e ? Math.pow((pVar.f24721b * d10) + pVar.f24722c, pVar.f24720a) + pVar.f24725f : (pVar.f24723d * d10) + pVar.f24726g;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onSeekBackIncrementChanged(((m4) this.f8282a).f8792C);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$11((LibraryMainContentEpoxyController) this.f8282a, (C3613k0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
