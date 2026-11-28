package p338q8;

/* JADX INFO: renamed from: q8.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5854d4 extends p338q8.AbstractC5837c4 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f72116i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final android.widget.Space f72117j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72118k0;

    public C5854d4(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            r0 = 6
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r0, r1, r1)
            r2 = 4
            r2 = r0[r2]
            r6 = r2
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r2 = 5
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r2 = 2
            r2 = r0[r2]
            r8 = r2
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = r9
            r4 = r10
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = -1
            r3.f72118k0 = r9
            com.apple.android.music.common.views.CustomTextView r9 = r3.f71977X
            r9.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r9 = r3.f71978Y
            r9.setTag(r1)
            r9 = 0
            r9 = r0[r9]
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            r9.setTag(r1)
            r9 = 1
            r9 = r0[r9]
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r3.f72116i0 = r9
            r9.setTag(r1)
            r9 = 3
            r9 = r0[r9]
            android.widget.Space r9 = (android.widget.Space) r9
            r3.f72117j0 = r9
            r9.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r9 = r3.f71979Z
            r9.setTag(r1)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r9, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 186(0xba, float:2.6E-43)
            if (r1 != r5) goto L20
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f71985f0 = r5
            monitor-enter(r4)
            long r5 = r4.f72118k0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f72118k0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 224(0xe0, float:3.14E-43)
            if (r1 != r5) goto L3f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71986g0 = r5
            monitor-enter(r4)
            long r5 = r4.f72118k0     // Catch: java.lang.Throwable -> L3c
            r2 = 2
            long r5 = r5 | r2
            r4.f72118k0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L49
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            return r0
        L49:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L64
            java.lang.String r6 = (java.lang.String) r6
            r4.f71984e0 = r6
            monitor-enter(r4)
            long r5 = r4.f72118k0     // Catch: java.lang.Throwable -> L61
            r2 = 8
            long r5 = r5 | r2
            r4.f72118k0 = r5     // Catch: java.lang.Throwable -> L61
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L61:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            throw r5
        L64:
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r5) goto L83
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71987h0 = r5
            monitor-enter(r4)
            long r5 = r4.f72118k0     // Catch: java.lang.Throwable -> L80
            r2 = 16
            long r5 = r5 | r2
            r4.f72118k0 = r5     // Catch: java.lang.Throwable -> L80
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L80
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L80:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L80
            throw r5
        L83:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L9e
            java.lang.String r6 = (java.lang.String) r6
            r4.f71982c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72118k0     // Catch: java.lang.Throwable -> L9b
            r2 = 32
            long r5 = r5 | r2
            r4.f72118k0 = r5     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L9b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9b
            throw r5
        L9e:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto Lb9
            java.lang.String r6 = (java.lang.String) r6
            r4.f71981b0 = r6
            monitor-enter(r4)
            long r5 = r4.f72118k0     // Catch: java.lang.Throwable -> Lb6
            r2 = 64
            long r5 = r5 | r2
            r4.f72118k0 = r5     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb6
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lb6:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb6
            throw r5
        Lb9:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto Ld4
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f71983d0 = r6
            monitor-enter(r4)
            long r5 = r4.f72118k0     // Catch: java.lang.Throwable -> Ld1
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f72118k0 = r5     // Catch: java.lang.Throwable -> Ld1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld1
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Ld1:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld1
            throw r5
        Ld4:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Lef
            java.lang.String r6 = (java.lang.String) r6
            r4.f71980a0 = r6
            monitor-enter(r4)
            long r5 = r4.f72118k0     // Catch: java.lang.Throwable -> Lec
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f72118k0 = r5     // Catch: java.lang.Throwable -> Lec
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lec
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lec:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lec
            throw r5
        Lef:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r31 = this;
            r1 = r31
            monitor-enter(r31)
            long r2 = r1.f72118k0     // Catch: java.lang.Throwable -> L14d
            r4 = 0
            r1.f72118k0 = r4     // Catch: java.lang.Throwable -> L14d
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L14d
            float r0 = r1.f71985f0
            boolean r6 = r1.f71986g0
            java.lang.String r9 = r1.f71984e0
            boolean r7 = r1.f71987h0
            java.lang.String r8 = r1.f71982c0
            java.lang.String r10 = r1.f71981b0
            java.lang.Integer r11 = r1.f71983d0
            java.lang.String r12 = r1.f71980a0
            r13 = 648(0x288, double:3.2E-321)
            long r15 = r2 & r13
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r18 = 640(0x280, double:3.16E-321)
            r16 = 0
            r17 = 1
            r20 = 0
            if (r15 == 0) goto L75
            int r11 = androidx.databinding.ViewDataBinding.e0(r11)
            long r21 = r2 & r18
            int r15 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = r4
            if (r15 == 0) goto L53
            r4 = 3
            if (r11 != r4) goto L3c
            r4 = r17
            goto L3e
        L3c:
            r4 = r20
        L3e:
            if (r15 == 0) goto L4c
            if (r4 == 0) goto L48
            r23 = 131072(0x20000, double:6.4758E-319)
        L45:
            long r2 = r2 | r23
            goto L4c
        L48:
            r23 = 65536(0x10000, double:3.2379E-319)
            goto L45
        L4c:
            if (r4 == 0) goto L50
            r4 = 2
            goto L55
        L50:
            r4 = r17
            goto L55
        L53:
            r4 = r20
        L55:
            r5 = 6
            if (r11 != r5) goto L5b
            r5 = r17
            goto L5d
        L5b:
            r5 = r20
        L5d:
            long r23 = r2 & r13
            int r11 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r11 == 0) goto L6d
            if (r5 == 0) goto L6a
            r23 = 8192(0x2000, double:4.0474E-320)
        L67:
            long r2 = r2 | r23
            goto L6d
        L6a:
            r23 = 4096(0x1000, double:2.0237E-320)
            goto L67
        L6d:
            if (r5 == 0) goto L72
            com.apple.android.music.i0 r5 = com.apple.android.music.EnumC3607i0.CIRCLE
            goto L7b
        L72:
            com.apple.android.music.i0 r5 = com.apple.android.music.EnumC3607i0.SQUARE
            goto L7b
        L75:
            r21 = r4
            r5 = r16
            r4 = r20
        L7b:
            r23 = 544(0x220, double:2.69E-321)
            long r25 = r2 & r23
            int r11 = (r25 > r21 ? 1 : (r25 == r21 ? 0 : -1))
            r15 = 8
            if (r11 == 0) goto La1
            if (r8 != 0) goto L8a
            r25 = r17
            goto L8c
        L8a:
            r25 = r20
        L8c:
            if (r11 == 0) goto L9a
            if (r25 == 0) goto L96
            r26 = 557056(0x88000, double:2.75222E-318)
        L93:
            long r2 = r2 | r26
            goto L9a
        L96:
            r26 = 278528(0x44000, double:1.37611E-318)
            goto L93
        L9a:
            if (r25 == 0) goto L9e
            r11 = r15
            goto La5
        L9e:
            r11 = r20
            goto La5
        La1:
            r11 = r20
            r25 = r11
        La5:
            r26 = 576(0x240, double:2.846E-321)
            long r28 = r2 & r26
            int r28 = (r28 > r21 ? 1 : (r28 == r21 ? 0 : -1))
            if (r28 == 0) goto Lc2
            if (r10 != 0) goto Lb0
            goto Lb2
        Lb0:
            r17 = r20
        Lb2:
            if (r28 == 0) goto Lbe
            if (r17 == 0) goto Lbb
            r28 = 2048(0x800, double:1.012E-320)
        Lb8:
            long r2 = r2 | r28
            goto Lbe
        Lbb:
            r28 = 1024(0x400, double:5.06E-321)
            goto Lb8
        Lbe:
            if (r17 == 0) goto Lc2
            r20 = r15
        Lc2:
            r15 = r20
            long r23 = r2 & r23
            int r17 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r17 == 0) goto Ld2
            if (r25 == 0) goto Lce
            java.lang.String r8 = ""
        Lce:
            android.text.Spanned r16 = android.text.Html.fromHtml(r8)
        Ld2:
            r8 = r16
            long r23 = r2 & r26
            int r16 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            r23 = r13
            if (r16 == 0) goto Leb
            com.apple.android.music.common.views.CustomTextView r13 = r1.f71977X
            I2.e.a(r13, r10)
            com.apple.android.music.common.views.CustomTextView r10 = r1.f71977X
            r10.setVisibility(r15)
            android.widget.Space r10 = r1.f72117j0
            r10.setVisibility(r15)
        Leb:
            if (r17 == 0) goto Lf7
            com.apple.android.music.common.views.CustomTextView r10 = r1.f71978Y
            I2.e.a(r10, r8)
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71978Y
            r8.setVisibility(r11)
        Lf7:
            r10 = 513(0x201, double:2.535E-321)
            long r10 = r10 & r2
            int r8 = (r10 > r21 ? 1 : (r10 == r21 ? 0 : -1))
            if (r8 == 0) goto L103
            com.apple.android.music.common.CustomImageView r8 = r1.f72116i0
            r8.setAspectRatio(r0)
        L103:
            long r10 = r2 & r23
            int r0 = (r10 > r21 ? 1 : (r10 == r21 ? 0 : -1))
            if (r0 == 0) goto L127
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r8 = r1.f72116i0
            r13 = 0
            r15 = 0
            r10 = 0
            r11 = 0
            r14 = r12
            r12 = 0
            r16 = 0
            r17 = 0
            r30 = r7
            r7 = r0
            r0 = r30
            r30 = r14
            r14 = r5
            r5 = r30
            p338q8.G0.n(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L129
        L127:
            r0 = r7
            r5 = r12
        L129:
            long r7 = r2 & r18
            int r7 = (r7 > r21 ? 1 : (r7 == r21 ? 0 : -1))
            if (r7 == 0) goto L134
            com.apple.android.music.common.views.CustomTextView r7 = r1.f71979Z
            r7.setMaxLines(r4)
        L134:
            r7 = 768(0x300, double:3.794E-321)
            long r7 = r7 & r2
            int r4 = (r7 > r21 ? 1 : (r7 == r21 ? 0 : -1))
            if (r4 == 0) goto L140
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71979Z
            I2.e.a(r4, r5)
        L140:
            r7 = 786(0x312, double:3.883E-321)
            long r2 = r2 & r7
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto L14c
            com.apple.android.music.common.views.CustomTextView r1 = r1.f71979Z
            p338q8.T1.a(r1, r0, r6, r5)
        L14c:
            return
        L14d:
            r0 = move-exception
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L14d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72118k0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 512(0x200, double:2.53E-321)
            r2.f72118k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
