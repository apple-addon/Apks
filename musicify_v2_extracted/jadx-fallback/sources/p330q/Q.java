package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends E2.c implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ int f68755Z = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.util.WeakHashMap<java.lang.String, android.graphics.drawable.Drawable.ConstantState> f68756H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f68757L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f68758M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public android.content.res.ColorStateList f68759Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f68760T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f68761U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f68762V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f68763W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f68764X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f68765Y;
    public final androidx.appcompat.widget.SearchView l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final android.app.SearchableInfo f68766x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final android.content.Context f68767y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.widget.TextView f68768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.widget.TextView f68769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.widget.ImageView f68770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.widget.ImageView f68771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.widget.ImageView f68772e;

        public a(android.view.View r2) {
                r1 = this;
                r1.<init>()
                r0 = 16908308(0x1020014, float:2.3877285E-38)
                android.view.View r0 = r2.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                r1.f68768a = r0
                r0 = 16908309(0x1020015, float:2.3877288E-38)
                android.view.View r0 = r2.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                r1.f68769b = r0
                r0 = 16908295(0x1020007, float:2.387725E-38)
                android.view.View r0 = r2.findViewById(r0)
                android.widget.ImageView r0 = (android.widget.ImageView) r0
                r1.f68770c = r0
                r0 = 16908296(0x1020008, float:2.3877251E-38)
                android.view.View r0 = r2.findViewById(r0)
                android.widget.ImageView r0 = (android.widget.ImageView) r0
                r1.f68771d = r0
                r0 = 2131362616(0x7f0a0338, float:1.8345018E38)
                android.view.View r2 = r2.findViewById(r0)
                android.widget.ImageView r2 = (android.widget.ImageView) r2
                r1.f68772e = r2
                return
        }
    }

    public Q(android.content.Context r5, androidx.appcompat.widget.SearchView r6, android.app.SearchableInfo r7, java.util.WeakHashMap<java.lang.String, android.graphics.drawable.Drawable.ConstantState> r8) {
            r4 = this;
            int r0 = r6.getSuggestionRowLayout()
            r4.<init>()
            r1 = 1
            r4.f3163b = r1
            r2 = 0
            r4.f3164c = r2
            r2 = 0
            r4.f3162a = r2
            r2 = -1
            r4.f3165d = r2
            E2.a$a r3 = new E2.a$a
            r3.<init>(r4)
            r4.f3166e = r3
            E2.a$b r3 = new E2.a$b
            r3.<init>(r4)
            r4.f3167f = r3
            r4.f3173j = r0
            r4.f3172h = r0
            java.lang.String r0 = "layout_inflater"
            java.lang.Object r0 = r5.getSystemService(r0)
            android.view.LayoutInflater r0 = (android.view.LayoutInflater) r0
            r4.f3174k = r0
            r4.f68758M = r1
            r4.f68760T = r2
            r4.f68761U = r2
            r4.f68762V = r2
            r4.f68763W = r2
            r4.f68764X = r2
            r4.f68765Y = r2
            r4.l = r6
            r4.f68766x = r7
            int r6 = r6.getSuggestionCommitIconResId()
            r4.f68757L = r6
            r4.f68767y = r5
            r4.f68756H = r8
            return
    }

    public static java.lang.String i(android.database.Cursor r2, int r3) {
            r0 = -1
            r1 = 0
            if (r3 != r0) goto L5
            return r1
        L5:
            java.lang.String r2 = r2.getString(r3)     // Catch: java.lang.Exception -> La
            return r2
        La:
            return r1
    }

    @Override // E2.a
    public final void b(android.view.View r21, android.database.Cursor r22) {
            r20 = this;
            r1 = r20
            r2 = r22
            java.lang.Object r0 = r21.getTag()
            r3 = r0
            q.Q$a r3 = (q.Q.a) r3
            int r0 = r1.f68765Y
            r4 = 0
            r5 = -1
            if (r0 == r5) goto L17
            int r0 = r2.getInt(r0)
            r6 = r0
            goto L18
        L17:
            r6 = r4
        L18:
            android.widget.TextView r7 = r3.f68768a
            r8 = 8
            if (r7 == 0) goto L34
            int r0 = r1.f68760T
            java.lang.String r0 = i(r2, r0)
            r7.setText(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L31
            r7.setVisibility(r8)
            goto L34
        L31:
            r7.setVisibility(r4)
        L34:
            r9 = 1
            r10 = 2
            android.content.Context r11 = r1.f68767y
            android.widget.TextView r0 = r3.f68769b
            if (r0 == 0) goto Laf
            int r12 = r1.f68762V
            java.lang.String r12 = i(r2, r12)
            if (r12 == 0) goto L82
            android.content.res.ColorStateList r13 = r1.f68759Q
            if (r13 != 0) goto L63
            android.util.TypedValue r13 = new android.util.TypedValue
            r13.<init>()
            android.content.res.Resources$Theme r14 = r11.getTheme()
            r15 = 2130970029(0x7f0405ad, float:1.7548757E38)
            r14.resolveAttribute(r15, r13, r9)
            android.content.res.Resources r14 = r11.getResources()
            int r13 = r13.resourceId
            android.content.res.ColorStateList r13 = r14.getColorStateList(r13)
            r1.f68759Q = r13
        L63:
            android.text.SpannableString r13 = new android.text.SpannableString
            r13.<init>(r12)
            android.text.style.TextAppearanceSpan r14 = new android.text.style.TextAppearanceSpan
            android.content.res.ColorStateList r15 = r1.f68759Q
            r18 = r15
            r15 = 0
            r19 = 0
            r16 = 0
            r17 = 0
            r14.<init>(r15, r16, r17, r18, r19)
            int r12 = r12.length()
            r15 = 33
            r13.setSpan(r14, r4, r12, r15)
            goto L88
        L82:
            int r12 = r1.f68761U
            java.lang.String r13 = i(r2, r12)
        L88:
            boolean r12 = android.text.TextUtils.isEmpty(r13)
            if (r12 == 0) goto L97
            if (r7 == 0) goto L9f
            r7.setSingleLine(r4)
            r7.setMaxLines(r10)
            goto L9f
        L97:
            if (r7 == 0) goto L9f
            r7.setSingleLine(r9)
            r7.setMaxLines(r9)
        L9f:
            r0.setText(r13)
            boolean r12 = android.text.TextUtils.isEmpty(r13)
            if (r12 == 0) goto Lac
            r0.setVisibility(r8)
            goto Laf
        Lac:
            r0.setVisibility(r4)
        Laf:
            android.widget.ImageView r13 = r3.f68770c
            if (r13 == 0) goto L13c
            int r0 = r1.f68763W
            if (r0 != r5) goto Lba
            r0 = 0
            goto L129
        Lba:
            java.lang.String r0 = r2.getString(r0)
            android.graphics.drawable.Drawable r0 = r1.g(r0)
            if (r0 == 0) goto Lc5
            goto L129
        Lc5:
            android.app.SearchableInfo r0 = r1.f68766x
            android.content.ComponentName r0 = r0.getSearchActivity()
            java.lang.String r14 = r0.flattenToShortString()
            java.util.WeakHashMap<java.lang.String, android.graphics.drawable.Drawable$ConstantState> r15 = r1.f68756H
            boolean r16 = r15.containsKey(r14)
            if (r16 == 0) goto Lea
            java.lang.Object r0 = r15.get(r14)
            android.graphics.drawable.Drawable$ConstantState r0 = (android.graphics.drawable.Drawable.ConstantState) r0
            if (r0 != 0) goto Le1
            r0 = 0
            goto L11e
        Le1:
            android.content.res.Resources r14 = r11.getResources()
            android.graphics.drawable.Drawable r0 = r0.newDrawable(r14)
            goto L11e
        Lea:
            android.content.pm.PackageManager r12 = r11.getPackageManager()
            r10 = 128(0x80, float:1.8E-43)
            android.content.pm.ActivityInfo r10 = r12.getActivityInfo(r0, r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10e
            int r8 = r10.getIconResource()
            if (r8 != 0) goto Lfc
        Lfa:
            r0 = 0
            goto L113
        Lfc:
            java.lang.String r5 = r0.getPackageName()
            android.content.pm.ApplicationInfo r10 = r10.applicationInfo
            android.graphics.drawable.Drawable r5 = r12.getDrawable(r5, r8, r10)
            if (r5 != 0) goto L10c
            r0.flattenToShortString()
            goto Lfa
        L10c:
            r0 = r5
            goto L113
        L10e:
            r0 = move-exception
            r0.toString()
            goto Lfa
        L113:
            if (r0 != 0) goto L117
            r5 = 0
            goto L11b
        L117:
            android.graphics.drawable.Drawable$ConstantState r5 = r0.getConstantState()
        L11b:
            r15.put(r14, r5)
        L11e:
            if (r0 == 0) goto L121
            goto L129
        L121:
            android.content.pm.PackageManager r0 = r11.getPackageManager()
            android.graphics.drawable.Drawable r0 = r0.getDefaultActivityIcon()
        L129:
            r13.setImageDrawable(r0)
            if (r0 != 0) goto L133
            r0 = 4
            r13.setVisibility(r0)
            goto L13c
        L133:
            r13.setVisibility(r4)
            r0.setVisible(r4, r4)
            r0.setVisible(r9, r4)
        L13c:
            android.widget.ImageView r0 = r3.f68771d
            if (r0 == 0) goto L163
            int r5 = r1.f68764X
            r8 = -1
            if (r5 != r8) goto L147
            r12 = 0
            goto L14f
        L147:
            java.lang.String r2 = r2.getString(r5)
            android.graphics.drawable.Drawable r12 = r1.g(r2)
        L14f:
            r0.setImageDrawable(r12)
            if (r12 != 0) goto L15a
            r2 = 8
            r0.setVisibility(r2)
            goto L163
        L15a:
            r0.setVisibility(r4)
            r12.setVisible(r4, r4)
            r12.setVisible(r9, r4)
        L163:
            int r0 = r1.f68758M
            android.widget.ImageView r2 = r3.f68772e
            r3 = 2
            if (r0 == r3) goto L177
            if (r0 != r9) goto L171
            r0 = r6 & 1
            if (r0 == 0) goto L171
            goto L177
        L171:
            r1 = 8
            r2.setVisibility(r1)
            goto L184
        L177:
            r2.setVisibility(r4)
            java.lang.CharSequence r0 = r7.getText()
            r2.setTag(r0)
            r2.setOnClickListener(r1)
        L184:
            return
    }

    @Override // E2.a
    public final void c(android.database.Cursor r2) {
            r1 = this;
            super.c(r2)     // Catch: java.lang.Exception -> L35
            if (r2 == 0) goto L35
            java.lang.String r0 = "suggest_text_1"
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Exception -> L35
            r1.f68760T = r0     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "suggest_text_2"
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Exception -> L35
            r1.f68761U = r0     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "suggest_text_2_url"
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Exception -> L35
            r1.f68762V = r0     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "suggest_icon_1"
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Exception -> L35
            r1.f68763W = r0     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "suggest_icon_2"
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Exception -> L35
            r1.f68764X = r0     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "suggest_flags"
            int r2 = r2.getColumnIndex(r0)     // Catch: java.lang.Exception -> L35
            r1.f68765Y = r2     // Catch: java.lang.Exception -> L35
        L35:
            return
    }

    @Override // E2.a
    public final java.lang.String d(android.database.Cursor r2) {
            r1 = this;
            if (r2 != 0) goto L3
            goto L38
        L3:
            java.lang.String r0 = "suggest_intent_query"
            int r0 = r2.getColumnIndex(r0)
            java.lang.String r0 = i(r2, r0)
            if (r0 == 0) goto L10
            return r0
        L10:
            android.app.SearchableInfo r1 = r1.f68766x
            boolean r0 = r1.shouldRewriteQueryFromData()
            if (r0 == 0) goto L25
            java.lang.String r0 = "suggest_intent_data"
            int r0 = r2.getColumnIndex(r0)
            java.lang.String r0 = i(r2, r0)
            if (r0 == 0) goto L25
            return r0
        L25:
            boolean r1 = r1.shouldRewriteQueryFromText()
            if (r1 == 0) goto L38
            java.lang.String r1 = "suggest_text_1"
            int r1 = r2.getColumnIndex(r1)
            java.lang.String r1 = i(r2, r1)
            if (r1 == 0) goto L38
            return r1
        L38:
            r1 = 0
            return r1
    }

    @Override // E2.a
    public final android.view.View e(android.view.ViewGroup r4) {
            r3 = this;
            android.view.LayoutInflater r0 = r3.f3174k
            int r1 = r3.f3172h
            r2 = 0
            android.view.View r4 = r0.inflate(r1, r4, r2)
            q.Q$a r0 = new q.Q$a
            r0.<init>(r4)
            r4.setTag(r0)
            r0 = 2131362616(0x7f0a0338, float:1.8345018E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            int r3 = r3.f68757L
            r0.setImageResource(r3)
            return r4
    }

    public final android.graphics.drawable.Drawable f(android.net.Uri r7) throws java.io.FileNotFoundException {
            r6 = this;
            java.lang.String r0 = r7.getAuthority()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L83
            android.content.Context r6 = r6.f68767y     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            android.content.res.Resources r6 = r6.getResourcesForApplication(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77
            java.util.List r1 = r7.getPathSegments()
            if (r1 == 0) goto L6b
            int r2 = r1.size()
            r3 = 0
            r4 = 1
            if (r2 != r4) goto L39
            java.lang.Object r0 = r1.get(r3)     // Catch: java.lang.NumberFormatException -> L2d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L2d
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L2d
            goto L4c
        L2d:
            java.io.FileNotFoundException r6 = new java.io.FileNotFoundException
            java.lang.String r0 = "Single path segment is not a resource ID: "
            java.lang.String r7 = J3.C.e(r7, r0)
            r6.<init>(r7)
            throw r6
        L39:
            r5 = 2
            if (r2 != r5) goto L5f
            java.lang.Object r2 = r1.get(r4)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            int r0 = r6.getIdentifier(r2, r1, r0)
        L4c:
            if (r0 == 0) goto L53
            android.graphics.drawable.Drawable r6 = r6.getDrawable(r0)
            return r6
        L53:
            java.io.FileNotFoundException r6 = new java.io.FileNotFoundException
            java.lang.String r0 = "No resource found for: "
            java.lang.String r7 = J3.C.e(r7, r0)
            r6.<init>(r7)
            throw r6
        L5f:
            java.io.FileNotFoundException r6 = new java.io.FileNotFoundException
            java.lang.String r0 = "More than two path segments: "
            java.lang.String r7 = J3.C.e(r7, r0)
            r6.<init>(r7)
            throw r6
        L6b:
            java.io.FileNotFoundException r6 = new java.io.FileNotFoundException
            java.lang.String r0 = "No path: "
            java.lang.String r7 = J3.C.e(r7, r0)
            r6.<init>(r7)
            throw r6
        L77:
            java.io.FileNotFoundException r6 = new java.io.FileNotFoundException
            java.lang.String r0 = "No package found for authority: "
            java.lang.String r7 = J3.C.e(r7, r0)
            r6.<init>(r7)
            throw r6
        L83:
            java.io.FileNotFoundException r6 = new java.io.FileNotFoundException
            java.lang.String r0 = "No authority: "
            java.lang.String r7 = J3.C.e(r7, r0)
            r6.<init>(r7)
            throw r6
    }

    public final android.graphics.drawable.Drawable g(java.lang.String r9) {
            r8 = this;
            java.util.WeakHashMap<java.lang.String, android.graphics.drawable.Drawable$ConstantState> r0 = r8.f68756H
            android.content.Context r1 = r8.f68767y
            java.lang.String r2 = "android.resource://"
            r3 = 0
            if (r9 == 0) goto Ld3
            boolean r4 = r9.isEmpty()
            if (r4 != 0) goto Ld3
            java.lang.String r4 = "0"
            boolean r4 = r4.equals(r9)
            if (r4 == 0) goto L19
            goto Ld3
        L19:
            int r4 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            r5.<init>(r2)     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            java.lang.String r2 = r1.getPackageName()     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            r5.append(r2)     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            java.lang.String r2 = "/"
            r5.append(r2)     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            r5.append(r4)     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            java.lang.String r2 = r5.toString()     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            java.lang.Object r5 = r0.get(r2)     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            android.graphics.drawable.Drawable$ConstantState r5 = (android.graphics.drawable.Drawable.ConstantState) r5     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            if (r5 != 0) goto L3f
            r5 = r3
            goto L43
        L3f:
            android.graphics.drawable.Drawable r5 = r5.newDrawable()     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
        L43:
            if (r5 == 0) goto L46
            return r5
        L46:
            android.graphics.drawable.Drawable r4 = r1.getDrawable(r4)     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            if (r4 == 0) goto L53
            android.graphics.drawable.Drawable$ConstantState r5 = r4.getConstantState()     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
            r0.put(r2, r5)     // Catch: java.lang.NumberFormatException -> L54 android.content.res.Resources.NotFoundException -> Ld3
        L53:
            return r4
        L54:
            java.lang.Object r2 = r0.get(r9)
            android.graphics.drawable.Drawable$ConstantState r2 = (android.graphics.drawable.Drawable.ConstantState) r2
            if (r2 != 0) goto L5e
            r2 = r3
            goto L62
        L5e:
            android.graphics.drawable.Drawable r2 = r2.newDrawable()
        L62:
            if (r2 == 0) goto L65
            return r2
        L65:
            android.net.Uri r2 = android.net.Uri.parse(r9)
            java.lang.String r4 = "Failed to open "
            java.lang.String r5 = "Resource does not exist: "
            java.lang.String r6 = r2.getScheme()     // Catch: java.io.FileNotFoundException -> L7e
            java.lang.String r7 = "android.resource"
            boolean r6 = r7.equals(r6)     // Catch: java.io.FileNotFoundException -> L7e
            if (r6 == 0) goto L92
            android.graphics.drawable.Drawable r3 = r8.f(r2)     // Catch: java.io.FileNotFoundException -> L7e android.content.res.Resources.NotFoundException -> L80
            goto Lca
        L7e:
            r8 = move-exception
            goto Lc4
        L80:
            java.io.FileNotFoundException r8 = new java.io.FileNotFoundException     // Catch: java.io.FileNotFoundException -> L7e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> L7e
            r1.<init>(r5)     // Catch: java.io.FileNotFoundException -> L7e
            r1.append(r2)     // Catch: java.io.FileNotFoundException -> L7e
            java.lang.String r1 = r1.toString()     // Catch: java.io.FileNotFoundException -> L7e
            r8.<init>(r1)     // Catch: java.io.FileNotFoundException -> L7e
            throw r8     // Catch: java.io.FileNotFoundException -> L7e
        L92:
            android.content.ContentResolver r8 = r1.getContentResolver()     // Catch: java.io.FileNotFoundException -> L7e
            java.io.InputStream r8 = r8.openInputStream(r2)     // Catch: java.io.FileNotFoundException -> L7e
            if (r8 == 0) goto Lb2
            android.graphics.drawable.Drawable r1 = android.graphics.drawable.Drawable.createFromStream(r8, r3)     // Catch: java.lang.Throwable -> La9
            r8.close()     // Catch: java.io.IOException -> La5
        La3:
            r3 = r1
            goto Lca
        La5:
            r2.toString()     // Catch: java.io.FileNotFoundException -> L7e
            goto La3
        La9:
            r1 = move-exception
            r8.close()     // Catch: java.io.IOException -> Lae
            goto Lb1
        Lae:
            r2.toString()     // Catch: java.io.FileNotFoundException -> L7e
        Lb1:
            throw r1     // Catch: java.io.FileNotFoundException -> L7e
        Lb2:
            java.io.FileNotFoundException r8 = new java.io.FileNotFoundException     // Catch: java.io.FileNotFoundException -> L7e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> L7e
            r1.<init>(r4)     // Catch: java.io.FileNotFoundException -> L7e
            r1.append(r2)     // Catch: java.io.FileNotFoundException -> L7e
            java.lang.String r1 = r1.toString()     // Catch: java.io.FileNotFoundException -> L7e
            r8.<init>(r1)     // Catch: java.io.FileNotFoundException -> L7e
            throw r8     // Catch: java.io.FileNotFoundException -> L7e
        Lc4:
            java.util.Objects.toString(r2)
            r8.getMessage()
        Lca:
            if (r3 == 0) goto Ld3
            android.graphics.drawable.Drawable$ConstantState r8 = r3.getConstantState()
            r0.put(r9, r8)
        Ld3:
            return r3
    }

    @Override // E2.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final android.view.View getDropDownView(int r2, android.view.View r3, android.view.ViewGroup r4) {
            r1 = this;
            android.view.View r1 = super.getDropDownView(r2, r3, r4)     // Catch: java.lang.RuntimeException -> L5
            return r1
        L5:
            r2 = move-exception
            int r3 = r1.f3173j
            r0 = 0
            android.view.LayoutInflater r1 = r1.f3174k
            android.view.View r1 = r1.inflate(r3, r4, r0)
            if (r1 == 0) goto L20
            java.lang.Object r3 = r1.getTag()
            q.Q$a r3 = (q.Q.a) r3
            android.widget.TextView r3 = r3.f68768a
            java.lang.String r2 = r2.toString()
            r3.setText(r2)
        L20:
            return r1
    }

    @Override // E2.a, android.widget.Adapter
    public final android.view.View getView(int r1, android.view.View r2, android.view.ViewGroup r3) {
            r0 = this;
            android.view.View r0 = super.getView(r1, r2, r3)     // Catch: java.lang.RuntimeException -> L5
            return r0
        L5:
            r1 = move-exception
            android.view.View r0 = r0.e(r3)
            java.lang.Object r2 = r0.getTag()
            q.Q$a r2 = (q.Q.a) r2
            android.widget.TextView r2 = r2.f68768a
            java.lang.String r1 = r1.toString()
            r2.setText(r1)
            return r0
    }

    public final android.database.Cursor h(android.app.SearchableInfo r10, java.lang.String r11) {
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L4
            goto La
        L4:
            java.lang.String r1 = r10.getSuggestAuthority()
            if (r1 != 0) goto Lb
        La:
            return r0
        Lb:
            android.net.Uri$Builder r2 = new android.net.Uri$Builder
            r2.<init>()
            java.lang.String r3 = "content"
            android.net.Uri$Builder r2 = r2.scheme(r3)
            android.net.Uri$Builder r1 = r2.authority(r1)
            java.lang.String r2 = ""
            android.net.Uri$Builder r1 = r1.query(r2)
            android.net.Uri$Builder r1 = r1.fragment(r2)
            java.lang.String r2 = r10.getSuggestPath()
            if (r2 == 0) goto L2d
            r1.appendEncodedPath(r2)
        L2d:
            java.lang.String r2 = "search_suggest_query"
            r1.appendPath(r2)
            java.lang.String r6 = r10.getSuggestSelection()
            if (r6 == 0) goto L40
            r10 = 1
            java.lang.String[] r0 = new java.lang.String[r10]
            r10 = 0
            r0[r10] = r11
        L3e:
            r7 = r0
            goto L44
        L40:
            r1.appendPath(r11)
            goto L3e
        L44:
            java.lang.String r10 = "limit"
            r11 = 50
            java.lang.String r11 = java.lang.String.valueOf(r11)
            r1.appendQueryParameter(r10, r11)
            android.net.Uri r4 = r1.build()
            android.content.Context r9 = r9.f68767y
            android.content.ContentResolver r3 = r9.getContentResolver()
            r5 = 0
            r8 = 0
            android.database.Cursor r9 = r3.query(r4, r5, r6, r7, r8)
            return r9
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
            r1 = this;
            super.notifyDataSetChanged()
            android.database.Cursor r1 = r1.f3164c
            if (r1 == 0) goto Lc
            android.os.Bundle r1 = r1.getExtras()
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 == 0) goto L14
            java.lang.String r0 = "in_progress"
            r1.getBoolean(r0)
        L14:
            return
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
            r1 = this;
            super.notifyDataSetInvalidated()
            android.database.Cursor r1 = r1.f3164c
            if (r1 == 0) goto Lc
            android.os.Bundle r1 = r1.getExtras()
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 == 0) goto L14
            java.lang.String r0 = "in_progress"
            r1.getBoolean(r0)
        L14:
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            java.lang.Object r2 = r2.getTag()
            boolean r0 = r2 instanceof java.lang.CharSequence
            if (r0 == 0) goto Lf
            androidx.appcompat.widget.SearchView r1 = r1.l
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.q(r2)
        Lf:
            return
    }
}
