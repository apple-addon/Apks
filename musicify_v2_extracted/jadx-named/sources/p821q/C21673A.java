package p821q;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p024B2.C0226f;
import p041Bj.C0433a;
import p204Jc.C2859a;
import p771n2.C20731e;
import p771n2.C20732f;
import p907v2.C23636b;

/* JADX INFO: renamed from: q.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21673A extends TextView {

    /* JADX INFO: renamed from: a */
    public final C21704d f70343a;

    /* JADX INFO: renamed from: b */
    public final C21727y f70344b;

    /* JADX INFO: renamed from: c */
    public C21714l f70345c;

    /* JADX INFO: renamed from: d */
    public boolean f70346d;

    /* JADX INFO: renamed from: e */
    public c f70347e;

    /* JADX INFO: renamed from: f */
    public Future<C23636b> f70348f;

    /* JADX INFO: renamed from: q.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo28331a(int i10);

        /* JADX INFO: renamed from: b */
        void mo28332b(int i10, float f10);

        /* JADX INFO: renamed from: c */
        void mo28333c(int i10);
    }

    /* JADX INFO: renamed from: q.A$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends b {
        public c() {
            super();
        }

        @Override // p821q.C21673A.a
        /* JADX INFO: renamed from: a */
        public final void mo28331a(int i10) {
            C21673A.super.setLastBaselineToBottomHeight(i10);
        }

        @Override // p821q.C21673A.a
        /* JADX INFO: renamed from: c */
        public final void mo28333c(int i10) {
            C21673A.super.setFirstBaselineToTopHeight(i10);
        }
    }

    /* JADX INFO: renamed from: q.A$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends c {
        public d() {
            super();
        }

        @Override // p821q.C21673A.b, p821q.C21673A.a
        /* JADX INFO: renamed from: b */
        public final void mo28332b(int i10, float f10) {
            C21673A.super.setLineHeight(i10, f10);
        }
    }

    public C21673A(Context context) {
        this(context, null);
    }

    private C21714l getEmojiTextViewHelper() {
        if (this.f70345c == null) {
            this.f70345c = new C21714l(this);
        }
        return this.f70345c;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C21704d c21704d = this.f70343a;
        if (c21704d != null) {
            c21704d.m28392a();
        }
        C21727y c21727y = this.f70344b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m28330g() {
        Future<C23636b> future = this.f70348f;
        if (future != null) {
            try {
                this.f70348f = null;
                Spannable spannable = future.get().f78953a;
                setText(spannable instanceof PrecomputedText ? (PrecomputedText) spannable : null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        return super.getAutoSizeMaxTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        return super.getAutoSizeMinTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        return super.getAutoSizeStepGranularity();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        return super.getAutoSizeTextAvailableSizes();
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        return super.getAutoSizeTextType() == 1 ? 1 : 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0226f.m471c(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public a getSuperCaller() {
        if (this.f70347e == null) {
            if (Build.VERSION.SDK_INT >= 34) {
                this.f70347e = new d();
            } else {
                this.f70347e = new c();
            }
        }
        return this.f70347e;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C21704d c21704d = this.f70343a;
        if (c21704d != null) {
            return c21704d.m28393b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C21704d c21704d = this.f70343a;
        if (c21704d != null) {
            return c21704d.m28394c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f70344b.m28447d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f70344b.m28448e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m28330g();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    public C23636b.a getTextMetricsParamsCompat() {
        return new C23636b.a(getTextMetricsParams());
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f70344b.getClass();
        C2859a.m4705c(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C21727y c21727y = this.f70344b;
        if (c21727y != null) {
            c21727y.getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        m28330g();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m28419c(z10);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) throws IllegalArgumentException {
        super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        super.setAutoSizeTextTypeWithDefaults(i10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C21704d c21704d = this.f70343a;
        if (c21704d != null) {
            c21704d.m28396e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C21704d c21704d = this.f70343a;
        if (c21704d != null) {
            c21704d.m28397f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70344b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70344b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70344b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70344b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m28420d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m28417a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        getSuperCaller().mo28333c(i10);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        getSuperCaller().mo28331a(i10);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        C0226f.m470b(this, i10);
    }

    public void setPrecomputedText(C23636b c23636b) {
        Spannable spannable = c23636b.f78953a;
        setText(spannable instanceof PrecomputedText ? (PrecomputedText) spannable : null);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C21704d c21704d = this.f70343a;
        if (c21704d != null) {
            c21704d.m28399h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C21704d c21704d = this.f70343a;
        if (c21704d != null) {
            c21704d.m28400i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C21727y c21727y = this.f70344b;
        c21727y.m28451h(colorStateList);
        c21727y.m28446b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C21727y c21727y = this.f70344b;
        c21727y.m28452i(mode);
        c21727y.m28446b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C21727y c21727y = this.f70344b;
        if (c21727y != null) {
            c21727y.m28450g(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    public void setTextFuture(Future<C23636b> future) {
        this.f70348f = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C23636b.a aVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = aVar.f78956b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i10 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i10 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i10 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i10 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i10 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i10 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i10 = 7;
            }
        }
        setTextDirection(i10);
        getPaint().set(aVar.f78955a);
        setBreakStrategy(aVar.f78957c);
        setHyphenationFrequency(aVar.f78958d);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i10) {
        Typeface typefaceCreate;
        if (this.f70346d) {
            return;
        }
        if (typeface == null || i10 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            C20732f c20732f = C20731e.f67333a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i10);
        }
        this.f70346d = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.f70346d = false;
        }
    }

    public C21673A(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i10, float f10) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            getSuperCaller().mo28332b(i10, f10);
        } else if (i11 >= 34) {
            C0226f.a.m472a(this, i10, f10);
        } else {
            C0226f.m470b(this, Math.round(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21673A(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C21692U.m28378a(context);
        this.f70346d = false;
        this.f70347e = null;
        C21690S.m28373a(this, getContext());
        C21704d c21704d = new C21704d(this);
        this.f70343a = c21704d;
        c21704d.m28395d(attributeSet, i10);
        C21727y c21727y = new C21727y(this);
        this.f70344b = c21727y;
        c21727y.m28449f(attributeSet, i10);
        c21727y.m28446b();
        getEmojiTextViewHelper().m28418b(attributeSet, i10);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? C0433a.m810f(context, i10) : null, i11 != 0 ? C0433a.m810f(context, i11) : null, i12 != 0 ? C0433a.m810f(context, i12) : null, i13 != 0 ? C0433a.m810f(context, i13) : null);
        C21727y c21727y = this.f70344b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? C0433a.m810f(context, i10) : null, i11 != 0 ? C0433a.m810f(context, i11) : null, i12 != 0 ? C0433a.m810f(context, i12) : null, i13 != 0 ? C0433a.m810f(context, i13) : null);
        C21727y c21727y = this.f70344b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    /* JADX INFO: renamed from: q.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements a {
        public b() {
        }

        @Override // p821q.C21673A.a
        /* JADX INFO: renamed from: b */
        public void mo28332b(int i10, float f10) {
        }
    }
}
