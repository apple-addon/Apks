package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements android.view.View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41225a;

    public J(com.apple.android.music.common.activity.PlayerActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f41225a = r1
            return
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r1, android.view.MotionEvent r2) {
            r0 = this;
            com.apple.android.music.common.activity.PlayerActivity r0 = r0.f41225a
            com.apple.android.music.common.activity.PlayerActivity$m r1 = r0.f41236S0
            com.apple.android.music.common.activity.PlayerActivity$m r2 = com.apple.android.music.common.activity.PlayerActivity.m.EXPAND_PLAYER
            if (r1 != r2) goto Lf
            com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.COLLAPSE_PLAYER
            r0.i1(r1)
            r0 = 1
            return r0
        Lf:
            r0 = 0
            return r0
    }
}
