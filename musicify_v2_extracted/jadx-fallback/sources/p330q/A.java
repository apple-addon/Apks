package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class A extends android.widget.TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5725d f68651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.C5745y f68652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p330q.C5733l f68653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.A.c f68655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.concurrent.Future<p430v2.b> f68656f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(int r1);

        void b(int r1, float r2);

        void c(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements q.A.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.A f68657a;

        public b(p330q.A r1) {
                r0 = this;
                r0.<init>()
                r0.f68657a = r1
                return
        }

        @Override // q.A.a
        public void b(int r1, float r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends q.A.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p330q.A f68658b;

        public c(p330q.A r1) {
                r0 = this;
                r0.f68658b = r1
                r0.<init>(r1)
                return
        }

        @Override // q.A.a
        public final void a(int r1) {
                r0 = this;
                q.A r0 = r0.f68658b
                p330q.A.e(r0, r1)
                return
        }

        @Override // q.A.a
        public final void c(int r1) {
                r0 = this;
                q.A r0 = r0.f68658b
                p330q.A.d(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends q.A.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p330q.A f68659c;

        public d(p330q.A r1) {
                r0 = this;
                r0.f68659c = r1
                r0.<init>(r1)
                return
        }

        @Override // q.A.b, q.A.a
        public final void b(int r1, float r2) {
                r0 = this;
                q.A r0 = r0.f68659c
                p330q.A.f(r0, r1, r2)
                return
        }
    }

    public A(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public A(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 16842884(0x1010084, float:2.3693928E-38)
            r1.<init>(r2, r3, r0)
            return
    }

    public A(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            p330q.U.a(r1)
            r0.<init>(r1, r2, r3)
            r1 = 0
            r0.f68654d = r1
            r1 = 0
            r0.f68655e = r1
            android.content.Context r1 = r0.getContext()
            p330q.S.a(r0, r1)
            q.d r1 = new q.d
            r1.<init>(r0)
            r0.f68651a = r1
            r1.d(r2, r3)
            q.y r1 = new q.y
            r1.<init>(r0)
            r0.f68652b = r1
            r1.f(r2, r3)
            r1.b()
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.b(r2, r3)
            return
    }

    public static /* synthetic */ void d(p330q.A r0, int r1) {
            super.setFirstBaselineToTopHeight(r1)
            return
    }

    public static /* synthetic */ void e(p330q.A r0, int r1) {
            super.setLastBaselineToBottomHeight(r1)
            return
    }

    public static /* synthetic */ void f(p330q.A r0, int r1, float r2) {
            super.setLineHeight(r1, r2)
            return
    }

    private p330q.C5733l getEmojiTextViewHelper() {
            r1 = this;
            q.l r0 = r1.f68653c
            if (r0 != 0) goto Lb
            q.l r0 = new q.l
            r0.<init>(r1)
            r1.f68653c = r0
        Lb:
            q.l r1 = r1.f68653c
            return r1
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            q.d r0 = r1.f68651a
            if (r0 == 0) goto La
            r0.a()
        La:
            q.y r1 = r1.f68652b
            if (r1 == 0) goto L11
            r1.b()
        L11:
            return
    }

    public final void g() {
            r3 = this;
            java.util.concurrent.Future<v2.b> r0 = r3.f68656f
            if (r0 == 0) goto L19
            r1 = 0
            r3.f68656f = r1     // Catch: java.lang.Throwable -> L19
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L19
            v2.b r0 = (p430v2.b) r0     // Catch: java.lang.Throwable -> L19
            android.text.Spannable r0 = r0.f77197a     // Catch: java.lang.Throwable -> L19
            boolean r2 = r0 instanceof android.text.PrecomputedText     // Catch: java.lang.Throwable -> L19
            if (r2 == 0) goto L16
            r1 = r0
            android.text.PrecomputedText r1 = (android.text.PrecomputedText) r1     // Catch: java.lang.Throwable -> L19
        L16:
            r3.setText(r1)     // Catch: java.lang.Throwable -> L19
        L19:
            return
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            q.A$b r0 = (q.A.b) r0
            q.A r0 = r0.f68657a
            int r0 = super.getAutoSizeMaxTextSize()
            return r0
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            q.A$b r0 = (q.A.b) r0
            q.A r0 = r0.f68657a
            int r0 = super.getAutoSizeMinTextSize()
            return r0
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            q.A$b r0 = (q.A.b) r0
            q.A r0 = r0.f68657a
            int r0 = super.getAutoSizeStepGranularity()
            return r0
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            q.A$b r0 = (q.A.b) r0
            q.A r0 = r0.f68657a
            int[] r0 = super.getAutoSizeTextAvailableSizes()
            return r0
    }

    @Override // android.widget.TextView
    @android.annotation.SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
            r1 = this;
            q.A$a r1 = r1.getSuperCaller()
            q.A$b r1 = (q.A.b) r1
            q.A r1 = r1.f68657a
            int r1 = super.getAutoSizeTextType()
            r0 = 1
            if (r1 != r0) goto L10
            return r0
        L10:
            r1 = 0
            return r1
    }

    @Override // android.widget.TextView
    public android.view.ActionMode.Callback getCustomSelectionActionModeCallback() {
            r0 = this;
            android.view.ActionMode$Callback r0 = super.getCustomSelectionActionModeCallback()
            android.view.ActionMode$Callback r0 = B2.f.c(r0)
            return r0
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
            r1 = this;
            int r0 = r1.getPaddingTop()
            android.text.TextPaint r1 = r1.getPaint()
            android.graphics.Paint$FontMetricsInt r1 = r1.getFontMetricsInt()
            int r1 = r1.top
            int r0 = r0 - r1
            return r0
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
            r1 = this;
            int r0 = r1.getPaddingBottom()
            android.text.TextPaint r1 = r1.getPaint()
            android.graphics.Paint$FontMetricsInt r1 = r1.getFontMetricsInt()
            int r1 = r1.bottom
            int r0 = r0 + r1
            return r0
    }

    public q.A.a getSuperCaller() {
            r2 = this;
            q.A$c r0 = r2.f68655e
            if (r0 != 0) goto L19
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L12
            q.A$d r0 = new q.A$d
            r0.<init>(r2)
            r2.f68655e = r0
            goto L19
        L12:
            q.A$c r0 = new q.A$c
            r0.<init>(r2)
            r2.f68655e = r0
        L19:
            q.A$c r2 = r2.f68655e
            return r2
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
            r0 = this;
            q.d r0 = r0.f68651a
            if (r0 == 0) goto L9
            android.content.res.ColorStateList r0 = r0.b()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            q.d r0 = r0.f68651a
            if (r0 == 0) goto L9
            android.graphics.PorterDuff$Mode r0 = r0.c()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getSupportCompoundDrawablesTintList() {
            r0 = this;
            q.y r0 = r0.f68652b
            android.content.res.ColorStateList r0 = r0.d()
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
            r0 = this;
            q.y r0 = r0.f68652b
            android.graphics.PorterDuff$Mode r0 = r0.e()
            return r0
    }

    @Override // android.widget.TextView
    public java.lang.CharSequence getText() {
            r0 = this;
            r0.g()
            java.lang.CharSequence r0 = super.getText()
            return r0
    }

    @Override // android.widget.TextView
    public android.view.textclassifier.TextClassifier getTextClassifier() {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            q.A$b r0 = (q.A.b) r0
            q.A r0 = r0.f68657a
            android.view.textclassifier.TextClassifier r0 = super.getTextClassifier()
            return r0
    }

    public v2.b.a getTextMetricsParamsCompat() {
            r1 = this;
            v2.b$a r0 = new v2.b$a
            android.text.PrecomputedText$Params r1 = r1.getTextMetricsParams()
            r0.<init>(r1)
            return r0
    }

    @Override // android.widget.TextView, android.view.View
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r3) {
            r2 = this;
            android.view.inputmethod.InputConnection r0 = super.onCreateInputConnection(r3)
            q.y r1 = r2.f68652b
            r1.getClass()
            Jc.a.c(r0, r3, r2)
            return r0
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 >= r1) goto L1e
            boolean r0 = r2.onCheckIsTextEditor()
            if (r0 == 0) goto L1e
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            r0.isActive(r2)
        L1e:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            q.y r0 = r0.f68652b
            if (r0 == 0) goto La
            r0.getClass()
        La:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int r1, int r2) {
            r0 = this;
            r0.g()
            super.onMeasure(r1, r2)
            return
    }

    @Override // android.widget.TextView
    public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            r0 = this;
            super.onTextChanged(r1, r2, r3, r4)
            return
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r1) {
            r0 = this;
            super.setAllCaps(r1)
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.c(r1)
            return
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int r1, int r2, int r3, int r4) throws java.lang.IllegalArgumentException {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            q.A$b r0 = (q.A.b) r0
            q.A r0 = r0.f68657a
            super.setAutoSizeTextTypeUniformWithConfiguration(r1, r2, r3, r4)
            return
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] r1, int r2) throws java.lang.IllegalArgumentException {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            q.A$b r0 = (q.A.b) r0
            q.A r0 = r0.f68657a
            super.setAutoSizeTextTypeUniformWithPresetSizes(r1, r2)
            return
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int r1) {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            q.A$b r0 = (q.A.b) r0
            q.A r0 = r0.f68657a
            super.setAutoSizeTextTypeWithDefaults(r1)
            return
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            q.d r0 = r0.f68651a
            if (r0 == 0) goto La
            r0.e()
        La:
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            super.setBackgroundResource(r1)
            q.d r0 = r0.f68651a
            if (r0 == 0) goto La
            r0.f(r1)
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawables(r1, r2, r3, r4)
            q.y r0 = r0.f68652b
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawablesRelative(r1, r2, r3, r4)
            q.y r0 = r0.f68652b
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int r3, int r4, int r5, int r6) {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            r1 = 0
            if (r3 == 0) goto Lc
            android.graphics.drawable.Drawable r3 = Bj.a.f(r0, r3)
            goto Ld
        Lc:
            r3 = r1
        Ld:
            if (r4 == 0) goto L14
            android.graphics.drawable.Drawable r4 = Bj.a.f(r0, r4)
            goto L15
        L14:
            r4 = r1
        L15:
            if (r5 == 0) goto L1c
            android.graphics.drawable.Drawable r5 = Bj.a.f(r0, r5)
            goto L1d
        L1c:
            r5 = r1
        L1d:
            if (r6 == 0) goto L23
            android.graphics.drawable.Drawable r1 = Bj.a.f(r0, r6)
        L23:
            r2.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, r4, r5, r1)
            q.y r2 = r2.f68652b
            if (r2 == 0) goto L2d
            r2.b()
        L2d:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4)
            q.y r0 = r0.f68652b
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int r3, int r4, int r5, int r6) {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            r1 = 0
            if (r3 == 0) goto Lc
            android.graphics.drawable.Drawable r3 = Bj.a.f(r0, r3)
            goto Ld
        Lc:
            r3 = r1
        Ld:
            if (r4 == 0) goto L14
            android.graphics.drawable.Drawable r4 = Bj.a.f(r0, r4)
            goto L15
        L14:
            r4 = r1
        L15:
            if (r5 == 0) goto L1c
            android.graphics.drawable.Drawable r5 = Bj.a.f(r0, r5)
            goto L1d
        L1c:
            r5 = r1
        L1d:
            if (r6 == 0) goto L23
            android.graphics.drawable.Drawable r1 = Bj.a.f(r0, r6)
        L23:
            r2.setCompoundDrawablesWithIntrinsicBounds(r3, r4, r5, r1)
            q.y r2 = r2.f68652b
            if (r2 == 0) goto L2d
            r2.b()
        L2d:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawablesWithIntrinsicBounds(r1, r2, r3, r4)
            q.y r0 = r0.f68652b
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(android.view.ActionMode.Callback r1) {
            r0 = this;
            super.setCustomSelectionActionModeCallback(r1)
            return
    }

    public void setEmojiCompatEnabled(boolean r1) {
            r0 = this;
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.d(r1)
            return
    }

    @Override // android.widget.TextView
    public void setFilters(android.text.InputFilter[] r2) {
            r1 = this;
            q.l r0 = r1.getEmojiTextViewHelper()
            android.text.InputFilter[] r2 = r0.a(r2)
            super.setFilters(r2)
            return
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int r1) {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            r0.c(r1)
            return
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int r1) {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            r0.a(r1)
            return
    }

    @Override // android.widget.TextView
    public void setLineHeight(int r1) {
            r0 = this;
            B2.f.b(r0, r1)
            return
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int r3, float r4) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Le
            q.A$a r2 = r2.getSuperCaller()
            r2.b(r3, r4)
            return
        Le:
            if (r0 < r1) goto L14
            B2.f.a.a(r2, r3, r4)
            return
        L14:
            android.content.res.Resources r0 = r2.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r3 = android.util.TypedValue.applyDimension(r3, r4, r0)
            int r3 = java.lang.Math.round(r3)
            B2.f.b(r2, r3)
            return
    }

    public void setPrecomputedText(p430v2.b r2) {
            r1 = this;
            android.text.Spannable r2 = r2.f77197a
            boolean r0 = r2 instanceof android.text.PrecomputedText
            if (r0 == 0) goto L9
            android.text.PrecomputedText r2 = (android.text.PrecomputedText) r2
            goto La
        L9:
            r2 = 0
        La:
            r1.setText(r2)
            return
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.d r0 = r0.f68651a
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.d r0 = r0.f68651a
            if (r0 == 0) goto L7
            r0.i(r1)
        L7:
            return
    }

    public void setSupportCompoundDrawablesTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.y r0 = r0.f68652b
            r0.h(r1)
            r0.b()
            return
    }

    public void setSupportCompoundDrawablesTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.y r0 = r0.f68652b
            r0.i(r1)
            r0.b()
            return
    }

    @Override // android.widget.TextView
    public void setTextAppearance(android.content.Context r1, int r2) {
            r0 = this;
            super.setTextAppearance(r1, r2)
            q.y r0 = r0.f68652b
            if (r0 == 0) goto La
            r0.g(r1, r2)
        La:
            return
    }

    @Override // android.widget.TextView
    public void setTextClassifier(android.view.textclassifier.TextClassifier r1) {
            r0 = this;
            q.A$a r0 = r0.getSuperCaller()
            q.A$b r0 = (q.A.b) r0
            q.A r0 = r0.f68657a
            super.setTextClassifier(r1)
            return
    }

    public void setTextFuture(java.util.concurrent.Future<p430v2.b> r1) {
            r0 = this;
            r0.f68656f = r1
            if (r1 == 0) goto L7
            r0.requestLayout()
        L7:
            return
    }

    public void setTextMetricsParamsCompat(v2.b.a r6) {
            r5 = this;
            android.text.TextDirectionHeuristic r0 = r6.f77200b
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL
            r2 = 1
            if (r0 != r1) goto L8
            goto L2c
        L8:
            android.text.TextDirectionHeuristic r3 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            if (r0 != r3) goto Ld
            goto L2c
        Ld:
            android.text.TextDirectionHeuristic r4 = android.text.TextDirectionHeuristics.ANYRTL_LTR
            if (r0 != r4) goto L13
            r2 = 2
            goto L2c
        L13:
            android.text.TextDirectionHeuristic r4 = android.text.TextDirectionHeuristics.LTR
            if (r0 != r4) goto L19
            r2 = 3
            goto L2c
        L19:
            android.text.TextDirectionHeuristic r4 = android.text.TextDirectionHeuristics.RTL
            if (r0 != r4) goto L1f
            r2 = 4
            goto L2c
        L1f:
            android.text.TextDirectionHeuristic r4 = android.text.TextDirectionHeuristics.LOCALE
            if (r0 != r4) goto L25
            r2 = 5
            goto L2c
        L25:
            if (r0 != r3) goto L29
            r2 = 6
            goto L2c
        L29:
            if (r0 != r1) goto L2c
            r2 = 7
        L2c:
            r5.setTextDirection(r2)
            android.text.TextPaint r0 = r5.getPaint()
            android.text.TextPaint r1 = r6.f77199a
            r0.set(r1)
            int r0 = r6.f77201c
            r5.setBreakStrategy(r0)
            int r6 = r6.f77202d
            r5.setHyphenationFrequency(r6)
            return
    }

    @Override // android.widget.TextView
    public final void setTypeface(android.graphics.Typeface r3, int r4) {
            r2 = this;
            boolean r0 = r2.f68654d
            if (r0 == 0) goto L5
            return
        L5:
            if (r3 == 0) goto L1e
            if (r4 <= 0) goto L1e
            android.content.Context r0 = r2.getContext()
            n2.f r1 = p272n2.e.f65677a
            if (r0 == 0) goto L16
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r3, r4)
            goto L1f
        L16:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Context cannot be null"
            r2.<init>(r3)
            throw r2
        L1e:
            r0 = 0
        L1f:
            r1 = 1
            r2.f68654d = r1
            if (r0 == 0) goto L25
            r3 = r0
        L25:
            r0 = 0
            super.setTypeface(r3, r4)     // Catch: java.lang.Throwable -> L2c
            r2.f68654d = r0
            return
        L2c:
            r3 = move-exception
            r2.f68654d = r0
            throw r3
    }
}
