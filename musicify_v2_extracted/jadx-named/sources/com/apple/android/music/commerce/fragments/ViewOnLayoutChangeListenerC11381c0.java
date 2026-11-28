package com.apple.android.music.commerce.fragments;

import android.view.View;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.utils.C15557f1;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC11381c0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f41418a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WelcomeUpsellFragment f41419b;

    public ViewOnLayoutChangeListenerC11381c0(View view, WelcomeUpsellFragment welcomeUpsellFragment) {
        this.f41418a = view;
        this.f41419b = welcomeUpsellFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view2 = this.f41418a;
        view2.removeOnLayoutChangeListener(this);
        int i18 = ((i13 - i11) * 100) / C15557f1.m19403g().heightPixels;
        WelcomeUpsellFragment welcomeUpsellFragment = this.f41419b;
        String str = welcomeUpsellFragment.f41366H;
        if (i18 < 25) {
            view2.setVisibility(8);
            CustomTextView customTextView = welcomeUpsellFragment.f41374j;
            if (customTextView != null) {
                customTextView.setTextColor(view2.getContext().getColor(R.color.color_primary));
            }
            ImageView imageView = welcomeUpsellFragment.f41378y;
            if (imageView != null) {
                imageView.setImageDrawable(view2.getContext().getDrawable(R.drawable.ic_upsell_close));
            }
        }
    }
}
