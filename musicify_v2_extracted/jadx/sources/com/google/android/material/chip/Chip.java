package com.google.android.material.chip;

import Bf.n;
import N5.b0;
import Xe.h;
import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.google.android.exoplayer2.util.Log;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import p001if.c;
import p330q.C5727f;
import p365rf.A;
import p365rf.C6253a;
import p365rf.C6254b;
import p365rf.i;
import p365rf.u;
import p365rf.x;
import p426uj.AbstractC6315g;
import p468x2.E;
import p468x2.Q;
import p480xf.d;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Chip extends C5727f implements com.google.android.material.chip.a.InterfaceC0634a, n, i<Chip> {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final Rect f54543c0 = new Rect();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int[] f54544d0 = {R.attr.state_selected};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int[] f54545e0 = {R.attr.state_checkable};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f54546H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f54547L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f54548M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54549Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public CharSequence f54550T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final b f54551U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f54552V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Rect f54553W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RectF f54554a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final a f54555b0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.chip.a f54556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InsetDrawable f54557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f54558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f54559h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f54560j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i.a<Chip> f54561k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f54562x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f54563y;

    /* JADX INFO: compiled from: MusicApp */
    public class b extends H2.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // H2.a
        public final void l(ArrayList arrayList) {
            com.google.android.material.chip.a aVar;
            arrayList.add(0);
            Rect rect = Chip.f54543c0;
            Chip chip = Chip.this;
            if (!chip.d() || (aVar = chip.f54556e) == null || !aVar.f54615n0 || chip.f54559h == null) {
                return;
            }
            arrayList.add(1);
        }

        @Override // H2.a
        public final void o(int i10, j jVar) {
            AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
            if (i10 != 1) {
                accessibilityNodeInfo.setContentDescription("");
                accessibilityNodeInfo.setBoundsInParent(Chip.f54543c0);
                return;
            }
            Chip chip = Chip.this;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                accessibilityNodeInfo.setContentDescription(chip.getContext().getString(com.apple.android.music.R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
            jVar.b(j.a.f84803g);
            accessibilityNodeInfo.setEnabled(chip.isEnabled());
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f54554a0;
        rectF.setEmpty();
        if (d() && this.f54559h != null) {
            com.google.android.material.chip.a aVar = this.f54556e;
            Rect bounds = aVar.getBounds();
            rectF.setEmpty();
            if (aVar.a0()) {
                float f10 = aVar.f54574G0 + aVar.f54573F0 + aVar.f54619r0 + aVar.f54572E0 + aVar.f54571D0;
                if (aVar.getLayoutDirection() == 0) {
                    float f11 = bounds.right;
                    rectF.right = f11;
                    rectF.left = f11 - f10;
                } else {
                    float f12 = bounds.left;
                    rectF.left = f12;
                    rectF.right = f12 + f10;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i10 = (int) closeIconTouchBounds.left;
        int i11 = (int) closeIconTouchBounds.top;
        int i12 = (int) closeIconTouchBounds.right;
        int i13 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f54553W;
        rect.set(i10, i11, i12, i13);
        return rect;
    }

    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54581N0.f75125g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f54563y != z10) {
            this.f54563y = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f54562x != z10) {
            this.f54562x = z10;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0634a
    public final void a() {
        c(this.f54549Q);
        requestLayout();
        invalidateOutline();
    }

    public final void c(int i10) {
        this.f54549Q = i10;
        if (!this.f54547L) {
            InsetDrawable insetDrawable = this.f54557f;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f54557f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i10 - ((int) this.f54556e.f54598c0));
        int iMax2 = Math.max(0, i10 - this.f54556e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f54557f;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f54557f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.f54557f != null) {
            Rect rect = new Rect();
            this.f54557f.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                f();
                return;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        this.f54557f = new InsetDrawable((Drawable) this.f54556e, i11, i12, i11, i12);
        f();
    }

    public final boolean d() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null) {
            return false;
        }
        Drawable drawable = aVar.f54616o0;
        return (drawable != null ? p292o2.a.b(drawable) : null) != null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073 A[RETURN] */
    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i10;
        if (!this.f54552V) {
            return super.dispatchHoverEvent(motionEvent);
        }
        b bVar = this.f54551U;
        AccessibilityManager accessibilityManager = bVar.f6020h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                Chip chip = Chip.this;
                int i11 = (chip.d() && chip.getCloseIconTouchBounds().contains(x10, y10)) ? 1 : 0;
                int i12 = bVar.f6024y;
                if (i12 != i11) {
                    bVar.f6024y = i11;
                    bVar.q(i11, 128);
                    bVar.q(i12, 256);
                }
                if (i11 == Integer.MIN_VALUE) {
                    if (!super.dispatchHoverEvent(motionEvent)) {
                        return false;
                    }
                }
            } else if (action == 10 && (i10 = bVar.f6024y) != Integer.MIN_VALUE) {
                if (i10 != Integer.MIN_VALUE) {
                    bVar.f6024y = Integer.MIN_VALUE;
                    bVar.q(i10, 256);
                    return true;
                }
            } else if (!super.dispatchHoverEvent(motionEvent)) {
                return false;
            }
        } else if (!super.dispatchHoverEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i10;
        Chip chip;
        View.OnClickListener onClickListener;
        if (!this.f54552V) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = this.f54551U;
        bVar.getClass();
        boolean zM = false;
        int i11 = 0;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i12 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i12 = 33;
                                } else if (keyCode == 21) {
                                    i12 = 17;
                                } else if (keyCode != 22) {
                                    i12 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i11 < repeatCount && bVar.m(i12, null)) {
                                    i11++;
                                    z10 = true;
                                }
                                zM = z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i10 = bVar.f6023x;
                                if (i10 != Integer.MIN_VALUE) {
                                    chip = Chip.this;
                                    if (i10 == 0) {
                                        chip.performClick();
                                    } else if (i10 == 1) {
                                        chip.playSoundEffect(0);
                                        onClickListener = chip.f54559h;
                                        if (onClickListener != null) {
                                            onClickListener.onClick(chip);
                                        }
                                        if (chip.f54552V) {
                                            chip.f54551U.q(1, 1);
                                        }
                                    }
                                }
                                zM = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i10 = bVar.f6023x;
                    if (i10 != Integer.MIN_VALUE) {
                        chip = Chip.this;
                        if (i10 == 0) {
                            chip.performClick();
                        } else if (i10 == 1) {
                            chip.playSoundEffect(0);
                            onClickListener = chip.f54559h;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                            }
                            if (chip.f54552V) {
                                chip.f54551U.q(1, 1);
                            }
                        }
                    }
                    zM = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zM = bVar.m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zM = bVar.m(1, null);
            }
        }
        if (!zM || bVar.f6023x == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // p330q.C5727f, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i10;
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f54556e;
        boolean zD = false;
        if (aVar != null && com.google.android.material.chip.a.B(aVar.f54616o0)) {
            com.google.android.material.chip.a aVar2 = this.f54556e;
            ?? IsEnabled = isEnabled();
            int i11 = IsEnabled;
            if (this.f54546H) {
                i11 = IsEnabled + 1;
            }
            int i12 = i11;
            if (this.f54563y) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (this.f54562x) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (isChecked()) {
                i14 = i13 + 1;
            }
            int[] iArr = new int[i14];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (this.f54546H) {
                iArr[i10] = 16842908;
                i10++;
            }
            if (this.f54563y) {
                iArr[i10] = 16843623;
                i10++;
            }
            if (this.f54562x) {
                iArr[i10] = 16842919;
                i10++;
            }
            if (isChecked()) {
                iArr[i10] = 16842913;
            }
            if (!Arrays.equals(aVar2.f54597b1, iArr)) {
                aVar2.f54597b1 = iArr;
                if (aVar2.a0()) {
                    zD = aVar2.D(aVar2.getState(), iArr);
                }
            }
        }
        if (zD) {
            invalidate();
        }
    }

    public final void e() {
        com.google.android.material.chip.a aVar;
        if (!d() || (aVar = this.f54556e) == null || !aVar.f54615n0 || this.f54559h == null) {
            E.k(this, null);
            this.f54552V = false;
        } else {
            E.k(this, this.f54551U);
            this.f54552V = true;
        }
    }

    public final void f() {
        this.f54558g = new RippleDrawable(p500yf.a.c(this.f54556e.f54606g0), getBackgroundDrawable(), null);
        this.f54556e.getClass();
        RippleDrawable rippleDrawable = this.f54558g;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setBackground(rippleDrawable);
        g();
    }

    public final void g() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f54556e) == null) {
            return;
        }
        int iY = (int) (aVar.y() + aVar.f54574G0 + aVar.f54571D0);
        com.google.android.material.chip.a aVar2 = this.f54556e;
        int iX = (int) (aVar2.x() + aVar2.f54627z0 + aVar2.f54570C0);
        if (this.f54557f != null) {
            Rect rect = new Rect();
            this.f54557f.getPadding(rect);
            iX += rect.left;
            iY += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setPaddingRelative(iX, paddingTop, iY, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f54550T)) {
            return this.f54550T;
        }
        com.google.android.material.chip.a aVar = this.f54556e;
        if (!(aVar != null && aVar.f54621t0)) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof c) && ((c) parent).f59845h.f74961d) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f54557f;
        return insetDrawable == null ? this.f54556e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54623v0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54624w0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54596b0;
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return Math.max(0.0f, aVar.z());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f54556e;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54574G0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || (drawable = aVar.f54611j0) == null) {
            return null;
        }
        return p292o2.a.b(drawable);
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54613l0;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54612k0;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54598c0;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54627z0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54602e0;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54604f0;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || (drawable = aVar.f54616o0) == null) {
            return null;
        }
        return p292o2.a.b(drawable);
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54620s0;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54573F0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54619r0;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54572E0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54618q0;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54603e1;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f54552V) {
            b bVar = this.f54551U;
            if (bVar.f6023x == 1 || bVar.l == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public h getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54626y0;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54569B0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54568A0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54606g0;
        }
        return null;
    }

    @Override // Bf.n
    public Bf.j getShapeAppearanceModel() {
        return this.f54556e.f1316a.f1329a;
    }

    public h getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54625x0;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54571D0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            return aVar.f54570C0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f54555b0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b0.k(this, this.f54556e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f54544d0);
        }
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null && aVar.f54621t0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f54545e0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f54552V) {
            b bVar = this.f54551U;
            int i11 = bVar.f6023x;
            if (i11 != Integer.MIN_VALUE) {
                bVar.j(i11);
            }
            if (z10) {
                bVar.m(i10, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i10;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        com.google.android.material.chip.a aVar = this.f54556e;
        int i11 = 0;
        accessibilityNodeInfo.setCheckable(aVar != null && aVar.f54621t0);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof c) {
            c cVar = (c) getParent();
            if (cVar.f75043c) {
                int i12 = 0;
                while (true) {
                    if (i11 >= cVar.getChildCount()) {
                        i12 = -1;
                        break;
                    }
                    View childAt = cVar.getChildAt(i11);
                    if ((childAt instanceof Chip) && cVar.getChildAt(i11).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    i11++;
                }
                i10 = i12;
            } else {
                i10 = -1;
            }
            Object tag = getTag(com.apple.android.music.R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo(j.e.a(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i10, 1, false, isChecked()).f84819a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f54548M != i10) {
            this.f54548M = i10;
            g();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f54562x) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f54562x) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f54559h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.f54552V) {
                        this.f54551U.q(1, 1);
                    }
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f54550T = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f54558g) {
            super.setBackground(drawable);
        }
    }

    @Override // p330q.C5727f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f54558g) {
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setCheckable(boolean z10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.E(z10);
        }
    }

    public void setCheckableResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.E(aVar.f54575H0.getResources().getBoolean(i10));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null) {
            this.l = z10;
        } else if (aVar.f54621t0) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.F(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.F(Bj.a.f(aVar.f54575H0, i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.G(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.G(p235l2.a.b(aVar.f54575H0, i10));
        }
    }

    public void setCheckedIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.H(aVar.f54575H0.getResources().getBoolean(i10));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || aVar.f54596b0 == colorStateList) {
            return;
        }
        aVar.f54596b0 = colorStateList;
        aVar.onStateChange(aVar.getState());
    }

    public void setChipBackgroundColorResource(int i10) {
        ColorStateList colorStateListB;
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || aVar.f54596b0 == (colorStateListB = p235l2.a.b(aVar.f54575H0, i10))) {
            return;
        }
        aVar.f54596b0 = colorStateListB;
        aVar.onStateChange(aVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.I(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.I(aVar.f54575H0.getResources().getDimension(i10));
        }
    }

    public void setChipDrawable(com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f54556e;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.f54601d1 = new WeakReference<>(null);
            }
            this.f54556e = aVar;
            aVar.f54605f1 = false;
            aVar.f54601d1 = new WeakReference<>(this);
            c(this.f54549Q);
        }
    }

    public void setChipEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || aVar.f54574G0 == f10) {
            return;
        }
        aVar.f54574G0 = f10;
        aVar.invalidateSelf();
        aVar.C();
    }

    public void setChipEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            float dimension = aVar.f54575H0.getResources().getDimension(i10);
            if (aVar.f54574G0 != dimension) {
                aVar.f54574G0 = dimension;
                aVar.invalidateSelf();
                aVar.C();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.J(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.J(Bj.a.f(aVar.f54575H0, i10));
        }
    }

    public void setChipIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.K(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.K(aVar.f54575H0.getResources().getDimension(i10));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.L(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.L(p235l2.a.b(aVar.f54575H0, i10));
        }
    }

    public void setChipIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.M(aVar.f54575H0.getResources().getBoolean(i10));
        }
    }

    public void setChipMinHeight(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || aVar.f54598c0 == f10) {
            return;
        }
        aVar.f54598c0 = f10;
        aVar.invalidateSelf();
        aVar.C();
    }

    public void setChipMinHeightResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            float dimension = aVar.f54575H0.getResources().getDimension(i10);
            if (aVar.f54598c0 != dimension) {
                aVar.f54598c0 = dimension;
                aVar.invalidateSelf();
                aVar.C();
            }
        }
    }

    public void setChipStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || aVar.f54627z0 == f10) {
            return;
        }
        aVar.f54627z0 = f10;
        aVar.invalidateSelf();
        aVar.C();
    }

    public void setChipStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            float dimension = aVar.f54575H0.getResources().getDimension(i10);
            if (aVar.f54627z0 != dimension) {
                aVar.f54627z0 = dimension;
                aVar.invalidateSelf();
                aVar.C();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.N(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.N(p235l2.a.b(aVar.f54575H0, i10));
        }
    }

    public void setChipStrokeWidth(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.O(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.O(aVar.f54575H0.getResources().getDimension(i10));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.P(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || aVar.f54620s0 == charSequence) {
            return;
        }
        String str = p430v2.a.f77185b;
        p430v2.a aVar2 = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? p430v2.a.f77188e : p430v2.a.f77187d;
        aVar2.getClass();
        p430v2.c.C0847c c0847c = p430v2.c.f77206a;
        aVar.f54620s0 = aVar2.c(charSequence);
        aVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.Q(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.Q(aVar.f54575H0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.P(Bj.a.f(aVar.f54575H0, i10));
        }
        e();
    }

    public void setCloseIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.R(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.R(aVar.f54575H0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.S(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.S(aVar.f54575H0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.T(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.T(p235l2.a.b(aVar.f54575H0, i10));
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // p330q.C5727f, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // p330q.C5727f, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.l(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f54556e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.f54603e1 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f54547L = z10;
        c(this.f54549Q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            return;
        }
        super.setGravity(i10);
    }

    public void setHideMotionSpec(h hVar) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.f54626y0 = hVar;
        }
    }

    public void setHideMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.f54626y0 = h.b(aVar.f54575H0, i10);
        }
    }

    public void setIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.V(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.V(aVar.f54575H0.getResources().getDimension(i10));
        }
    }

    public void setIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.W(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.W(aVar.f54575H0.getResources().getDimension(i10));
        }
    }

    @Override // p365rf.i
    public void setInternalOnCheckedChangeListener(i.a<Chip> aVar) {
        this.f54561k = aVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f54556e == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.f54607g1 = i10;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f54560j = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f54559h = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.X(colorStateList);
        }
        this.f54556e.getClass();
        f();
    }

    public void setRippleColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.X(p235l2.a.b(aVar.f54575H0, i10));
            this.f54556e.getClass();
            f();
        }
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(Bf.j jVar) {
        this.f54556e.setShapeAppearanceModel(jVar);
    }

    public void setShowMotionSpec(h hVar) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.f54625x0 = hVar;
        }
    }

    public void setShowMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.f54625x0 = h.b(aVar.f54575H0, i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.f54605f1 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f54556e;
        if (aVar2 == null || TextUtils.equals(aVar2.f54608h0, charSequence)) {
            return;
        }
        aVar2.f54608h0 = charSequence;
        aVar2.f54581N0.f75123e = true;
        aVar2.invalidateSelf();
        aVar2.C();
    }

    public void setTextAppearance(d dVar) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.f54581N0.b(dVar, aVar.f54575H0);
        }
        h();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || aVar.f54571D0 == f10) {
            return;
        }
        aVar.f54571D0 = f10;
        aVar.invalidateSelf();
        aVar.C();
    }

    public void setTextEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            float dimension = aVar.f54575H0.getResources().getDimension(i10);
            if (aVar.f54571D0 != dimension) {
                aVar.f54571D0 = dimension;
                aVar.invalidateSelf();
                aVar.C();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics());
            u uVar = aVar.f54581N0;
            d dVar = uVar.f75125g;
            if (dVar != null) {
                dVar.f83838k = fApplyDimension;
                uVar.f75119a.setTextSize(fApplyDimension);
                aVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar == null || aVar.f54570C0 == f10) {
            return;
        }
        aVar.f54570C0 = f10;
        aVar.invalidateSelf();
        aVar.C();
    }

    public void setTextStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            float dimension = aVar.f54575H0.getResources().getDimension(i10);
            if (aVar.f54570C0 != dimension) {
                aVar.f54570C0 = dimension;
                aVar.invalidateSelf();
                aVar.C();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.U(z10);
        }
        e();
    }

    public Chip(Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        super(If.a.a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i10);
        this.f54553W = new Rect();
        this.f54554a0 = new RectF();
        this.f54555b0 = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") == null) {
                    if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") == null) {
                        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") == null) {
                            if (attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) == 1) {
                                attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
                            } else {
                                throw new UnsupportedOperationException("Chip does not support multi-line text");
                            }
                        } else {
                            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                        }
                    } else {
                        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                    }
                } else {
                    throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
                }
            } else {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
        }
        com.google.android.material.chip.a aVar = new com.google.android.material.chip.a(context2, attributeSet, i10);
        int[] iArr = We.a.f25041j;
        TypedArray typedArrayD = x.d(aVar.f54575H0, attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        aVar.f54609h1 = typedArrayD.hasValue(37);
        Context context3 = aVar.f54575H0;
        ColorStateList colorStateListA = p480xf.c.a(context3, typedArrayD, 24);
        if (aVar.f54594a0 != colorStateListA) {
            aVar.f54594a0 = colorStateListA;
            aVar.onStateChange(aVar.getState());
        }
        ColorStateList colorStateListA2 = p480xf.c.a(context3, typedArrayD, 11);
        if (aVar.f54596b0 != colorStateListA2) {
            aVar.f54596b0 = colorStateListA2;
            aVar.onStateChange(aVar.getState());
        }
        float dimension = typedArrayD.getDimension(19, 0.0f);
        if (aVar.f54598c0 != dimension) {
            aVar.f54598c0 = dimension;
            aVar.invalidateSelf();
            aVar.C();
        }
        if (typedArrayD.hasValue(12)) {
            aVar.I(typedArrayD.getDimension(12, 0.0f));
        }
        aVar.N(p480xf.c.a(context3, typedArrayD, 22));
        aVar.O(typedArrayD.getDimension(23, 0.0f));
        aVar.X(p480xf.c.a(context3, typedArrayD, 36));
        String text = typedArrayD.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(aVar.f54608h0, text);
        u uVar = aVar.f54581N0;
        if (!zEquals) {
            aVar.f54608h0 = text;
            uVar.f75123e = true;
            aVar.invalidateSelf();
            aVar.C();
        }
        d dVar = (!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new d(context3, resourceId);
        dVar.f83838k = typedArrayD.getDimension(1, dVar.f83838k);
        uVar.b(dVar, context3);
        int i11 = typedArrayD.getInt(3, 0);
        if (i11 == 1) {
            aVar.f54603e1 = TextUtils.TruncateAt.START;
        } else if (i11 == 2) {
            aVar.f54603e1 = TextUtils.TruncateAt.MIDDLE;
        } else if (i11 == 3) {
            aVar.f54603e1 = TextUtils.TruncateAt.END;
        }
        aVar.M(typedArrayD.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            aVar.M(typedArrayD.getBoolean(15, false));
        }
        aVar.J(p480xf.c.d(context3, typedArrayD, 14));
        if (typedArrayD.hasValue(17)) {
            aVar.L(p480xf.c.a(context3, typedArrayD, 17));
        }
        aVar.K(typedArrayD.getDimension(16, -1.0f));
        aVar.U(typedArrayD.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            aVar.U(typedArrayD.getBoolean(26, false));
        }
        aVar.P(p480xf.c.d(context3, typedArrayD, 25));
        aVar.T(p480xf.c.a(context3, typedArrayD, 30));
        aVar.R(typedArrayD.getDimension(28, 0.0f));
        aVar.E(typedArrayD.getBoolean(6, false));
        aVar.H(typedArrayD.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            aVar.H(typedArrayD.getBoolean(8, false));
        }
        aVar.F(p480xf.c.d(context3, typedArrayD, 7));
        if (typedArrayD.hasValue(9)) {
            aVar.G(p480xf.c.a(context3, typedArrayD, 9));
        }
        aVar.f54625x0 = h.a(context3, typedArrayD, 39);
        aVar.f54626y0 = h.a(context3, typedArrayD, 33);
        float dimension2 = typedArrayD.getDimension(21, 0.0f);
        if (aVar.f54627z0 != dimension2) {
            aVar.f54627z0 = dimension2;
            aVar.invalidateSelf();
            aVar.C();
        }
        aVar.W(typedArrayD.getDimension(35, 0.0f));
        aVar.V(typedArrayD.getDimension(34, 0.0f));
        float dimension3 = typedArrayD.getDimension(41, 0.0f);
        if (aVar.f54570C0 != dimension3) {
            aVar.f54570C0 = dimension3;
            aVar.invalidateSelf();
            aVar.C();
        }
        float dimension4 = typedArrayD.getDimension(40, 0.0f);
        if (aVar.f54571D0 != dimension4) {
            aVar.f54571D0 = dimension4;
            aVar.invalidateSelf();
            aVar.C();
        }
        aVar.S(typedArrayD.getDimension(29, 0.0f));
        aVar.Q(typedArrayD.getDimension(27, 0.0f));
        float dimension5 = typedArrayD.getDimension(13, 0.0f);
        if (aVar.f54574G0 != dimension5) {
            aVar.f54574G0 = dimension5;
            aVar.invalidateSelf();
            aVar.C();
        }
        aVar.f54607g1 = typedArrayD.getDimensionPixelSize(4, Log.LOG_LEVEL_OFF);
        typedArrayD.recycle();
        x.a(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        x.b(context2, attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        this.f54547L = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.f54549Q = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(A.c(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(aVar);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        aVar.l(E.d.d(this));
        x.a(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        x.b(context2, attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.f54551U = new b(this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new p001if.b(this));
        }
        setChecked(this.l);
        setText(aVar.f54608h0);
        setEllipsize(aVar.f54603e1);
        h();
        if (!this.f54556e.f54605f1) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.f54547L) {
            setMinHeight(this.f54549Q);
        }
        this.f54548M = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: if.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip chip = this.f59840a;
                i.a<Chip> aVar2 = chip.f54561k;
                if (aVar2 != null) {
                    C6254b c6254b = ((C6253a) aVar2).f74957a;
                    if (!z10 ? c6254b.e(chip, c6254b.f74962e) : c6254b.a(chip)) {
                        c6254b.d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f54560j;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
                }
            }
        });
    }

    public void setCheckedIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.H(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            aVar.M(z10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            Context context2 = aVar.f54575H0;
            aVar.f54581N0.b(new d(context2, i10), context2);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        com.google.android.material.chip.a aVar = this.f54556e;
        if (aVar != null) {
            Context context = aVar.f54575H0;
            aVar.f54581N0.b(new d(context, i10), context);
        }
        h();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6315g {
        public a() {
        }

        @Override // p426uj.AbstractC6315g
        public final void b(Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.f54556e;
            chip.setText(aVar.f54605f1 ? aVar.f54608h0 : chip.getText());
            chip.requestLayout();
            chip.invalidate();
        }

        @Override // p426uj.AbstractC6315g
        public final void a(int i10) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // p330q.C5727f, android.view.View
    public void setBackgroundResource(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }
}
