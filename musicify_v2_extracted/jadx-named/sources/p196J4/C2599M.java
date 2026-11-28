package p196J4;

import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10532A0;
import com.apple.android.music.C10560F0;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2599M implements C2694e1.c, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8273a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8274b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8275c;

    public /* synthetic */ C2599M(Object obj, int i10, Object obj2) {
        this.f8273a = i10;
        this.f8274b = obj;
        this.f8275c = obj2;
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        C2694e1 c2694e1 = (C2694e1) this.f8274b;
        interfaceC2770r.mo4433f3(c2694e1.f8594c, i10, ((C25744w) this.f8275c).m32162d(c2694e1.m4354x0(), true), true);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        switch (this.f8273a) {
            case 1:
                ManageCollabEpoxyController.buildModels$lambda$5$lambda$4((Playlist) this.f8274b, (ManageCollabEpoxyController) this.f8275c, (C10532A0) abstractC10469w, (AbstractC10432l.a) obj, i10);
                break;
            default:
                BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f8275c;
                BaseProfileEpoxyController.addViewHeader$lambda$13$lambda$9((String) this.f8274b, baseProfileEpoxyController, (C10560F0) abstractC10469w, (AbstractC10432l.a) obj, i10);
                break;
        }
    }
}
