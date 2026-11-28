package com.google.android.material.card;

import Bf.g;
import Bf.j;
import Bf.n;
import N5.b0;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import p126ff.c;
import p365rf.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialCardView extends CardView implements Checkable, n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f54490h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f54491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f54492k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f54488x = {R.attr.state_checkable};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f54489y = {R.attr.state_checked};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final int[] f54487H = {com.apple.android.music.R.attr.state_dragged};

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f54490h.f58123c.getBounds());
        return rectF;
    }

    public final void f() {
        c cVar = this.f54490h;
        RippleDrawable rippleDrawable = cVar.f58134o;
        if (rippleDrawable != null) {
            Rect bounds = rippleDrawable.getBounds();
            int i10 = bounds.bottom;
            cVar.f58134o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            cVar.f58134o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f54490h.f58123c.f1316a.f1331c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f54490h.f58124d.f1316a.f1331c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f54490h.f58130j;
    }

    public int getCheckedIconGravity() {
        return this.f54490h.f58127g;
    }

    public int getCheckedIconMargin() {
        return this.f54490h.f58125e;
    }

    public int getCheckedIconSize() {
        return this.f54490h.f58126f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f54490h.l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f54490h.f58122b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f54490h.f58122b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f54490h.f58122b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f54490h.f58122b.top;
    }

    public float getProgress() {
        return this.f54490h.f58123c.f1316a.f1337i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f54490h.f58123c.i();
    }

    public ColorStateList getRippleColor() {
        return this.f54490h.f58131k;
    }

    @Override // Bf.n
    public j getShapeAppearanceModel() {
        return this.f54490h.f58132m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f54490h.f58133n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f54490h.f58133n;
    }

    public int getStrokeWidth() {
        return this.f54490h.f58128h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f54492k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c cVar = this.f54490h;
        cVar.k();
        b0.k(this, cVar.f58123c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        c cVar = this.f54490h;
        if (cVar != null && cVar.f58138s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f54488x);
        }
        if (this.f54492k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f54489y);
        }
        if (this.l) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f54487H);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f54492k);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        c cVar = this.f54490h;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.f58138s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f54492k);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f54490h.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f54491j) {
            c cVar = this.f54490h;
            if (!cVar.f58137r) {
                cVar.f58137r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f54490h.f58123c.m(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        c cVar = this.f54490h;
        cVar.f58123c.l(cVar.f58121a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        g gVar = this.f54490h.f58124d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.m(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f54490h.f58138s = z10;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f54492k != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f54490h.g(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        c cVar = this.f54490h;
        if (cVar.f58127g != i10) {
            cVar.f58127g = i10;
            MaterialCardView materialCardView = cVar.f58121a;
            cVar.e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i10) {
        this.f54490h.f58125e = i10;
    }

    public void setCheckedIconMarginResource(int i10) {
        if (i10 != -1) {
            this.f54490h.f58125e = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconResource(int i10) {
        this.f54490h.g(Bj.a.f(getContext(), i10));
    }

    public void setCheckedIconSize(int i10) {
        this.f54490h.f58126f = i10;
    }

    public void setCheckedIconSizeResource(int i10) {
        if (i10 != 0) {
            this.f54490h.f58126f = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        c cVar = this.f54490h;
        cVar.l = colorStateList;
        Drawable drawable = cVar.f58130j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        c cVar = this.f54490h;
        if (cVar != null) {
            cVar.k();
        }
    }

    public void setDragged(boolean z10) {
        if (this.l != z10) {
            this.l = z10;
            refreshDrawableState();
            f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f54490h.m();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        c cVar = this.f54490h;
        cVar.m();
        cVar.l();
    }

    public void setProgress(float f10) {
        c cVar = this.f54490h;
        cVar.f58123c.n(f10);
        g gVar = cVar.f58124d;
        if (gVar != null) {
            gVar.n(f10);
        }
        g gVar2 = cVar.f58136q;
        if (gVar2 != null) {
            gVar2.n(f10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        c cVar = this.f54490h;
        j.a aVarG = cVar.f58132m.g();
        aVarG.c(f10);
        cVar.h(aVarG.a());
        cVar.f58129i.invalidateSelf();
        if (cVar.i()) {
            cVar.l();
        } else if (cVar.f58121a.getPreventCornerOverlap()) {
            g gVar = cVar.f58123c;
            if (!gVar.f1316a.f1329a.f(gVar.g())) {
                cVar.l();
            }
        }
        if (cVar.i()) {
            cVar.m();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        c cVar = this.f54490h;
        cVar.f58131k = colorStateList;
        RippleDrawable rippleDrawable = cVar.f58134o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        ColorStateList colorStateListB = p235l2.a.b(getContext(), i10);
        c cVar = this.f54490h;
        cVar.f58131k = colorStateListB;
        RippleDrawable rippleDrawable = cVar.f58134o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListB);
        }
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(j jVar) {
        setClipToOutline(jVar.f(getBoundsAsRectF()));
        this.f54490h.h(jVar);
    }

    public void setStrokeColor(int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeWidth(int i10) {
        c cVar = this.f54490h;
        if (i10 != cVar.f58128h) {
            cVar.f58128h = i10;
            g gVar = cVar.f58124d;
            ColorStateList colorStateList = cVar.f58133n;
            gVar.f1316a.f1338j = i10;
            gVar.invalidateSelf();
            gVar.r(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        c cVar = this.f54490h;
        cVar.m();
        cVar.l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        c cVar = this.f54490h;
        if (cVar != null && cVar.f58138s && isEnabled()) {
            this.f54492k = !this.f54492k;
            refreshDrawableState();
            f();
            cVar.f(this.f54492k, true);
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.materialCardViewStyle);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        c cVar = this.f54490h;
        if (cVar.f58133n != colorStateList) {
            cVar.f58133n = colorStateList;
            g gVar = cVar.f58124d;
            gVar.f1316a.f1338j = cVar.f58128h;
            gVar.invalidateSelf();
            gVar.r(colorStateList);
        }
        invalidate();
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_CardView), attributeSet, i10);
        this.f54492k = false;
        this.l = false;
        this.f54491j = true;
        TypedArray typedArrayD = x.d(getContext(), attributeSet, We.a.f25007C, i10, com.apple.android.music.R.style.Widget_MaterialComponents_CardView, new int[0]);
        c cVar = new c(this, attributeSet, i10);
        this.f54490h = cVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        g gVar = cVar.f58123c;
        gVar.m(cardBackgroundColor);
        cVar.f58122b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        cVar.l();
        MaterialCardView materialCardView = cVar.f58121a;
        ColorStateList colorStateListA = p480xf.c.a(materialCardView.getContext(), typedArrayD, 11);
        cVar.f58133n = colorStateListA;
        if (colorStateListA == null) {
            cVar.f58133n = ColorStateList.valueOf(-1);
        }
        cVar.f58128h = typedArrayD.getDimensionPixelSize(12, 0);
        boolean z10 = typedArrayD.getBoolean(0, false);
        cVar.f58138s = z10;
        materialCardView.setLongClickable(z10);
        cVar.l = p480xf.c.a(materialCardView.getContext(), typedArrayD, 6);
        cVar.g(p480xf.c.d(materialCardView.getContext(), typedArrayD, 2));
        cVar.f58126f = typedArrayD.getDimensionPixelSize(5, 0);
        cVar.f58125e = typedArrayD.getDimensionPixelSize(4, 0);
        cVar.f58127g = typedArrayD.getInteger(3, 8388661);
        ColorStateList colorStateListA2 = p480xf.c.a(materialCardView.getContext(), typedArrayD, 7);
        cVar.f58131k = colorStateListA2;
        if (colorStateListA2 == null) {
            cVar.f58131k = ColorStateList.valueOf(F2.a.g(materialCardView, com.apple.android.music.R.attr.colorControlHighlight));
        }
        ColorStateList colorStateListA3 = p480xf.c.a(materialCardView.getContext(), typedArrayD, 1);
        g gVar2 = cVar.f58124d;
        gVar2.m(colorStateListA3 == null ? ColorStateList.valueOf(0) : colorStateListA3);
        RippleDrawable rippleDrawable = cVar.f58134o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(cVar.f58131k);
        }
        gVar.l(materialCardView.getCardElevation());
        float f10 = cVar.f58128h;
        ColorStateList colorStateList = cVar.f58133n;
        gVar2.f1316a.f1338j = f10;
        gVar2.invalidateSelf();
        gVar2.r(colorStateList);
        materialCardView.setBackgroundInternal(cVar.d(gVar));
        Drawable drawableC = cVar.j() ? cVar.c() : gVar2;
        cVar.f58129i = drawableC;
        materialCardView.setForeground(cVar.d(drawableC));
        typedArrayD.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        this.f54490h.f58123c.m(ColorStateList.valueOf(i10));
    }

    public void setOnCheckedChangeListener(a aVar) {
    }
}
