package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.apple.android.music.library3.C12960X0;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import p037Bf.C0379a;
import p037Bf.C0382d;
import p037Bf.C0384f;
import p037Bf.C0385g;
import p037Bf.C0387i;
import p037Bf.C0388j;
import p037Bf.InterfaceC0381c;
import p041Bj.C0433a;
import p111F2.C1236a;
import p118F9.C1360f;
import p132G2.AbstractC1485a;
import p138G8.C1592m;
import p145Gf.C1681i;
import p145Gf.C1689q;
import p145Gf.C1691s;
import p145Gf.C1692t;
import p145Gf.C1693u;
import p145Gf.C1694v;
import p145Gf.C1698z;
import p145Gf.RunnableC1672A;
import p186If.C2395a;
import p279N5.C3874b0;
import p472We.C7477a;
import p491Xe.C7829b;
import p742l2.C20117a;
import p771n2.C20727a;
import p821q.C21673A;
import p821q.C21678F;
import p821q.C21695X;
import p821q.C21712j;
import p855rf.C22957A;
import p855rf.C22963c;
import p855rf.C22964d;
import p855rf.C22984x;
import p907v2.C23635a;
import p907v2.C23637c;
import p910v5.C23649f;
import p910v5.C23663t;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24879a;
import p956xf.C25115b;
import p956xf.C25116c;
import p965y2.C25281j;
import tf.C23338k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: e1 */
    public static final int[][] f56662e1 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A0 */
    public final Rect f56663A0;

    /* JADX INFO: renamed from: B0 */
    public final Rect f56664B0;

    /* JADX INFO: renamed from: C0 */
    public final RectF f56665C0;

    /* JADX INFO: renamed from: D0 */
    public Typeface f56666D0;

    /* JADX INFO: renamed from: E0 */
    public ColorDrawable f56667E0;

    /* JADX INFO: renamed from: F0 */
    public int f56668F0;

    /* JADX INFO: renamed from: G0 */
    public final LinkedHashSet<InterfaceC17687f> f56669G0;

    /* JADX INFO: renamed from: H */
    public InterfaceC17686e f56670H;

    /* JADX INFO: renamed from: H0 */
    public ColorDrawable f56671H0;

    /* JADX INFO: renamed from: I0 */
    public int f56672I0;

    /* JADX INFO: renamed from: J0 */
    public Drawable f56673J0;

    /* JADX INFO: renamed from: K0 */
    public ColorStateList f56674K0;

    /* JADX INFO: renamed from: L */
    public C21673A f56675L;

    /* JADX INFO: renamed from: L0 */
    public ColorStateList f56676L0;

    /* JADX INFO: renamed from: M */
    public int f56677M;

    /* JADX INFO: renamed from: M0 */
    public int f56678M0;

    /* JADX INFO: renamed from: N0 */
    public int f56679N0;

    /* JADX INFO: renamed from: O0 */
    public int f56680O0;

    /* JADX INFO: renamed from: P0 */
    public ColorStateList f56681P0;

    /* JADX INFO: renamed from: Q */
    public int f56682Q;

    /* JADX INFO: renamed from: Q0 */
    public int f56683Q0;

    /* JADX INFO: renamed from: R0 */
    public int f56684R0;

    /* JADX INFO: renamed from: S0 */
    public int f56685S0;

    /* JADX INFO: renamed from: T */
    public CharSequence f56686T;

    /* JADX INFO: renamed from: T0 */
    public int f56687T0;

    /* JADX INFO: renamed from: U */
    public boolean f56688U;

    /* JADX INFO: renamed from: U0 */
    public int f56689U0;

    /* JADX INFO: renamed from: V */
    public C21673A f56690V;

    /* JADX INFO: renamed from: V0 */
    public int f56691V0;

    /* JADX INFO: renamed from: W */
    public ColorStateList f56692W;

    /* JADX INFO: renamed from: W0 */
    public boolean f56693W0;

    /* JADX INFO: renamed from: X0 */
    public final C22963c f56694X0;

    /* JADX INFO: renamed from: Y0 */
    public boolean f56695Y0;

    /* JADX INFO: renamed from: Z0 */
    public boolean f56696Z0;

    /* JADX INFO: renamed from: a */
    public final FrameLayout f56697a;

    /* JADX INFO: renamed from: a0 */
    public int f56698a0;

    /* JADX INFO: renamed from: a1 */
    public ValueAnimator f56699a1;

    /* JADX INFO: renamed from: b */
    public final C1698z f56700b;

    /* JADX INFO: renamed from: b0 */
    public C23649f f56701b0;

    /* JADX INFO: renamed from: b1 */
    public boolean f56702b1;

    /* JADX INFO: renamed from: c */
    public final C17690a f56703c;

    /* JADX INFO: renamed from: c0 */
    public C23649f f56704c0;

    /* JADX INFO: renamed from: c1 */
    public boolean f56705c1;

    /* JADX INFO: renamed from: d */
    public EditText f56706d;

    /* JADX INFO: renamed from: d0 */
    public ColorStateList f56707d0;

    /* JADX INFO: renamed from: d1 */
    public boolean f56708d1;

    /* JADX INFO: renamed from: e */
    public CharSequence f56709e;

    /* JADX INFO: renamed from: e0 */
    public ColorStateList f56710e0;

    /* JADX INFO: renamed from: f */
    public int f56711f;

    /* JADX INFO: renamed from: f0 */
    public ColorStateList f56712f0;

    /* JADX INFO: renamed from: g */
    public int f56713g;

    /* JADX INFO: renamed from: g0 */
    public ColorStateList f56714g0;

    /* JADX INFO: renamed from: h */
    public int f56715h;

    /* JADX INFO: renamed from: h0 */
    public boolean f56716h0;

    /* JADX INFO: renamed from: i0 */
    public CharSequence f56717i0;

    /* JADX INFO: renamed from: j */
    public int f56718j;

    /* JADX INFO: renamed from: j0 */
    public boolean f56719j0;

    /* JADX INFO: renamed from: k */
    public final C1692t f56720k;

    /* JADX INFO: renamed from: k0 */
    public C0385g f56721k0;

    /* JADX INFO: renamed from: l */
    public boolean f56722l;

    /* JADX INFO: renamed from: l0 */
    public C0385g f56723l0;

    /* JADX INFO: renamed from: m0 */
    public StateListDrawable f56724m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f56725n0;

    /* JADX INFO: renamed from: o0 */
    public C0385g f56726o0;

    /* JADX INFO: renamed from: p0 */
    public C0385g f56727p0;

    /* JADX INFO: renamed from: q0 */
    public C0388j f56728q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f56729r0;

    /* JADX INFO: renamed from: s0 */
    public final int f56730s0;

    /* JADX INFO: renamed from: t0 */
    public int f56731t0;

    /* JADX INFO: renamed from: u0 */
    public int f56732u0;

    /* JADX INFO: renamed from: v0 */
    public int f56733v0;

    /* JADX INFO: renamed from: w0 */
    public int f56734w0;

    /* JADX INFO: renamed from: x */
    public int f56735x;

    /* JADX INFO: renamed from: x0 */
    public int f56736x0;

    /* JADX INFO: renamed from: y */
    public boolean f56737y;

    /* JADX INFO: renamed from: y0 */
    public int f56738y0;

    /* JADX INFO: renamed from: z0 */
    public int f56739z0;

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC17683b implements Runnable {
        public RunnableC17683b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CheckableImageButton checkableImageButton = TextInputLayout.this.f56703c.f56763g;
            checkableImageButton.performClick();
            checkableImageButton.jumpDrawablesToCurrentState();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C17684c implements ValueAnimator.AnimatorUpdateListener {
        public C17684c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f56694X0.m29301p(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17685d extends C24879a {

        /* JADX INFO: renamed from: d */
        public final TextInputLayout f56745d;

        public C17685d(TextInputLayout textInputLayout) {
            this.f56745d = textInputLayout;
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
            AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            TextInputLayout textInputLayout = this.f56745d;
            EditText editText = textInputLayout.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean z10 = textInputLayout.f56693W0;
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z11 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            C1698z c1698z = textInputLayout.f56700b;
            C21673A c21673a = c1698z.f5544b;
            if (c21673a.getVisibility() == 0) {
                accessibilityNodeInfo.setLabelFor(c21673a);
                accessibilityNodeInfo.setTraversalAfter(c21673a);
            } else {
                accessibilityNodeInfo.setTraversalAfter(c1698z.f5546d);
            }
            if (!zIsEmpty) {
                c25281j.m31346l(text);
            } else if (!TextUtils.isEmpty(string)) {
                c25281j.m31346l(string);
                if (!z10 && placeholderText != null) {
                    c25281j.m31346l(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c25281j.m31346l(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                accessibilityNodeInfo.setHintText(string);
                accessibilityNodeInfo.setShowingHintText(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
            if (z11) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfo.setError(error);
            }
            C21673A c21673a2 = textInputLayout.f56720k.f5518y;
            if (c21673a2 != null) {
                accessibilityNodeInfo.setLabelFor(c21673a2);
            }
            textInputLayout.f56703c.m22564b().mo2817n(c25281j);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: e */
        public final void mo13303e(View view, AccessibilityEvent accessibilityEvent) {
            super.mo13303e(view, accessibilityEvent);
            this.f56745d.f56703c.m22564b().mo2818o(accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17686e {
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17687f {
        /* JADX INFO: renamed from: a */
        void mo22561a(TextInputLayout textInputLayout);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17688g {
        /* JADX INFO: renamed from: a */
        void m22562a();
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17689h extends AbstractC1485a {
        public static final Parcelable.Creator<C17689h> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public CharSequence f56746c;

        /* JADX INFO: renamed from: d */
        public boolean f56747d;

        /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C17689h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C17689h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C17689h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C17689h[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C17689h(parcel, null);
            }
        }

        public C17689h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f56746c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f56747d = parcel.readInt() == 1;
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f56746c) + "}";
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f56746c, parcel, i10);
            parcel.writeInt(this.f56747d ? 1 : 0);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f56706d;
        if (!(editText instanceof AutoCompleteTextView) || C12960X0.m16705f(editText)) {
            return this.f56721k0;
        }
        int iM2155g = C1236a.m2155g(this.f56706d, com.apple.android.music.R.attr.colorControlHighlight);
        int i10 = this.f56731t0;
        int[][] iArr = f56662e1;
        if (i10 != 2) {
            if (i10 != 1) {
                return null;
            }
            C0385g c0385g = this.f56721k0;
            int i11 = this.f56739z0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{C1236a.m2158j(0.1f, iM2155g, i11), i11}), c0385g, c0385g);
        }
        Context context = getContext();
        C0385g c0385g2 = this.f56721k0;
        TypedValue typedValueM31231c = C25115b.m31231c(com.apple.android.music.R.attr.colorSurface, context, "TextInputLayout");
        int i12 = typedValueM31231c.resourceId;
        int color = i12 != 0 ? context.getColor(i12) : typedValueM31231c.data;
        C0385g c0385g3 = new C0385g(c0385g2.f1299a.f1313a);
        int iM2158j = C1236a.m2158j(0.1f, iM2155g, color);
        c0385g3.m667m(new ColorStateList(iArr, new int[]{iM2158j, 0}));
        c0385g3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM2158j, color});
        C0385g c0385g4 = new C0385g(c0385g2.f1299a.f1313a);
        c0385g4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c0385g3, c0385g4), c0385g2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f56724m0 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f56724m0 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f56724m0.addState(new int[0], m22543f(false));
        }
        return this.f56724m0;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f56723l0 == null) {
            this.f56723l0 = m22543f(true);
        }
        return this.f56723l0;
    }

    /* JADX INFO: renamed from: k */
    public static void m22537k(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                m22537k((ViewGroup) childAt, z10);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f56706d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3) {
            boolean z10 = editText instanceof TextInputEditText;
        }
        this.f56706d = editText;
        int i10 = this.f56711f;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f56715h);
        }
        int i11 = this.f56713g;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f56718j);
        }
        this.f56725n0 = false;
        m22546i();
        setTextInputAccessibilityDelegate(new C17685d(this));
        Typeface typeface = this.f56706d.getTypeface();
        C22963c c22963c = this.f56694X0;
        boolean zM29298m = c22963c.m29298m(typeface);
        boolean zM29300o = c22963c.m29300o(typeface);
        if (zM29298m || zM29300o) {
            c22963c.m29294i(false);
        }
        float textSize = this.f56706d.getTextSize();
        if (c22963c.f76733l != textSize) {
            c22963c.f76733l = textSize;
            c22963c.m29294i(false);
        }
        float letterSpacing = this.f56706d.getLetterSpacing();
        if (c22963c.f76724g0 != letterSpacing) {
            c22963c.f76724g0 = letterSpacing;
            c22963c.m29294i(false);
        }
        int gravity = this.f56706d.getGravity();
        c22963c.m29297l((gravity & (-113)) | 48);
        if (c22963c.f76729j != gravity) {
            c22963c.f76729j = gravity;
            c22963c.m29294i(false);
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        this.f56691V0 = editText.getMinimumHeight();
        this.f56706d.addTextChangedListener(new C17682a(editText));
        if (this.f56674K0 == null) {
            this.f56674K0 = this.f56706d.getHintTextColors();
        }
        if (this.f56716h0) {
            if (TextUtils.isEmpty(this.f56717i0)) {
                CharSequence hint = this.f56706d.getHint();
                this.f56709e = hint;
                setHint(hint);
                this.f56706d.setHint((CharSequence) null);
            }
            this.f56719j0 = true;
        }
        m22552p();
        if (this.f56675L != null) {
            m22550n(this.f56706d.getText());
        }
        m22554r();
        this.f56720k.m2829b();
        this.f56700b.bringToFront();
        C17690a c17690a = this.f56703c;
        c17690a.bringToFront();
        Iterator<InterfaceC17687f> it = this.f56669G0.iterator();
        while (it.hasNext()) {
            it.next().mo22561a(this);
        }
        c17690a.m22575m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m22557u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f56717i0)) {
            return;
        }
        this.f56717i0 = charSequence;
        C22963c c22963c = this.f56694X0;
        if (charSequence == null || !TextUtils.equals(c22963c.f76691G, charSequence)) {
            c22963c.f76691G = charSequence;
            c22963c.f76692H = null;
            Bitmap bitmap = c22963c.f76695K;
            if (bitmap != null) {
                bitmap.recycle();
                c22963c.f76695K = null;
            }
            c22963c.m29294i(false);
        }
        if (this.f56693W0) {
            return;
        }
        m22547j();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f56688U == z10) {
            return;
        }
        if (z10) {
            C21673A c21673a = this.f56690V;
            if (c21673a != null) {
                this.f56697a.addView(c21673a);
                this.f56690V.setVisibility(0);
            }
        } else {
            C21673A c21673a2 = this.f56690V;
            if (c21673a2 != null) {
                c21673a2.setVisibility(8);
            }
            this.f56690V = null;
        }
        this.f56688U = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22538a(float f10) {
        C22963c c22963c = this.f56694X0;
        if (c22963c.f76713b == f10) {
            return;
        }
        if (this.f56699a1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f56699a1 = valueAnimator;
            valueAnimator.setInterpolator(C23338k.m29647d(getContext(), com.apple.android.music.R.attr.motionEasingEmphasizedInterpolator, C7829b.f26709b));
            this.f56699a1.setDuration(C23338k.m29646c(getContext(), com.apple.android.music.R.attr.motionDurationMedium4, C13449BR.hiddenOnSocialProfile));
            this.f56699a1.addUpdateListener(new C17684c());
        }
        this.f56699a1.setFloatValues(c22963c.f76713b, f10);
        this.f56699a1.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f56697a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        m22556t();
        setEditText((EditText) view);
    }

    /* JADX INFO: renamed from: b */
    public final void m22539b() {
        int i10;
        int i11;
        C0385g c0385g = this.f56721k0;
        if (c0385g == null) {
            return;
        }
        C0388j c0388j = c0385g.f1299a.f1313a;
        C0388j c0388j2 = this.f56728q0;
        if (c0388j != c0388j2) {
            c0385g.setShapeAppearanceModel(c0388j2);
        }
        if (this.f56731t0 == 2 && (i10 = this.f56733v0) > -1 && (i11 = this.f56738y0) != 0) {
            C0385g c0385g2 = this.f56721k0;
            c0385g2.f1299a.f1322j = i10;
            c0385g2.invalidateSelf();
            c0385g2.m672r(ColorStateList.valueOf(i11));
        }
        int iM27291g = this.f56739z0;
        if (this.f56731t0 == 1) {
            iM27291g = C20727a.m27291g(this.f56739z0, C1236a.m2154f(getContext(), com.apple.android.music.R.attr.colorSurface, 0));
        }
        this.f56739z0 = iM27291g;
        this.f56721k0.m667m(ColorStateList.valueOf(iM27291g));
        C0385g c0385g3 = this.f56726o0;
        if (c0385g3 != null && this.f56727p0 != null) {
            if (this.f56733v0 > -1 && this.f56738y0 != 0) {
                c0385g3.m667m(this.f56706d.isFocused() ? ColorStateList.valueOf(this.f56678M0) : ColorStateList.valueOf(this.f56738y0));
                this.f56727p0.m667m(ColorStateList.valueOf(this.f56738y0));
            }
            invalidate();
        }
        m22555s();
    }

    /* JADX INFO: renamed from: c */
    public final int m22540c() {
        float fM29291e;
        if (!this.f56716h0) {
            return 0;
        }
        int i10 = this.f56731t0;
        C22963c c22963c = this.f56694X0;
        if (i10 == 0) {
            fM29291e = c22963c.m29291e();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fM29291e = c22963c.m29291e() / 2.0f;
        }
        return (int) fM29291e;
    }

    /* JADX INFO: renamed from: d */
    public final C23649f m22541d() {
        C23649f c23649f = new C23649f();
        c23649f.f79102c = C23338k.m29646c(getContext(), com.apple.android.music.R.attr.motionDurationShort2, 87);
        c23649f.f79103d = C23338k.m29647d(getContext(), com.apple.android.music.R.attr.motionEasingLinearInterpolator, C7829b.f26708a);
        return c23649f;
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f56706d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f56709e != null) {
            boolean z10 = this.f56719j0;
            this.f56719j0 = false;
            CharSequence hint = editText.getHint();
            this.f56706d.setHint(this.f56709e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f56706d.setHint(hint);
                this.f56719j0 = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        FrameLayout frameLayout = this.f56697a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i11 = 0; i11 < frameLayout.getChildCount(); i11++) {
            View childAt = frameLayout.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f56706d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f56705c1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f56705c1 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C0385g c0385g;
        super.draw(canvas);
        boolean z10 = this.f56716h0;
        C22963c c22963c = this.f56694X0;
        if (z10) {
            c22963c.m29290d(canvas);
        }
        if (this.f56727p0 == null || (c0385g = this.f56726o0) == null) {
            return;
        }
        c0385g.draw(canvas);
        if (this.f56706d.isFocused()) {
            Rect bounds = this.f56727p0.getBounds();
            Rect bounds2 = this.f56726o0.getBounds();
            float f10 = c22963c.f76713b;
            int iCenterX = bounds2.centerX();
            bounds.left = C7829b.m10267c(f10, iCenterX, bounds2.left);
            bounds.right = C7829b.m10267c(f10, iCenterX, bounds2.right);
            this.f56727p0.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z10;
        ColorStateList colorStateList;
        if (this.f56702b1) {
            return;
        }
        this.f56702b1 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C22963c c22963c = this.f56694X0;
        if (c22963c != null) {
            c22963c.f76702R = drawableState;
            ColorStateList colorStateList2 = c22963c.f76739o;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = c22963c.f76737n) == null || !colorStateList.isStateful())) {
                z10 = false;
            } else {
                c22963c.m29294i(false);
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if (this.f56706d != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            m22557u(isLaidOut() && isEnabled(), false);
        }
        m22554r();
        m22560x();
        if (z10) {
            invalidate();
        }
        this.f56702b1 = false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m22542e() {
        return this.f56716h0 && !TextUtils.isEmpty(this.f56717i0) && (this.f56721k0 instanceof C1681i);
    }

    /* JADX INFO: renamed from: f */
    public final C0385g m22543f(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_shape_corner_size_small_component);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f56706d;
        float popupElevation = editText instanceof C1694v ? ((C1694v) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C0387i c0387i = new C0387i();
        C0387i c0387i2 = new C0387i();
        C0387i c0387i3 = new C0387i();
        C0387i c0387i4 = new C0387i();
        C0384f c0384f = new C0384f();
        C0384f c0384f2 = new C0384f();
        C0384f c0384f3 = new C0384f();
        C0384f c0384f4 = new C0384f();
        C0379a c0379a = new C0379a(f10);
        C0379a c0379a2 = new C0379a(f10);
        C0379a c0379a3 = new C0379a(dimensionPixelOffset);
        C0379a c0379a4 = new C0379a(dimensionPixelOffset);
        C0388j c0388j = new C0388j();
        c0388j.f1333a = c0387i;
        c0388j.f1334b = c0387i2;
        c0388j.f1335c = c0387i3;
        c0388j.f1336d = c0387i4;
        c0388j.f1337e = c0379a;
        c0388j.f1338f = c0379a2;
        c0388j.f1339g = c0379a4;
        c0388j.f1340h = c0379a3;
        c0388j.f1341i = c0384f;
        c0388j.f1342j = c0384f2;
        c0388j.f1343k = c0384f3;
        c0388j.f1344l = c0384f4;
        EditText editText2 = this.f56706d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof C1694v ? ((C1694v) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = C0385g.f1288Z;
            TypedValue typedValueM31231c = C25115b.m31231c(com.apple.android.music.R.attr.colorSurface, context, C0385g.class.getSimpleName());
            int i10 = typedValueM31231c.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i10 != 0 ? context.getColor(i10) : typedValueM31231c.data);
        }
        C0385g c0385g = new C0385g();
        c0385g.m665k(context);
        c0385g.m667m(dropDownBackgroundTintList);
        c0385g.m666l(popupElevation);
        c0385g.setShapeAppearanceModel(c0388j);
        C0385g.b bVar = c0385g.f1299a;
        if (bVar.f1319g == null) {
            bVar.f1319g = new Rect();
        }
        c0385g.f1299a.f1319g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        c0385g.invalidateSelf();
        return c0385g;
    }

    /* JADX INFO: renamed from: g */
    public final int m22544g(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f56706d.getCompoundPaddingLeft() : this.f56703c.m22565c();
        } else {
            compoundPaddingLeft = this.f56700b.m2841a();
        }
        return compoundPaddingLeft + i10;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f56706d;
        if (editText == null) {
            return super.getBaseline();
        }
        return m22540c() + getPaddingTop() + editText.getBaseline();
    }

    public C0385g getBoxBackground() {
        int i10 = this.f56731t0;
        if (i10 == 1 || i10 == 2) {
            return this.f56721k0;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f56739z0;
    }

    public int getBoxBackgroundMode() {
        return this.f56731t0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f56732u0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zM29278d = C22957A.m29278d(this);
        RectF rectF = this.f56665C0;
        return zM29278d ? this.f56728q0.f1340h.mo650a(rectF) : this.f56728q0.f1339g.mo650a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zM29278d = C22957A.m29278d(this);
        RectF rectF = this.f56665C0;
        return zM29278d ? this.f56728q0.f1339g.mo650a(rectF) : this.f56728q0.f1340h.mo650a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zM29278d = C22957A.m29278d(this);
        RectF rectF = this.f56665C0;
        return zM29278d ? this.f56728q0.f1337e.mo650a(rectF) : this.f56728q0.f1338f.mo650a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zM29278d = C22957A.m29278d(this);
        RectF rectF = this.f56665C0;
        return zM29278d ? this.f56728q0.f1338f.mo650a(rectF) : this.f56728q0.f1337e.mo650a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f56680O0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f56681P0;
    }

    public int getBoxStrokeWidth() {
        return this.f56734w0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f56736x0;
    }

    public int getCounterMaxLength() {
        return this.f56735x;
    }

    public CharSequence getCounterOverflowDescription() {
        C21673A c21673a;
        if (this.f56722l && this.f56737y && (c21673a = this.f56675L) != null) {
            return c21673a.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f56710e0;
    }

    public ColorStateList getCounterTextColor() {
        return this.f56707d0;
    }

    public ColorStateList getCursorColor() {
        return this.f56712f0;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f56714g0;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f56674K0;
    }

    public EditText getEditText() {
        return this.f56706d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f56703c.f56763g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f56703c.f56763g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f56703c.f56769y;
    }

    public int getEndIconMode() {
        return this.f56703c.f56765j;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f56703c.f56748H;
    }

    public CheckableImageButton getEndIconView() {
        return this.f56703c.f56763g;
    }

    public CharSequence getError() {
        C1692t c1692t = this.f56720k;
        if (c1692t.f5510q) {
            return c1692t.f5509p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f56720k.f5513t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f56720k.f5512s;
    }

    public int getErrorCurrentTextColors() {
        C21673A c21673a = this.f56720k.f5511r;
        if (c21673a != null) {
            return c21673a.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f56703c.f56759c.getDrawable();
    }

    public CharSequence getHelperText() {
        C1692t c1692t = this.f56720k;
        if (c1692t.f5517x) {
            return c1692t.f5516w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        C21673A c21673a = this.f56720k.f5518y;
        if (c21673a != null) {
            return c21673a.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f56716h0) {
            return this.f56717i0;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f56694X0.m29291e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C22963c c22963c = this.f56694X0;
        return c22963c.m29292f(c22963c.f76739o);
    }

    public ColorStateList getHintTextColor() {
        return this.f56676L0;
    }

    public InterfaceC17686e getLengthCounter() {
        return this.f56670H;
    }

    public int getMaxEms() {
        return this.f56713g;
    }

    public int getMaxWidth() {
        return this.f56718j;
    }

    public int getMinEms() {
        return this.f56711f;
    }

    public int getMinWidth() {
        return this.f56715h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f56703c.f56763g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f56703c.f56763g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f56688U) {
            return this.f56686T;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f56698a0;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f56692W;
    }

    public CharSequence getPrefixText() {
        return this.f56700b.f5545c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f56700b.f5544b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f56700b.f5544b;
    }

    public C0388j getShapeAppearanceModel() {
        return this.f56728q0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f56700b.f5546d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f56700b.f5546d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f56700b.f5549g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f56700b.f5550h;
    }

    public CharSequence getSuffixText() {
        return this.f56703c.f56750M;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f56703c.f56751Q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f56703c.f56751Q;
    }

    public Typeface getTypeface() {
        return this.f56666D0;
    }

    /* JADX INFO: renamed from: h */
    public final int m22545h(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f56706d.getCompoundPaddingRight() : this.f56700b.m2841a();
        } else {
            compoundPaddingRight = this.f56703c.m22565c();
        }
        return i10 - compoundPaddingRight;
    }

    /* JADX INFO: renamed from: i */
    public final void m22546i() {
        int i10 = this.f56731t0;
        if (i10 == 0) {
            this.f56721k0 = null;
            this.f56726o0 = null;
            this.f56727p0 = null;
        } else if (i10 == 1) {
            this.f56721k0 = new C0385g(this.f56728q0);
            this.f56726o0 = new C0385g();
            this.f56727p0 = new C0385g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(C1592m.m2677b(this.f56731t0, " is illegal; only @BoxBackgroundMode constants are supported.", new StringBuilder()));
            }
            if (!this.f56716h0 || (this.f56721k0 instanceof C1681i)) {
                this.f56721k0 = new C0385g(this.f56728q0);
            } else {
                C0388j c0388j = this.f56728q0;
                int i11 = C1681i.f5462b0;
                if (c0388j == null) {
                    c0388j = new C0388j();
                }
                C1681i.a aVar = new C1681i.a(c0388j, new RectF());
                C1681i.b bVar = new C1681i.b(aVar);
                bVar.f5463a0 = aVar;
                this.f56721k0 = bVar;
            }
            this.f56726o0 = null;
            this.f56727p0 = null;
        }
        m22555s();
        m22560x();
        if (this.f56731t0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f56732u0 = getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (C25116c.m31236e(getContext())) {
                this.f56732u0 = getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f56706d != null && this.f56731t0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f56706d;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_filled_edittext_font_2_0_padding_top), this.f56706d.getPaddingEnd(), getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (C25116c.m31236e(getContext())) {
                EditText editText2 = this.f56706d;
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_filled_edittext_font_1_3_padding_top), this.f56706d.getPaddingEnd(), getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f56731t0 != 0) {
            m22556t();
        }
        EditText editText3 = this.f56706d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i12 = this.f56731t0;
                if (i12 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i12 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX INFO: renamed from: j */
    public final void m22547j() {
        float f10;
        float f11;
        float f12;
        RectF rectF;
        float f13;
        int i10;
        float f14;
        int i11;
        if (m22542e()) {
            int width = this.f56706d.getWidth();
            int gravity = this.f56706d.getGravity();
            C22963c c22963c = this.f56694X0;
            boolean zM29288b = c22963c.m29288b(c22963c.f76691G);
            c22963c.f76693I = zM29288b;
            Rect rect = c22963c.f76725h;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zM29288b) {
                        i11 = rect.left;
                        f12 = i11;
                    } else {
                        f10 = rect.right;
                        f11 = c22963c.f76730j0;
                    }
                } else if (zM29288b) {
                    f10 = rect.right;
                    f11 = c22963c.f76730j0;
                } else {
                    i11 = rect.left;
                    f12 = i11;
                }
                float fMax = Math.max(f12, rect.left);
                rectF = this.f56665C0;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f13 = (width / 2.0f) + (c22963c.f76730j0 / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (c22963c.f76693I) {
                        f14 = c22963c.f76730j0;
                        f13 = f14 + fMax;
                    } else {
                        i10 = rect.right;
                        f13 = i10;
                    }
                } else if (c22963c.f76693I) {
                    i10 = rect.right;
                    f13 = i10;
                } else {
                    f14 = c22963c.f76730j0;
                    f13 = f14 + fMax;
                }
                rectF.right = Math.min(f13, rect.right);
                rectF.bottom = c22963c.m29291e() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f15 = rectF.left;
                float f16 = this.f56730s0;
                rectF.left = f15 - f16;
                rectF.right += f16;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f56733v0);
                C1681i c1681i = (C1681i) this.f56721k0;
                c1681i.getClass();
                c1681i.m2812v(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f10 = width / 2.0f;
            f11 = c22963c.f76730j0 / 2.0f;
            f12 = f10 - f11;
            float fMax2 = Math.max(f12, rect.left);
            rectF = this.f56665C0;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f13 = (width / 2.0f) + (c22963c.f76730j0 / 2.0f);
            } else {
                f13 = (width / 2.0f) + (c22963c.f76730j0 / 2.0f);
            }
            rectF.right = Math.min(f13, rect.right);
            rectF.bottom = c22963c.m29291e() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m22548l(C21673A c21673a, int i10) {
        try {
            c21673a.setTextAppearance(i10);
            if (c21673a.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        c21673a.setTextAppearance(com.apple.android.music.R.style.TextAppearance_AppCompat_Caption);
        c21673a.setTextColor(getContext().getColor(com.apple.android.music.R.color.design_error));
    }

    /* JADX INFO: renamed from: m */
    public final boolean m22549m() {
        C1692t c1692t = this.f56720k;
        return (c1692t.f5508o != 1 || c1692t.f5511r == null || TextUtils.isEmpty(c1692t.f5509p)) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public final void m22550n(Editable editable) {
        ((C1360f) this.f56670H).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z10 = this.f56737y;
        int i10 = this.f56735x;
        String string = null;
        if (i10 == -1) {
            this.f56675L.setText(String.valueOf(length));
            this.f56675L.setContentDescription(null);
            this.f56737y = false;
        } else {
            this.f56737y = length > i10;
            Context context = getContext();
            this.f56675L.setContentDescription(context.getString(this.f56737y ? com.apple.android.music.R.string.character_counter_overflowed_content_description : com.apple.android.music.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f56735x)));
            if (z10 != this.f56737y) {
                m22551o();
            }
            String str = C23635a.f78941b;
            C23635a c23635a = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? C23635a.f78944e : C23635a.f78943d;
            C21673A c21673a = this.f56675L;
            String string2 = getContext().getString(com.apple.android.music.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f56735x));
            if (string2 == null) {
                c23635a.getClass();
            } else {
                c23635a.getClass();
                C23637c.c cVar = C23637c.f78962a;
                string = c23635a.m29977c(string2).toString();
            }
            c21673a.setText(string);
        }
        if (this.f56706d == null || z10 == this.f56737y) {
            return;
        }
        m22557u(false, false);
        m22560x();
        m22554r();
    }

    /* JADX INFO: renamed from: o */
    public final void m22551o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C21673A c21673a = this.f56675L;
        if (c21673a != null) {
            m22548l(c21673a, this.f56737y ? this.f56677M : this.f56682Q);
            if (!this.f56737y && (colorStateList2 = this.f56707d0) != null) {
                this.f56675L.setTextColor(colorStateList2);
            }
            if (!this.f56737y || (colorStateList = this.f56710e0) == null) {
                return;
            }
            this.f56675L.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f56694X0.m29293h(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        C17690a c17690a = this.f56703c;
        c17690a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z10 = false;
        this.f56708d1 = false;
        if (this.f56706d != null && this.f56706d.getMeasuredHeight() < (iMax = Math.max(c17690a.getMeasuredHeight(), this.f56700b.getMeasuredHeight()))) {
            this.f56706d.setMinimumHeight(iMax);
            z10 = true;
        }
        boolean zM22553q = m22553q();
        if (z10 || zM22553q) {
            this.f56706d.post(new RunnableC1672A(this, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f56706d;
        if (editText != null) {
            Rect rect = this.f56663A0;
            C22964d.m29304a(this, editText, rect);
            C0385g c0385g = this.f56726o0;
            if (c0385g != null) {
                int i14 = rect.bottom;
                c0385g.setBounds(rect.left, i14 - this.f56734w0, rect.right, i14);
            }
            C0385g c0385g2 = this.f56727p0;
            if (c0385g2 != null) {
                int i15 = rect.bottom;
                c0385g2.setBounds(rect.left, i15 - this.f56736x0, rect.right, i15);
            }
            if (this.f56716h0) {
                float textSize = this.f56706d.getTextSize();
                C22963c c22963c = this.f56694X0;
                if (c22963c.f76733l != textSize) {
                    c22963c.f76733l = textSize;
                    c22963c.m29294i(false);
                }
                int gravity = this.f56706d.getGravity();
                c22963c.m29297l((gravity & (-113)) | 48);
                if (c22963c.f76729j != gravity) {
                    c22963c.f76729j = gravity;
                    c22963c.m29294i(false);
                }
                if (this.f56706d == null) {
                    throw new IllegalStateException();
                }
                boolean zM29278d = C22957A.m29278d(this);
                int i16 = rect.bottom;
                Rect rect2 = this.f56664B0;
                rect2.bottom = i16;
                int i17 = this.f56731t0;
                if (i17 == 1) {
                    rect2.left = m22544g(rect.left, zM29278d);
                    rect2.top = rect.top + this.f56732u0;
                    rect2.right = m22545h(rect.right, zM29278d);
                } else if (i17 != 2) {
                    rect2.left = m22544g(rect.left, zM29278d);
                    rect2.top = getPaddingTop();
                    rect2.right = m22545h(rect.right, zM29278d);
                } else {
                    rect2.left = this.f56706d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - m22540c();
                    rect2.right = rect.right - this.f56706d.getPaddingRight();
                }
                int i18 = rect2.left;
                int i19 = rect2.top;
                int i20 = rect2.right;
                int i21 = rect2.bottom;
                Rect rect3 = c22963c.f76725h;
                if (rect3.left != i18 || rect3.top != i19 || rect3.right != i20 || rect3.bottom != i21) {
                    rect3.set(i18, i19, i20, i21);
                    c22963c.f76703S = true;
                }
                if (this.f56706d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = c22963c.f76705U;
                textPaint.setTextSize(c22963c.f76733l);
                textPaint.setTypeface(c22963c.f76753z);
                textPaint.setLetterSpacing(c22963c.f76724g0);
                float f10 = -textPaint.ascent();
                rect2.left = this.f56706d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f56731t0 != 1 || this.f56706d.getMinLines() > 1) ? rect.top + this.f56706d.getCompoundPaddingTop() : (int) (rect.centerY() - (f10 / 2.0f));
                rect2.right = rect.right - this.f56706d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f56731t0 != 1 || this.f56706d.getMinLines() > 1) ? rect.bottom - this.f56706d.getCompoundPaddingBottom() : (int) (rect2.top + f10);
                rect2.bottom = compoundPaddingBottom;
                int i22 = rect2.left;
                int i23 = rect2.top;
                int i24 = rect2.right;
                Rect rect4 = c22963c.f76723g;
                if (rect4.left != i22 || rect4.top != i23 || rect4.right != i24 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i22, i23, i24, compoundPaddingBottom);
                    c22963c.f76703S = true;
                }
                c22963c.m29294i(false);
                if (!m22542e() || this.f56693W0) {
                    return;
                }
                m22547j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        EditText editText;
        super.onMeasure(i10, i11);
        boolean z10 = this.f56708d1;
        C17690a c17690a = this.f56703c;
        if (!z10) {
            c17690a.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f56708d1 = true;
        }
        if (this.f56690V != null && (editText = this.f56706d) != null) {
            this.f56690V.setGravity(editText.getGravity());
            this.f56690V.setPadding(this.f56706d.getCompoundPaddingLeft(), this.f56706d.getCompoundPaddingTop(), this.f56706d.getCompoundPaddingRight(), this.f56706d.getCompoundPaddingBottom());
        }
        c17690a.m22575m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C17689h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C17689h c17689h = (C17689h) parcelable;
        super.onRestoreInstanceState(c17689h.f4562a);
        setError(c17689h.f56746c);
        if (c17689h.f56747d) {
            post(new RunnableC17683b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f56729r0) {
            InterfaceC0381c interfaceC0381c = this.f56728q0.f1337e;
            RectF rectF = this.f56665C0;
            float fMo650a = interfaceC0381c.mo650a(rectF);
            float fMo650a2 = this.f56728q0.f1338f.mo650a(rectF);
            float fMo650a3 = this.f56728q0.f1340h.mo650a(rectF);
            float fMo650a4 = this.f56728q0.f1339g.mo650a(rectF);
            C0388j c0388j = this.f56728q0;
            C0382d c0382d = c0388j.f1333a;
            C0382d c0382d2 = c0388j.f1334b;
            C0382d c0382d3 = c0388j.f1336d;
            C0382d c0382d4 = c0388j.f1335c;
            new C0387i();
            new C0387i();
            new C0387i();
            new C0387i();
            C0384f c0384f = new C0384f();
            C0384f c0384f2 = new C0384f();
            C0384f c0384f3 = new C0384f();
            C0384f c0384f4 = new C0384f();
            C0388j.a.m683b(c0382d2);
            C0388j.a.m683b(c0382d);
            C0388j.a.m683b(c0382d4);
            C0388j.a.m683b(c0382d3);
            C0379a c0379a = new C0379a(fMo650a2);
            C0379a c0379a2 = new C0379a(fMo650a);
            C0379a c0379a3 = new C0379a(fMo650a4);
            C0379a c0379a4 = new C0379a(fMo650a3);
            C0388j c0388j2 = new C0388j();
            c0388j2.f1333a = c0382d2;
            c0388j2.f1334b = c0382d;
            c0388j2.f1335c = c0382d3;
            c0388j2.f1336d = c0382d4;
            c0388j2.f1337e = c0379a;
            c0388j2.f1338f = c0379a2;
            c0388j2.f1339g = c0379a4;
            c0388j2.f1340h = c0379a3;
            c0388j2.f1341i = c0384f;
            c0388j2.f1342j = c0384f2;
            c0388j2.f1343k = c0384f3;
            c0388j2.f1344l = c0384f4;
            this.f56729r0 = z10;
            setShapeAppearanceModel(c0388j2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C17689h c17689h = new C17689h(super.onSaveInstanceState());
        if (m22549m()) {
            c17689h.f56746c = getError();
        }
        C17690a c17690a = this.f56703c;
        c17689h.f56747d = c17690a.f56765j != 0 && c17690a.f56763g.f56348d;
        return c17689h;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX INFO: renamed from: p */
    public final void m22552p() {
        ColorStateList colorStateList;
        ColorStateList colorStateListValueOf = this.f56712f0;
        if (colorStateListValueOf == null) {
            Context context = getContext();
            TypedValue typedValueM31229a = C25115b.m31229a(context, com.apple.android.music.R.attr.colorControlActivated);
            if (typedValueM31229a != null) {
                int i10 = typedValueM31229a.resourceId;
                if (i10 != 0) {
                    colorStateListValueOf = C20117a.m26662b(context, i10);
                } else {
                    int i11 = typedValueM31229a.data;
                    if (i11 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i11);
                    } else {
                        colorStateListValueOf = null;
                    }
                }
            } else {
                colorStateListValueOf = null;
            }
        }
        EditText editText = this.f56706d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.f56706d.getTextCursorDrawable().mutate();
        if ((m22549m() || (this.f56675L != null && this.f56737y)) && (colorStateList = this.f56714g0) != null) {
            colorStateListValueOf = colorStateList;
        }
        drawableMutate.setTintList(colorStateListValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX INFO: renamed from: q */
    public final boolean m22553q() {
        boolean z10;
        if (this.f56706d == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z11 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            C1698z c1698z = this.f56700b;
            if (c1698z.getMeasuredWidth() > 0) {
                int measuredWidth = c1698z.getMeasuredWidth() - this.f56706d.getPaddingLeft();
                if (this.f56667E0 == null || this.f56668F0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.f56667E0 = colorDrawable;
                    this.f56668F0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.f56706d.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.f56667E0;
                if (drawable != colorDrawable2) {
                    this.f56706d.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (this.f56667E0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f56706d.getCompoundDrawablesRelative();
                this.f56706d.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f56667E0 = null;
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f56667E0 != null) {
            Drawable[] compoundDrawablesRelative3 = this.f56706d.getCompoundDrawablesRelative();
            this.f56706d.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.f56667E0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        C17690a c17690a = this.f56703c;
        if ((c17690a.m22567e() || ((c17690a.f56765j != 0 && c17690a.m22566d()) || c17690a.f56750M != null)) && c17690a.getMeasuredWidth() > 0) {
            int measuredWidth2 = c17690a.f56751Q.getMeasuredWidth() - this.f56706d.getPaddingRight();
            if (c17690a.m22567e()) {
                checkableImageButton = c17690a.f56759c;
            } else if (c17690a.f56765j != 0 && c17690a.m22566d()) {
                checkableImageButton = c17690a.f56763g;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.f56706d.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.f56671H0;
            if (colorDrawable3 != null && this.f56672I0 != measuredWidth2) {
                this.f56672I0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f56706d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f56671H0, compoundDrawablesRelative4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.f56671H0 = colorDrawable4;
                this.f56672I0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative4[2];
            ColorDrawable colorDrawable5 = this.f56671H0;
            if (drawable2 != colorDrawable5) {
                this.f56673J0 = drawable2;
                this.f56706d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                return true;
            }
        } else if (this.f56671H0 != null) {
            Drawable[] compoundDrawablesRelative5 = this.f56706d.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.f56671H0) {
                this.f56706d.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.f56673J0, compoundDrawablesRelative5[3]);
            } else {
                z11 = z10;
            }
            this.f56671H0 = null;
            return z11;
        }
        return z10;
    }

    /* JADX INFO: renamed from: r */
    public final void m22554r() {
        Drawable background;
        C21673A c21673a;
        EditText editText = this.f56706d;
        if (editText == null || this.f56731t0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = C21678F.f70363a;
        Drawable drawableMutate = background.mutate();
        if (m22549m()) {
            drawableMutate.setColorFilter(C21712j.m28407c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f56737y && (c21673a = this.f56675L) != null) {
            drawableMutate.setColorFilter(C21712j.m28407c(c21673a.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f56706d.refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m22555s() {
        EditText editText = this.f56706d;
        if (editText == null || this.f56721k0 == null) {
            return;
        }
        if ((this.f56725n0 || editText.getBackground() == null) && this.f56731t0 != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f56706d;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            editText2.setBackground(editTextBoxBackground);
            this.f56725n0 = true;
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f56739z0 != i10) {
            this.f56739z0 = i10;
            this.f56683Q0 = i10;
            this.f56685S0 = i10;
            this.f56687T0 = i10;
            m22539b();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(getContext().getColor(i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f56683Q0 = defaultColor;
        this.f56739z0 = defaultColor;
        this.f56684R0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f56685S0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f56687T0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m22539b();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f56731t0) {
            return;
        }
        this.f56731t0 = i10;
        if (this.f56706d != null) {
            m22546i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f56732u0 = i10;
    }

    public void setBoxCornerFamily(int i10) {
        C0388j.a aVarM682g = this.f56728q0.m682g();
        InterfaceC0381c interfaceC0381c = this.f56728q0.f1337e;
        C0382d c0382dM5958c = C3874b0.m5958c(i10);
        aVarM682g.f1345a = c0382dM5958c;
        C0388j.a.m683b(c0382dM5958c);
        aVarM682g.f1349e = interfaceC0381c;
        InterfaceC0381c interfaceC0381c2 = this.f56728q0.f1338f;
        C0382d c0382dM5958c2 = C3874b0.m5958c(i10);
        aVarM682g.f1346b = c0382dM5958c2;
        C0388j.a.m683b(c0382dM5958c2);
        aVarM682g.f1350f = interfaceC0381c2;
        InterfaceC0381c interfaceC0381c3 = this.f56728q0.f1340h;
        C0382d c0382dM5958c3 = C3874b0.m5958c(i10);
        aVarM682g.f1348d = c0382dM5958c3;
        C0388j.a.m683b(c0382dM5958c3);
        aVarM682g.f1352h = interfaceC0381c3;
        InterfaceC0381c interfaceC0381c4 = this.f56728q0.f1339g;
        C0382d c0382dM5958c4 = C3874b0.m5958c(i10);
        aVarM682g.f1347c = c0382dM5958c4;
        C0388j.a.m683b(c0382dM5958c4);
        aVarM682g.f1351g = interfaceC0381c4;
        this.f56728q0 = aVarM682g.m684a();
        m22539b();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f56680O0 != i10) {
            this.f56680O0 = i10;
            m22560x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f56678M0 = colorStateList.getDefaultColor();
            this.f56689U0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f56679N0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f56680O0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f56680O0 != colorStateList.getDefaultColor()) {
            this.f56680O0 = colorStateList.getDefaultColor();
        }
        m22560x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f56681P0 != colorStateList) {
            this.f56681P0 = colorStateList;
            m22560x();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f56734w0 = i10;
        m22560x();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f56736x0 = i10;
        m22560x();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f56722l != z10) {
            C1692t c1692t = this.f56720k;
            if (z10) {
                C21673A c21673a = new C21673A(getContext());
                this.f56675L = c21673a;
                c21673a.setId(com.apple.android.music.R.id.textinput_counter);
                Typeface typeface = this.f56666D0;
                if (typeface != null) {
                    this.f56675L.setTypeface(typeface);
                }
                this.f56675L.setMaxLines(1);
                c1692t.m2828a(this.f56675L, 2);
                ((ViewGroup.MarginLayoutParams) this.f56675L.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_textinput_counter_margin_start));
                m22551o();
                if (this.f56675L != null) {
                    EditText editText = this.f56706d;
                    m22550n(editText != null ? editText.getText() : null);
                }
            } else {
                c1692t.m2834g(this.f56675L, 2);
                this.f56675L = null;
            }
            this.f56722l = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f56735x != i10) {
            if (i10 > 0) {
                this.f56735x = i10;
            } else {
                this.f56735x = -1;
            }
            if (!this.f56722l || this.f56675L == null) {
                return;
            }
            EditText editText = this.f56706d;
            m22550n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f56677M != i10) {
            this.f56677M = i10;
            m22551o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f56710e0 != colorStateList) {
            this.f56710e0 = colorStateList;
            m22551o();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f56682Q != i10) {
            this.f56682Q = i10;
            m22551o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f56707d0 != colorStateList) {
            this.f56707d0 = colorStateList;
            m22551o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f56712f0 != colorStateList) {
            this.f56712f0 = colorStateList;
            m22552p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f56714g0 != colorStateList) {
            this.f56714g0 = colorStateList;
            if (m22549m() || (this.f56675L != null && this.f56737y)) {
                m22552p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f56674K0 = colorStateList;
        this.f56676L0 = colorStateList;
        if (this.f56706d != null) {
            m22557u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        m22537k(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f56703c.f56763g.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f56703c.f56763g.setCheckable(z10);
    }

    public void setEndIconContentDescription(int i10) {
        C17690a c17690a = this.f56703c;
        CharSequence text = i10 != 0 ? c17690a.getResources().getText(i10) : null;
        CheckableImageButton checkableImageButton = c17690a.f56763g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i10) {
        C17690a c17690a = this.f56703c;
        Drawable drawableM810f = i10 != 0 ? C0433a.m810f(c17690a.getContext(), i10) : null;
        CheckableImageButton checkableImageButton = c17690a.f56763g;
        checkableImageButton.setImageDrawable(drawableM810f);
        if (drawableM810f != null) {
            ColorStateList colorStateList = c17690a.f56767l;
            PorterDuff.Mode mode = c17690a.f56768x;
            TextInputLayout textInputLayout = c17690a.f56756a;
            C1691s.m2824a(textInputLayout, checkableImageButton, colorStateList, mode);
            C1691s.m2826c(textInputLayout, checkableImageButton, c17690a.f56767l);
        }
    }

    public void setEndIconMinSize(int i10) {
        C17690a c17690a = this.f56703c;
        if (i10 < 0) {
            c17690a.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != c17690a.f56769y) {
            c17690a.f56769y = i10;
            CheckableImageButton checkableImageButton = c17690a.f56763g;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
            CheckableImageButton checkableImageButton2 = c17690a.f56759c;
            checkableImageButton2.setMinimumWidth(i10);
            checkableImageButton2.setMinimumHeight(i10);
        }
    }

    public void setEndIconMode(int i10) {
        this.f56703c.m22569g(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        C17690a c17690a = this.f56703c;
        View.OnLongClickListener onLongClickListener = c17690a.f56749L;
        CheckableImageButton checkableImageButton = c17690a.f56763g;
        checkableImageButton.setOnClickListener(onClickListener);
        C1691s.m2827d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C17690a c17690a = this.f56703c;
        c17690a.f56749L = onLongClickListener;
        CheckableImageButton checkableImageButton = c17690a.f56763g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        C1691s.m2827d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        C17690a c17690a = this.f56703c;
        c17690a.f56748H = scaleType;
        c17690a.f56763g.setScaleType(scaleType);
        c17690a.f56759c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        C17690a c17690a = this.f56703c;
        if (c17690a.f56767l != colorStateList) {
            c17690a.f56767l = colorStateList;
            C1691s.m2824a(c17690a.f56756a, c17690a.f56763g, colorStateList, c17690a.f56768x);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        C17690a c17690a = this.f56703c;
        if (c17690a.f56768x != mode) {
            c17690a.f56768x = mode;
            C1691s.m2824a(c17690a.f56756a, c17690a.f56763g, c17690a.f56767l, mode);
        }
    }

    public void setEndIconVisible(boolean z10) {
        this.f56703c.m22570h(z10);
    }

    public void setError(CharSequence charSequence) {
        C1692t c1692t = this.f56720k;
        if (!c1692t.f5510q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            c1692t.m2833f();
            return;
        }
        c1692t.m2830c();
        c1692t.f5509p = charSequence;
        c1692t.f5511r.setText(charSequence);
        int i10 = c1692t.f5507n;
        if (i10 != 1) {
            c1692t.f5508o = 1;
        }
        c1692t.m2836i(i10, c1692t.f5508o, c1692t.m2835h(c1692t.f5511r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        C1692t c1692t = this.f56720k;
        c1692t.f5513t = i10;
        C21673A c21673a = c1692t.f5511r;
        if (c21673a != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            c21673a.setAccessibilityLiveRegion(i10);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        C1692t c1692t = this.f56720k;
        c1692t.f5512s = charSequence;
        C21673A c21673a = c1692t.f5511r;
        if (c21673a != null) {
            c21673a.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z10) {
        C1692t c1692t = this.f56720k;
        if (c1692t.f5510q == z10) {
            return;
        }
        c1692t.m2830c();
        TextInputLayout textInputLayout = c1692t.f5501h;
        if (z10) {
            C21673A c21673a = new C21673A(c1692t.f5500g);
            c1692t.f5511r = c21673a;
            c21673a.setId(com.apple.android.music.R.id.textinput_error);
            c1692t.f5511r.setTextAlignment(5);
            Typeface typeface = c1692t.f5493B;
            if (typeface != null) {
                c1692t.f5511r.setTypeface(typeface);
            }
            int i10 = c1692t.f5514u;
            c1692t.f5514u = i10;
            C21673A c21673a2 = c1692t.f5511r;
            if (c21673a2 != null) {
                textInputLayout.m22548l(c21673a2, i10);
            }
            ColorStateList colorStateList = c1692t.f5515v;
            c1692t.f5515v = colorStateList;
            C21673A c21673a3 = c1692t.f5511r;
            if (c21673a3 != null && colorStateList != null) {
                c21673a3.setTextColor(colorStateList);
            }
            CharSequence charSequence = c1692t.f5512s;
            c1692t.f5512s = charSequence;
            C21673A c21673a4 = c1692t.f5511r;
            if (c21673a4 != null) {
                c21673a4.setContentDescription(charSequence);
            }
            int i11 = c1692t.f5513t;
            c1692t.f5513t = i11;
            C21673A c21673a5 = c1692t.f5511r;
            if (c21673a5 != null) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                c21673a5.setAccessibilityLiveRegion(i11);
            }
            c1692t.f5511r.setVisibility(4);
            c1692t.m2828a(c1692t.f5511r, 0);
        } else {
            c1692t.m2833f();
            c1692t.m2834g(c1692t.f5511r, 0);
            c1692t.f5511r = null;
            textInputLayout.m22554r();
            textInputLayout.m22560x();
        }
        c1692t.f5510q = z10;
    }

    public void setErrorIconDrawable(int i10) {
        C17690a c17690a = this.f56703c;
        c17690a.m22571i(i10 != 0 ? C0433a.m810f(c17690a.getContext(), i10) : null);
        C1691s.m2826c(c17690a.f56756a, c17690a.f56759c, c17690a.f56760d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        C17690a c17690a = this.f56703c;
        CheckableImageButton checkableImageButton = c17690a.f56759c;
        View.OnLongClickListener onLongClickListener = c17690a.f56762f;
        checkableImageButton.setOnClickListener(onClickListener);
        C1691s.m2827d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C17690a c17690a = this.f56703c;
        c17690a.f56762f = onLongClickListener;
        CheckableImageButton checkableImageButton = c17690a.f56759c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        C1691s.m2827d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        C17690a c17690a = this.f56703c;
        if (c17690a.f56760d != colorStateList) {
            c17690a.f56760d = colorStateList;
            C1691s.m2824a(c17690a.f56756a, c17690a.f56759c, colorStateList, c17690a.f56761e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        C17690a c17690a = this.f56703c;
        if (c17690a.f56761e != mode) {
            c17690a.f56761e = mode;
            C1691s.m2824a(c17690a.f56756a, c17690a.f56759c, c17690a.f56760d, mode);
        }
    }

    public void setErrorTextAppearance(int i10) {
        C1692t c1692t = this.f56720k;
        c1692t.f5514u = i10;
        C21673A c21673a = c1692t.f5511r;
        if (c21673a != null) {
            c1692t.f5501h.m22548l(c21673a, i10);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        C1692t c1692t = this.f56720k;
        c1692t.f5515v = colorStateList;
        C21673A c21673a = c1692t.f5511r;
        if (c21673a == null || colorStateList == null) {
            return;
        }
        c21673a.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f56695Y0 != z10) {
            this.f56695Y0 = z10;
            m22557u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C1692t c1692t = this.f56720k;
        if (zIsEmpty) {
            if (c1692t.f5517x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!c1692t.f5517x) {
            setHelperTextEnabled(true);
        }
        c1692t.m2830c();
        c1692t.f5516w = charSequence;
        c1692t.f5518y.setText(charSequence);
        int i10 = c1692t.f5507n;
        if (i10 != 2) {
            c1692t.f5508o = 2;
        }
        c1692t.m2836i(i10, c1692t.f5508o, c1692t.m2835h(c1692t.f5518y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        C1692t c1692t = this.f56720k;
        c1692t.f5492A = colorStateList;
        C21673A c21673a = c1692t.f5518y;
        if (c21673a == null || colorStateList == null) {
            return;
        }
        c21673a.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        C1692t c1692t = this.f56720k;
        if (c1692t.f5517x == z10) {
            return;
        }
        c1692t.m2830c();
        if (z10) {
            C21673A c21673a = new C21673A(c1692t.f5500g);
            c1692t.f5518y = c21673a;
            c21673a.setId(com.apple.android.music.R.id.textinput_helper_text);
            c1692t.f5518y.setTextAlignment(5);
            Typeface typeface = c1692t.f5493B;
            if (typeface != null) {
                c1692t.f5518y.setTypeface(typeface);
            }
            c1692t.f5518y.setVisibility(4);
            C21673A c21673a2 = c1692t.f5518y;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            c21673a2.setAccessibilityLiveRegion(1);
            int i10 = c1692t.f5519z;
            c1692t.f5519z = i10;
            C21673A c21673a3 = c1692t.f5518y;
            if (c21673a3 != null) {
                c21673a3.setTextAppearance(i10);
            }
            ColorStateList colorStateList = c1692t.f5492A;
            c1692t.f5492A = colorStateList;
            C21673A c21673a4 = c1692t.f5518y;
            if (c21673a4 != null && colorStateList != null) {
                c21673a4.setTextColor(colorStateList);
            }
            c1692t.m2828a(c1692t.f5518y, 1);
            c1692t.f5518y.setAccessibilityDelegate(new C1693u(c1692t));
        } else {
            c1692t.m2830c();
            int i11 = c1692t.f5507n;
            if (i11 == 2) {
                c1692t.f5508o = 0;
            }
            c1692t.m2836i(i11, c1692t.f5508o, c1692t.m2835h(c1692t.f5518y, ""));
            c1692t.m2834g(c1692t.f5518y, 1);
            c1692t.f5518y = null;
            TextInputLayout textInputLayout = c1692t.f5501h;
            textInputLayout.m22554r();
            textInputLayout.m22560x();
        }
        c1692t.f5517x = z10;
    }

    public void setHelperTextTextAppearance(int i10) {
        C1692t c1692t = this.f56720k;
        c1692t.f5519z = i10;
        C21673A c21673a = c1692t.f5518y;
        if (c21673a != null) {
            c21673a.setTextAppearance(i10);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f56716h0) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f56696Z0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f56716h0) {
            this.f56716h0 = z10;
            if (z10) {
                CharSequence hint = this.f56706d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f56717i0)) {
                        setHint(hint);
                    }
                    this.f56706d.setHint((CharSequence) null);
                }
                this.f56719j0 = true;
            } else {
                this.f56719j0 = false;
                if (!TextUtils.isEmpty(this.f56717i0) && TextUtils.isEmpty(this.f56706d.getHint())) {
                    this.f56706d.setHint(this.f56717i0);
                }
                setHintInternal(null);
            }
            if (this.f56706d != null) {
                m22556t();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        C22963c c22963c = this.f56694X0;
        c22963c.m29296k(i10);
        this.f56676L0 = c22963c.f76739o;
        if (this.f56706d != null) {
            m22557u(false, false);
            m22556t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f56676L0 != colorStateList) {
            if (this.f56674K0 == null) {
                C22963c c22963c = this.f56694X0;
                if (c22963c.f76739o != colorStateList) {
                    c22963c.f76739o = colorStateList;
                    c22963c.m29294i(false);
                }
            }
            this.f56676L0 = colorStateList;
            if (this.f56706d != null) {
                m22557u(false, false);
            }
        }
    }

    public void setLengthCounter(InterfaceC17686e interfaceC17686e) {
        this.f56670H = interfaceC17686e;
    }

    public void setMaxEms(int i10) {
        this.f56713g = i10;
        EditText editText = this.f56706d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f56718j = i10;
        EditText editText = this.f56706d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f56711f = i10;
        EditText editText = this.f56706d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f56715h = i10;
        EditText editText = this.f56706d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        C17690a c17690a = this.f56703c;
        c17690a.f56763g.setContentDescription(i10 != 0 ? c17690a.getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        C17690a c17690a = this.f56703c;
        c17690a.f56763g.setImageDrawable(i10 != 0 ? C0433a.m810f(c17690a.getContext(), i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        C17690a c17690a = this.f56703c;
        if (z10 && c17690a.f56765j != 1) {
            c17690a.m22569g(1);
        } else if (z10) {
            c17690a.getClass();
        } else {
            c17690a.m22569g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        C17690a c17690a = this.f56703c;
        c17690a.f56767l = colorStateList;
        C1691s.m2824a(c17690a.f56756a, c17690a.f56763g, colorStateList, c17690a.f56768x);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        C17690a c17690a = this.f56703c;
        c17690a.f56768x = mode;
        C1691s.m2824a(c17690a.f56756a, c17690a.f56763g, c17690a.f56767l, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f56690V == null) {
            C21673A c21673a = new C21673A(getContext());
            this.f56690V = c21673a;
            c21673a.setId(com.apple.android.music.R.id.textinput_placeholder);
            C21673A c21673a2 = this.f56690V;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            c21673a2.setImportantForAccessibility(2);
            C23649f c23649fM22541d = m22541d();
            this.f56701b0 = c23649fM22541d;
            c23649fM22541d.f79101b = 67L;
            this.f56704c0 = m22541d();
            setPlaceholderTextAppearance(this.f56698a0);
            setPlaceholderTextColor(this.f56692W);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f56688U) {
                setPlaceholderTextEnabled(true);
            }
            this.f56686T = charSequence;
        }
        EditText editText = this.f56706d;
        m22558v(editText == null ? null : editText.getText());
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f56698a0 = i10;
        C21673A c21673a = this.f56690V;
        if (c21673a != null) {
            c21673a.setTextAppearance(i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f56692W != colorStateList) {
            this.f56692W = colorStateList;
            C21673A c21673a = this.f56690V;
            if (c21673a == null || colorStateList == null) {
                return;
            }
            c21673a.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        C1698z c1698z = this.f56700b;
        c1698z.getClass();
        c1698z.f5545c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        c1698z.f5544b.setText(charSequence);
        c1698z.m2845e();
    }

    public void setPrefixTextAppearance(int i10) {
        this.f56700b.f5544b.setTextAppearance(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f56700b.f5544b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(C0388j c0388j) {
        C0385g c0385g = this.f56721k0;
        if (c0385g == null || c0385g.f1299a.f1313a == c0388j) {
            return;
        }
        this.f56728q0 = c0388j;
        m22539b();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f56700b.f5546d.setCheckable(z10);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f56700b.f5546d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? C0433a.m810f(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        C1698z c1698z = this.f56700b;
        if (i10 < 0) {
            c1698z.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != c1698z.f5549g) {
            c1698z.f5549g = i10;
            CheckableImageButton checkableImageButton = c1698z.f5546d;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        C1698z c1698z = this.f56700b;
        View.OnLongClickListener onLongClickListener = c1698z.f5551j;
        CheckableImageButton checkableImageButton = c1698z.f5546d;
        checkableImageButton.setOnClickListener(onClickListener);
        C1691s.m2827d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C1698z c1698z = this.f56700b;
        c1698z.f5551j = onLongClickListener;
        CheckableImageButton checkableImageButton = c1698z.f5546d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        C1691s.m2827d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        C1698z c1698z = this.f56700b;
        c1698z.f5550h = scaleType;
        c1698z.f5546d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        C1698z c1698z = this.f56700b;
        if (c1698z.f5547e != colorStateList) {
            c1698z.f5547e = colorStateList;
            C1691s.m2824a(c1698z.f5543a, c1698z.f5546d, colorStateList, c1698z.f5548f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        C1698z c1698z = this.f56700b;
        if (c1698z.f5548f != mode) {
            c1698z.f5548f = mode;
            C1691s.m2824a(c1698z.f5543a, c1698z.f5546d, c1698z.f5547e, mode);
        }
    }

    public void setStartIconVisible(boolean z10) {
        this.f56700b.m2843c(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        C17690a c17690a = this.f56703c;
        c17690a.getClass();
        c17690a.f56750M = TextUtils.isEmpty(charSequence) ? null : charSequence;
        c17690a.f56751Q.setText(charSequence);
        c17690a.m22576n();
    }

    public void setSuffixTextAppearance(int i10) {
        this.f56703c.f56751Q.setTextAppearance(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f56703c.f56751Q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C17685d c17685d) {
        EditText editText = this.f56706d;
        if (editText != null) {
            C24861E.m30926k(editText, c17685d);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f56666D0) {
            this.f56666D0 = typeface;
            C22963c c22963c = this.f56694X0;
            boolean zM29298m = c22963c.m29298m(typeface);
            boolean zM29300o = c22963c.m29300o(typeface);
            if (zM29298m || zM29300o) {
                c22963c.m29294i(false);
            }
            C1692t c1692t = this.f56720k;
            if (typeface != c1692t.f5493B) {
                c1692t.f5493B = typeface;
                C21673A c21673a = c1692t.f5511r;
                if (c21673a != null) {
                    c21673a.setTypeface(typeface);
                }
                C21673A c21673a2 = c1692t.f5518y;
                if (c21673a2 != null) {
                    c21673a2.setTypeface(typeface);
                }
            }
            C21673A c21673a3 = this.f56675L;
            if (c21673a3 != null) {
                c21673a3.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m22556t() {
        if (this.f56731t0 != 1) {
            FrameLayout frameLayout = this.f56697a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iM22540c = m22540c();
            if (iM22540c != layoutParams.topMargin) {
                layoutParams.topMargin = iM22540c;
                frameLayout.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m22557u(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        C21673A c21673a;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f56706d;
        boolean z12 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f56706d;
        boolean z13 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f56674K0;
        C22963c c22963c = this.f56694X0;
        if (colorStateList2 != null) {
            c22963c.m29295j(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f56674K0;
            c22963c.m29295j(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f56689U0) : this.f56689U0));
        } else if (m22549m()) {
            C21673A c21673a2 = this.f56720k.f5511r;
            c22963c.m29295j(c21673a2 != null ? c21673a2.getTextColors() : null);
        } else if (this.f56737y && (c21673a = this.f56675L) != null) {
            c22963c.m29295j(c21673a.getTextColors());
        } else if (z13 && (colorStateList = this.f56676L0) != null && c22963c.f76739o != colorStateList) {
            c22963c.f76739o = colorStateList;
            c22963c.m29294i(false);
        }
        C17690a c17690a = this.f56703c;
        C1698z c1698z = this.f56700b;
        if (z12 || !this.f56695Y0 || (isEnabled() && z13)) {
            if (z11 || this.f56693W0) {
                ValueAnimator valueAnimator = this.f56699a1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f56699a1.cancel();
                }
                if (z10 && this.f56696Z0) {
                    m22538a(1.0f);
                } else {
                    c22963c.m29301p(1.0f);
                }
                this.f56693W0 = false;
                if (m22542e()) {
                    m22547j();
                }
                EditText editText3 = this.f56706d;
                m22558v(editText3 != null ? editText3.getText() : null);
                c1698z.f5552k = false;
                c1698z.m2845e();
                c17690a.f56752T = false;
                c17690a.m22576n();
                return;
            }
            return;
        }
        if (z11 || !this.f56693W0) {
            ValueAnimator valueAnimator2 = this.f56699a1;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f56699a1.cancel();
            }
            if (z10 && this.f56696Z0) {
                m22538a(0.0f);
            } else {
                c22963c.m29301p(0.0f);
            }
            if (m22542e() && !((C1681i) this.f56721k0).f5463a0.f5464s.isEmpty() && m22542e()) {
                ((C1681i) this.f56721k0).m2812v(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f56693W0 = true;
            C21673A c21673a3 = this.f56690V;
            if (c21673a3 != null && this.f56688U) {
                c21673a3.setText((CharSequence) null);
                C23663t.m30036a(this.f56697a, this.f56704c0);
                this.f56690V.setVisibility(4);
            }
            c1698z.f5552k = true;
            c1698z.m2845e();
            c17690a.f56752T = true;
            c17690a.m22576n();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m22558v(Editable editable) {
        ((C1360f) this.f56670H).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f56697a;
        if (length != 0 || this.f56693W0) {
            C21673A c21673a = this.f56690V;
            if (c21673a == null || !this.f56688U) {
                return;
            }
            c21673a.setText((CharSequence) null);
            C23663t.m30036a(frameLayout, this.f56704c0);
            this.f56690V.setVisibility(4);
            return;
        }
        if (this.f56690V == null || !this.f56688U || TextUtils.isEmpty(this.f56686T)) {
            return;
        }
        this.f56690V.setText(this.f56686T);
        C23663t.m30036a(frameLayout, this.f56701b0);
        this.f56690V.setVisibility(0);
        this.f56690V.bringToFront();
        announceForAccessibility(this.f56686T);
    }

    /* JADX INFO: renamed from: w */
    public final void m22559w(boolean z10, boolean z11) {
        int defaultColor = this.f56681P0.getDefaultColor();
        int colorForState = this.f56681P0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f56681P0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f56738y0 = colorForState2;
        } else if (z11) {
            this.f56738y0 = colorForState;
        } else {
            this.f56738y0 = defaultColor;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m22560x() {
        C21673A c21673a;
        EditText editText;
        EditText editText2;
        if (this.f56721k0 == null || this.f56731t0 == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f56706d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f56706d) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f56738y0 = this.f56689U0;
        } else if (m22549m()) {
            if (this.f56681P0 != null) {
                m22559w(z11, z10);
            } else {
                this.f56738y0 = getErrorCurrentTextColors();
            }
        } else if (!this.f56737y || (c21673a = this.f56675L) == null) {
            if (z11) {
                this.f56738y0 = this.f56680O0;
            } else if (z10) {
                this.f56738y0 = this.f56679N0;
            } else {
                this.f56738y0 = this.f56678M0;
            }
        } else if (this.f56681P0 != null) {
            m22559w(z11, z10);
        } else {
            this.f56738y0 = c21673a.getCurrentTextColor();
        }
        m22552p();
        C17690a c17690a = this.f56703c;
        c17690a.m22574l();
        CheckableImageButton checkableImageButton = c17690a.f56759c;
        ColorStateList colorStateList = c17690a.f56760d;
        TextInputLayout textInputLayout = c17690a.f56756a;
        C1691s.m2826c(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = c17690a.f56767l;
        CheckableImageButton checkableImageButton2 = c17690a.f56763g;
        C1691s.m2826c(textInputLayout, checkableImageButton2, colorStateList2);
        if (c17690a.m22564b() instanceof C1689q) {
            if (!textInputLayout.m22549m() || checkableImageButton2.getDrawable() == null) {
                C1691s.m2824a(textInputLayout, checkableImageButton2, c17690a.f56767l, c17690a.f56768x);
            } else {
                Drawable drawableMutate = checkableImageButton2.getDrawable().mutate();
                drawableMutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(drawableMutate);
            }
        }
        C1698z c1698z = this.f56700b;
        C1691s.m2826c(c1698z.f5543a, c1698z.f5546d, c1698z.f5547e);
        if (this.f56731t0 == 2) {
            int i10 = this.f56733v0;
            if (z11 && isEnabled()) {
                this.f56733v0 = this.f56736x0;
            } else {
                this.f56733v0 = this.f56734w0;
            }
            if (this.f56733v0 != i10 && m22542e() && !this.f56693W0) {
                if (m22542e()) {
                    ((C1681i) this.f56721k0).m2812v(0.0f, 0.0f, 0.0f, 0.0f);
                }
                m22547j();
            }
        }
        if (this.f56731t0 == 1) {
            if (!isEnabled()) {
                this.f56739z0 = this.f56684R0;
            } else if (z10 && !z11) {
                this.f56739z0 = this.f56687T0;
            } else if (z11) {
                this.f56739z0 = this.f56685S0;
            } else {
                this.f56739z0 = this.f56683Q0;
            }
        }
        m22539b();
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.textInputStyle);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f56700b.m2842b(drawable);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_TextInputLayout), attributeSet, i10);
        this.f56711f = -1;
        this.f56713g = -1;
        this.f56715h = -1;
        this.f56718j = -1;
        this.f56720k = new C1692t(this);
        this.f56670H = new C1360f();
        this.f56663A0 = new Rect();
        this.f56664B0 = new Rect();
        this.f56665C0 = new RectF();
        this.f56669G0 = new LinkedHashSet<>();
        C22963c c22963c = new C22963c(this);
        this.f56694X0 = c22963c;
        this.f56708d1 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f56697a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = C7829b.f26708a;
        c22963c.f76707W = linearInterpolator;
        c22963c.m29294i(false);
        c22963c.f76706V = linearInterpolator;
        c22963c.m29294i(false);
        c22963c.m29297l(8388659);
        C21695X c21695xM29319e = C22984x.m29319e(context2, attributeSet, C7477a.f25365Z, i10, com.apple.android.music.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        C1698z c1698z = new C1698z(this, c21695xM29319e);
        this.f56700b = c1698z;
        TypedArray typedArray = c21695xM29319e.f70481b;
        this.f56716h0 = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.f56696Z0 = typedArray.getBoolean(47, true);
        this.f56695Y0 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.f56728q0 = C0388j.m678c(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_TextInputLayout).m684a();
        this.f56730s0 = context2.getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f56732u0 = typedArray.getDimensionPixelOffset(9, 0);
        this.f56734w0 = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f56736x0 = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f56733v0 = this.f56734w0;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        C0388j.a aVarM682g = this.f56728q0.m682g();
        if (dimension >= 0.0f) {
            aVarM682g.m688f(dimension);
        }
        if (dimension2 >= 0.0f) {
            aVarM682g.m689g(dimension2);
        }
        if (dimension3 >= 0.0f) {
            aVarM682g.m687e(dimension3);
        }
        if (dimension4 >= 0.0f) {
            aVarM682g.m686d(dimension4);
        }
        this.f56728q0 = aVarM682g.m684a();
        ColorStateList colorStateListM31233b = C25116c.m31233b(context2, c21695xM29319e, 7);
        if (colorStateListM31233b != null) {
            int defaultColor = colorStateListM31233b.getDefaultColor();
            this.f56683Q0 = defaultColor;
            this.f56739z0 = defaultColor;
            if (colorStateListM31233b.isStateful()) {
                this.f56684R0 = colorStateListM31233b.getColorForState(new int[]{-16842910}, -1);
                this.f56685S0 = colorStateListM31233b.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f56687T0 = colorStateListM31233b.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f56685S0 = this.f56683Q0;
                ColorStateList colorStateListM26662b = C20117a.m26662b(context2, com.apple.android.music.R.color.mtrl_filled_background_color);
                this.f56684R0 = colorStateListM26662b.getColorForState(new int[]{-16842910}, -1);
                this.f56687T0 = colorStateListM26662b.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f56739z0 = 0;
            this.f56683Q0 = 0;
            this.f56684R0 = 0;
            this.f56685S0 = 0;
            this.f56687T0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListM28381a = c21695xM29319e.m28381a(1);
            this.f56676L0 = colorStateListM28381a;
            this.f56674K0 = colorStateListM28381a;
        }
        ColorStateList colorStateListM31233b2 = C25116c.m31233b(context2, c21695xM29319e, 14);
        this.f56680O0 = typedArray.getColor(14, 0);
        this.f56678M0 = context2.getColor(com.apple.android.music.R.color.mtrl_textinput_default_box_stroke_color);
        this.f56689U0 = context2.getColor(com.apple.android.music.R.color.mtrl_textinput_disabled_color);
        this.f56679N0 = context2.getColor(com.apple.android.music.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListM31233b2 != null) {
            setBoxStrokeColorStateList(colorStateListM31233b2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(C25116c.m31233b(context2, c21695xM29319e, 15));
        }
        if (typedArray.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(49, 0));
        }
        this.f56712f0 = c21695xM29319e.m28381a(24);
        this.f56714g0 = c21695xM29319e.m28381a(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i11 = typedArray.getInt(34, 1);
        boolean z10 = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z11 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(57, 0);
        CharSequence text3 = typedArray.getText(56);
        boolean z12 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.f56682Q = typedArray.getResourceId(22, 0);
        this.f56677M = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i11);
        setCounterOverflowTextAppearance(this.f56677M);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f56682Q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(c21695xM29319e.m28381a(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(c21695xM29319e.m28381a(46));
        }
        if (typedArray.hasValue(50)) {
            setHintTextColor(c21695xM29319e.m28381a(50));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(c21695xM29319e.m28381a(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(c21695xM29319e.m28381a(21));
        }
        if (typedArray.hasValue(58)) {
            setPlaceholderTextColor(c21695xM29319e.m28381a(58));
        }
        C17690a c17690a = new C17690a(this, c21695xM29319e);
        this.f56703c = c17690a;
        boolean z13 = typedArray.getBoolean(0, true);
        c21695xM29319e.m28385g();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setImportantForAccessibility(2);
        C24861E.g.m30952b(this, 1);
        frameLayout.addView(c1698z);
        frameLayout.addView(c17690a);
        addView(frameLayout);
        setEnabled(z13);
        setHelperTextEnabled(z11);
        setErrorEnabled(z10);
        setCounterEnabled(z12);
        setHelperText(text2);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f56703c.f56763g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f56703c.f56763g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f56703c.m22571i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f56703c.f56763g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        C17690a c17690a = this.f56703c;
        CheckableImageButton checkableImageButton = c17690a.f56763g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = c17690a.f56767l;
            PorterDuff.Mode mode = c17690a.f56768x;
            TextInputLayout textInputLayout = c17690a.f56756a;
            C1691s.m2824a(textInputLayout, checkableImageButton, colorStateList, mode);
            C1691s.m2826c(textInputLayout, checkableImageButton, c17690a.f56767l);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17682a implements TextWatcher {

        /* JADX INFO: renamed from: a */
        public int f56740a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditText f56741b;

        public C17682a(EditText editText) {
            this.f56741b = editText;
            this.f56740a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.m22557u(!textInputLayout.f56705c1, false);
            if (textInputLayout.f56722l) {
                textInputLayout.m22550n(editable);
            }
            if (textInputLayout.f56688U) {
                textInputLayout.m22558v(editable);
            }
            EditText editText = this.f56741b;
            int lineCount = editText.getLineCount();
            int i10 = this.f56740a;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    int minimumHeight = editText.getMinimumHeight();
                    int i11 = textInputLayout.f56691V0;
                    if (minimumHeight != i11) {
                        editText.setMinimumHeight(i11);
                    }
                }
                this.f56740a = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
