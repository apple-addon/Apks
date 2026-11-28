package p640fb;

import android.view.View;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;

/* JADX INFO: renamed from: fb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC18438a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f59613a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Typed2EpoxyController f59614b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f59615c;

    public /* synthetic */ ViewOnClickListenerC18438a(Typed2EpoxyController typed2EpoxyController, Object obj, int i10) {
        this.f59613a = i10;
        this.f59614b = typed2EpoxyController;
        this.f59615c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f59613a) {
            case 0:
                SongCreditsEpoxyController.buildLyricsButton$lambda$11$lambda$10((SongCreditsEpoxyController) this.f59614b, (CollectionItemView) this.f59615c, view);
                break;
            default:
                AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$38((AlbumPageController) this.f59614b, (Album) this.f59615c, view);
                break;
        }
    }
}
