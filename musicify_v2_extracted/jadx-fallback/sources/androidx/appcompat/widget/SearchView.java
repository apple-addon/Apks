package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SearchView extends androidx.appcompat.widget.LinearLayoutCompat implements p289o.c {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final /* synthetic */ int f29620L0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f29621A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f29622B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public java.lang.String f29623C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public java.lang.CharSequence f29624D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f29625E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f29626F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public android.app.SearchableInfo f29627G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public android.os.Bundle f29628H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final androidx.appcompat.widget.SearchView.b f29629I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final androidx.appcompat.widget.SearchView.c f29630J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final java.util.WeakHashMap<java.lang.String, android.graphics.drawable.Drawable.ConstantState> f29631K0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final androidx.appcompat.widget.SearchView.SearchAutoComplete f29632M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final android.view.View f29633Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final android.view.View f29634T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final android.view.View f29635U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final android.widget.ImageView f29636V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final android.widget.ImageView f29637W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.ImageView f29638a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.widget.ImageView f29639b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.view.View f29640c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public androidx.appcompat.widget.SearchView.p f29641d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.graphics.Rect f29642e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.graphics.Rect f29643f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int[] f29644g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int[] f29645h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final android.widget.ImageView f29646i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f29647j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f29648k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f29649l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final android.content.Intent f29650m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final android.content.Intent f29651n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final java.lang.CharSequence f29652o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public androidx.appcompat.widget.SearchView.m f29653p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public androidx.appcompat.widget.SearchView.l f29654q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public android.view.View.OnFocusChangeListener f29655r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public android.view.View.OnClickListener f29656s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f29657t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f29658u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public E2.a f29659v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f29660w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public java.lang.CharSequence f29661x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f29662y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f29663z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class SearchAutoComplete extends p330q.C5724c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f29664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.appcompat.widget.SearchView f29665f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f29666g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final androidx.appcompat.widget.SearchView.SearchAutoComplete.a f29667h;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.appcompat.widget.SearchView.SearchAutoComplete f29668a;

            public a(androidx.appcompat.widget.SearchView.SearchAutoComplete r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f29668a = r1
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r2 = this;
                    androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r2.f29668a
                    boolean r0 = r2.f29666g
                    if (r0 == 0) goto L18
                    android.content.Context r0 = r2.getContext()
                    java.lang.String r1 = "input_method"
                    java.lang.Object r0 = r0.getSystemService(r1)
                    android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
                    r1 = 0
                    r0.showSoftInput(r2, r1)
                    r2.f29666g = r1
                L18:
                    return
            }
        }

        public SearchAutoComplete(android.content.Context r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0)
                return
        }

        public SearchAutoComplete(android.content.Context r2, android.util.AttributeSet r3) {
                r1 = this;
                r0 = 2130968662(0x7f040056, float:1.7545984E38)
                r1.<init>(r2, r3, r0)
                return
        }

        public SearchAutoComplete(android.content.Context r1, android.util.AttributeSet r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2, r3)
                androidx.appcompat.widget.SearchView$SearchAutoComplete$a r1 = new androidx.appcompat.widget.SearchView$SearchAutoComplete$a
                r1.<init>(r0)
                r0.f29667h = r1
                int r1 = r0.getThreshold()
                r0.f29664e = r1
                return
        }

        private int getSearchViewTextMinWidthDp() {
                r3 = this;
                android.content.res.Resources r3 = r3.getResources()
                android.content.res.Configuration r3 = r3.getConfiguration()
                int r0 = r3.screenWidthDp
                int r1 = r3.screenHeightDp
                r2 = 960(0x3c0, float:1.345E-42)
                if (r0 < r2) goto L1c
                r2 = 720(0x2d0, float:1.009E-42)
                if (r1 < r2) goto L1c
                int r3 = r3.orientation
                r2 = 2
                if (r3 != r2) goto L1c
                r3 = 256(0x100, float:3.59E-43)
                return r3
            L1c:
                r3 = 600(0x258, float:8.41E-43)
                if (r0 >= r3) goto L2c
                r3 = 640(0x280, float:8.97E-43)
                if (r0 < r3) goto L29
                r3 = 480(0x1e0, float:6.73E-43)
                if (r1 < r3) goto L29
                goto L2c
            L29:
                r3 = 160(0xa0, float:2.24E-43)
                return r3
            L2c:
                r3 = 192(0xc0, float:2.69E-43)
                return r3
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
                r1 = this;
                int r0 = r1.f29664e
                if (r0 <= 0) goto Ld
                boolean r1 = super.enoughToFilter()
                if (r1 == 0) goto Lb
                goto Ld
            Lb:
                r1 = 0
                return r1
            Ld:
                r1 = 1
                return r1
        }

        @Override // p330q.C5724c, android.widget.TextView, android.view.View
        public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r2) {
                r1 = this;
                android.view.inputmethod.InputConnection r2 = super.onCreateInputConnection(r2)
                boolean r0 = r1.f29666g
                if (r0 == 0) goto L10
                androidx.appcompat.widget.SearchView$SearchAutoComplete$a r0 = r1.f29667h
                r1.removeCallbacks(r0)
                r1.post(r0)
            L10:
                return r2
        }

        @Override // android.view.View
        public final void onFinishInflate() {
                r3 = this;
                super.onFinishInflate()
                android.content.res.Resources r0 = r3.getResources()
                android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
                int r1 = r3.getSearchViewTextMinWidthDp()
                float r1 = (float) r1
                r2 = 1
                float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
                int r0 = (int) r0
                r3.setMinWidth(r0)
                return
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean r1, int r2, android.graphics.Rect r3) {
                r0 = this;
                super.onFocusChanged(r1, r2, r3)
                androidx.appcompat.widget.SearchView r0 = r0.f29665f
                boolean r1 = r0.f29658u0
                r0.y(r1)
                androidx.appcompat.widget.SearchView$b r1 = r0.f29629I0
                r0.post(r1)
                androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r0.f29632M
                boolean r1 = r0.hasFocus()
                if (r1 == 0) goto L1a
                androidx.appcompat.widget.SearchView.k.a(r0)
            L1a:
                return
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int r3, android.view.KeyEvent r4) {
                r2 = this;
                r0 = 4
                if (r3 != r0) goto L3f
                int r0 = r4.getAction()
                r1 = 1
                if (r0 != 0) goto L1a
                int r0 = r4.getRepeatCount()
                if (r0 != 0) goto L1a
                android.view.KeyEvent$DispatcherState r3 = r2.getKeyDispatcherState()
                if (r3 == 0) goto L19
                r3.startTracking(r4, r2)
            L19:
                return r1
            L1a:
                int r0 = r4.getAction()
                if (r0 != r1) goto L3f
                android.view.KeyEvent$DispatcherState r0 = r2.getKeyDispatcherState()
                if (r0 == 0) goto L29
                r0.handleUpEvent(r4)
            L29:
                boolean r0 = r4.isTracking()
                if (r0 == 0) goto L3f
                boolean r0 = r4.isCanceled()
                if (r0 != 0) goto L3f
                androidx.appcompat.widget.SearchView r3 = r2.f29665f
                r3.clearFocus()
                r3 = 0
                r2.setImeVisibility(r3)
                return r1
            L3f:
                boolean r2 = super.onKeyPreIme(r3, r4)
                return r2
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean r3) {
                r2 = this;
                super.onWindowFocusChanged(r3)
                if (r3 == 0) goto L35
                androidx.appcompat.widget.SearchView r3 = r2.f29665f
                boolean r3 = r3.hasFocus()
                if (r3 == 0) goto L35
                int r3 = r2.getVisibility()
                if (r3 != 0) goto L35
                r3 = 1
                r2.f29666g = r3
                android.content.Context r0 = r2.getContext()
                int r1 = androidx.appcompat.widget.SearchView.f29620L0
                android.content.res.Resources r0 = r0.getResources()
                android.content.res.Configuration r0 = r0.getConfiguration()
                int r0 = r0.orientation
                r1 = 2
                if (r0 != r1) goto L35
                androidx.appcompat.widget.SearchView.k.b(r2, r3)
                boolean r3 = r2.enoughToFilter()
                if (r3 == 0) goto L35
                r2.showDropDown()
            L35:
                return
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
                r0 = this;
                return
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(java.lang.CharSequence r1) {
                r0 = this;
                return
        }

        public void setImeVisibility(boolean r4) {
                r3 = this;
                android.content.Context r0 = r3.getContext()
                java.lang.String r1 = "input_method"
                java.lang.Object r0 = r0.getSystemService(r1)
                android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
                androidx.appcompat.widget.SearchView$SearchAutoComplete$a r1 = r3.f29667h
                r2 = 0
                if (r4 != 0) goto L1e
                r3.f29666g = r2
                r3.removeCallbacks(r1)
                android.os.IBinder r3 = r3.getWindowToken()
                r0.hideSoftInputFromWindow(r3, r2)
                return
            L1e:
                boolean r4 = r0.isActive(r3)
                if (r4 == 0) goto L2d
                r3.f29666g = r2
                r3.removeCallbacks(r1)
                r0.showSoftInput(r3, r2)
                return
            L2d:
                r4 = 1
                r3.f29666g = r4
                return
        }

        public void setSearchView(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.f29665f = r1
                return
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int r1) {
                r0 = this;
                super.setThreshold(r1)
                r0.f29664e = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.text.TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29669a;

        public a(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29669a = r1
                return
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(android.text.Editable r1) {
                r0 = this;
                return
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                return
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                androidx.appcompat.widget.SearchView r0 = r0.f29669a
                androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r0.f29632M
                android.text.Editable r2 = r2.getText()
                r0.f29624D0 = r2
                boolean r2 = android.text.TextUtils.isEmpty(r2)
                r3 = r2 ^ 1
                r0.x(r3)
                boolean r3 = r0.f29622B0
                r4 = 8
                if (r3 == 0) goto L25
                boolean r3 = r0.f29658u0
                if (r3 != 0) goto L25
                if (r2 == 0) goto L25
                android.widget.ImageView r2 = r0.f29637W
                r2.setVisibility(r4)
                r4 = 0
            L25:
                android.widget.ImageView r2 = r0.f29639b0
                r2.setVisibility(r4)
                r0.t()
                r0.w()
                androidx.appcompat.widget.SearchView$m r2 = r0.f29653p0
                if (r2 == 0) goto L45
                java.lang.String r2 = r0.f29623C0
                boolean r2 = android.text.TextUtils.equals(r1, r2)
                if (r2 != 0) goto L45
                androidx.appcompat.widget.SearchView$m r2 = r0.f29653p0
                java.lang.String r3 = r1.toString()
                r2.onQueryTextChange(r3)
            L45:
                java.lang.String r1 = r1.toString()
                r0.f29623C0 = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29670a;

        public b(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29670a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                androidx.appcompat.widget.SearchView r0 = r0.f29670a
                r0.u()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29671a;

        public c(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29671a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                androidx.appcompat.widget.SearchView r1 = r1.f29671a
                E2.a r1 = r1.f29659v0
                boolean r0 = r1 instanceof p330q.Q
                if (r0 == 0) goto Lc
                r0 = 0
                r1.c(r0)
            Lc:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements android.view.View.OnFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29672a;

        public d(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29672a = r1
                return
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(android.view.View r1, boolean r2) {
                r0 = this;
                androidx.appcompat.widget.SearchView r0 = r0.f29672a
                android.view.View$OnFocusChangeListener r1 = r0.f29655r0
                if (r1 == 0) goto L9
                r1.onFocusChange(r0, r2)
            L9:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29673a;

        public e(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29673a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                androidx.appcompat.widget.SearchView r0 = r0.f29673a
                android.view.View r1 = r0.f29640c0
                int r2 = r1.getWidth()
                r3 = 1
                if (r2 <= r3) goto L61
                android.content.Context r2 = r0.getContext()
                android.content.res.Resources r2 = r2.getResources()
                android.view.View r4 = r0.f29634T
                int r4 = r4.getPaddingLeft()
                android.graphics.Rect r5 = new android.graphics.Rect
                r5.<init>()
                int r6 = r0.getLayoutDirection()
                r7 = 0
                if (r6 != r3) goto L26
                goto L27
            L26:
                r3 = r7
            L27:
                boolean r6 = r0.f29657t0
                if (r6 == 0) goto L3b
                r6 = 2131165225(0x7f070029, float:1.7944661E38)
                int r6 = r2.getDimensionPixelSize(r6)
                r7 = 2131165226(0x7f07002a, float:1.7944663E38)
                int r2 = r2.getDimensionPixelSize(r7)
                int r7 = r2 + r6
            L3b:
                androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r0.f29632M
                android.graphics.drawable.Drawable r2 = r0.getDropDownBackground()
                r2.getPadding(r5)
                if (r3 == 0) goto L4a
                int r2 = r5.left
                int r2 = -r2
                goto L4f
            L4a:
                int r2 = r5.left
                int r2 = r2 + r7
                int r2 = r4 - r2
            L4f:
                r0.setDropDownHorizontalOffset(r2)
                int r1 = r1.getWidth()
                int r2 = r5.left
                int r1 = r1 + r2
                int r2 = r5.right
                int r1 = r1 + r2
                int r1 = r1 + r7
                int r1 = r1 - r4
                r0.setDropDownWidth(r1)
            L61:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29674a;

        public f(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29674a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r3) {
                r2 = this;
                androidx.appcompat.widget.SearchView r2 = r2.f29674a
                android.widget.ImageView r0 = r2.f29636V
                androidx.appcompat.widget.SearchView$SearchAutoComplete r1 = r2.f29632M
                if (r3 != r0) goto L1b
                r3 = 0
                r2.y(r3)
                r1.requestFocus()
                r3 = 1
                r1.setImeVisibility(r3)
                android.view.View$OnClickListener r3 = r2.f29656s0
                if (r3 == 0) goto L73
                r3.onClick(r2)
                return
            L1b:
                android.widget.ImageView r0 = r2.f29638a0
                if (r3 != r0) goto L23
                r2.n()
                return
            L23:
                android.widget.ImageView r0 = r2.f29637W
                if (r3 != r0) goto L2b
                r2.r()
                return
            L2b:
                android.widget.ImageView r0 = r2.f29639b0
                if (r3 != r0) goto L6e
                android.app.SearchableInfo r3 = r2.f29627G0
                if (r3 != 0) goto L34
                goto L73
            L34:
                boolean r0 = r3.getVoiceSearchLaunchWebSearch()     // Catch: android.content.ActivityNotFoundException -> L73
                if (r0 == 0) goto L5a
                android.content.Intent r0 = r2.f29650m0     // Catch: android.content.ActivityNotFoundException -> L73
                android.content.Intent r1 = new android.content.Intent     // Catch: android.content.ActivityNotFoundException -> L73
                r1.<init>(r0)     // Catch: android.content.ActivityNotFoundException -> L73
                android.content.ComponentName r3 = r3.getSearchActivity()     // Catch: android.content.ActivityNotFoundException -> L73
                if (r3 != 0) goto L49
                r3 = 0
                goto L4d
            L49:
                java.lang.String r3 = r3.flattenToShortString()     // Catch: android.content.ActivityNotFoundException -> L73
            L4d:
                java.lang.String r0 = "calling_package"
                r1.putExtra(r0, r3)     // Catch: android.content.ActivityNotFoundException -> L73
                android.content.Context r2 = r2.getContext()     // Catch: android.content.ActivityNotFoundException -> L73
                r2.startActivity(r1)     // Catch: android.content.ActivityNotFoundException -> L73
                return
            L5a:
                boolean r0 = r3.getVoiceSearchLaunchRecognizer()     // Catch: android.content.ActivityNotFoundException -> L73
                if (r0 == 0) goto L73
                android.content.Intent r0 = r2.f29651n0     // Catch: android.content.ActivityNotFoundException -> L73
                android.content.Intent r3 = r2.m(r0, r3)     // Catch: android.content.ActivityNotFoundException -> L73
                android.content.Context r2 = r2.getContext()     // Catch: android.content.ActivityNotFoundException -> L73
                r2.startActivity(r3)     // Catch: android.content.ActivityNotFoundException -> L73
                return
            L6e:
                if (r3 != r1) goto L73
                androidx.appcompat.widget.SearchView.k.a(r1)
            L73:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements android.view.View.OnKeyListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29675a;

        public g(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29675a = r1
                return
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(android.view.View r7, int r8, android.view.KeyEvent r9) {
                r6 = this;
                androidx.appcompat.widget.SearchView r6 = r6.f29675a
                android.app.SearchableInfo r0 = r6.f29627G0
                r1 = 0
                if (r0 != 0) goto L9
                goto La8
            L9:
                androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r6.f29632M
                boolean r2 = r0.isPopupShowing()
                r3 = 1
                r4 = 66
                if (r2 == 0) goto L75
                int r2 = r0.getListSelection()
                r5 = -1
                if (r2 == r5) goto L75
                android.app.SearchableInfo r7 = r6.f29627G0
                if (r7 != 0) goto L21
                goto La8
            L21:
                E2.a r7 = r6.f29659v0
                if (r7 != 0) goto L27
                goto La8
            L27:
                int r7 = r9.getAction()
                if (r7 != 0) goto La8
                boolean r7 = r9.hasNoModifiers()
                if (r7 == 0) goto La8
                if (r8 == r4) goto L6d
                r7 = 84
                if (r8 == r7) goto L6d
                r7 = 61
                if (r8 != r7) goto L3e
                goto L6d
            L3e:
                r6 = 21
                if (r8 == r6) goto L4f
                r7 = 22
                if (r8 != r7) goto L47
                goto L4f
            L47:
                r6 = 19
                if (r8 != r6) goto La8
                r0.getListSelection()
                return r1
            L4f:
                if (r8 != r6) goto L53
                r6 = r1
                goto L57
            L53:
                int r6 = r0.length()
            L57:
                r0.setSelection(r6)
                r0.setListSelection(r1)
                r0.clearListSelection()
                androidx.appcompat.widget.SearchView.k.b(r0, r3)
                boolean r6 = r0.enoughToFilter()
                if (r6 == 0) goto L6c
                r0.showDropDown()
            L6c:
                return r3
            L6d:
                int r7 = r0.getListSelection()
                r6.o(r7)
                return r3
            L75:
                android.text.Editable r2 = r0.getText()
                int r2 = android.text.TextUtils.getTrimmedLength(r2)
                if (r2 != 0) goto L80
                goto La8
            L80:
                boolean r2 = r9.hasNoModifiers()
                if (r2 == 0) goto La8
                int r9 = r9.getAction()
                if (r9 != r3) goto La8
                if (r8 != r4) goto La8
                r7.cancelLongPress()
                android.text.Editable r7 = r0.getText()
                java.lang.String r7 = r7.toString()
                r8 = 0
                java.lang.String r9 = "android.intent.action.SEARCH"
                android.content.Intent r7 = r6.l(r9, r8, r8, r7)
                android.content.Context r6 = r6.getContext()
                r6.startActivity(r7)
                return r3
            La8:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements android.widget.TextView.OnEditorActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29676a;

        public h(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29676a = r1
                return
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(android.widget.TextView r1, int r2, android.view.KeyEvent r3) {
                r0 = this;
                androidx.appcompat.widget.SearchView r0 = r0.f29676a
                r0.r()
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i implements android.widget.AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29677a;

        public i(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29677a = r1
                return
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
                r0 = this;
                androidx.appcompat.widget.SearchView r0 = r0.f29677a
                r0.o(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j implements android.widget.AdapterView.OnItemSelectedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.SearchView f29678a;

        public j(androidx.appcompat.widget.SearchView r1) {
                r0 = this;
                r0.<init>()
                r0.f29678a = r1
                return
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
                r0 = this;
                androidx.appcompat.widget.SearchView r0 = r0.f29678a
                r0.p(r3)
                return
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(android.widget.AdapterView<?> r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k {
        public static void a(android.widget.AutoCompleteTextView r0) {
                r0.refreshAutoCompleteResults()
                return
        }

        public static void b(androidx.appcompat.widget.SearchView.SearchAutoComplete r0, int r1) {
                r0.setInputMethodMode(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface m {
        boolean onQueryTextChange(java.lang.String r1);

        boolean onQueryTextSubmit(java.lang.String r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface n {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class o extends G2.a {
        public static final android.os.Parcelable.Creator<androidx.appcompat.widget.SearchView.o> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29679c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<androidx.appcompat.widget.SearchView.o> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    androidx.appcompat.widget.SearchView$o r1 = new androidx.appcompat.widget.SearchView$o
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final androidx.appcompat.widget.SearchView.o createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    androidx.appcompat.widget.SearchView$o r0 = new androidx.appcompat.widget.SearchView$o
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    androidx.appcompat.widget.SearchView$o[] r0 = new androidx.appcompat.widget.SearchView.o[r1]
                    return r0
            }
        }

        static {
                androidx.appcompat.widget.SearchView$o$a r0 = new androidx.appcompat.widget.SearchView$o$a
                r0.<init>()
                androidx.appcompat.widget.SearchView.o.CREATOR = r0
                return
        }

        public o(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r2 = 0
                java.lang.Object r1 = r1.readValue(r2)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                r0.f29679c = r1
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SearchView.SavedState{"
                r0.<init>(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " isIconified="
                r0.append(r1)
                boolean r2 = r2.f29679c
                java.lang.String r1 = "}"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                boolean r0 = r0.f29679c
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                r1.writeValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class p extends android.view.TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.View f29680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.graphics.Rect f29681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.graphics.Rect f29682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.graphics.Rect f29683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f29684e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29685f;

        public p(android.view.View r5, android.graphics.Rect r6, android.graphics.Rect r7) {
                r4 = this;
                r4.<init>(r6, r5)
                android.content.Context r0 = r5.getContext()
                android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
                int r0 = r0.getScaledTouchSlop()
                r4.f29684e = r0
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>()
                r4.f29681b = r1
                android.graphics.Rect r2 = new android.graphics.Rect
                r2.<init>()
                r4.f29683d = r2
                android.graphics.Rect r3 = new android.graphics.Rect
                r3.<init>()
                r4.f29682c = r3
                r1.set(r6)
                r2.set(r6)
                int r6 = -r0
                r2.inset(r6, r6)
                r3.set(r7)
                r4.f29680a = r5
                return
        }

        @Override // android.view.TouchDelegate
        public final boolean onTouchEvent(android.view.MotionEvent r9) {
                r8 = this;
                float r0 = r9.getX()
                int r0 = (int) r0
                float r1 = r9.getY()
                int r1 = (int) r1
                int r2 = r9.getAction()
                r3 = 2
                r4 = 0
                r5 = 1
                if (r2 == 0) goto L32
                if (r2 == r5) goto L23
                if (r2 == r3) goto L23
                r6 = 3
                if (r2 == r6) goto L1b
                goto L3e
            L1b:
                boolean r2 = r8.f29685f
                r8.f29685f = r4
            L1f:
                r7 = r5
                r5 = r2
                r2 = r7
                goto L40
            L23:
                boolean r2 = r8.f29685f
                if (r2 == 0) goto L1f
                android.graphics.Rect r6 = r8.f29683d
                boolean r6 = r6.contains(r0, r1)
                if (r6 != 0) goto L1f
                r5 = r2
                r2 = r4
                goto L40
            L32:
                android.graphics.Rect r2 = r8.f29681b
                boolean r2 = r2.contains(r0, r1)
                if (r2 == 0) goto L3e
                r8.f29685f = r5
                r2 = r5
                goto L40
            L3e:
                r2 = r5
                r5 = r4
            L40:
                if (r5 == 0) goto L6e
                android.graphics.Rect r4 = r8.f29682c
                android.view.View r8 = r8.f29680a
                if (r2 == 0) goto L5e
                boolean r2 = r4.contains(r0, r1)
                if (r2 != 0) goto L5e
                int r0 = r8.getWidth()
                int r0 = r0 / r3
                float r0 = (float) r0
                int r1 = r8.getHeight()
                int r1 = r1 / r3
                float r1 = (float) r1
                r9.setLocation(r0, r1)
                goto L69
            L5e:
                int r2 = r4.left
                int r0 = r0 - r2
                float r0 = (float) r0
                int r2 = r4.top
                int r1 = r1 - r2
                float r1 = (float) r1
                r9.setLocation(r0, r1)
            L69:
                boolean r8 = r8.dispatchTouchEvent(r9)
                return r8
            L6e:
                return r4
        }
    }

    public SearchView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public SearchView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969804(0x7f0404cc, float:1.75483E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public SearchView(android.content.Context r19, android.util.AttributeSet r20, int r21) {
            r18 = this;
            r0 = r18
            r18.<init>(r19, r20, r21)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f29642e0 = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f29643f0 = r1
            r7 = 2
            int[] r1 = new int[r7]
            r0.f29644g0 = r1
            int[] r1 = new int[r7]
            r0.f29645h0 = r1
            androidx.appcompat.widget.SearchView$b r1 = new androidx.appcompat.widget.SearchView$b
            r1.<init>(r0)
            r0.f29629I0 = r1
            androidx.appcompat.widget.SearchView$c r1 = new androidx.appcompat.widget.SearchView$c
            r1.<init>(r0)
            r0.f29630J0 = r1
            java.util.WeakHashMap r1 = new java.util.WeakHashMap
            r1.<init>()
            r0.f29631K0 = r1
            androidx.appcompat.widget.SearchView$f r8 = new androidx.appcompat.widget.SearchView$f
            r8.<init>(r0)
            androidx.appcompat.widget.SearchView$g r9 = new androidx.appcompat.widget.SearchView$g
            r9.<init>(r0)
            androidx.appcompat.widget.SearchView$h r10 = new androidx.appcompat.widget.SearchView$h
            r10.<init>(r0)
            androidx.appcompat.widget.SearchView$i r11 = new androidx.appcompat.widget.SearchView$i
            r11.<init>(r0)
            androidx.appcompat.widget.SearchView$j r12 = new androidx.appcompat.widget.SearchView$j
            r12.<init>(r0)
            androidx.appcompat.widget.SearchView$a r13 = new androidx.appcompat.widget.SearchView$a
            r13.<init>(r0)
            int[] r2 = p191j.a.f59964v
            r1 = r19
            r3 = r20
            r5 = r21
            q.X r14 = p330q.X.f(r1, r3, r2, r5)
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            android.content.res.TypedArray r4 = r14.f68786b
            r6 = 0
            x2.E.i.b(r0, r1, r2, r3, r4, r5, r6)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r19)
            r2 = 19
            r3 = 2131558425(0x7f0d0019, float:1.8742165E38)
            android.content.res.TypedArray r4 = r14.f68786b
            int r2 = r4.getResourceId(r2, r3)
            r3 = 1
            r1.inflate(r2, r0, r3)
            r1 = 2131364234(0x7f0a098a, float:1.83483E38)
            android.view.View r1 = r0.findViewById(r1)
            androidx.appcompat.widget.SearchView$SearchAutoComplete r1 = (androidx.appcompat.widget.SearchView.SearchAutoComplete) r1
            r0.f29632M = r1
            r1.setSearchView(r0)
            r2 = 2131364215(0x7f0a0977, float:1.834826E38)
            android.view.View r2 = r0.findViewById(r2)
            r0.f29633Q = r2
            r2 = 2131364230(0x7f0a0986, float:1.8348291E38)
            android.view.View r2 = r0.findViewById(r2)
            r0.f29634T = r2
            r5 = 2131364451(0x7f0a0a63, float:1.834874E38)
            android.view.View r5 = r0.findViewById(r5)
            r0.f29635U = r5
            r6 = 2131364211(0x7f0a0973, float:1.8348253E38)
            android.view.View r6 = r0.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0.f29636V = r6
            r15 = 2131364217(0x7f0a0979, float:1.8348265E38)
            android.view.View r15 = r0.findViewById(r15)
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            r0.f29637W = r15
            r7 = 2131364212(0x7f0a0974, float:1.8348255E38)
            android.view.View r7 = r0.findViewById(r7)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r0.f29638a0 = r7
            r3 = 2131364246(0x7f0a0996, float:1.8348324E38)
            android.view.View r3 = r0.findViewById(r3)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r0.f29639b0 = r3
            r16 = r9
            r9 = 2131364224(0x7f0a0980, float:1.834828E38)
            android.view.View r9 = r0.findViewById(r9)
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r0.f29646i0 = r9
            r17 = r12
            r12 = 20
            android.graphics.drawable.Drawable r12 = r14.b(r12)
            r2.setBackground(r12)
            r2 = 25
            android.graphics.drawable.Drawable r2 = r14.b(r2)
            r5.setBackground(r2)
            r2 = 23
            android.graphics.drawable.Drawable r5 = r14.b(r2)
            r6.setImageDrawable(r5)
            r5 = 15
            android.graphics.drawable.Drawable r5 = r14.b(r5)
            r15.setImageDrawable(r5)
            r5 = 12
            android.graphics.drawable.Drawable r5 = r14.b(r5)
            r7.setImageDrawable(r5)
            r5 = 28
            android.graphics.drawable.Drawable r5 = r14.b(r5)
            r3.setImageDrawable(r5)
            android.graphics.drawable.Drawable r2 = r14.b(r2)
            r9.setImageDrawable(r2)
            r2 = 22
            android.graphics.drawable.Drawable r2 = r14.b(r2)
            r0.f29647j0 = r2
            android.content.res.Resources r2 = r0.getResources()
            r5 = 2132017414(0x7f140106, float:1.9673106E38)
            java.lang.String r2 = r2.getString(r5)
            p330q.b0.a(r6, r2)
            r2 = 26
            r5 = 2131558424(0x7f0d0018, float:1.8742163E38)
            int r2 = r4.getResourceId(r2, r5)
            r0.f29648k0 = r2
            r2 = 13
            r5 = 0
            int r2 = r4.getResourceId(r2, r5)
            r0.f29649l0 = r2
            r6.setOnClickListener(r8)
            r7.setOnClickListener(r8)
            r15.setOnClickListener(r8)
            r3.setOnClickListener(r8)
            r1.setOnClickListener(r8)
            r1.addTextChangedListener(r13)
            r1.setOnEditorActionListener(r10)
            r1.setOnItemClickListener(r11)
            r2 = r17
            r1.setOnItemSelectedListener(r2)
            r2 = r16
            r1.setOnKeyListener(r2)
            androidx.appcompat.widget.SearchView$d r2 = new androidx.appcompat.widget.SearchView$d
            r2.<init>(r0)
            r1.setOnFocusChangeListener(r2)
            r2 = 18
            r3 = 1
            boolean r2 = r4.getBoolean(r2, r3)
            r0.setIconifiedByDefault(r2)
            r2 = -1
            r3 = 2
            int r3 = r4.getDimensionPixelSize(r3, r2)
            if (r3 == r2) goto L180
            r0.setMaxWidth(r3)
        L180:
            r3 = 14
            java.lang.CharSequence r3 = r4.getText(r3)
            r0.f29652o0 = r3
            r3 = 21
            java.lang.CharSequence r3 = r4.getText(r3)
            r0.f29661x0 = r3
            r3 = 6
            int r3 = r4.getInt(r3, r2)
            if (r3 == r2) goto L19a
            r0.setImeOptions(r3)
        L19a:
            r3 = 5
            int r3 = r4.getInt(r3, r2)
            if (r3 == r2) goto L1a4
            r0.setInputType(r3)
        L1a4:
            r3 = 1
            boolean r2 = r4.getBoolean(r3, r3)
            r0.setFocusable(r2)
            r14.g()
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "android.speech.action.WEB_SEARCH"
            r2.<init>(r3)
            r0.f29650m0 = r2
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r2.addFlags(r3)
            java.lang.String r4 = "android.speech.extra.LANGUAGE_MODEL"
            java.lang.String r5 = "web_search"
            r2.putExtra(r4, r5)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r4 = "android.speech.action.RECOGNIZE_SPEECH"
            r2.<init>(r4)
            r0.f29651n0 = r2
            r2.addFlags(r3)
            int r1 = r1.getDropDownAnchor()
            android.view.View r1 = r0.findViewById(r1)
            r0.f29640c0 = r1
            if (r1 == 0) goto L1e4
            androidx.appcompat.widget.SearchView$e r2 = new androidx.appcompat.widget.SearchView$e
            r2.<init>(r0)
            r1.addOnLayoutChangeListener(r2)
        L1e4:
            boolean r1 = r0.f29657t0
            r0.y(r1)
            r0.v()
            return
    }

    private int getPreferredHeight() {
            r1 = this;
            android.content.Context r1 = r1.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131165238(0x7f070036, float:1.7944687E38)
            int r1 = r1.getDimensionPixelSize(r0)
            return r1
    }

    private int getPreferredWidth() {
            r1 = this;
            android.content.Context r1 = r1.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131165239(0x7f070037, float:1.794469E38)
            int r1 = r1.getDimensionPixelSize(r0)
            return r1
    }

    private void setQuery(java.lang.CharSequence r2) {
            r1 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r1 = r1.f29632M
            r1.setText(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Ld
            r2 = 0
            goto L11
        Ld:
            int r2 = r2.length()
        L11:
            r1.setSelection(r2)
            return
    }

    @Override // p289o.c
    public final void b() {
            r3 = this;
            boolean r0 = r3.f29625E0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r3.f29625E0 = r0
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r3.f29632M
            int r1 = r0.getImeOptions()
            r3.f29626F0 = r1
            r2 = 33554432(0x2000000, float:9.403955E-38)
            r1 = r1 | r2
            r0.setImeOptions(r1)
            java.lang.String r1 = ""
            r0.setText(r1)
            r0 = 0
            r3.setIconified(r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
            r2 = this;
            r0 = 1
            r2.f29663z0 = r0
            super.clearFocus()
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r2.f29632M
            r0.clearFocus()
            r1 = 0
            r0.setImeVisibility(r1)
            r2.f29663z0 = r1
            return
    }

    @Override // p289o.c
    public final void e() {
            r3 = this;
            java.lang.String r0 = ""
            r1 = 0
            r3.s(r0, r1)
            r3.clearFocus()
            r0 = 1
            r3.y(r0)
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r3.f29632M
            int r2 = r3.f29626F0
            r0.setImeOptions(r2)
            r3.f29625E0 = r1
            return
    }

    public int getImeOptions() {
            r0 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r0.f29632M
            int r0 = r0.getImeOptions()
            return r0
    }

    public int getInputType() {
            r0 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r0.f29632M
            int r0 = r0.getInputType()
            return r0
    }

    public int getMaxWidth() {
            r0 = this;
            int r0 = r0.f29621A0
            return r0
    }

    public java.lang.CharSequence getQuery() {
            r0 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r0.f29632M
            android.text.Editable r0 = r0.getText()
            return r0
    }

    public java.lang.CharSequence getQueryHint() {
            r1 = this;
            java.lang.CharSequence r0 = r1.f29661x0
            if (r0 == 0) goto L5
            return r0
        L5:
            android.app.SearchableInfo r0 = r1.f29627G0
            if (r0 == 0) goto L1e
            int r0 = r0.getHintId()
            if (r0 == 0) goto L1e
            android.content.Context r0 = r1.getContext()
            android.app.SearchableInfo r1 = r1.f29627G0
            int r1 = r1.getHintId()
            java.lang.CharSequence r1 = r0.getText(r1)
            return r1
        L1e:
            java.lang.CharSequence r1 = r1.f29652o0
            return r1
    }

    public int getSuggestionCommitIconResId() {
            r0 = this;
            int r0 = r0.f29649l0
            return r0
    }

    public int getSuggestionRowLayout() {
            r0 = this;
            int r0 = r0.f29648k0
            return r0
    }

    public E2.a getSuggestionsAdapter() {
            r0 = this;
            E2.a r0 = r0.f29659v0
            return r0
    }

    public final android.content.Intent l(java.lang.String r2, android.net.Uri r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r2)
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r0.addFlags(r2)
            if (r3 == 0) goto Lf
            r0.setData(r3)
        Lf:
            java.lang.String r2 = "user_query"
            java.lang.CharSequence r3 = r1.f29624D0
            r0.putExtra(r2, r3)
            if (r5 == 0) goto L1d
            java.lang.String r2 = "query"
            r0.putExtra(r2, r5)
        L1d:
            if (r4 == 0) goto L24
            java.lang.String r2 = "intent_extra_data_key"
            r0.putExtra(r2, r4)
        L24:
            android.os.Bundle r2 = r1.f29628H0
            if (r2 == 0) goto L2d
            java.lang.String r3 = "app_data"
            r0.putExtra(r3, r2)
        L2d:
            android.app.SearchableInfo r1 = r1.f29627G0
            android.content.ComponentName r1 = r1.getSearchActivity()
            r0.setComponent(r1)
            return r0
    }

    public final android.content.Intent m(android.content.Intent r8, android.app.SearchableInfo r9) {
            r7 = this;
            android.content.ComponentName r0 = r9.getSearchActivity()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.SEARCH"
            r1.<init>(r2)
            r1.setComponent(r0)
            android.content.Context r2 = r7.getContext()
            r3 = 0
            r4 = 1107296256(0x42000000, float:32.0)
            android.app.PendingIntent r1 = android.app.PendingIntent.getActivity(r2, r3, r1, r4)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            android.os.Bundle r3 = r7.f29628H0
            if (r3 == 0) goto L27
            java.lang.String r4 = "app_data"
            r2.putParcelable(r4, r3)
        L27:
            android.content.Intent r3 = new android.content.Intent
            r3.<init>(r8)
            android.content.res.Resources r7 = r7.getResources()
            int r8 = r9.getVoiceLanguageModeId()
            if (r8 == 0) goto L3f
            int r8 = r9.getVoiceLanguageModeId()
            java.lang.String r8 = r7.getString(r8)
            goto L41
        L3f:
            java.lang.String r8 = "free_form"
        L41:
            int r4 = r9.getVoicePromptTextId()
            r5 = 0
            if (r4 == 0) goto L51
            int r4 = r9.getVoicePromptTextId()
            java.lang.String r4 = r7.getString(r4)
            goto L52
        L51:
            r4 = r5
        L52:
            int r6 = r9.getVoiceLanguageId()
            if (r6 == 0) goto L61
            int r6 = r9.getVoiceLanguageId()
            java.lang.String r7 = r7.getString(r6)
            goto L62
        L61:
            r7 = r5
        L62:
            int r6 = r9.getVoiceMaxResults()
            if (r6 == 0) goto L6d
            int r9 = r9.getVoiceMaxResults()
            goto L6e
        L6d:
            r9 = 1
        L6e:
            java.lang.String r6 = "android.speech.extra.LANGUAGE_MODEL"
            r3.putExtra(r6, r8)
            java.lang.String r8 = "android.speech.extra.PROMPT"
            r3.putExtra(r8, r4)
            java.lang.String r8 = "android.speech.extra.LANGUAGE"
            r3.putExtra(r8, r7)
            java.lang.String r7 = "android.speech.extra.MAX_RESULTS"
            r3.putExtra(r7, r9)
            if (r0 != 0) goto L85
            goto L89
        L85:
            java.lang.String r5 = r0.flattenToShortString()
        L89:
            java.lang.String r7 = "calling_package"
            r3.putExtra(r7, r5)
            java.lang.String r7 = "android.speech.extra.RESULTS_PENDINGINTENT"
            r3.putExtra(r7, r1)
            java.lang.String r7 = "android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE"
            r3.putExtra(r7, r2)
            return r3
    }

    public final void n() {
            r8 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r8.f29632M
            android.text.Editable r1 = r0.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r2 = ""
            r3 = 1
            if (r1 == 0) goto L45
            boolean r0 = r8.f29657t0
            if (r0 == 0) goto L44
            androidx.appcompat.widget.SearchView$l r0 = r8.f29654q0
            if (r0 == 0) goto L3e
            D9.o r0 = (D9.o) r0
            int r1 = com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment.f48948x
            java.lang.Object r0 = r0.f2823b
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r0 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r0
            android.content.Context r1 = r0.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r6 = "Cancel"
            r7 = 0
            com.apple.android.music.metrics.b.v(r1, r4, r5, r6, r7)
            com.apple.android.music.common.views.CustomSearchView r1 = r0.f48950b
            if (r1 == 0) goto L35
            r4 = 0
            r1.s(r2, r4)
        L35:
            r0.f48956h = r3
            com.apple.android.music.common.views.CustomSearchView r0 = r0.f48950b
            if (r0 == 0) goto L3e
            r0.clearFocus()
        L3e:
            r8.clearFocus()
            r8.y(r3)
        L44:
            return
        L45:
            r0.setText(r2)
            r0.requestFocus()
            r0.setImeVisibility(r3)
            return
    }

    public final void o(int r6) {
            r5 = this;
            E2.a r0 = r5.f29659v0
            android.database.Cursor r0 = r0.f3164c
            if (r0 == 0) goto L8f
            boolean r6 = r0.moveToPosition(r6)
            if (r6 == 0) goto L8f
            r6 = 0
            int r1 = p330q.Q.f68755Z     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r1 = "suggest_intent_action"
            int r1 = r0.getColumnIndex(r1)     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r1 = p330q.Q.i(r0, r1)     // Catch: java.lang.RuntimeException -> L7e
            if (r1 != 0) goto L21
            android.app.SearchableInfo r1 = r5.f29627G0     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r1 = r1.getSuggestIntentAction()     // Catch: java.lang.RuntimeException -> L7e
        L21:
            if (r1 != 0) goto L25
            java.lang.String r1 = "android.intent.action.SEARCH"
        L25:
            java.lang.String r2 = "suggest_intent_data"
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r2 = p330q.Q.i(r0, r2)     // Catch: java.lang.RuntimeException -> L7e
            if (r2 != 0) goto L37
            android.app.SearchableInfo r2 = r5.f29627G0     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r2 = r2.getSuggestIntentData()     // Catch: java.lang.RuntimeException -> L7e
        L37:
            if (r2 == 0) goto L5d
            java.lang.String r3 = "suggest_intent_data_id"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r3 = p330q.Q.i(r0, r3)     // Catch: java.lang.RuntimeException -> L7e
            if (r3 == 0) goto L5d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> L7e
            r4.<init>()     // Catch: java.lang.RuntimeException -> L7e
            r4.append(r2)     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r2 = "/"
            r4.append(r2)     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r2 = android.net.Uri.encode(r3)     // Catch: java.lang.RuntimeException -> L7e
            r4.append(r2)     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r2 = r4.toString()     // Catch: java.lang.RuntimeException -> L7e
        L5d:
            if (r2 != 0) goto L61
            r2 = r6
            goto L65
        L61:
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.RuntimeException -> L7e
        L65:
            java.lang.String r3 = "suggest_intent_query"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r3 = p330q.Q.i(r0, r3)     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r4 = "suggest_intent_extra_data"
            int r4 = r0.getColumnIndex(r4)     // Catch: java.lang.RuntimeException -> L7e
            java.lang.String r4 = p330q.Q.i(r0, r4)     // Catch: java.lang.RuntimeException -> L7e
            android.content.Intent r6 = r5.l(r1, r2, r4, r3)     // Catch: java.lang.RuntimeException -> L7e
            goto L81
        L7e:
            r0.getPosition()     // Catch: java.lang.RuntimeException -> L81
        L81:
            if (r6 != 0) goto L84
            goto L8f
        L84:
            android.content.Context r0 = r5.getContext()     // Catch: java.lang.RuntimeException -> L8c
            r0.startActivity(r6)     // Catch: java.lang.RuntimeException -> L8c
            goto L8f
        L8c:
            r6.toString()
        L8f:
            r6 = 0
            androidx.appcompat.widget.SearchView$SearchAutoComplete r5 = r5.f29632M
            r5.setImeVisibility(r6)
            r5.dismissDropDown()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            androidx.appcompat.widget.SearchView$b r0 = r1.f29629I0
            r1.removeCallbacks(r0)
            androidx.appcompat.widget.SearchView$c r0 = r1.f29630J0
            r1.post(r0)
            super.onDetachedFromWindow()
            return
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
            r4 = this;
            super.onLayout(r5, r6, r7, r8, r9)
            if (r5 == 0) goto L5a
            int[] r5 = r4.f29644g0
            androidx.appcompat.widget.SearchView$SearchAutoComplete r6 = r4.f29632M
            r6.getLocationInWindow(r5)
            int[] r8 = r4.f29645h0
            r4.getLocationInWindow(r8)
            r0 = 1
            r1 = r5[r0]
            r0 = r8[r0]
            int r1 = r1 - r0
            r0 = 0
            r5 = r5[r0]
            r8 = r8[r0]
            int r5 = r5 - r8
            int r8 = r6.getWidth()
            int r8 = r8 + r5
            int r2 = r6.getHeight()
            int r2 = r2 + r1
            android.graphics.Rect r3 = r4.f29642e0
            r3.set(r5, r1, r8, r2)
            int r5 = r3.left
            int r8 = r3.right
            int r9 = r9 - r7
            android.graphics.Rect r7 = r4.f29643f0
            r7.set(r5, r0, r8, r9)
            androidx.appcompat.widget.SearchView$p r5 = r4.f29641d0
            if (r5 != 0) goto L45
            androidx.appcompat.widget.SearchView$p r5 = new androidx.appcompat.widget.SearchView$p
            r5.<init>(r6, r7, r3)
            r4.f29641d0 = r5
            r4.setTouchDelegate(r5)
            return
        L45:
            android.graphics.Rect r4 = r5.f29681b
            r4.set(r7)
            android.graphics.Rect r4 = r5.f29683d
            r4.set(r7)
            int r6 = r5.f29684e
            int r6 = -r6
            r4.inset(r6, r6)
            android.graphics.Rect r4 = r5.f29682c
            r4.set(r3)
        L5a:
            return
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int r4, int r5) {
            r3 = this;
            boolean r0 = r3.f29658u0
            if (r0 == 0) goto L8
            super.onMeasure(r4, r5)
            return
        L8:
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == r1) goto L2e
            if (r0 == 0) goto L24
            if (r0 == r2) goto L1b
            goto L3f
        L1b:
            int r0 = r3.f29621A0
            if (r0 <= 0) goto L3f
            int r4 = java.lang.Math.min(r0, r4)
            goto L3f
        L24:
            int r4 = r3.f29621A0
            if (r4 <= 0) goto L29
            goto L3f
        L29:
            int r4 = r3.getPreferredWidth()
            goto L3f
        L2e:
            int r0 = r3.f29621A0
            if (r0 <= 0) goto L37
            int r4 = java.lang.Math.min(r0, r4)
            goto L3f
        L37:
            int r0 = r3.getPreferredWidth()
            int r4 = java.lang.Math.min(r0, r4)
        L3f:
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            if (r0 == r1) goto L51
            if (r0 == 0) goto L4c
            goto L59
        L4c:
            int r5 = r3.getPreferredHeight()
            goto L59
        L51:
            int r0 = r3.getPreferredHeight()
            int r5 = java.lang.Math.min(r0, r5)
        L59:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r2)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r2)
            super.onMeasure(r4, r5)
            return
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.appcompat.widget.SearchView.o
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            androidx.appcompat.widget.SearchView$o r2 = (androidx.appcompat.widget.SearchView.o) r2
            android.os.Parcelable r0 = r2.f4542a
            super.onRestoreInstanceState(r0)
            boolean r2 = r2.f29679c
            r1.y(r2)
            r1.requestLayout()
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            androidx.appcompat.widget.SearchView$o r1 = new androidx.appcompat.widget.SearchView$o
            r1.<init>(r0)
            boolean r2 = r2.f29658u0
            r1.f29679c = r2
            return r1
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r1) {
            r0 = this;
            super.onWindowFocusChanged(r1)
            androidx.appcompat.widget.SearchView$b r1 = r0.f29629I0
            r0.post(r1)
            return
    }

    public final void p(int r3) {
            r2 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r2.f29632M
            android.text.Editable r0 = r0.getText()
            E2.a r1 = r2.f29659v0
            android.database.Cursor r1 = r1.f3164c
            if (r1 != 0) goto Ld
            goto L26
        Ld:
            boolean r3 = r1.moveToPosition(r3)
            if (r3 == 0) goto L23
            E2.a r3 = r2.f29659v0
            java.lang.String r3 = r3.d(r1)
            if (r3 == 0) goto L1f
            r2.setQuery(r3)
            goto L26
        L1f:
            r2.setQuery(r0)
            goto L26
        L23:
            r2.setQuery(r0)
        L26:
            return
    }

    public final void q(java.lang.CharSequence r1) {
            r0 = this;
            r0.setQuery(r1)
            return
    }

    public final void r() {
            r4 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r4.f29632M
            android.text.Editable r1 = r0.getText()
            if (r1 == 0) goto L36
            int r2 = android.text.TextUtils.getTrimmedLength(r1)
            if (r2 <= 0) goto L36
            androidx.appcompat.widget.SearchView$m r2 = r4.f29653p0
            if (r2 == 0) goto L19
            java.lang.String r3 = r1.toString()
            r2.onQueryTextSubmit(r3)
        L19:
            android.app.SearchableInfo r2 = r4.f29627G0
            if (r2 == 0) goto L2f
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.String r3 = "android.intent.action.SEARCH"
            android.content.Intent r1 = r4.l(r3, r2, r2, r1)
            android.content.Context r4 = r4.getContext()
            r4.startActivity(r1)
        L2f:
            r4 = 0
            r0.setImeVisibility(r4)
            r0.dismissDropDown()
        L36:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int r3, android.graphics.Rect r4) {
            r2 = this;
            boolean r0 = r2.f29663z0
            r1 = 0
            if (r0 == 0) goto L6
            goto Lc
        L6:
            boolean r0 = r2.isFocusable()
            if (r0 != 0) goto Ld
        Lc:
            return r1
        Ld:
            boolean r0 = r2.f29658u0
            if (r0 != 0) goto L1d
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r2.f29632M
            boolean r3 = r0.requestFocus(r3, r4)
            if (r3 == 0) goto L1c
            r2.y(r1)
        L1c:
            return r3
        L1d:
            boolean r2 = super.requestFocus(r3, r4)
            return r2
    }

    public final void s(java.lang.CharSequence r3, boolean r4) {
            r2 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r2.f29632M
            r0.setText(r3)
            if (r3 == 0) goto L10
            int r1 = r0.length()
            r0.setSelection(r1)
            r2.f29624D0 = r3
        L10:
            if (r4 == 0) goto L1b
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L1b
            r2.r()
        L1b:
            return
    }

    public void setAppSearchData(android.os.Bundle r1) {
            r0 = this;
            r0.f29628H0 = r1
            return
    }

    public void setIconified(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L6
            r1.n()
            return
        L6:
            r2 = 0
            r1.y(r2)
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r1.f29632M
            r2.requestFocus()
            r0 = 1
            r2.setImeVisibility(r0)
            android.view.View$OnClickListener r2 = r1.f29656s0
            if (r2 == 0) goto L1a
            r2.onClick(r1)
        L1a:
            return
    }

    public void setIconifiedByDefault(boolean r2) {
            r1 = this;
            boolean r0 = r1.f29657t0
            if (r0 != r2) goto L5
            return
        L5:
            r1.f29657t0 = r2
            r1.y(r2)
            r1.v()
            return
    }

    public void setImeOptions(int r1) {
            r0 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r0.f29632M
            r0.setImeOptions(r1)
            return
    }

    public void setInputType(int r1) {
            r0 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r0.f29632M
            r0.setInputType(r1)
            return
    }

    public void setMaxWidth(int r1) {
            r0 = this;
            r0.f29621A0 = r1
            r0.requestLayout()
            return
    }

    public void setOnCloseListener(androidx.appcompat.widget.SearchView.l r1) {
            r0 = this;
            r0.f29654q0 = r1
            return
    }

    public void setOnQueryTextFocusChangeListener(android.view.View.OnFocusChangeListener r1) {
            r0 = this;
            r0.f29655r0 = r1
            return
    }

    public void setOnQueryTextListener(androidx.appcompat.widget.SearchView.m r1) {
            r0 = this;
            r0.f29653p0 = r1
            return
    }

    public void setOnSearchClickListener(android.view.View.OnClickListener r1) {
            r0 = this;
            r0.f29656s0 = r1
            return
    }

    public void setOnSuggestionListener(androidx.appcompat.widget.SearchView.n r1) {
            r0 = this;
            return
    }

    public void setQueryHint(java.lang.CharSequence r1) {
            r0 = this;
            r0.f29661x0 = r1
            r0.v()
            return
    }

    public void setQueryRefinementEnabled(boolean r2) {
            r1 = this;
            r1.f29662y0 = r2
            E2.a r1 = r1.f29659v0
            boolean r0 = r1 instanceof p330q.Q
            if (r0 == 0) goto L11
            q.Q r1 = (p330q.Q) r1
            if (r2 == 0) goto Le
            r2 = 2
            goto Lf
        Le:
            r2 = 1
        Lf:
            r1.f68758M = r2
        L11:
            return
    }

    public void setSearchableInfo(android.app.SearchableInfo r7) {
            r6 = this;
            r6.f29627G0 = r7
            r0 = 0
            r1 = 1
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r6.f29632M
            if (r7 == 0) goto L65
            int r7 = r7.getSuggestThreshold()
            r2.setThreshold(r7)
            android.app.SearchableInfo r7 = r6.f29627G0
            int r7 = r7.getImeOptions()
            r2.setImeOptions(r7)
            android.app.SearchableInfo r7 = r6.f29627G0
            int r7 = r7.getInputType()
            r3 = r7 & 15
            if (r3 != r1) goto L31
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r7 = r7 & r3
            android.app.SearchableInfo r3 = r6.f29627G0
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L31
            r3 = 589824(0x90000, float:8.2652E-40)
            r7 = r7 | r3
        L31:
            r2.setInputType(r7)
            E2.a r7 = r6.f29659v0
            if (r7 == 0) goto L3b
            r7.c(r0)
        L3b:
            android.app.SearchableInfo r7 = r6.f29627G0
            java.lang.String r7 = r7.getSuggestAuthority()
            if (r7 == 0) goto L62
            q.Q r7 = new q.Q
            android.content.Context r3 = r6.getContext()
            android.app.SearchableInfo r4 = r6.f29627G0
            java.util.WeakHashMap<java.lang.String, android.graphics.drawable.Drawable$ConstantState> r5 = r6.f29631K0
            r7.<init>(r3, r6, r4, r5)
            r6.f29659v0 = r7
            r2.setAdapter(r7)
            E2.a r7 = r6.f29659v0
            q.Q r7 = (p330q.Q) r7
            boolean r3 = r6.f29662y0
            if (r3 == 0) goto L5f
            r3 = 2
            goto L60
        L5f:
            r3 = r1
        L60:
            r7.f68758M = r3
        L62:
            r6.v()
        L65:
            android.app.SearchableInfo r7 = r6.f29627G0
            r3 = 0
            if (r7 == 0) goto L98
            boolean r7 = r7.getVoiceSearchEnabled()
            if (r7 == 0) goto L98
            android.app.SearchableInfo r7 = r6.f29627G0
            boolean r7 = r7.getVoiceSearchLaunchWebSearch()
            if (r7 == 0) goto L7b
            android.content.Intent r0 = r6.f29650m0
            goto L85
        L7b:
            android.app.SearchableInfo r7 = r6.f29627G0
            boolean r7 = r7.getVoiceSearchLaunchRecognizer()
            if (r7 == 0) goto L85
            android.content.Intent r0 = r6.f29651n0
        L85:
            if (r0 == 0) goto L98
            android.content.Context r7 = r6.getContext()
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            r4 = 65536(0x10000, float:9.1835E-41)
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r0, r4)
            if (r7 == 0) goto L98
            goto L99
        L98:
            r1 = r3
        L99:
            r6.f29622B0 = r1
            if (r1 == 0) goto La2
            java.lang.String r7 = "nm"
            r2.setPrivateImeOptions(r7)
        La2:
            boolean r7 = r6.f29658u0
            r6.y(r7)
            return
    }

    public void setSubmitButtonEnabled(boolean r1) {
            r0 = this;
            r0.f29660w0 = r1
            boolean r1 = r0.f29658u0
            r0.y(r1)
            return
    }

    public void setSuggestionsAdapter(E2.a r1) {
            r0 = this;
            r0.f29659v0 = r1
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r0.f29632M
            r0.setAdapter(r1)
            return
    }

    public final void t() {
            r2 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r2.f29632M
            android.text.Editable r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L18
            boolean r1 = r2.f29657t0
            if (r1 == 0) goto L15
            boolean r1 = r2.f29625E0
            if (r1 != 0) goto L15
            goto L18
        L15:
            r1 = 8
            goto L19
        L18:
            r1 = 0
        L19:
            android.widget.ImageView r2 = r2.f29638a0
            r2.setVisibility(r1)
            android.graphics.drawable.Drawable r2 = r2.getDrawable()
            if (r2 == 0) goto L2e
            if (r0 != 0) goto L29
            int[] r0 = android.view.ViewGroup.ENABLED_STATE_SET
            goto L2b
        L29:
            int[] r0 = android.view.ViewGroup.EMPTY_STATE_SET
        L2b:
            r2.setState(r0)
        L2e:
            return
    }

    public final void u() {
            r2 = this;
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r2.f29632M
            boolean r0 = r0.hasFocus()
            if (r0 == 0) goto Lb
            int[] r0 = android.view.ViewGroup.FOCUSED_STATE_SET
            goto Ld
        Lb:
            int[] r0 = android.view.ViewGroup.EMPTY_STATE_SET
        Ld:
            android.view.View r1 = r2.f29634T
            android.graphics.drawable.Drawable r1 = r1.getBackground()
            if (r1 == 0) goto L18
            r1.setState(r0)
        L18:
            android.view.View r1 = r2.f29635U
            android.graphics.drawable.Drawable r1 = r1.getBackground()
            if (r1 == 0) goto L23
            r1.setState(r0)
        L23:
            r2.invalidate()
            return
    }

    public final void v() {
            r7 = this;
            java.lang.CharSequence r0 = r7.getQueryHint()
            if (r0 != 0) goto L8
            java.lang.String r0 = ""
        L8:
            boolean r1 = r7.f29657t0
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r7.f29632M
            if (r1 == 0) goto L37
            android.graphics.drawable.Drawable r7 = r7.f29647j0
            if (r7 != 0) goto L13
            goto L37
        L13:
            float r1 = r2.getTextSize()
            double r3 = (double) r1
            r5 = 4608308318706860032(0x3ff4000000000000, double:1.25)
            double r3 = r3 * r5
            int r1 = (int) r3
            r3 = 0
            r7.setBounds(r3, r3, r1, r1)
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            java.lang.String r3 = "   "
            r1.<init>(r3)
            android.text.style.ImageSpan r3 = new android.text.style.ImageSpan
            r3.<init>(r7)
            r7 = 33
            r4 = 1
            r5 = 2
            r1.setSpan(r3, r4, r5, r7)
            r1.append(r0)
            r0 = r1
        L37:
            r2.setHint(r0)
            return
    }

    public final void w() {
            r1 = this;
            boolean r0 = r1.f29660w0
            if (r0 != 0) goto L8
            boolean r0 = r1.f29622B0
            if (r0 == 0) goto L1e
        L8:
            boolean r0 = r1.f29658u0
            if (r0 != 0) goto L1e
            android.widget.ImageView r0 = r1.f29637W
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L1c
            android.widget.ImageView r0 = r1.f29639b0
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L1e
        L1c:
            r0 = 0
            goto L20
        L1e:
            r0 = 8
        L20:
            android.view.View r1 = r1.f29635U
            r1.setVisibility(r0)
            return
    }

    public final void x(boolean r2) {
            r1 = this;
            boolean r0 = r1.f29660w0
            if (r0 == 0) goto L1c
            if (r0 != 0) goto La
            boolean r0 = r1.f29622B0
            if (r0 == 0) goto L1c
        La:
            boolean r0 = r1.f29658u0
            if (r0 != 0) goto L1c
            boolean r0 = r1.hasFocus()
            if (r0 == 0) goto L1c
            if (r2 != 0) goto L1a
            boolean r2 = r1.f29622B0
            if (r2 != 0) goto L1c
        L1a:
            r2 = 0
            goto L1e
        L1c:
            r2 = 8
        L1e:
            android.widget.ImageView r1 = r1.f29637W
            r1.setVisibility(r2)
            return
    }

    public final void y(boolean r7) {
            r6 = this;
            r6.f29658u0 = r7
            r0 = 8
            r1 = 0
            if (r7 == 0) goto L9
            r2 = r1
            goto La
        L9:
            r2 = r0
        La:
            androidx.appcompat.widget.SearchView$SearchAutoComplete r3 = r6.f29632M
            android.text.Editable r3 = r3.getText()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            r4 = r3 ^ 1
            android.widget.ImageView r5 = r6.f29636V
            r5.setVisibility(r2)
            r6.x(r4)
            if (r7 == 0) goto L22
            r7 = r0
            goto L23
        L22:
            r7 = r1
        L23:
            android.view.View r2 = r6.f29633Q
            r2.setVisibility(r7)
            android.widget.ImageView r7 = r6.f29646i0
            android.graphics.drawable.Drawable r2 = r7.getDrawable()
            if (r2 == 0) goto L37
            boolean r2 = r6.f29657t0
            if (r2 == 0) goto L35
            goto L37
        L35:
            r2 = r1
            goto L38
        L37:
            r2 = r0
        L38:
            r7.setVisibility(r2)
            r6.t()
            boolean r7 = r6.f29622B0
            if (r7 == 0) goto L4e
            boolean r7 = r6.f29658u0
            if (r7 != 0) goto L4e
            if (r3 == 0) goto L4e
            android.widget.ImageView r7 = r6.f29637W
            r7.setVisibility(r0)
            r0 = r1
        L4e:
            android.widget.ImageView r7 = r6.f29639b0
            r7.setVisibility(r0)
            r6.w()
            return
    }
}
