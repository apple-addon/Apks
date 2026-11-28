package androidx.appcompat.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends p212k.r implements android.content.DialogInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.appcompat.app.AlertController f29339f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.appcompat.app.AlertController.b f29340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29341b;

        public a(android.content.Context r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.appcompat.app.d.e(r2, r0)
                r1.<init>(r2, r0)
                return
        }

        public a(android.content.Context r4, int r5) {
                r3 = this;
                r3.<init>()
                androidx.appcompat.app.AlertController$b r0 = new androidx.appcompat.app.AlertController$b
                android.view.ContextThemeWrapper r1 = new android.view.ContextThemeWrapper
                int r2 = androidx.appcompat.app.d.e(r4, r5)
                r1.<init>(r4, r2)
                r0.<init>(r1)
                r3.f29340a = r0
                r3.f29341b = r5
                return
        }

        public final void a(int r2) {
                r1 = this;
                androidx.appcompat.app.AlertController$b r1 = r1.f29340a
                android.view.ContextThemeWrapper r0 = r1.f29312a
                java.lang.CharSequence r2 = r0.getText(r2)
                r1.f29317f = r2
                return
        }

        public final void b(java.lang.CharSequence r1, android.content.DialogInterface.OnClickListener r2) {
                r0 = this;
                androidx.appcompat.app.AlertController$b r0 = r0.f29340a
                r0.f29320i = r1
                r0.f29321j = r2
                return
        }

        public final void c(java.lang.CharSequence r1, android.content.DialogInterface.OnClickListener r2) {
                r0 = this;
                androidx.appcompat.app.AlertController$b r0 = r0.f29340a
                r0.f29318g = r1
                r0.f29319h = r2
                return
        }

        public androidx.appcompat.app.d create() {
                r11 = this;
                androidx.appcompat.app.d r0 = new androidx.appcompat.app.d
                androidx.appcompat.app.AlertController$b r2 = r11.f29340a
                android.view.ContextThemeWrapper r1 = r2.f29312a
                int r11 = r11.f29341b
                r0.<init>(r1, r11)
                android.view.View r11 = r2.f29316e
                androidx.appcompat.app.AlertController r7 = r0.f29339f
                r8 = 0
                if (r11 == 0) goto L15
                r7.w = r11
                goto L34
            L15:
                java.lang.CharSequence r11 = r2.f29315d
                if (r11 == 0) goto L22
                r7.f29288d = r11
                android.widget.TextView r1 = r7.f29304u
                if (r1 == 0) goto L22
                r1.setText(r11)
            L22:
                android.graphics.drawable.Drawable r11 = r2.f29314c
                if (r11 == 0) goto L34
                r7.f29302s = r11
                android.widget.ImageView r1 = r7.f29303t
                if (r1 == 0) goto L34
                r1.setVisibility(r8)
                android.widget.ImageView r1 = r7.f29303t
                r1.setImageDrawable(r11)
            L34:
                java.lang.CharSequence r11 = r2.f29317f
                if (r11 == 0) goto L41
                r7.f29289e = r11
                android.widget.TextView r1 = r7.f29305v
                if (r1 == 0) goto L41
                r1.setText(r11)
            L41:
                java.lang.CharSequence r11 = r2.f29318g
                if (r11 != 0) goto L46
                goto L4c
            L46:
                android.content.DialogInterface$OnClickListener r1 = r2.f29319h
                r3 = -1
                r7.c(r3, r11, r1)
            L4c:
                java.lang.CharSequence r11 = r2.f29320i
                if (r11 != 0) goto L51
                goto L57
            L51:
                android.content.DialogInterface$OnClickListener r1 = r2.f29321j
                r3 = -2
                r7.c(r3, r11, r1)
            L57:
                java.lang.CharSequence[] r11 = r2.l
                r9 = 1
                r10 = 0
                if (r11 != 0) goto L61
                java.lang.Object r11 = r2.f29323m
                if (r11 == 0) goto Lc5
            L61:
                int r11 = r7.f29278A
                android.view.LayoutInflater r1 = r2.f29313b
                android.view.View r11 = r1.inflate(r11, r10)
                r6 = r11
                androidx.appcompat.app.AlertController$RecycleListView r6 = (androidx.appcompat.app.AlertController.RecycleListView) r6
                boolean r11 = r2.f29327q
                android.view.ContextThemeWrapper r3 = r2.f29312a
                if (r11 == 0) goto L7c
                androidx.appcompat.app.a r1 = new androidx.appcompat.app.a
                java.lang.CharSequence[] r5 = r2.l
                int r4 = r7.f29279B
                r1.<init>(r2, r3, r4, r5, r6)
                goto L94
            L7c:
                boolean r11 = r2.f29328r
                if (r11 == 0) goto L83
                int r11 = r7.f29280C
                goto L85
            L83:
                int r11 = r7.f29281D
            L85:
                java.lang.Object r1 = r2.f29323m
                if (r1 == 0) goto L8a
                goto L94
            L8a:
                androidx.appcompat.app.AlertController$d r1 = new androidx.appcompat.app.AlertController$d
                java.lang.CharSequence[] r4 = r2.l
                r5 = 16908308(0x1020014, float:2.3877285E-38)
                r1.<init>(r3, r11, r5, r4)
            L94:
                r7.f29306x = r1
                int r11 = r2.f29329s
                r7.f29307y = r11
                android.content.DialogInterface$OnClickListener r11 = r2.f29324n
                if (r11 == 0) goto La7
                androidx.appcompat.app.b r11 = new androidx.appcompat.app.b
                r11.<init>(r2, r7)
                r6.setOnItemClickListener(r11)
                goto Lb3
            La7:
                W4.d$a r11 = r2.f29330t
                if (r11 == 0) goto Lb3
                androidx.appcompat.app.c r11 = new androidx.appcompat.app.c
                r11.<init>(r2, r6, r7)
                r6.setOnItemClickListener(r11)
            Lb3:
                boolean r11 = r2.f29328r
                if (r11 == 0) goto Lbb
                r6.setChoiceMode(r9)
                goto Lc3
            Lbb:
                boolean r11 = r2.f29327q
                if (r11 == 0) goto Lc3
                r11 = 2
                r6.setChoiceMode(r11)
            Lc3:
                r7.f29290f = r6
            Lc5:
                android.view.View r11 = r2.f29325o
                if (r11 == 0) goto Lcd
                r7.f29291g = r11
                r7.f29292h = r8
            Lcd:
                r0.setCancelable(r9)
                r0.setCanceledOnTouchOutside(r9)
                r0.setOnCancelListener(r10)
                r0.setOnDismissListener(r10)
                androidx.appcompat.view.menu.g r11 = r2.f29322k
                if (r11 == 0) goto Le0
                r0.setOnKeyListener(r11)
            Le0:
                return r0
        }

        public final androidx.appcompat.app.d d() {
                r0 = this;
                androidx.appcompat.app.d r0 = r0.create()
                r0.show()
                return r0
        }

        public android.content.Context getContext() {
                r0 = this;
                androidx.appcompat.app.AlertController$b r0 = r0.f29340a
                android.view.ContextThemeWrapper r0 = r0.f29312a
                return r0
        }

        public androidx.appcompat.app.d.a setNegativeButton(int r3, android.content.DialogInterface.OnClickListener r4) {
                r2 = this;
                androidx.appcompat.app.AlertController$b r0 = r2.f29340a
                android.view.ContextThemeWrapper r1 = r0.f29312a
                java.lang.CharSequence r3 = r1.getText(r3)
                r0.f29320i = r3
                r0.f29321j = r4
                return r2
        }

        public androidx.appcompat.app.d.a setPositiveButton(int r3, android.content.DialogInterface.OnClickListener r4) {
                r2 = this;
                androidx.appcompat.app.AlertController$b r0 = r2.f29340a
                android.view.ContextThemeWrapper r1 = r0.f29312a
                java.lang.CharSequence r3 = r1.getText(r3)
                r0.f29318g = r3
                r0.f29319h = r4
                return r2
        }

        public androidx.appcompat.app.d.a setTitle(java.lang.CharSequence r2) {
                r1 = this;
                androidx.appcompat.app.AlertController$b r0 = r1.f29340a
                r0.f29315d = r2
                return r1
        }

        public androidx.appcompat.app.d.a setView(android.view.View r2) {
                r1 = this;
                androidx.appcompat.app.AlertController$b r0 = r1.f29340a
                r0.f29325o = r2
                return r1
        }
    }

    public d(android.view.ContextThemeWrapper r2, int r3) {
            r1 = this;
            int r3 = e(r2, r3)
            r1.<init>(r2, r3)
            androidx.appcompat.app.AlertController r2 = new androidx.appcompat.app.AlertController
            android.content.Context r3 = r1.getContext()
            android.view.Window r0 = r1.getWindow()
            r2.<init>(r3, r1, r0)
            r1.f29339f = r2
            return
    }

    public static int e(android.content.Context r2, int r3) {
            int r0 = r3 >>> 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 1
            if (r0 < r1) goto L8
            return r3
        L8:
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            android.content.res.Resources$Theme r2 = r2.getTheme()
            r0 = 2130968629(0x7f040035, float:1.7545917E38)
            r2.resolveAttribute(r0, r3, r1)
            int r2 = r3.resourceId
            return r2
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public void onCreate(android.os.Bundle r19) {
            r18 = this;
            super.onCreate(r19)
            r2 = r18
            androidx.appcompat.app.AlertController r2 = r2.f29339f
            androidx.appcompat.app.d r3 = r2.f29286b
            int r4 = r2.f29308z
            r3.setContentView(r4)
            android.view.Window r3 = r2.f29287c
            r4 = 2131364000(0x7f0a08a0, float:1.8347825E38)
            android.view.View r4 = r3.findViewById(r4)
            r5 = 2131364602(0x7f0a0afa, float:1.8349046E38)
            android.view.View r6 = r4.findViewById(r5)
            r7 = 2131362478(0x7f0a02ae, float:1.8344738E38)
            android.view.View r8 = r4.findViewById(r7)
            r9 = 2131362198(0x7f0a0196, float:1.834417E38)
            android.view.View r10 = r4.findViewById(r9)
            r11 = 2131362514(0x7f0a02d2, float:1.834481E38)
            android.view.View r4 = r4.findViewById(r11)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            android.view.View r11 = r2.f29291g
            if (r11 == 0) goto L3a
            goto L3b
        L3a:
            r11 = 0
        L3b:
            r13 = 1
            r14 = 0
            if (r11 == 0) goto L41
            r15 = r13
            goto L42
        L41:
            r15 = r14
        L42:
            if (r15 == 0) goto L4a
            boolean r16 = androidx.appcompat.app.AlertController.a(r11)
            if (r16 != 0) goto L4f
        L4a:
            r12 = 131072(0x20000, float:1.83671E-40)
            r3.setFlags(r12, r12)
        L4f:
            r12 = -1
            r16 = 4
            r0 = 8
            if (r15 == 0) goto L7e
            r15 = 2131362512(0x7f0a02d0, float:1.8344807E38)
            android.view.View r15 = r3.findViewById(r15)
            android.widget.FrameLayout r15 = (android.widget.FrameLayout) r15
            r17 = 2
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r1.<init>(r12, r12)
            r15.addView(r11, r1)
            boolean r1 = r2.f29292h
            if (r1 == 0) goto L70
            r15.setPadding(r14, r14, r14, r14)
        L70:
            androidx.appcompat.app.AlertController$RecycleListView r1 = r2.f29290f
            if (r1 == 0) goto L83
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r1 = (androidx.appcompat.widget.LinearLayoutCompat.a) r1
            r11 = 0
            r1.weight = r11
            goto L83
        L7e:
            r17 = 2
            r4.setVisibility(r0)
        L83:
            android.view.View r1 = r4.findViewById(r5)
            android.view.View r5 = r4.findViewById(r7)
            android.view.View r7 = r4.findViewById(r9)
            android.view.ViewGroup r1 = androidx.appcompat.app.AlertController.b(r1, r6)
            android.view.ViewGroup r5 = androidx.appcompat.app.AlertController.b(r5, r8)
            android.view.ViewGroup r6 = androidx.appcompat.app.AlertController.b(r7, r10)
            r7 = 2131364203(0x7f0a096b, float:1.8348236E38)
            android.view.View r7 = r3.findViewById(r7)
            androidx.core.widget.NestedScrollView r7 = (androidx.core.widget.NestedScrollView) r7
            r2.f29301r = r7
            r7.setFocusable(r14)
            androidx.core.widget.NestedScrollView r7 = r2.f29301r
            r7.setNestedScrollingEnabled(r14)
            r7 = 16908299(0x102000b, float:2.387726E-38)
            android.view.View r7 = r5.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r2.f29305v = r7
            if (r7 != 0) goto Lbc
            goto Lf1
        Lbc:
            java.lang.CharSequence r8 = r2.f29289e
            if (r8 == 0) goto Lc4
            r7.setText(r8)
            goto Lf1
        Lc4:
            r7.setVisibility(r0)
            androidx.core.widget.NestedScrollView r7 = r2.f29301r
            android.widget.TextView r8 = r2.f29305v
            r7.removeView(r8)
            androidx.appcompat.app.AlertController$RecycleListView r7 = r2.f29290f
            if (r7 == 0) goto Lee
            androidx.core.widget.NestedScrollView r7 = r2.f29301r
            android.view.ViewParent r7 = r7.getParent()
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            androidx.core.widget.NestedScrollView r8 = r2.f29301r
            int r8 = r7.indexOfChild(r8)
            r7.removeViewAt(r8)
            androidx.appcompat.app.AlertController$RecycleListView r9 = r2.f29290f
            android.view.ViewGroup$LayoutParams r10 = new android.view.ViewGroup$LayoutParams
            r10.<init>(r12, r12)
            r7.addView(r9, r8, r10)
            goto Lf1
        Lee:
            r5.setVisibility(r0)
        Lf1:
            r7 = 16908313(0x1020019, float:2.38773E-38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.Button r7 = (android.widget.Button) r7
            r2.f29293i = r7
            androidx.appcompat.app.AlertController$a r8 = r2.f29284G
            r7.setOnClickListener(r8)
            java.lang.CharSequence r7 = r2.f29294j
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L110
            android.widget.Button r7 = r2.f29293i
            r7.setVisibility(r0)
            r7 = r14
            goto L11d
        L110:
            android.widget.Button r7 = r2.f29293i
            java.lang.CharSequence r9 = r2.f29294j
            r7.setText(r9)
            android.widget.Button r7 = r2.f29293i
            r7.setVisibility(r14)
            r7 = r13
        L11d:
            r9 = 16908314(0x102001a, float:2.3877302E-38)
            android.view.View r9 = r6.findViewById(r9)
            android.widget.Button r9 = (android.widget.Button) r9
            r2.l = r9
            r9.setOnClickListener(r8)
            java.lang.CharSequence r9 = r2.f29296m
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 == 0) goto L139
            android.widget.Button r9 = r2.l
            r9.setVisibility(r0)
            goto L147
        L139:
            android.widget.Button r9 = r2.l
            java.lang.CharSequence r10 = r2.f29296m
            r9.setText(r10)
            android.widget.Button r9 = r2.l
            r9.setVisibility(r14)
            r7 = r7 | 2
        L147:
            r9 = 16908315(0x102001b, float:2.3877305E-38)
            android.view.View r9 = r6.findViewById(r9)
            android.widget.Button r9 = (android.widget.Button) r9
            r2.f29298o = r9
            r9.setOnClickListener(r8)
            java.lang.CharSequence r8 = r2.f29299p
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 == 0) goto L163
            android.widget.Button r8 = r2.f29298o
            r8.setVisibility(r0)
            goto L171
        L163:
            android.widget.Button r8 = r2.f29298o
            java.lang.CharSequence r9 = r2.f29299p
            r8.setText(r9)
            android.widget.Button r8 = r2.f29298o
            r8.setVisibility(r14)
            r7 = r7 | 4
        L171:
            android.util.TypedValue r8 = new android.util.TypedValue
            r8.<init>()
            android.content.Context r9 = r2.f29285a
            android.content.res.Resources$Theme r9 = r9.getTheme()
            r10 = 2130968627(0x7f040033, float:1.7545913E38)
            r9.resolveAttribute(r10, r8, r13)
            int r8 = r8.data
            if (r8 == 0) goto L199
            r8 = 1056964608(0x3f000000, float:0.5)
            if (r7 != r13) goto L19c
            android.widget.Button r9 = r2.f29293i
            android.view.ViewGroup$LayoutParams r10 = r9.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r10 = (android.widget.LinearLayout.LayoutParams) r10
            r10.gravity = r13
            r10.weight = r8
            r9.setLayoutParams(r10)
        L199:
            r9 = r17
            goto L1c3
        L19c:
            r9 = r17
            if (r7 != r9) goto L1b0
            android.widget.Button r10 = r2.l
            android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r11 = (android.widget.LinearLayout.LayoutParams) r11
            r11.gravity = r13
            r11.weight = r8
            r10.setLayoutParams(r11)
            goto L1c3
        L1b0:
            r10 = r16
            if (r7 != r10) goto L1c3
            android.widget.Button r10 = r2.f29298o
            android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r11 = (android.widget.LinearLayout.LayoutParams) r11
            r11.gravity = r13
            r11.weight = r8
            r10.setLayoutParams(r11)
        L1c3:
            if (r7 == 0) goto L1c6
            goto L1c9
        L1c6:
            r6.setVisibility(r0)
        L1c9:
            android.view.View r7 = r2.w
            r8 = 2131364583(0x7f0a0ae7, float:1.8349007E38)
            if (r7 == 0) goto L1e3
            android.view.ViewGroup$LayoutParams r7 = new android.view.ViewGroup$LayoutParams
            r10 = -2
            r7.<init>(r12, r10)
            android.view.View r10 = r2.w
            r1.addView(r10, r14, r7)
            android.view.View r7 = r3.findViewById(r8)
            r7.setVisibility(r0)
            goto L246
        L1e3:
            r7 = 16908294(0x1020006, float:2.3877246E-38)
            android.view.View r7 = r3.findViewById(r7)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r2.f29303t = r7
            java.lang.CharSequence r7 = r2.f29288d
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto L237
            boolean r7 = r2.f29282E
            if (r7 == 0) goto L237
            r7 = 2131361977(0x7f0a00b9, float:1.8343722E38)
            android.view.View r7 = r3.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r2.f29304u = r7
            java.lang.CharSequence r8 = r2.f29288d
            r7.setText(r8)
            android.graphics.drawable.Drawable r7 = r2.f29302s
            if (r7 == 0) goto L214
            android.widget.ImageView r8 = r2.f29303t
            r8.setImageDrawable(r7)
            goto L246
        L214:
            android.widget.TextView r7 = r2.f29304u
            android.widget.ImageView r8 = r2.f29303t
            int r8 = r8.getPaddingLeft()
            android.widget.ImageView r10 = r2.f29303t
            int r10 = r10.getPaddingTop()
            android.widget.ImageView r11 = r2.f29303t
            int r11 = r11.getPaddingRight()
            android.widget.ImageView r15 = r2.f29303t
            int r15 = r15.getPaddingBottom()
            r7.setPadding(r8, r10, r11, r15)
            android.widget.ImageView r7 = r2.f29303t
            r7.setVisibility(r0)
            goto L246
        L237:
            android.view.View r7 = r3.findViewById(r8)
            r7.setVisibility(r0)
            android.widget.ImageView r7 = r2.f29303t
            r7.setVisibility(r0)
            r1.setVisibility(r0)
        L246:
            int r4 = r4.getVisibility()
            if (r4 == r0) goto L24e
            r4 = r13
            goto L24f
        L24e:
            r4 = r14
        L24f:
            if (r1 == 0) goto L259
            int r7 = r1.getVisibility()
            if (r7 == r0) goto L259
            r7 = r13
            goto L25a
        L259:
            r7 = r14
        L25a:
            int r6 = r6.getVisibility()
            if (r6 == r0) goto L262
            r0 = r13
            goto L263
        L262:
            r0 = r14
        L263:
            if (r0 != 0) goto L271
            r6 = 2131364532(0x7f0a0ab4, float:1.8348904E38)
            android.view.View r6 = r5.findViewById(r6)
            if (r6 == 0) goto L271
            r6.setVisibility(r14)
        L271:
            if (r7 == 0) goto L292
            androidx.core.widget.NestedScrollView r6 = r2.f29301r
            if (r6 == 0) goto L27a
            r6.setClipToPadding(r13)
        L27a:
            java.lang.CharSequence r6 = r2.f29289e
            if (r6 != 0) goto L285
            androidx.appcompat.app.AlertController$RecycleListView r6 = r2.f29290f
            if (r6 == 0) goto L283
            goto L285
        L283:
            r1 = 0
            goto L28c
        L285:
            r6 = 2131364570(0x7f0a0ada, float:1.834898E38)
            android.view.View r1 = r1.findViewById(r6)
        L28c:
            if (r1 == 0) goto L29e
            r1.setVisibility(r14)
            goto L29e
        L292:
            r1 = 2131364533(0x7f0a0ab5, float:1.8348906E38)
            android.view.View r1 = r5.findViewById(r1)
            if (r1 == 0) goto L29e
            r1.setVisibility(r14)
        L29e:
            androidx.appcompat.app.AlertController$RecycleListView r1 = r2.f29290f
            if (r1 == 0) goto L2c3
            if (r0 == 0) goto L2a6
            if (r7 != 0) goto L2c3
        L2a6:
            int r6 = r1.getPaddingLeft()
            if (r7 == 0) goto L2b1
            int r8 = r1.getPaddingTop()
            goto L2b3
        L2b1:
            int r8 = r1.f29309a
        L2b3:
            int r10 = r1.getPaddingRight()
            if (r0 == 0) goto L2be
            int r11 = r1.getPaddingBottom()
            goto L2c0
        L2be:
            int r11 = r1.f29310b
        L2c0:
            r1.setPadding(r6, r8, r10, r11)
        L2c3:
            if (r4 != 0) goto L2f1
            androidx.appcompat.app.AlertController$RecycleListView r1 = r2.f29290f
            if (r1 == 0) goto L2ca
            goto L2cc
        L2ca:
            androidx.core.widget.NestedScrollView r1 = r2.f29301r
        L2cc:
            if (r1 == 0) goto L2f1
            if (r0 == 0) goto L2d1
            r14 = r9
        L2d1:
            r0 = r7 | r14
            r4 = 2131364202(0x7f0a096a, float:1.8348234E38)
            android.view.View r4 = r3.findViewById(r4)
            r6 = 2131364201(0x7f0a0969, float:1.8348232E38)
            android.view.View r3 = r3.findViewById(r6)
            java.util.WeakHashMap<android.view.View, x2.Q> r6 = p468x2.E.f82782a
            r6 = 3
            x2.E.e.b(r1, r0, r6)
            if (r4 == 0) goto L2ec
            r5.removeView(r4)
        L2ec:
            if (r3 == 0) goto L2f1
            r5.removeView(r3)
        L2f1:
            androidx.appcompat.app.AlertController$RecycleListView r0 = r2.f29290f
            if (r0 == 0) goto L306
            android.widget.ListAdapter r1 = r2.f29306x
            if (r1 == 0) goto L306
            r0.setAdapter(r1)
            int r1 = r2.f29307y
            if (r1 <= r12) goto L306
            r0.setItemChecked(r1, r13)
            r0.setSelection(r1)
        L306:
            return
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, android.view.KeyEvent r3) {
            r1 = this;
            androidx.appcompat.app.AlertController r0 = r1.f29339f
            androidx.core.widget.NestedScrollView r0 = r0.f29301r
            if (r0 == 0) goto Le
            boolean r0 = r0.c(r3)
            if (r0 == 0) goto Le
            r1 = 1
            return r1
        Le:
            boolean r1 = super.onKeyDown(r2, r3)
            return r1
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r2, android.view.KeyEvent r3) {
            r1 = this;
            androidx.appcompat.app.AlertController r0 = r1.f29339f
            androidx.core.widget.NestedScrollView r0 = r0.f29301r
            if (r0 == 0) goto Le
            boolean r0 = r0.c(r3)
            if (r0 == 0) goto Le
            r1 = 1
            return r1
        Le:
            boolean r1 = super.onKeyUp(r2, r3)
            return r1
    }

    @Override // p212k.r, android.app.Dialog
    public final void setTitle(java.lang.CharSequence r1) {
            r0 = this;
            super.setTitle(r1)
            androidx.appcompat.app.AlertController r0 = r0.f29339f
            r0.f29288d = r1
            android.widget.TextView r0 = r0.f29304u
            if (r0 == 0) goto Le
            r0.setText(r1)
        Le:
            return
    }
}
