package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3326v implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39306b;

    public /* synthetic */ ViewOnClickListenerC3326v(Object obj, int i10) {
        this.f39305a = i10;
        this.f39306b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39305a) {
            case 0:
                CollaboratorsEpoxyController.buildModels$lambda$6$lambda$5$lambda$4$lambda$0((MediaEntity) this.f39306b, view);
                break;
            default:
                ((MainContentActivity) this.f39306b).A0(54);
                break;
        }
    }
}
