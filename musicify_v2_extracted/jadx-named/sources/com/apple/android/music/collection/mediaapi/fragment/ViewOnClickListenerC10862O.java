package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import p262M9.C3671p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC10862O implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39996a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39997b;

    public /* synthetic */ ViewOnClickListenerC10862O(Object obj, int i10) {
        this.f39996a = i10;
        this.f39997b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f39997b;
        switch (this.f39996a) {
            case 0:
                ManageCollabEpoxyController.buildModels$lambda$5$lambda$4$lambda$3$lambda$1((ManageCollabEpoxyController) obj, view);
                break;
            default:
                C3671p.m5687d((ActivityC9033t) obj, R.id.settings_notifications, null, 4);
                break;
        }
    }
}
