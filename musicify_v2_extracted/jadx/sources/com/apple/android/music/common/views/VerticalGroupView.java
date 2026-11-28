package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.P0;
import com.apple.android.music.utils.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class VerticalGroupView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42482a;

    public VerticalGroupView(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int height;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                f1.k(childAt, paddingLeft, paddingTop, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                if (childAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                    height = childAt.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    height = childAt.getHeight();
                }
                paddingTop = height + this.f42482a + paddingTop;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        VerticalGroupView verticalGroupView;
        int i13;
        int i14;
        int measuredWidth;
        int measuredHeight;
        int childCount = getChildCount();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            i12 = this.f42482a;
            if (i15 >= childCount) {
                break;
            }
            View childAt = this.getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                if (childAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    verticalGroupView = this;
                    i13 = i10;
                    i14 = i11;
                    verticalGroupView.measureChildWithMargins(childAt, i13, 0, i14, i16);
                } else {
                    verticalGroupView = this;
                    i13 = i10;
                    i14 = i11;
                    verticalGroupView.measureChild(childAt, i13, i14);
                }
                int i18 = f1.f51264a;
                if (childAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                    measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                } else {
                    measuredWidth = childAt.getMeasuredWidth();
                }
                int iMax = Math.max(i17, measuredWidth);
                if (childAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                    measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                } else {
                    measuredHeight = childAt.getMeasuredHeight();
                }
                i17 = iMax;
                i16 = measuredHeight + i12 + i16;
            } else {
                verticalGroupView = this;
                i13 = i10;
                i14 = i11;
            }
            i15++;
            this = verticalGroupView;
            i10 = i13;
            i11 = i14;
        }
        VerticalGroupView verticalGroupView2 = this;
        if (i16 > 0) {
            i16 -= i12;
        }
        verticalGroupView2.setMeasuredDimension(verticalGroupView2.getPaddingRight() + verticalGroupView2.getPaddingLeft() + i17, verticalGroupView2.getPaddingBottom() + verticalGroupView2.getPaddingTop() + i16);
    }

    public VerticalGroupView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VerticalGroupView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38154s, i10, 0);
        this.f42482a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, Math.round(TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics())));
        typedArrayObtainStyledAttributes.recycle();
    }
}
