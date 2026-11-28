package p122fb;

import android.view.View;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typed2EpoxyController f58069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f58070c;

    public /* synthetic */ a(Typed2EpoxyController typed2EpoxyController, Object obj, int i10) {
        this.f58068a = i10;
        this.f58069b = typed2EpoxyController;
        this.f58070c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f58068a) {
            case 0:
                SongCreditsEpoxyController.buildLyricsButton$lambda$11$lambda$10((SongCreditsEpoxyController) this.f58069b, (CollectionItemView) this.f58070c, view);
                break;
            default:
                AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$38((AlbumPageController) this.f58069b, (Album) this.f58070c, view);
                break;
        }
    }
}
