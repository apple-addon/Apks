package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15557f1;
import com.google.android.exoplayer2.C16311C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DialogFrameLayout extends FrameLayout implements ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: a */
    public final TypedValue f43469a;

    /* JADX INFO: renamed from: b */
    public final TypedValue f43470b;

    /* JADX INFO: renamed from: c */
    public final TypedValue f43471c;

    /* JADX INFO: renamed from: d */
    public final TypedValue f43472d;

    public DialogFrameLayout(Context context) {
        super(context);
        this.f43469a = new TypedValue();
        this.f43470b = new TypedValue();
        this.f43471c = new TypedValue();
        this.f43472d = new TypedValue();
        m16124b(context);
    }

    /* JADX INFO: renamed from: a */
    public final int m16123a(TypedValue typedValue, int i10) {
        float fraction;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        int i11 = typedValue.type;
        if (i11 == 5) {
            fraction = typedValue.getDimension(displayMetrics);
        } else {
            if (i11 != 6) {
                return 0;
            }
            float f10 = i10;
            fraction = typedValue.getFraction(f10, f10);
        }
        return (int) fraction;
    }

    /* JADX INFO: renamed from: b */
    public final void m16124b(Context context) {
        Resources.Theme themeNewTheme = context.getResources().newTheme();
        themeNewTheme.applyStyle(R.style.AppTheme_Dialog, true);
        themeNewTheme.resolveAttribute(R.attr.windowFixedWidthMajor, this.f43469a, true);
        themeNewTheme.resolveAttribute(R.attr.windowFixedWidthMinor, this.f43470b, true);
        themeNewTheme.resolveAttribute(R.attr.windowFixedHeightMajor, this.f43471c, true);
        themeNewTheme.resolveAttribute(R.attr.windowFixedHeightMinor, this.f43472d, true);
        setOnHierarchyChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        int childCount = getChildCount();
        setClickable(childCount != 0);
        if (childCount == 1) {
            try {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    if (viewGroup.getChildAt(i10).getId() == view.getId()) {
                        viewGroup.getChildAt(i10).setImportantForAccessibility(1);
                    } else {
                        viewGroup.getChildAt(i10).setImportantForAccessibility(4);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        int childCount = getChildCount();
        setClickable(childCount != 0);
        if (childCount == 0) {
            try {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    if (viewGroup.getChildAt(i10).getId() == view.getId()) {
                        viewGroup.getChildAt(i10).setImportantForAccessibility(4);
                    } else {
                        viewGroup.getChildAt(i10).setImportantForAccessibility(1);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        super.onMeasure(i10, i11);
        if (C15557f1.m19406j(getContext())) {
            boolean z11 = true;
            boolean z12 = getResources().getConfiguration().orientation == 1;
            TypedValue typedValue = z12 ? this.f43470b : this.f43469a;
            TypedValue typedValue2 = z12 ? this.f43471c : this.f43472d;
            if (typedValue.type == 0 || typedValue2.type == 0) {
                z11 = false;
            } else {
                int iM16123a = m16123a(typedValue, getContext().getResources().getDisplayMetrics().widthPixels);
                int iM16123a2 = m16123a(typedValue2, getContext().getResources().getDisplayMetrics().heightPixels);
                if (getMeasuredWidth() > iM16123a) {
                    i10 = View.MeasureSpec.makeMeasureSpec(iM16123a, C16311C.BUFFER_FLAG_ENCRYPTED);
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (getMeasuredHeight() > iM16123a2) {
                    i11 = View.MeasureSpec.makeMeasureSpec(iM16123a2, C16311C.BUFFER_FLAG_ENCRYPTED);
                } else {
                    z11 = z10;
                }
            }
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.gravity = 17;
                childAt.setLayoutParams(layoutParams);
                if (childAt.getVisibility() != 8 && z11) {
                    measureChild(childAt, i10, i11);
                }
            }
        }
    }

    public DialogFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f43469a = new TypedValue();
        this.f43470b = new TypedValue();
        this.f43471c = new TypedValue();
        this.f43472d = new TypedValue();
        m16124b(context);
    }

    public DialogFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43469a = new TypedValue();
        this.f43470b = new TypedValue();
        this.f43471c = new TypedValue();
        this.f43472d = new TypedValue();
        m16124b(context);
    }
}
