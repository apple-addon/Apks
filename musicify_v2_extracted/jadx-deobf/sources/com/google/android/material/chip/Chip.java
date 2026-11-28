package com.google.android.material.chip;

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
import p037Bf.C0388j;
import p037Bf.InterfaceC0392n;
import p041Bj.C0433a;
import p153H2.AbstractC1881a;
import p186If.C2395a;
import p279N5.C3874b0;
import p472We.C7477a;
import p491Xe.C7835h;
import p695if.C19173b;
import p695if.C19174c;
import p742l2.C20117a;
import p787o2.C21040a;
import p821q.C21708f;
import p855rf.C22957A;
import p855rf.C22961a;
import p855rf.C22962b;
import p855rf.C22981u;
import p855rf.C22984x;
import p855rf.InterfaceC22969i;
import p903uj.AbstractC23577g;
import p907v2.C23635a;
import p907v2.C23637c;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;
import p956xf.C25117d;
import p965y2.C25281j;
import p977yf.C25397a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Chip extends C21708f implements C17581a.a, InterfaceC0392n, InterfaceC22969i<Chip> {

    /* JADX INFO: renamed from: c0 */
    public static final Rect f55997c0 = new Rect();

    /* JADX INFO: renamed from: d0 */
    public static final int[] f55998d0 = {R.attr.state_selected};

    /* JADX INFO: renamed from: e0 */
    public static final int[] f55999e0 = {R.attr.state_checkable};

    /* JADX INFO: renamed from: H */
    public boolean f56000H;

    /* JADX INFO: renamed from: L */
    public boolean f56001L;

    /* JADX INFO: renamed from: M */
    public int f56002M;

    /* JADX INFO: renamed from: Q */
    public int f56003Q;

    /* JADX INFO: renamed from: T */
    public CharSequence f56004T;

    /* JADX INFO: renamed from: U */
    public final C17580b f56005U;

    /* JADX INFO: renamed from: V */
    public boolean f56006V;

    /* JADX INFO: renamed from: W */
    public final Rect f56007W;

    /* JADX INFO: renamed from: a0 */
    public final RectF f56008a0;

    /* JADX INFO: renamed from: b0 */
    public final C17579a f56009b0;

    /* JADX INFO: renamed from: e */
    public C17581a f56010e;

    /* JADX INFO: renamed from: f */
    public InsetDrawable f56011f;

    /* JADX INFO: renamed from: g */
    public RippleDrawable f56012g;

    /* JADX INFO: renamed from: h */
    public View.OnClickListener f56013h;

    /* JADX INFO: renamed from: j */
    public CompoundButton.OnCheckedChangeListener f56014j;

    /* JADX INFO: renamed from: k */
    public InterfaceC22969i.a<Chip> f56015k;

    /* JADX INFO: renamed from: l */
    public boolean f56016l;

    /* JADX INFO: renamed from: x */
    public boolean f56017x;

    /* JADX INFO: renamed from: y */
    public boolean f56018y;

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17580b extends AbstractC1881a {
        public C17580b(Chip chip) {
            super(chip);
        }

        @Override // p153H2.AbstractC1881a
        /* JADX INFO: renamed from: l */
        public final void mo3132l(ArrayList arrayList) {
            C17581a c17581a;
            arrayList.add(0);
            Rect rect = Chip.f55997c0;
            Chip chip = Chip.this;
            if (!chip.m22317d() || (c17581a = chip.f56010e) == null || !c17581a.f56070n0 || chip.f56013h == null) {
                return;
            }
            arrayList.add(1);
        }

        @Override // p153H2.AbstractC1881a
        /* JADX INFO: renamed from: o */
        public final void mo3135o(int i10, C25281j c25281j) {
            AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
            if (i10 != 1) {
                accessibilityNodeInfo.setContentDescription("");
                accessibilityNodeInfo.setBoundsInParent(Chip.f55997c0);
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
            c25281j.m31337b(C25281j.a.f86688g);
            accessibilityNodeInfo.setEnabled(chip.isEnabled());
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f56008a0;
        rectF.setEmpty();
        if (m22317d() && this.f56013h != null) {
            C17581a c17581a = this.f56010e;
            Rect bounds = c17581a.getBounds();
            rectF.setEmpty();
            if (c17581a.m22351a0()) {
                float f10 = c17581a.f56029G0 + c17581a.f56028F0 + c17581a.f56074r0 + c17581a.f56027E0 + c17581a.f56026D0;
                if (c17581a.getLayoutDirection() == 0) {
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
        Rect rect = this.f56007W;
        rect.set(i10, i11, i12, i13);
        return rect;
    }

    private C25117d getTextAppearance() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56036N0.f76851g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f56018y != z10) {
            this.f56018y = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f56017x != z10) {
            this.f56017x = z10;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.C17581a.a
    /* JADX INFO: renamed from: a */
    public final void mo22315a() {
        m22316c(this.f56003Q);
        requestLayout();
        invalidateOutline();
    }

    /* JADX INFO: renamed from: c */
    public final void m22316c(int i10) {
        this.f56003Q = i10;
        if (!this.f56001L) {
            InsetDrawable insetDrawable = this.f56011f;
            if (insetDrawable == null) {
                m22319f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f56011f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    m22319f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i10 - ((int) this.f56010e.f56053c0));
        int iMax2 = Math.max(0, i10 - this.f56010e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f56011f;
            if (insetDrawable2 == null) {
                m22319f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f56011f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    m22319f();
                    return;
                }
                return;
            }
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.f56011f != null) {
            Rect rect = new Rect();
            this.f56011f.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                m22319f();
                return;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        this.f56011f = new InsetDrawable((Drawable) this.f56010e, i11, i12, i11, i12);
        m22319f();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m22317d() {
        C17581a c17581a = this.f56010e;
        if (c17581a == null) {
            return false;
        }
        Drawable drawable = c17581a.f56071o0;
        return (drawable != null ? C21040a.m27804b(drawable) : null) != null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073 A[RETURN] */
    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i10;
        if (!this.f56006V) {
            return super.dispatchHoverEvent(motionEvent);
        }
        C17580b c17580b = this.f56005U;
        AccessibilityManager accessibilityManager = c17580b.f6067h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                Chip chip = Chip.this;
                int i11 = (chip.m22317d() && chip.getCloseIconTouchBounds().contains(x10, y10)) ? 1 : 0;
                int i12 = c17580b.f6072y;
                if (i12 != i11) {
                    c17580b.f6072y = i11;
                    c17580b.m3137q(i11, 128);
                    c17580b.m3137q(i12, 256);
                }
                if (i11 == Integer.MIN_VALUE) {
                    if (!super.dispatchHoverEvent(motionEvent)) {
                        return false;
                    }
                }
            } else if (action == 10 && (i10 = c17580b.f6072y) != Integer.MIN_VALUE) {
                if (i10 != Integer.MIN_VALUE) {
                    c17580b.f6072y = Integer.MIN_VALUE;
                    c17580b.m3137q(i10, 256);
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
        if (!this.f56006V) {
            return super.dispatchKeyEvent(keyEvent);
        }
        C17580b c17580b = this.f56005U;
        c17580b.getClass();
        boolean zM3133m = false;
        int i11 = 0;
        zM3133m = false;
        zM3133m = false;
        zM3133m = false;
        zM3133m = false;
        zM3133m = false;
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
                                while (i11 < repeatCount && c17580b.m3133m(i12, null)) {
                                    i11++;
                                    z10 = true;
                                }
                                zM3133m = z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i10 = c17580b.f6071x;
                                if (i10 != Integer.MIN_VALUE) {
                                    chip = Chip.this;
                                    if (i10 == 0) {
                                        chip.performClick();
                                    } else if (i10 == 1) {
                                        chip.playSoundEffect(0);
                                        onClickListener = chip.f56013h;
                                        if (onClickListener != null) {
                                            onClickListener.onClick(chip);
                                        }
                                        if (chip.f56006V) {
                                            chip.f56005U.m3137q(1, 1);
                                        }
                                    }
                                }
                                zM3133m = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i10 = c17580b.f6071x;
                    if (i10 != Integer.MIN_VALUE) {
                        chip = Chip.this;
                        if (i10 == 0) {
                            chip.performClick();
                        } else if (i10 == 1) {
                            chip.playSoundEffect(0);
                            onClickListener = chip.f56013h;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                            }
                            if (chip.f56006V) {
                                chip.f56005U.m3137q(1, 1);
                            }
                        }
                    }
                    zM3133m = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zM3133m = c17580b.m3133m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zM3133m = c17580b.m3133m(1, null);
            }
        }
        if (!zM3133m || c17580b.f6071x == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // p821q.C21708f, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i10;
        super.drawableStateChanged();
        C17581a c17581a = this.f56010e;
        boolean zM22328D = false;
        if (c17581a != null && C17581a.m22325B(c17581a.f56071o0)) {
            C17581a c17581a2 = this.f56010e;
            ?? IsEnabled = isEnabled();
            int i11 = IsEnabled;
            if (this.f56000H) {
                i11 = IsEnabled + 1;
            }
            int i12 = i11;
            if (this.f56018y) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (this.f56017x) {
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
            if (this.f56000H) {
                iArr[i10] = 16842908;
                i10++;
            }
            if (this.f56018y) {
                iArr[i10] = 16843623;
                i10++;
            }
            if (this.f56017x) {
                iArr[i10] = 16842919;
                i10++;
            }
            if (isChecked()) {
                iArr[i10] = 16842913;
            }
            if (!Arrays.equals(c17581a2.f56052b1, iArr)) {
                c17581a2.f56052b1 = iArr;
                if (c17581a2.m22351a0()) {
                    zM22328D = c17581a2.m22328D(c17581a2.getState(), iArr);
                }
            }
        }
        if (zM22328D) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m22318e() {
        C17581a c17581a;
        if (!m22317d() || (c17581a = this.f56010e) == null || !c17581a.f56070n0 || this.f56013h == null) {
            C24861E.m30926k(this, null);
            this.f56006V = false;
        } else {
            C24861E.m30926k(this, this.f56005U);
            this.f56006V = true;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m22319f() {
        this.f56012g = new RippleDrawable(C25397a.m31413c(this.f56010e.f56061g0), getBackgroundDrawable(), null);
        this.f56010e.getClass();
        RippleDrawable rippleDrawable = this.f56012g;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setBackground(rippleDrawable);
        m22320g();
    }

    /* JADX INFO: renamed from: g */
    public final void m22320g() {
        C17581a c17581a;
        if (TextUtils.isEmpty(getText()) || (c17581a = this.f56010e) == null) {
            return;
        }
        int iM22355y = (int) (c17581a.m22355y() + c17581a.f56029G0 + c17581a.f56026D0);
        C17581a c17581a2 = this.f56010e;
        int iM22354x = (int) (c17581a2.m22354x() + c17581a2.f56082z0 + c17581a2.f56025C0);
        if (this.f56011f != null) {
            Rect rect = new Rect();
            this.f56011f.getPadding(rect);
            iM22354x += rect.left;
            iM22355y += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setPaddingRelative(iM22354x, paddingTop, iM22355y, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f56004T)) {
            return this.f56004T;
        }
        C17581a c17581a = this.f56010e;
        if (!(c17581a != null && c17581a.f56076t0)) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof C19174c) && ((C19174c) parent).f61413h.f76683d) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f56011f;
        return insetDrawable == null ? this.f56010e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56078v0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56079w0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56051b0;
        }
        return null;
    }

    public float getChipCornerRadius() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return Math.max(0.0f, c17581a.m22356z());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f56010e;
    }

    public float getChipEndPadding() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56029G0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        C17581a c17581a = this.f56010e;
        if (c17581a == null || (drawable = c17581a.f56066j0) == null) {
            return null;
        }
        return C21040a.m27804b(drawable);
    }

    public float getChipIconSize() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56068l0;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56067k0;
        }
        return null;
    }

    public float getChipMinHeight() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56053c0;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56082z0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56057e0;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56059f0;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        C17581a c17581a = this.f56010e;
        if (c17581a == null || (drawable = c17581a.f56071o0) == null) {
            return null;
        }
        return C21040a.m27804b(drawable);
    }

    public CharSequence getCloseIconContentDescription() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56075s0;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56028F0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56074r0;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56027E0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56073q0;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56058e1;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f56006V) {
            C17580b c17580b = this.f56005U;
            if (c17580b.f6071x == 1 || c17580b.f6070l == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public C7835h getHideMotionSpec() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56081y0;
        }
        return null;
    }

    public float getIconEndPadding() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56024B0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56023A0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56061g0;
        }
        return null;
    }

    @Override // p037Bf.InterfaceC0392n
    public C0388j getShapeAppearanceModel() {
        return this.f56010e.f1299a.f1313a;
    }

    public C7835h getShowMotionSpec() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56080x0;
        }
        return null;
    }

    public float getTextEndPadding() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56026D0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            return c17581a.f56025C0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: h */
    public final void m22321h() {
        TextPaint paint = getPaint();
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            paint.drawableState = c17581a.getState();
        }
        C25117d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m31241e(getContext(), paint, this.f56009b0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3874b0.m5966k(this, this.f56010e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f55998d0);
        }
        C17581a c17581a = this.f56010e;
        if (c17581a != null && c17581a.f56076t0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f55999e0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f56006V) {
            C17580b c17580b = this.f56005U;
            int i11 = c17580b.f6071x;
            if (i11 != Integer.MIN_VALUE) {
                c17580b.m3130j(i11);
            }
            if (z10) {
                c17580b.m3133m(i10, rect);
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
        C17581a c17581a = this.f56010e;
        int i11 = 0;
        accessibilityNodeInfo.setCheckable(c17581a != null && c17581a.f56076t0);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof C19174c) {
            C19174c c19174c = (C19174c) getParent();
            if (c19174c.f76767c) {
                int i12 = 0;
                while (true) {
                    if (i11 >= c19174c.getChildCount()) {
                        i12 = -1;
                        break;
                    }
                    View childAt = c19174c.getChildAt(i11);
                    if ((childAt instanceof Chip) && c19174c.getChildAt(i11).getVisibility() == 0) {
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
            accessibilityNodeInfo.setCollectionItemInfo(C25281j.e.m31356a(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i10, 1, false, isChecked()).f86705a);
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
        if (this.f56002M != i10) {
            this.f56002M = i10;
            m22320g();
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
                } else if (this.f56017x) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f56017x) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f56013h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.f56006V) {
                        this.f56005U.m3137q(1, 1);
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
        this.f56004T = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f56012g) {
            super.setBackground(drawable);
        }
    }

    @Override // p821q.C21708f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f56012g) {
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setCheckable(boolean z10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22329E(z10);
        }
    }

    public void setCheckableResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22329E(c17581a.f56030H0.getResources().getBoolean(i10));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        C17581a c17581a = this.f56010e;
        if (c17581a == null) {
            this.f56016l = z10;
        } else if (c17581a.f56076t0) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22330F(drawable);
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
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22330F(C0433a.m810f(c17581a.f56030H0, i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22331G(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22331G(C20117a.m26662b(c17581a.f56030H0, i10));
        }
    }

    public void setCheckedIconVisible(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22332H(c17581a.f56030H0.getResources().getBoolean(i10));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C17581a c17581a = this.f56010e;
        if (c17581a == null || c17581a.f56051b0 == colorStateList) {
            return;
        }
        c17581a.f56051b0 = colorStateList;
        c17581a.onStateChange(c17581a.getState());
    }

    public void setChipBackgroundColorResource(int i10) {
        ColorStateList colorStateListM26662b;
        C17581a c17581a = this.f56010e;
        if (c17581a == null || c17581a.f56051b0 == (colorStateListM26662b = C20117a.m26662b(c17581a.f56030H0, i10))) {
            return;
        }
        c17581a.f56051b0 = colorStateListM26662b;
        c17581a.onStateChange(c17581a.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22333I(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22333I(c17581a.f56030H0.getResources().getDimension(i10));
        }
    }

    public void setChipDrawable(C17581a c17581a) {
        C17581a c17581a2 = this.f56010e;
        if (c17581a2 != c17581a) {
            if (c17581a2 != null) {
                c17581a2.f56056d1 = new WeakReference<>(null);
            }
            this.f56010e = c17581a;
            c17581a.f56060f1 = false;
            c17581a.f56056d1 = new WeakReference<>(this);
            m22316c(this.f56003Q);
        }
    }

    public void setChipEndPadding(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a == null || c17581a.f56029G0 == f10) {
            return;
        }
        c17581a.f56029G0 = f10;
        c17581a.invalidateSelf();
        c17581a.m22327C();
    }

    public void setChipEndPaddingResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            float dimension = c17581a.f56030H0.getResources().getDimension(i10);
            if (c17581a.f56029G0 != dimension) {
                c17581a.f56029G0 = dimension;
                c17581a.invalidateSelf();
                c17581a.m22327C();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22334J(drawable);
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
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22334J(C0433a.m810f(c17581a.f56030H0, i10));
        }
    }

    public void setChipIconSize(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22335K(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22335K(c17581a.f56030H0.getResources().getDimension(i10));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22336L(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22336L(C20117a.m26662b(c17581a.f56030H0, i10));
        }
    }

    public void setChipIconVisible(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22337M(c17581a.f56030H0.getResources().getBoolean(i10));
        }
    }

    public void setChipMinHeight(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a == null || c17581a.f56053c0 == f10) {
            return;
        }
        c17581a.f56053c0 = f10;
        c17581a.invalidateSelf();
        c17581a.m22327C();
    }

    public void setChipMinHeightResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            float dimension = c17581a.f56030H0.getResources().getDimension(i10);
            if (c17581a.f56053c0 != dimension) {
                c17581a.f56053c0 = dimension;
                c17581a.invalidateSelf();
                c17581a.m22327C();
            }
        }
    }

    public void setChipStartPadding(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a == null || c17581a.f56082z0 == f10) {
            return;
        }
        c17581a.f56082z0 = f10;
        c17581a.invalidateSelf();
        c17581a.m22327C();
    }

    public void setChipStartPaddingResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            float dimension = c17581a.f56030H0.getResources().getDimension(i10);
            if (c17581a.f56082z0 != dimension) {
                c17581a.f56082z0 = dimension;
                c17581a.invalidateSelf();
                c17581a.m22327C();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22338N(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22338N(C20117a.m26662b(c17581a.f56030H0, i10));
        }
    }

    public void setChipStrokeWidth(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22339O(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22339O(c17581a.f56030H0.getResources().getDimension(i10));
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
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22340P(drawable);
        }
        m22318e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C17581a c17581a = this.f56010e;
        if (c17581a == null || c17581a.f56075s0 == charSequence) {
            return;
        }
        String str = C23635a.f78941b;
        C23635a c23635a = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? C23635a.f78944e : C23635a.f78943d;
        c23635a.getClass();
        C23637c.c cVar = C23637c.f78962a;
        c17581a.f56075s0 = c23635a.m29977c(charSequence);
        c17581a.invalidateSelf();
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
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22341Q(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22341Q(c17581a.f56030H0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22340P(C0433a.m810f(c17581a.f56030H0, i10));
        }
        m22318e();
    }

    public void setCloseIconSize(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22342R(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22342R(c17581a.f56030H0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconStartPadding(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22343S(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22343S(c17581a.f56030H0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22344T(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22344T(C20117a.m26662b(c17581a.f56030H0, i10));
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // p821q.C21708f, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // p821q.C21708f, android.widget.TextView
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
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m666l(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f56010e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.f56058e1 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f56001L = z10;
        m22316c(this.f56003Q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            return;
        }
        super.setGravity(i10);
    }

    public void setHideMotionSpec(C7835h c7835h) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.f56081y0 = c7835h;
        }
    }

    public void setHideMotionSpecResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.f56081y0 = C7835h.m10269b(c17581a.f56030H0, i10);
        }
    }

    public void setIconEndPadding(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22346V(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22346V(c17581a.f56030H0.getResources().getDimension(i10));
        }
    }

    public void setIconStartPadding(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22347W(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22347W(c17581a.f56030H0.getResources().getDimension(i10));
        }
    }

    @Override // p855rf.InterfaceC22969i
    public void setInternalOnCheckedChangeListener(InterfaceC22969i.a<Chip> aVar) {
        this.f56015k = aVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f56010e == null) {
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
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.f56062g1 = i10;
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
        this.f56014j = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f56013h = onClickListener;
        m22318e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22348X(colorStateList);
        }
        this.f56010e.getClass();
        m22319f();
    }

    public void setRippleColorResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22348X(C20117a.m26662b(c17581a.f56030H0, i10));
            this.f56010e.getClass();
            m22319f();
        }
    }

    @Override // p037Bf.InterfaceC0392n
    public void setShapeAppearanceModel(C0388j c0388j) {
        this.f56010e.setShapeAppearanceModel(c0388j);
    }

    public void setShowMotionSpec(C7835h c7835h) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.f56080x0 = c7835h;
        }
    }

    public void setShowMotionSpecResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.f56080x0 = C7835h.m10269b(c17581a.f56030H0, i10);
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
        C17581a c17581a = this.f56010e;
        if (c17581a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c17581a.f56060f1 ? null : charSequence, bufferType);
        C17581a c17581a2 = this.f56010e;
        if (c17581a2 == null || TextUtils.equals(c17581a2.f56063h0, charSequence)) {
            return;
        }
        c17581a2.f56063h0 = charSequence;
        c17581a2.f56036N0.f76849e = true;
        c17581a2.invalidateSelf();
        c17581a2.m22327C();
    }

    public void setTextAppearance(C25117d c25117d) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.f56036N0.m29314b(c25117d, c17581a.f56030H0);
        }
        m22321h();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a == null || c17581a.f56026D0 == f10) {
            return;
        }
        c17581a.f56026D0 = f10;
        c17581a.invalidateSelf();
        c17581a.m22327C();
    }

    public void setTextEndPaddingResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            float dimension = c17581a.f56030H0.getResources().getDimension(i10);
            if (c17581a.f56026D0 != dimension) {
                c17581a.f56026D0 = dimension;
                c17581a.invalidateSelf();
                c17581a.m22327C();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            float fApplyDimension = TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics());
            C22981u c22981u = c17581a.f56036N0;
            C25117d c25117d = c22981u.f76851g;
            if (c25117d != null) {
                c25117d.f85694k = fApplyDimension;
                c22981u.f76845a.setTextSize(fApplyDimension);
                c17581a.mo10812a();
            }
        }
        m22321h();
    }

    public void setTextStartPadding(float f10) {
        C17581a c17581a = this.f56010e;
        if (c17581a == null || c17581a.f56025C0 == f10) {
            return;
        }
        c17581a.f56025C0 = f10;
        c17581a.invalidateSelf();
        c17581a.m22327C();
    }

    public void setTextStartPaddingResource(int i10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            float dimension = c17581a.f56030H0.getResources().getDimension(i10);
            if (c17581a.f56025C0 != dimension) {
                c17581a.f56025C0 = dimension;
                c17581a.invalidateSelf();
                c17581a.m22327C();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22345U(z10);
        }
        m22318e();
    }

    public Chip(Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        super(C2395a.m3770a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i10);
        this.f56007W = new Rect();
        this.f56008a0 = new RectF();
        this.f56009b0 = new C17579a();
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
        C17581a c17581a = new C17581a(context2, attributeSet, i10);
        int[] iArr = C7477a.f25376j;
        TypedArray typedArrayM29318d = C22984x.m29318d(c17581a.f56030H0, attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        c17581a.f56064h1 = typedArrayM29318d.hasValue(37);
        Context context3 = c17581a.f56030H0;
        ColorStateList colorStateListM31232a = C25116c.m31232a(context3, typedArrayM29318d, 24);
        if (c17581a.f56049a0 != colorStateListM31232a) {
            c17581a.f56049a0 = colorStateListM31232a;
            c17581a.onStateChange(c17581a.getState());
        }
        ColorStateList colorStateListM31232a2 = C25116c.m31232a(context3, typedArrayM29318d, 11);
        if (c17581a.f56051b0 != colorStateListM31232a2) {
            c17581a.f56051b0 = colorStateListM31232a2;
            c17581a.onStateChange(c17581a.getState());
        }
        float dimension = typedArrayM29318d.getDimension(19, 0.0f);
        if (c17581a.f56053c0 != dimension) {
            c17581a.f56053c0 = dimension;
            c17581a.invalidateSelf();
            c17581a.m22327C();
        }
        if (typedArrayM29318d.hasValue(12)) {
            c17581a.m22333I(typedArrayM29318d.getDimension(12, 0.0f));
        }
        c17581a.m22338N(C25116c.m31232a(context3, typedArrayM29318d, 22));
        c17581a.m22339O(typedArrayM29318d.getDimension(23, 0.0f));
        c17581a.m22348X(C25116c.m31232a(context3, typedArrayM29318d, 36));
        String text = typedArrayM29318d.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(c17581a.f56063h0, text);
        C22981u c22981u = c17581a.f56036N0;
        if (!zEquals) {
            c17581a.f56063h0 = text;
            c22981u.f76849e = true;
            c17581a.invalidateSelf();
            c17581a.m22327C();
        }
        C25117d c25117d = (!typedArrayM29318d.hasValue(0) || (resourceId = typedArrayM29318d.getResourceId(0, 0)) == 0) ? null : new C25117d(context3, resourceId);
        c25117d.f85694k = typedArrayM29318d.getDimension(1, c25117d.f85694k);
        c22981u.m29314b(c25117d, context3);
        int i11 = typedArrayM29318d.getInt(3, 0);
        if (i11 == 1) {
            c17581a.f56058e1 = TextUtils.TruncateAt.START;
        } else if (i11 == 2) {
            c17581a.f56058e1 = TextUtils.TruncateAt.MIDDLE;
        } else if (i11 == 3) {
            c17581a.f56058e1 = TextUtils.TruncateAt.END;
        }
        c17581a.m22337M(typedArrayM29318d.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            c17581a.m22337M(typedArrayM29318d.getBoolean(15, false));
        }
        c17581a.m22334J(C25116c.m31235d(context3, typedArrayM29318d, 14));
        if (typedArrayM29318d.hasValue(17)) {
            c17581a.m22336L(C25116c.m31232a(context3, typedArrayM29318d, 17));
        }
        c17581a.m22335K(typedArrayM29318d.getDimension(16, -1.0f));
        c17581a.m22345U(typedArrayM29318d.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            c17581a.m22345U(typedArrayM29318d.getBoolean(26, false));
        }
        c17581a.m22340P(C25116c.m31235d(context3, typedArrayM29318d, 25));
        c17581a.m22344T(C25116c.m31232a(context3, typedArrayM29318d, 30));
        c17581a.m22342R(typedArrayM29318d.getDimension(28, 0.0f));
        c17581a.m22329E(typedArrayM29318d.getBoolean(6, false));
        c17581a.m22332H(typedArrayM29318d.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            c17581a.m22332H(typedArrayM29318d.getBoolean(8, false));
        }
        c17581a.m22330F(C25116c.m31235d(context3, typedArrayM29318d, 7));
        if (typedArrayM29318d.hasValue(9)) {
            c17581a.m22331G(C25116c.m31232a(context3, typedArrayM29318d, 9));
        }
        c17581a.f56080x0 = C7835h.m10268a(context3, typedArrayM29318d, 39);
        c17581a.f56081y0 = C7835h.m10268a(context3, typedArrayM29318d, 33);
        float dimension2 = typedArrayM29318d.getDimension(21, 0.0f);
        if (c17581a.f56082z0 != dimension2) {
            c17581a.f56082z0 = dimension2;
            c17581a.invalidateSelf();
            c17581a.m22327C();
        }
        c17581a.m22347W(typedArrayM29318d.getDimension(35, 0.0f));
        c17581a.m22346V(typedArrayM29318d.getDimension(34, 0.0f));
        float dimension3 = typedArrayM29318d.getDimension(41, 0.0f);
        if (c17581a.f56025C0 != dimension3) {
            c17581a.f56025C0 = dimension3;
            c17581a.invalidateSelf();
            c17581a.m22327C();
        }
        float dimension4 = typedArrayM29318d.getDimension(40, 0.0f);
        if (c17581a.f56026D0 != dimension4) {
            c17581a.f56026D0 = dimension4;
            c17581a.invalidateSelf();
            c17581a.m22327C();
        }
        c17581a.m22343S(typedArrayM29318d.getDimension(29, 0.0f));
        c17581a.m22341Q(typedArrayM29318d.getDimension(27, 0.0f));
        float dimension5 = typedArrayM29318d.getDimension(13, 0.0f);
        if (c17581a.f56029G0 != dimension5) {
            c17581a.f56029G0 = dimension5;
            c17581a.invalidateSelf();
            c17581a.m22327C();
        }
        c17581a.f56062g1 = typedArrayM29318d.getDimensionPixelSize(4, Log.LOG_LEVEL_OFF);
        typedArrayM29318d.recycle();
        C22984x.m29315a(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        C22984x.m29316b(context2, attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        this.f56001L = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.f56003Q = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(C22957A.m29277c(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(c17581a);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        c17581a.m666l(C24861E.d.m30935d(this));
        C22984x.m29315a(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        C22984x.m29316b(context2, attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.f56005U = new C17580b(this);
        m22318e();
        if (!zHasValue) {
            setOutlineProvider(new C19173b(this));
        }
        setChecked(this.f56016l);
        setText(c17581a.f56063h0);
        setEllipsize(c17581a.f56058e1);
        m22321h();
        if (!this.f56010e.f56060f1) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m22320g();
        if (this.f56001L) {
            setMinHeight(this.f56003Q);
        }
        this.f56002M = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: if.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip chip = this.f61408a;
                InterfaceC22969i.a<Chip> aVar = chip.f56015k;
                if (aVar != null) {
                    C22962b c22962b = ((C22961a) aVar).f76679a;
                    if (!z10 ? c22962b.m29285e(chip, c22962b.f76684e) : c22962b.m29281a(chip)) {
                        c22962b.m29284d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f56014j;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
                }
            }
        });
    }

    public void setCheckedIconVisible(boolean z10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22332H(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            c17581a.m22337M(z10);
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
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            Context context2 = c17581a.f56030H0;
            c17581a.f56036N0.m29314b(new C25117d(context2, i10), context2);
        }
        m22321h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        C17581a c17581a = this.f56010e;
        if (c17581a != null) {
            Context context = c17581a.f56030H0;
            c17581a.f56036N0.m29314b(new C25117d(context, i10), context);
        }
        m22321h();
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17579a extends AbstractC23577g {
        public C17579a() {
        }

        @Override // p903uj.AbstractC23577g
        /* JADX INFO: renamed from: b */
        public final void mo22323b(Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            C17581a c17581a = chip.f56010e;
            chip.setText(c17581a.f56060f1 ? c17581a.f56063h0 : chip.getText());
            chip.requestLayout();
            chip.invalidate();
        }

        @Override // p903uj.AbstractC23577g
        /* JADX INFO: renamed from: a */
        public final void mo22322a(int i10) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // p821q.C21708f, android.view.View
    public void setBackgroundResource(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }
}
