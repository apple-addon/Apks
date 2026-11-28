package J4;

import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements C1391e1.c, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8182c;

    public /* synthetic */ M(Object obj, int i10, Object obj2) {
        this.f8180a = i10;
        this.f8181b = obj;
        this.f8182c = obj2;
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        C1391e1 c1391e1 = (C1391e1) this.f8181b;
        rVar.f3(c1391e1.f8499c, i10, ((C7059w) this.f8182c).d(c1391e1.x0(), true), true);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        switch (this.f8180a) {
            case 1:
                ManageCollabEpoxyController.buildModels$lambda$5$lambda$4((Playlist) this.f8181b, (ManageCollabEpoxyController) this.f8182c, (com.apple.android.music.A0) abstractC3245w, (AbstractC3235l.a) obj, i10);
                break;
            default:
                BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f8182c;
                BaseProfileEpoxyController.addViewHeader$lambda$13$lambda$9((String) this.f8181b, baseProfileEpoxyController, (com.apple.android.music.F0) abstractC3245w, (AbstractC3235l.a) obj, i10);
                break;
        }
    }
}
