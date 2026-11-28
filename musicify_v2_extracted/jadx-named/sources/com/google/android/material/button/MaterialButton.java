package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p037Bf.C0388j;
import p037Bf.InterfaceC0392n;
import p041Bj.C0433a;
import p132G2.AbstractC1485a;
import p186If.C2395a;
import p279N5.C3874b0;
import p472We.C7477a;
import p623ef.C18299a;
import p742l2.C20117a;
import p821q.C21706e;
import p855rf.C22957A;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;
import p977yf.C25397a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialButton extends C21706e implements Checkable, InterfaceC0392n {

    /* JADX INFO: renamed from: T */
    public static final int[] f55904T = {R.attr.state_checkable};

    /* JADX INFO: renamed from: U */
    public static final int[] f55905U = {R.attr.state_checked};

    /* JADX INFO: renamed from: H */
    public int f55906H;

    /* JADX INFO: renamed from: L */
    public boolean f55907L;

    /* JADX INFO: renamed from: M */
    public boolean f55908M;

    /* JADX INFO: renamed from: Q */
    public int f55909Q;

    /* JADX INFO: renamed from: d */
    public final C18299a f55910d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet<InterfaceC17564a> f55911e;

    /* JADX INFO: renamed from: f */
    public InterfaceC17565b f55912f;

    /* JADX INFO: renamed from: g */
    public PorterDuff.Mode f55913g;

    /* JADX INFO: renamed from: h */
    public ColorStateList f55914h;

    /* JADX INFO: renamed from: j */
    public Drawable f55915j;

    /* JADX INFO: renamed from: k */
    public String f55916k;

    /* JADX INFO: renamed from: l */
    public int f55917l;

    /* JADX INFO: renamed from: x */
    public int f55918x;

    /* JADX INFO: renamed from: y */
    public int f55919y;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17564a {
        /* JADX INFO: renamed from: a */
        void m22264a();
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17565b {
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17566c extends AbstractC1485a {
        public static final Parcelable.Creator<C17566c> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public boolean f55920c;

        /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C17566c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C17566c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C17566c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C17566c[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C17566c(parcel, null);
            }
        }

        public C17566c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                C17566c.class.getClassLoader();
            }
            this.f55920c = parcel.readInt() == 1;
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f55920c ? 1 : 0);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22260a() {
        C18299a c18299a = this.f55910d;
        return (c18299a == null || c18299a.f58846o) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final void m22261b() {
        int i10 = this.f55909Q;
        boolean z10 = true;
        if (i10 != 1 && i10 != 2) {
            z10 = false;
        }
        if (z10) {
            setCompoundDrawablesRelative(this.f55915j, null, null, null);
            return;
        }
        if (i10 == 3 || i10 == 4) {
            setCompoundDrawablesRelative(null, null, this.f55915j, null);
        } else if (i10 == 16 || i10 == 32) {
            setCompoundDrawablesRelative(null, this.f55915j, null, null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m22262c(boolean z10) {
        Drawable drawable = this.f55915j;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f55915j = drawableMutate;
            drawableMutate.setTintList(this.f55914h);
            PorterDuff.Mode mode = this.f55913g;
            if (mode != null) {
                this.f55915j.setTintMode(mode);
            }
            int intrinsicWidth = this.f55917l;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f55915j.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f55917l;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f55915j.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f55915j;
            int i10 = this.f55918x;
            int i11 = this.f55919y;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f55915j.setVisible(true, z10);
        }
        if (z10) {
            m22261b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i12 = this.f55909Q;
        if (((i12 == 1 || i12 == 2) && drawable3 != this.f55915j) || (((i12 == 3 || i12 == 4) && drawable5 != this.f55915j) || ((i12 == 16 || i12 == 32) && drawable4 != this.f55915j))) {
            m22261b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m22263d(int i10, int i11) {
        if (this.f55915j == null || getLayout() == null) {
            return;
        }
        int i12 = this.f55909Q;
        if (!(i12 == 1 || i12 == 2) && i12 != 3 && i12 != 4) {
            if (i12 == 16 || i12 == 32) {
                this.f55918x = 0;
                if (i12 == 16) {
                    this.f55919y = 0;
                    m22262c(false);
                    return;
                }
                int intrinsicHeight = this.f55917l;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f55915j.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f55906H) - getPaddingBottom()) / 2);
                if (this.f55919y != iMax) {
                    this.f55919y = iMax;
                    m22262c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f55919y = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i13 = this.f55909Q;
        if (i13 == 1 || i13 == 3 || ((i13 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i13 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f55918x = 0;
            m22262c(false);
            return;
        }
        int intrinsicWidth = this.f55917l;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f55915j.getIntrinsicWidth();
        }
        int textLayoutWidth = i10 - getTextLayoutWidth();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.f55906H) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f55909Q == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f55918x != paddingEnd) {
            this.f55918x = paddingEnd;
            m22262c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.f55916k)) {
            return this.f55916k;
        }
        C18299a c18299a = this.f55910d;
        return ((c18299a == null || !c18299a.f58848q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m22260a()) {
            return this.f55910d.f58838g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f55915j;
    }

    public int getIconGravity() {
        return this.f55909Q;
    }

    public int getIconPadding() {
        return this.f55906H;
    }

    public int getIconSize() {
        return this.f55917l;
    }

    public ColorStateList getIconTint() {
        return this.f55914h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f55913g;
    }

    public int getInsetBottom() {
        return this.f55910d.f58837f;
    }

    public int getInsetTop() {
        return this.f55910d.f58836e;
    }

    public ColorStateList getRippleColor() {
        if (m22260a()) {
            return this.f55910d.f58843l;
        }
        return null;
    }

    @Override // p037Bf.InterfaceC0392n
    public C0388j getShapeAppearanceModel() {
        if (m22260a()) {
            return this.f55910d.f58833b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m22260a()) {
            return this.f55910d.f58842k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m22260a()) {
            return this.f55910d.f58839h;
        }
        return 0;
    }

    @Override // p821q.C21706e
    public ColorStateList getSupportBackgroundTintList() {
        return m22260a() ? this.f55910d.f58841j : super.getSupportBackgroundTintList();
    }

    @Override // p821q.C21706e
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m22260a() ? this.f55910d.f58840i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f55907L;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m22260a()) {
            C3874b0.m5966k(this, this.f55910d.m24324b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        C18299a c18299a = this.f55910d;
        if (c18299a != null && c18299a.f58848q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f55904T);
        }
        if (this.f55907L) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f55905U);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // p821q.C21706e, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f55907L);
    }

    @Override // p821q.C21706e, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        C18299a c18299a = this.f55910d;
        accessibilityNodeInfo.setCheckable(c18299a != null && c18299a.f58848q);
        accessibilityNodeInfo.setChecked(this.f55907L);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // p821q.C21706e, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m22263d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C17566c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C17566c c17566c = (C17566c) parcelable;
        super.onRestoreInstanceState(c17566c.f4562a);
        setChecked(c17566c.f55920c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        C17566c c17566c = new C17566c(super.onSaveInstanceState());
        c17566c.f55920c = this.f55907L;
        return c17566c;
    }

    @Override // p821q.C21706e, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        m22263d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f55910d.f58849r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f55915j != null) {
            if (this.f55915j.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f55916k = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (!m22260a()) {
            super.setBackgroundColor(i10);
            return;
        }
        C18299a c18299a = this.f55910d;
        if (c18299a.m24324b(false) != null) {
            c18299a.m24324b(false).setTint(i10);
        }
    }

    @Override // p821q.C21706e, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m22260a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        C18299a c18299a = this.f55910d;
        c18299a.f58846o = true;
        ColorStateList colorStateList = c18299a.f58841j;
        MaterialButton materialButton = c18299a.f58832a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(c18299a.f58840i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // p821q.C21706e, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? C0433a.m810f(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (m22260a()) {
            this.f55910d.f58848q = z10;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        C18299a c18299a = this.f55910d;
        if (c18299a == null || !c18299a.f58848q || !isEnabled() || this.f55907L == z10) {
            return;
        }
        this.f55907L = z10;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z11 = this.f55907L;
            if (!materialButtonToggleGroup.f55927f) {
                materialButtonToggleGroup.m22266b(getId(), z11);
            }
        }
        if (this.f55908M) {
            return;
        }
        this.f55908M = true;
        Iterator<InterfaceC17564a> it = this.f55911e.iterator();
        while (it.hasNext()) {
            it.next().m22264a();
        }
        this.f55908M = false;
    }

    public void setCornerRadius(int i10) {
        if (m22260a()) {
            C18299a c18299a = this.f55910d;
            if (c18299a.f58847p && c18299a.f58838g == i10) {
                return;
            }
            c18299a.f58838g = i10;
            c18299a.f58847p = true;
            C0388j.a aVarM682g = c18299a.f58833b.m682g();
            aVarM682g.m685c(i10);
            c18299a.m24325c(aVarM682g.m684a());
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (m22260a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (m22260a()) {
            this.f55910d.m24324b(false).m666l(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f55915j != drawable) {
            this.f55915j = drawable;
            m22262c(true);
            m22263d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f55909Q != i10) {
            this.f55909Q = i10;
            m22263d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f55906H != i10) {
            this.f55906H = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? C0433a.m810f(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f55917l != i10) {
            this.f55917l = i10;
            m22262c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f55914h != colorStateList) {
            this.f55914h = colorStateList;
            m22262c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f55913g != mode) {
            this.f55913g = mode;
            m22262c(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(C20117a.m26662b(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        C18299a c18299a = this.f55910d;
        c18299a.m24326d(c18299a.f58836e, i10);
    }

    public void setInsetTop(int i10) {
        C18299a c18299a = this.f55910d;
        c18299a.m24326d(i10, c18299a.f58837f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(InterfaceC17565b interfaceC17565b) {
        this.f55912f = interfaceC17565b;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        InterfaceC17565b interfaceC17565b = this.f55912f;
        if (interfaceC17565b != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m22260a()) {
            C18299a c18299a = this.f55910d;
            if (c18299a.f58843l != colorStateList) {
                c18299a.f58843l = colorStateList;
                MaterialButton materialButton = c18299a.f58832a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(C25397a.m31413c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i10) {
        if (m22260a()) {
            setRippleColor(C20117a.m26662b(getContext(), i10));
        }
    }

    @Override // p037Bf.InterfaceC0392n
    public void setShapeAppearanceModel(C0388j c0388j) {
        if (!m22260a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f55910d.m24325c(c0388j);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (m22260a()) {
            C18299a c18299a = this.f55910d;
            c18299a.f58845n = z10;
            c18299a.m24328f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m22260a()) {
            C18299a c18299a = this.f55910d;
            if (c18299a.f58842k != colorStateList) {
                c18299a.f58842k = colorStateList;
                c18299a.m24328f();
            }
        }
    }

    public void setStrokeColorResource(int i10) {
        if (m22260a()) {
            setStrokeColor(C20117a.m26662b(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (m22260a()) {
            C18299a c18299a = this.f55910d;
            if (c18299a.f58839h != i10) {
                c18299a.f58839h = i10;
                c18299a.m24328f();
            }
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (m22260a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // p821q.C21706e
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!m22260a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        C18299a c18299a = this.f55910d;
        if (c18299a.f58841j != colorStateList) {
            c18299a.f58841j = colorStateList;
            if (c18299a.m24324b(false) != null) {
                c18299a.m24324b(false).setTintList(c18299a.f58841j);
            }
        }
    }

    @Override // p821q.C21706e
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!m22260a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        C18299a c18299a = this.f55910d;
        if (c18299a.f58840i != mode) {
            c18299a.f58840i = mode;
            if (c18299a.m24324b(false) == null || c18299a.f58840i == null) {
                return;
            }
            c18299a.m24324b(false).setTintMode(c18299a.f58840i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        m22263d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f55910d.f58849r = z10;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f55907L);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Button), attributeSet, i10);
        this.f55911e = new LinkedHashSet<>();
        this.f55907L = false;
        this.f55908M = false;
        Context context2 = getContext();
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25391y, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f55906H = typedArrayM29318d.getDimensionPixelSize(12, 0);
        int i11 = typedArrayM29318d.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f55913g = C22957A.m29279e(i11, mode);
        this.f55914h = C25116c.m31232a(getContext(), typedArrayM29318d, 14);
        this.f55915j = C25116c.m31235d(getContext(), typedArrayM29318d, 10);
        this.f55909Q = typedArrayM29318d.getInteger(11, 1);
        this.f55917l = typedArrayM29318d.getDimensionPixelSize(13, 0);
        C18299a c18299a = new C18299a(this, C0388j.m678c(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Button).m684a());
        this.f55910d = c18299a;
        c18299a.f58834c = typedArrayM29318d.getDimensionPixelOffset(1, 0);
        c18299a.f58835d = typedArrayM29318d.getDimensionPixelOffset(2, 0);
        c18299a.f58836e = typedArrayM29318d.getDimensionPixelOffset(3, 0);
        c18299a.f58837f = typedArrayM29318d.getDimensionPixelOffset(4, 0);
        if (typedArrayM29318d.hasValue(8)) {
            int dimensionPixelSize = typedArrayM29318d.getDimensionPixelSize(8, -1);
            c18299a.f58838g = dimensionPixelSize;
            C0388j.a aVarM682g = c18299a.f58833b.m682g();
            aVarM682g.m685c(dimensionPixelSize);
            c18299a.m24325c(aVarM682g.m684a());
            c18299a.f58847p = true;
        }
        c18299a.f58839h = typedArrayM29318d.getDimensionPixelSize(20, 0);
        c18299a.f58840i = C22957A.m29279e(typedArrayM29318d.getInt(7, -1), mode);
        c18299a.f58841j = C25116c.m31232a(getContext(), typedArrayM29318d, 6);
        c18299a.f58842k = C25116c.m31232a(getContext(), typedArrayM29318d, 19);
        c18299a.f58843l = C25116c.m31232a(getContext(), typedArrayM29318d, 16);
        c18299a.f58848q = typedArrayM29318d.getBoolean(5, false);
        c18299a.f58851t = typedArrayM29318d.getDimensionPixelSize(9, 0);
        c18299a.f58849r = typedArrayM29318d.getBoolean(21, true);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayM29318d.hasValue(0)) {
            c18299a.f58846o = true;
            setSupportBackgroundTintList(c18299a.f58841j);
            setSupportBackgroundTintMode(c18299a.f58840i);
        } else {
            c18299a.m24327e();
        }
        setPaddingRelative(paddingStart + c18299a.f58834c, paddingTop + c18299a.f58836e, paddingEnd + c18299a.f58835d, paddingBottom + c18299a.f58837f);
        typedArrayM29318d.recycle();
        setCompoundDrawablePadding(this.f55906H);
        m22262c(this.f55915j != null);
    }
}
