package com.apple.android.music.settings.fragment;

import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.settings.activity.ManageDownloadedContentActivity;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnClickListenerC14803j implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C14798e f50570a;

    public ViewOnClickListenerC14803j(C14798e c14798e) {
        this.f50570a = c14798e;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActivityC9033t activity = this.f50570a.getActivity();
        if (activity instanceof ManageDownloadedContentActivity) {
            if (activity.m12337M().m12166Q()) {
                int i10 = C14798e.f50542Q;
            } else {
                activity.onBackPressed();
            }
        }
    }
}
