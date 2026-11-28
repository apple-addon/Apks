package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15564i;
import p024B2.C0226f;
import p907v2.C23636b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Monogram extends FrameLayout {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f43588f = 0;

    /* JADX INFO: renamed from: a */
    public final CustomTextView f43589a;

    /* JADX INFO: renamed from: b */
    public final CircleView f43590b;

    /* JADX INFO: renamed from: c */
    public final int f43591c;

    /* JADX INFO: renamed from: d */
    public final int f43592d;

    /* JADX INFO: renamed from: e */
    public final boolean f43593e;

    public Monogram(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m16167a(String str) {
        String strM19423f = C15564i.m19423f(str);
        String upperCase = strM19423f.length() > 2 ? strM19423f.substring(0, 2).toUpperCase() : strM19423f.toUpperCase();
        if (this.f43593e) {
            CustomTextView customTextView = this.f43589a;
            customTextView.setTextFuture(C23636b.m29979a(upperCase, C0226f.m469a(customTextView)));
        } else {
            this.f43589a.setText(upperCase);
        }
        this.f43589a.setVisibility(0);
        if (this.f43592d != 0) {
            this.f43590b.setVisibility(0);
        }
    }

    public String getText() {
        return this.f43589a.getText().toString();
    }

    public void setInitialsSize(float f10) {
        this.f43589a.setTextSize(0, f10);
    }

    public void setUserName(String str) {
        if (str != null) {
            m16167a(str);
        }
    }

    public Monogram(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setUserName(CharSequence charSequence) {
        if (charSequence != null) {
            m16167a(charSequence.toString());
        }
    }

    public Monogram(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(getContext()).inflate(R.layout.view_monograms, (ViewGroup) this, true);
        this.f43589a = (CustomTextView) findViewById(R.id.header_user_no_photo_text);
        this.f43590b = (CircleView) findViewById(R.id.header_user_no_photo_back);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38773l);
            this.f43593e = typedArrayObtainStyledAttributes.getBoolean(5, false);
            this.f43591c = typedArrayObtainStyledAttributes.getColor(4, context.getResources().getColor(R.color.white));
            this.f43592d = typedArrayObtainStyledAttributes.getColor(0, 0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, getContext().getResources().getDimensionPixelSize(R.dimen.default_monogram_radius));
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, getContext().getResources().getDimensionPixelSize(R.dimen.default_monogram_text_size));
            typedArrayObtainStyledAttributes.recycle();
            this.f43589a.setTextColor(this.f43591c);
            this.f43589a.setTextSize(0, dimensionPixelSize3);
            int i11 = this.f43592d;
            if (i11 != 0) {
                this.f43590b.setColor(i11);
                this.f43590b.setRadius(dimensionPixelSize2);
                this.f43590b.setStroke(dimensionPixelSize);
                return;
            }
            this.f43590b.setVisibility(8);
        }
    }
}
