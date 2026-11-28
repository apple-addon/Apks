package com.apple.android.music.player.fragment;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.profiles.C14080b;
import com.google.android.material.card.MaterialCardView;
import kotlin.jvm.internal.C19981l;
import p037Bf.C0384f;
import p445V7.C7048a;
import p829q8.AbstractC22519la;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC13674H0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerSongViewFragment f47722a;

    public ViewOnLayoutChangeListenerC13674H0(PlayerSongViewFragment playerSongViewFragment) {
        this.f47722a = playerSongViewFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        float f10;
        float x10;
        view.removeOnLayoutChangeListener(this);
        PlayerSongViewFragment playerSongViewFragment = this.f47722a;
        AbstractC22519la abstractC22519la = playerSongViewFragment.f47962b0;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        MaterialCardView bubbleTipCard = abstractC22519la.f74590c0.f72677X;
        C19981l.m26524f(bubbleTipCard, "bubbleTipCard");
        C0384f c0384f = bubbleTipCard.getShapeAppearanceModel().f1343k;
        C19981l.m26524f(c0384f, "getBottomEdge(...)");
        boolean z10 = c0384f instanceof C7048a;
        if (z10) {
            f10 = ((C7048a) c0384f).f23817b;
        } else {
            f10 = c0384f instanceof C14080b ? ((C14080b) c0384f).f48987a : 0.0f;
        }
        String str = PlayerSongViewFragment.f47959t0;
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
                AbstractC22519la abstractC22519la2 = playerSongViewFragment.f47962b0;
                if (abstractC22519la2 == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                x10 = (abstractC22519la2.f74598k0.getWidth() - (view.getX() + view.getWidth())) + marginEnd;
            }
            float fMo650a = bubbleTipCard.getShapeAppearanceModel().f1339g.mo650a(new RectF());
            AbstractC22519la abstractC22519la3 = playerSongViewFragment.f47962b0;
            if (abstractC22519la3 == null) {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
            int width2 = abstractC22519la3.f74590c0.f72678Y.getWidth();
            AbstractC22519la abstractC22519la4 = playerSongViewFragment.f47962b0;
            if (abstractC22519la4 == null) {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
            float width3 = (x10 - fMo650a) - ((width2 - abstractC22519la4.f74590c0.f72677X.getWidth()) / 2.0f);
            if (z10) {
                ((C7048a) c0384f).f23817b = width3;
            } else if (c0384f instanceof C14080b) {
                ((C14080b) c0384f).f48987a = width3;
            }
            bubbleTipCard.setShapeAppearanceModel(bubbleTipCard.getShapeAppearanceModel());
        }
    }
}
