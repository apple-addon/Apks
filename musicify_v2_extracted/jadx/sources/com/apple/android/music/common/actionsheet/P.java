package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.S0;
import com.apple.android.music.model.BaseCollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f40838c;

    public /* synthetic */ P(Object obj, int i10, Object obj2) {
        this.f40836a = i10;
        this.f40837b = obj;
        this.f40838c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40836a) {
            case 0:
                PlaylistSortViewController.buildModels$lambda$4$lambda$3$lambda$2$lambda$1((M.a) this.f40837b, (PlaylistSortViewController) this.f40838c, view);
                break;
            default:
                ((S0) this.f40837b).z(0, view, (BaseCollectionItemView) this.f40838c);
                break;
        }
    }
}
