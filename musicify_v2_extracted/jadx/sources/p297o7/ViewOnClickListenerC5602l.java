package p297o7;

import android.content.Context;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.download.controller.a;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: o7.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC5602l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f66988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f66989c;

    public /* synthetic */ ViewOnClickListenerC5602l(Object obj, int i10, Object obj2) {
        this.f66987a = i10;
        this.f66988b = obj;
        this.f66989c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f66987a) {
            case 0:
                AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$13((AlbumPageController) this.f66988b, (Album) this.f66989c, view);
                break;
            default:
                a.d((Context) this.f66988b, (BaseContentItem) this.f66989c, false, 8);
                break;
        }
    }
}
