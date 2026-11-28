package p122fb;

import android.view.View;
import com.airbnb.epoxy.r;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f58072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f58073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f58074d;

    public /* synthetic */ b(r rVar, MediaEntity mediaEntity, int i10, int i11) {
        this.f58071a = i11;
        this.f58074d = rVar;
        this.f58072b = mediaEntity;
        this.f58073c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f58071a) {
            case 0:
                SongCreditsEpoxyController.buildCreditArtistSection$lambda$19$lambda$18$lambda$13((SongCreditsEpoxyController) this.f58074d, this.f58072b, this.f58073c, view);
                break;
            default:
                PlaylistPageController.addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$131((PlaylistPageController) this.f58074d, this.f58072b, this.f58073c, view);
                break;
        }
    }
}
