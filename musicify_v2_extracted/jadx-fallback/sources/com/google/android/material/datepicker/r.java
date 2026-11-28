package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<S> extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f54693H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f54694L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.CharSequence f54695M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54696Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.CharSequence f54697T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f54698U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.lang.CharSequence f54699V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f54700W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public java.lang.CharSequence f54701X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public android.widget.TextView f54702Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public android.widget.TextView f54703Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashSet<com.google.android.material.datepicker.t<? super S>> f54704a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public com.google.android.material.internal.CheckableImageButton f54705a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashSet<android.view.View.OnClickListener> f54706b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Bf.g f54707b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashSet<android.content.DialogInterface.OnCancelListener> f54708c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public android.widget.Button f54709c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashSet<android.content.DialogInterface.OnDismissListener> f54710d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f54711d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54712e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public java.lang.CharSequence f54713e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.material.datepicker.InterfaceC4846d<S> f54714f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public java.lang.CharSequence f54715f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.material.datepicker.A<S> f54716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.material.datepicker.C4843a f54717h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.material.datepicker.AbstractC4848f f54718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.material.datepicker.j<S> f54719k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.CharSequence f54720x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f54721y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.datepicker.r f54722a;

        public a(com.google.android.material.datepicker.r r1) {
                r0 = this;
                r0.<init>()
                r0.f54722a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r3) {
                r2 = this;
                com.google.android.material.datepicker.r r2 = r2.f54722a
                java.util.LinkedHashSet<com.google.android.material.datepicker.t<? super S>> r3 = r2.f54704a
                java.util.Iterator r3 = r3.iterator()
            L8:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L1f
                java.lang.Object r0 = r3.next()
                com.google.android.material.datepicker.t r0 = (com.google.android.material.datepicker.t) r0
                com.google.android.material.datepicker.d r1 = r2.d1()
                r1.X()
                r0.a()
                goto L8
            L1f:
                r2.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.datepicker.r f54723a;

        public b(com.google.android.material.datepicker.r r1) {
                r0 = this;
                r0.<init>()
                r0.f54723a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r3) {
                r2 = this;
                com.google.android.material.datepicker.r r2 = r2.f54723a
                java.util.LinkedHashSet<android.view.View$OnClickListener> r0 = r2.f54706b
                java.util.Iterator r0 = r0.iterator()
            L8:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L18
                java.lang.Object r1 = r0.next()
                android.view.View$OnClickListener r1 = (android.view.View.OnClickListener) r1
                r1.onClick(r3)
                goto L8
            L18:
                r2.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends com.google.android.material.datepicker.z<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.datepicker.r f54724a;

        public c(com.google.android.material.datepicker.r r1) {
                r0 = this;
                r0.f54724a = r1
                r0.<init>()
                return
        }

        @Override // com.google.android.material.datepicker.z
        public final void a(S r3) {
                r2 = this;
                com.google.android.material.datepicker.r r2 = r2.f54724a
                com.google.android.material.datepicker.d r3 = r2.d1()
                r2.getContext()
                java.lang.String r3 = r3.O()
                android.widget.TextView r0 = r2.f54703Z
                com.google.android.material.datepicker.d r1 = r2.d1()
                r2.requireContext()
                java.lang.String r1 = r1.J()
                r0.setContentDescription(r1)
                android.widget.TextView r0 = r2.f54703Z
                r0.setText(r3)
                android.widget.Button r3 = r2.f54709c0
                com.google.android.material.datepicker.d r2 = r2.d1()
                boolean r2 = r2.U()
                r3.setEnabled(r2)
                return
        }
    }

    public r() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f54704a = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f54706b = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f54708c = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f54710d = r0
            return
    }

    public static int e1(android.content.Context r6) {
            android.content.res.Resources r6 = r6.getResources()
            r0 = 2131166282(0x7f07044a, float:1.7946805E38)
            int r0 = r6.getDimensionPixelOffset(r0)
            java.util.Calendar r1 = com.google.android.material.datepicker.E.d()
            r2 = 5
            r3 = 1
            r1.set(r2, r3)
            java.util.Calendar r1 = com.google.android.material.datepicker.E.c(r1)
            r4 = 2
            r1.get(r4)
            r1.get(r3)
            r5 = 7
            int r5 = r1.getMaximum(r5)
            r1.getActualMaximum(r2)
            r1.getTimeInMillis()
            r1 = 2131166288(0x7f070450, float:1.7946817E38)
            int r1 = r6.getDimensionPixelSize(r1)
            r2 = 2131166302(0x7f07045e, float:1.7946846E38)
            int r6 = r6.getDimensionPixelOffset(r2)
            int r0 = r0 * r4
            int r1 = r1 * r5
            int r1 = r1 + r0
            int r5 = r5 - r3
            int r5 = r5 * r6
            int r5 = r5 + r1
            return r5
    }

    public static boolean f1(android.content.Context r2, int r3) {
            java.lang.Class<com.google.android.material.datepicker.j> r0 = com.google.android.material.datepicker.j.class
            java.lang.String r0 = r0.getCanonicalName()
            r1 = 2130969520(0x7f0403b0, float:1.7547724E38)
            android.util.TypedValue r0 = p480xf.b.c(r1, r2, r0)
            int r0 = r0.data
            int[] r3 = new int[]{r3}
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r0, r3)
            r3 = 0
            boolean r3 = r2.getBoolean(r3, r3)
            r2.recycle()
            return r3
    }

    public final com.google.android.material.datepicker.InterfaceC4846d<S> d1() {
            r2 = this;
            com.google.android.material.datepicker.d<S> r0 = r2.f54714f
            if (r0 != 0) goto L12
            android.os.Bundle r0 = r2.getArguments()
            java.lang.String r1 = "DATE_SELECTOR_KEY"
            android.os.Parcelable r0 = r0.getParcelable(r1)
            com.google.android.material.datepicker.d r0 = (com.google.android.material.datepicker.InterfaceC4846d) r0
            r2.f54714f = r0
        L12:
            com.google.android.material.datepicker.d<S> r2 = r2.f54714f
            return r2
    }

    public final void g1() {
            r8 = this;
            r8.requireContext()
            int r0 = r8.f54712e
            if (r0 == 0) goto L8
            goto L10
        L8:
            com.google.android.material.datepicker.d r0 = r8.d1()
            int r0 = r0.F()
        L10:
            com.google.android.material.datepicker.d r1 = r8.d1()
            com.google.android.material.datepicker.a r2 = r8.f54717h
            com.google.android.material.datepicker.f r3 = r8.f54718j
            com.google.android.material.datepicker.j r4 = new com.google.android.material.datepicker.j
            r4.<init>()
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r6 = "THEME_RES_ID_KEY"
            r5.putInt(r6, r0)
            java.lang.String r7 = "GRID_SELECTOR_KEY"
            r5.putParcelable(r7, r1)
            java.lang.String r1 = "CALENDAR_CONSTRAINTS_KEY"
            r5.putParcelable(r1, r2)
            java.lang.String r7 = "DAY_VIEW_DECORATOR_KEY"
            r5.putParcelable(r7, r3)
            com.google.android.material.datepicker.v r2 = r2.f54639d
            java.lang.String r3 = "CURRENT_MONTH_KEY"
            r5.putParcelable(r3, r2)
            r4.setArguments(r5)
            r8.f54719k = r4
            int r2 = r8.f54693H
            r3 = 1
            if (r2 != r3) goto L66
            com.google.android.material.datepicker.d r2 = r8.d1()
            com.google.android.material.datepicker.a r4 = r8.f54717h
            com.google.android.material.datepicker.u r5 = new com.google.android.material.datepicker.u
            r5.<init>()
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            r7.putInt(r6, r0)
            java.lang.String r0 = "DATE_SELECTOR_KEY"
            r7.putParcelable(r0, r2)
            r7.putParcelable(r1, r4)
            r5.setArguments(r7)
            r4 = r5
        L66:
            r8.f54716g = r4
            android.widget.TextView r0 = r8.f54702Y
            int r1 = r8.f54693H
            if (r1 != r3) goto L7e
            android.content.res.Resources r1 = r8.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.orientation
            r2 = 2
            if (r1 != r2) goto L7e
            java.lang.CharSequence r1 = r8.f54715f0
            goto L80
        L7e:
            java.lang.CharSequence r1 = r8.f54713e0
        L80:
            r0.setText(r1)
            com.google.android.material.datepicker.d r0 = r8.d1()
            r8.getContext()
            java.lang.String r0 = r0.O()
            android.widget.TextView r1 = r8.f54703Z
            com.google.android.material.datepicker.d r2 = r8.d1()
            r8.requireContext()
            java.lang.String r2 = r2.J()
            r1.setContentDescription(r2)
            android.widget.TextView r1 = r8.f54703Z
            r1.setText(r0)
            androidx.fragment.app.G r0 = r8.getChildFragmentManager()
            r0.getClass()
            androidx.fragment.app.a r1 = new androidx.fragment.app.a
            r1.<init>(r0)
            com.google.android.material.datepicker.A<S> r0 = r8.f54716g
            r2 = 0
            r3 = 2131363838(0x7f0a07fe, float:1.8347496E38)
            r1.e(r3, r0, r2)
            r1.i()
            com.google.android.material.datepicker.A<S> r0 = r8.f54716g
            com.google.android.material.datepicker.r$c r1 = new com.google.android.material.datepicker.r$c
            r1.<init>(r8)
            r0.d1(r1)
            return
    }

    public final void h1(com.google.android.material.internal.CheckableImageButton r3) {
            r2 = this;
            int r0 = r2.f54693H
            r1 = 1
            if (r0 != r1) goto L11
            android.content.Context r3 = r3.getContext()
            r0 = 2132019036(0x7f14075c, float:1.9676396E38)
            java.lang.String r3 = r3.getString(r0)
            goto L1c
        L11:
            android.content.Context r3 = r3.getContext()
            r0 = 2132019038(0x7f14075e, float:1.96764E38)
            java.lang.String r3 = r3.getString(r0)
        L1c:
            com.google.android.material.internal.CheckableImageButton r2 = r2.f54705a0
            r2.setContentDescription(r3)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r3) {
            r2 = this;
            java.util.LinkedHashSet<android.content.DialogInterface$OnCancelListener> r0 = r2.f54708c
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L16
            java.lang.Object r1 = r0.next()
            android.content.DialogInterface$OnCancelListener r1 = (android.content.DialogInterface.OnCancelListener) r1
            r1.onCancel(r3)
            goto L6
        L16:
            super.onCancel(r3)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            if (r4 != 0) goto L9
            android.os.Bundle r4 = r3.getArguments()
        L9:
            java.lang.String r0 = "OVERRIDE_THEME_RES_ID"
            int r0 = r4.getInt(r0)
            r3.f54712e = r0
            java.lang.String r0 = "DATE_SELECTOR_KEY"
            android.os.Parcelable r0 = r4.getParcelable(r0)
            com.google.android.material.datepicker.d r0 = (com.google.android.material.datepicker.InterfaceC4846d) r0
            r3.f54714f = r0
            java.lang.String r0 = "CALENDAR_CONSTRAINTS_KEY"
            android.os.Parcelable r0 = r4.getParcelable(r0)
            com.google.android.material.datepicker.a r0 = (com.google.android.material.datepicker.C4843a) r0
            r3.f54717h = r0
            java.lang.String r0 = "DAY_VIEW_DECORATOR_KEY"
            android.os.Parcelable r0 = r4.getParcelable(r0)
            com.google.android.material.datepicker.f r0 = (com.google.android.material.datepicker.AbstractC4848f) r0
            r3.f54718j = r0
            java.lang.String r0 = "TITLE_TEXT_RES_ID_KEY"
            int r0 = r4.getInt(r0)
            r3.l = r0
            java.lang.String r0 = "TITLE_TEXT_KEY"
            java.lang.CharSequence r0 = r4.getCharSequence(r0)
            r3.f54720x = r0
            java.lang.String r0 = "INPUT_MODE_KEY"
            int r0 = r4.getInt(r0)
            r3.f54693H = r0
            java.lang.String r0 = "POSITIVE_BUTTON_TEXT_RES_ID_KEY"
            int r0 = r4.getInt(r0)
            r3.f54694L = r0
            java.lang.String r0 = "POSITIVE_BUTTON_TEXT_KEY"
            java.lang.CharSequence r0 = r4.getCharSequence(r0)
            r3.f54695M = r0
            java.lang.String r0 = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"
            int r0 = r4.getInt(r0)
            r3.f54696Q = r0
            java.lang.String r0 = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY"
            java.lang.CharSequence r0 = r4.getCharSequence(r0)
            r3.f54697T = r0
            java.lang.String r0 = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY"
            int r0 = r4.getInt(r0)
            r3.f54698U = r0
            java.lang.String r0 = "NEGATIVE_BUTTON_TEXT_KEY"
            java.lang.CharSequence r0 = r4.getCharSequence(r0)
            r3.f54699V = r0
            java.lang.String r0 = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"
            int r0 = r4.getInt(r0)
            r3.f54700W = r0
            java.lang.String r0 = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY"
            java.lang.CharSequence r4 = r4.getCharSequence(r0)
            r3.f54701X = r4
            java.lang.CharSequence r4 = r3.f54720x
            if (r4 == 0) goto L8c
            goto L9a
        L8c:
            android.content.Context r4 = r3.requireContext()
            android.content.res.Resources r4 = r4.getResources()
            int r0 = r3.l
            java.lang.CharSequence r4 = r4.getText(r0)
        L9a:
            r3.f54713e0 = r4
            if (r4 == 0) goto Lb0
            java.lang.String r0 = java.lang.String.valueOf(r4)
            java.lang.String r1 = "\n"
            java.lang.String[] r0 = android.text.TextUtils.split(r0, r1)
            int r1 = r0.length
            r2 = 1
            if (r1 <= r2) goto Lb1
            r4 = 0
            r4 = r0[r4]
            goto Lb1
        Lb0:
            r4 = 0
        Lb1:
            r3.f54715f0 = r4
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r6) {
            r5 = this;
            android.app.Dialog r6 = new android.app.Dialog
            android.content.Context r0 = r5.requireContext()
            r5.requireContext()
            int r1 = r5.f54712e
            if (r1 == 0) goto Le
            goto L16
        Le:
            com.google.android.material.datepicker.d r1 = r5.d1()
            int r1 = r1.F()
        L16:
            r6.<init>(r0, r1)
            android.content.Context r0 = r6.getContext()
            r1 = 16843277(0x101020d, float:2.369503E-38)
            boolean r1 = f1(r0, r1)
            r5.f54721y = r1
            Bf.g r1 = new Bf.g
            r2 = 0
            r3 = 2130969520(0x7f0403b0, float:1.7547724E38)
            r4 = 2132084154(0x7f1505ba, float:1.980847E38)
            r1.<init>(r0, r2, r3, r4)
            r5.f54707b0 = r1
            int[] r1 = We.a.f25005A
            android.content.res.TypedArray r1 = r0.obtainStyledAttributes(r2, r1, r3, r4)
            r2 = 1
            r3 = 0
            int r2 = r1.getColor(r2, r3)
            r1.recycle()
            Bf.g r1 = r5.f54707b0
            r1.k(r0)
            Bf.g r0 = r5.f54707b0
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r2)
            r0.m(r1)
            Bf.g r5 = r5.f54707b0
            android.view.Window r0 = r6.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            float r0 = x2.E.d.d(r0)
            r5.l(r0)
            return r6
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) {
            r5 = this;
            r8 = 1
            boolean r0 = r5.f54721y
            if (r0 == 0) goto L9
            r0 = 2131559533(0x7f0d046d, float:1.8744413E38)
            goto Lc
        L9:
            r0 = 2131559532(0x7f0d046c, float:1.874441E38)
        Lc:
            android.view.View r6 = r6.inflate(r0, r7)
            android.content.Context r7 = r6.getContext()
            boolean r0 = r5.f54721y
            if (r0 == 0) goto L2d
            r0 = 2131363838(0x7f0a07fe, float:1.8347496E38)
            android.view.View r0 = r6.findViewById(r0)
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            int r2 = e1(r7)
            r3 = -2
            r1.<init>(r2, r3)
            r0.setLayoutParams(r1)
            goto L41
        L2d:
            r0 = 2131363839(0x7f0a07ff, float:1.8347498E38)
            android.view.View r0 = r6.findViewById(r0)
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            int r2 = e1(r7)
            r3 = -1
            r1.<init>(r2, r3)
            r0.setLayoutParams(r1)
        L41:
            r0 = 2131363850(0x7f0a080a, float:1.834752E38)
            android.view.View r0 = r6.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.f54703Z = r0
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r0.setAccessibilityLiveRegion(r8)
            r0 = 2131363852(0x7f0a080c, float:1.8347525E38)
            android.view.View r0 = r6.findViewById(r0)
            com.google.android.material.internal.CheckableImageButton r0 = (com.google.android.material.internal.CheckableImageButton) r0
            r5.f54705a0 = r0
            r0 = 2131363856(0x7f0a0810, float:1.8347533E38)
            android.view.View r0 = r6.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.f54702Y = r0
            com.google.android.material.internal.CheckableImageButton r0 = r5.f54705a0
            java.lang.String r1 = "TOGGLE_BUTTON_TAG"
            r0.setTag(r1)
            com.google.android.material.internal.CheckableImageButton r0 = r5.f54705a0
            android.graphics.drawable.StateListDrawable r1 = new android.graphics.drawable.StateListDrawable
            r1.<init>()
            r2 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r2 = new int[]{r2}
            r3 = 2131232402(0x7f080692, float:1.8080912E38)
            android.graphics.drawable.Drawable r3 = Bj.a.f(r7, r3)
            r1.addState(r2, r3)
            r2 = 0
            int[] r3 = new int[r2]
            r4 = 2131232404(0x7f080694, float:1.8080916E38)
            android.graphics.drawable.Drawable r7 = Bj.a.f(r7, r4)
            r1.addState(r3, r7)
            r0.setImageDrawable(r1)
            com.google.android.material.internal.CheckableImageButton r7 = r5.f54705a0
            int r0 = r5.f54693H
            if (r0 == 0) goto L9e
            r0 = r8
            goto L9f
        L9e:
            r0 = r2
        L9f:
            r7.setChecked(r0)
            com.google.android.material.internal.CheckableImageButton r7 = r5.f54705a0
            r0 = 0
            p468x2.E.k(r7, r0)
            com.google.android.material.internal.CheckableImageButton r7 = r5.f54705a0
            r5.h1(r7)
            com.google.android.material.internal.CheckableImageButton r7 = r5.f54705a0
            com.apple.android.music.collection.mediaapi.fragment.b0 r0 = new com.apple.android.music.collection.mediaapi.fragment.b0
            r0.<init>(r5, r8)
            r7.setOnClickListener(r0)
            r7 = 2131362465(0x7f0a02a1, float:1.8344711E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.Button r7 = (android.widget.Button) r7
            r5.f54709c0 = r7
            com.google.android.material.datepicker.d r7 = r5.d1()
            boolean r7 = r7.U()
            if (r7 == 0) goto Ld2
            android.widget.Button r7 = r5.f54709c0
            r7.setEnabled(r8)
            goto Ld7
        Ld2:
            android.widget.Button r7 = r5.f54709c0
            r7.setEnabled(r2)
        Ld7:
            android.widget.Button r7 = r5.f54709c0
            java.lang.String r8 = "CONFIRM_BUTTON_TAG"
            r7.setTag(r8)
            java.lang.CharSequence r7 = r5.f54695M
            if (r7 == 0) goto Le8
            android.widget.Button r8 = r5.f54709c0
            r8.setText(r7)
            goto Lf1
        Le8:
            int r7 = r5.f54694L
            if (r7 == 0) goto Lf1
            android.widget.Button r8 = r5.f54709c0
            r8.setText(r7)
        Lf1:
            java.lang.CharSequence r7 = r5.f54697T
            if (r7 == 0) goto Lfb
            android.widget.Button r8 = r5.f54709c0
            r8.setContentDescription(r7)
            goto L112
        Lfb:
            int r7 = r5.f54696Q
            if (r7 == 0) goto L112
            android.widget.Button r7 = r5.f54709c0
            android.content.Context r8 = r5.getContext()
            android.content.res.Resources r8 = r8.getResources()
            int r0 = r5.f54696Q
            java.lang.CharSequence r8 = r8.getText(r0)
            r7.setContentDescription(r8)
        L112:
            android.widget.Button r7 = r5.f54709c0
            com.google.android.material.datepicker.r$a r8 = new com.google.android.material.datepicker.r$a
            r8.<init>(r5)
            r7.setOnClickListener(r8)
            r7 = 2131362235(0x7f0a01bb, float:1.8344245E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.Button r7 = (android.widget.Button) r7
            java.lang.String r8 = "CANCEL_BUTTON_TAG"
            r7.setTag(r8)
            java.lang.CharSequence r8 = r5.f54699V
            if (r8 == 0) goto L132
            r7.setText(r8)
            goto L139
        L132:
            int r8 = r5.f54698U
            if (r8 == 0) goto L139
            r7.setText(r8)
        L139:
            java.lang.CharSequence r8 = r5.f54701X
            if (r8 == 0) goto L141
            r7.setContentDescription(r8)
            goto L156
        L141:
            int r8 = r5.f54700W
            if (r8 == 0) goto L156
            android.content.Context r8 = r5.getContext()
            android.content.res.Resources r8 = r8.getResources()
            int r0 = r5.f54700W
            java.lang.CharSequence r8 = r8.getText(r0)
            r7.setContentDescription(r8)
        L156:
            com.google.android.material.datepicker.r$b r8 = new com.google.android.material.datepicker.r$b
            r8.<init>(r5)
            r7.setOnClickListener(r8)
            return r6
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(android.content.DialogInterface r3) {
            r2 = this;
            java.util.LinkedHashSet<android.content.DialogInterface$OnDismissListener> r0 = r2.f54710d
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L16
            java.lang.Object r1 = r0.next()
            android.content.DialogInterface$OnDismissListener r1 = (android.content.DialogInterface.OnDismissListener) r1
            r1.onDismiss(r3)
            goto L6
        L16:
            android.view.View r0 = r2.getView()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto L21
            r0.removeAllViews()
        L21:
            super.onDismiss(r3)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            super.onSaveInstanceState(r19)
            java.lang.String r2 = "OVERRIDE_THEME_RES_ID"
            int r3 = r0.f54712e
            r1.putInt(r2, r3)
            java.lang.String r2 = "DATE_SELECTOR_KEY"
            com.google.android.material.datepicker.d<S> r3 = r0.f54714f
            r1.putParcelable(r2, r3)
            com.google.android.material.datepicker.a$b r2 = new com.google.android.material.datepicker.a$b
            com.google.android.material.datepicker.a r3 = r0.f54717h
            r2.<init>()
            int r4 = com.google.android.material.datepicker.C4843a.b.f54643c
            int r4 = com.google.android.material.datepicker.C4843a.b.f54643c
            com.google.android.material.datepicker.e r4 = new com.google.android.material.datepicker.e
            r5 = -9223372036854775808
            r4.<init>(r5)
            r2.f54645b = r4
            com.google.android.material.datepicker.v r4 = r3.f54636a
            long r4 = r4.f54737f
            com.google.android.material.datepicker.v r6 = r3.f54637b
            long r6 = r6.f54737f
            com.google.android.material.datepicker.v r8 = r3.f54639d
            long r8 = r8.f54737f
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r2.f54644a = r8
            com.google.android.material.datepicker.a$c r8 = r3.f54638c
            r2.f54645b = r8
            com.google.android.material.datepicker.j<S> r9 = r0.f54719k
            r10 = 0
            if (r9 != 0) goto L46
            r9 = r10
            goto L48
        L46:
            com.google.android.material.datepicker.v r9 = r9.f54673f
        L48:
            if (r9 == 0) goto L52
            long r11 = r9.f54737f
            java.lang.Long r9 = java.lang.Long.valueOf(r11)
            r2.f54644a = r9
        L52:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r11 = "DEEP_COPY_VALIDATOR_KEY"
            r9.putParcelable(r11, r8)
            com.google.android.material.datepicker.a r12 = new com.google.android.material.datepicker.a
            com.google.android.material.datepicker.v r13 = com.google.android.material.datepicker.v.n(r4)
            com.google.android.material.datepicker.v r14 = com.google.android.material.datepicker.v.n(r6)
            android.os.Parcelable r4 = r9.getParcelable(r11)
            r15 = r4
            com.google.android.material.datepicker.a$c r15 = (com.google.android.material.datepicker.C4843a.c) r15
            java.lang.Long r2 = r2.f54644a
            if (r2 != 0) goto L74
        L71:
            r16 = r10
            goto L7d
        L74:
            long r4 = r2.longValue()
            com.google.android.material.datepicker.v r10 = com.google.android.material.datepicker.v.n(r4)
            goto L71
        L7d:
            int r2 = r3.f54640e
            r17 = r2
            r12.<init>(r13, r14, r15, r16, r17)
            java.lang.String r2 = "CALENDAR_CONSTRAINTS_KEY"
            r1.putParcelable(r2, r12)
            java.lang.String r2 = "DAY_VIEW_DECORATOR_KEY"
            com.google.android.material.datepicker.f r3 = r0.f54718j
            r1.putParcelable(r2, r3)
            java.lang.String r2 = "TITLE_TEXT_RES_ID_KEY"
            int r3 = r0.l
            r1.putInt(r2, r3)
            java.lang.String r2 = "TITLE_TEXT_KEY"
            java.lang.CharSequence r3 = r0.f54720x
            r1.putCharSequence(r2, r3)
            java.lang.String r2 = "INPUT_MODE_KEY"
            int r3 = r0.f54693H
            r1.putInt(r2, r3)
            java.lang.String r2 = "POSITIVE_BUTTON_TEXT_RES_ID_KEY"
            int r3 = r0.f54694L
            r1.putInt(r2, r3)
            java.lang.String r2 = "POSITIVE_BUTTON_TEXT_KEY"
            java.lang.CharSequence r3 = r0.f54695M
            r1.putCharSequence(r2, r3)
            java.lang.String r2 = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"
            int r3 = r0.f54696Q
            r1.putInt(r2, r3)
            java.lang.String r2 = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY"
            java.lang.CharSequence r3 = r0.f54697T
            r1.putCharSequence(r2, r3)
            java.lang.String r2 = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY"
            int r3 = r0.f54698U
            r1.putInt(r2, r3)
            java.lang.String r2 = "NEGATIVE_BUTTON_TEXT_KEY"
            java.lang.CharSequence r3 = r0.f54699V
            r1.putCharSequence(r2, r3)
            java.lang.String r2 = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"
            int r3 = r0.f54700W
            r1.putInt(r2, r3)
            java.lang.String r2 = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY"
            java.lang.CharSequence r0 = r0.f54701X
            r1.putCharSequence(r2, r0)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r12 = this;
            super.onStart()
            android.app.Dialog r0 = r12.requireDialog()
            android.view.Window r0 = r0.getWindow()
            boolean r1 = r12.f54721y
            if (r1 == 0) goto L10e
            r1 = -1
            r0.setLayout(r1, r1)
            Bf.g r1 = r12.f54707b0
            r0.setBackgroundDrawable(r1)
            boolean r1 = r12.f54711d0
            if (r1 == 0) goto L1e
            goto L13f
        L1e:
            android.view.View r1 = r12.requireView()
            r2 = 2131362824(0x7f0a0408, float:1.834544E38)
            android.view.View r1 = r1.findViewById(r2)
            android.graphics.drawable.Drawable r2 = r1.getBackground()
            android.content.res.ColorStateList r2 = p284nf.a.a(r2)
            if (r2 == 0) goto L3c
            int r2 = r2.getDefaultColor()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L3d
        L3c:
            r2 = 0
        L3d:
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L4a
            int r5 = r2.intValue()
            if (r5 != 0) goto L48
            goto L4a
        L48:
            r5 = r4
            goto L4b
        L4a:
            r5 = r3
        L4b:
            android.content.Context r6 = r0.getContext()
            r7 = 16842801(0x1010031, float:2.3693695E-38)
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r6 = F2.a.f(r6, r7, r8)
            if (r5 == 0) goto L5e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
        L5e:
            p468x2.T.a(r0, r4)
            r0.getContext()
            r0.getContext()
            r0.setStatusBarColor(r4)
            r0.setNavigationBarColor(r4)
            int r2 = r2.intValue()
            boolean r2 = F2.a.i(r2)
            boolean r5 = F2.a.i(r4)
            if (r5 != 0) goto L80
            if (r2 == 0) goto L7e
            goto L80
        L7e:
            r2 = r4
            goto L81
        L80:
            r2 = r3
        L81:
            android.view.View r5 = r0.getDecorView()
            x2.v r7 = new x2.v
            r7.<init>(r5)
            int r5 = android.os.Build.VERSION.SDK_INT
            r8 = 35
            if (r5 < r8) goto L96
            x2.W$c r5 = new x2.W$c
            r5.<init>(r0, r7)
            goto L9b
        L96:
            x2.W$a r5 = new x2.W$a
            r5.<init>(r0, r7)
        L9b:
            android.view.Window r7 = r5.f82837c
            android.view.WindowInsetsController r9 = r5.f82835a
            r10 = 8192(0x2000, float:1.148E-41)
            r11 = 8
            if (r2 == 0) goto Lae
            if (r7 == 0) goto Laa
            r5.d(r10)
        Laa:
            r9.setSystemBarsAppearance(r11, r11)
            goto Lb6
        Lae:
            if (r7 == 0) goto Lb3
            r5.e(r10)
        Lb3:
            r9.setSystemBarsAppearance(r4, r11)
        Lb6:
            boolean r2 = F2.a.i(r6)
            boolean r5 = F2.a.i(r4)
            if (r5 != 0) goto Lc5
            if (r2 == 0) goto Lc3
            goto Lc5
        Lc3:
            r2 = r4
            goto Lc6
        Lc5:
            r2 = r3
        Lc6:
            android.view.View r5 = r0.getDecorView()
            x2.v r6 = new x2.v
            r6.<init>(r5)
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r8) goto Ld9
            x2.W$c r5 = new x2.W$c
            r5.<init>(r0, r6)
            goto Lde
        Ld9:
            x2.W$a r5 = new x2.W$a
            r5.<init>(r0, r6)
        Lde:
            android.view.Window r0 = r5.f82837c
            android.view.WindowInsetsController r6 = r5.f82835a
            r7 = 16
            if (r2 == 0) goto Lef
            if (r0 == 0) goto Leb
            r5.d(r7)
        Leb:
            r6.setSystemBarsAppearance(r7, r7)
            goto Lf7
        Lef:
            if (r0 == 0) goto Lf4
            r5.e(r7)
        Lf4:
            r6.setSystemBarsAppearance(r4, r7)
        Lf7:
            int r0 = r1.getPaddingTop()
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            int r2 = r2.height
            com.google.android.material.datepicker.s r4 = new com.google.android.material.datepicker.s
            r4.<init>(r1, r2, r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.E.d.m(r1, r4)
            r12.f54711d0 = r3
            goto L13f
        L10e:
            r1 = -2
            r0.setLayout(r1, r1)
            android.content.res.Resources r1 = r12.getResources()
            r2 = 2131166290(0x7f070452, float:1.7946821E38)
            int r5 = r1.getDimensionPixelOffset(r2)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>(r5, r5, r5, r5)
            android.graphics.drawable.InsetDrawable r3 = new android.graphics.drawable.InsetDrawable
            Bf.g r4 = r12.f54707b0
            r6 = r5
            r7 = r5
            r8 = r5
            r3.<init>(r4, r5, r6, r7, r8)
            r0.setBackgroundDrawable(r3)
            android.view.View r0 = r0.getDecorView()
            mf.a r2 = new mf.a
            android.app.Dialog r3 = r12.requireDialog()
            r2.<init>(r3, r1)
            r0.setOnTouchListener(r2)
        L13f:
            r12.g1()
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            com.google.android.material.datepicker.A<S> r0 = r1.f54716g
            java.util.LinkedHashSet<com.google.android.material.datepicker.z<S>> r0 = r0.f54628a
            r0.clear()
            super.onStop()
            return
    }
}
