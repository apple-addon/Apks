package com.apple.android.music.player.fragment;

import android.view.MotionEvent;
import android.view.View;
import com.apple.android.music.common.views.VocalAttenuationControl;
import p338q8.eg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46722a;

    public X(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46722a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46722a;
        playerLyricsViewFragment.f46566l0.f71518r0.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 2) {
            return true;
        }
        VocalAttenuationControl vocalAttenuationControl = playerLyricsViewFragment.f46566l0.f71518r0;
        float y10 = motionEvent.getY();
        if (!vocalAttenuationControl.l || !vocalAttenuationControl.isDraggingExpandCollapseComplete) {
            return true;
        }
        Ba.c0 c0Var = new Ba.c0(vocalAttenuationControl, 7);
        float paddingTop = y10 - vocalAttenuationControl.getPaddingTop();
        float f10 = VocalAttenuationControl.f42492f0;
        float f11 = VocalAttenuationControl.f42494h0;
        if (paddingTop > f10) {
            vocalAttenuationControl.setPivotY(vocalAttenuationControl.getPaddingTop() + 0.0f);
            float f12 = f11 + f10;
            if (paddingTop > f12) {
                paddingTop = f12;
            }
            if (f10 <= paddingTop && paddingTop <= f12) {
                c0Var.invoke(Float.valueOf((paddingTop - f10) / (f12 - f10)));
                return true;
            }
            throw new IllegalArgumentException(("number: " + paddingTop + " is not within range [" + f10 + ", " + f12 + "]").toString());
        }
        if (paddingTop >= 0.0f) {
            eg egVar = vocalAttenuationControl.f42506e;
            float radius = egVar.f72270X.getRadius();
            float f13 = VocalAttenuationControl.f42489c0;
            if (radius != f13) {
                egVar.f72270X.setRadius(f13);
            }
            if (vocalAttenuationControl.getScaleX() != 1.0f) {
                vocalAttenuationControl.setScaleX(1.0f);
            }
            if (vocalAttenuationControl.getScaleY() != 1.0f) {
                vocalAttenuationControl.setScaleY(1.0f);
            }
            vocalAttenuationControl.resetPivot();
            return true;
        }
        vocalAttenuationControl.setPivotY(f10 + vocalAttenuationControl.getPaddingTop());
        float fAbs = Math.abs(paddingTop);
        if (fAbs > f11) {
            fAbs = f11;
        }
        if (0.0f <= fAbs && fAbs <= f11) {
            c0Var.invoke(Float.valueOf((fAbs - 0.0f) / (f11 - 0.0f)));
            return true;
        }
        throw new IllegalArgumentException(("number: " + fAbs + " is not within range [0.0, " + f11 + "]").toString());
    }
}
