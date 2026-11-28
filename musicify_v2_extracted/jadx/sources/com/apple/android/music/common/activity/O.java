package com.apple.android.music.common.activity;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.music.R;
import com.apple.android.music.utils.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f41232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View[] f41233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TopNavigationActivity f41234c;

    public O(TopNavigationActivity topNavigationActivity, View view, View[] viewArr) {
        this.f41234c = topNavigationActivity;
        this.f41232a = view;
        this.f41233b = viewArr;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.f41232a;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        TopNavigationActivity topNavigationActivity = this.f41234c;
        viewTreeObserver.removeOnGlobalLayoutListener(topNavigationActivity.f41300Z0);
        boolean z10 = topNavigationActivity.getResources().getBoolean(R.bool.isrtl);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        if (z10) {
            i10 = f1.g().widthPixels - iArr[0];
        }
        for (View view2 : this.f41233b) {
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
