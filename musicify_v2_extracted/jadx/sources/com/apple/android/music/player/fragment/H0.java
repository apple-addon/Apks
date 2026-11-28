package com.apple.android.music.player.fragment;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.profiles.C4010b;
import com.google.android.material.card.MaterialCardView;
import p338q8.AbstractC5995la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerSongViewFragment f46451a;

    public H0(PlayerSongViewFragment playerSongViewFragment) {
        this.f46451a = playerSongViewFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        float f10;
        float x10;
        view.removeOnLayoutChangeListener(this);
        PlayerSongViewFragment playerSongViewFragment = this.f46451a;
        AbstractC5995la abstractC5995la = playerSongViewFragment.f46690b0;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        MaterialCardView bubbleTipCard = abstractC5995la.f72882c0.f70969X;
        kotlin.jvm.internal.l.f(bubbleTipCard, "bubbleTipCard");
        Bf.f fVar = bubbleTipCard.getShapeAppearanceModel().f1358k;
        kotlin.jvm.internal.l.f(fVar, "getBottomEdge(...)");
        boolean z10 = fVar instanceof V7.a;
        if (z10) {
            f10 = ((V7.a) fVar).f23513b;
        } else {
            f10 = fVar instanceof C4010b ? ((C4010b) fVar).f47699a : 0.0f;
        }
        String str = PlayerSongViewFragment.f46687t0;
        if (f10 < 0.0f) {
            boolean z11 = view.getResources().getBoolean(R.bool.isrtl);
            float width = (((view.getWidth() - view.getPaddingStart()) - view.getPaddingEnd()) / 2.0f) + view.getPaddingEnd();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            float marginEnd = width + (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd() : 0);
            if (z11) {
                x10 = view.getX() + marginEnd;
                Object parent = view.getParent();
                View view2 = parent instanceof View ? (View) parent : null;
                if (view2 != null) {
                    x10 = ((view2.getWidth() - view2.getPaddingStart()) - view2.getPaddingEnd()) - x10;
                }
            } else {
                AbstractC5995la abstractC5995la2 = playerSongViewFragment.f46690b0;
                if (abstractC5995la2 == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                x10 = (abstractC5995la2.f72890k0.getWidth() - (view.getX() + view.getWidth())) + marginEnd;
            }
            float fA = bubbleTipCard.getShapeAppearanceModel().f1354g.a(new RectF());
            AbstractC5995la abstractC5995la3 = playerSongViewFragment.f46690b0;
            if (abstractC5995la3 == null) {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
            int width2 = abstractC5995la3.f72882c0.f70970Y.getWidth();
            AbstractC5995la abstractC5995la4 = playerSongViewFragment.f46690b0;
            if (abstractC5995la4 == null) {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
            float width3 = (x10 - fA) - ((width2 - abstractC5995la4.f72882c0.f70969X.getWidth()) / 2.0f);
            if (z10) {
                ((V7.a) fVar).f23513b = width3;
            } else if (fVar instanceof C4010b) {
                ((C4010b) fVar).f47699a = width3;
            }
            bubbleTipCard.setShapeAppearanceModel(bubbleTipCard.getShapeAppearanceModel());
        }
    }
}
