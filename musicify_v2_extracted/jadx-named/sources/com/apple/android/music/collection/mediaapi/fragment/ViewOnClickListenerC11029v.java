package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11029v implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40483a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40484b;

    public /* synthetic */ ViewOnClickListenerC11029v(Object obj, int i10) {
        this.f40483a = i10;
        this.f40484b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40483a) {
            case 0:
                CollaboratorsEpoxyController.buildModels$lambda$6$lambda$5$lambda$4$lambda$0((MediaEntity) this.f40484b, view);
                break;
            default:
                ((MainContentActivity) this.f40484b).m15959A0(54);
                break;
        }
    }
}
