package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.apple.android.music.P0;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TextViewPicker extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CustomTextView f42475a;

    public TextViewPicker(Context context) {
        this(context, null, 0);
    }

    public void setHint(int i10) {
        setHint(getContext().getString(i10));
    }

    public void setText(int i10) {
        setText(getContext().getString(i10));
    }

    public TextViewPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setHint(String str) {
        this.f42475a.setHint(str);
    }

    public void setText(String str) {
        this.f42475a.setText(str);
    }

    public TextViewPicker(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R.layout.textview_picker, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38152q, i10, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, getResources().getDimension(R.dimen.default_padding));
        typedArrayObtainStyledAttributes.recycle();
        CustomTextView customTextView = (CustomTextView) findViewById(R.id.textview_picker_label);
        this.f42475a = customTextView;
        if (resourceId != 0) {
            customTextView.setHint(resourceId);
        }
        if (resourceId2 != 0) {
            customTextView.setText(resourceId2);
        }
        if (dimension != 0.0f) {
            customTextView.setCompoundDrawablePadding((int) dimension);
        }
    }
}
