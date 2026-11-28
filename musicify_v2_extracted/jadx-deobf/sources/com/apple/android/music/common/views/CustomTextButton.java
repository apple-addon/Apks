package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.Button;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15545b1;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.C15593w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomTextButton extends Button {

    /* JADX INFO: renamed from: a */
    public final C15593w f43431a;

    public CustomTextButton(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            this.f43431a.m19485c(this);
        }
    }

    public void setCustomFont(String str) {
        setTypeface(C15545b1.m19389a(getContext(), str));
    }

    public CustomTextButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomTextButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        float dimension = context.getResources().getDimension(R.dimen.default_min_text_size);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38768g);
            dimension = typedArrayObtainStyledAttributes.getDimension(4, dimension);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f43431a = new C15593w(dimension, getTextSize());
        if (isInEditMode()) {
            return;
        }
        C15566i1.m19448p(this, attributeSet);
    }
}
