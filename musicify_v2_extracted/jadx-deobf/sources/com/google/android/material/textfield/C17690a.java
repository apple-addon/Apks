package com.google.android.material.textfield;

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
import p041Bj.C0433a;
import p118F9.C1357c;
import p145Gf.AbstractC1690r;
import p145Gf.C1679g;
import p145Gf.C1680h;
import p145Gf.C1689q;
import p145Gf.C1691s;
import p145Gf.C1695w;
import p145Gf.C1697y;
import p821q.C21673A;
import p821q.C21695X;
import p855rf.C22957A;
import p855rf.C22983w;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;
import p965y2.AccessibilityManagerTouchExplorationStateChangeListenerC25276e;
import p965y2.InterfaceC25275d;

/* JADX INFO: renamed from: com.google.android.material.textfield.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class C17690a extends LinearLayout {

    /* JADX INFO: renamed from: H */
    public ImageView.ScaleType f56748H;

    /* JADX INFO: renamed from: L */
    public View.OnLongClickListener f56749L;

    /* JADX INFO: renamed from: M */
    public CharSequence f56750M;

    /* JADX INFO: renamed from: Q */
    public final C21673A f56751Q;

    /* JADX INFO: renamed from: T */
    public boolean f56752T;

    /* JADX INFO: renamed from: U */
    public EditText f56753U;

    /* JADX INFO: renamed from: V */
    public final AccessibilityManager f56754V;

    /* JADX INFO: renamed from: W */
    public InterfaceC25275d f56755W;

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f56756a;

    /* JADX INFO: renamed from: a0 */
    public final a f56757a0;

    /* JADX INFO: renamed from: b */
    public final FrameLayout f56758b;

    /* JADX INFO: renamed from: c */
    public final CheckableImageButton f56759c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f56760d;

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode f56761e;

    /* JADX INFO: renamed from: f */
    public View.OnLongClickListener f56762f;

    /* JADX INFO: renamed from: g */
    public final CheckableImageButton f56763g;

    /* JADX INFO: renamed from: h */
    public final d f56764h;

    /* JADX INFO: renamed from: j */
    public int f56765j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashSet<TextInputLayout.InterfaceC17688g> f56766k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f56767l;

    /* JADX INFO: renamed from: x */
    public PorterDuff.Mode f56768x;

    /* JADX INFO: renamed from: y */
    public int f56769y;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C22983w {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            C17690a.this.m22564b().mo2800a();
        }

        @Override // p855rf.C22983w, android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            C17690a.this.m22564b().mo2821b();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements TextInputLayout.InterfaceC17687f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC17687f
        /* JADX INFO: renamed from: a */
        public final void mo22561a(TextInputLayout textInputLayout) {
            C17690a c17690a = C17690a.this;
            if (c17690a.f56753U == textInputLayout.getEditText()) {
                return;
            }
            EditText editText = c17690a.f56753U;
            a aVar = c17690a.f56757a0;
            if (editText != null) {
                editText.removeTextChangedListener(aVar);
                if (c17690a.f56753U.getOnFocusChangeListener() == c17690a.m22564b().mo2803e()) {
                    c17690a.f56753U.setOnFocusChangeListener(null);
                }
            }
            EditText editText2 = textInputLayout.getEditText();
            c17690a.f56753U = editText2;
            if (editText2 != null) {
                editText2.addTextChangedListener(aVar);
            }
            c17690a.m22564b().mo2806m(c17690a.f56753U);
            c17690a.m22572j(c17690a.m22564b());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager;
            C17690a c17690a = C17690a.this;
            if (c17690a.f56755W == null || (accessibilityManager = c17690a.f56754V) == null) {
                return;
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (c17690a.isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC25276e(c17690a.f56755W));
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            AccessibilityManager accessibilityManager;
            C17690a c17690a = C17690a.this;
            InterfaceC25275d interfaceC25275d = c17690a.f56755W;
            if (interfaceC25275d == null || (accessibilityManager = c17690a.f56754V) == null) {
                return;
            }
            accessibilityManager.removeTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC25276e(interfaceC25275d));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final SparseArray<AbstractC1690r> f56773a = new SparseArray<>();

        /* JADX INFO: renamed from: b */
        public final C17690a f56774b;

        /* JADX INFO: renamed from: c */
        public final int f56775c;

        /* JADX INFO: renamed from: d */
        public final int f56776d;

        public d(C17690a c17690a, C21695X c21695x) {
            this.f56774b = c17690a;
            TypedArray typedArray = c21695x.f70481b;
            this.f56775c = typedArray.getResourceId(28, 0);
            this.f56776d = typedArray.getResourceId(52, 0);
        }
    }

    public C17690a(TextInputLayout textInputLayout, C21695X c21695x) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f56765j = 0;
        this.f56766k = new LinkedHashSet<>();
        this.f56757a0 = new a();
        b bVar = new b();
        this.f56754V = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f56756a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f56758b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM22563a = m22563a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f56759c = checkableImageButtonM22563a;
        CheckableImageButton checkableImageButtonM22563a2 = m22563a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f56763g = checkableImageButtonM22563a2;
        this.f56764h = new d(this, c21695x);
        C21673A c21673a = new C21673A(getContext());
        this.f56751Q = c21673a;
        TypedArray typedArray = c21695x.f70481b;
        if (typedArray.hasValue(38)) {
            this.f56760d = C25116c.m31233b(getContext(), c21695x, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f56761e = C22957A.m29279e(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            m22571i(c21695x.m28382b(37));
        }
        checkableImageButtonM22563a.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        checkableImageButtonM22563a.setImportantForAccessibility(2);
        checkableImageButtonM22563a.setClickable(false);
        checkableImageButtonM22563a.setPressable(false);
        checkableImageButtonM22563a.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.f56767l = C25116c.m31233b(getContext(), c21695x, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f56768x = C22957A.m29279e(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            m22569g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButtonM22563a2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButtonM22563a2.setContentDescription(text);
            }
            checkableImageButtonM22563a2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.f56767l = C25116c.m31233b(getContext(), c21695x, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f56768x = C22957A.m29279e(typedArray.getInt(55, -1), null);
            }
            m22569g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (checkableImageButtonM22563a2.getContentDescription() != text2) {
                checkableImageButtonM22563a2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f56769y) {
            this.f56769y = dimensionPixelSize;
            checkableImageButtonM22563a2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonM22563a2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonM22563a.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonM22563a.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeM2825b = C1691s.m2825b(typedArray.getInt(31, -1));
            this.f56748H = scaleTypeM2825b;
            checkableImageButtonM22563a2.setScaleType(scaleTypeM2825b);
            checkableImageButtonM22563a.setScaleType(scaleTypeM2825b);
        }
        c21673a.setVisibility(8);
        c21673a.setId(R.id.textinput_suffix_text);
        c21673a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        c21673a.setAccessibilityLiveRegion(1);
        c21673a.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            c21673a.setTextColor(c21695x.m28381a(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.f56750M = TextUtils.isEmpty(text3) ? null : text3;
        c21673a.setText(text3);
        m22576n();
        frameLayout.addView(checkableImageButtonM22563a2);
        addView(c21673a);
        addView(frameLayout);
        addView(checkableImageButtonM22563a);
        textInputLayout.f56669G0.add(bVar);
        if (textInputLayout.f56706d != null) {
            bVar.mo22561a(textInputLayout);
        }
        addOnAttachStateChangeListener(new c());
    }

    /* JADX INFO: renamed from: a */
    public final CheckableImageButton m22563a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        if (C25116c.m31236e(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1690r m22564b() {
        AbstractC1690r c1680h;
        int i10 = this.f56765j;
        d dVar = this.f56764h;
        SparseArray<AbstractC1690r> sparseArray = dVar.f56773a;
        AbstractC1690r abstractC1690r = sparseArray.get(i10);
        if (abstractC1690r != null) {
            return abstractC1690r;
        }
        C17690a c17690a = dVar.f56774b;
        if (i10 == -1) {
            c1680h = new C1680h(c17690a);
        } else if (i10 == 0) {
            c1680h = new C1695w(c17690a);
        } else if (i10 == 1) {
            c1680h = new C1697y(c17690a, dVar.f56776d);
        } else if (i10 == 2) {
            c1680h = new C1679g(c17690a);
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException(C1357c.m2282a(i10, "Invalid end icon mode: "));
            }
            c1680h = new C1689q(c17690a);
        }
        sparseArray.append(i10, c1680h);
        return c1680h;
    }

    /* JADX INFO: renamed from: c */
    public final int m22565c() {
        int marginStart;
        if (m22566d() || m22567e()) {
            CheckableImageButton checkableImageButton = this.f56763g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return this.f56751Q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m22566d() {
        return this.f56758b.getVisibility() == 0 && this.f56763g.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m22567e() {
        return this.f56759c.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m22568f(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean z12;
        AbstractC1690r abstractC1690rM22564b = m22564b();
        boolean zMo2822k = abstractC1690rM22564b.mo2822k();
        CheckableImageButton checkableImageButton = this.f56763g;
        boolean z13 = true;
        if (!zMo2822k || (z12 = checkableImageButton.f56348d) == abstractC1690rM22564b.mo2816l()) {
            z11 = false;
        } else {
            checkableImageButton.setChecked(!z12);
            z11 = true;
        }
        if (!(abstractC1690rM22564b instanceof C1689q) || (zIsActivated = checkableImageButton.isActivated()) == abstractC1690rM22564b.mo2815j()) {
            z13 = z11;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z10 || z13) {
            C1691s.m2826c(this.f56756a, checkableImageButton, this.f56767l);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m22569g(int i10) {
        if (this.f56765j == i10) {
            return;
        }
        AbstractC1690r abstractC1690rM22564b = m22564b();
        InterfaceC25275d interfaceC25275d = this.f56755W;
        AccessibilityManager accessibilityManager = this.f56754V;
        if (interfaceC25275d != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC25276e(interfaceC25275d));
        }
        this.f56755W = null;
        abstractC1690rM22564b.mo2809s();
        this.f56765j = i10;
        Iterator<TextInputLayout.InterfaceC17688g> it = this.f56766k.iterator();
        while (it.hasNext()) {
            it.next().m22562a();
        }
        m22570h(i10 != 0);
        AbstractC1690r abstractC1690rM22564b2 = m22564b();
        int iMo2802d = this.f56764h.f56775c;
        if (iMo2802d == 0) {
            iMo2802d = abstractC1690rM22564b2.mo2802d();
        }
        Drawable drawableM810f = iMo2802d != 0 ? C0433a.m810f(getContext(), iMo2802d) : null;
        CheckableImageButton checkableImageButton = this.f56763g;
        checkableImageButton.setImageDrawable(drawableM810f);
        TextInputLayout textInputLayout = this.f56756a;
        if (drawableM810f != null) {
            C1691s.m2824a(textInputLayout, checkableImageButton, this.f56767l, this.f56768x);
            C1691s.m2826c(textInputLayout, checkableImageButton, this.f56767l);
        }
        int iMo2801c = abstractC1690rM22564b2.mo2801c();
        CharSequence text = iMo2801c != 0 ? getResources().getText(iMo2801c) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(abstractC1690rM22564b2.mo2822k());
        if (!abstractC1690rM22564b2.mo2814i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        abstractC1690rM22564b2.mo2808r();
        InterfaceC25275d interfaceC25275dMo2813h = abstractC1690rM22564b2.mo2813h();
        this.f56755W = interfaceC25275dMo2813h;
        if (interfaceC25275dMo2813h != null && accessibilityManager != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC25276e(this.f56755W));
            }
        }
        View.OnClickListener onClickListenerMo2804f = abstractC1690rM22564b2.mo2804f();
        View.OnLongClickListener onLongClickListener = this.f56749L;
        checkableImageButton.setOnClickListener(onClickListenerMo2804f);
        C1691s.m2827d(checkableImageButton, onLongClickListener);
        EditText editText = this.f56753U;
        if (editText != null) {
            abstractC1690rM22564b2.mo2806m(editText);
            m22572j(abstractC1690rM22564b2);
        }
        C1691s.m2824a(textInputLayout, checkableImageButton, this.f56767l, this.f56768x);
        m22568f(true);
    }

    /* JADX INFO: renamed from: h */
    public final void m22570h(boolean z10) {
        if (m22566d() != z10) {
            this.f56763g.setVisibility(z10 ? 0 : 8);
            m22573k();
            m22575m();
            this.f56756a.m22553q();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m22571i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f56759c;
        checkableImageButton.setImageDrawable(drawable);
        m22574l();
        C1691s.m2824a(this.f56756a, checkableImageButton, this.f56760d, this.f56761e);
    }

    /* JADX INFO: renamed from: j */
    public final void m22572j(AbstractC1690r abstractC1690r) {
        if (this.f56753U == null) {
            return;
        }
        if (abstractC1690r.mo2803e() != null) {
            this.f56753U.setOnFocusChangeListener(abstractC1690r.mo2803e());
        }
        if (abstractC1690r.mo2805g() != null) {
            this.f56763g.setOnFocusChangeListener(abstractC1690r.mo2805g());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m22573k() {
        this.f56758b.setVisibility((this.f56763g.getVisibility() != 0 || m22567e()) ? 8 : 0);
        setVisibility((m22566d() || m22567e() || ((this.f56750M == null || this.f56752T) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX INFO: renamed from: l */
    public final void m22574l() {
        CheckableImageButton checkableImageButton = this.f56759c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f56756a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f56720k.f5510q && textInputLayout.m22549m()) ? 0 : 8);
        m22573k();
        m22575m();
        if (this.f56765j != 0) {
            return;
        }
        textInputLayout.m22553q();
    }

    /* JADX INFO: renamed from: m */
    public final void m22575m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.f56756a;
        if (textInputLayout.f56706d == null) {
            return;
        }
        if (m22566d() || m22567e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.f56706d;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f56706d.getPaddingTop();
        int paddingBottom = textInputLayout.f56706d.getPaddingBottom();
        WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
        this.f56751Q.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    /* JADX INFO: renamed from: n */
    public final void m22576n() {
        C21673A c21673a = this.f56751Q;
        int visibility = c21673a.getVisibility();
        int i10 = (this.f56750M == null || this.f56752T) ? 8 : 0;
        if (visibility != i10) {
            m22564b().mo2807p(i10 == 0);
        }
        m22573k();
        c21673a.setVisibility(i10);
        this.f56756a.m22553q();
    }
}
