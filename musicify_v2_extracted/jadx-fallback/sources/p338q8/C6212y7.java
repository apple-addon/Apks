package p338q8;

/* JADX INFO: renamed from: q8.y7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6212y7 extends p338q8.AbstractC6195x7 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.FrameLayout f73934f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f73935g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73936h0;

    public C6212y7(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            r0 = 8
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r0, r1, r1)
            r2 = 5
            r2 = r0[r2]
            r5 = r2
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r2 = 7
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r2 = 6
            r2 = r0[r2]
            r8 = r2
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r2 = 1
            r2 = r0[r2]
            r9 = r2
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r2 = 3
            r2 = r0[r2]
            r10 = r2
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3 = r11
            r6 = r12
            r4 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r3.f73936h0 = r11
            android.widget.ImageView r11 = r3.f73841X
            r11.setTag(r1)
            com.apple.android.music.common.CustomImageView r11 = r3.f73842Y
            r11.setTag(r1)
            r11 = 0
            r11 = r0[r11]
            android.widget.FrameLayout r11 = (android.widget.FrameLayout) r11
            r11.setTag(r1)
            r11 = 2
            r11 = r0[r11]
            android.widget.FrameLayout r11 = (android.widget.FrameLayout) r11
            r3.f73934f0 = r11
            r11.setTag(r1)
            r11 = 4
            r11 = r0[r11]
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r3.f73935g0 = r11
            r11.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f73843Z
            r11.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f73844a0
            r11.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f73845b0
            r11.setTag(r1)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r11, r3)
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
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 311(0x137, float:4.36E-43)
            r1 = 1
            if (r0 != r3) goto La
            a8.d$a r4 = (a8.d.a) r4
            r2.f73847d0 = r4
            return r1
        La:
            r0 = 290(0x122, float:4.06E-43)
            if (r0 != r3) goto L14
            a8.a r4 = (p010a8.a) r4
            r2.o0(r4)
            return r1
        L14:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f73936h0     // Catch: java.lang.Throwable -> L176
            r4 = 0
            r1.f73936h0 = r4     // Catch: java.lang.Throwable -> L176
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L176
            a8.a r0 = r1.f73846c0
            r6 = 6
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 8192(0x2000, double:4.0474E-320)
            r11 = 0
            r12 = 4
            r14 = 8
            r15 = 0
            if (r8 == 0) goto Le5
            if (r0 == 0) goto L32
            java.lang.String r11 = r0.f28849b
            r16 = r4
            int r4 = r0.f28851d
            java.util.ArrayList r5 = r0.f28850c
            if (r5 == 0) goto L2b
            r5 = 1
        L28:
            r18 = r6
            goto L2d
        L2b:
            r5 = r15
            goto L28
        L2d:
            boolean r6 = r0.f28853f
            boolean r7 = r0.f28848a
            goto L3a
        L32:
            r16 = r4
            r18 = r6
            r4 = r15
            r5 = r4
            r6 = r5
            r7 = r6
        L3a:
            if (r8 == 0) goto L48
            if (r5 == 0) goto L44
            r20 = 1130496(0x114000, double:5.58539E-318)
        L41:
            long r2 = r2 | r20
            goto L48
        L44:
            r20 = 565248(0x8a000, double:2.792696E-318)
            goto L41
        L48:
            long r20 = r2 & r18
            int r8 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r8 == 0) goto L58
            if (r6 == 0) goto L55
            r20 = 1024(0x400, double:5.06E-321)
        L52:
            long r2 = r2 | r20
            goto L58
        L55:
            r20 = 512(0x200, double:2.53E-321)
            goto L52
        L58:
            long r20 = r2 & r9
            int r8 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r8 == 0) goto L68
            if (r6 == 0) goto L65
            r20 = 4096(0x1000, double:2.0237E-320)
        L62:
            long r2 = r2 | r20
            goto L68
        L65:
            r20 = 2048(0x800, double:1.012E-320)
            goto L62
        L68:
            long r20 = r2 & r18
            int r8 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r8 == 0) goto L78
            if (r7 == 0) goto L75
            r20 = 16
        L72:
            long r2 = r2 | r20
            goto L78
        L75:
            r20 = 8
            goto L72
        L78:
            java.lang.String r8 = " "
            java.lang.String r8 = A.c.d(r11, r8)
            if (r4 <= 0) goto L83
            r20 = 1
            goto L85
        L83:
            r20 = r15
        L85:
            if (r5 == 0) goto L8a
            r21 = r15
            goto L8c
        L8a:
            r21 = r14
        L8c:
            if (r6 == 0) goto L91
            r22 = r15
            goto L93
        L91:
            r22 = r14
        L93:
            r23 = r9
            com.apple.android.music.common.views.CustomTextView r9 = r1.f73845b0
            android.content.res.Resources r9 = r9.getResources()
            if (r7 == 0) goto La5
            r10 = 2132019472(0x7f140910, float:1.967728E38)
        La0:
            java.lang.String r9 = r9.getString(r10)
            goto La9
        La5:
            r10 = 2132020095(0x7f140b7f, float:1.9678543E38)
            goto La0
        La9:
            long r25 = r2 & r18
            int r10 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            if (r10 == 0) goto Lb9
            if (r20 == 0) goto Lb6
            r25 = 64
        Lb3:
            long r2 = r2 | r25
            goto Lb9
        Lb6:
            r25 = 32
            goto Lb3
        Lb9:
            long r25 = r2 & r18
            int r10 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            if (r10 == 0) goto Lc9
            if (r7 != 0) goto Lc6
            r25 = 256(0x100, double:1.265E-321)
        Lc3:
            long r2 = r2 | r25
            goto Lc9
        Lc6:
            r25 = 128(0x80, double:6.3E-322)
            goto Lc3
        Lc9:
            if (r20 == 0) goto Lcd
            r10 = r15
            goto Lce
        Lcd:
            r10 = r12
        Lce:
            java.lang.Object[] r13 = new java.lang.Object[r15]
            java.lang.String r9 = java.lang.String.format(r9, r13)
            if (r7 != 0) goto Ld8
            r7 = r12
            goto Ld9
        Ld8:
            r7 = r15
        Ld9:
            java.lang.String r8 = A.c.d(r8, r9)
            r9 = r11
            r11 = r8
            r8 = r9
            r9 = r21
            r13 = r22
            goto Lf3
        Le5:
            r16 = r4
            r18 = r6
            r23 = r9
            r8 = r11
            r4 = r15
            r5 = r4
            r6 = r5
            r7 = r6
            r9 = r7
            r10 = r9
            r13 = r10
        Lf3:
            long r21 = r2 & r23
            int r21 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r21 == 0) goto Lfd
            if (r6 == 0) goto Lfd
            r6 = r14
            goto Lfe
        Lfd:
            r6 = r15
        Lfe:
            r21 = 32768(0x8000, double:1.61895E-319)
            long r21 = r2 & r21
            int r21 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r21 == 0) goto L10c
            if (r0 == 0) goto L10c
            boolean r0 = r0.f28854g
            goto L10d
        L10c:
            r0 = r15
        L10d:
            long r21 = r2 & r18
            int r21 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r21 == 0) goto L12c
            if (r5 == 0) goto L116
            r6 = r14
        L116:
            if (r5 == 0) goto L119
            r0 = 1
        L119:
            if (r21 == 0) goto L127
            if (r0 == 0) goto L123
            r20 = 262144(0x40000, double:1.295163E-318)
        L120:
            long r2 = r2 | r20
            goto L127
        L123:
            r20 = 131072(0x20000, double:6.4758E-319)
            goto L120
        L127:
            if (r0 == 0) goto L12a
            r14 = r15
        L12a:
            r15 = r14
            goto L12d
        L12c:
            r6 = r15
        L12d:
            long r2 = r2 & r18
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L175
            android.widget.ImageView r0 = r1.f73841X
            r0.setVisibility(r7)
            com.apple.android.music.common.CustomImageView r0 = r1.f73842Y
            java.text.DateFormat r2 = p338q8.G0.f69971a
            r0.setImageResource(r4)
            com.apple.android.music.common.CustomImageView r0 = r1.f73842Y
            r0.setVisibility(r10)
            android.widget.FrameLayout r0 = r1.f73934f0
            r0.setVisibility(r15)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f73935g0
            r0.setVisibility(r13)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73843Z
            I2.e.a(r0, r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73844a0
            I2.e.a(r0, r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73844a0
            r0.setVisibility(r6)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73845b0
            I2.e.a(r0, r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73845b0
            r0.setVisibility(r9)
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            if (r0 < r12) goto L175
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73844a0
            r0.setContentDescription(r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73845b0
            r0.setContentDescription(r11)
        L175:
            return
        L176:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L176
            throw r0
    }

    @Override // p338q8.AbstractC6195x7
    public final void o0(p010a8.a r5) {
            r4 = this;
            r4.f73846c0 = r5
            monitor-enter(r4)
            long r0 = r4.f73936h0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73936h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 290(0x122, float:4.06E-43)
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
            long r0 = r4.f73936h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 4
            r2.f73936h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
