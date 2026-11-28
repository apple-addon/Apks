package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.widget.Toolbar;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import nf.C20870a;
import p037Bf.C0385g;
import p186If.C2395a;
import p279N5.C3874b0;
import p472We.C7477a;
import p855rf.C22984x;
import p855rf.C22985y;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: E0 */
    public static final ImageView.ScaleType[] f55742E0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: A0 */
    public boolean f55743A0;

    /* JADX INFO: renamed from: B0 */
    public boolean f55744B0;

    /* JADX INFO: renamed from: C0 */
    public ImageView.ScaleType f55745C0;

    /* JADX INFO: renamed from: D0 */
    public Boolean f55746D0;

    /* JADX INFO: renamed from: z0 */
    public Integer f55747z0;

    public MaterialToolbar(Context context) {
        this(context, null);
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f55745C0;
    }

    public Integer getNavigationIconTint() {
        return this.f55747z0;
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: m */
    public final void mo11334m(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof C8606f;
        if (z10) {
            ((C8606f) menu).m11257y();
        }
        super.mo11334m(i10);
        if (z10) {
            ((C8606f) menu).m11256x();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3874b0.m5967l(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        ImageView imageView2 = null;
        if (this.f55743A0 || this.f55744B0) {
            ArrayList arrayListM29322c = C22985y.m29322c(this, getTitle());
            boolean zIsEmpty = arrayListM29322c.isEmpty();
            C22985y.a aVar = C22985y.f76856a;
            TextView textView = zIsEmpty ? null : (TextView) Collections.min(arrayListM29322c, aVar);
            ArrayList arrayListM29322c2 = C22985y.m29322c(this, getSubtitle());
            TextView textView2 = arrayListM29322c2.isEmpty() ? null : (TextView) Collections.max(arrayListM29322c2, aVar);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i14 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt = getChildAt(i15);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i14 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i14 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f55743A0 && textView != null) {
                    m22209x(textView, pair);
                }
                if (this.f55744B0 && textView2 != null) {
                    m22209x(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                View childAt2 = getChildAt(i16);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f55746D0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f55745C0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C3874b0.m5965j(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f55746D0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f55746D0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f55745C0 != scaleType) {
            this.f55745C0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f55747z0 != null) {
            drawable = drawable.mutate();
            drawable.setTint(this.f55747z0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i10) {
        this.f55747z0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f55744B0 != z10) {
            this.f55744B0 = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.f55743A0 != z10) {
            this.f55743A0 = z10;
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m22209x(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, C16311C.BUFFER_FLAG_ENCRYPTED), textView.getMeasuredHeightAndState());
        }
        textView.layout(i10, textView.getTop(), i11, textView.getBottom());
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListM27437a;
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_MaterialComponents_Toolbar), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25348I, i10, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (typedArrayM29318d.hasValue(2)) {
            setNavigationIconTint(typedArrayM29318d.getColor(2, -1));
        }
        this.f55743A0 = typedArrayM29318d.getBoolean(4, false);
        this.f55744B0 = typedArrayM29318d.getBoolean(3, false);
        int i11 = typedArrayM29318d.getInt(1, -1);
        if (i11 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f55742E0;
            if (i11 < scaleTypeArr.length) {
                this.f55745C0 = scaleTypeArr[i11];
            }
        }
        if (typedArrayM29318d.hasValue(0)) {
            this.f55746D0 = Boolean.valueOf(typedArrayM29318d.getBoolean(0, false));
        }
        typedArrayM29318d.recycle();
        Drawable background = getBackground();
        if (background == null) {
            colorStateListM27437a = ColorStateList.valueOf(0);
        } else {
            colorStateListM27437a = C20870a.m27437a(background);
        }
        if (colorStateListM27437a != null) {
            C0385g c0385g = new C0385g();
            c0385g.m667m(colorStateListM27437a);
            c0385g.m665k(context2);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            c0385g.m666l(C24861E.d.m30935d(this));
            setBackground(c0385g);
        }
    }
}
