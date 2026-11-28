package p338q8;

/* JADX INFO: renamed from: q8.ab, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5810ab extends p338q8.A0 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71846h0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.LinearLayout f71847d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p338q8.Ua f71848e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p338q8.Ya f71849f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71850g0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 6
            r0.<init>(r1)
            p338q8.C5810ab.f71846h0 = r0
            java.lang.String r1 = "paragraph_a2_body_layout"
            java.lang.String r2 = "paragraph_a2_description_layout"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 4
            r3 = 5
            int[] r2 = new int[]{r2, r3}
            r3 = 2131559586(0x7f0d04a2, float:1.874452E38)
            r4 = 2131559588(0x7f0d04a4, float:1.8744524E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 3
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5810ab(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5810ab.f71846h0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r1 = r0[r1]
            android.view.View r1 = (android.view.View) r1
            r3 = 2
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f71850g0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            android.view.View r6 = r5.f69520X
            r6.setTag(r2)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f71847d0 = r6
            r6.setTag(r2)
            r6 = 3
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 4
            r6 = r0[r6]
            q8.Ua r6 = (p338q8.Ua) r6
            r5.f71848e0 = r6
            if (r6 == 0) goto L40
            r6.l = r5
        L40:
            r6 = 5
            r6 = r0[r6]
            q8.Ya r6 = (p338q8.Ya) r6
            r5.f71849f0 = r6
            if (r6 == 0) goto L4b
            r6.l = r5
        L4b:
            com.apple.android.music.common.views.CustomTextView r6 = r5.f69521Y
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71850g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71850g0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 170(0xaa, float:2.38E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f69524b0 = r6
            monitor-enter(r5)
            long r6 = r5.f71850g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71850g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L3c
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.intValue()
            monitor-enter(r5)
            long r6 = r5.f71850g0     // Catch: java.lang.Throwable -> L39
            r2 = 4
            long r6 = r6 | r2
            r5.f71850g0 = r6     // Catch: java.lang.Throwable -> L39
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L39
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L39:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L39
            throw r6
        L3c:
            r1 = 95
            if (r1 != r6) goto L57
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f69523a0 = r7
            monitor-enter(r5)
            long r6 = r5.f71850g0     // Catch: java.lang.Throwable -> L54
            r2 = 8
            long r6 = r6 | r2
            r5.f71850g0 = r6     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L54:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            throw r6
        L57:
            r1 = 174(0xae, float:2.44E-43)
            if (r1 != r6) goto L76
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f69525c0 = r6
            monitor-enter(r5)
            long r6 = r5.f71850g0     // Catch: java.lang.Throwable -> L73
            r2 = 16
            long r6 = r6 | r2
            r5.f71850g0 = r6     // Catch: java.lang.Throwable -> L73
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L73
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L73:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L73
            throw r6
        L76:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L95
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f69522Z = r7
            monitor-enter(r5)
            long r6 = r5.f71850g0     // Catch: java.lang.Throwable -> L92
            r3 = 1
            long r6 = r6 | r3
            r5.f71850g0 = r6     // Catch: java.lang.Throwable -> L92
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L92
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L92:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L92
            throw r6
        L95:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f71850g0     // Catch: java.lang.Throwable -> Lc1
            r2 = 0
            r15.f71850g0 = r2     // Catch: java.lang.Throwable -> Lc1
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lc1
            boolean r4 = r15.f69524b0
            com.apple.android.music.common.R0 r5 = r15.f69523a0
            boolean r6 = r15.f69525c0
            com.apple.android.music.model.CollectionItemView r7 = r15.f69522Z
            r8 = 49
            long r10 = r0 & r8
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 64
            if (r10 == 0) goto L23
            if (r10 == 0) goto L23
            if (r6 == 0) goto L22
            r13 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r13
            goto L23
        L22:
            long r0 = r0 | r11
        L23:
            r13 = 33
            long r13 = r13 & r0
            int r10 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            r13 = 0
            if (r10 == 0) goto L32
            if (r7 == 0) goto L32
            int r14 = r7.getBackgroundColor()
            goto L33
        L32:
            r14 = r13
        L33:
            long r11 = r11 & r0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto L3d
            int r11 = p338q8.G0.b(r7)
            goto L3e
        L3d:
            r11 = r13
        L3e:
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 == 0) goto L4a
            if (r6 == 0) goto L49
            r6 = 8
            r13 = r6
            goto L4a
        L49:
            r13 = r11
        L4a:
            if (r8 == 0) goto L51
            android.view.View r6 = r15.f69520X
            r6.setVisibility(r13)
        L51:
            if (r10 == 0) goto L72
            android.widget.LinearLayout r6 = r15.f71847d0
            android.graphics.drawable.ColorDrawable r8 = new android.graphics.drawable.ColorDrawable
            r8.<init>(r14)
            r6.setBackground(r8)
            q8.Ua r6 = r15.f71848e0
            r6.o0(r7)
            q8.Ya r6 = r15.f71849f0
            r6.o0(r7)
            androidx.databinding.f r6 = r15.f30570k
            q8.W2 r6 = r6.p()
            com.apple.android.music.common.views.CustomTextView r8 = r15.f69521Y
            r6.c(r8, r7)
        L72:
            r6 = 40
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L83
            q8.Ua r6 = r15.f71848e0
            r6.p0(r5)
            q8.Ya r6 = r15.f71849f0
            r6.p0(r5)
        L83:
            r5 = 34
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L94
            q8.Ua r5 = r15.f71848e0
            r5.q0(r4)
            q8.Ya r4 = r15.f71849f0
            r4.getClass()
        L94:
            r4 = 48
            long r4 = r4 & r0
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto La5
            q8.Ua r4 = r15.f71848e0
            r4.getClass()
            q8.Ya r4 = r15.f71849f0
            r4.getClass()
        La5:
            r4 = 36
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb6
            q8.Ua r0 = r15.f71848e0
            r0.getClass()
            q8.Ya r0 = r15.f71849f0
            r0.getClass()
        Lb6:
            q8.Ua r0 = r15.f71848e0
            r0.m()
            q8.Ya r15 = r15.f71849f0
            r15.m()
            return
        Lc1:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lc1
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71850g0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L23
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Ua r0 = r4.f71848e0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Ya r4 = r4.f71849f0
            boolean r4 = r4.v()
            if (r4 == 0) goto L21
            return r1
        L21:
            r4 = 0
            return r4
        L23:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f71850g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Ua r0 = r2.f71848e0
            r0.x()
            q8.Ya r0 = r2.f71849f0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
