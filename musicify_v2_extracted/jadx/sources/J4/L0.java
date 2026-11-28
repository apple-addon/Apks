package J4;

import C3.C1004w;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements C1004w.a, W0.i, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8169a;

    public /* synthetic */ L0(Object obj) {
        this.f8169a = obj;
    }

    @Override // W0.i
    public double h(double d10) {
        W0.o oVar = (W0.o) this.f8169a;
        return oVar.f24714n.h(p425ui.j.f(d10, oVar.f24706e, oVar.f24707f));
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onAudioSessionIdChanged(((m4) this.f8169a).f8811p);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        ManageCollabEpoxyController.buildModels$lambda$9$lambda$8((ManageCollabEpoxyController) this.f8169a, (com.apple.android.music.n1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
