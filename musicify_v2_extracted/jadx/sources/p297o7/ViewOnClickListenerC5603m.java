package p297o7;

import android.content.Context;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.download.controller.a;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: o7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC5603m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f66993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f66994c;

    public /* synthetic */ ViewOnClickListenerC5603m(Object obj, int i10, Object obj2) {
        this.f66992a = i10;
        this.f66993b = obj;
        this.f66994c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f66992a) {
            case 0:
                AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$14((AlbumPageController) this.f66993b, (Album) this.f66994c, view);
                break;
            default:
                a.d((Context) this.f66993b, (BaseContentItem) this.f66994c, true, 8);
                break;
        }
    }
}
