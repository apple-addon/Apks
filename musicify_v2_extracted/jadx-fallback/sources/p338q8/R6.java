package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R6 extends p338q8.Q6 implements U8.b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70998i0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.RelativeLayout f70999e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f71000f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f71001g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71002h0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.R6.f70998i0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364584(0x7f0a0ae8, float:1.834901E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public R6(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            android.util.SparseIntArray r0 = p338q8.R6.f70998i0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r2, r0)
            r1 = 4
            r1 = r0[r1]
            r6 = r1
            android.view.View r6 = (android.view.View) r6
            r1 = 1
            r3 = r0[r1]
            r7 = r3
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r10 = 2
            r3 = r0[r10]
            r8 = r3
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = 3
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = 5
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r11 = -1
            r3.f71002h0 = r11
            java.lang.Class<q8.w0> r11 = p338q8.InterfaceC6171w0.class
            r3.k(r11)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70886Y
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70887Z
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70888a0
            r11.setTag(r2)
            r11 = 0
            r11 = r0[r11]
            android.widget.RelativeLayout r11 = (android.widget.RelativeLayout) r11
            r3.f70999e0 = r11
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.b r11 = new U8.b
            r11.<init>(r3, r1)
            r3.f71000f0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r3, r10)
            r3.f71001g0 = r11
            r3.x()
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
            long r4 = r2.f71002h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71002h0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71002h0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f71002h0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f71002h0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f71002h0 = r4     // Catch: java.lang.Throwable -> L34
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
            com.apple.android.music.common.R0 r3 = r1.f70891d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70889b0
            if (r3 == 0) goto L1a
            r3.x(r2, r1)
            return
        L11:
            com.apple.android.music.common.R0 r3 = r1.f70891d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70889b0
            if (r3 == 0) goto L1a
            r3.x(r2, r1)
        L1a:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 92
            r1 = 1
            if (r0 != r5) goto Lb
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.o0(r6)
            return r1
        Lb:
            r0 = 250(0xfa, float:3.5E-43)
            if (r0 != r5) goto L2a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70890c0 = r5
            monitor-enter(r4)
            long r5 = r4.f71002h0     // Catch: java.lang.Throwable -> L27
            r2 = 2
            long r5 = r5 | r2
            r4.f71002h0 = r5     // Catch: java.lang.Throwable -> L27
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L27:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            throw r5
        L2a:
            r0 = 95
            if (r0 != r5) goto L34
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.p0(r6)
            return r1
        L34:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r33 = this;
            r1 = r33
            monitor-enter(r33)
            long r2 = r1.f71002h0     // Catch: java.lang.Throwable -> L15b
            r4 = 0
            r1.f71002h0 = r4     // Catch: java.lang.Throwable -> L15b
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L15b
            com.apple.android.music.model.CollectionItemView r0 = r1.f70889b0
            boolean r6 = r1.f70890c0
            r7 = 57
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r10 = 8
            r11 = 41
            r13 = 64
            r15 = 128(0x80, double:6.3E-322)
            r17 = 49
            r19 = 1
            r20 = 0
            r21 = 0
            if (r7 == 0) goto L98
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
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70886Y
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017741(0x7f14024d, float:1.9673769E38)
            r27 = 33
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
            r7 = 2048(0x800, double:1.012E-320)
        L79:
            long r2 = r2 | r7
            goto L7e
        L7b:
            r7 = 1024(0x400, double:5.06E-321)
            goto L79
        L7e:
            if (r5 == 0) goto L88
            r5 = r10
            goto L8a
        L82:
            r25 = r4
            r27 = 33
            r4 = r20
        L88:
            r5 = r21
        L8a:
            long r7 = r2 & r27
            int r7 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r7 == 0) goto L95
            boolean r7 = p338q8.G0.j(r0)
            goto La5
        L95:
            r7 = r21
            goto La5
        L98:
            r25 = r4
            r27 = 33
            r4 = r20
            r22 = r4
            r5 = r21
            r7 = r5
            r23 = r7
        La5:
            r8 = 51
            long r29 = r2 & r8
            int r24 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            r29 = 4096(0x1000, double:2.0237E-320)
            if (r24 == 0) goto Lba
            if (r24 == 0) goto Lba
            if (r6 == 0) goto Lb8
            r31 = 8192(0x2000, double:4.0474E-320)
            long r2 = r2 | r31
            goto Lba
        Lb8:
            long r2 = r2 | r29
        Lba:
            long r29 = r2 & r29
            int r24 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r24 == 0) goto Ld8
            if (r0 == 0) goto Lc6
            java.lang.String r22 = r0.getSecondarySubTitle()
        Lc6:
            if (r22 != 0) goto Lcb
            r23 = r19
            goto Lcd
        Lcb:
            r23 = r21
        Lcd:
            long r29 = r2 & r17
            int r24 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r24 == 0) goto Ld8
            if (r23 == 0) goto Ld7
            long r2 = r2 | r15
            goto Ld8
        Ld7:
            long r2 = r2 | r13
        Ld8:
            long r13 = r2 & r8
            int r13 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r13 == 0) goto Lf1
            if (r6 == 0) goto Le1
            goto Le3
        Le1:
            r19 = r23
        Le3:
            if (r13 == 0) goto Lee
            if (r19 == 0) goto Leb
            r13 = 512(0x200, double:2.53E-321)
        Le9:
            long r2 = r2 | r13
            goto Lee
        Leb:
            r13 = 256(0x100, double:1.265E-321)
            goto Le9
        Lee:
            if (r19 == 0) goto Lf1
            goto Lf3
        Lf1:
            r10 = r21
        Lf3:
            long r13 = r2 & r17
            int r6 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r6 == 0) goto L101
            if (r23 == 0) goto Lfd
            java.lang.String r22 = ""
        Lfd:
            android.text.Spanned r20 = android.text.Html.fromHtml(r22)
        L101:
            r13 = r20
            long r11 = r11 & r2
            int r11 = (r11 > r25 ? 1 : (r11 == r25 ? 0 : -1))
            if (r11 == 0) goto L117
            int r11 = androidx.databinding.ViewDataBinding.f30553L
            r12 = 4
            if (r11 < r12) goto L112
            com.apple.android.music.common.views.CustomTextView r11 = r1.f70886Y
            r11.setContentDescription(r4)
        L112:
            android.widget.RelativeLayout r4 = r1.f70999e0
            r4.setVisibility(r5)
        L117:
            long r4 = r2 & r27
            int r4 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r4 == 0) goto L13a
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70886Y
            r4.G(r5, r0, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70886Y
            U8.b r5 = r1.f71000f0
            I2.f.b(r4, r5, r7)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70888a0
            r4.l(r5, r0)
        L13a:
            if (r6 == 0) goto L141
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70887Z
            I2.e.a(r0, r13)
        L141:
            long r4 = r2 & r8
            int r0 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r0 == 0) goto L14c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70887Z
            r0.setVisibility(r10)
        L14c:
            r4 = 32
            long r2 = r2 & r4
            int r0 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r0 == 0) goto L15a
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70888a0
            U8.b r1 = r1.f71001g0
            r0.setOnClickListener(r1)
        L15a:
            return
        L15b:
            r0 = move-exception
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L15b
            throw r0
    }

    @Override // p338q8.Q6
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f70889b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71002h0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71002h0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.Q6
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f70891d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71002h0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71002h0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71002h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f71002h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
