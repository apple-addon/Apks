package p338q8;

/* JADX INFO: renamed from: q8.t7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6127t7 extends p338q8.G1 implements U8.b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73551i0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.RelativeLayout f73552e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.Monogram f73553f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f73554g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73555h0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6127t7.f73551i0 = r0
            r1 = 2131364666(0x7f0a0b3a, float:1.8349176E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364552(0x7f0a0ac8, float:1.8348944E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    public C6127t7(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.C6127t7.f73551i0
            r1 = 8
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 4
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r1 = 7
            r1 = r0[r1]
            r7 = r1
            android.view.View r7 = (android.view.View) r7
            r1 = 2
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r1 = 6
            r1 = r0[r1]
            com.apple.android.music.common.views.VerticalGroupView r1 = (com.apple.android.music.common.views.VerticalGroupView) r1
            r1 = 3
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 5
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f73555h0 = r10
            com.apple.android.music.common.views.CustomTextView r10 = r3.f69980X
            r10.setTag(r2)
            r10 = 0
            r10 = r0[r10]
            android.widget.RelativeLayout r10 = (android.widget.RelativeLayout) r10
            r3.f73552e0 = r10
            r10.setTag(r2)
            r10 = 1
            r11 = r0[r10]
            com.apple.android.music.common.views.Monogram r11 = (com.apple.android.music.common.views.Monogram) r11
            r3.f73553f0 = r11
            r11.setTag(r2)
            android.view.View r11 = r3.f69985c0
            com.apple.android.music.common.CustomImageView r11 = (com.apple.android.music.common.CustomImageView) r11
            r11.setTag(r2)
            android.view.View r11 = r3.f69986d0
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.b r11 = new U8.b
            r11.<init>(r3, r10)
            r3.f73554g0 = r11
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L48
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f73555h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73555h0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f73555h0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f73555h0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f73555h0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f73555h0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 108(0x6c, float:1.51E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f73555h0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f73555h0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f69983a0
            int r0 = r1.f69984b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f69982Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69984b0 = r6
            monitor-enter(r5)
            long r6 = r5.f73555h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73555h0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3f
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f69982Z = r7
            monitor-enter(r5)
            long r6 = r5.f73555h0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f73555h0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f69983a0 = r7
            monitor-enter(r5)
            long r6 = r5.f73555h0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f73555h0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f73555h0     // Catch: java.lang.Throwable -> L13a
            r4 = 0
            r1.f73555h0 = r4     // Catch: java.lang.Throwable -> L13a
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L13a
            com.apple.android.music.model.CollectionItemView r0 = r1.f69982Z
            r6 = 121(0x79, double:6.0E-322)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 97
            r9 = 81
            r11 = 73
            r13 = 0
            r14 = 0
            if (r6 == 0) goto Lcd
            long r15 = r2 & r9
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r15 = 8
            r16 = 1
            if (r6 == 0) goto L46
            if (r0 == 0) goto L2c
            java.lang.String r17 = r0.getTitle()
            goto L2e
        L2c:
            r17 = r13
        L2e:
            if (r17 == 0) goto L33
            r18 = r16
            goto L35
        L33:
            r18 = r14
        L35:
            if (r6 == 0) goto L41
            if (r18 == 0) goto L3e
            r19 = 4096(0x1000, double:2.0237E-320)
        L3b:
            long r2 = r2 | r19
            goto L41
        L3e:
            r19 = 2048(0x800, double:1.012E-320)
            goto L3b
        L41:
            if (r18 == 0) goto L44
            goto L48
        L44:
            r6 = r15
            goto L49
        L46:
            r17 = r13
        L48:
            r6 = r14
        L49:
            long r18 = r2 & r7
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r18 == 0) goto L71
            if (r0 == 0) goto L56
            java.lang.String r19 = r0.getDescription()
            goto L58
        L56:
            r19 = r13
        L58:
            if (r19 == 0) goto L5d
            r20 = r16
            goto L5f
        L5d:
            r20 = r14
        L5f:
            if (r18 == 0) goto L6b
            if (r20 == 0) goto L68
            r21 = 256(0x100, double:1.265E-321)
        L65:
            long r2 = r2 | r21
            goto L6b
        L68:
            r21 = 128(0x80, double:6.3E-322)
            goto L65
        L6b:
            if (r20 == 0) goto L6e
            goto L73
        L6e:
            r18 = r15
            goto L75
        L71:
            r19 = r13
        L73:
            r18 = r14
        L75:
            long r20 = r2 & r11
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r20 == 0) goto Lbf
            if (r0 == 0) goto L81
            java.lang.String r13 = r0.getImageUrl()
        L81:
            if (r13 != 0) goto L86
            r0 = r16
            goto L87
        L86:
            r0 = r14
        L87:
            if (r13 == 0) goto L8a
            goto L8c
        L8a:
            r16 = r14
        L8c:
            if (r20 == 0) goto L98
            if (r0 == 0) goto L95
            r20 = 16384(0x4000, double:8.095E-320)
        L92:
            long r2 = r2 | r20
            goto L98
        L95:
            r20 = 8192(0x2000, double:4.0474E-320)
            goto L92
        L98:
            long r20 = r2 & r11
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r20 == 0) goto La8
            if (r16 == 0) goto La5
            r20 = 1024(0x400, double:5.06E-321)
        La2:
            long r2 = r2 | r20
            goto La8
        La5:
            r20 = 512(0x200, double:2.53E-321)
            goto La2
        La8:
            if (r0 == 0) goto Lac
            r0 = r14
            goto Lad
        Lac:
            r0 = r15
        Lad:
            if (r16 == 0) goto Lb0
            goto Lb1
        Lb0:
            r14 = r15
        Lb1:
            r25 = r4
            r4 = r6
            r16 = r13
            r15 = r14
            r14 = r18
            r13 = r19
            r6 = r0
            r0 = r17
            goto Ld5
        Lbf:
            r25 = r4
            r4 = r6
            r16 = r13
            r6 = r14
            r15 = r6
            r0 = r17
            r14 = r18
            r13 = r19
            goto Ld5
        Lcd:
            r25 = r4
            r0 = r13
            r16 = r0
            r4 = r14
            r6 = r4
            r15 = r6
        Ld5:
            long r7 = r7 & r2
            int r5 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r5 == 0) goto Le4
            com.apple.android.music.common.views.CustomTextView r5 = r1.f69980X
            I2.e.a(r5, r13)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f69980X
            r5.setVisibility(r14)
        Le4:
            r7 = 64
            long r7 = r7 & r2
            int r5 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r5 == 0) goto Lf2
            android.widget.RelativeLayout r5 = r1.f73552e0
            U8.b r7 = r1.f73554g0
            r5.setOnClickListener(r7)
        Lf2:
            long r7 = r2 & r11
            int r5 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r5 == 0) goto L121
            com.apple.android.music.common.views.Monogram r5 = r1.f73553f0
            r5.setVisibility(r6)
            android.view.View r5 = r1.f69985c0
            com.apple.android.music.common.CustomImageView r5 = (com.apple.android.music.common.CustomImageView) r5
            r5.setVisibility(r15)
            androidx.databinding.f r5 = r1.f30570k
            r14 = r5
            q8.w0 r14 = (p338q8.InterfaceC6171w0) r14
            android.view.View r5 = r1.f69985c0
            r15 = r5
            com.apple.android.music.common.CustomImageView r15 = (com.apple.android.music.common.CustomImageView) r15
            r21 = 0
            r22 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r24 = 0
            p338q8.G0.m(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L121:
            long r2 = r2 & r9
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L139
            com.apple.android.music.common.views.Monogram r2 = r1.f73553f0
            r2.setUserName(r0)
            android.view.View r2 = r1.f69986d0
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            I2.e.a(r2, r0)
            android.view.View r0 = r1.f69986d0
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0.setVisibility(r4)
        L139:
            return
        L13a:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L13a
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73555h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73555h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
