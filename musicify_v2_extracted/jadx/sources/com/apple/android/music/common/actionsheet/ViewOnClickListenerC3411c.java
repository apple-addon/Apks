package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3411c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f40925c;

    public /* synthetic */ ViewOnClickListenerC3411c(Object obj, int i10, Object obj2) {
        this.f40923a = i10;
        this.f40924b = obj;
        this.f40925c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40923a) {
            case 0:
                BaseActivity baseActivity = (BaseActivity) this.f40924b;
                BaseContentItem baseContentItem = (BaseContentItem) this.f40925c;
                com.apple.android.music.metrics.b.N(baseActivity, baseContentItem);
                F9.o.y(baseActivity, baseContentItem, null);
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$43((PlaylistPageController) this.f40924b, (Playlist) this.f40925c, view);
                break;
        }
    }
}
