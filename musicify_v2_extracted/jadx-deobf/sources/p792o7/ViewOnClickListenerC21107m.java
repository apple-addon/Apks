package p792o7;

import android.content.Context;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: o7.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC21107m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68666a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f68667b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f68668c;

    public /* synthetic */ ViewOnClickListenerC21107m(Object obj, int i10, Object obj2) {
        this.f68666a = i10;
        this.f68667b = obj;
        this.f68668c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f68666a) {
            case 0:
                AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$14((AlbumPageController) this.f68667b, (Album) this.f68668c, view);
                break;
            default:
                C12357a.m16308d((Context) this.f68667b, (BaseContentItem) this.f68668c, true, 8);
                break;
        }
    }
}
