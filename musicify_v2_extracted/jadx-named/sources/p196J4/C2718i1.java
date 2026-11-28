package p196J4;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C12386g0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles.ArtistEpoxyController;
import java.io.Serializable;
import p047C3.C0549w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2718i1 implements C0549w.a, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8718a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Serializable f8719b;

    public /* synthetic */ C2718i1(Serializable serializable, Object obj) {
        this.f8718a = obj;
        this.f8719b = serializable;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onMediaItemTransition(((C2754o1.c) this.f8718a).f8969a.m4517s(), ((Integer) this.f8719b).intValue());
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        ArtistEpoxyController.buildModels$lambda$5$lambda$4((ArtistEpoxyController) this.f8718a, (MediaEntity) this.f8719b, (C12386g0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
