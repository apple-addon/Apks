package p338q8;

/* JADX INFO: renamed from: q8.z6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6228z6 extends p338q8.AbstractC6211y6 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final android.util.SparseIntArray f74031q0 = null;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final android.widget.ImageView f74032n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f74033o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f74034p0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6228z6.f74031q0 = r0
            r1 = 2131364609(0x7f0a0b01, float:1.834906E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362145(0x7f0a0161, float:1.8344062E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363402(0x7f0a064a, float:1.8346612E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public C6228z6(androidx.databinding.f r15, android.view.View r16) {
            r14 = this;
            r2 = r16
            android.util.SparseIntArray r0 = p338q8.C6228z6.f74031q0
            r1 = 11
            r12 = 0
            java.lang.Object[] r13 = androidx.databinding.ViewDataBinding.C(r15, r2, r1, r12, r0)
            r0 = 4
            r0 = r13[r0]
            r3 = r0
            com.google.android.material.card.MaterialCardView r3 = (com.google.android.material.card.MaterialCardView) r3
            r0 = 9
            r0 = r13[r0]
            r4 = r0
            android.view.View r4 = (android.view.View) r4
            r0 = 0
            r0 = r13[r0]
            r5 = r0
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r0 = 1
            r0 = r13[r0]
            r6 = r0
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r0 = 7
            r0 = r13[r0]
            r7 = r0
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r0 = 10
            r0 = r13[r0]
            r8 = r0
            android.widget.ImageButton r8 = (android.widget.ImageButton) r8
            r0 = 2
            r0 = r13[r0]
            r9 = r0
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r0 = 8
            r0 = r13[r0]
            r10 = r0
            android.view.View r10 = (android.view.View) r10
            r0 = 3
            r0 = r13[r0]
            r11 = r0
            android.view.TextureView r11 = (android.view.TextureView) r11
            r0 = r14
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r3 = -1
            r14.f74034p0 = r3
            com.google.android.material.card.MaterialCardView r15 = r14.f73918X
            r15.setTag(r12)
            android.widget.FrameLayout r15 = r14.f73920Z
            r15.setTag(r12)
            android.widget.FrameLayout r15 = r14.f73921a0
            r15.setTag(r12)
            com.apple.android.music.common.views.CustomTextView r15 = r14.f73922b0
            r15.setTag(r12)
            r15 = 5
            r15 = r13[r15]
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            r14.f74032n0 = r15
            r15.setTag(r12)
            r15 = 6
            r15 = r13[r15]
            com.apple.android.music.common.views.CustomTextView r15 = (com.apple.android.music.common.views.CustomTextView) r15
            r14.f74033o0 = r15
            r15.setTag(r12)
            com.apple.android.music.common.CustomImageView r15 = r14.f73924d0
            r15.setTag(r12)
            android.view.TextureView r15 = r14.f73926f0
            r15.setTag(r12)
            r15 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r15, r14)
            r14.x()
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
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f73928h0 = r6
            monitor-enter(r4)
            long r5 = r4.f74034p0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f74034p0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 460(0x1cc, float:6.45E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f73929i0 = r6
            monitor-enter(r4)
            long r5 = r4.f74034p0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f74034p0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 431(0x1af, float:6.04E-43)
            if (r1 != r5) goto L56
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f73931k0 = r5
            monitor-enter(r4)
            long r5 = r4.f74034p0     // Catch: java.lang.Throwable -> L53
            r2 = 4
            long r5 = r5 | r2
            r4.f74034p0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 20
            if (r1 != r5) goto L71
            java.lang.String r6 = (java.lang.String) r6
            r4.f73933m0 = r6
            monitor-enter(r4)
            long r5 = r4.f74034p0     // Catch: java.lang.Throwable -> L6e
            r2 = 8
            long r5 = r5 | r2
            r4.f74034p0 = r5     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r5
        L71:
            r1 = 192(0xc0, float:2.69E-43)
            if (r1 != r5) goto L90
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f73932l0 = r5
            monitor-enter(r4)
            long r5 = r4.f74034p0     // Catch: java.lang.Throwable -> L8d
            r2 = 16
            long r5 = r5 | r2
            r4.f74034p0 = r5     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L8d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            throw r5
        L90:
            r1 = 26
            if (r1 != r5) goto Lab
            java.lang.String r6 = (java.lang.String) r6
            r4.f73930j0 = r6
            monitor-enter(r4)
            long r5 = r4.f74034p0     // Catch: java.lang.Throwable -> La8
            r2 = 32
            long r5 = r5 | r2
            r4.f74034p0 = r5     // Catch: java.lang.Throwable -> La8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            throw r5
        Lab:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Lc6
            java.lang.String r6 = (java.lang.String) r6
            r4.f73927g0 = r6
            monitor-enter(r4)
            long r5 = r4.f74034p0     // Catch: java.lang.Throwable -> Lc3
            r2 = 64
            long r5 = r5 | r2
            r4.f74034p0 = r5     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            throw r5
        Lc6:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f74034p0     // Catch: java.lang.Throwable -> Lf1
            r4 = 0
            r1.f74034p0 = r4     // Catch: java.lang.Throwable -> Lf1
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r8 = r1.f73928h0
            java.lang.String r0 = r1.f73929i0
            int r6 = r1.f73931k0
            java.lang.String r7 = r1.f73933m0
            int r9 = r1.f73932l0
            java.lang.String r10 = r1.f73930j0
            java.lang.String r11 = r1.f73927g0
            r17 = 130(0x82, double:6.4E-322)
            long r12 = r2 & r17
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 8
            r14 = 0
            if (r12 == 0) goto L36
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r12 == 0) goto L32
            if (r0 == 0) goto L2f
            r15 = 2048(0x800, double:1.012E-320)
        L2d:
            long r2 = r2 | r15
            goto L32
        L2f:
            r15 = 1024(0x400, double:5.06E-321)
            goto L2d
        L32:
            if (r0 == 0) goto L36
            r0 = r13
            goto L37
        L36:
            r0 = r14
        L37:
            r15 = 136(0x88, double:6.7E-322)
            long r19 = r2 & r15
            int r12 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r12 == 0) goto L52
            boolean r19 = android.text.TextUtils.isEmpty(r7)
            if (r12 == 0) goto L4f
            if (r19 == 0) goto L4c
            r20 = 512(0x200, double:2.53E-321)
        L49:
            long r2 = r2 | r20
            goto L4f
        L4c:
            r20 = 256(0x100, double:1.265E-321)
            goto L49
        L4f:
            if (r19 == 0) goto L52
            goto L53
        L52:
            r13 = r14
        L53:
            r19 = 144(0x90, double:7.1E-322)
            long r19 = r2 & r19
            int r12 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r19 = 160(0xa0, double:7.9E-322)
            long r19 = r2 & r19
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L66
            int r10 = com.apple.android.music.utils.F.o(r10)
            goto L67
        L66:
            r10 = r14
        L67:
            r20 = 192(0xc0, double:9.5E-322)
            long r20 = r2 & r20
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L7c
            com.google.android.material.card.MaterialCardView r15 = r1.f73918X
            r15.setVisibility(r13)
            com.apple.android.music.common.views.CustomTextView r13 = r1.f74033o0
            I2.e.a(r13, r7)
        L7c:
            if (r12 == 0) goto L83
            android.widget.FrameLayout r7 = r1.f73921a0
            r7.setVisibility(r9)
        L83:
            if (r20 == 0) goto L94
            com.apple.android.music.common.views.CustomTextView r7 = r1.f73922b0
            I2.e.a(r7, r11)
            int r7 = androidx.databinding.ViewDataBinding.f30553L
            r9 = 4
            if (r7 < r9) goto L94
            com.apple.android.music.common.CustomImageView r7 = r1.f73924d0
            r7.setContentDescription(r11)
        L94:
            r11 = 132(0x84, double:6.5E-322)
            long r11 = r11 & r2
            int r7 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r7 == 0) goto Lb4
            com.apple.android.music.common.views.CustomTextView r7 = r1.f73922b0
            r7.setTextColor(r6)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f74033o0
            r7.setTextColor(r6)
            int r7 = androidx.databinding.ViewDataBinding.f30553L
            r9 = 21
            if (r7 < r9) goto Lb4
            android.widget.ImageView r7 = r1.f74032n0
            android.content.res.ColorStateList r6 = android.content.res.ColorStateList.valueOf(r6)
            r7.setImageTintList(r6)
        Lb4:
            if (r19 == 0) goto Lc0
            com.apple.android.music.common.CustomImageView r6 = r1.f73924d0
            android.graphics.drawable.ColorDrawable r7 = new android.graphics.drawable.ColorDrawable
            r7.<init>(r10)
            r6.setBackground(r7)
        Lc0:
            r6 = 128(0x80, double:6.3E-322)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto Lcc
            com.apple.android.music.common.CustomImageView r6 = r1.f73924d0
            r6.setDefaultBackgroundVisible(r14)
        Lcc:
            r6 = 129(0x81, double:6.37E-322)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto Le5
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f73924d0
            r15 = 0
            r16 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Le5:
            long r2 = r2 & r17
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lf0
            android.view.TextureView r1 = r1.f73926f0
            r1.setVisibility(r0)
        Lf0:
            return
        Lf1:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lf1
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f74034p0     // Catch: java.lang.Throwable -> Lc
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
            r2.f74034p0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
