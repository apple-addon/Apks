package com.apple.android.music.radio2;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f48204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f48206d;

    public /* synthetic */ o(Object obj, MediaEntity mediaEntity, int i10, int i11) {
        this.f48203a = i11;
        this.f48205c = obj;
        this.f48206d = mediaEntity;
        this.f48204b = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f48203a) {
            case 0:
                kotlin.jvm.internal.l.d(view);
                return ((S0) this.f48205c).q((RadioStation) this.f48206d, view, this.f48204b, null);
            default:
                return AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$111((AlbumPageController) this.f48205c, this.f48206d, this.f48204b, view);
        }
    }
}
