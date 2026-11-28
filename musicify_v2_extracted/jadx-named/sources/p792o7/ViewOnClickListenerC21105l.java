package p792o7;

import android.content.Context;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: o7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC21105l implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68661a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f68662b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f68663c;

    public /* synthetic */ ViewOnClickListenerC21105l(Object obj, int i10, Object obj2) {
        this.f68661a = i10;
        this.f68662b = obj;
        this.f68663c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f68661a) {
            case 0:
                AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$13((AlbumPageController) this.f68662b, (Album) this.f68663c, view);
                break;
            default:
                C12357a.m16308d((Context) this.f68662b, (BaseContentItem) this.f68663c, false, 8);
                break;
        }
    }
}
