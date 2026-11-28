package p640fb;

import android.view.View;
import com.airbnb.epoxy.AbstractC10449r;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;

/* JADX INFO: renamed from: fb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC18439b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f59616a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f59617b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f59618c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC10449r f59619d;

    public /* synthetic */ ViewOnClickListenerC18439b(AbstractC10449r abstractC10449r, MediaEntity mediaEntity, int i10, int i11) {
        this.f59616a = i11;
        this.f59619d = abstractC10449r;
        this.f59617b = mediaEntity;
        this.f59618c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f59616a) {
            case 0:
                SongCreditsEpoxyController.buildCreditArtistSection$lambda$19$lambda$18$lambda$13((SongCreditsEpoxyController) this.f59619d, this.f59617b, this.f59618c, view);
                break;
            default:
                PlaylistPageController.m15363x614ab5f2((PlaylistPageController) this.f59619d, this.f59617b, this.f59618c, view);
                break;
        }
    }
}
