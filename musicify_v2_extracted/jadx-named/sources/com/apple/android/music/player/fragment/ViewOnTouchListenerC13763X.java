package com.apple.android.music.player.fragment;

import android.view.MotionEvent;
import android.view.View;
import com.apple.android.music.common.views.VocalAttenuationControl;
import p032Ba.C0308c0;
import p829q8.AbstractC22399eg;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC13763X implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47994a;

    public ViewOnTouchListenerC13763X(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47994a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47994a;
        playerLyricsViewFragment.f47837l0.f73226r0.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 2) {
            return true;
        }
        VocalAttenuationControl vocalAttenuationControl = playerLyricsViewFragment.f47837l0.f73226r0;
        float y10 = motionEvent.getY();
        if (!vocalAttenuationControl.f43714l || !vocalAttenuationControl.isDraggingExpandCollapseComplete) {
            return true;
        }
        C0308c0 c0308c0 = new C0308c0(vocalAttenuationControl, 7);
        float paddingTop = y10 - vocalAttenuationControl.getPaddingTop();
        float f10 = VocalAttenuationControl.f43694f0;
        float f11 = VocalAttenuationControl.f43696h0;
        if (paddingTop > f10) {
            vocalAttenuationControl.setPivotY(vocalAttenuationControl.getPaddingTop() + 0.0f);
            float f12 = f11 + f10;
            if (paddingTop > f12) {
                paddingTop = f12;
            }
            if (f10 <= paddingTop && paddingTop <= f12) {
                c0308c0.invoke(Float.valueOf((paddingTop - f10) / (f12 - f10)));
                return true;
            }
            throw new IllegalArgumentException(("number: " + paddingTop + " is not within range [" + f10 + ", " + f12 + "]").toString());
        }
        if (paddingTop >= 0.0f) {
            AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
            float radius = abstractC22399eg.f73978X.getRadius();
            float f13 = VocalAttenuationControl.f43691c0;
            if (radius != f13) {
                abstractC22399eg.f73978X.setRadius(f13);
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
            c0308c0.invoke(Float.valueOf((fAbs - 0.0f) / (f11 - 0.0f)));
            return true;
        }
        throw new IllegalArgumentException(("number: " + fAbs + " is not within range [0.0, " + f11 + "]").toString());
    }
}
