package com.apple.android.music.commerce.fragments;

import android.view.View;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.utils.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f40235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WelcomeUpsellFragment f40236b;

    public c0(View view, WelcomeUpsellFragment welcomeUpsellFragment) {
        this.f40235a = view;
        this.f40236b = welcomeUpsellFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view2 = this.f40235a;
        view2.removeOnLayoutChangeListener(this);
        int i18 = ((i13 - i11) * 100) / f1.g().heightPixels;
        WelcomeUpsellFragment welcomeUpsellFragment = this.f40236b;
        String str = welcomeUpsellFragment.f40184H;
        if (i18 < 25) {
            view2.setVisibility(8);
            CustomTextView customTextView = welcomeUpsellFragment.f40192j;
            if (customTextView != null) {
                customTextView.setTextColor(view2.getContext().getColor(R.color.color_primary));
            }
            ImageView imageView = welcomeUpsellFragment.f40195y;
            if (imageView != null) {
                imageView.setImageDrawable(view2.getContext().getDrawable(R.drawable.ic_upsell_close));
            }
        }
    }
}
