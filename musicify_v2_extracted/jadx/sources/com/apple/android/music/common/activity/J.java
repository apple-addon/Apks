package com.apple.android.music.common.activity;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerActivity f41225a;

    public J(PlayerActivity playerActivity) {
        this.f41225a = playerActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        PlayerActivity playerActivity = this.f41225a;
        if (playerActivity.f41236S0 != PlayerActivity.m.EXPAND_PLAYER) {
            return false;
        }
        playerActivity.i1(PlayerActivity.m.COLLAPSE_PLAYER);
        return true;
    }
}
