package p196J4;

import android.view.Surface;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C12567l0;
import com.apple.android.music.applecurator.AppleCuratorEpoxyController;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p047C3.InterfaceC0540o;

/* JADX INFO: renamed from: J4.N3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2608N3 implements InterfaceC0540o, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8296a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8297b;

    public /* synthetic */ C2608N3(Object obj, Object obj2) {
        this.f8296a = obj;
        this.f8297b = obj2;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        C2751n4 c2751n4 = (C2751n4) obj;
        BinderC2721i4 binderC2721i4 = (BinderC2721i4) this.f8296a;
        binderC2721i4.f8723g.get().getClass();
        Surface surface = (Surface) this.f8297b;
        if (surface == null) {
            c2751n4.mo4107f0(null);
            binderC2721i4.f8729m = null;
        } else {
            BinderC2721i4.g gVar = new BinderC2721i4.g(surface);
            binderC2721i4.f8729m = gVar;
            c2751n4.mo4107f0(gVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        MediaEntity mediaEntity = (MediaEntity) this.f8297b;
        AppleCuratorEpoxyController.m15227x45fd670b((InterfaceC11585S0) this.f8296a, mediaEntity, (C12567l0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
