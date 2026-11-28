package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends android.widget.LinearLayout implements androidx.appcompat.view.menu.k.a, android.widget.AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f29355H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f29356L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.view.LayoutInflater f29357M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f29358Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.view.menu.h f29359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.widget.ImageView f29360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.widget.RadioButton f29361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.widget.TextView f29362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.widget.CheckBox f29363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.widget.TextView f29364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.widget.ImageView f29365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.widget.ImageView f29366h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.widget.LinearLayout f29367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f29368k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final android.content.Context f29369x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29370y;

    public ListMenuItemView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969470(0x7f04037e, float:1.7547623E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public ListMenuItemView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5)
            android.content.Context r0 = r3.getContext()
            int[] r1 = p191j.a.f59961s
            q.X r5 = p330q.X.f(r0, r5, r1, r6)
            r6 = 5
            android.graphics.drawable.Drawable r6 = r5.b(r6)
            r3.f29368k = r6
            r6 = 1
            r0 = -1
            android.content.res.TypedArray r1 = r5.f68786b
            int r6 = r1.getResourceId(r6, r0)
            r3.l = r6
            r6 = 7
            r0 = 0
            boolean r6 = r1.getBoolean(r6, r0)
            r3.f29370y = r6
            r3.f29369x = r4
            r6 = 8
            android.graphics.drawable.Drawable r6 = r5.b(r6)
            r3.f29355H = r6
            android.content.res.Resources$Theme r4 = r4.getTheme()
            r6 = 16843049(0x1010129, float:2.369439E-38)
            int[] r6 = new int[]{r6}
            r1 = 2130969100(0x7f04020c, float:1.7546872E38)
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r2, r6, r1, r0)
            boolean r6 = r4.hasValue(r0)
            r3.f29356L = r6
            r5.g()
            r4.recycle()
            return
    }

    private android.view.LayoutInflater getInflater() {
            r1 = this;
            android.view.LayoutInflater r0 = r1.f29357M
            if (r0 != 0) goto Le
            android.content.Context r0 = r1.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1.f29357M = r0
        Le:
            android.view.LayoutInflater r1 = r1.f29357M
            return r1
    }

    private void setSubMenuArrowVisible(boolean r1) {
            r0 = this;
            android.widget.ImageView r0 = r0.f29365g
            if (r0 == 0) goto Ld
            if (r1 == 0) goto L8
            r1 = 0
            goto La
        L8:
            r1 = 8
        La:
            r0.setVisibility(r1)
        Ld:
            return
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(android.graphics.Rect r4) {
            r3 = this;
            android.widget.ImageView r0 = r3.f29366h
            if (r0 == 0) goto L23
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L23
            android.widget.ImageView r0 = r3.f29366h
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            int r1 = r4.top
            android.widget.ImageView r3 = r3.f29366h
            int r3 = r3.getHeight()
            int r2 = r0.topMargin
            int r3 = r3 + r2
            int r0 = r0.bottomMargin
            int r3 = r3 + r0
            int r3 = r3 + r1
            r4.top = r3
        L23:
            return
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(androidx.appcompat.view.menu.h r11) {
            r10 = this;
            r10.f29359a = r11
            boolean r0 = r11.isVisible()
            r1 = 8
            r2 = 0
            if (r0 == 0) goto Ld
            r0 = r2
            goto Le
        Ld:
            r0 = r1
        Le:
            r10.setVisibility(r0)
            java.lang.CharSequence r0 = r11.f29461e
            r10.setTitle(r0)
            boolean r0 = r11.isCheckable()
            r10.setCheckable(r0)
            androidx.appcompat.view.menu.f r0 = r11.f29469n
            boolean r0 = r0.o()
            r3 = 1
            if (r0 == 0) goto L37
            androidx.appcompat.view.menu.f r0 = r11.f29469n
            boolean r0 = r0.n()
            if (r0 == 0) goto L31
            char r0 = r11.f29466j
            goto L33
        L31:
            char r0 = r11.f29464h
        L33:
            if (r0 == 0) goto L37
            r0 = r3
            goto L38
        L37:
            r0 = r2
        L38:
            androidx.appcompat.view.menu.f r4 = r11.f29469n
            r4.n()
            if (r0 == 0) goto L5e
            androidx.appcompat.view.menu.h r0 = r10.f29359a
            androidx.appcompat.view.menu.f r4 = r0.f29469n
            boolean r4 = r4.o()
            if (r4 == 0) goto L5a
            androidx.appcompat.view.menu.f r4 = r0.f29469n
            boolean r4 = r4.n()
            if (r4 == 0) goto L54
            char r0 = r0.f29466j
            goto L56
        L54:
            char r0 = r0.f29464h
        L56:
            if (r0 == 0) goto L5a
            r0 = r3
            goto L5b
        L5a:
            r0 = r2
        L5b:
            if (r0 == 0) goto L5e
            goto L5f
        L5e:
            r2 = r1
        L5f:
            if (r2 != 0) goto L11d
            android.widget.TextView r0 = r10.f29364f
            androidx.appcompat.view.menu.h r4 = r10.f29359a
            androidx.appcompat.view.menu.f r5 = r4.f29469n
            boolean r5 = r5.n()
            if (r5 == 0) goto L70
            char r5 = r4.f29466j
            goto L72
        L70:
            char r5 = r4.f29464h
        L72:
            if (r5 != 0) goto L78
            java.lang.String r1 = ""
            goto L11a
        L78:
            androidx.appcompat.view.menu.f r6 = r4.f29469n
            android.content.Context r7 = r6.f29429a
            android.content.res.Resources r7 = r7.getResources()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            android.content.Context r9 = r6.f29429a
            android.view.ViewConfiguration r9 = android.view.ViewConfiguration.get(r9)
            boolean r9 = r9.hasPermanentMenuKey()
            if (r9 == 0) goto L9b
            r9 = 2132017410(0x7f140102, float:1.9673098E38)
            java.lang.String r9 = r7.getString(r9)
            r8.append(r9)
        L9b:
            boolean r6 = r6.n()
            if (r6 == 0) goto La4
            int r4 = r4.f29467k
            goto La6
        La4:
            int r4 = r4.f29465i
        La6:
            r6 = 2132017406(0x7f1400fe, float:1.967309E38)
            java.lang.String r6 = r7.getString(r6)
            r9 = 65536(0x10000, float:9.1835E-41)
            androidx.appcompat.view.menu.h.a(r4, r9, r6, r8)
            r6 = 2132017402(0x7f1400fa, float:1.9673081E38)
            java.lang.String r6 = r7.getString(r6)
            r9 = 4096(0x1000, float:5.74E-42)
            androidx.appcompat.view.menu.h.a(r4, r9, r6, r8)
            r6 = 2132017401(0x7f1400f9, float:1.967308E38)
            java.lang.String r6 = r7.getString(r6)
            r9 = 2
            androidx.appcompat.view.menu.h.a(r4, r9, r6, r8)
            r6 = 2132017407(0x7f1400ff, float:1.9673092E38)
            java.lang.String r6 = r7.getString(r6)
            androidx.appcompat.view.menu.h.a(r4, r3, r6, r8)
            r3 = 2132017409(0x7f140101, float:1.9673096E38)
            java.lang.String r3 = r7.getString(r3)
            r6 = 4
            androidx.appcompat.view.menu.h.a(r4, r6, r3, r8)
            r3 = 2132017405(0x7f1400fd, float:1.9673087E38)
            java.lang.String r3 = r7.getString(r3)
            androidx.appcompat.view.menu.h.a(r4, r1, r3, r8)
            if (r5 == r1) goto L10c
            r1 = 10
            if (r5 == r1) goto L101
            r1 = 32
            if (r5 == r1) goto Lf6
            r8.append(r5)
            goto L116
        Lf6:
            r1 = 2132017408(0x7f140100, float:1.9673094E38)
            java.lang.String r1 = r7.getString(r1)
            r8.append(r1)
            goto L116
        L101:
            r1 = 2132017404(0x7f1400fc, float:1.9673085E38)
            java.lang.String r1 = r7.getString(r1)
            r8.append(r1)
            goto L116
        L10c:
            r1 = 2132017403(0x7f1400fb, float:1.9673083E38)
            java.lang.String r1 = r7.getString(r1)
            r8.append(r1)
        L116:
            java.lang.String r1 = r8.toString()
        L11a:
            r0.setText(r1)
        L11d:
            android.widget.TextView r0 = r10.f29364f
            int r0 = r0.getVisibility()
            if (r0 == r2) goto L12a
            android.widget.TextView r0 = r10.f29364f
            r0.setVisibility(r2)
        L12a:
            android.graphics.drawable.Drawable r0 = r11.getIcon()
            r10.setIcon(r0)
            boolean r0 = r11.isEnabled()
            r10.setEnabled(r0)
            boolean r0 = r11.hasSubMenu()
            r10.setSubMenuArrowVisible(r0)
            java.lang.CharSequence r11 = r11.f29472q
            r10.setContentDescription(r11)
            return
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.h getItemData() {
            r0 = this;
            androidx.appcompat.view.menu.h r0 = r0.f29359a
            return r0
    }

    @Override // android.view.View
    public final void onFinishInflate() {
            r3 = this;
            super.onFinishInflate()
            android.graphics.drawable.Drawable r0 = r3.f29368k
            r3.setBackground(r0)
            r0 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r3.f29362d = r0
            r1 = -1
            int r2 = r3.l
            if (r2 == r1) goto L1d
            android.content.Context r1 = r3.f29369x
            r0.setTextAppearance(r1, r2)
        L1d:
            r0 = 2131364311(0x7f0a09d7, float:1.8348455E38)
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r3.f29364f = r0
            r0 = 2131364450(0x7f0a0a62, float:1.8348737E38)
            android.view.View r0 = r3.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r3.f29365g = r0
            if (r0 == 0) goto L3a
            android.graphics.drawable.Drawable r1 = r3.f29355H
            r0.setImageDrawable(r1)
        L3a:
            r0 = 2131363348(0x7f0a0614, float:1.8346502E38)
            android.view.View r0 = r3.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r3.f29366h = r0
            r0 = 2131362477(0x7f0a02ad, float:1.8344736E38)
            android.view.View r0 = r3.findViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r3.f29367j = r0
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r4, int r5) {
            r3 = this;
            android.widget.ImageView r0 = r3.f29360b
            if (r0 == 0) goto L1e
            boolean r0 = r3.f29370y
            if (r0 == 0) goto L1e
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            android.widget.ImageView r1 = r3.f29360b
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            int r0 = r0.height
            if (r0 <= 0) goto L1e
            int r2 = r1.width
            if (r2 > 0) goto L1e
            r1.width = r0
        L1e:
            super.onMeasure(r4, r5)
            return
    }

    public void setCheckable(boolean r5) {
            r4 = this;
            if (r5 != 0) goto Lc
            android.widget.RadioButton r0 = r4.f29361c
            if (r0 != 0) goto Lc
            android.widget.CheckBox r0 = r4.f29363e
            if (r0 != 0) goto Lc
            goto L8b
        Lc:
            androidx.appcompat.view.menu.h r0 = r4.f29359a
            int r0 = r0.f29478x
            r0 = r0 & 4
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L39
            android.widget.RadioButton r0 = r4.f29361c
            if (r0 != 0) goto L34
            android.view.LayoutInflater r0 = r4.getInflater()
            r3 = 2131558417(0x7f0d0011, float:1.874215E38)
            android.view.View r0 = r0.inflate(r3, r4, r2)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r4.f29361c = r0
            android.widget.LinearLayout r3 = r4.f29367j
            if (r3 == 0) goto L31
            r3.addView(r0, r1)
            goto L34
        L31:
            r4.addView(r0, r1)
        L34:
            android.widget.RadioButton r0 = r4.f29361c
            android.widget.CheckBox r1 = r4.f29363e
            goto L5b
        L39:
            android.widget.CheckBox r0 = r4.f29363e
            if (r0 != 0) goto L57
            android.view.LayoutInflater r0 = r4.getInflater()
            r3 = 2131558414(0x7f0d000e, float:1.8742143E38)
            android.view.View r0 = r0.inflate(r3, r4, r2)
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            r4.f29363e = r0
            android.widget.LinearLayout r3 = r4.f29367j
            if (r3 == 0) goto L54
            r3.addView(r0, r1)
            goto L57
        L54:
            r4.addView(r0, r1)
        L57:
            android.widget.CheckBox r0 = r4.f29363e
            android.widget.RadioButton r1 = r4.f29361c
        L5b:
            r3 = 8
            if (r5 == 0) goto L7d
            androidx.appcompat.view.menu.h r4 = r4.f29359a
            boolean r4 = r4.isChecked()
            r0.setChecked(r4)
            int r4 = r0.getVisibility()
            if (r4 == 0) goto L71
            r0.setVisibility(r2)
        L71:
            if (r1 == 0) goto L8b
            int r4 = r1.getVisibility()
            if (r4 == r3) goto L8b
            r1.setVisibility(r3)
            return
        L7d:
            android.widget.CheckBox r5 = r4.f29363e
            if (r5 == 0) goto L84
            r5.setVisibility(r3)
        L84:
            android.widget.RadioButton r4 = r4.f29361c
            if (r4 == 0) goto L8b
            r4.setVisibility(r3)
        L8b:
            return
    }

    public void setChecked(boolean r5) {
            r4 = this;
            androidx.appcompat.view.menu.h r0 = r4.f29359a
            int r0 = r0.f29478x
            r0 = r0 & 4
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L2b
            android.widget.RadioButton r0 = r4.f29361c
            if (r0 != 0) goto L28
            android.view.LayoutInflater r0 = r4.getInflater()
            r3 = 2131558417(0x7f0d0011, float:1.874215E38)
            android.view.View r0 = r0.inflate(r3, r4, r2)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            r4.f29361c = r0
            android.widget.LinearLayout r2 = r4.f29367j
            if (r2 == 0) goto L25
            r2.addView(r0, r1)
            goto L28
        L25:
            r4.addView(r0, r1)
        L28:
            android.widget.RadioButton r4 = r4.f29361c
            goto L4b
        L2b:
            android.widget.CheckBox r0 = r4.f29363e
            if (r0 != 0) goto L49
            android.view.LayoutInflater r0 = r4.getInflater()
            r3 = 2131558414(0x7f0d000e, float:1.8742143E38)
            android.view.View r0 = r0.inflate(r3, r4, r2)
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            r4.f29363e = r0
            android.widget.LinearLayout r2 = r4.f29367j
            if (r2 == 0) goto L46
            r2.addView(r0, r1)
            goto L49
        L46:
            r4.addView(r0, r1)
        L49:
            android.widget.CheckBox r4 = r4.f29363e
        L4b:
            r4.setChecked(r5)
            return
    }

    public void setForceShowIcon(boolean r1) {
            r0 = this;
            r0.f29358Q = r1
            r0.f29370y = r1
            return
    }

    public void setGroupDividerEnabled(boolean r2) {
            r1 = this;
            android.widget.ImageView r0 = r1.f29366h
            if (r0 == 0) goto L11
            boolean r1 = r1.f29356L
            if (r1 != 0) goto Lc
            if (r2 == 0) goto Lc
            r1 = 0
            goto Le
        Lc:
            r1 = 8
        Le:
            r0.setVisibility(r1)
        L11:
            return
    }

    public void setIcon(android.graphics.drawable.Drawable r5) {
            r4 = this;
            androidx.appcompat.view.menu.h r0 = r4.f29359a
            androidx.appcompat.view.menu.f r0 = r0.f29469n
            r0.getClass()
            boolean r0 = r4.f29358Q
            if (r0 != 0) goto L10
            boolean r1 = r4.f29370y
            if (r1 != 0) goto L10
            goto L5d
        L10:
            android.widget.ImageView r1 = r4.f29360b
            if (r1 != 0) goto L1b
            if (r5 != 0) goto L1b
            boolean r2 = r4.f29370y
            if (r2 != 0) goto L1b
            goto L5d
        L1b:
            r2 = 0
            if (r1 != 0) goto L38
            android.view.LayoutInflater r1 = r4.getInflater()
            r3 = 2131558415(0x7f0d000f, float:1.8742145E38)
            android.view.View r1 = r1.inflate(r3, r4, r2)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r4.f29360b = r1
            android.widget.LinearLayout r3 = r4.f29367j
            if (r3 == 0) goto L35
            r3.addView(r1, r2)
            goto L38
        L35:
            r4.addView(r1, r2)
        L38:
            if (r5 != 0) goto L47
            boolean r1 = r4.f29370y
            if (r1 == 0) goto L3f
            goto L47
        L3f:
            android.widget.ImageView r4 = r4.f29360b
            r5 = 8
            r4.setVisibility(r5)
            return
        L47:
            android.widget.ImageView r1 = r4.f29360b
            if (r0 == 0) goto L4c
            goto L4d
        L4c:
            r5 = 0
        L4d:
            r1.setImageDrawable(r5)
            android.widget.ImageView r5 = r4.f29360b
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L5d
            android.widget.ImageView r4 = r4.f29360b
            r4.setVisibility(r2)
        L5d:
            return
    }

    public void setTitle(java.lang.CharSequence r2) {
            r1 = this;
            if (r2 == 0) goto L16
            android.widget.TextView r0 = r1.f29362d
            r0.setText(r2)
            android.widget.TextView r2 = r1.f29362d
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L25
            android.widget.TextView r1 = r1.f29362d
            r2 = 0
            r1.setVisibility(r2)
            return
        L16:
            android.widget.TextView r2 = r1.f29362d
            int r2 = r2.getVisibility()
            r0 = 8
            if (r2 == r0) goto L25
            android.widget.TextView r1 = r1.f29362d
            r1.setVisibility(r0)
        L25:
            return
    }
}
