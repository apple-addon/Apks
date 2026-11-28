package com.apple.android.music.common.activity;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC11764J implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerActivity f42417a;

    public ViewOnTouchListenerC11764J(PlayerActivity playerActivity) {
        this.f42417a = playerActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        PlayerActivity playerActivity = this.f42417a;
        if (playerActivity.f42428S0 != PlayerActivity.EnumC11784m.EXPAND_PLAYER) {
            return false;
        }
        playerActivity.m15996i1(PlayerActivity.EnumC11784m.COLLAPSE_PLAYER);
        return true;
    }
}
