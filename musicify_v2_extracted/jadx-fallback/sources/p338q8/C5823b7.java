package p338q8;

/* JADX INFO: renamed from: q8.b7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5823b7 extends p338q8.AbstractC5806a7 implements U8.b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71922i0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.RelativeLayout f71923e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f71924f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f71925g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71926h0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5823b7.f71922i0 = r0
            r1 = 2131364584(0x7f0a0ae8, float:1.834901E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public C5823b7(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            android.util.SparseIntArray r0 = p338q8.C5823b7.f71922i0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r2, r0)
            r1 = 1
            r3 = r0[r1]
            r7 = r3
            android.view.View r7 = (android.view.View) r7
            r3 = 2
            r4 = r0[r3]
            r8 = r4
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r4 = 3
            r4 = r0[r4]
            r9 = r4
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r4 = 4
            r4 = r0[r4]
            r10 = r4
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r4 = 5
            r4 = r0[r4]
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r4 = r11
            r5 = r12
            r6 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11 = -1
            r4.f71926h0 = r11
            java.lang.Class<q8.w0> r11 = p338q8.InterfaceC6171w0.class
            r4.k(r11)
            android.view.View r11 = r4.f71827X
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r4.f71828Y
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r4.f71829Z
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r4.f71830a0
            r11.setTag(r2)
            r11 = 0
            r11 = r0[r11]
            android.widget.RelativeLayout r11 = (android.widget.RelativeLayout) r11
            r4.f71923e0 = r11
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r11, r4)
            U8.b r11 = new U8.b
            r11.<init>(r4, r3)
            r4.f71924f0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r4, r1)
            r4.f71925g0 = r11
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L37
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71926h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71926h0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f71926h0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f71926h0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 370(0x172, float:5.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f71926h0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f71926h0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L11
            r0 = 2
            if (r3 == r0) goto L7
            goto L1a
        L7:
            com.apple.android.music.common.R0 r3 = r1.f71833d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71831b0
            if (r3 == 0) goto L1a
            r3.x(r2, r1)
            return
        L11:
            com.apple.android.music.common.R0 r3 = r1.f71833d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71831b0
            if (r3 == 0) goto L1a
            r3.x(r2, r1)
        L1a:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            return r1
        Lb:
            r0 = 92
            if (r0 != r5) goto L15
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.o0(r6)
            return r1
        L15:
            r0 = 250(0xfa, float:3.5E-43)
            if (r0 != r5) goto L34
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71832c0 = r5
            monitor-enter(r4)
            long r5 = r4.f71926h0     // Catch: java.lang.Throwable -> L31
            r2 = 4
            long r5 = r5 | r2
            r4.f71926h0 = r5     // Catch: java.lang.Throwable -> L31
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L31
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L31:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L31
            throw r5
        L34:
            r0 = 95
            if (r0 != r5) goto L3e
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.p0(r6)
            return r1
        L3e:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r35 = this;
            r1 = r35
            monitor-enter(r35)
            long r2 = r1.f71926h0     // Catch: java.lang.Throwable -> L167
            r4 = 0
            r1.f71926h0 = r4     // Catch: java.lang.Throwable -> L167
            monitor-exit(r35)     // Catch: java.lang.Throwable -> L167
            com.apple.android.music.model.CollectionItemView r0 = r1.f71831b0
            boolean r6 = r1.f71832c0
            r7 = 113(0x71, double:5.6E-322)
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r10 = 8
            r11 = 81
            r13 = 128(0x80, double:6.3E-322)
            r15 = 256(0x100, double:1.265E-321)
            r17 = 97
            r19 = 1
            r20 = 0
            r21 = 0
            if (r7 == 0) goto L9d
            long r22 = r2 & r17
            int r7 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r7 == 0) goto L43
            if (r0 == 0) goto L32
            java.lang.String r22 = r0.getSecondarySubTitle()
            goto L34
        L32:
            r22 = r20
        L34:
            if (r22 != 0) goto L39
            r23 = r19
            goto L3b
        L39:
            r23 = r21
        L3b:
            if (r7 == 0) goto L47
            if (r23 == 0) goto L41
            long r2 = r2 | r15
            goto L47
        L41:
            long r2 = r2 | r13
            goto L47
        L43:
            r22 = r20
            r23 = r21
        L47:
            long r24 = r2 & r11
            int r7 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            if (r7 == 0) goto L82
            if (r0 == 0) goto L56
            java.lang.String r24 = r0.getTitle()
        L53:
            r25 = r4
            goto L59
        L56:
            r24 = r20
            goto L53
        L59:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71828Y
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017741(0x7f14024d, float:1.9673769E38)
            r27 = 65
            java.lang.Object[] r8 = new java.lang.Object[]{r24}
            java.lang.String r4 = r4.getString(r5, r8)
            if (r24 != 0) goto L71
            r5 = r19
            goto L73
        L71:
            r5 = r21
        L73:
            if (r7 == 0) goto L7e
            if (r5 == 0) goto L7b
            r7 = 4096(0x1000, double:2.0237E-320)
        L79:
            long r2 = r2 | r7
            goto L7e
        L7b:
            r7 = 2048(0x800, double:1.012E-320)
            goto L79
        L7e:
            if (r5 == 0) goto L88
            r5 = r10
            goto L8a
        L82:
            r25 = r4
            r27 = 65
            r4 = r20
        L88:
            r5 = r21
        L8a:
            long r7 = r2 & r27
            int r7 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r7 == 0) goto L99
            boolean r7 = p338q8.G0.j(r0)
            int r8 = p338q8.G0.b(r0)
            goto Lab
        L99:
            r7 = r21
            r8 = r7
            goto Lab
        L9d:
            r25 = r4
            r27 = 65
            r4 = r20
            r22 = r4
            r5 = r21
            r7 = r5
            r8 = r7
            r23 = r8
        Lab:
            r29 = 101(0x65, double:5.0E-322)
            long r31 = r2 & r29
            int r9 = (r31 > r25 ? 1 : (r31 == r25 ? 0 : -1))
            r31 = 8192(0x2000, double:4.0474E-320)
            if (r9 == 0) goto Lc0
            if (r9 == 0) goto Lc0
            if (r6 == 0) goto Lbe
            r33 = 16384(0x4000, double:8.095E-320)
            long r2 = r2 | r33
            goto Lc0
        Lbe:
            long r2 = r2 | r31
        Lc0:
            long r31 = r2 & r31
            int r9 = (r31 > r25 ? 1 : (r31 == r25 ? 0 : -1))
            if (r9 == 0) goto Lde
            if (r0 == 0) goto Lcc
            java.lang.String r22 = r0.getSecondarySubTitle()
        Lcc:
            if (r22 != 0) goto Ld1
            r23 = r19
            goto Ld3
        Ld1:
            r23 = r21
        Ld3:
            long r31 = r2 & r17
            int r9 = (r31 > r25 ? 1 : (r31 == r25 ? 0 : -1))
            if (r9 == 0) goto Lde
            if (r23 == 0) goto Ldd
            long r2 = r2 | r15
            goto Lde
        Ldd:
            long r2 = r2 | r13
        Lde:
            long r13 = r2 & r29
            int r9 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r9 == 0) goto Lf7
            if (r6 == 0) goto Le7
            goto Le9
        Le7:
            r19 = r23
        Le9:
            if (r9 == 0) goto Lf4
            if (r19 == 0) goto Lf1
            r13 = 1024(0x400, double:5.06E-321)
        Lef:
            long r2 = r2 | r13
            goto Lf4
        Lf1:
            r13 = 512(0x200, double:2.53E-321)
            goto Lef
        Lf4:
            if (r19 == 0) goto Lf7
            goto Lf9
        Lf7:
            r10 = r21
        Lf9:
            long r13 = r2 & r17
            int r6 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r6 == 0) goto L107
            if (r23 == 0) goto L103
            java.lang.String r22 = ""
        L103:
            android.text.Spanned r20 = android.text.Html.fromHtml(r22)
        L107:
            r9 = r20
            long r13 = r2 & r27
            int r13 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r13 == 0) goto L131
            android.view.View r13 = r1.f71827X
            r13.setVisibility(r8)
            androidx.databinding.f r8 = r1.f30570k
            q8.W2 r8 = r8.p()
            com.apple.android.music.common.views.CustomTextView r13 = r1.f71828Y
            r8.G(r13, r0, r7)
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71828Y
            U8.b r13 = r1.f71925g0
            I2.f.b(r8, r13, r7)
            androidx.databinding.f r7 = r1.f30570k
            q8.W2 r7 = r7.p()
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71830a0
            r7.l(r8, r0)
        L131:
            long r7 = r2 & r11
            int r0 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r0 == 0) goto L146
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r7 = 4
            if (r0 < r7) goto L141
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71828Y
            r0.setContentDescription(r4)
        L141:
            android.widget.RelativeLayout r0 = r1.f71923e0
            r0.setVisibility(r5)
        L146:
            if (r6 == 0) goto L14d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71829Z
            I2.e.a(r0, r9)
        L14d:
            long r4 = r2 & r29
            int r0 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r0 == 0) goto L158
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71829Z
            r0.setVisibility(r10)
        L158:
            r4 = 64
            long r2 = r2 & r4
            int r0 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r0 == 0) goto L166
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71830a0
            U8.b r1 = r1.f71924f0
            r0.setOnClickListener(r1)
        L166:
            return
        L167:
            r0 = move-exception
            monitor-exit(r35)     // Catch: java.lang.Throwable -> L167
            throw r0
    }

    @Override // p338q8.AbstractC5806a7
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71831b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71926h0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71926h0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.AbstractC5806a7
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f71833d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71926h0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71926h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71926h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f71926h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
