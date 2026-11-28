package com.apple.android.music.settings.fragment;

import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.settings.activity.ManageDownloadedContentActivity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f49202a;

    public j(e eVar) {
        this.f49202a = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActivityC2871t activity = this.f49202a.getActivity();
        if (activity instanceof ManageDownloadedContentActivity) {
            if (activity.M().Q()) {
                int i10 = e.f49175Q;
            } else {
                activity.onBackPressed();
            }
        }
    }
}
