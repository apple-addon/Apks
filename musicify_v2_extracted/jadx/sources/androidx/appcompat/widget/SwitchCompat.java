package androidx.appcompat.widget;

import B2.f;
import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p330q.C5733l;
import p330q.C5745y;
import p330q.F;
import p330q.S;
import p330q.X;
import p468x2.C;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final a f29686w0 = new a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int[] f29687x0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f29688H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public CharSequence f29689L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public CharSequence f29690M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public CharSequence f29691Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public CharSequence f29692T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f29693U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f29694V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f29695W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f29696a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f29697a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f29698b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f29699b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f29700c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final VelocityTracker f29701c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29702d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f29703d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29704e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f29705e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f29706f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f29707f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f29708g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f29709g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f29710h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f29711h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f29712i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f29713j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f29714j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29715k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f29716k0;
    public int l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f29717l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f29718m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final TextPaint f29719n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ColorStateList f29720o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public StaticLayout f29721p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public StaticLayout f29722q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final p269n.a f29723r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public ObjectAnimator f29724s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public C5733l f29725t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public b f29726u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final Rect f29727v0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29728x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29729y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<SwitchCompat, Float> {
        @Override // android.util.Property
        public final Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f29705e0);
        }

        @Override // android.util.Property
        public final void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends androidx.emoji2.text.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f29730a;

        public b(SwitchCompat switchCompat) {
            this.f29730a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.c.e
        public final void a() {
            SwitchCompat switchCompat = (SwitchCompat) this.f29730a.get();
            if (switchCompat != null) {
                switchCompat.c();
            }
        }

        @Override // androidx.emoji2.text.c.e
        public final void b() {
            SwitchCompat switchCompat = (SwitchCompat) this.f29730a.get();
            if (switchCompat != null) {
                switchCompat.c();
            }
        }
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private C5733l getEmojiTextViewHelper() {
        if (this.f29725t0 == null) {
            this.f29725t0 = new C5733l(this);
        }
        return this.f29725t0;
    }

    private boolean getTargetCheckedState() {
        return this.f29705e0 > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.f29705e0 : this.f29705e0) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f29706f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f29727v0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f29696a;
        Rect rectB = drawable2 != null ? F.b(drawable2) : F.f68673c;
        return ((((this.f29707f0 - this.f29711h0) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f29691Q = charSequence;
        C5733l emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodE = emojiTextViewHelper.f68854b.f20803a.e(this.f29723r0);
        if (transformationMethodE != null) {
            charSequence = transformationMethodE.getTransformation(charSequence, this);
        }
        this.f29692T = charSequence;
        this.f29722q0 = null;
        if (this.f29693U) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f29689L = charSequence;
        C5733l emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodE = emojiTextViewHelper.f68854b.f20803a.e(this.f29723r0);
        if (transformationMethodE != null) {
            charSequence = transformationMethodE.getTransformation(charSequence, this);
        }
        this.f29690M = charSequence;
        this.f29721p0 = null;
        if (this.f29693U) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f29696a;
        if (drawable != null) {
            if (this.f29702d || this.f29704e) {
                Drawable drawableMutate = drawable.mutate();
                this.f29696a = drawableMutate;
                if (this.f29702d) {
                    drawableMutate.setTintList(this.f29698b);
                }
                if (this.f29704e) {
                    this.f29696a.setTintMode(this.f29700c);
                }
                if (this.f29696a.isStateful()) {
                    this.f29696a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f29706f;
        if (drawable != null) {
            if (this.f29713j || this.f29715k) {
                Drawable drawableMutate = drawable.mutate();
                this.f29706f = drawableMutate;
                if (this.f29713j) {
                    drawableMutate.setTintList(this.f29708g);
                }
                if (this.f29715k) {
                    this.f29706f.setTintMode(this.f29710h);
                }
                if (this.f29706f.isStateful()) {
                    this.f29706f.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f29689L);
        setTextOffInternal(this.f29691Q);
        requestLayout();
    }

    public final void d() {
        if (this.f29726u0 == null && this.f29725t0.f68854b.f20803a.b() && androidx.emoji2.text.c.d()) {
            androidx.emoji2.text.c cVarA = androidx.emoji2.text.c.a();
            int iC = cVarA.c();
            if (iC == 3 || iC == 0) {
                b bVar = new b(this);
                this.f29726u0 = bVar;
                cVarA.h(bVar);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i10;
        int i11;
        int i12 = this.f29712i0;
        int i13 = this.f29714j0;
        int i14 = this.f29716k0;
        int i15 = this.f29717l0;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f29696a;
        Rect rectB = drawable != null ? F.b(drawable) : F.f68673c;
        Drawable drawable2 = this.f29706f;
        Rect rect = this.f29727v0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectB != null) {
                int i17 = rectB.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectB.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectB.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectB.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f29706f.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f29706f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f29696a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.f29711h0 + rect.right;
            this.f29696a.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f29696a;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
        Drawable drawable2 = this.f29706f;
        if (drawable2 != null) {
            drawable2.setHotspot(f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f29696a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f29706f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f29707f0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f29729y : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f29707f0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f29729y : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return f.c(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f29693U;
    }

    public boolean getSplitTrack() {
        return this.f29688H;
    }

    public int getSwitchMinWidth() {
        return this.f29728x;
    }

    public int getSwitchPadding() {
        return this.f29729y;
    }

    public CharSequence getTextOff() {
        return this.f29691Q;
    }

    public CharSequence getTextOn() {
        return this.f29689L;
    }

    public Drawable getThumbDrawable() {
        return this.f29696a;
    }

    public final float getThumbPosition() {
        return this.f29705e0;
    }

    public int getThumbTextPadding() {
        return this.l;
    }

    public ColorStateList getThumbTintList() {
        return this.f29698b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f29700c;
    }

    public Drawable getTrackDrawable() {
        return this.f29706f;
    }

    public ColorStateList getTrackTintList() {
        return this.f29708g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f29710h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f29696a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f29706f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f29724s0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f29724s0.end();
        this.f29724s0 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f29687x0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f29706f;
        Rect rect = this.f29727v0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.f29714j0;
        int i11 = this.f29717l0;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f29696a;
        if (drawable != null) {
            if (!this.f29688H || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = F.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f29721p0 : this.f29722q0;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f29720o0;
            TextPaint textPaint = this.f29719n0;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i12 + i13) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.f29696a != null) {
            Drawable drawable = this.f29706f;
            Rect rect = this.f29727v0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = F.b(this.f29696a);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f29707f0 + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f29707f0) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i14 = this.f29709g0;
            int i15 = height2 - (i14 / 2);
            height = i14 + i15;
            paddingTop = i15;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.f29709g0 + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.f29709g0;
        }
        this.f29712i0 = paddingLeft;
        this.f29714j0 = paddingTop;
        this.f29717l0 = height;
        this.f29716k0 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.f29693U) {
            StaticLayout staticLayout = this.f29721p0;
            TextPaint textPaint = this.f29719n0;
            if (staticLayout == null) {
                CharSequence charSequence = this.f29690M;
                this.f29721p0 = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f29722q0 == null) {
                CharSequence charSequence2 = this.f29692T;
                this.f29722q0 = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f29696a;
        Rect rect = this.f29727v0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f29696a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f29696a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f29693U) {
            iMax = (this.l * 2) + Math.max(this.f29721p0.getWidth(), this.f29722q0.getWidth());
        } else {
            iMax = 0;
        }
        this.f29711h0 = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f29706f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f29706f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f29696a;
        if (drawable3 != null) {
            Rect rectB = F.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        int iMax4 = this.f29718m0 ? Math.max(this.f29728x, (this.f29711h0 * 2) + iMax2 + iMax3) : this.f29728x;
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f29707f0 = iMax4;
        this.f29709g0 = iMax5;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f29689L : this.f29691Q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f10;
        VelocityTracker velocityTracker = this.f29701c0;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f29695W;
        if (actionMasked != 0) {
            float f11 = 0.0f;
            if (actionMasked == 1) {
                if (this.f29694V == 2) {
                    this.f29694V = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f29703d0) {
                            targetCheckedState = getLayoutDirection() == 1 ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f29694V = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i11 = this.f29694V;
                if (i11 == 1) {
                    float x10 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    float f12 = i10;
                    if (Math.abs(x10 - this.f29697a0) > f12 || Math.abs(y10 - this.f29699b0) > f12) {
                        this.f29694V = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f29697a0 = x10;
                        this.f29699b0 = y10;
                        return true;
                    }
                } else if (i11 == 2) {
                    float x11 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f13 = x11 - this.f29697a0;
                    if (thumbScrollRange != 0) {
                        f10 = f13 / thumbScrollRange;
                    } else {
                        f10 = f13 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (getLayoutDirection() == 1) {
                        f10 = -f10;
                    }
                    float f14 = this.f29705e0;
                    float f15 = f10 + f14;
                    if (f15 >= 0.0f) {
                        f11 = f15 > 1.0f ? 1.0f : f15;
                    }
                    if (f11 != f14) {
                        this.f29697a0 = x11;
                        setThumbPosition(f11);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f29694V == 2) {
                    this.f29694V = 0;
                    if (motionEvent.getAction() == 1) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f29703d0) {
                            targetCheckedState = getTargetCheckedState();
                        } else if (getLayoutDirection() == 1) {
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f29694V = 0;
                velocityTracker.clear();
            }
        } else {
            float x12 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (isEnabled() && this.f29696a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f29696a;
                Rect rect = this.f29727v0;
                drawable.getPadding(rect);
                int i12 = this.f29714j0 - i10;
                int i13 = (this.f29712i0 + thumbOffset) - i10;
                int i14 = this.f29711h0 + i13 + rect.left + rect.right + i10;
                int i15 = this.f29717l0 + i10;
                if (x12 > i13 && x12 < i14 && y11 > i12 && y11 < i15) {
                    this.f29694V = 1;
                    this.f29697a0 = x12;
                    this.f29699b0 = y11;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            Object string = this.f29689L;
            if (string == null) {
                string = getResources().getString(com.apple.android.music.R.string.abc_capital_on);
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            new C(com.apple.android.music.R.id.tag_state_description, CharSequence.class, 64, 30).c(this, string);
        } else {
            Object string2 = this.f29691Q;
            if (string2 == null) {
                string2 = getResources().getString(com.apple.android.music.R.string.abc_capital_off);
            }
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            new C(com.apple.android.music.R.id.tag_state_description, CharSequence.class, 64, 30).c(this, string2);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.f29724s0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f29686w0, zIsChecked ? 1.0f : 0.0f);
        this.f29724s0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f29724s0.setAutoCancel(true);
        this.f29724s0.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
        setTextOnInternal(this.f29689L);
        setTextOffInternal(this.f29691Q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z10) {
        this.f29718m0 = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f29693U != z10) {
            this.f29693U = z10;
            requestLayout();
            if (z10) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f29688H = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f29728x = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f29729y = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f29719n0;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        Object string = this.f29691Q;
        if (string == null) {
            string = getResources().getString(com.apple.android.music.R.string.abc_capital_off);
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        new C(com.apple.android.music.R.id.tag_state_description, CharSequence.class, 64, 30).c(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            Object string = this.f29689L;
            if (string == null) {
                string = getResources().getString(com.apple.android.music.R.string.abc_capital_on);
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            new C(com.apple.android.music.R.id.tag_state_description, CharSequence.class, 64, 30).c(this, string);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f29696a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f29696a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f10) {
        this.f29705e0 = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(Bj.a.f(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.l = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f29698b = colorStateList;
        this.f29702d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f29700c = mode;
        this.f29704e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f29706f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f29706f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(Bj.a.f(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f29708g = colorStateList;
        this.f29713j = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f29710h = mode;
        this.f29715k = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f29696a || drawable == this.f29706f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i10) {
        Typeface typeface;
        Typeface typefaceCreate;
        int resourceId;
        super(context, attributeSet, i10);
        this.f29698b = null;
        this.f29700c = null;
        this.f29702d = false;
        this.f29704e = false;
        this.f29708g = null;
        this.f29710h = null;
        this.f29713j = false;
        this.f29715k = false;
        this.f29701c0 = VelocityTracker.obtain();
        this.f29718m0 = true;
        this.f29727v0 = new Rect();
        S.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f29719n0 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = p191j.a.f59965x;
        X xF = X.f(context, attributeSet, iArr, i10);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.i.b(this, context, iArr, attributeSet, xF.f68786b, i10, 0);
        Drawable drawableB = xF.b(2);
        this.f29696a = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(this);
        }
        Drawable drawableB2 = xF.b(11);
        this.f29706f = drawableB2;
        if (drawableB2 != null) {
            drawableB2.setCallback(this);
        }
        TypedArray typedArray = xF.f68786b;
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f29693U = typedArray.getBoolean(3, true);
        this.l = typedArray.getDimensionPixelSize(8, 0);
        this.f29728x = typedArray.getDimensionPixelSize(5, 0);
        this.f29729y = typedArray.getDimensionPixelSize(6, 0);
        this.f29688H = typedArray.getBoolean(4, false);
        ColorStateList colorStateListA = xF.a(9);
        if (colorStateListA != null) {
            this.f29698b = colorStateListA;
            this.f29702d = true;
        }
        PorterDuff.Mode modeC = F.c(typedArray.getInt(10, -1), null);
        if (this.f29700c != modeC) {
            this.f29700c = modeC;
            this.f29704e = true;
        }
        if (this.f29702d || this.f29704e) {
            a();
        }
        ColorStateList colorStateListA2 = xF.a(12);
        if (colorStateListA2 != null) {
            this.f29708g = colorStateListA2;
            this.f29713j = true;
        }
        PorterDuff.Mode modeC2 = F.c(typedArray.getInt(13, -1), null);
        if (this.f29710h != modeC2) {
            this.f29710h = modeC2;
            this.f29715k = true;
        }
        if (this.f29713j || this.f29715k) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, p191j.a.f59966y);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = p235l2.a.b(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f29720o0 = colorStateList;
            } else {
                this.f29720o0 = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f10 = dimensionPixelSize;
                if (f10 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f10);
                    requestLayout();
                }
            }
            int i11 = typedArrayObtainStyledAttributes.getInt(1, -1);
            int i12 = typedArrayObtainStyledAttributes.getInt(2, -1);
            if (i11 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i11 != 2) {
                typeface = i11 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i12 > 0) {
                if (typeface == null) {
                    typefaceCreate = Typeface.defaultFromStyle(i12);
                } else {
                    typefaceCreate = Typeface.create(typeface, i12);
                }
                setSwitchTypeface(typefaceCreate);
                int i13 = (~(typefaceCreate != null ? typefaceCreate.getStyle() : 0)) & i12;
                textPaint.setFakeBoldText((i13 & 1) != 0);
                textPaint.setTextSkewX((2 & i13) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                p269n.a aVar = new p269n.a();
                aVar.f65646a = context2.getResources().getConfiguration().locale;
                this.f29723r0 = aVar;
            } else {
                this.f29723r0 = null;
            }
            setTextOnInternal(this.f29689L);
            setTextOffInternal(this.f29691Q);
            typedArrayObtainStyledAttributes.recycle();
        }
        new C5745y(this).f(attributeSet, i10);
        xF.g();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f29695W = viewConfiguration.getScaledTouchSlop();
        this.f29703d0 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
