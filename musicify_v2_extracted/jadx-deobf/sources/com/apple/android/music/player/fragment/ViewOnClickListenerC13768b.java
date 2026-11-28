package com.apple.android.music.player.fragment;

import android.view.View;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC13768b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13774e f48000a;

    public ViewOnClickListenerC13768b(AbstractC13774e abstractC13774e) {
        this.f48000a = abstractC13774e;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC13774e abstractC13774e = this.f48000a;
        if (abstractC13774e.mo17330S1().getVisibility() != 0) {
            abstractC13774e.m17432N1(0, new int[0]);
            abstractC13774e.mo17336a2();
        }
    }
}
