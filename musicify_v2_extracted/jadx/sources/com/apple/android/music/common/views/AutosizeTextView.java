package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.apple.android.music.P0;
import com.apple.android.music.R;
import com.apple.android.music.utils.C4180w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AutosizeTextView extends CustomTextView {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Spanned f42197W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final C4180w f42198a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f42199b0;

    public AutosizeTextView(Context context) {
        this(context, null, 0);
    }

    @Override // p330q.A, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f42197W);
            C4180w c4180w = this.f42198a0;
            if (zIsEmpty) {
                c4180w.c(this);
            } else if (c4180w.b(this)) {
                this.f42199b0 = true;
                post(new RunnableC3530b(this, 0));
            }
        }
    }

    public void setCompactTextAlternative(String str) {
        if (str == null) {
            str = "";
        }
        this.f42197W = Html.fromHtml(str);
    }

    public void setMaxTextSize(float f10) {
        this.f42198a0.f51458a = f10;
    }

    public void setMinTextSize(float f10) {
        this.f42198a0.f51459b = f10;
    }

    @Override // com.apple.android.music.common.views.CustomTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.f42199b0) {
            super.setText(this.f42197W, bufferType);
        } else {
            super.setText(charSequence, bufferType);
        }
    }

    public AutosizeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutosizeTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42199b0 = false;
        float dimension = context.getResources().getDimension(R.dimen.minimum_font_size);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38138b);
            dimension = typedArrayObtainStyledAttributes.getDimension(1, dimension);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f42198a0 = new C4180w(dimension, getTextSize());
        setLineSpacing(getPaint().descent(), 1.0f);
    }
}
