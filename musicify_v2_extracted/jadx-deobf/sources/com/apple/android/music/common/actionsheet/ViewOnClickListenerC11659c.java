package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import p118F9.C1369o;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11659c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42114a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42115b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42116c;

    public /* synthetic */ ViewOnClickListenerC11659c(Object obj, int i10, Object obj2) {
        this.f42114a = i10;
        this.f42115b = obj;
        this.f42116c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f42114a) {
            case 0:
                BaseActivity baseActivity = (BaseActivity) this.f42115b;
                BaseContentItem baseContentItem = (BaseContentItem) this.f42116c;
                EnumC13331b.m16907N(baseActivity, baseContentItem);
                C1369o.m2328y(baseActivity, baseContentItem, null);
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$43((PlaylistPageController) this.f42115b, (Playlist) this.f42116c, view);
                break;
        }
    }
}
