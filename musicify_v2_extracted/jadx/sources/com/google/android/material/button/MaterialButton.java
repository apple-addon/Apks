package com.google.android.material.button;

import Bf.j;
import Bf.n;
import N5.b0;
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
import p330q.C5726e;
import p365rf.A;
import p365rf.x;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialButton extends C5726e implements Checkable, n {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final int[] f54453T = {R.attr.state_checkable};

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final int[] f54454U = {R.attr.state_checked};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f54455H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f54456L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f54457M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54458Q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p105ef.a f54459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet<a> f54460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f54461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f54462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f54463h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f54464j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f54465k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f54466x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f54467y;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends G2.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f54468c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new c[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.f54468c = parcel.readInt() == 1;
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f54468c ? 1 : 0);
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

    public final boolean a() {
        p105ef.a aVar = this.f54459d;
        return (aVar == null || aVar.f57325o) ? false : true;
    }

    public final void b() {
        int i10 = this.f54458Q;
        boolean z10 = true;
        if (i10 != 1 && i10 != 2) {
            z10 = false;
        }
        if (z10) {
            setCompoundDrawablesRelative(this.f54464j, null, null, null);
            return;
        }
        if (i10 == 3 || i10 == 4) {
            setCompoundDrawablesRelative(null, null, this.f54464j, null);
        } else if (i10 == 16 || i10 == 32) {
            setCompoundDrawablesRelative(null, this.f54464j, null, null);
        }
    }

    public final void c(boolean z10) {
        Drawable drawable = this.f54464j;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f54464j = drawableMutate;
            drawableMutate.setTintList(this.f54463h);
            PorterDuff.Mode mode = this.f54462g;
            if (mode != null) {
                this.f54464j.setTintMode(mode);
            }
            int intrinsicWidth = this.l;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f54464j.getIntrinsicWidth();
            }
            int intrinsicHeight = this.l;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f54464j.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f54464j;
            int i10 = this.f54466x;
            int i11 = this.f54467y;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f54464j.setVisible(true, z10);
        }
        if (z10) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i12 = this.f54458Q;
        if (((i12 == 1 || i12 == 2) && drawable3 != this.f54464j) || (((i12 == 3 || i12 == 4) && drawable5 != this.f54464j) || ((i12 == 16 || i12 == 32) && drawable4 != this.f54464j))) {
            b();
        }
    }

    public final void d(int i10, int i11) {
        if (this.f54464j == null || getLayout() == null) {
            return;
        }
        int i12 = this.f54458Q;
        if (!(i12 == 1 || i12 == 2) && i12 != 3 && i12 != 4) {
            if (i12 == 16 || i12 == 32) {
                this.f54466x = 0;
                if (i12 == 16) {
                    this.f54467y = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.l;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f54464j.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f54455H) - getPaddingBottom()) / 2);
                if (this.f54467y != iMax) {
                    this.f54467y = iMax;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f54467y = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i13 = this.f54458Q;
        if (i13 == 1 || i13 == 3 || ((i13 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i13 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f54466x = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.l;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f54464j.getIntrinsicWidth();
        }
        int textLayoutWidth = i10 - getTextLayoutWidth();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.f54455H) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f54458Q == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f54466x != paddingEnd) {
            this.f54466x = paddingEnd;
            c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.f54465k)) {
            return this.f54465k;
        }
        p105ef.a aVar = this.f54459d;
        return ((aVar == null || !aVar.f57327q) ? Button.class : CompoundButton.class).getName();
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
        if (a()) {
            return this.f54459d.f57318g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f54464j;
    }

    public int getIconGravity() {
        return this.f54458Q;
    }

    public int getIconPadding() {
        return this.f54455H;
    }

    public int getIconSize() {
        return this.l;
    }

    public ColorStateList getIconTint() {
        return this.f54463h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f54462g;
    }

    public int getInsetBottom() {
        return this.f54459d.f57317f;
    }

    public int getInsetTop() {
        return this.f54459d.f57316e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f54459d.l;
        }
        return null;
    }

    @Override // Bf.n
    public j getShapeAppearanceModel() {
        if (a()) {
            return this.f54459d.f57313b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f54459d.f57322k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f54459d.f57319h;
        }
        return 0;
    }

    @Override // p330q.C5726e
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.f54459d.f57321j : super.getSupportBackgroundTintList();
    }

    @Override // p330q.C5726e
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.f54459d.f57320i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f54456L;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            b0.k(this, this.f54459d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        p105ef.a aVar = this.f54459d;
        if (aVar != null && aVar.f57327q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f54453T);
        }
        if (this.f54456L) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f54454U);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // p330q.C5726e, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f54456L);
    }

    @Override // p330q.C5726e, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        p105ef.a aVar = this.f54459d;
        accessibilityNodeInfo.setCheckable(aVar != null && aVar.f57327q);
        accessibilityNodeInfo.setChecked(this.f54456L);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // p330q.C5726e, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f4542a);
        setChecked(cVar.f54468c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f54468c = this.f54456L;
        return cVar;
    }

    @Override // p330q.C5726e, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f54459d.f57328r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f54464j != null) {
            if (this.f54464j.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f54465k = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (!a()) {
            super.setBackgroundColor(i10);
            return;
        }
        p105ef.a aVar = this.f54459d;
        if (aVar.b(false) != null) {
            aVar.b(false).setTint(i10);
        }
    }

    @Override // p330q.C5726e, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        p105ef.a aVar = this.f54459d;
        aVar.f57325o = true;
        ColorStateList colorStateList = aVar.f57321j;
        MaterialButton materialButton = aVar.f57312a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(aVar.f57320i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // p330q.C5726e, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? Bj.a.f(getContext(), i10) : null);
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
        if (a()) {
            this.f54459d.f57327q = z10;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        p105ef.a aVar = this.f54459d;
        if (aVar == null || !aVar.f57327q || !isEnabled() || this.f54456L == z10) {
            return;
        }
        this.f54456L = z10;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z11 = this.f54456L;
            if (!materialButtonToggleGroup.f54474f) {
                materialButtonToggleGroup.b(getId(), z11);
            }
        }
        if (this.f54457M) {
            return;
        }
        this.f54457M = true;
        Iterator<a> it = this.f54460e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f54457M = false;
    }

    public void setCornerRadius(int i10) {
        if (a()) {
            p105ef.a aVar = this.f54459d;
            if (aVar.f57326p && aVar.f57318g == i10) {
                return;
            }
            aVar.f57318g = i10;
            aVar.f57326p = true;
            j.a aVarG = aVar.f57313b.g();
            aVarG.c(i10);
            aVar.c(aVarG.a());
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (a()) {
            this.f54459d.b(false).l(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f54464j != drawable) {
            this.f54464j = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f54458Q != i10) {
            this.f54458Q = i10;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f54455H != i10) {
            this.f54455H = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? Bj.a.f(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.l != i10) {
            this.l = i10;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f54463h != colorStateList) {
            this.f54463h = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f54462g != mode) {
            this.f54462g = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(p235l2.a.b(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        p105ef.a aVar = this.f54459d;
        aVar.d(aVar.f57316e, i10);
    }

    public void setInsetTop(int i10) {
        p105ef.a aVar = this.f54459d;
        aVar.d(i10, aVar.f57317f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f54461f = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        b bVar = this.f54461f;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            p105ef.a aVar = this.f54459d;
            if (aVar.l != colorStateList) {
                aVar.l = colorStateList;
                MaterialButton materialButton = aVar.f57312a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(p500yf.a.c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i10) {
        if (a()) {
            setRippleColor(p235l2.a.b(getContext(), i10));
        }
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(j jVar) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f54459d.c(jVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (a()) {
            p105ef.a aVar = this.f54459d;
            aVar.f57324n = z10;
            aVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            p105ef.a aVar = this.f54459d;
            if (aVar.f57322k != colorStateList) {
                aVar.f57322k = colorStateList;
                aVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i10) {
        if (a()) {
            setStrokeColor(p235l2.a.b(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (a()) {
            p105ef.a aVar = this.f54459d;
            if (aVar.f57319h != i10) {
                aVar.f57319h = i10;
                aVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // p330q.C5726e
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        p105ef.a aVar = this.f54459d;
        if (aVar.f57321j != colorStateList) {
            aVar.f57321j = colorStateList;
            if (aVar.b(false) != null) {
                aVar.b(false).setTintList(aVar.f57321j);
            }
        }
    }

    @Override // p330q.C5726e
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        p105ef.a aVar = this.f54459d;
        if (aVar.f57320i != mode) {
            aVar.f57320i = mode;
            if (aVar.b(false) == null || aVar.f57320i == null) {
                return;
            }
            aVar.b(false).setTintMode(aVar.f57320i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f54459d.f57328r = z10;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f54456L);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Button), attributeSet, i10);
        this.f54460e = new LinkedHashSet<>();
        this.f54456L = false;
        this.f54457M = false;
        Context context2 = getContext();
        TypedArray typedArrayD = x.d(context2, attributeSet, We.a.f25054y, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f54455H = typedArrayD.getDimensionPixelSize(12, 0);
        int i11 = typedArrayD.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f54462g = A.e(i11, mode);
        this.f54463h = p480xf.c.a(getContext(), typedArrayD, 14);
        this.f54464j = p480xf.c.d(getContext(), typedArrayD, 10);
        this.f54458Q = typedArrayD.getInteger(11, 1);
        this.l = typedArrayD.getDimensionPixelSize(13, 0);
        p105ef.a aVar = new p105ef.a(this, j.c(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Button).a());
        this.f54459d = aVar;
        aVar.f57314c = typedArrayD.getDimensionPixelOffset(1, 0);
        aVar.f57315d = typedArrayD.getDimensionPixelOffset(2, 0);
        aVar.f57316e = typedArrayD.getDimensionPixelOffset(3, 0);
        aVar.f57317f = typedArrayD.getDimensionPixelOffset(4, 0);
        if (typedArrayD.hasValue(8)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(8, -1);
            aVar.f57318g = dimensionPixelSize;
            j.a aVarG = aVar.f57313b.g();
            aVarG.c(dimensionPixelSize);
            aVar.c(aVarG.a());
            aVar.f57326p = true;
        }
        aVar.f57319h = typedArrayD.getDimensionPixelSize(20, 0);
        aVar.f57320i = A.e(typedArrayD.getInt(7, -1), mode);
        aVar.f57321j = p480xf.c.a(getContext(), typedArrayD, 6);
        aVar.f57322k = p480xf.c.a(getContext(), typedArrayD, 19);
        aVar.l = p480xf.c.a(getContext(), typedArrayD, 16);
        aVar.f57327q = typedArrayD.getBoolean(5, false);
        aVar.f57330t = typedArrayD.getDimensionPixelSize(9, 0);
        aVar.f57328r = typedArrayD.getBoolean(21, true);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayD.hasValue(0)) {
            aVar.f57325o = true;
            setSupportBackgroundTintList(aVar.f57321j);
            setSupportBackgroundTintMode(aVar.f57320i);
        } else {
            aVar.e();
        }
        setPaddingRelative(paddingStart + aVar.f57314c, paddingTop + aVar.f57316e, paddingEnd + aVar.f57315d, paddingBottom + aVar.f57317f);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.f54455H);
        c(this.f54464j != null);
    }
}
