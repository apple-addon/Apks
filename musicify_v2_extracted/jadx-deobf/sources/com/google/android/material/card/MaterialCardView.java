package com.google.android.material.card;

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
import p037Bf.C0385g;
import p037Bf.C0388j;
import p037Bf.InterfaceC0392n;
import p041Bj.C0433a;
import p111F2.C1236a;
import p186If.C2395a;
import p279N5.C3874b0;
import p472We.C7477a;
import p644ff.C18464c;
import p742l2.C20117a;
import p855rf.C22984x;
import p956xf.C25116c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialCardView extends CardView implements Checkable, InterfaceC0392n {

    /* JADX INFO: renamed from: h */
    public final C18464c f55943h;

    /* JADX INFO: renamed from: j */
    public final boolean f55944j;

    /* JADX INFO: renamed from: k */
    public boolean f55945k;

    /* JADX INFO: renamed from: l */
    public boolean f55946l;

    /* JADX INFO: renamed from: x */
    public static final int[] f55941x = {R.attr.state_checkable};

    /* JADX INFO: renamed from: y */
    public static final int[] f55942y = {R.attr.state_checked};

    /* JADX INFO: renamed from: H */
    public static final int[] f55940H = {com.apple.android.music.R.attr.state_dragged};

    /* JADX INFO: renamed from: com.google.android.material.card.MaterialCardView$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17572a {
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f55943h.f59669c.getBounds());
        return rectF;
    }

    /* JADX INFO: renamed from: f */
    public final void m22271f() {
        C18464c c18464c = this.f55943h;
        RippleDrawable rippleDrawable = c18464c.f59681o;
        if (rippleDrawable != null) {
            Rect bounds = rippleDrawable.getBounds();
            int i10 = bounds.bottom;
            c18464c.f59681o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            c18464c.f59681o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f55943h.f59669c.f1299a.f1315c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f55943h.f59670d.f1299a.f1315c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f55943h.f59676j;
    }

    public int getCheckedIconGravity() {
        return this.f55943h.f59673g;
    }

    public int getCheckedIconMargin() {
        return this.f55943h.f59671e;
    }

    public int getCheckedIconSize() {
        return this.f55943h.f59672f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f55943h.f59678l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f55943h.f59668b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f55943h.f59668b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f55943h.f59668b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f55943h.f59668b.top;
    }

    public float getProgress() {
        return this.f55943h.f59669c.f1299a.f1321i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f55943h.f59669c.m663i();
    }

    public ColorStateList getRippleColor() {
        return this.f55943h.f59677k;
    }

    @Override // p037Bf.InterfaceC0392n
    public C0388j getShapeAppearanceModel() {
        return this.f55943h.f59679m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f55943h.f59680n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f55943h.f59680n;
    }

    public int getStrokeWidth() {
        return this.f55943h.f59674h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f55945k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C18464c c18464c = this.f55943h;
        c18464c.m24607k();
        C3874b0.m5966k(this, c18464c.f59669c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        C18464c c18464c = this.f55943h;
        if (c18464c != null && c18464c.f59685s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f55941x);
        }
        if (this.f55945k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f55942y);
        }
        if (this.f55946l) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f55940H);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f55945k);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        C18464c c18464c = this.f55943h;
        accessibilityNodeInfo.setCheckable(c18464c != null && c18464c.f59685s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f55945k);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f55943h.m24601e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f55944j) {
            C18464c c18464c = this.f55943h;
            if (!c18464c.f59684r) {
                c18464c.f59684r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f55943h.f59669c.m667m(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        C18464c c18464c = this.f55943h;
        c18464c.f59669c.m666l(c18464c.f59667a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        C0385g c0385g = this.f55943h.f59670d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c0385g.m667m(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f55943h.f59685s = z10;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f55945k != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f55943h.m24603g(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        C18464c c18464c = this.f55943h;
        if (c18464c.f59673g != i10) {
            c18464c.f59673g = i10;
            MaterialCardView materialCardView = c18464c.f59667a;
            c18464c.m24601e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i10) {
        this.f55943h.f59671e = i10;
    }

    public void setCheckedIconMarginResource(int i10) {
        if (i10 != -1) {
            this.f55943h.f59671e = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconResource(int i10) {
        this.f55943h.m24603g(C0433a.m810f(getContext(), i10));
    }

    public void setCheckedIconSize(int i10) {
        this.f55943h.f59672f = i10;
    }

    public void setCheckedIconSizeResource(int i10) {
        if (i10 != 0) {
            this.f55943h.f59672f = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C18464c c18464c = this.f55943h;
        c18464c.f59678l = colorStateList;
        Drawable drawable = c18464c.f59676j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        C18464c c18464c = this.f55943h;
        if (c18464c != null) {
            c18464c.m24607k();
        }
    }

    public void setDragged(boolean z10) {
        if (this.f55946l != z10) {
            this.f55946l = z10;
            refreshDrawableState();
            m22271f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f55943h.m24609m();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        C18464c c18464c = this.f55943h;
        c18464c.m24609m();
        c18464c.m24608l();
    }

    public void setProgress(float f10) {
        C18464c c18464c = this.f55943h;
        c18464c.f59669c.m668n(f10);
        C0385g c0385g = c18464c.f59670d;
        if (c0385g != null) {
            c0385g.m668n(f10);
        }
        C0385g c0385g2 = c18464c.f59683q;
        if (c0385g2 != null) {
            c0385g2.m668n(f10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        C18464c c18464c = this.f55943h;
        C0388j.a aVarM682g = c18464c.f59679m.m682g();
        aVarM682g.m685c(f10);
        c18464c.m24604h(aVarM682g.m684a());
        c18464c.f59675i.invalidateSelf();
        if (c18464c.m24605i()) {
            c18464c.m24608l();
        } else if (c18464c.f59667a.getPreventCornerOverlap()) {
            C0385g c0385g = c18464c.f59669c;
            if (!c0385g.f1299a.f1313a.m681f(c0385g.m661g())) {
                c18464c.m24608l();
            }
        }
        if (c18464c.m24605i()) {
            c18464c.m24609m();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C18464c c18464c = this.f55943h;
        c18464c.f59677k = colorStateList;
        RippleDrawable rippleDrawable = c18464c.f59681o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        ColorStateList colorStateListM26662b = C20117a.m26662b(getContext(), i10);
        C18464c c18464c = this.f55943h;
        c18464c.f59677k = colorStateListM26662b;
        RippleDrawable rippleDrawable = c18464c.f59681o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListM26662b);
        }
    }

    @Override // p037Bf.InterfaceC0392n
    public void setShapeAppearanceModel(C0388j c0388j) {
        setClipToOutline(c0388j.m681f(getBoundsAsRectF()));
        this.f55943h.m24604h(c0388j);
    }

    public void setStrokeColor(int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeWidth(int i10) {
        C18464c c18464c = this.f55943h;
        if (i10 != c18464c.f59674h) {
            c18464c.f59674h = i10;
            C0385g c0385g = c18464c.f59670d;
            ColorStateList colorStateList = c18464c.f59680n;
            c0385g.f1299a.f1322j = i10;
            c0385g.invalidateSelf();
            c0385g.m672r(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        C18464c c18464c = this.f55943h;
        c18464c.m24609m();
        c18464c.m24608l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        C18464c c18464c = this.f55943h;
        if (c18464c != null && c18464c.f59685s && isEnabled()) {
            this.f55945k = !this.f55945k;
            refreshDrawableState();
            m22271f();
            c18464c.m24602f(this.f55945k, true);
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.materialCardViewStyle);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        C18464c c18464c = this.f55943h;
        if (c18464c.f59680n != colorStateList) {
            c18464c.f59680n = colorStateList;
            C0385g c0385g = c18464c.f59670d;
            c0385g.f1299a.f1322j = c18464c.f59674h;
            c0385g.invalidateSelf();
            c0385g.m672r(colorStateList);
        }
        invalidate();
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_CardView), attributeSet, i10);
        this.f55945k = false;
        this.f55946l = false;
        this.f55944j = true;
        TypedArray typedArrayM29318d = C22984x.m29318d(getContext(), attributeSet, C7477a.f25342C, i10, com.apple.android.music.R.style.Widget_MaterialComponents_CardView, new int[0]);
        C18464c c18464c = new C18464c(this, attributeSet, i10);
        this.f55943h = c18464c;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        C0385g c0385g = c18464c.f59669c;
        c0385g.m667m(cardBackgroundColor);
        c18464c.f59668b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c18464c.m24608l();
        MaterialCardView materialCardView = c18464c.f59667a;
        ColorStateList colorStateListM31232a = C25116c.m31232a(materialCardView.getContext(), typedArrayM29318d, 11);
        c18464c.f59680n = colorStateListM31232a;
        if (colorStateListM31232a == null) {
            c18464c.f59680n = ColorStateList.valueOf(-1);
        }
        c18464c.f59674h = typedArrayM29318d.getDimensionPixelSize(12, 0);
        boolean z10 = typedArrayM29318d.getBoolean(0, false);
        c18464c.f59685s = z10;
        materialCardView.setLongClickable(z10);
        c18464c.f59678l = C25116c.m31232a(materialCardView.getContext(), typedArrayM29318d, 6);
        c18464c.m24603g(C25116c.m31235d(materialCardView.getContext(), typedArrayM29318d, 2));
        c18464c.f59672f = typedArrayM29318d.getDimensionPixelSize(5, 0);
        c18464c.f59671e = typedArrayM29318d.getDimensionPixelSize(4, 0);
        c18464c.f59673g = typedArrayM29318d.getInteger(3, 8388661);
        ColorStateList colorStateListM31232a2 = C25116c.m31232a(materialCardView.getContext(), typedArrayM29318d, 7);
        c18464c.f59677k = colorStateListM31232a2;
        if (colorStateListM31232a2 == null) {
            c18464c.f59677k = ColorStateList.valueOf(C1236a.m2155g(materialCardView, com.apple.android.music.R.attr.colorControlHighlight));
        }
        ColorStateList colorStateListM31232a3 = C25116c.m31232a(materialCardView.getContext(), typedArrayM29318d, 1);
        C0385g c0385g2 = c18464c.f59670d;
        c0385g2.m667m(colorStateListM31232a3 == null ? ColorStateList.valueOf(0) : colorStateListM31232a3);
        RippleDrawable rippleDrawable = c18464c.f59681o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(c18464c.f59677k);
        }
        c0385g.m666l(materialCardView.getCardElevation());
        float f10 = c18464c.f59674h;
        ColorStateList colorStateList = c18464c.f59680n;
        c0385g2.f1299a.f1322j = f10;
        c0385g2.invalidateSelf();
        c0385g2.m672r(colorStateList);
        materialCardView.setBackgroundInternal(c18464c.m24600d(c0385g));
        Drawable drawableM24599c = c18464c.m24606j() ? c18464c.m24599c() : c0385g2;
        c18464c.f59675i = drawableM24599c;
        materialCardView.setForeground(c18464c.m24600d(drawableM24599c));
        typedArrayM29318d.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        this.f55943h.f59669c.m667m(ColorStateList.valueOf(i10));
    }

    public void setOnCheckedChangeListener(InterfaceC17572a interfaceC17572a) {
    }
}
