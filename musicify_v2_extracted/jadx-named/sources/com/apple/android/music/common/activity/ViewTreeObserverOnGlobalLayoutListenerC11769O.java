package com.apple.android.music.common.activity;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15557f1;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC11769O implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f42424a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View[] f42425b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ TopNavigationActivity f42426c;

    public ViewTreeObserverOnGlobalLayoutListenerC11769O(TopNavigationActivity topNavigationActivity, View view, View[] viewArr) {
        this.f42426c = topNavigationActivity;
        this.f42424a = view;
        this.f42425b = viewArr;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.f42424a;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        TopNavigationActivity topNavigationActivity = this.f42426c;
        viewTreeObserver.removeOnGlobalLayoutListener(topNavigationActivity.f42492Z0);
        boolean z10 = topNavigationActivity.getResources().getBoolean(R.bool.isrtl);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        if (z10) {
            i10 = C15557f1.m19403g().widthPixels - iArr[0];
        }
        for (View view2 : this.f42425b) {
            View viewFindViewById = view2.findViewById(R.id.offline_banner_text);
            if (viewFindViewById != null) {
                if (z10 && ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin != i10) {
                    ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin = i10;
                } else if (((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).leftMargin != i10) {
                    ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).leftMargin = i10;
                }
                viewFindViewById.requestLayout();
            }
        }
    }
}
