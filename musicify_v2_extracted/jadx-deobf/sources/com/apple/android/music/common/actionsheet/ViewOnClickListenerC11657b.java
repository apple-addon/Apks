package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import p053C9.C0589e;
import p118F9.C1369o;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11657b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42109a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42110b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42111c;

    public /* synthetic */ ViewOnClickListenerC11657b(Object obj, int i10, Object obj2) {
        this.f42109a = i10;
        this.f42110b = obj;
        this.f42111c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f42109a) {
            case 0:
                boolean zIsReady = C10503a.m15114d0() == null ? false : ((C10503a) C10503a.m15114d0()).isReady();
                BaseActivity baseActivity = (BaseActivity) this.f42110b;
                if (!zIsReady) {
                    C11931r.m16059u0(baseActivity);
                } else {
                    BaseContentItem baseContentItem = (BaseContentItem) this.f42111c;
                    baseContentItem.setInLibrary(false);
                    EnumC13331b.m16912S(baseActivity, C0589e.m1173i(baseContentItem), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    C1369o.m2325v(baseContentItem, MediaLibrary.EnumC10501f.m15109a(1), 1, true);
                }
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$42((PlaylistPageController) this.f42110b, (Playlist) this.f42111c, view);
                break;
        }
    }
}
