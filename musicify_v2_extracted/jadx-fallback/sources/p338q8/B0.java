package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B0 extends p338q8.A0 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f69582i0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.FrameLayout f69583d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p338q8.Ua f69584e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.FrameLayout f69585f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final p338q8.Ya f69586g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f69587h0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 7
            r0.<init>(r1)
            p338q8.B0.f69582i0 = r0
            java.lang.String r1 = "paragraph_a2_body_layout"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 5
            int[] r2 = new int[]{r2}
            r3 = 2131559586(0x7f0d04a2, float:1.874452E38)
            int[] r3 = new int[]{r3}
            r4 = 3
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "paragraph_a2_description_layout"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 6
            int[] r2 = new int[]{r2}
            r3 = 2131559588(0x7f0d04a4, float:1.8744524E38)
            int[] r3 = new int[]{r3}
            r4 = 4
            r0.a(r4, r1, r2, r3)
            return
    }

    public B0(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.B0.f69582i0
            r1 = 7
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
            r5.f69587h0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            android.view.View r6 = r5.f69520X
            r6.setTag(r2)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 3
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f69583d0 = r6
            r6.setTag(r2)
            r6 = 5
            r6 = r0[r6]
            q8.Ua r6 = (p338q8.Ua) r6
            r5.f69584e0 = r6
            if (r6 == 0) goto L40
            r6.l = r5
        L40:
            r6 = 4
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f69585f0 = r6
            r6.setTag(r2)
            r6 = 6
            r6 = r0[r6]
            q8.Ya r6 = (p338q8.Ya) r6
            r5.f69586g0 = r6
            if (r6 == 0) goto L55
            r6.l = r5
        L55:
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
            long r3 = r2.f69587h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f69587h0 = r3     // Catch: java.lang.Throwable -> L12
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
            long r6 = r5.f69587h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f69587h0 = r6     // Catch: java.lang.Throwable -> L1d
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
            long r6 = r5.f69587h0     // Catch: java.lang.Throwable -> L39
            r2 = 4
            long r6 = r6 | r2
            r5.f69587h0 = r6     // Catch: java.lang.Throwable -> L39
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
            long r6 = r5.f69587h0     // Catch: java.lang.Throwable -> L54
            r2 = 8
            long r6 = r6 | r2
            r5.f69587h0 = r6     // Catch: java.lang.Throwable -> L54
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
            long r6 = r5.f69587h0     // Catch: java.lang.Throwable -> L73
            r2 = 16
            long r6 = r6 | r2
            r5.f69587h0 = r6     // Catch: java.lang.Throwable -> L73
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
            long r6 = r5.f69587h0     // Catch: java.lang.Throwable -> L92
            r3 = 1
            long r6 = r6 | r3
            r5.f69587h0 = r6     // Catch: java.lang.Throwable -> L92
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
            long r0 = r15.f69587h0     // Catch: java.lang.Throwable -> L103
            r2 = 0
            r15.f69587h0 = r2     // Catch: java.lang.Throwable -> L103
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L103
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
            long r11 = r11 & r0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r12 = 0
            if (r11 == 0) goto L33
            int r11 = p338q8.G0.b(r7)
            goto L34
        L33:
            r11 = r12
        L34:
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 == 0) goto L40
            if (r6 == 0) goto L3f
            r6 = 8
            r12 = r6
            goto L40
        L3f:
            r12 = r11
        L40:
            if (r8 == 0) goto L47
            android.view.View r6 = r15.f69520X
            r6.setVisibility(r12)
        L47:
            if (r10 == 0) goto Lb4
            android.widget.FrameLayout r6 = r15.f69583d0
            android.content.Context r8 = r6.getContext()
            android.content.res.Resources r8 = r8.getResources()
            r9 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r8 = r8.getInteger(r9)
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            r10 = 2
            int r8 = com.apple.android.music.utils.f1.o(r8, r10)
            r6.width = r8
            q8.Ua r6 = r15.f69584e0
            r6.o0(r7)
            android.widget.FrameLayout r6 = r15.f69585f0
            android.content.Context r8 = r6.getContext()
            android.content.res.Resources r8 = r8.getResources()
            int r8 = r8.getInteger(r9)
            android.view.ViewGroup$LayoutParams r9 = r6.getLayoutParams()
            int r10 = r8 + (-2)
            int r8 = com.apple.android.music.utils.f1.o(r8, r10)
            android.content.Context r10 = r6.getContext()
            android.content.res.Resources r10 = r10.getResources()
            r11 = 2131166195(0x7f0703f3, float:1.7946628E38)
            int r10 = r10.getDimensionPixelSize(r11)
            int r10 = r10 + r8
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r8 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r6 = r6.getDimensionPixelSize(r8)
            int r6 = r6 + r10
            r9.width = r6
            q8.Ya r6 = r15.f69586g0
            r6.o0(r7)
            androidx.databinding.f r6 = r15.f30570k
            q8.W2 r6 = r6.p()
            com.apple.android.music.common.views.CustomTextView r8 = r15.f69521Y
            r6.c(r8, r7)
        Lb4:
            r6 = 40
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lc5
            q8.Ua r6 = r15.f69584e0
            r6.p0(r5)
            q8.Ya r6 = r15.f69586g0
            r6.p0(r5)
        Lc5:
            r5 = 34
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto Ld6
            q8.Ua r5 = r15.f69584e0
            r5.q0(r4)
            q8.Ya r4 = r15.f69586g0
            r4.getClass()
        Ld6:
            r4 = 48
            long r4 = r4 & r0
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto Le7
            q8.Ua r4 = r15.f69584e0
            r4.getClass()
            q8.Ya r4 = r15.f69586g0
            r4.getClass()
        Le7:
            r4 = 36
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lf8
            q8.Ua r0 = r15.f69584e0
            r0.getClass()
            q8.Ya r0 = r15.f69586g0
            r0.getClass()
        Lf8:
            q8.Ua r0 = r15.f69584e0
            r0.m()
            q8.Ya r15 = r15.f69586g0
            r15.m()
            return
        L103:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L103
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69587h0     // Catch: java.lang.Throwable -> Lc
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
            q8.Ua r0 = r4.f69584e0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Ya r4 = r4.f69586g0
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
            r2.f69587h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Ua r0 = r2.f69584e0
            r0.x()
            q8.Ya r0 = r2.f69586g0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
