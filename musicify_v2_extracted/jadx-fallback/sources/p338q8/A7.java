package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A7 extends p338q8.AbstractC6229z7 implements U8.a.InterfaceC0232a, U8.b.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69542n0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.a f69543k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f69544l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f69545m0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.A7.f69542n0 = r0
            r1 = 2131362142(0x7f0a015e, float:1.8344056E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public A7(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            android.util.SparseIntArray r0 = p338q8.A7.f69542n0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r1, r2, r0)
            r1 = 5
            r1 = r0[r1]
            r6 = r1
            android.view.View r6 = (android.view.View) r6
            r1 = 4
            r1 = r0[r1]
            r7 = r1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r1 = 2
            r3 = r0[r1]
            r8 = r3
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r3 = 3
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r12 = 1
            r3 = r0[r12]
            r10 = r3
            com.apple.android.music.common.views.CustomCheckBox r10 = (com.apple.android.music.common.views.CustomCheckBox) r10
            r3 = 0
            r0 = r0[r3]
            r11 = r0
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r3 = r13
            r4 = r14
            r5 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r13 = -1
            r3.f69545m0 = r13
            android.widget.ImageView r13 = r3.f74036Y
            r13.setTag(r2)
            android.widget.ImageView r13 = r3.f74037Z
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f74038a0
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomCheckBox r13 = r3.f74039b0
            r13.setTag(r2)
            androidx.constraintlayout.widget.ConstraintLayout r13 = r3.f74040c0
            r13.setTag(r2)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r13, r3)
            U8.a r13 = new U8.a
            r13.<init>(r3, r1)
            r3.f69543k0 = r13
            U8.b r13 = new U8.b
            r13.<init>(r3, r12)
            r3.f69544l0 = r13
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            android.view.View$OnClickListener r0 = r0.f74046i0
            if (r0 == 0) goto L7
            r0.onClick(r1)
        L7:
            return
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int r1, android.widget.CompoundButton r2, boolean r3) {
            r0 = this;
            android.widget.CompoundButton$OnCheckedChangeListener r0 = r0.f74047j0
            if (r0 == 0) goto L7
            r0.onCheckedChanged(r2, r3)
        L7:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 253(0xfd, float:3.55E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f74044g0 = r5
            monitor-enter(r4)
            long r5 = r4.f69545m0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f69545m0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r5) goto L3f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f74043f0 = r5
            monitor-enter(r4)
            long r5 = r4.f69545m0     // Catch: java.lang.Throwable -> L3c
            r2 = 2
            long r5 = r5 | r2
            r4.f69545m0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 372(0x174, float:5.21E-43)
            if (r1 != r5) goto L5a
            com.apple.android.music.library.model.LibrarySections r6 = (com.apple.android.music.library.model.LibrarySections) r6
            r4.f74041d0 = r6
            monitor-enter(r4)
            long r5 = r4.f69545m0     // Catch: java.lang.Throwable -> L57
            r2 = 4
            long r5 = r5 | r2
            r4.f69545m0 = r5     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L57:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = 380(0x17c, float:5.32E-43)
            if (r1 != r5) goto L79
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f74042e0 = r5
            monitor-enter(r4)
            long r5 = r4.f69545m0     // Catch: java.lang.Throwable -> L76
            r2 = 8
            long r5 = r5 | r2
            r4.f69545m0 = r5     // Catch: java.lang.Throwable -> L76
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L76:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            throw r5
        L79:
            r1 = 181(0xb5, float:2.54E-43)
            if (r1 != r5) goto L94
            java.lang.Float r6 = (java.lang.Float) r6
            r4.f74045h0 = r6
            monitor-enter(r4)
            long r5 = r4.f69545m0     // Catch: java.lang.Throwable -> L91
            r2 = 16
            long r5 = r5 | r2
            r4.f69545m0 = r5     // Catch: java.lang.Throwable -> L91
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L91:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            throw r5
        L94:
            r1 = 79
            if (r1 != r5) goto Laf
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r4.f74046i0 = r6
            monitor-enter(r4)
            long r5 = r4.f69545m0     // Catch: java.lang.Throwable -> Lac
            r2 = 32
            long r5 = r5 | r2
            r4.f69545m0 = r5     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lac:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            throw r5
        Laf:
            r1 = 78
            if (r1 != r5) goto Lca
            android.widget.CompoundButton$OnCheckedChangeListener r6 = (android.widget.CompoundButton.OnCheckedChangeListener) r6
            r4.f74047j0 = r6
            monitor-enter(r4)
            long r5 = r4.f69545m0     // Catch: java.lang.Throwable -> Lc7
            r2 = 64
            long r5 = r5 | r2
            r4.f69545m0 = r5     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            throw r5
        Lca:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f69545m0     // Catch: java.lang.Throwable -> L135
            r4 = 0
            r1.f69545m0 = r4     // Catch: java.lang.Throwable -> L135
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L135
            boolean r0 = r1.f74044g0
            boolean r6 = r1.f74043f0
            com.apple.android.music.library.model.LibrarySections r7 = r1.f74041d0
            boolean r8 = r1.f74042e0
            java.lang.Float r9 = r1.f74045h0
            r10 = 130(0x82, double:6.4E-322)
            long r12 = r2 & r10
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 0
            if (r12 == 0) goto L2e
            if (r12 == 0) goto L28
            if (r6 == 0) goto L25
            r14 = 2048(0x800, double:1.012E-320)
        L23:
            long r2 = r2 | r14
            goto L28
        L25:
            r14 = 1024(0x400, double:5.06E-321)
            goto L23
        L28:
            if (r6 == 0) goto L2b
            goto L2e
        L2b:
            r6 = 8
            goto L2f
        L2e:
            r6 = r13
        L2f:
            r14 = 132(0x84, double:6.5E-322)
            long r16 = r2 & r14
            int r12 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r12 == 0) goto L65
            if (r7 == 0) goto L44
            int r12 = r7.getIconResource()
            int r7 = r7.getTitleResourceId()
        L41:
            r16 = r4
            goto L47
        L44:
            r7 = r13
            r12 = r7
            goto L41
        L47:
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            java.lang.String r4 = r4.getString(r7)
            android.widget.ImageView r5 = r1.f74036Y
            android.content.res.Resources r5 = r5.getResources()
            r7 = 2132017722(0x7f14023a, float:1.967373E38)
            r18 = r10
            java.lang.Object[] r10 = new java.lang.Object[]{r4}
            java.lang.String r5 = r5.getString(r7, r10)
            goto L6c
        L65:
            r16 = r4
            r18 = r10
            r4 = 0
            r5 = r4
            r12 = r13
        L6c:
            r10 = 136(0x88, double:6.7E-322)
            long r20 = r2 & r10
            int r7 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            r20 = r10
            r10 = 0
            if (r7 == 0) goto L97
            if (r7 == 0) goto L83
            if (r8 == 0) goto L80
            r22 = 8192(0x2000, double:4.0474E-320)
        L7d:
            long r2 = r2 | r22
            goto L83
        L80:
            r22 = 4096(0x1000, double:2.0237E-320)
            goto L7d
        L83:
            androidx.constraintlayout.widget.ConstraintLayout r7 = r1.f74040c0
            android.content.res.Resources r7 = r7.getResources()
            if (r8 == 0) goto L93
            r8 = 2131165665(0x7f0701e1, float:1.7945554E38)
        L8e:
            float r7 = r7.getDimension(r8)
            goto L98
        L93:
            r8 = 2131165667(0x7f0701e3, float:1.7945558E38)
            goto L8e
        L97:
            r7 = r10
        L98:
            r22 = 144(0x90, double:7.1E-322)
            long r24 = r2 & r22
            int r8 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
            if (r8 == 0) goto Laf
            if (r9 != 0) goto La3
            r13 = 1
        La3:
            if (r8 == 0) goto Laf
            if (r13 == 0) goto Lac
            r24 = 512(0x200, double:2.53E-321)
        La9:
            long r2 = r2 | r24
            goto Laf
        Lac:
            r24 = 256(0x100, double:1.265E-321)
            goto La9
        Laf:
            long r22 = r2 & r22
            int r8 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            if (r8 == 0) goto Lca
            if (r13 == 0) goto Lc5
            androidx.constraintlayout.widget.ConstraintLayout r9 = r1.f74040c0
            android.content.res.Resources r9 = r9.getResources()
            r11 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r9 = r9.getDimension(r11)
            goto Lcb
        Lc5:
            float r9 = r9.floatValue()
            goto Lcb
        Lca:
            r9 = r10
        Lcb:
            long r13 = r2 & r14
            int r11 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r11 == 0) goto Lec
            int r11 = androidx.databinding.ViewDataBinding.f30553L
            r13 = 4
            if (r11 < r13) goto Le0
            android.widget.ImageView r11 = r1.f74036Y
            r11.setContentDescription(r5)
            com.apple.android.music.common.views.CustomCheckBox r5 = r1.f74039b0
            r5.setContentDescription(r4)
        Le0:
            android.widget.ImageView r5 = r1.f74037Z
            java.text.DateFormat r11 = p338q8.G0.f69971a
            r5.setImageResource(r12)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f74038a0
            I2.e.a(r5, r4)
        Lec:
            long r4 = r2 & r18
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto Lfc
            android.widget.ImageView r4 = r1.f74036Y
            r4.setVisibility(r6)
            com.apple.android.music.common.views.CustomCheckBox r4 = r1.f74039b0
            r4.setVisibility(r6)
        Lfc:
            r4 = 129(0x81, double:6.37E-322)
            long r4 = r4 & r2
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto L108
            com.apple.android.music.common.views.CustomCheckBox r4 = r1.f74039b0
            I2.a.a(r4, r0)
        L108:
            r4 = 128(0x80, double:6.3E-322)
            long r4 = r4 & r2
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto L11d
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f74039b0
            U8.a r4 = r1.f69543k0
            r0.setOnCheckedChangeListener(r4)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f74040c0
            U8.b r4 = r1.f69544l0
            r0.setOnClickListener(r4)
        L11d:
            if (r8 == 0) goto L129
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f74040c0
            p338q8.I8.z(r0, r9)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f74040c0
            p338q8.I8.y(r0, r9)
        L129:
            long r2 = r2 & r20
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L134
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f74040c0
            p338q8.G0.A(r0, r10, r7)
        L134:
            return
        L135:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L135
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69545m0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r0 = 1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = move-exception
            goto L11
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            r4 = 0
            return r4
        L11:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 128(0x80, double:6.3E-322)
            r2.f69545m0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
