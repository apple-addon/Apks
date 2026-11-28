package com.apple.android.music.search.fragments.activityfragment;

import android.view.View;
import android.view.ViewGroup;
import eightbitlab.com.blurview.BlurView;
import kotlin.jvm.internal.l;
import p338q8.B4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B4 f48859a;

    public c(B4 b10) {
        this.f48859a = b10;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        BlurView floatingSearchBarBlur = this.f48859a.f69601a0;
        l.f(floatingSearchBarBlur, "floatingSearchBarBlur");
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
