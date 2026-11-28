package com.google.android.material.textfield;

import Gf.g;
import Gf.h;
import Gf.q;
import Gf.r;
import Gf.s;
import Gf.y;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.apple.android.music.R;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p330q.A;
import p330q.X;
import p365rf.w;
import p468x2.E;
import p468x2.Q;
import p488y2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class a extends LinearLayout {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ImageView.ScaleType f55277H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public View.OnLongClickListener f55278L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public CharSequence f55279M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final A f55280Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f55281T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public EditText f55282U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final AccessibilityManager f55283V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p488y2.d f55284W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f55285a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final C0640a f55286a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f55287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f55288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f55289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f55290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f55291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckableImageButton f55292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f55293h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f55294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashSet<TextInputLayout.g> f55295k;
    public ColorStateList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public PorterDuff.Mode f55296x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f55297y;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0640a extends w {
        public C0640a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            a.this.b().a();
        }

        @Override // p365rf.w, android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            a.this.b().b();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements TextInputLayout.f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(TextInputLayout textInputLayout) {
            a aVar = a.this;
            if (aVar.f55282U == textInputLayout.getEditText()) {
                return;
            }
            EditText editText = aVar.f55282U;
            C0640a c0640a = aVar.f55286a0;
            if (editText != null) {
                editText.removeTextChangedListener(c0640a);
                if (aVar.f55282U.getOnFocusChangeListener() == aVar.b().e()) {
                    aVar.f55282U.setOnFocusChangeListener(null);
                }
            }
            EditText editText2 = textInputLayout.getEditText();
            aVar.f55282U = editText2;
            if (editText2 != null) {
                editText2.addTextChangedListener(c0640a);
            }
            aVar.b().m(aVar.f55282U);
            aVar.j(aVar.b());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager;
            a aVar = a.this;
            if (aVar.f55284W == null || (accessibilityManager = aVar.f55283V) == null) {
                return;
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (aVar.isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new e(aVar.f55284W));
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            AccessibilityManager accessibilityManager;
            a aVar = a.this;
            p488y2.d dVar = aVar.f55284W;
            if (dVar == null || (accessibilityManager = aVar.f55283V) == null) {
                return;
            }
            accessibilityManager.removeTouchExplorationStateChangeListener(new e(dVar));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<r> f55301a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f55302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f55304d;

        public d(a aVar, X x10) {
            this.f55302b = aVar;
            TypedArray typedArray = x10.f68786b;
            this.f55303c = typedArray.getResourceId(28, 0);
            this.f55304d = typedArray.getResourceId(52, 0);
        }
    }

    public a(TextInputLayout textInputLayout, X x10) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f55294j = 0;
        this.f55295k = new LinkedHashSet<>();
        this.f55286a0 = new C0640a();
        b bVar = new b();
        this.f55283V = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f55285a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f55287b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f55288c = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f55292g = checkableImageButtonA2;
        this.f55293h = new d(this, x10);
        A a10 = new A(getContext());
        this.f55280Q = a10;
        TypedArray typedArray = x10.f68786b;
        if (typedArray.hasValue(38)) {
            this.f55289d = p480xf.c.b(getContext(), x10, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f55290e = p365rf.A.e(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(x10.b(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.l = p480xf.c.b(getContext(), x10, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f55296x = p365rf.A.e(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButtonA2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.l = p480xf.c.b(getContext(), x10, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f55296x = p365rf.A.e(typedArray.getInt(55, -1), null);
            }
            g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f55297y) {
            this.f55297y = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeB = s.b(typedArray.getInt(31, -1));
            this.f55277H = scaleTypeB;
            checkableImageButtonA2.setScaleType(scaleTypeB);
            checkableImageButtonA.setScaleType(scaleTypeB);
        }
        a10.setVisibility(8);
        a10.setId(R.id.textinput_suffix_text);
        a10.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        a10.setAccessibilityLiveRegion(1);
        a10.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            a10.setTextColor(x10.a(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.f55279M = TextUtils.isEmpty(text3) ? null : text3;
        a10.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(a10);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f55199G0.add(bVar);
        if (textInputLayout.f55236d != null) {
            bVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new c());
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        if (p480xf.c.e(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final r b() {
        r hVar;
        int i10 = this.f55294j;
        d dVar = this.f55293h;
        SparseArray<r> sparseArray = dVar.f55301a;
        r rVar = sparseArray.get(i10);
        if (rVar != null) {
            return rVar;
        }
        a aVar = dVar.f55302b;
        if (i10 == -1) {
            hVar = new h(aVar);
        } else if (i10 == 0) {
            hVar = new Gf.w(aVar);
        } else if (i10 == 1) {
            hVar = new y(aVar, dVar.f55304d);
        } else if (i10 == 2) {
            hVar = new g(aVar);
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException(F9.c.a(i10, "Invalid end icon mode: "));
            }
            hVar = new q(aVar);
        }
        sparseArray.append(i10, hVar);
        return hVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f55292g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        return this.f55280Q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.f55287b.getVisibility() == 0 && this.f55292g.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f55288c.getVisibility() == 0;
    }

    public final void f(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean z12;
        r rVarB = b();
        boolean zK = rVarB.k();
        CheckableImageButton checkableImageButton = this.f55292g;
        boolean z13 = true;
        if (!zK || (z12 = checkableImageButton.f54887d) == rVarB.l()) {
            z11 = false;
        } else {
            checkableImageButton.setChecked(!z12);
            z11 = true;
        }
        if (!(rVarB instanceof q) || (zIsActivated = checkableImageButton.isActivated()) == rVarB.j()) {
            z13 = z11;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z10 || z13) {
            s.c(this.f55285a, checkableImageButton, this.l);
        }
    }

    public final void g(int i10) {
        if (this.f55294j == i10) {
            return;
        }
        r rVarB = b();
        p488y2.d dVar = this.f55284W;
        AccessibilityManager accessibilityManager = this.f55283V;
        if (dVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new e(dVar));
        }
        this.f55284W = null;
        rVarB.s();
        this.f55294j = i10;
        Iterator<TextInputLayout.g> it = this.f55295k.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        h(i10 != 0);
        r rVarB2 = b();
        int iD = this.f55293h.f55303c;
        if (iD == 0) {
            iD = rVarB2.d();
        }
        Drawable drawableF = iD != 0 ? Bj.a.f(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.f55292g;
        checkableImageButton.setImageDrawable(drawableF);
        TextInputLayout textInputLayout = this.f55285a;
        if (drawableF != null) {
            s.a(textInputLayout, checkableImageButton, this.l, this.f55296x);
            s.c(textInputLayout, checkableImageButton, this.l);
        }
        int iC = rVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(rVarB2.k());
        if (!rVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        rVarB2.r();
        p488y2.d dVarH = rVarB2.h();
        this.f55284W = dVarH;
        if (dVarH != null && accessibilityManager != null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new e(this.f55284W));
            }
        }
        View.OnClickListener onClickListenerF = rVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f55278L;
        checkableImageButton.setOnClickListener(onClickListenerF);
        s.d(checkableImageButton, onLongClickListener);
        EditText editText = this.f55282U;
        if (editText != null) {
            rVarB2.m(editText);
            j(rVarB2);
        }
        s.a(textInputLayout, checkableImageButton, this.l, this.f55296x);
        f(true);
    }

    public final void h(boolean z10) {
        if (d() != z10) {
            this.f55292g.setVisibility(z10 ? 0 : 8);
            k();
            m();
            this.f55285a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f55288c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        s.a(this.f55285a, checkableImageButton, this.f55289d, this.f55290e);
    }

    public final void j(r rVar) {
        if (this.f55282U == null) {
            return;
        }
        if (rVar.e() != null) {
            this.f55282U.setOnFocusChangeListener(rVar.e());
        }
        if (rVar.g() != null) {
            this.f55292g.setOnFocusChangeListener(rVar.g());
        }
    }

    public final void k() {
        this.f55287b.setVisibility((this.f55292g.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.f55279M == null || this.f55281T) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f55288c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f55285a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f55250k.f5466q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.f55294j != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.f55285a;
        if (textInputLayout.f55236d == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.f55236d;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f55236d.getPaddingTop();
        int paddingBottom = textInputLayout.f55236d.getPaddingBottom();
        WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
        this.f55280Q.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        A a10 = this.f55280Q;
        int visibility = a10.getVisibility();
        int i10 = (this.f55279M == null || this.f55281T) ? 8 : 0;
        if (visibility != i10) {
            b().p(i10 == 0);
        }
        k();
        a10.setVisibility(i10);
        this.f55285a.q();
    }
}
