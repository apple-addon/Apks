package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Xe extends p338q8.We {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f71586l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f71587m0;

    public Xe(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            r0 = 7
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r0, r1, r1)
            r2 = 3
            r2 = r0[r2]
            r6 = r2
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r2 = 6
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.SwipingPageHeaderActionButton r7 = (com.apple.android.music.common.SwipingPageHeaderActionButton) r7
            r2 = 1
            r2 = r0[r2]
            r8 = r2
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r2 = 5
            r2 = r0[r2]
            r9 = r2
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r2 = 4
            r2 = r0[r2]
            r10 = r2
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r3.f71587m0 = r11
            com.apple.android.music.common.views.CustomTextView r11 = r3.f71458X
            r11.setTag(r1)
            com.apple.android.music.common.SwipingPageHeaderActionButton r11 = r3.f71459Y
            r11.setTag(r1)
            android.widget.ImageView r11 = r3.f71460Z
            r11.setTag(r1)
            r11 = 0
            r11 = r0[r11]
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r11.setTag(r1)
            r11 = 2
            r11 = r0[r11]
            com.apple.android.music.common.CustomImageView r11 = (com.apple.android.music.common.CustomImageView) r11
            r3.f71586l0 = r11
            r11.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f71461a0
            r11.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f71462b0
            r11.setTag(r1)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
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
            r4.f71466f0 = r5
            monitor-enter(r4)
            long r5 = r4.f71587m0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f71587m0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 371(0x173, float:5.2E-43)
            if (r1 != r5) goto L3b
            java.lang.String r6 = (java.lang.String) r6
            r4.f71463c0 = r6
            monitor-enter(r4)
            long r5 = r4.f71587m0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f71587m0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 224(0xe0, float:3.14E-43)
            if (r1 != r5) goto L5a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71470j0 = r5
            monitor-enter(r4)
            long r5 = r4.f71587m0     // Catch: java.lang.Throwable -> L57
            r2 = 4
            long r5 = r5 | r2
            r4.f71587m0 = r5     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L57:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L75
            java.lang.String r6 = (java.lang.String) r6
            r4.f71467g0 = r6
            monitor-enter(r4)
            long r5 = r4.f71587m0     // Catch: java.lang.Throwable -> L72
            r2 = 8
            long r5 = r5 | r2
            r4.f71587m0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r5) goto L94
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71471k0 = r5
            monitor-enter(r4)
            long r5 = r4.f71587m0     // Catch: java.lang.Throwable -> L91
            r2 = 16
            long r5 = r5 | r2
            r4.f71587m0 = r5     // Catch: java.lang.Throwable -> L91
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L91:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            throw r5
        L94:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto Laf
            java.lang.String r6 = (java.lang.String) r6
            r4.f71465e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71587m0     // Catch: java.lang.Throwable -> Lac
            r2 = 32
            long r5 = r5 | r2
            r4.f71587m0 = r5     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lac:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            throw r5
        Laf:
            r1 = 26
            if (r1 != r5) goto Lca
            java.lang.String r6 = (java.lang.String) r6
            r4.f71468h0 = r6
            monitor-enter(r4)
            long r5 = r4.f71587m0     // Catch: java.lang.Throwable -> Lc7
            r2 = 64
            long r5 = r5 | r2
            r4.f71587m0 = r5     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            throw r5
        Lca:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Le5
            java.lang.String r6 = (java.lang.String) r6
            r4.f71464d0 = r6
            monitor-enter(r4)
            long r5 = r4.f71587m0     // Catch: java.lang.Throwable -> Le2
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f71587m0 = r5     // Catch: java.lang.Throwable -> Le2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            throw r5
        Le5:
            r1 = 56
            if (r1 != r5) goto L104
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f71469i0 = r5
            monitor-enter(r4)
            long r5 = r4.f71587m0     // Catch: java.lang.Throwable -> L101
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f71587m0 = r5     // Catch: java.lang.Throwable -> L101
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L101
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L101:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L101
            throw r5
        L104:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f71587m0     // Catch: java.lang.Throwable -> Lcd
            r4 = 0
            r1.f71587m0 = r4     // Catch: java.lang.Throwable -> Lcd
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lcd
            float r0 = r1.f71466f0
            java.lang.String r6 = r1.f71463c0
            boolean r7 = r1.f71470j0
            java.lang.String r10 = r1.f71467g0
            boolean r8 = r1.f71471k0
            java.lang.String r9 = r1.f71465e0
            java.lang.String r11 = r1.f71468h0
            java.lang.String r12 = r1.f71464d0
            int r13 = r1.f71469i0
            r14 = 516(0x204, double:2.55E-321)
            long r16 = r2 & r14
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = r14
            r14 = 0
            if (r16 == 0) goto L37
            if (r16 == 0) goto L32
            if (r7 == 0) goto L2f
            r15 = 2048(0x800, double:1.012E-320)
        L2d:
            long r2 = r2 | r15
            goto L32
        L2f:
            r15 = 1024(0x400, double:5.06E-321)
            goto L2d
        L32:
            if (r7 == 0) goto L35
            goto L37
        L35:
            r7 = 4
            goto L38
        L37:
            r7 = r14
        L38:
            r15 = 520(0x208, double:2.57E-321)
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r19 = 656(0x290, double:3.24E-321)
            long r19 = r2 & r19
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r20 = 544(0x220, double:2.69E-321)
            long r20 = r2 & r20
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r21 = 576(0x240, double:2.846E-321)
            long r21 = r2 & r21
            int r16 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = 768(0x300, double:3.794E-321)
            long r21 = r2 & r21
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r22 = 514(0x202, double:2.54E-321)
            long r22 = r2 & r22
            int r22 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r22 == 0) goto L62
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71458X
            I2.e.a(r4, r6)
        L62:
            if (r21 == 0) goto L6c
            com.apple.android.music.common.SwipingPageHeaderActionButton r4 = r1.f71459Y
            r5 = 0
            com.apple.android.music.common.SwipingAddDownloadStateButton.d(r4, r13, r14, r5)
            goto L6e
        L6c:
            r5 = 0
        L6e:
            long r13 = r2 & r17
            int r4 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r4 == 0) goto L79
            android.widget.ImageView r4 = r1.f71460Z
            r4.setVisibility(r7)
        L79:
            if (r16 == 0) goto L80
            com.apple.android.music.common.CustomImageView r4 = r1.f71586l0
            r4.setBackgroundColor(r11)
        L80:
            r4 = 513(0x201, double:2.535E-321)
            long r4 = r4 & r2
            r22 = 0
            int r4 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r4 == 0) goto L8e
            com.apple.android.music.common.CustomImageView r4 = r1.f71586l0
            r4.setAspectRatio(r0)
        L8e:
            if (r15 == 0) goto Lad
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            r4 = r9
            com.apple.android.music.common.CustomImageView r9 = r1.f71586l0
            com.apple.android.music.i0 r15 = com.apple.android.music.EnumC3607i0.SQUARE
            r14 = 0
            r16 = 0
            r11 = 0
            r5 = r12
            r12 = 0
            r13 = 0
            r17 = 0
            r18 = 0
            r24 = r8
            r8 = r0
            r0 = r24
            p338q8.G0.n(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto Lb0
        Lad:
            r0 = r8
            r4 = r9
            r5 = r12
        Lb0:
            if (r20 == 0) goto Lb7
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71461a0
            I2.e.a(r6, r4)
        Lb7:
            r6 = 640(0x280, double:3.16E-321)
            long r2 = r2 & r6
            r22 = 0
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto Lc5
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71462b0
            I2.e.a(r2, r5)
        Lc5:
            if (r19 == 0) goto Lcc
            com.apple.android.music.common.views.CustomTextView r1 = r1.f71462b0
            p338q8.T1.b(r1, r0, r5)
        Lcc:
            return
        Lcd:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lcd
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71587m0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71587m0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
