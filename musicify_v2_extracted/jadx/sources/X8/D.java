package X8;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25896d;

    public /* synthetic */ D(Object obj, MediaEntity mediaEntity, int i10, int i11) {
        this.f25893a = i11;
        this.f25896d = obj;
        this.f25894b = mediaEntity;
        this.f25895c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f25893a) {
            case 0:
                kotlin.jvm.internal.l.d(view);
                ((C3492t0) this.f25896d).j(this.f25894b, view, this.f25895c, null);
                break;
            default:
                AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$110((AlbumPageController) this.f25896d, this.f25894b, this.f25895c, view);
                break;
        }
    }
}
