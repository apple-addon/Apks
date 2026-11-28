package J3;

import C3.C1004w;
import R3.C1869t;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C1;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: J3.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1363u implements C1004w.a, Dh.e, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7973b;

    public /* synthetic */ C1363u(Object obj, Object obj2) {
        this.f7972a = obj;
        this.f7973b = obj2;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.mediaservices.utils.b bVar = (com.apple.android.mediaservices.utils.b) obj;
        if (bVar == null || bVar.b()) {
            return;
        }
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) bVar.a();
        p248lh.b.b().f(new SnackBarEvent(W7.d.c.ADD_TO_PLAYLIST_SONGS, ((CollectionItemView) this.f7973b).getTitle(), lVar.getItemCount() - ((int[]) this.f7972a)[0]));
        lVar.release();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).b((InterfaceC1328b.a) this.f7972a, (C1869t) this.f7973b);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        PlaylistPageController.addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130((PlaylistPageController) this.f7972a, (MediaEntity) this.f7973b, (C1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
