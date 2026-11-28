package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import p821q.C21717o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class TintableImageView extends C21717o {

    /* JADX INFO: renamed from: f */
    public static final int[] f43678f = {R.attr.state_darkcolor};

    /* JADX INFO: renamed from: d */
    public ColorStateList f43679d;

    /* JADX INFO: renamed from: e */
    public boolean f43680e;

    public TintableImageView(Context context) {
        super(context);
    }

    @Override // p821q.C21717o, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ColorStateList colorStateList = this.f43679d;
        if (colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        setColorFilter(this.f43679d.getColorForState(getDrawableState(), 0));
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (this.f43680e) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f43678f);
        }
        return iArrOnCreateDrawableState;
    }

    public void setColorFilter(ColorStateList colorStateList) {
        this.f43679d = colorStateList;
        super.setColorFilter(colorStateList.getColorForState(getDrawableState(), 0), PorterDuff.Mode.SRC_ATOP);
    }

    public void setDarkColorState(boolean z10) {
        if (this.f43680e != z10) {
            this.f43680e = z10;
        }
        refreshDrawableState();
    }

    public void setTintColor(int i10) {
        setColorFilter(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{android.R.attr.state_pressed}}, new int[]{i10, getResources().getColor(R.color.gray_4d)}));
    }

    public TintableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38779r, 0, 0);
        this.f43679d = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        ColorStateList colorStateList = this.f43679d;
        if (colorStateList != null) {
            setColorFilter(colorStateList.getColorForState(getDrawableState(), 0));
        }
    }

    public TintableImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38779r, i10, 0);
        this.f43679d = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        ColorStateList colorStateList = this.f43679d;
        if (colorStateList != null) {
            setColorFilter(colorStateList.getColorForState(getDrawableState(), 0));
        }
    }
}
