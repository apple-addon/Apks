package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.model.BaseCollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11631P implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42027b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42028c;

    public /* synthetic */ ViewOnClickListenerC11631P(Object obj, int i10, Object obj2) {
        this.f42026a = i10;
        this.f42027b = obj;
        this.f42028c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f42026a) {
            case 0:
                PlaylistSortViewController.buildModels$lambda$4$lambda$3$lambda$2$lambda$1((C11628M.a) this.f42027b, (PlaylistSortViewController) this.f42028c, view);
                break;
            default:
                ((InterfaceC11585S0) this.f42027b).mo2737z(0, view, (BaseCollectionItemView) this.f42028c);
                break;
        }
    }
}
