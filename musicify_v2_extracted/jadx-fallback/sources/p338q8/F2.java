package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F2 extends p338q8.E2 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69906l0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f69907k0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.F2.f69906l0 = r0
            r1 = 2131362073(0x7f0a0119, float:1.8343916E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362449(0x7f0a0291, float:1.8344679E38)
            r2 = 6
            r0.put(r1, r2)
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
            r0 = 38
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 39
            if (r0 != r3) goto L15
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.p0(r4)
            return r1
        L15:
            r0 = 148(0x94, float:2.07E-43)
            if (r0 != r3) goto L1f
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.q0(r4)
            return r1
        L1f:
            r0 = 431(0x1af, float:6.04E-43)
            if (r0 != r3) goto L29
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.r0(r4)
            return r1
        L29:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L33
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        L33:
            r0 = 191(0xbf, float:2.68E-43)
            if (r0 != r3) goto L3d
            java.lang.String[] r4 = (java.lang.String[]) r4
            r2.setImageUrls(r4)
            return r1
        L3d:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r45 = this;
            r1 = r45
            monitor-enter(r45)
            long r2 = r1.f69907k0     // Catch: java.lang.Throwable -> L1b6
            r4 = 0
            r1.f69907k0 = r4     // Catch: java.lang.Throwable -> L1b6
            monitor-exit(r45)     // Catch: java.lang.Throwable -> L1b6
            java.lang.Integer r0 = r1.f69844f0
            android.graphics.drawable.Drawable r6 = r1.f69845g0
            android.graphics.drawable.Drawable r7 = r1.f69846h0
            java.lang.Integer r8 = r1.f69847i0
            java.lang.String r9 = r1.f69843e0
            java.lang.String[] r10 = r1.f69848j0
            r11 = 65
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 8
            r15 = 1
            r16 = 0
            if (r13 == 0) goto L3f
            if (r0 == 0) goto L28
            r17 = r15
            goto L2a
        L28:
            r17 = r16
        L2a:
            if (r13 == 0) goto L38
            if (r17 == 0) goto L34
            r18 = 327680(0x50000, double:1.618954E-318)
        L31:
            long r2 = r2 | r18
            goto L38
        L34:
            r18 = 163840(0x28000, double:8.09477E-319)
            goto L31
        L38:
            if (r17 == 0) goto L3d
            r13 = r16
            goto L43
        L3d:
            r13 = r14
            goto L43
        L3f:
            r13 = r16
            r17 = r13
        L43:
            r18 = 70
            long r20 = r2 & r18
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r21 = 256(0x100, double:1.265E-321)
            if (r20 == 0) goto L60
            if (r6 != 0) goto L52
            r23 = r15
            goto L54
        L52:
            r23 = r16
        L54:
            if (r20 == 0) goto L62
            if (r23 == 0) goto L5b
            long r2 = r2 | r21
            goto L62
        L5b:
            r24 = 128(0x80, double:6.3E-322)
            long r2 = r2 | r24
            goto L62
        L60:
            r23 = r16
        L62:
            r24 = 72
            long r26 = r2 & r24
            int r20 = (r26 > r4 ? 1 : (r26 == r4 ? 0 : -1))
            if (r20 == 0) goto L6f
            int r8 = androidx.databinding.ViewDataBinding.e0(r8)
            goto L71
        L6f:
            r8 = r16
        L71:
            r26 = 96
            long r28 = r2 & r26
            int r20 = (r28 > r4 ? 1 : (r28 == r4 ? 0 : -1))
            r28 = 1048576(0x100000, double:5.180654E-318)
            if (r20 == 0) goto Lcb
            if (r10 != 0) goto L81
            r30 = r15
            goto L83
        L81:
            r30 = r16
        L83:
            if (r20 == 0) goto L8f
            if (r30 == 0) goto L8c
            r31 = 4096(0x1000, double:2.0237E-320)
        L89:
            long r2 = r2 | r31
            goto L8f
        L8c:
            r31 = 2048(0x800, double:1.012E-320)
            goto L89
        L8f:
            r31 = r4
            if (r10 == 0) goto L95
            int r4 = r10.length
            goto L97
        L95:
            r4 = r16
        L97:
            if (r30 == 0) goto L9b
            r5 = r14
            goto L9d
        L9b:
            r5 = r16
        L9d:
            if (r4 <= r15) goto La2
            r20 = r15
            goto La4
        La2:
            r20 = r16
        La4:
            if (r4 != r15) goto La8
            r4 = r15
            goto Laa
        La8:
            r4 = r16
        Laa:
            long r33 = r2 & r26
            int r30 = (r33 > r31 ? 1 : (r33 == r31 ? 0 : -1))
            if (r30 == 0) goto Lba
            if (r20 == 0) goto Lb7
            r33 = 1024(0x400, double:5.06E-321)
        Lb4:
            long r2 = r2 | r33
            goto Lba
        Lb7:
            r33 = 512(0x200, double:2.53E-321)
            goto Lb4
        Lba:
            long r33 = r2 & r26
            int r30 = (r33 > r31 ? 1 : (r33 == r31 ? 0 : -1))
            if (r30 == 0) goto Ld2
            if (r4 == 0) goto Lc5
            long r2 = r2 | r28
            goto Ld2
        Lc5:
            r33 = 524288(0x80000, double:2.590327E-318)
            long r2 = r2 | r33
            goto Ld2
        Lcb:
            r31 = r4
            r4 = r16
            r5 = r4
            r20 = r5
        Ld2:
            long r33 = r2 & r26
            int r30 = (r33 > r31 ? 1 : (r33 == r31 ? 0 : -1))
            r33 = 0
            if (r30 == 0) goto Le4
            if (r20 == 0) goto Ldf
            r20 = r10
            goto Le1
        Ldf:
            r20 = r33
        Le1:
            r37 = r20
            goto Le6
        Le4:
            r37 = r33
        Le6:
            long r28 = r2 & r28
            int r20 = (r28 > r31 ? 1 : (r28 == r31 ? 0 : -1))
            if (r20 == 0) goto Lf5
            if (r10 == 0) goto Lf5
            java.lang.Object r10 = androidx.databinding.ViewDataBinding.r(r10)
            java.lang.String r10 = (java.lang.String) r10
            goto Lf7
        Lf5:
            r10 = r33
        Lf7:
            long r20 = r2 & r21
            int r20 = (r20 > r31 ? 1 : (r20 == r31 ? 0 : -1))
            if (r20 == 0) goto L111
            if (r7 != 0) goto L100
            goto L102
        L100:
            r15 = r16
        L102:
            if (r20 == 0) goto L10e
            if (r15 == 0) goto L10b
            r20 = 16384(0x4000, double:8.095E-320)
        L108:
            long r2 = r2 | r20
            goto L10e
        L10b:
            r20 = 8192(0x2000, double:4.0474E-320)
            goto L108
        L10e:
            if (r15 == 0) goto L111
            goto L113
        L111:
            r14 = r16
        L113:
            long r11 = r11 & r2
            int r11 = (r11 > r31 ? 1 : (r11 == r31 ? 0 : -1))
            if (r11 == 0) goto L126
            if (r17 == 0) goto L11f
            int r0 = r0.intValue()
            goto L121
        L11f:
            r0 = r16
        L121:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L128
        L126:
            r0 = r33
        L128:
            long r17 = r2 & r18
            int r12 = (r17 > r31 ? 1 : (r17 == r31 ? 0 : -1))
            if (r12 == 0) goto L132
            if (r23 == 0) goto L132
            r16 = r14
        L132:
            r14 = r16
            long r15 = r2 & r26
            int r15 = (r15 > r31 ? 1 : (r15 == r31 ? 0 : -1))
            if (r15 == 0) goto L13e
            if (r4 == 0) goto L13e
            r33 = r10
        L13e:
            r36 = r33
            r16 = 66
            long r16 = r2 & r16
            int r4 = (r16 > r31 ? 1 : (r16 == r31 ? 0 : -1))
            if (r4 == 0) goto L14d
            android.widget.ImageView r4 = r1.f69836X
            r4.setBackground(r6)
        L14d:
            r16 = 68
            long r16 = r2 & r16
            int r4 = (r16 > r31 ? 1 : (r16 == r31 ? 0 : -1))
            if (r4 == 0) goto L160
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            r6 = 23
            if (r4 < r6) goto L160
            android.widget.ImageView r4 = r1.f69836X
            r4.setForeground(r7)
        L160:
            if (r12 == 0) goto L167
            android.widget.ImageView r4 = r1.f69836X
            r4.setVisibility(r14)
        L167:
            if (r11 == 0) goto L17c
            android.view.View r4 = r1.f69838Z
            int r0 = r0.intValue()
            android.graphics.drawable.ColorDrawable r6 = new android.graphics.drawable.ColorDrawable
            r6.<init>(r0)
            r4.setBackground(r6)
            android.view.View r0 = r1.f69838Z
            r0.setVisibility(r13)
        L17c:
            if (r15 == 0) goto L19e
            com.apple.android.music.common.CustomImageView r0 = r1.f69841c0
            r0.setVisibility(r5)
            androidx.databinding.f r0 = r1.f30570k
            r34 = r0
            q8.w0 r34 = (p338q8.InterfaceC6171w0) r34
            com.apple.android.music.common.CustomImageView r0 = r1.f69841c0
            r41 = 0
            r42 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r43 = 0
            r44 = 0
            r35 = r0
            p338q8.G0.n(r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44)
        L19e:
            r4 = 80
            long r4 = r4 & r2
            int r0 = (r4 > r31 ? 1 : (r4 == r31 ? 0 : -1))
            if (r0 == 0) goto L1aa
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69842d0
            I2.e.a(r0, r9)
        L1aa:
            long r2 = r2 & r24
            int r0 = (r2 > r31 ? 1 : (r2 == r31 ? 0 : -1))
            if (r0 == 0) goto L1b5
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69842d0
            r0.setTextColor(r8)
        L1b5:
            return
        L1b6:
            r0 = move-exception
            monitor-exit(r45)     // Catch: java.lang.Throwable -> L1b6
            throw r0
    }

    @Override // p338q8.E2
    public final void o0(java.lang.Integer r5) {
            r4 = this;
            r4.f69844f0 = r5
            monitor-enter(r4)
            long r0 = r4.f69907k0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f69907k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 38
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.E2
    public final void p0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f69845g0 = r5
            monitor-enter(r4)
            long r0 = r4.f69907k0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f69907k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 39
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.E2
    public final void q0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f69846h0 = r5
            monitor-enter(r4)
            long r0 = r4.f69907k0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f69907k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 148(0x94, float:2.07E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.E2
    public final void r0(java.lang.Integer r5) {
            r4 = this;
            r4.f69847i0 = r5
            monitor-enter(r4)
            long r0 = r4.f69907k0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f69907k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 431(0x1af, float:6.04E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.E2
    public final void setImageUrls(java.lang.String[] r5) {
            r4 = this;
            r4.f69848j0 = r5
            monitor-enter(r4)
            long r0 = r4.f69907k0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f69907k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 191(0xbf, float:2.68E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.E2
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f69843e0 = r5
            monitor-enter(r4)
            long r0 = r4.f69907k0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f69907k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 441(0x1b9, float:6.18E-43)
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
            long r0 = r4.f69907k0     // Catch: java.lang.Throwable -> Lc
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
            r2.f69907k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
