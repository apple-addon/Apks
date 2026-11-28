package com.apple.android.music.player.fragment;

import android.view.View;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3896b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3902e f46728a;

    public ViewOnClickListenerC3896b(AbstractC3902e abstractC3902e) {
        this.f46728a = abstractC3902e;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC3902e abstractC3902e = this.f46728a;
        if (abstractC3902e.S1().getVisibility() != 0) {
            abstractC3902e.N1(0, new int[0]);
            abstractC3902e.a2();
        }
    }
}
