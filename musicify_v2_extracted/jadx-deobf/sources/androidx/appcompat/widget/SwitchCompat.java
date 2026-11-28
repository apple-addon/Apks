package androidx.appcompat.widget;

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
import androidx.emoji2.text.C8975c;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p024B2.C0226f;
import p041Bj.C0433a;
import p701j.C19253a;
import p742l2.C20117a;
import p768n.C20713a;
import p821q.C21678F;
import p821q.C21690S;
import p821q.C21695X;
import p821q.C21714l;
import p821q.C21727y;
import p943x2.C24859C;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: w0 */
    public static final C8645a f30117w0 = new C8645a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: x0 */
    public static final int[] f30118x0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: H */
    public boolean f30119H;

    /* JADX INFO: renamed from: L */
    public CharSequence f30120L;

    /* JADX INFO: renamed from: M */
    public CharSequence f30121M;

    /* JADX INFO: renamed from: Q */
    public CharSequence f30122Q;

    /* JADX INFO: renamed from: T */
    public CharSequence f30123T;

    /* JADX INFO: renamed from: U */
    public boolean f30124U;

    /* JADX INFO: renamed from: V */
    public int f30125V;

    /* JADX INFO: renamed from: W */
    public final int f30126W;

    /* JADX INFO: renamed from: a */
    public Drawable f30127a;

    /* JADX INFO: renamed from: a0 */
    public float f30128a0;

    /* JADX INFO: renamed from: b */
    public ColorStateList f30129b;

    /* JADX INFO: renamed from: b0 */
    public float f30130b0;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f30131c;

    /* JADX INFO: renamed from: c0 */
    public final VelocityTracker f30132c0;

    /* JADX INFO: renamed from: d */
    public boolean f30133d;

    /* JADX INFO: renamed from: d0 */
    public final int f30134d0;

    /* JADX INFO: renamed from: e */
    public boolean f30135e;

    /* JADX INFO: renamed from: e0 */
    public float f30136e0;

    /* JADX INFO: renamed from: f */
    public Drawable f30137f;

    /* JADX INFO: renamed from: f0 */
    public int f30138f0;

    /* JADX INFO: renamed from: g */
    public ColorStateList f30139g;

    /* JADX INFO: renamed from: g0 */
    public int f30140g0;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f30141h;

    /* JADX INFO: renamed from: h0 */
    public int f30142h0;

    /* JADX INFO: renamed from: i0 */
    public int f30143i0;

    /* JADX INFO: renamed from: j */
    public boolean f30144j;

    /* JADX INFO: renamed from: j0 */
    public int f30145j0;

    /* JADX INFO: renamed from: k */
    public boolean f30146k;

    /* JADX INFO: renamed from: k0 */
    public int f30147k0;

    /* JADX INFO: renamed from: l */
    public int f30148l;

    /* JADX INFO: renamed from: l0 */
    public int f30149l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f30150m0;

    /* JADX INFO: renamed from: n0 */
    public final TextPaint f30151n0;

    /* JADX INFO: renamed from: o0 */
    public final ColorStateList f30152o0;

    /* JADX INFO: renamed from: p0 */
    public StaticLayout f30153p0;

    /* JADX INFO: renamed from: q0 */
    public StaticLayout f30154q0;

    /* JADX INFO: renamed from: r0 */
    public final C20713a f30155r0;

    /* JADX INFO: renamed from: s0 */
    public ObjectAnimator f30156s0;

    /* JADX INFO: renamed from: t0 */
    public C21714l f30157t0;

    /* JADX INFO: renamed from: u0 */
    public C8646b f30158u0;

    /* JADX INFO: renamed from: v0 */
    public final Rect f30159v0;

    /* JADX INFO: renamed from: x */
    public int f30160x;

    /* JADX INFO: renamed from: y */
    public int f30161y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.SwitchCompat$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8645a extends Property<SwitchCompat, Float> {
        @Override // android.util.Property
        public final Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f30136e0);
        }

        @Override // android.util.Property
        public final void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SwitchCompat$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8646b extends C8975c.e {

        /* JADX INFO: renamed from: a */
        public final WeakReference f30162a;

        public C8646b(SwitchCompat switchCompat) {
            this.f30162a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.C8975c.e
        /* JADX INFO: renamed from: a */
        public final void mo3118a() {
            SwitchCompat switchCompat = (SwitchCompat) this.f30162a.get();
            if (switchCompat != null) {
                switchCompat.m11320c();
            }
        }

        @Override // androidx.emoji2.text.C8975c.e
        /* JADX INFO: renamed from: b */
        public final void mo3119b() {
            SwitchCompat switchCompat = (SwitchCompat) this.f30162a.get();
            if (switchCompat != null) {
                switchCompat.m11320c();
            }
        }
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private C21714l getEmojiTextViewHelper() {
        if (this.f30157t0 == null) {
            this.f30157t0 = new C21714l(this);
        }
        return this.f30157t0;
    }

    private boolean getTargetCheckedState() {
        return this.f30136e0 > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.f30136e0 : this.f30136e0) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f30137f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f30159v0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f30127a;
        Rect rectM28337b = drawable2 != null ? C21678F.m28337b(drawable2) : C21678F.f70365c;
        return ((((this.f30138f0 - this.f30142h0) - rect.left) - rect.right) - rectM28337b.left) - rectM28337b.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f30122Q = charSequence;
        C21714l emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodMo8613e = emojiTextViewHelper.f70549b.f21066a.mo8613e(this.f30155r0);
        if (transformationMethodMo8613e != null) {
            charSequence = transformationMethodMo8613e.getTransformation(charSequence, this);
        }
        this.f30123T = charSequence;
        this.f30154q0 = null;
        if (this.f30124U) {
            m11321d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f30120L = charSequence;
        C21714l emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodMo8613e = emojiTextViewHelper.f70549b.f21066a.mo8613e(this.f30155r0);
        if (transformationMethodMo8613e != null) {
            charSequence = transformationMethodMo8613e.getTransformation(charSequence, this);
        }
        this.f30121M = charSequence;
        this.f30153p0 = null;
        if (this.f30124U) {
            m11321d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11318a() {
        Drawable drawable = this.f30127a;
        if (drawable != null) {
            if (this.f30133d || this.f30135e) {
                Drawable drawableMutate = drawable.mutate();
                this.f30127a = drawableMutate;
                if (this.f30133d) {
                    drawableMutate.setTintList(this.f30129b);
                }
                if (this.f30135e) {
                    this.f30127a.setTintMode(this.f30131c);
                }
                if (this.f30127a.isStateful()) {
                    this.f30127a.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11319b() {
        Drawable drawable = this.f30137f;
        if (drawable != null) {
            if (this.f30144j || this.f30146k) {
                Drawable drawableMutate = drawable.mutate();
                this.f30137f = drawableMutate;
                if (this.f30144j) {
                    drawableMutate.setTintList(this.f30139g);
                }
                if (this.f30146k) {
                    this.f30137f.setTintMode(this.f30141h);
                }
                if (this.f30137f.isStateful()) {
                    this.f30137f.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11320c() {
        setTextOnInternal(this.f30120L);
        setTextOffInternal(this.f30122Q);
        requestLayout();
    }

    /* JADX INFO: renamed from: d */
    public final void m11321d() {
        if (this.f30158u0 == null && this.f30157t0.f70549b.f21066a.mo8610b() && C8975c.m12122d()) {
            C8975c c8975cM12121a = C8975c.m12121a();
            int iM12124c = c8975cM12121a.m12124c();
            if (iM12124c == 3 || iM12124c == 0) {
                C8646b c8646b = new C8646b(this);
                this.f30158u0 = c8646b;
                c8975cM12121a.m12128h(c8646b);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i10;
        int i11;
        int i12 = this.f30143i0;
        int i13 = this.f30145j0;
        int i14 = this.f30147k0;
        int i15 = this.f30149l0;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f30127a;
        Rect rectM28337b = drawable != null ? C21678F.m28337b(drawable) : C21678F.f70365c;
        Drawable drawable2 = this.f30137f;
        Rect rect = this.f30159v0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectM28337b != null) {
                int i17 = rectM28337b.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectM28337b.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectM28337b.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectM28337b.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f30137f.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f30137f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f30127a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.f30142h0 + rect.right;
            this.f30127a.setBounds(i24, i13, i25, i15);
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
        Drawable drawable = this.f30127a;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
        Drawable drawable2 = this.f30137f;
        if (drawable2 != null) {
            drawable2.setHotspot(f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f30127a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f30137f;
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
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f30138f0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f30161y : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f30138f0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f30161y : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0226f.m471c(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f30124U;
    }

    public boolean getSplitTrack() {
        return this.f30119H;
    }

    public int getSwitchMinWidth() {
        return this.f30160x;
    }

    public int getSwitchPadding() {
        return this.f30161y;
    }

    public CharSequence getTextOff() {
        return this.f30122Q;
    }

    public CharSequence getTextOn() {
        return this.f30120L;
    }

    public Drawable getThumbDrawable() {
        return this.f30127a;
    }

    public final float getThumbPosition() {
        return this.f30136e0;
    }

    public int getThumbTextPadding() {
        return this.f30148l;
    }

    public ColorStateList getThumbTintList() {
        return this.f30129b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f30131c;
    }

    public Drawable getTrackDrawable() {
        return this.f30137f;
    }

    public ColorStateList getTrackTintList() {
        return this.f30139g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f30141h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f30127a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f30137f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f30156s0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f30156s0.end();
        this.f30156s0 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f30118x0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f30137f;
        Rect rect = this.f30159v0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.f30145j0;
        int i11 = this.f30149l0;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f30127a;
        if (drawable != null) {
            if (!this.f30119H || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM28337b = C21678F.m28337b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM28337b.left;
                rect.right -= rectM28337b.right;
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
        StaticLayout staticLayout = getTargetCheckedState() ? this.f30153p0 : this.f30154q0;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f30152o0;
            TextPaint textPaint = this.f30151n0;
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
        if (this.f30127a != null) {
            Drawable drawable = this.f30137f;
            Rect rect = this.f30159v0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM28337b = C21678F.m28337b(this.f30127a);
            iMax = Math.max(0, rectM28337b.left - rect.left);
            iMax2 = Math.max(0, rectM28337b.right - rect.right);
        } else {
            iMax = 0;
        }
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f30138f0 + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f30138f0) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i14 = this.f30140g0;
            int i15 = height2 - (i14 / 2);
            height = i14 + i15;
            paddingTop = i15;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.f30140g0 + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.f30140g0;
        }
        this.f30143i0 = paddingLeft;
        this.f30145j0 = paddingTop;
        this.f30149l0 = height;
        this.f30147k0 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.f30124U) {
            StaticLayout staticLayout = this.f30153p0;
            TextPaint textPaint = this.f30151n0;
            if (staticLayout == null) {
                CharSequence charSequence = this.f30121M;
                this.f30153p0 = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f30154q0 == null) {
                CharSequence charSequence2 = this.f30123T;
                this.f30154q0 = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f30127a;
        Rect rect = this.f30159v0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f30127a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f30127a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f30124U) {
            iMax = (this.f30148l * 2) + Math.max(this.f30153p0.getWidth(), this.f30154q0.getWidth());
        } else {
            iMax = 0;
        }
        this.f30142h0 = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f30137f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f30137f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f30127a;
        if (drawable3 != null) {
            Rect rectM28337b = C21678F.m28337b(drawable3);
            iMax2 = Math.max(iMax2, rectM28337b.left);
            iMax3 = Math.max(iMax3, rectM28337b.right);
        }
        int iMax4 = this.f30150m0 ? Math.max(this.f30160x, (this.f30142h0 * 2) + iMax2 + iMax3) : this.f30160x;
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f30138f0 = iMax4;
        this.f30140g0 = iMax5;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f30120L : this.f30122Q;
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
        VelocityTracker velocityTracker = this.f30132c0;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f30126W;
        if (actionMasked != 0) {
            float f11 = 0.0f;
            if (actionMasked == 1) {
                if (this.f30125V == 2) {
                    this.f30125V = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f30134d0) {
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
                this.f30125V = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i11 = this.f30125V;
                if (i11 == 1) {
                    float x10 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    float f12 = i10;
                    if (Math.abs(x10 - this.f30128a0) > f12 || Math.abs(y10 - this.f30130b0) > f12) {
                        this.f30125V = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f30128a0 = x10;
                        this.f30130b0 = y10;
                        return true;
                    }
                } else if (i11 == 2) {
                    float x11 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f13 = x11 - this.f30128a0;
                    if (thumbScrollRange != 0) {
                        f10 = f13 / thumbScrollRange;
                    } else {
                        f10 = f13 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (getLayoutDirection() == 1) {
                        f10 = -f10;
                    }
                    float f14 = this.f30136e0;
                    float f15 = f10 + f14;
                    if (f15 >= 0.0f) {
                        f11 = f15 > 1.0f ? 1.0f : f15;
                    }
                    if (f11 != f14) {
                        this.f30128a0 = x11;
                        setThumbPosition(f11);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f30125V == 2) {
                    this.f30125V = 0;
                    if (motionEvent.getAction() == 1) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f30134d0) {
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
                this.f30125V = 0;
                velocityTracker.clear();
            }
        } else {
            float x12 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (isEnabled() && this.f30127a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f30127a;
                Rect rect = this.f30159v0;
                drawable.getPadding(rect);
                int i12 = this.f30145j0 - i10;
                int i13 = (this.f30143i0 + thumbOffset) - i10;
                int i14 = this.f30142h0 + i13 + rect.left + rect.right + i10;
                int i15 = this.f30149l0 + i10;
                if (x12 > i13 && x12 < i14 && y11 > i12 && y11 < i15) {
                    this.f30125V = 1;
                    this.f30128a0 = x12;
                    this.f30130b0 = y11;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m28419c(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            Object string = this.f30120L;
            if (string == null) {
                string = getResources().getString(com.apple.android.music.R.string.abc_capital_on);
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            new C24859C(com.apple.android.music.R.id.tag_state_description, CharSequence.class, 64, 30).m30929c(this, string);
        } else {
            Object string2 = this.f30122Q;
            if (string2 == null) {
                string2 = getResources().getString(com.apple.android.music.R.string.abc_capital_off);
            }
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            new C24859C(com.apple.android.music.R.id.tag_state_description, CharSequence.class, 64, 30).m30929c(this, string2);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.f30156s0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f30117w0, zIsChecked ? 1.0f : 0.0f);
        this.f30156s0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f30156s0.setAutoCancel(true);
        this.f30156s0.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m28420d(z10);
        setTextOnInternal(this.f30120L);
        setTextOffInternal(this.f30122Q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z10) {
        this.f30150m0 = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m28417a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f30124U != z10) {
            this.f30124U = z10;
            requestLayout();
            if (z10) {
                m11321d();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f30119H = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f30160x = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f30161y = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f30151n0;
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
        Object string = this.f30122Q;
        if (string == null) {
            string = getResources().getString(com.apple.android.music.R.string.abc_capital_off);
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        new C24859C(com.apple.android.music.R.id.tag_state_description, CharSequence.class, 64, 30).m30929c(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            Object string = this.f30120L;
            if (string == null) {
                string = getResources().getString(com.apple.android.music.R.string.abc_capital_on);
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            new C24859C(com.apple.android.music.R.id.tag_state_description, CharSequence.class, 64, 30).m30929c(this, string);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f30127a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f30127a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f10) {
        this.f30136e0 = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(C0433a.m810f(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f30148l = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f30129b = colorStateList;
        this.f30133d = true;
        m11318a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f30131c = mode;
        this.f30135e = true;
        m11318a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f30137f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f30137f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(C0433a.m810f(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f30139g = colorStateList;
        this.f30144j = true;
        m11319b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f30141h = mode;
        this.f30146k = true;
        m11319b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f30127a || drawable == this.f30137f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i10) {
        Typeface typeface;
        Typeface typefaceCreate;
        int resourceId;
        super(context, attributeSet, i10);
        this.f30129b = null;
        this.f30131c = null;
        this.f30133d = false;
        this.f30135e = false;
        this.f30139g = null;
        this.f30141h = null;
        this.f30144j = false;
        this.f30146k = false;
        this.f30132c0 = VelocityTracker.obtain();
        this.f30150m0 = true;
        this.f30159v0 = new Rect();
        C21690S.m28373a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f30151n0 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = C19253a.f61535x;
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, iArr, i10);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(this, context, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        Drawable drawableM28382b = c21695xM28380f.m28382b(2);
        this.f30127a = drawableM28382b;
        if (drawableM28382b != null) {
            drawableM28382b.setCallback(this);
        }
        Drawable drawableM28382b2 = c21695xM28380f.m28382b(11);
        this.f30137f = drawableM28382b2;
        if (drawableM28382b2 != null) {
            drawableM28382b2.setCallback(this);
        }
        TypedArray typedArray = c21695xM28380f.f70481b;
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f30124U = typedArray.getBoolean(3, true);
        this.f30148l = typedArray.getDimensionPixelSize(8, 0);
        this.f30160x = typedArray.getDimensionPixelSize(5, 0);
        this.f30161y = typedArray.getDimensionPixelSize(6, 0);
        this.f30119H = typedArray.getBoolean(4, false);
        ColorStateList colorStateListM28381a = c21695xM28380f.m28381a(9);
        if (colorStateListM28381a != null) {
            this.f30129b = colorStateListM28381a;
            this.f30133d = true;
        }
        PorterDuff.Mode modeM28338c = C21678F.m28338c(typedArray.getInt(10, -1), null);
        if (this.f30131c != modeM28338c) {
            this.f30131c = modeM28338c;
            this.f30135e = true;
        }
        if (this.f30133d || this.f30135e) {
            m11318a();
        }
        ColorStateList colorStateListM28381a2 = c21695xM28380f.m28381a(12);
        if (colorStateListM28381a2 != null) {
            this.f30139g = colorStateListM28381a2;
            this.f30144j = true;
        }
        PorterDuff.Mode modeM28338c2 = C21678F.m28338c(typedArray.getInt(13, -1), null);
        if (this.f30141h != modeM28338c2) {
            this.f30141h = modeM28338c2;
            this.f30146k = true;
        }
        if (this.f30144j || this.f30146k) {
            m11319b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, C19253a.f61536y);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = C20117a.m26662b(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f30152o0 = colorStateList;
            } else {
                this.f30152o0 = getTextColors();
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
                C20713a c20713a = new C20713a();
                c20713a.f67302a = context2.getResources().getConfiguration().locale;
                this.f30155r0 = c20713a;
            } else {
                this.f30155r0 = null;
            }
            setTextOnInternal(this.f30120L);
            setTextOffInternal(this.f30122Q);
            typedArrayObtainStyledAttributes.recycle();
        }
        new C21727y(this).m28449f(attributeSet, i10);
        c21695xM28380f.m28385g();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f30126W = viewConfiguration.getScaledTouchSlop();
        this.f30134d0 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m28418b(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
