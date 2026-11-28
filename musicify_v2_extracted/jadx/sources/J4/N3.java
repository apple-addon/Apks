package J4;

import C3.InterfaceC0997o;
import android.view.Surface;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3616l0;
import com.apple.android.music.applecurator.AppleCuratorEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N3 implements InterfaceC0997o, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8204b;

    public /* synthetic */ N3(Object obj, Object obj2) {
        this.f8203a = obj;
        this.f8204b = obj2;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        n4 n4Var = (n4) obj;
        i4 i4Var = (i4) this.f8203a;
        i4Var.f8625g.get().getClass();
        Surface surface = (Surface) this.f8204b;
        if (surface == null) {
            n4Var.f0(null);
            i4Var.f8630m = null;
        } else {
            i4.g gVar = new i4.g(surface);
            i4Var.f8630m = gVar;
            n4Var.f0(gVar);
        }
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        MediaEntity mediaEntity = (MediaEntity) this.f8204b;
        AppleCuratorEpoxyController.buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8((com.apple.android.music.common.S0) this.f8203a, mediaEntity, (C3616l0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
