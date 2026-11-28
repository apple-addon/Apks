package com.google.android.material.textfield;

import Bf.j;
import G8.m;
import Gf.i;
import Gf.q;
import Gf.s;
import Gf.t;
import Gf.u;
import Gf.v;
import Gf.z;
import N5.b0;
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
import com.apple.android.music.library3.X0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import p330q.A;
import p330q.C5731j;
import p330q.F;
import p330q.X;
import p365rf.C6255c;
import p365rf.C6256d;
import p365rf.x;
import p404tf.k;
import p468x2.C6757a;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final int[][] f55192e1 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final Rect f55193A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final Rect f55194B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final RectF f55195C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public Typeface f55196D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public ColorDrawable f55197E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f55198F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final LinkedHashSet<f> f55199G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public e f55200H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public ColorDrawable f55201H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f55202I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public Drawable f55203J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public ColorStateList f55204K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public A f55205L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public ColorStateList f55206L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f55207M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public int f55208M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public int f55209N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f55210O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public ColorStateList f55211P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f55212Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public int f55213Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f55214R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f55215S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public CharSequence f55216T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f55217T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f55218U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f55219U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public A f55220V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f55221V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ColorStateList f55222W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public boolean f55223W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final C6255c f55224X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public boolean f55225Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public boolean f55226Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f55227a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f55228a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public ValueAnimator f55229a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f55230b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p433v5.f f55231b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f55232b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.material.textfield.a f55233c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public p433v5.f f55234c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f55235c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EditText f55236d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ColorStateList f55237d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f55238d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f55239e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorStateList f55240e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f55241f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorStateList f55242f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f55243g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ColorStateList f55244g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f55245h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f55246h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public CharSequence f55247i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f55248j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f55249j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t f55250k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Bf.g f55251k0;
    public boolean l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Bf.g f55252l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public StateListDrawable f55253m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f55254n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Bf.g f55255o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Bf.g f55256p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public j f55257q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f55258r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int f55259s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f55260t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f55261u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f55262v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f55263w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f55264x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f55265x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f55266y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f55267y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f55268z0;

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CheckableImageButton checkableImageButton = TextInputLayout.this.f55233c.f55292g;
            checkableImageButton.performClick();
            checkableImageButton.jumpDrawablesToCurrentState();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f55224X0.p(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final TextInputLayout f55274d;

        public d(TextInputLayout textInputLayout) {
            this.f55274d = textInputLayout;
        }

        @Override // p468x2.C6757a
        public final void d(View view, p488y2.j jVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
            AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            TextInputLayout textInputLayout = this.f55274d;
            EditText editText = textInputLayout.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean z10 = textInputLayout.f55223W0;
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z11 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            z zVar = textInputLayout.f55230b;
            A a10 = zVar.f5498b;
            if (a10.getVisibility() == 0) {
                accessibilityNodeInfo.setLabelFor(a10);
                accessibilityNodeInfo.setTraversalAfter(a10);
            } else {
                accessibilityNodeInfo.setTraversalAfter(zVar.f5500d);
            }
            if (!zIsEmpty) {
                jVar.l(text);
            } else if (!TextUtils.isEmpty(string)) {
                jVar.l(string);
                if (!z10 && placeholderText != null) {
                    jVar.l(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                jVar.l(placeholderText);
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
            A a11 = textInputLayout.f55250k.f5473y;
            if (a11 != null) {
                accessibilityNodeInfo.setLabelFor(a11);
            }
            textInputLayout.f55233c.b().n(jVar);
        }

        @Override // p468x2.C6757a
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            super.e(view, accessibilityEvent);
            this.f55274d.f55233c.b().o(accessibilityEvent);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends G2.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f55275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f55276d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new h[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f55275c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f55276d = parcel.readInt() == 1;
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f55275c) + "}";
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f55275c, parcel, i10);
            parcel.writeInt(this.f55276d ? 1 : 0);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f55236d;
        if (!(editText instanceof AutoCompleteTextView) || X0.f(editText)) {
            return this.f55251k0;
        }
        int iG = F2.a.g(this.f55236d, com.apple.android.music.R.attr.colorControlHighlight);
        int i10 = this.f55260t0;
        int[][] iArr = f55192e1;
        if (i10 != 2) {
            if (i10 != 1) {
                return null;
            }
            Bf.g gVar = this.f55251k0;
            int i11 = this.f55268z0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{F2.a.j(0.1f, iG, i11), i11}), gVar, gVar);
        }
        Context context = getContext();
        Bf.g gVar2 = this.f55251k0;
        TypedValue typedValueC = p480xf.b.c(com.apple.android.music.R.attr.colorSurface, context, "TextInputLayout");
        int i12 = typedValueC.resourceId;
        int color = i12 != 0 ? context.getColor(i12) : typedValueC.data;
        Bf.g gVar3 = new Bf.g(gVar2.f1316a.f1329a);
        int iJ = F2.a.j(0.1f, iG, color);
        gVar3.m(new ColorStateList(iArr, new int[]{iJ, 0}));
        gVar3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iJ, color});
        Bf.g gVar4 = new Bf.g(gVar2.f1316a.f1329a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f55253m0 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f55253m0 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f55253m0.addState(new int[0], f(false));
        }
        return this.f55253m0;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f55252l0 == null) {
            this.f55252l0 = f(true);
        }
        return this.f55252l0;
    }

    public static void k(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z10);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f55236d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3) {
            boolean z10 = editText instanceof TextInputEditText;
        }
        this.f55236d = editText;
        int i10 = this.f55241f;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f55245h);
        }
        int i11 = this.f55243g;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f55248j);
        }
        this.f55254n0 = false;
        i();
        setTextInputAccessibilityDelegate(new d(this));
        Typeface typeface = this.f55236d.getTypeface();
        C6255c c6255c = this.f55224X0;
        boolean zM = c6255c.m(typeface);
        boolean zO = c6255c.o(typeface);
        if (zM || zO) {
            c6255c.i(false);
        }
        float textSize = this.f55236d.getTextSize();
        if (c6255c.l != textSize) {
            c6255c.l = textSize;
            c6255c.i(false);
        }
        float letterSpacing = this.f55236d.getLetterSpacing();
        if (c6255c.f75002g0 != letterSpacing) {
            c6255c.f75002g0 = letterSpacing;
            c6255c.i(false);
        }
        int gravity = this.f55236d.getGravity();
        c6255c.l((gravity & (-113)) | 48);
        if (c6255c.f75007j != gravity) {
            c6255c.f75007j = gravity;
            c6255c.i(false);
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        this.f55221V0 = editText.getMinimumHeight();
        this.f55236d.addTextChangedListener(new a(editText));
        if (this.f55204K0 == null) {
            this.f55204K0 = this.f55236d.getHintTextColors();
        }
        if (this.f55246h0) {
            if (TextUtils.isEmpty(this.f55247i0)) {
                CharSequence hint = this.f55236d.getHint();
                this.f55239e = hint;
                setHint(hint);
                this.f55236d.setHint((CharSequence) null);
            }
            this.f55249j0 = true;
        }
        p();
        if (this.f55205L != null) {
            n(this.f55236d.getText());
        }
        r();
        this.f55250k.b();
        this.f55230b.bringToFront();
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.bringToFront();
        Iterator<f> it = this.f55199G0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        aVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f55247i0)) {
            return;
        }
        this.f55247i0 = charSequence;
        C6255c c6255c = this.f55224X0;
        if (charSequence == null || !TextUtils.equals(c6255c.f74969G, charSequence)) {
            c6255c.f74969G = charSequence;
            c6255c.f74970H = null;
            Bitmap bitmap = c6255c.f74973K;
            if (bitmap != null) {
                bitmap.recycle();
                c6255c.f74973K = null;
            }
            c6255c.i(false);
        }
        if (this.f55223W0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f55218U == z10) {
            return;
        }
        if (z10) {
            A a10 = this.f55220V;
            if (a10 != null) {
                this.f55227a.addView(a10);
                this.f55220V.setVisibility(0);
            }
        } else {
            A a11 = this.f55220V;
            if (a11 != null) {
                a11.setVisibility(8);
            }
            this.f55220V = null;
        }
        this.f55218U = z10;
    }

    public final void a(float f10) {
        C6255c c6255c = this.f55224X0;
        if (c6255c.f74991b == f10) {
            return;
        }
        if (this.f55229a1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f55229a1 = valueAnimator;
            valueAnimator.setInterpolator(k.d(getContext(), com.apple.android.music.R.attr.motionEasingEmphasizedInterpolator, Xe.b.f26356b));
            this.f55229a1.setDuration(k.c(getContext(), com.apple.android.music.R.attr.motionDurationMedium4, BR.hiddenOnSocialProfile));
            this.f55229a1.addUpdateListener(new c());
        }
        this.f55229a1.setFloatValues(c6255c.f74991b, f10);
        this.f55229a1.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f55227a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i10;
        int i11;
        Bf.g gVar = this.f55251k0;
        if (gVar == null) {
            return;
        }
        j jVar = gVar.f1316a.f1329a;
        j jVar2 = this.f55257q0;
        if (jVar != jVar2) {
            gVar.setShapeAppearanceModel(jVar2);
        }
        if (this.f55260t0 == 2 && (i10 = this.f55262v0) > -1 && (i11 = this.f55267y0) != 0) {
            Bf.g gVar2 = this.f55251k0;
            gVar2.f1316a.f1338j = i10;
            gVar2.invalidateSelf();
            gVar2.r(ColorStateList.valueOf(i11));
        }
        int iG = this.f55268z0;
        if (this.f55260t0 == 1) {
            iG = p272n2.a.g(this.f55268z0, F2.a.f(getContext(), com.apple.android.music.R.attr.colorSurface, 0));
        }
        this.f55268z0 = iG;
        this.f55251k0.m(ColorStateList.valueOf(iG));
        Bf.g gVar3 = this.f55255o0;
        if (gVar3 != null && this.f55256p0 != null) {
            if (this.f55262v0 > -1 && this.f55267y0 != 0) {
                gVar3.m(this.f55236d.isFocused() ? ColorStateList.valueOf(this.f55208M0) : ColorStateList.valueOf(this.f55267y0));
                this.f55256p0.m(ColorStateList.valueOf(this.f55267y0));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fE;
        if (!this.f55246h0) {
            return 0;
        }
        int i10 = this.f55260t0;
        C6255c c6255c = this.f55224X0;
        if (i10 == 0) {
            fE = c6255c.e();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fE = c6255c.e() / 2.0f;
        }
        return (int) fE;
    }

    public final p433v5.f d() {
        p433v5.f fVar = new p433v5.f();
        fVar.f77346c = k.c(getContext(), com.apple.android.music.R.attr.motionDurationShort2, 87);
        fVar.f77347d = k.d(getContext(), com.apple.android.music.R.attr.motionEasingLinearInterpolator, Xe.b.f26355a);
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f55236d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f55239e != null) {
            boolean z10 = this.f55249j0;
            this.f55249j0 = false;
            CharSequence hint = editText.getHint();
            this.f55236d.setHint(this.f55239e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f55236d.setHint(hint);
                this.f55249j0 = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        FrameLayout frameLayout = this.f55227a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i11 = 0; i11 < frameLayout.getChildCount(); i11++) {
            View childAt = frameLayout.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f55236d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f55235c1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f55235c1 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bf.g gVar;
        super.draw(canvas);
        boolean z10 = this.f55246h0;
        C6255c c6255c = this.f55224X0;
        if (z10) {
            c6255c.d(canvas);
        }
        if (this.f55256p0 == null || (gVar = this.f55255o0) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f55236d.isFocused()) {
            Rect bounds = this.f55256p0.getBounds();
            Rect bounds2 = this.f55255o0.getBounds();
            float f10 = c6255c.f74991b;
            int iCenterX = bounds2.centerX();
            bounds.left = Xe.b.c(f10, iCenterX, bounds2.left);
            bounds.right = Xe.b.c(f10, iCenterX, bounds2.right);
            this.f55256p0.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z10;
        ColorStateList colorStateList;
        if (this.f55232b1) {
            return;
        }
        this.f55232b1 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C6255c c6255c = this.f55224X0;
        if (c6255c != null) {
            c6255c.f74980R = drawableState;
            ColorStateList colorStateList2 = c6255c.f75016o;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = c6255c.f75014n) == null || !colorStateList.isStateful())) {
                z10 = false;
            } else {
                c6255c.i(false);
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if (this.f55236d != null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            u(isLaidOut() && isEnabled(), false);
        }
        r();
        x();
        if (z10) {
            invalidate();
        }
        this.f55232b1 = false;
    }

    public final boolean e() {
        return this.f55246h0 && !TextUtils.isEmpty(this.f55247i0) && (this.f55251k0 instanceof i);
    }

    public final Bf.g f(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_shape_corner_size_small_component);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f55236d;
        float popupElevation = editText instanceof v ? ((v) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        Bf.i iVar = new Bf.i();
        Bf.i iVar2 = new Bf.i();
        Bf.i iVar3 = new Bf.i();
        Bf.i iVar4 = new Bf.i();
        Bf.f fVar = new Bf.f();
        Bf.f fVar2 = new Bf.f();
        Bf.f fVar3 = new Bf.f();
        Bf.f fVar4 = new Bf.f();
        Bf.a aVar = new Bf.a(f10);
        Bf.a aVar2 = new Bf.a(f10);
        Bf.a aVar3 = new Bf.a(dimensionPixelOffset);
        Bf.a aVar4 = new Bf.a(dimensionPixelOffset);
        j jVar = new j();
        jVar.f1348a = iVar;
        jVar.f1349b = iVar2;
        jVar.f1350c = iVar3;
        jVar.f1351d = iVar4;
        jVar.f1352e = aVar;
        jVar.f1353f = aVar2;
        jVar.f1354g = aVar4;
        jVar.f1355h = aVar3;
        jVar.f1356i = fVar;
        jVar.f1357j = fVar2;
        jVar.f1358k = fVar3;
        jVar.l = fVar4;
        EditText editText2 = this.f55236d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof v ? ((v) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = Bf.g.f1305Z;
            TypedValue typedValueC = p480xf.b.c(com.apple.android.music.R.attr.colorSurface, context, Bf.g.class.getSimpleName());
            int i10 = typedValueC.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i10 != 0 ? context.getColor(i10) : typedValueC.data);
        }
        Bf.g gVar = new Bf.g();
        gVar.k(context);
        gVar.m(dropDownBackgroundTintList);
        gVar.l(popupElevation);
        gVar.setShapeAppearanceModel(jVar);
        Bf.g.b bVar = gVar.f1316a;
        if (bVar.f1335g == null) {
            bVar.f1335g = new Rect();
        }
        gVar.f1316a.f1335g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f55236d.getCompoundPaddingLeft() : this.f55233c.c();
        } else {
            compoundPaddingLeft = this.f55230b.a();
        }
        return compoundPaddingLeft + i10;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f55236d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public Bf.g getBoxBackground() {
        int i10 = this.f55260t0;
        if (i10 == 1 || i10 == 2) {
            return this.f55251k0;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f55268z0;
    }

    public int getBoxBackgroundMode() {
        return this.f55260t0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f55261u0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zD = p365rf.A.d(this);
        RectF rectF = this.f55195C0;
        return zD ? this.f55257q0.f1355h.a(rectF) : this.f55257q0.f1354g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zD = p365rf.A.d(this);
        RectF rectF = this.f55195C0;
        return zD ? this.f55257q0.f1354g.a(rectF) : this.f55257q0.f1355h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zD = p365rf.A.d(this);
        RectF rectF = this.f55195C0;
        return zD ? this.f55257q0.f1352e.a(rectF) : this.f55257q0.f1353f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zD = p365rf.A.d(this);
        RectF rectF = this.f55195C0;
        return zD ? this.f55257q0.f1353f.a(rectF) : this.f55257q0.f1352e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f55210O0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f55211P0;
    }

    public int getBoxStrokeWidth() {
        return this.f55263w0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f55265x0;
    }

    public int getCounterMaxLength() {
        return this.f55264x;
    }

    public CharSequence getCounterOverflowDescription() {
        A a10;
        if (this.l && this.f55266y && (a10 = this.f55205L) != null) {
            return a10.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f55240e0;
    }

    public ColorStateList getCounterTextColor() {
        return this.f55237d0;
    }

    public ColorStateList getCursorColor() {
        return this.f55242f0;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f55244g0;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f55204K0;
    }

    public EditText getEditText() {
        return this.f55236d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f55233c.f55292g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f55233c.f55292g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f55233c.f55297y;
    }

    public int getEndIconMode() {
        return this.f55233c.f55294j;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f55233c.f55277H;
    }

    public CheckableImageButton getEndIconView() {
        return this.f55233c.f55292g;
    }

    public CharSequence getError() {
        t tVar = this.f55250k;
        if (tVar.f5466q) {
            return tVar.f5465p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f55250k.f5469t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f55250k.f5468s;
    }

    public int getErrorCurrentTextColors() {
        A a10 = this.f55250k.f5467r;
        if (a10 != null) {
            return a10.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f55233c.f55288c.getDrawable();
    }

    public CharSequence getHelperText() {
        t tVar = this.f55250k;
        if (tVar.f5472x) {
            return tVar.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        A a10 = this.f55250k.f5473y;
        if (a10 != null) {
            return a10.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f55246h0) {
            return this.f55247i0;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f55224X0.e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C6255c c6255c = this.f55224X0;
        return c6255c.f(c6255c.f75016o);
    }

    public ColorStateList getHintTextColor() {
        return this.f55206L0;
    }

    public e getLengthCounter() {
        return this.f55200H;
    }

    public int getMaxEms() {
        return this.f55243g;
    }

    public int getMaxWidth() {
        return this.f55248j;
    }

    public int getMinEms() {
        return this.f55241f;
    }

    public int getMinWidth() {
        return this.f55245h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f55233c.f55292g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f55233c.f55292g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f55218U) {
            return this.f55216T;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f55228a0;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f55222W;
    }

    public CharSequence getPrefixText() {
        return this.f55230b.f5499c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f55230b.f5498b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f55230b.f5498b;
    }

    public j getShapeAppearanceModel() {
        return this.f55257q0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f55230b.f5500d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f55230b.f5500d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f55230b.f5503g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f55230b.f5504h;
    }

    public CharSequence getSuffixText() {
        return this.f55233c.f55279M;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f55233c.f55280Q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f55233c.f55280Q;
    }

    public Typeface getTypeface() {
        return this.f55196D0;
    }

    public final int h(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f55236d.getCompoundPaddingRight() : this.f55230b.a();
        } else {
            compoundPaddingRight = this.f55233c.c();
        }
        return i10 - compoundPaddingRight;
    }

    public final void i() {
        int i10 = this.f55260t0;
        if (i10 == 0) {
            this.f55251k0 = null;
            this.f55255o0 = null;
            this.f55256p0 = null;
        } else if (i10 == 1) {
            this.f55251k0 = new Bf.g(this.f55257q0);
            this.f55255o0 = new Bf.g();
            this.f55256p0 = new Bf.g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(m.b(this.f55260t0, " is illegal; only @BoxBackgroundMode constants are supported.", new StringBuilder()));
            }
            if (!this.f55246h0 || (this.f55251k0 instanceof i)) {
                this.f55251k0 = new Bf.g(this.f55257q0);
            } else {
                j jVar = this.f55257q0;
                int i11 = i.f5420b0;
                if (jVar == null) {
                    jVar = new j();
                }
                i.a aVar = new i.a(jVar, new RectF());
                i.b bVar = new i.b(aVar);
                bVar.f5421a0 = aVar;
                this.f55251k0 = bVar;
            }
            this.f55255o0 = null;
            this.f55256p0 = null;
        }
        s();
        x();
        if (this.f55260t0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f55261u0 = getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (p480xf.c.e(getContext())) {
                this.f55261u0 = getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f55236d != null && this.f55260t0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f55236d;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_filled_edittext_font_2_0_padding_top), this.f55236d.getPaddingEnd(), getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (p480xf.c.e(getContext())) {
                EditText editText2 = this.f55236d;
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_filled_edittext_font_1_3_padding_top), this.f55236d.getPaddingEnd(), getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f55260t0 != 0) {
            t();
        }
        EditText editText3 = this.f55236d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i12 = this.f55260t0;
                if (i12 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i12 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    public final void j() {
        float f10;
        float f11;
        float f12;
        RectF rectF;
        float f13;
        int i10;
        float f14;
        int i11;
        if (e()) {
            int width = this.f55236d.getWidth();
            int gravity = this.f55236d.getGravity();
            C6255c c6255c = this.f55224X0;
            boolean zB = c6255c.b(c6255c.f74969G);
            c6255c.f74971I = zB;
            Rect rect = c6255c.f75003h;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        i11 = rect.left;
                        f12 = i11;
                    } else {
                        f10 = rect.right;
                        f11 = c6255c.f75008j0;
                    }
                } else if (zB) {
                    f10 = rect.right;
                    f11 = c6255c.f75008j0;
                } else {
                    i11 = rect.left;
                    f12 = i11;
                }
                float fMax = Math.max(f12, rect.left);
                rectF = this.f55195C0;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f13 = (width / 2.0f) + (c6255c.f75008j0 / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (c6255c.f74971I) {
                        f14 = c6255c.f75008j0;
                        f13 = f14 + fMax;
                    } else {
                        i10 = rect.right;
                        f13 = i10;
                    }
                } else if (c6255c.f74971I) {
                    i10 = rect.right;
                    f13 = i10;
                } else {
                    f14 = c6255c.f75008j0;
                    f13 = f14 + fMax;
                }
                rectF.right = Math.min(f13, rect.right);
                rectF.bottom = c6255c.e() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f15 = rectF.left;
                float f16 = this.f55259s0;
                rectF.left = f15 - f16;
                rectF.right += f16;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f55262v0);
                i iVar = (i) this.f55251k0;
                iVar.getClass();
                iVar.v(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f10 = width / 2.0f;
            f11 = c6255c.f75008j0 / 2.0f;
            f12 = f10 - f11;
            float fMax2 = Math.max(f12, rect.left);
            rectF = this.f55195C0;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f13 = (width / 2.0f) + (c6255c.f75008j0 / 2.0f);
            } else {
                f13 = (width / 2.0f) + (c6255c.f75008j0 / 2.0f);
            }
            rectF.right = Math.min(f13, rect.right);
            rectF.bottom = c6255c.e() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(A a10, int i10) {
        try {
            a10.setTextAppearance(i10);
            if (a10.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        a10.setTextAppearance(com.apple.android.music.R.style.TextAppearance_AppCompat_Caption);
        a10.setTextColor(getContext().getColor(com.apple.android.music.R.color.design_error));
    }

    public final boolean m() {
        t tVar = this.f55250k;
        return (tVar.f5464o != 1 || tVar.f5467r == null || TextUtils.isEmpty(tVar.f5465p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((F9.f) this.f55200H).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z10 = this.f55266y;
        int i10 = this.f55264x;
        String string = null;
        if (i10 == -1) {
            this.f55205L.setText(String.valueOf(length));
            this.f55205L.setContentDescription(null);
            this.f55266y = false;
        } else {
            this.f55266y = length > i10;
            Context context = getContext();
            this.f55205L.setContentDescription(context.getString(this.f55266y ? com.apple.android.music.R.string.character_counter_overflowed_content_description : com.apple.android.music.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f55264x)));
            if (z10 != this.f55266y) {
                o();
            }
            String str = p430v2.a.f77185b;
            p430v2.a aVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? p430v2.a.f77188e : p430v2.a.f77187d;
            A a10 = this.f55205L;
            String string2 = getContext().getString(com.apple.android.music.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f55264x));
            if (string2 == null) {
                aVar.getClass();
            } else {
                aVar.getClass();
                p430v2.c.C0847c c0847c = p430v2.c.f77206a;
                string = aVar.c(string2).toString();
            }
            a10.setText(string);
        }
        if (this.f55236d == null || z10 == this.f55266y) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        A a10 = this.f55205L;
        if (a10 != null) {
            l(a10, this.f55266y ? this.f55207M : this.f55212Q);
            if (!this.f55266y && (colorStateList2 = this.f55237d0) != null) {
                this.f55205L.setTextColor(colorStateList2);
            }
            if (!this.f55266y || (colorStateList = this.f55240e0) == null) {
                return;
            }
            this.f55205L.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f55224X0.h(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z10 = false;
        this.f55238d1 = false;
        if (this.f55236d != null && this.f55236d.getMeasuredHeight() < (iMax = Math.max(aVar.getMeasuredHeight(), this.f55230b.getMeasuredHeight()))) {
            this.f55236d.setMinimumHeight(iMax);
            z10 = true;
        }
        boolean zQ = q();
        if (z10 || zQ) {
            this.f55236d.post(new Gf.A(this, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f55236d;
        if (editText != null) {
            Rect rect = this.f55193A0;
            C6256d.a(this, editText, rect);
            Bf.g gVar = this.f55255o0;
            if (gVar != null) {
                int i14 = rect.bottom;
                gVar.setBounds(rect.left, i14 - this.f55263w0, rect.right, i14);
            }
            Bf.g gVar2 = this.f55256p0;
            if (gVar2 != null) {
                int i15 = rect.bottom;
                gVar2.setBounds(rect.left, i15 - this.f55265x0, rect.right, i15);
            }
            if (this.f55246h0) {
                float textSize = this.f55236d.getTextSize();
                C6255c c6255c = this.f55224X0;
                if (c6255c.l != textSize) {
                    c6255c.l = textSize;
                    c6255c.i(false);
                }
                int gravity = this.f55236d.getGravity();
                c6255c.l((gravity & (-113)) | 48);
                if (c6255c.f75007j != gravity) {
                    c6255c.f75007j = gravity;
                    c6255c.i(false);
                }
                if (this.f55236d == null) {
                    throw new IllegalStateException();
                }
                boolean zD = p365rf.A.d(this);
                int i16 = rect.bottom;
                Rect rect2 = this.f55194B0;
                rect2.bottom = i16;
                int i17 = this.f55260t0;
                if (i17 == 1) {
                    rect2.left = g(rect.left, zD);
                    rect2.top = rect.top + this.f55261u0;
                    rect2.right = h(rect.right, zD);
                } else if (i17 != 2) {
                    rect2.left = g(rect.left, zD);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zD);
                } else {
                    rect2.left = this.f55236d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f55236d.getPaddingRight();
                }
                int i18 = rect2.left;
                int i19 = rect2.top;
                int i20 = rect2.right;
                int i21 = rect2.bottom;
                Rect rect3 = c6255c.f75003h;
                if (rect3.left != i18 || rect3.top != i19 || rect3.right != i20 || rect3.bottom != i21) {
                    rect3.set(i18, i19, i20, i21);
                    c6255c.f74981S = true;
                }
                if (this.f55236d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = c6255c.f74983U;
                textPaint.setTextSize(c6255c.l);
                textPaint.setTypeface(c6255c.f75029z);
                textPaint.setLetterSpacing(c6255c.f75002g0);
                float f10 = -textPaint.ascent();
                rect2.left = this.f55236d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f55260t0 != 1 || this.f55236d.getMinLines() > 1) ? rect.top + this.f55236d.getCompoundPaddingTop() : (int) (rect.centerY() - (f10 / 2.0f));
                rect2.right = rect.right - this.f55236d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f55260t0 != 1 || this.f55236d.getMinLines() > 1) ? rect.bottom - this.f55236d.getCompoundPaddingBottom() : (int) (rect2.top + f10);
                rect2.bottom = compoundPaddingBottom;
                int i22 = rect2.left;
                int i23 = rect2.top;
                int i24 = rect2.right;
                Rect rect4 = c6255c.f75001g;
                if (rect4.left != i22 || rect4.top != i23 || rect4.right != i24 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i22, i23, i24, compoundPaddingBottom);
                    c6255c.f74981S = true;
                }
                c6255c.i(false);
                if (!e() || this.f55223W0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        EditText editText;
        super.onMeasure(i10, i11);
        boolean z10 = this.f55238d1;
        com.google.android.material.textfield.a aVar = this.f55233c;
        if (!z10) {
            aVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f55238d1 = true;
        }
        if (this.f55220V != null && (editText = this.f55236d) != null) {
            this.f55220V.setGravity(editText.getGravity());
            this.f55220V.setPadding(this.f55236d.getCompoundPaddingLeft(), this.f55236d.getCompoundPaddingTop(), this.f55236d.getCompoundPaddingRight(), this.f55236d.getCompoundPaddingBottom());
        }
        aVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f4542a);
        setError(hVar.f55275c);
        if (hVar.f55276d) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f55258r0) {
            Bf.c cVar = this.f55257q0.f1352e;
            RectF rectF = this.f55195C0;
            float fA = cVar.a(rectF);
            float fA2 = this.f55257q0.f1353f.a(rectF);
            float fA3 = this.f55257q0.f1355h.a(rectF);
            float fA4 = this.f55257q0.f1354g.a(rectF);
            j jVar = this.f55257q0;
            Bf.d dVar = jVar.f1348a;
            Bf.d dVar2 = jVar.f1349b;
            Bf.d dVar3 = jVar.f1351d;
            Bf.d dVar4 = jVar.f1350c;
            new Bf.i();
            new Bf.i();
            new Bf.i();
            new Bf.i();
            Bf.f fVar = new Bf.f();
            Bf.f fVar2 = new Bf.f();
            Bf.f fVar3 = new Bf.f();
            Bf.f fVar4 = new Bf.f();
            j.a.b(dVar2);
            j.a.b(dVar);
            j.a.b(dVar4);
            j.a.b(dVar3);
            Bf.a aVar = new Bf.a(fA2);
            Bf.a aVar2 = new Bf.a(fA);
            Bf.a aVar3 = new Bf.a(fA4);
            Bf.a aVar4 = new Bf.a(fA3);
            j jVar2 = new j();
            jVar2.f1348a = dVar2;
            jVar2.f1349b = dVar;
            jVar2.f1350c = dVar3;
            jVar2.f1351d = dVar4;
            jVar2.f1352e = aVar;
            jVar2.f1353f = aVar2;
            jVar2.f1354g = aVar4;
            jVar2.f1355h = aVar3;
            jVar2.f1356i = fVar;
            jVar2.f1357j = fVar2;
            jVar2.f1358k = fVar3;
            jVar2.l = fVar4;
            this.f55258r0 = z10;
            setShapeAppearanceModel(jVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (m()) {
            hVar.f55275c = getError();
        }
        com.google.android.material.textfield.a aVar = this.f55233c;
        hVar.f55276d = aVar.f55294j != 0 && aVar.f55292g.f54887d;
        return hVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateListValueOf = this.f55242f0;
        if (colorStateListValueOf == null) {
            Context context = getContext();
            TypedValue typedValueA = p480xf.b.a(context, com.apple.android.music.R.attr.colorControlActivated);
            if (typedValueA != null) {
                int i10 = typedValueA.resourceId;
                if (i10 != 0) {
                    colorStateListValueOf = p235l2.a.b(context, i10);
                } else {
                    int i11 = typedValueA.data;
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
        EditText editText = this.f55236d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.f55236d.getTextCursorDrawable().mutate();
        if ((m() || (this.f55205L != null && this.f55266y)) && (colorStateList = this.f55244g0) != null) {
            colorStateListValueOf = colorStateList;
        }
        drawableMutate.setTintList(colorStateListValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean q() {
        boolean z10;
        if (this.f55236d == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z11 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            z zVar = this.f55230b;
            if (zVar.getMeasuredWidth() > 0) {
                int measuredWidth = zVar.getMeasuredWidth() - this.f55236d.getPaddingLeft();
                if (this.f55197E0 == null || this.f55198F0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.f55197E0 = colorDrawable;
                    this.f55198F0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.f55236d.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.f55197E0;
                if (drawable != colorDrawable2) {
                    this.f55236d.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (this.f55197E0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f55236d.getCompoundDrawablesRelative();
                this.f55236d.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f55197E0 = null;
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f55197E0 != null) {
            Drawable[] compoundDrawablesRelative3 = this.f55236d.getCompoundDrawablesRelative();
            this.f55236d.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.f55197E0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.material.textfield.a aVar = this.f55233c;
        if ((aVar.e() || ((aVar.f55294j != 0 && aVar.d()) || aVar.f55279M != null)) && aVar.getMeasuredWidth() > 0) {
            int measuredWidth2 = aVar.f55280Q.getMeasuredWidth() - this.f55236d.getPaddingRight();
            if (aVar.e()) {
                checkableImageButton = aVar.f55288c;
            } else if (aVar.f55294j != 0 && aVar.d()) {
                checkableImageButton = aVar.f55292g;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.f55236d.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.f55201H0;
            if (colorDrawable3 != null && this.f55202I0 != measuredWidth2) {
                this.f55202I0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f55236d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f55201H0, compoundDrawablesRelative4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.f55201H0 = colorDrawable4;
                this.f55202I0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative4[2];
            ColorDrawable colorDrawable5 = this.f55201H0;
            if (drawable2 != colorDrawable5) {
                this.f55203J0 = drawable2;
                this.f55236d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                return true;
            }
        } else if (this.f55201H0 != null) {
            Drawable[] compoundDrawablesRelative5 = this.f55236d.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.f55201H0) {
                this.f55236d.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.f55203J0, compoundDrawablesRelative5[3]);
            } else {
                z11 = z10;
            }
            this.f55201H0 = null;
            return z11;
        }
        return z10;
    }

    public final void r() {
        Drawable background;
        A a10;
        EditText editText = this.f55236d;
        if (editText == null || this.f55260t0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = F.f68671a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(C5731j.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f55266y && (a10 = this.f55205L) != null) {
            drawableMutate.setColorFilter(C5731j.c(a10.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f55236d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.f55236d;
        if (editText == null || this.f55251k0 == null) {
            return;
        }
        if ((this.f55254n0 || editText.getBackground() == null) && this.f55260t0 != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f55236d;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            editText2.setBackground(editTextBoxBackground);
            this.f55254n0 = true;
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f55268z0 != i10) {
            this.f55268z0 = i10;
            this.f55213Q0 = i10;
            this.f55215S0 = i10;
            this.f55217T0 = i10;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(getContext().getColor(i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f55213Q0 = defaultColor;
        this.f55268z0 = defaultColor;
        this.f55214R0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f55215S0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f55217T0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f55260t0) {
            return;
        }
        this.f55260t0 = i10;
        if (this.f55236d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f55261u0 = i10;
    }

    public void setBoxCornerFamily(int i10) {
        j.a aVarG = this.f55257q0.g();
        Bf.c cVar = this.f55257q0.f1352e;
        Bf.d dVarC = b0.c(i10);
        aVarG.f1359a = dVarC;
        j.a.b(dVarC);
        aVarG.f1363e = cVar;
        Bf.c cVar2 = this.f55257q0.f1353f;
        Bf.d dVarC2 = b0.c(i10);
        aVarG.f1360b = dVarC2;
        j.a.b(dVarC2);
        aVarG.f1364f = cVar2;
        Bf.c cVar3 = this.f55257q0.f1355h;
        Bf.d dVarC3 = b0.c(i10);
        aVarG.f1362d = dVarC3;
        j.a.b(dVarC3);
        aVarG.f1366h = cVar3;
        Bf.c cVar4 = this.f55257q0.f1354g;
        Bf.d dVarC4 = b0.c(i10);
        aVarG.f1361c = dVarC4;
        j.a.b(dVarC4);
        aVarG.f1365g = cVar4;
        this.f55257q0 = aVarG.a();
        b();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f55210O0 != i10) {
            this.f55210O0 = i10;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f55208M0 = colorStateList.getDefaultColor();
            this.f55219U0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f55209N0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f55210O0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f55210O0 != colorStateList.getDefaultColor()) {
            this.f55210O0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f55211P0 != colorStateList) {
            this.f55211P0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f55263w0 = i10;
        x();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f55265x0 = i10;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.l != z10) {
            t tVar = this.f55250k;
            if (z10) {
                A a10 = new A(getContext());
                this.f55205L = a10;
                a10.setId(com.apple.android.music.R.id.textinput_counter);
                Typeface typeface = this.f55196D0;
                if (typeface != null) {
                    this.f55205L.setTypeface(typeface);
                }
                this.f55205L.setMaxLines(1);
                tVar.a(this.f55205L, 2);
                ((ViewGroup.MarginLayoutParams) this.f55205L.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f55205L != null) {
                    EditText editText = this.f55236d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                tVar.g(this.f55205L, 2);
                this.f55205L = null;
            }
            this.l = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f55264x != i10) {
            if (i10 > 0) {
                this.f55264x = i10;
            } else {
                this.f55264x = -1;
            }
            if (!this.l || this.f55205L == null) {
                return;
            }
            EditText editText = this.f55236d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f55207M != i10) {
            this.f55207M = i10;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f55240e0 != colorStateList) {
            this.f55240e0 = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f55212Q != i10) {
            this.f55212Q = i10;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f55237d0 != colorStateList) {
            this.f55237d0 = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f55242f0 != colorStateList) {
            this.f55242f0 = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f55244g0 != colorStateList) {
            this.f55244g0 = colorStateList;
            if (m() || (this.f55205L != null && this.f55266y)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f55204K0 = colorStateList;
        this.f55206L0 = colorStateList;
        if (this.f55236d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        k(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f55233c.f55292g.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f55233c.f55292g.setCheckable(z10);
    }

    public void setEndIconContentDescription(int i10) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        CharSequence text = i10 != 0 ? aVar.getResources().getText(i10) : null;
        CheckableImageButton checkableImageButton = aVar.f55292g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i10) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        Drawable drawableF = i10 != 0 ? Bj.a.f(aVar.getContext(), i10) : null;
        CheckableImageButton checkableImageButton = aVar.f55292g;
        checkableImageButton.setImageDrawable(drawableF);
        if (drawableF != null) {
            ColorStateList colorStateList = aVar.l;
            PorterDuff.Mode mode = aVar.f55296x;
            TextInputLayout textInputLayout = aVar.f55285a;
            s.a(textInputLayout, checkableImageButton, colorStateList, mode);
            s.c(textInputLayout, checkableImageButton, aVar.l);
        }
    }

    public void setEndIconMinSize(int i10) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        if (i10 < 0) {
            aVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != aVar.f55297y) {
            aVar.f55297y = i10;
            CheckableImageButton checkableImageButton = aVar.f55292g;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
            CheckableImageButton checkableImageButton2 = aVar.f55288c;
            checkableImageButton2.setMinimumWidth(i10);
            checkableImageButton2.setMinimumHeight(i10);
        }
    }

    public void setEndIconMode(int i10) {
        this.f55233c.g(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        View.OnLongClickListener onLongClickListener = aVar.f55278L;
        CheckableImageButton checkableImageButton = aVar.f55292g;
        checkableImageButton.setOnClickListener(onClickListener);
        s.d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.f55278L = onLongClickListener;
        CheckableImageButton checkableImageButton = aVar.f55292g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        s.d(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.f55277H = scaleType;
        aVar.f55292g.setScaleType(scaleType);
        aVar.f55288c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        if (aVar.l != colorStateList) {
            aVar.l = colorStateList;
            s.a(aVar.f55285a, aVar.f55292g, colorStateList, aVar.f55296x);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        if (aVar.f55296x != mode) {
            aVar.f55296x = mode;
            s.a(aVar.f55285a, aVar.f55292g, aVar.l, mode);
        }
    }

    public void setEndIconVisible(boolean z10) {
        this.f55233c.h(z10);
    }

    public void setError(CharSequence charSequence) {
        t tVar = this.f55250k;
        if (!tVar.f5466q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            tVar.f();
            return;
        }
        tVar.c();
        tVar.f5465p = charSequence;
        tVar.f5467r.setText(charSequence);
        int i10 = tVar.f5463n;
        if (i10 != 1) {
            tVar.f5464o = 1;
        }
        tVar.i(i10, tVar.f5464o, tVar.h(tVar.f5467r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        t tVar = this.f55250k;
        tVar.f5469t = i10;
        A a10 = tVar.f5467r;
        if (a10 != null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            a10.setAccessibilityLiveRegion(i10);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        t tVar = this.f55250k;
        tVar.f5468s = charSequence;
        A a10 = tVar.f5467r;
        if (a10 != null) {
            a10.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z10) {
        t tVar = this.f55250k;
        if (tVar.f5466q == z10) {
            return;
        }
        tVar.c();
        TextInputLayout textInputLayout = tVar.f5458h;
        if (z10) {
            A a10 = new A(tVar.f5457g);
            tVar.f5467r = a10;
            a10.setId(com.apple.android.music.R.id.textinput_error);
            tVar.f5467r.setTextAlignment(5);
            Typeface typeface = tVar.f5450B;
            if (typeface != null) {
                tVar.f5467r.setTypeface(typeface);
            }
            int i10 = tVar.f5470u;
            tVar.f5470u = i10;
            A a11 = tVar.f5467r;
            if (a11 != null) {
                textInputLayout.l(a11, i10);
            }
            ColorStateList colorStateList = tVar.f5471v;
            tVar.f5471v = colorStateList;
            A a12 = tVar.f5467r;
            if (a12 != null && colorStateList != null) {
                a12.setTextColor(colorStateList);
            }
            CharSequence charSequence = tVar.f5468s;
            tVar.f5468s = charSequence;
            A a13 = tVar.f5467r;
            if (a13 != null) {
                a13.setContentDescription(charSequence);
            }
            int i11 = tVar.f5469t;
            tVar.f5469t = i11;
            A a14 = tVar.f5467r;
            if (a14 != null) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                a14.setAccessibilityLiveRegion(i11);
            }
            tVar.f5467r.setVisibility(4);
            tVar.a(tVar.f5467r, 0);
        } else {
            tVar.f();
            tVar.g(tVar.f5467r, 0);
            tVar.f5467r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        tVar.f5466q = z10;
    }

    public void setErrorIconDrawable(int i10) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.i(i10 != 0 ? Bj.a.f(aVar.getContext(), i10) : null);
        s.c(aVar.f55285a, aVar.f55288c, aVar.f55289d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        CheckableImageButton checkableImageButton = aVar.f55288c;
        View.OnLongClickListener onLongClickListener = aVar.f55291f;
        checkableImageButton.setOnClickListener(onClickListener);
        s.d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.f55291f = onLongClickListener;
        CheckableImageButton checkableImageButton = aVar.f55288c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        s.d(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        if (aVar.f55289d != colorStateList) {
            aVar.f55289d = colorStateList;
            s.a(aVar.f55285a, aVar.f55288c, colorStateList, aVar.f55290e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        if (aVar.f55290e != mode) {
            aVar.f55290e = mode;
            s.a(aVar.f55285a, aVar.f55288c, aVar.f55289d, mode);
        }
    }

    public void setErrorTextAppearance(int i10) {
        t tVar = this.f55250k;
        tVar.f5470u = i10;
        A a10 = tVar.f5467r;
        if (a10 != null) {
            tVar.f5458h.l(a10, i10);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        t tVar = this.f55250k;
        tVar.f5471v = colorStateList;
        A a10 = tVar.f5467r;
        if (a10 == null || colorStateList == null) {
            return;
        }
        a10.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f55225Y0 != z10) {
            this.f55225Y0 = z10;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        t tVar = this.f55250k;
        if (zIsEmpty) {
            if (tVar.f5472x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!tVar.f5472x) {
            setHelperTextEnabled(true);
        }
        tVar.c();
        tVar.w = charSequence;
        tVar.f5473y.setText(charSequence);
        int i10 = tVar.f5463n;
        if (i10 != 2) {
            tVar.f5464o = 2;
        }
        tVar.i(i10, tVar.f5464o, tVar.h(tVar.f5473y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        t tVar = this.f55250k;
        tVar.f5449A = colorStateList;
        A a10 = tVar.f5473y;
        if (a10 == null || colorStateList == null) {
            return;
        }
        a10.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        t tVar = this.f55250k;
        if (tVar.f5472x == z10) {
            return;
        }
        tVar.c();
        if (z10) {
            A a10 = new A(tVar.f5457g);
            tVar.f5473y = a10;
            a10.setId(com.apple.android.music.R.id.textinput_helper_text);
            tVar.f5473y.setTextAlignment(5);
            Typeface typeface = tVar.f5450B;
            if (typeface != null) {
                tVar.f5473y.setTypeface(typeface);
            }
            tVar.f5473y.setVisibility(4);
            A a11 = tVar.f5473y;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            a11.setAccessibilityLiveRegion(1);
            int i10 = tVar.f5474z;
            tVar.f5474z = i10;
            A a12 = tVar.f5473y;
            if (a12 != null) {
                a12.setTextAppearance(i10);
            }
            ColorStateList colorStateList = tVar.f5449A;
            tVar.f5449A = colorStateList;
            A a13 = tVar.f5473y;
            if (a13 != null && colorStateList != null) {
                a13.setTextColor(colorStateList);
            }
            tVar.a(tVar.f5473y, 1);
            tVar.f5473y.setAccessibilityDelegate(new u(tVar));
        } else {
            tVar.c();
            int i11 = tVar.f5463n;
            if (i11 == 2) {
                tVar.f5464o = 0;
            }
            tVar.i(i11, tVar.f5464o, tVar.h(tVar.f5473y, ""));
            tVar.g(tVar.f5473y, 1);
            tVar.f5473y = null;
            TextInputLayout textInputLayout = tVar.f5458h;
            textInputLayout.r();
            textInputLayout.x();
        }
        tVar.f5472x = z10;
    }

    public void setHelperTextTextAppearance(int i10) {
        t tVar = this.f55250k;
        tVar.f5474z = i10;
        A a10 = tVar.f5473y;
        if (a10 != null) {
            a10.setTextAppearance(i10);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f55246h0) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f55226Z0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f55246h0) {
            this.f55246h0 = z10;
            if (z10) {
                CharSequence hint = this.f55236d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f55247i0)) {
                        setHint(hint);
                    }
                    this.f55236d.setHint((CharSequence) null);
                }
                this.f55249j0 = true;
            } else {
                this.f55249j0 = false;
                if (!TextUtils.isEmpty(this.f55247i0) && TextUtils.isEmpty(this.f55236d.getHint())) {
                    this.f55236d.setHint(this.f55247i0);
                }
                setHintInternal(null);
            }
            if (this.f55236d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        C6255c c6255c = this.f55224X0;
        c6255c.k(i10);
        this.f55206L0 = c6255c.f75016o;
        if (this.f55236d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f55206L0 != colorStateList) {
            if (this.f55204K0 == null) {
                C6255c c6255c = this.f55224X0;
                if (c6255c.f75016o != colorStateList) {
                    c6255c.f75016o = colorStateList;
                    c6255c.i(false);
                }
            }
            this.f55206L0 = colorStateList;
            if (this.f55236d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(e eVar) {
        this.f55200H = eVar;
    }

    public void setMaxEms(int i10) {
        this.f55243g = i10;
        EditText editText = this.f55236d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f55248j = i10;
        EditText editText = this.f55236d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f55241f = i10;
        EditText editText = this.f55236d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f55245h = i10;
        EditText editText = this.f55236d;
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
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.f55292g.setContentDescription(i10 != 0 ? aVar.getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.f55292g.setImageDrawable(i10 != 0 ? Bj.a.f(aVar.getContext(), i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        if (z10 && aVar.f55294j != 1) {
            aVar.g(1);
        } else if (z10) {
            aVar.getClass();
        } else {
            aVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.l = colorStateList;
        s.a(aVar.f55285a, aVar.f55292g, colorStateList, aVar.f55296x);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.f55296x = mode;
        s.a(aVar.f55285a, aVar.f55292g, aVar.l, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f55220V == null) {
            A a10 = new A(getContext());
            this.f55220V = a10;
            a10.setId(com.apple.android.music.R.id.textinput_placeholder);
            A a11 = this.f55220V;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            a11.setImportantForAccessibility(2);
            p433v5.f fVarD = d();
            this.f55231b0 = fVarD;
            fVarD.f77345b = 67L;
            this.f55234c0 = d();
            setPlaceholderTextAppearance(this.f55228a0);
            setPlaceholderTextColor(this.f55222W);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f55218U) {
                setPlaceholderTextEnabled(true);
            }
            this.f55216T = charSequence;
        }
        EditText editText = this.f55236d;
        v(editText == null ? null : editText.getText());
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f55228a0 = i10;
        A a10 = this.f55220V;
        if (a10 != null) {
            a10.setTextAppearance(i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f55222W != colorStateList) {
            this.f55222W = colorStateList;
            A a10 = this.f55220V;
            if (a10 == null || colorStateList == null) {
                return;
            }
            a10.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        z zVar = this.f55230b;
        zVar.getClass();
        zVar.f5499c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        zVar.f5498b.setText(charSequence);
        zVar.e();
    }

    public void setPrefixTextAppearance(int i10) {
        this.f55230b.f5498b.setTextAppearance(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f55230b.f5498b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(j jVar) {
        Bf.g gVar = this.f55251k0;
        if (gVar == null || gVar.f1316a.f1329a == jVar) {
            return;
        }
        this.f55257q0 = jVar;
        b();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f55230b.f5500d.setCheckable(z10);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f55230b.f5500d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? Bj.a.f(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        z zVar = this.f55230b;
        if (i10 < 0) {
            zVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != zVar.f5503g) {
            zVar.f5503g = i10;
            CheckableImageButton checkableImageButton = zVar.f5500d;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        z zVar = this.f55230b;
        View.OnLongClickListener onLongClickListener = zVar.f5505j;
        CheckableImageButton checkableImageButton = zVar.f5500d;
        checkableImageButton.setOnClickListener(onClickListener);
        s.d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        z zVar = this.f55230b;
        zVar.f5505j = onLongClickListener;
        CheckableImageButton checkableImageButton = zVar.f5500d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        s.d(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        z zVar = this.f55230b;
        zVar.f5504h = scaleType;
        zVar.f5500d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        z zVar = this.f55230b;
        if (zVar.f5501e != colorStateList) {
            zVar.f5501e = colorStateList;
            s.a(zVar.f5497a, zVar.f5500d, colorStateList, zVar.f5502f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        z zVar = this.f55230b;
        if (zVar.f5502f != mode) {
            zVar.f5502f = mode;
            s.a(zVar.f5497a, zVar.f5500d, zVar.f5501e, mode);
        }
    }

    public void setStartIconVisible(boolean z10) {
        this.f55230b.c(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.getClass();
        aVar.f55279M = TextUtils.isEmpty(charSequence) ? null : charSequence;
        aVar.f55280Q.setText(charSequence);
        aVar.n();
    }

    public void setSuffixTextAppearance(int i10) {
        this.f55233c.f55280Q.setTextAppearance(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f55233c.f55280Q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.f55236d;
        if (editText != null) {
            E.k(editText, dVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f55196D0) {
            this.f55196D0 = typeface;
            C6255c c6255c = this.f55224X0;
            boolean zM = c6255c.m(typeface);
            boolean zO = c6255c.o(typeface);
            if (zM || zO) {
                c6255c.i(false);
            }
            t tVar = this.f55250k;
            if (typeface != tVar.f5450B) {
                tVar.f5450B = typeface;
                A a10 = tVar.f5467r;
                if (a10 != null) {
                    a10.setTypeface(typeface);
                }
                A a11 = tVar.f5473y;
                if (a11 != null) {
                    a11.setTypeface(typeface);
                }
            }
            A a12 = this.f55205L;
            if (a12 != null) {
                a12.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f55260t0 != 1) {
            FrameLayout frameLayout = this.f55227a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        A a10;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f55236d;
        boolean z12 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f55236d;
        boolean z13 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f55204K0;
        C6255c c6255c = this.f55224X0;
        if (colorStateList2 != null) {
            c6255c.j(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f55204K0;
            c6255c.j(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f55219U0) : this.f55219U0));
        } else if (m()) {
            A a11 = this.f55250k.f5467r;
            c6255c.j(a11 != null ? a11.getTextColors() : null);
        } else if (this.f55266y && (a10 = this.f55205L) != null) {
            c6255c.j(a10.getTextColors());
        } else if (z13 && (colorStateList = this.f55206L0) != null && c6255c.f75016o != colorStateList) {
            c6255c.f75016o = colorStateList;
            c6255c.i(false);
        }
        com.google.android.material.textfield.a aVar = this.f55233c;
        z zVar = this.f55230b;
        if (z12 || !this.f55225Y0 || (isEnabled() && z13)) {
            if (z11 || this.f55223W0) {
                ValueAnimator valueAnimator = this.f55229a1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f55229a1.cancel();
                }
                if (z10 && this.f55226Z0) {
                    a(1.0f);
                } else {
                    c6255c.p(1.0f);
                }
                this.f55223W0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f55236d;
                v(editText3 != null ? editText3.getText() : null);
                zVar.f5506k = false;
                zVar.e();
                aVar.f55281T = false;
                aVar.n();
                return;
            }
            return;
        }
        if (z11 || !this.f55223W0) {
            ValueAnimator valueAnimator2 = this.f55229a1;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f55229a1.cancel();
            }
            if (z10 && this.f55226Z0) {
                a(0.0f);
            } else {
                c6255c.p(0.0f);
            }
            if (e() && !((i) this.f55251k0).f5421a0.f5422s.isEmpty() && e()) {
                ((i) this.f55251k0).v(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f55223W0 = true;
            A a12 = this.f55220V;
            if (a12 != null && this.f55218U) {
                a12.setText((CharSequence) null);
                p433v5.t.a(this.f55227a, this.f55234c0);
                this.f55220V.setVisibility(4);
            }
            zVar.f5506k = true;
            zVar.e();
            aVar.f55281T = true;
            aVar.n();
        }
    }

    public final void v(Editable editable) {
        ((F9.f) this.f55200H).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f55227a;
        if (length != 0 || this.f55223W0) {
            A a10 = this.f55220V;
            if (a10 == null || !this.f55218U) {
                return;
            }
            a10.setText((CharSequence) null);
            p433v5.t.a(frameLayout, this.f55234c0);
            this.f55220V.setVisibility(4);
            return;
        }
        if (this.f55220V == null || !this.f55218U || TextUtils.isEmpty(this.f55216T)) {
            return;
        }
        this.f55220V.setText(this.f55216T);
        p433v5.t.a(frameLayout, this.f55231b0);
        this.f55220V.setVisibility(0);
        this.f55220V.bringToFront();
        announceForAccessibility(this.f55216T);
    }

    public final void w(boolean z10, boolean z11) {
        int defaultColor = this.f55211P0.getDefaultColor();
        int colorForState = this.f55211P0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f55211P0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f55267y0 = colorForState2;
        } else if (z11) {
            this.f55267y0 = colorForState;
        } else {
            this.f55267y0 = defaultColor;
        }
    }

    public final void x() {
        A a10;
        EditText editText;
        EditText editText2;
        if (this.f55251k0 == null || this.f55260t0 == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f55236d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f55236d) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f55267y0 = this.f55219U0;
        } else if (m()) {
            if (this.f55211P0 != null) {
                w(z11, z10);
            } else {
                this.f55267y0 = getErrorCurrentTextColors();
            }
        } else if (!this.f55266y || (a10 = this.f55205L) == null) {
            if (z11) {
                this.f55267y0 = this.f55210O0;
            } else if (z10) {
                this.f55267y0 = this.f55209N0;
            } else {
                this.f55267y0 = this.f55208M0;
            }
        } else if (this.f55211P0 != null) {
            w(z11, z10);
        } else {
            this.f55267y0 = a10.getCurrentTextColor();
        }
        p();
        com.google.android.material.textfield.a aVar = this.f55233c;
        aVar.l();
        CheckableImageButton checkableImageButton = aVar.f55288c;
        ColorStateList colorStateList = aVar.f55289d;
        TextInputLayout textInputLayout = aVar.f55285a;
        s.c(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = aVar.l;
        CheckableImageButton checkableImageButton2 = aVar.f55292g;
        s.c(textInputLayout, checkableImageButton2, colorStateList2);
        if (aVar.b() instanceof q) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                s.a(textInputLayout, checkableImageButton2, aVar.l, aVar.f55296x);
            } else {
                Drawable drawableMutate = checkableImageButton2.getDrawable().mutate();
                drawableMutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(drawableMutate);
            }
        }
        z zVar = this.f55230b;
        s.c(zVar.f5497a, zVar.f5500d, zVar.f5501e);
        if (this.f55260t0 == 2) {
            int i10 = this.f55262v0;
            if (z11 && isEnabled()) {
                this.f55262v0 = this.f55265x0;
            } else {
                this.f55262v0 = this.f55263w0;
            }
            if (this.f55262v0 != i10 && e() && !this.f55223W0) {
                if (e()) {
                    ((i) this.f55251k0).v(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.f55260t0 == 1) {
            if (!isEnabled()) {
                this.f55268z0 = this.f55214R0;
            } else if (z10 && !z11) {
                this.f55268z0 = this.f55217T0;
            } else if (z11) {
                this.f55268z0 = this.f55215S0;
            } else {
                this.f55268z0 = this.f55213Q0;
            }
        }
        b();
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.textInputStyle);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f55230b.b(drawable);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_TextInputLayout), attributeSet, i10);
        this.f55241f = -1;
        this.f55243g = -1;
        this.f55245h = -1;
        this.f55248j = -1;
        this.f55250k = new t(this);
        this.f55200H = new F9.f();
        this.f55193A0 = new Rect();
        this.f55194B0 = new Rect();
        this.f55195C0 = new RectF();
        this.f55199G0 = new LinkedHashSet<>();
        C6255c c6255c = new C6255c(this);
        this.f55224X0 = c6255c;
        this.f55238d1 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f55227a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = Xe.b.f26355a;
        c6255c.f74985W = linearInterpolator;
        c6255c.i(false);
        c6255c.f74984V = linearInterpolator;
        c6255c.i(false);
        c6255c.l(8388659);
        X xE = x.e(context2, attributeSet, We.a.f25030Z, i10, com.apple.android.music.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        z zVar = new z(this, xE);
        this.f55230b = zVar;
        TypedArray typedArray = xE.f68786b;
        this.f55246h0 = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.f55226Z0 = typedArray.getBoolean(47, true);
        this.f55225Y0 = typedArray.getBoolean(42, true);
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
        this.f55257q0 = j.c(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_TextInputLayout).a();
        this.f55259s0 = context2.getResources().getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f55261u0 = typedArray.getDimensionPixelOffset(9, 0);
        this.f55263w0 = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f55265x0 = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f55262v0 = this.f55263w0;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        j.a aVarG = this.f55257q0.g();
        if (dimension >= 0.0f) {
            aVarG.f(dimension);
        }
        if (dimension2 >= 0.0f) {
            aVarG.g(dimension2);
        }
        if (dimension3 >= 0.0f) {
            aVarG.e(dimension3);
        }
        if (dimension4 >= 0.0f) {
            aVarG.d(dimension4);
        }
        this.f55257q0 = aVarG.a();
        ColorStateList colorStateListB = p480xf.c.b(context2, xE, 7);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.f55213Q0 = defaultColor;
            this.f55268z0 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.f55214R0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.f55215S0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f55217T0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f55215S0 = this.f55213Q0;
                ColorStateList colorStateListB2 = p235l2.a.b(context2, com.apple.android.music.R.color.mtrl_filled_background_color);
                this.f55214R0 = colorStateListB2.getColorForState(new int[]{-16842910}, -1);
                this.f55217T0 = colorStateListB2.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f55268z0 = 0;
            this.f55213Q0 = 0;
            this.f55214R0 = 0;
            this.f55215S0 = 0;
            this.f55217T0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListA = xE.a(1);
            this.f55206L0 = colorStateListA;
            this.f55204K0 = colorStateListA;
        }
        ColorStateList colorStateListB3 = p480xf.c.b(context2, xE, 14);
        this.f55210O0 = typedArray.getColor(14, 0);
        this.f55208M0 = context2.getColor(com.apple.android.music.R.color.mtrl_textinput_default_box_stroke_color);
        this.f55219U0 = context2.getColor(com.apple.android.music.R.color.mtrl_textinput_disabled_color);
        this.f55209N0 = context2.getColor(com.apple.android.music.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB3 != null) {
            setBoxStrokeColorStateList(colorStateListB3);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(p480xf.c.b(context2, xE, 15));
        }
        if (typedArray.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(49, 0));
        }
        this.f55242f0 = xE.a(24);
        this.f55244g0 = xE.a(25);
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
        this.f55212Q = typedArray.getResourceId(22, 0);
        this.f55207M = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i11);
        setCounterOverflowTextAppearance(this.f55207M);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f55212Q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(xE.a(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(xE.a(46));
        }
        if (typedArray.hasValue(50)) {
            setHintTextColor(xE.a(50));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(xE.a(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(xE.a(21));
        }
        if (typedArray.hasValue(58)) {
            setPlaceholderTextColor(xE.a(58));
        }
        com.google.android.material.textfield.a aVar = new com.google.android.material.textfield.a(this, xE);
        this.f55233c = aVar;
        boolean z13 = typedArray.getBoolean(0, true);
        xE.g();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setImportantForAccessibility(2);
        E.g.b(this, 1);
        frameLayout.addView(zVar);
        frameLayout.addView(aVar);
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
        this.f55233c.f55292g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f55233c.f55292g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f55233c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f55233c.f55292g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        com.google.android.material.textfield.a aVar = this.f55233c;
        CheckableImageButton checkableImageButton = aVar.f55292g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = aVar.l;
            PorterDuff.Mode mode = aVar.f55296x;
            TextInputLayout textInputLayout = aVar.f55285a;
            s.a(textInputLayout, checkableImageButton, colorStateList, mode);
            s.c(textInputLayout, checkableImageButton, aVar.l);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditText f55270b;

        public a(EditText editText) {
            this.f55270b = editText;
            this.f55269a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.u(!textInputLayout.f55235c1, false);
            if (textInputLayout.l) {
                textInputLayout.n(editable);
            }
            if (textInputLayout.f55218U) {
                textInputLayout.v(editable);
            }
            EditText editText = this.f55270b;
            int lineCount = editText.getLineCount();
            int i10 = this.f55269a;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    int minimumHeight = editText.getMinimumHeight();
                    int i11 = textInputLayout.f55221V0;
                    if (minimumHeight != i11) {
                        editText.setMinimumHeight(i11);
                    }
                }
                this.f55269a = lineCount;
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
