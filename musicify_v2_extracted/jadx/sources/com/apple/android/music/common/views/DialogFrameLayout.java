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
import com.apple.android.music.utils.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DialogFrameLayout extends FrameLayout implements ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypedValue f42271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedValue f42272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TypedValue f42273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TypedValue f42274d;

    public DialogFrameLayout(Context context) {
        super(context);
        this.f42271a = new TypedValue();
        this.f42272b = new TypedValue();
        this.f42273c = new TypedValue();
        this.f42274d = new TypedValue();
        b(context);
    }

    public final int a(TypedValue typedValue, int i10) {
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

    public final void b(Context context) {
        Resources.Theme themeNewTheme = context.getResources().newTheme();
        themeNewTheme.applyStyle(R.style.AppTheme_Dialog, true);
        themeNewTheme.resolveAttribute(R.attr.windowFixedWidthMajor, this.f42271a, true);
        themeNewTheme.resolveAttribute(R.attr.windowFixedWidthMinor, this.f42272b, true);
        themeNewTheme.resolveAttribute(R.attr.windowFixedHeightMajor, this.f42273c, true);
        themeNewTheme.resolveAttribute(R.attr.windowFixedHeightMinor, this.f42274d, true);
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
        if (f1.j(getContext())) {
            boolean z11 = true;
            boolean z12 = getResources().getConfiguration().orientation == 1;
            TypedValue typedValue = z12 ? this.f42272b : this.f42271a;
            TypedValue typedValue2 = z12 ? this.f42273c : this.f42274d;
            if (typedValue.type == 0 || typedValue2.type == 0) {
                z11 = false;
            } else {
                int iA = a(typedValue, getContext().getResources().getDisplayMetrics().widthPixels);
                int iA2 = a(typedValue2, getContext().getResources().getDisplayMetrics().heightPixels);
                if (getMeasuredWidth() > iA) {
                    i10 = View.MeasureSpec.makeMeasureSpec(iA, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (getMeasuredHeight() > iA2) {
                    i11 = View.MeasureSpec.makeMeasureSpec(iA2, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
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
        this.f42271a = new TypedValue();
        this.f42272b = new TypedValue();
        this.f42273c = new TypedValue();
        this.f42274d = new TypedValue();
        b(context);
    }

    public DialogFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42271a = new TypedValue();
        this.f42272b = new TypedValue();
        this.f42273c = new TypedValue();
        this.f42274d = new TypedValue();
        b(context);
    }
}
