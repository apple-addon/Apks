package p485X8;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: X8.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC7688D implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26242a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f26243b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26244c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f26245d;

    public /* synthetic */ ViewOnClickListenerC7688D(Object obj, MediaEntity mediaEntity, int i10, int i11) {
        this.f26242a = i11;
        this.f26245d = obj;
        this.f26243b = mediaEntity;
        this.f26244c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f26242a) {
            case 0:
                C19981l.m26522d(view);
                ((C11950t0) this.f26245d).mo2719j(this.f26243b, view, this.f26244c, null);
                break;
            default:
                AlbumPageController.m15287x69956975((AlbumPageController) this.f26245d, this.f26243b, this.f26244c, view);
                break;
        }
    }
}
