package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.apple.android.music.P0;
import com.apple.android.music.R;
import com.apple.android.music.utils.C4180w;
import com.apple.android.music.utils.i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomTextToggleButton extends p330q.C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence[] f42235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4180w f42236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f42237f;

    public CustomTextToggleButton(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f42237f) {
            accessibilityNodeInfo.setCheckable(false);
            accessibilityNodeInfo.setClassName(Button.class.getName());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            this.f42236e.c(this);
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            CharSequence textOff = getTextOff();
            CharSequence textOn = getTextOn();
            CharSequence text = getText();
            TextPaint paint = getPaint();
            int paddingRight = getPaddingRight() + getPaddingLeft();
            if (textOff == null || textOn == null) {
                CharSequence[] charSequenceArr = this.f42235d;
                if (charSequenceArr != null) {
                    int i12 = 0;
                    for (CharSequence charSequence : charSequenceArr) {
                        int iMeasureText = (int) paint.measureText(charSequence, 0, charSequence.length());
                        if (iMeasureText > i12) {
                            i12 = iMeasureText;
                        }
                    }
                    i10 = View.MeasureSpec.makeMeasureSpec(paddingRight + i12, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
                } else if (text != null) {
                    i10 = View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) paint.measureText(text, 0, text.length())), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
                }
            } else {
                int iMax = paddingRight + ((int) Math.max(paint.measureText(textOff, 0, textOff.length()), paint.measureText(textOn, 0, textOn.length())));
                if (iMax < size) {
                    i10 = View.MeasureSpec.makeMeasureSpec(iMax, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
                }
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setAccessibilityAnnounceAsBtn(boolean z10) {
        this.f42237f = z10;
    }

    public CustomTextToggleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomTextToggleButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42237f = false;
        float dimension = context.getResources().getDimension(R.dimen.default_min_text_size);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38143g);
            dimension = typedArrayObtainStyledAttributes.getDimension(4, dimension);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, P0.f38142f);
            this.f42235d = typedArrayObtainStyledAttributes2.getTextArray(1);
            this.f42237f = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        this.f42236e = new C4180w(dimension, getTextSize());
        if (isInEditMode()) {
            return;
        }
        i1.p(this, attributeSet);
    }
}
