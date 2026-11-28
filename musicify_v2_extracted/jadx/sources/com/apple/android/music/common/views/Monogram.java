package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.apple.android.music.P0;
import com.apple.android.music.R;
import com.apple.android.music.utils.C4153i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Monogram extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f42389f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CustomTextView f42390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CircleView f42391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f42394e;

    public Monogram(Context context) {
        this(context, null, 0);
    }

    public final void a(String str) {
        String strF = C4153i.f(str);
        String upperCase = strF.length() > 2 ? strF.substring(0, 2).toUpperCase() : strF.toUpperCase();
        if (this.f42394e) {
            CustomTextView customTextView = this.f42390a;
            customTextView.setTextFuture(p430v2.b.a(upperCase, B2.f.a(customTextView)));
        } else {
            this.f42390a.setText(upperCase);
        }
        this.f42390a.setVisibility(0);
        if (this.f42393d != 0) {
            this.f42391b.setVisibility(0);
        }
    }

    public String getText() {
        return this.f42390a.getText().toString();
    }

    public void setInitialsSize(float f10) {
        this.f42390a.setTextSize(0, f10);
    }

    public void setUserName(String str) {
        if (str != null) {
            a(str);
        }
    }

    public Monogram(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setUserName(CharSequence charSequence) {
        if (charSequence != null) {
            a(charSequence.toString());
        }
    }

    public Monogram(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(getContext()).inflate(R.layout.view_monograms, (ViewGroup) this, true);
        this.f42390a = (CustomTextView) findViewById(R.id.header_user_no_photo_text);
        this.f42391b = (CircleView) findViewById(R.id.header_user_no_photo_back);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.l);
            this.f42394e = typedArrayObtainStyledAttributes.getBoolean(5, false);
            this.f42392c = typedArrayObtainStyledAttributes.getColor(4, context.getResources().getColor(R.color.white));
            this.f42393d = typedArrayObtainStyledAttributes.getColor(0, 0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, getContext().getResources().getDimensionPixelSize(R.dimen.default_monogram_radius));
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, getContext().getResources().getDimensionPixelSize(R.dimen.default_monogram_text_size));
            typedArrayObtainStyledAttributes.recycle();
            this.f42390a.setTextColor(this.f42392c);
            this.f42390a.setTextSize(0, dimensionPixelSize3);
            int i11 = this.f42393d;
            if (i11 != 0) {
                this.f42391b.setColor(i11);
                this.f42391b.setRadius(dimensionPixelSize2);
                this.f42391b.setStroke(dimensionPixelSize);
                return;
            }
            this.f42391b.setVisibility(8);
        }
    }
}
