package com.apple.android.music.common.actionsheet;

import C9.C1012e;
import android.view.View;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3410b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f40920c;

    public /* synthetic */ ViewOnClickListenerC3410b(Object obj, int i10, Object obj2) {
        this.f40918a = i10;
        this.f40919b = obj;
        this.f40920c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40918a) {
            case 0:
                boolean zIsReady = com.apple.android.medialibrary.library.a.d0() == null ? false : ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady();
                BaseActivity baseActivity = (BaseActivity) this.f40919b;
                if (!zIsReady) {
                    com.apple.android.music.common.r.u0(baseActivity);
                } else {
                    BaseContentItem baseContentItem = (BaseContentItem) this.f40920c;
                    baseContentItem.setInLibrary(false);
                    com.apple.android.music.metrics.b.S(baseActivity, C1012e.i(baseContentItem), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    F9.o.v(baseContentItem, MediaLibrary.f.a(1), 1, true);
                }
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$42((PlaylistPageController) this.f40919b, (Playlist) this.f40920c, view);
                break;
        }
    }
}
