package p196J4;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C14178q1;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import p010Aa.C0095a;
import p047C3.C0549w;
import p452Ve.InterfaceC7197g;
import p987z3.C25703D;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2724j1 implements C0549w.a, InterfaceC7197g, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8742a;

    public /* synthetic */ C2724j1(Object obj) {
        this.f8742a = obj;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onPlayerErrorChanged((C25703D) this.f8742a);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        PlaylistPageController.addFooterModel$lambda$111$lambda$110((PlaylistPageController) this.f8742a, (C14178q1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        ((C0095a) this.f8742a).invoke(obj);
    }
}
