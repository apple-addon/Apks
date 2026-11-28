package com.apple.android.music.collection.mediaapi.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import kotlin.jvm.internal.C19981l;
import p105Eh.EnumC1101b;
import p167Hh.C1976i;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10848N1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistFragment f39977a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f39978b;

    public C10848N1(View view, PlaylistFragment playlistFragment) {
        this.f39977a = playlistFragment;
        this.f39978b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        C19981l.m26525g(animation, "animation");
        this.f39977a.f40090L = null;
        this.f39978b.setVisibility(4);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        C19981l.m26525g(animation, "animation");
        PlaylistFragment playlistFragment = this.f39977a;
        C1976i c1976i = playlistFragment.f40094U;
        if (c1976i == null || c1976i.mo318e()) {
            return;
        }
        C1976i c1976i2 = playlistFragment.f40094U;
        if (c1976i2 != null) {
            EnumC1101b.m1809a(c1976i2);
        }
        playlistFragment.f40094U = null;
    }
}
