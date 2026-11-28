package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.Button;
import com.apple.android.music.P0;
import com.apple.android.music.R;
import com.apple.android.music.utils.C4180w;
import com.apple.android.music.utils.b1;
import com.apple.android.music.utils.i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomTextButton extends Button {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4180w f42234a;

    public CustomTextButton(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            this.f42234a.c(this);
        }
    }

    public void setCustomFont(String str) {
        setTypeface(b1.a(getContext(), str));
    }

    public CustomTextButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomTextButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        float dimension = context.getResources().getDimension(R.dimen.default_min_text_size);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38143g);
            dimension = typedArrayObtainStyledAttributes.getDimension(4, dimension);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f42234a = new C4180w(dimension, getTextSize());
        if (isInEditMode()) {
            return;
        }
        i1.p(this, attributeSet);
    }
}
