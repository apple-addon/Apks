package D9;

import J4.A1;
import J4.C1377b2;
import J4.C1452q2;
import J4.G2;
import J4.U1;
import J4.Y1;
import J4.i4;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.profiles.BaseProfileEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Dh.e, i4.f, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2820b;

    public /* synthetic */ m(Object obj, Object obj2) {
        this.f2819a = obj;
        this.f2820b = obj2;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f2819a;
        removeOfflineAvailableMLAction.a();
        removeOfflineAvailableMLAction.q(removeOfflineAvailableMLAction.f45406g, "RemoveOfflineAvailableMLAction clearItemDownloadState threw for entity with type " + ((M6.d) this.f2820b).c() + ": " + ((Throwable) obj).getMessage());
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        C1377b2 c1377b2 = (C1377b2) g10;
        C1452q2.e eVarZ = c1377b2.z(eVar);
        Zf.q qVarR = c1377b2.f8440H.r((A1.a) this.f2820b, c1377b2.f8439G, eVarZ, (String) this.f2819a);
        qVarR.o(new Y1(c1377b2, qVarR, eVar), new U1(c1377b2));
        return qVarR;
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f2820b;
        BaseProfileEpoxyController.addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$15((String) this.f2819a, baseProfileEpoxyController, (p054c8.a) abstractC3245w, (AbsolutePeekCarousel) obj, i10);
    }
}
