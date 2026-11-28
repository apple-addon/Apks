package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.C15593w;
import com.google.android.exoplayer2.C16311C;
import p821q.C21675C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomTextToggleButton extends C21675C {

    /* JADX INFO: renamed from: d */
    public final CharSequence[] f43432d;

    /* JADX INFO: renamed from: e */
    public final C15593w f43433e;

    /* JADX INFO: renamed from: f */
    public boolean f43434f;

    public CustomTextToggleButton(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f43434f) {
            accessibilityNodeInfo.setCheckable(false);
            accessibilityNodeInfo.setClassName(Button.class.getName());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            this.f43433e.m19485c(this);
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
                CharSequence[] charSequenceArr = this.f43432d;
                if (charSequenceArr != null) {
                    int i12 = 0;
                    for (CharSequence charSequence : charSequenceArr) {
                        int iMeasureText = (int) paint.measureText(charSequence, 0, charSequence.length());
                        if (iMeasureText > i12) {
                            i12 = iMeasureText;
                        }
                    }
                    i10 = View.MeasureSpec.makeMeasureSpec(paddingRight + i12, C16311C.BUFFER_FLAG_ENCRYPTED);
                } else if (text != null) {
                    i10 = View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) paint.measureText(text, 0, text.length())), C16311C.BUFFER_FLAG_ENCRYPTED);
                }
            } else {
                int iMax = paddingRight + ((int) Math.max(paint.measureText(textOff, 0, textOff.length()), paint.measureText(textOn, 0, textOn.length())));
                if (iMax < size) {
                    i10 = View.MeasureSpec.makeMeasureSpec(iMax, C16311C.BUFFER_FLAG_ENCRYPTED);
                }
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setAccessibilityAnnounceAsBtn(boolean z10) {
        this.f43434f = z10;
    }

    public CustomTextToggleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomTextToggleButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43434f = false;
        float dimension = context.getResources().getDimension(R.dimen.default_min_text_size);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38768g);
            dimension = typedArrayObtainStyledAttributes.getDimension(4, dimension);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C10587P0.f38767f);
            this.f43432d = typedArrayObtainStyledAttributes2.getTextArray(1);
            this.f43434f = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        this.f43433e = new C15593w(dimension, getTextSize());
        if (isInEditMode()) {
            return;
        }
        C15566i1.m19448p(this, attributeSet);
    }
}
