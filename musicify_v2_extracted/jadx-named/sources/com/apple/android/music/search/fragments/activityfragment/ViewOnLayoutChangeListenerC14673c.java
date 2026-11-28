package com.apple.android.music.search.fragments.activityfragment;

import android.view.View;
import android.view.ViewGroup;
import eightbitlab.com.blurview.BlurView;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC21891B4;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnLayoutChangeListenerC14673c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC21891B4 f50224a;

    public ViewOnLayoutChangeListenerC14673c(AbstractC21891B4 abstractC21891B4) {
        this.f50224a = abstractC21891B4;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        BlurView floatingSearchBarBlur = this.f50224a.f71309a0;
        C19981l.m26524f(floatingSearchBarBlur, "floatingSearchBarBlur");
        ViewGroup.LayoutParams layoutParams = floatingSearchBarBlur.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(view.getPaddingStart());
        marginLayoutParams.setMarginEnd(view.getPaddingEnd());
        floatingSearchBarBlur.setLayoutParams(marginLayoutParams);
    }
}
