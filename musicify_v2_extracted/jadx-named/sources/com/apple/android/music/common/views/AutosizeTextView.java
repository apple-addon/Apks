package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15593w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AutosizeTextView extends CustomTextView {

    /* JADX INFO: renamed from: W */
    public Spanned f43394W;

    /* JADX INFO: renamed from: a0 */
    public final C15593w f43395a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f43396b0;

    public AutosizeTextView(Context context) {
        this(context, null, 0);
    }

    @Override // p821q.C21673A, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f43394W);
            C15593w c15593w = this.f43395a0;
            if (zIsEmpty) {
                c15593w.m19485c(this);
            } else if (c15593w.m19484b(this)) {
                this.f43396b0 = true;
                post(new RunnableC12123b(this, 0));
            }
        }
    }

    public void setCompactTextAlternative(String str) {
        if (str == null) {
            str = "";
        }
        this.f43394W = Html.fromHtml(str);
    }

    public void setMaxTextSize(float f10) {
        this.f43395a0.f52841a = f10;
    }

    public void setMinTextSize(float f10) {
        this.f43395a0.f52842b = f10;
    }

    @Override // com.apple.android.music.common.views.CustomTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.f43396b0) {
            super.setText(this.f43394W, bufferType);
        } else {
            super.setText(charSequence, bufferType);
        }
    }

    public AutosizeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutosizeTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43396b0 = false;
        float dimension = context.getResources().getDimension(R.dimen.minimum_font_size);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38763b);
            dimension = typedArrayObtainStyledAttributes.getDimension(1, dimension);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f43395a0 = new C15593w(dimension, getTextSize());
        setLineSpacing(getPaint().descent(), 1.0f);
    }
}
