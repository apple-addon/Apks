package p196J4;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C13381n1;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import p047C3.C0549w;
import p458W0.C7380o;
import p458W0.InterfaceC7374i;
import p902ui.C23539j;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2595L0 implements C0549w.a, InterfaceC7374i, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8262a;

    public /* synthetic */ C2595L0(Object obj) {
        this.f8262a = obj;
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        C7380o c7380o = (C7380o) this.f8262a;
        return c7380o.f25039n.mo8h(C23539j.m29858f(d10, c7380o.f25030e, c7380o.f25031f));
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onAudioSessionIdChanged(((C2745m4) this.f8262a).f8914p);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        ManageCollabEpoxyController.buildModels$lambda$9$lambda$8((ManageCollabEpoxyController) this.f8262a, (C13381n1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
