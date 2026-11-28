package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38826b;

    public /* synthetic */ O(Object obj, int i10) {
        this.f38825a = i10;
        this.f38826b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f38826b;
        switch (this.f38825a) {
            case 0:
                ManageCollabEpoxyController.buildModels$lambda$5$lambda$4$lambda$3$lambda$1((ManageCollabEpoxyController) obj, view);
                break;
            default:
                M9.p.d((ActivityC2871t) obj, R.id.settings_notifications, null, 4);
                break;
        }
    }
}
