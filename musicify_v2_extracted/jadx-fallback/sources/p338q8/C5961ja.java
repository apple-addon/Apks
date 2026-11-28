package p338q8;

/* JADX INFO: renamed from: q8.ja, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5961ja extends p338q8.AbstractC5945ia {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72723A0 = null;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72724B0 = null;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final p338q8.Rd f72725y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f72726z0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 17
            r0.<init>(r1)
            p338q8.C5961ja.f72723A0 = r0
            java.lang.String r1 = "social_badges"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 14
            int[] r2 = new int[]{r2}
            r3 = 2131560271(0x7f0d074f, float:1.874591E38)
            int[] r3 = new int[]{r3}
            r4 = 6
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5961ja.f72724B0 = r0
            r1 = 2131364539(0x7f0a0abb, float:1.8348918E38)
            r2 = 15
            r0.put(r1, r2)
            r1 = 2131362784(0x7f0a03e0, float:1.8345358E38)
            r2 = 16
            r0.put(r1, r2)
            return
    }

    public C5961ja(androidx.databinding.f r20, android.view.View r21) {
            r19 = this;
            r2 = r21
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5961ja.f72723A0
            android.util.SparseIntArray r1 = p338q8.C5961ja.f72724B0
            r3 = 17
            r4 = r20
            java.lang.Object[] r18 = androidx.databinding.ViewDataBinding.C(r4, r2, r3, r0, r1)
            r0 = 16
            r0 = r18[r0]
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            r0 = 3
            r0 = r18[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1 = 8
            r1 = r18[r1]
            r5 = r1
            com.apple.android.music.common.CustomImageView r5 = (com.apple.android.music.common.CustomImageView) r5
            r1 = 7
            r1 = r18[r1]
            r6 = r1
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r1 = 0
            r1 = r18[r1]
            r7 = r1
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            r1 = 2
            r1 = r18[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 1
            r1 = r18[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 12
            r1 = r18[r1]
            r10 = r1
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r1 = 11
            r1 = r18[r1]
            r11 = r1
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r1 = 13
            r1 = r18[r1]
            r12 = r1
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r1 = 10
            r1 = r18[r1]
            r13 = r1
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r1 = 5
            r1 = r18[r1]
            r14 = r1
            com.google.android.material.card.MaterialCardView r14 = (com.google.android.material.card.MaterialCardView) r14
            r1 = 6
            r1 = r18[r1]
            r15 = r1
            androidx.constraintlayout.widget.ConstraintLayout r15 = (androidx.constraintlayout.widget.ConstraintLayout) r15
            r1 = 15
            r1 = r18[r1]
            androidx.constraintlayout.widget.Barrier r1 = (androidx.constraintlayout.widget.Barrier) r1
            r1 = 4
            r1 = r18[r1]
            r16 = r1
            android.widget.Space r16 = (android.widget.Space) r16
            r1 = 9
            r1 = r18[r1]
            r17 = r1
            android.view.TextureView r17 = (android.view.TextureView) r17
            r1 = r4
            r4 = r0
            r0 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3 = -1
            r0.f72726z0 = r3
            r1 = 14
            r1 = r18[r1]
            q8.Rd r1 = (p338q8.Rd) r1
            r0.f72725y0 = r1
            if (r1 == 0) goto L8d
            r1.l = r0
        L8d:
            android.widget.ImageView r1 = r0.f72611Y
            r3 = 0
            r1.setTag(r3)
            com.apple.android.music.common.CustomImageView r1 = r0.f72612Z
            r1.setTag(r3)
            com.apple.android.music.common.CustomImageView r1 = r0.f72613a0
            r1.setTag(r3)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f72614b0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72615c0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72616d0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72617e0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72618f0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f72619g0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72620h0
            r1.setTag(r3)
            com.google.android.material.card.MaterialCardView r1 = r0.f72621i0
            r1.setTag(r3)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f72622j0
            r1.setTag(r3)
            android.widget.Space r1 = r0.f72623k0
            r1.setTag(r3)
            android.view.TextureView r1 = r0.f72624l0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            r0.x()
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
            r1 = 460(0x1cc, float:6.45E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f72629q0 = r6
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 440(0x1b8, float:6.17E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f72630r0 = r6
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 41
            if (r1 != r5) goto L52
            java.util.List r6 = (java.util.List) r6
            r4.f72634v0 = r6
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 394(0x18a, float:5.52E-43)
            if (r1 != r5) goto L6d
            java.lang.String r6 = (java.lang.String) r6
            r4.f72631s0 = r6
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> L6a
            r2 = 8
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r1 = 26
            if (r1 != r5) goto L88
            java.lang.String r6 = (java.lang.String) r6
            r4.f72627o0 = r6
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> L85
            r2 = 16
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> L85
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L85:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            throw r5
        L88:
            r1 = 172(0xac, float:2.41E-43)
            if (r1 != r5) goto La7
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72636x0 = r5
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> La4
            r2 = 32
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> La4
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La4
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La4:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La4
            throw r5
        La7:
            r1 = 173(0xad, float:2.42E-43)
            if (r1 != r5) goto Lc6
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72635w0 = r5
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> Lc3
            r2 = 64
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            throw r5
        Lc6:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto Le5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72633u0 = r5
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> Le2
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> Le2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            throw r5
        Le5:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L100
            java.lang.String r6 = (java.lang.String) r6
            r4.f72628p0 = r6
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> Lfd
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> Lfd
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lfd:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            throw r5
        L100:
            r1 = 417(0x1a1, float:5.84E-43)
            if (r1 != r5) goto L11b
            java.lang.String r6 = (java.lang.String) r6
            r4.f72625m0 = r6
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> L118
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> L118
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L118:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            throw r5
        L11b:
            r1 = 416(0x1a0, float:5.83E-43)
            if (r1 != r5) goto L136
            java.lang.String r6 = (java.lang.String) r6
            r4.f72626n0 = r6
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> L133
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> L133
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L133:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            throw r5
        L136:
            r1 = 384(0x180, float:5.38E-43)
            if (r1 != r5) goto L151
            java.lang.String r6 = (java.lang.String) r6
            r4.f72632t0 = r6
            monitor-enter(r4)
            long r5 = r4.f72726z0     // Catch: java.lang.Throwable -> L14e
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f72726z0 = r5     // Catch: java.lang.Throwable -> L14e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L14e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            throw r5
        L151:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r57 = this;
            r1 = r57
            monitor-enter(r57)
            long r2 = r1.f72726z0     // Catch: java.lang.Throwable -> L39f
            r4 = 0
            r1.f72726z0 = r4     // Catch: java.lang.Throwable -> L39f
            monitor-exit(r57)     // Catch: java.lang.Throwable -> L39f
            java.lang.String r0 = r1.f72629q0
            java.lang.String r6 = r1.f72630r0
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r7 = r1.f72634v0
            java.lang.String r8 = r1.f72631s0
            java.lang.String r9 = r1.f72627o0
            boolean r10 = r1.f72636x0
            boolean r11 = r1.f72635w0
            int r12 = r1.f72633u0
            java.lang.String r15 = r1.f72628p0
            java.lang.String r13 = r1.f72625m0
            java.lang.String r14 = r1.f72626n0
            r24 = r4
            java.lang.String r4 = r1.f72632t0
            r26 = 4097(0x1001, double:2.024E-320)
            long r16 = r2 & r26
            int r5 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            r16 = 8
            r17 = r0
            if (r5 == 0) goto L47
            boolean r17 = android.text.TextUtils.isEmpty(r17)
            if (r5 == 0) goto L42
            if (r17 == 0) goto L3e
            r18 = 1048576(0x100000, double:5.180654E-318)
        L3b:
            long r2 = r2 | r18
            goto L42
        L3e:
            r18 = 524288(0x80000, double:2.590327E-318)
            goto L3b
        L42:
            if (r17 == 0) goto L47
            r5 = r16
            goto L48
        L47:
            r5 = 0
        L48:
            r28 = 4098(0x1002, double:2.0247E-320)
            long r17 = r2 & r28
            int r17 = (r17 > r24 ? 1 : (r17 == r24 ? 0 : -1))
            r18 = 1
            if (r17 == 0) goto L65
            if (r6 != 0) goto L57
            r19 = r18
            goto L59
        L57:
            r19 = 0
        L59:
            if (r17 == 0) goto L67
            if (r19 == 0) goto L62
            r20 = 16384(0x4000, double:8.095E-320)
        L5f:
            long r2 = r2 | r20
            goto L67
        L62:
            r20 = 8192(0x2000, double:4.0474E-320)
            goto L5f
        L65:
            r19 = 0
        L67:
            r20 = 4112(0x1010, double:2.0316E-320)
            long r22 = r2 & r20
            int r17 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r17 == 0) goto L88
            int r9 = com.apple.android.music.utils.F.o(r9)
            r0 = -1
            if (r9 == r0) goto L79
            r0 = r18
            goto L7a
        L79:
            r0 = 0
        L7a:
            if (r17 == 0) goto L8a
            if (r0 == 0) goto L84
            r30 = 71303168(0x4400000, double:3.52284457E-316)
        L81:
            long r2 = r2 | r30
            goto L8a
        L84:
            r30 = 35651584(0x2200000, double:1.7614223E-316)
            goto L81
        L88:
            r0 = 0
            r9 = 0
        L8a:
            r30 = 4128(0x1020, double:2.0395E-320)
            long r32 = r2 & r30
            int r17 = (r32 > r24 ? 1 : (r32 == r24 ? 0 : -1))
            if (r17 == 0) goto La9
            if (r17 == 0) goto La4
            if (r10 == 0) goto L9e
            r32 = 17179869184(0x400000000, double:8.487983164E-314)
        L9b:
            long r2 = r2 | r32
            goto La4
        L9e:
            r32 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L9b
        La4:
            if (r10 == 0) goto La9
            r10 = r16
            goto Laa
        La9:
            r10 = 0
        Laa:
            r32 = 4160(0x1040, double:2.0553E-320)
            long r34 = r2 & r32
            int r17 = (r34 > r24 ? 1 : (r34 == r24 ? 0 : -1))
            r34 = 8388608(0x800000, double:4.144523E-317)
            r36 = 16777216(0x1000000, double:8.289046E-317)
            if (r17 == 0) goto Lcf
            if (r17 == 0) goto Lc1
            if (r11 == 0) goto Lbf
            long r2 = r2 | r36
            goto Lc1
        Lbf:
            long r2 = r2 | r34
        Lc1:
            if (r11 == 0) goto Lc6
            r17 = r16
            goto Lc8
        Lc6:
            r17 = 0
        Lc8:
            r56 = r17
            r17 = r0
            r0 = r56
            goto Ld2
        Lcf:
            r17 = r0
            r0 = 0
        Ld2:
            r38 = 4224(0x1080, double:2.087E-320)
            long r40 = r2 & r38
            int r23 = (r40 > r24 ? 1 : (r40 == r24 ? 0 : -1))
            r40 = 0
            r41 = r2
            if (r23 == 0) goto Lf4
            com.google.android.material.card.MaterialCardView r2 = r1.f72621i0
            android.content.res.Resources r2 = r2.getResources()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r12 = 2132017731(0x7f140243, float:1.9673749E38)
            java.lang.String r2 = r2.getString(r12, r3)
            goto Lf6
        Lf4:
            r2 = r40
        Lf6:
            r43 = 5696(0x1640, double:2.814E-320)
            long r45 = r41 & r43
            int r3 = (r45 > r24 ? 1 : (r45 == r24 ? 0 : -1))
            r45 = 4294967296(0x100000000, double:2.121995791E-314)
            r47 = 4608(0x1200, double:2.2767E-320)
            if (r3 == 0) goto L194
            long r49 = r41 & r47
            int r3 = (r49 > r24 ? 1 : (r49 == r24 ? 0 : -1))
            if (r3 == 0) goto L14d
            android.widget.ImageView r12 = r1.f72619g0
            android.content.res.Resources r12 = r12.getResources()
            r23 = r3
            r3 = 2132017730(0x7f140242, float:1.9673747E38)
            r49 = r6
            java.lang.Object[] r6 = new java.lang.Object[]{r13}
            java.lang.String r3 = r12.getString(r3, r6)
            if (r13 != 0) goto L123
            goto L125
        L123:
            r18 = 0
        L125:
            android.widget.ImageView r6 = r1.f72611Y
            android.content.res.Resources r6 = r6.getResources()
            r12 = 2132017729(0x7f140241, float:1.9673745E38)
            r50 = r3
            java.lang.Object[] r3 = new java.lang.Object[]{r13}
            java.lang.String r3 = r6.getString(r12, r3)
            if (r23 == 0) goto L143
            if (r18 == 0) goto L147
            r51 = 68719476736(0x1000000000, double:3.39519326554E-313)
        L141:
            long r41 = r41 | r51
        L143:
            r6 = r3
            r3 = r50
            goto L154
        L147:
            r51 = 34359738368(0x800000000, double:1.69759663277E-313)
            goto L141
        L14d:
            r49 = r6
            r3 = r40
            r6 = r3
            r18 = 0
        L154:
            boolean r12 = android.text.TextUtils.isEmpty(r13)
            long r50 = r41 & r47
            int r23 = (r50 > r24 ? 1 : (r50 == r24 ? 0 : -1))
            if (r23 == 0) goto L16a
            if (r12 == 0) goto L166
            r50 = 65536(0x10000, double:3.2379E-319)
        L163:
            long r41 = r41 | r50
            goto L16a
        L166:
            r50 = 32768(0x8000, double:1.61895E-319)
            goto L163
        L16a:
            long r50 = r41 & r43
            int r23 = (r50 > r24 ? 1 : (r50 == r24 ? 0 : -1))
            if (r23 == 0) goto L17c
            if (r12 == 0) goto L175
            long r41 = r41 | r45
            goto L17c
        L175:
            r50 = 2147483648(0x80000000, double:1.0609978955E-314)
            long r41 = r41 | r50
        L17c:
            long r50 = r41 & r47
            int r23 = (r50 > r24 ? 1 : (r50 == r24 ? 0 : -1))
            if (r23 == 0) goto L190
            if (r12 == 0) goto L187
            r23 = r16
            goto L189
        L187:
            r23 = 0
        L189:
            r56 = r23
            r23 = r9
            r9 = r56
            goto L19f
        L190:
            r23 = r9
            r9 = 0
            goto L19f
        L194:
            r49 = r6
            r23 = r9
            r3 = r40
            r6 = r3
            r9 = 0
            r12 = 0
            r18 = 0
        L19f:
            r50 = 5120(0x1400, double:2.5296E-320)
            long r52 = r41 & r50
            int r52 = (r52 > r24 ? 1 : (r52 == r24 ? 0 : -1))
            if (r52 == 0) goto L1c7
            boolean r53 = android.text.TextUtils.isEmpty(r14)
            if (r52 == 0) goto L1b9
            if (r53 != 0) goto L1b5
            r54 = 268435456(0x10000000, double:1.32624737E-315)
        L1b2:
            long r41 = r41 | r54
            goto L1b9
        L1b5:
            r54 = 134217728(0x8000000, double:6.63123685E-316)
            goto L1b2
        L1b9:
            if (r53 != 0) goto L1be
            r52 = 0
            goto L1c0
        L1be:
            r52 = r16
        L1c0:
            r56 = r52
            r52 = r11
            r11 = r56
            goto L1cc
        L1c7:
            r52 = r11
            r11 = 0
            r53 = 0
        L1cc:
            long r54 = r41 & r28
            int r54 = (r54 > r24 ? 1 : (r54 == r24 ? 0 : -1))
            if (r54 == 0) goto L1e3
            if (r19 == 0) goto L1d8
            java.lang.String r19 = ""
            r49 = r19
        L1d8:
            android.text.Spanned r19 = android.text.Html.fromHtml(r49)
            r56 = r19
            r19 = r12
            r12 = r56
            goto L1e7
        L1e3:
            r19 = r12
            r12 = r40
        L1e7:
            long r54 = r41 & r20
            int r49 = (r54 > r24 ? 1 : (r54 == r24 ? 0 : -1))
            if (r49 == 0) goto L213
            r49 = r13
            r13 = 2131099694(0x7f06002e, float:1.7811748E38)
            r54 = r14
            if (r17 == 0) goto L1f9
            r14 = r23
            goto L1ff
        L1f9:
            com.apple.android.music.common.CustomImageView r14 = r1.f72613a0
            int r14 = androidx.databinding.ViewDataBinding.p(r14, r13)
        L1ff:
            if (r17 == 0) goto L204
            r17 = r14
            goto L20e
        L204:
            r17 = r14
            com.apple.android.music.common.CustomImageView r14 = r1.f72612Z
            int r13 = androidx.databinding.ViewDataBinding.p(r14, r13)
            r23 = r13
        L20e:
            r14 = r17
            r13 = r23
            goto L219
        L213:
            r49 = r13
            r54 = r14
            r13 = 0
            r14 = 0
        L219:
            long r45 = r41 & r45
            int r17 = (r45 > r24 ? 1 : (r45 == r24 ? 0 : -1))
            if (r17 == 0) goto L223
            boolean r53 = android.text.TextUtils.isEmpty(r54)
        L223:
            long r45 = r41 & r47
            int r17 = (r45 > r24 ? 1 : (r45 == r24 ? 0 : -1))
            if (r17 == 0) goto L234
            if (r18 == 0) goto L22e
            java.lang.String r17 = ""
            goto L230
        L22e:
            r17 = r49
        L230:
            android.text.Spanned r40 = android.text.Html.fromHtml(r17)
        L234:
            r17 = r15
            r15 = r40
            long r45 = r41 & r43
            int r18 = (r45 > r24 ? 1 : (r45 == r24 ? 0 : -1))
            r45 = 1073741824(0x40000000, double:5.304989477E-315)
            if (r18 == 0) goto L253
            if (r19 == 0) goto L244
            goto L246
        L244:
            r53 = 0
        L246:
            if (r18 == 0) goto L255
            if (r53 == 0) goto L24d
            long r41 = r41 | r45
            goto L255
        L24d:
            r18 = 536870912(0x20000000, double:2.65249474E-315)
            long r41 = r41 | r18
            goto L255
        L253:
            r53 = 0
        L255:
            long r18 = r41 & r45
            int r18 = (r18 > r24 ? 1 : (r18 == r24 ? 0 : -1))
            if (r18 == 0) goto L268
            long r18 = r41 & r32
            int r18 = (r18 > r24 ? 1 : (r18 == r24 ? 0 : -1))
            if (r18 == 0) goto L268
            if (r52 == 0) goto L266
            long r41 = r41 | r36
            goto L268
        L266:
            long r41 = r41 | r34
        L268:
            long r18 = r41 & r43
            int r18 = (r18 > r24 ? 1 : (r18 == r24 ? 0 : -1))
            if (r18 == 0) goto L28b
            if (r53 == 0) goto L271
            goto L273
        L271:
            r52 = 0
        L273:
            if (r18 == 0) goto L281
            if (r52 == 0) goto L27d
            r18 = 262144(0x40000, double:1.295163E-318)
        L27a:
            long r41 = r41 | r18
            goto L281
        L27d:
            r18 = 131072(0x20000, double:6.4758E-319)
            goto L27a
        L281:
            if (r52 == 0) goto L284
            goto L286
        L284:
            r16 = 0
        L286:
            r34 = r5
            r5 = r16
            goto L28e
        L28b:
            r34 = r5
            r5 = 0
        L28e:
            r18 = 4100(0x1004, double:2.0257E-320)
            long r18 = r41 & r18
            int r16 = (r18 > r24 ? 1 : (r18 == r24 ? 0 : -1))
            r35 = r5
            if (r16 == 0) goto L29d
            q8.Rd r5 = r1.f72725y0
            r5.q0(r7)
        L29d:
            long r18 = r41 & r47
            int r5 = (r18 > r24 ? 1 : (r18 == r24 ? 0 : -1))
            r7 = 4
            if (r5 == 0) goto L2bc
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            if (r5 < r7) goto L2b2
            android.widget.ImageView r5 = r1.f72611Y
            r5.setContentDescription(r6)
            android.widget.ImageView r5 = r1.f72619g0
            r5.setContentDescription(r3)
        L2b2:
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72616d0
            I2.e.a(r3, r15)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72616d0
            r3.setVisibility(r9)
        L2bc:
            long r5 = r41 & r32
            int r3 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r3 == 0) goto L2c7
            android.widget.ImageView r3 = r1.f72611Y
            r3.setVisibility(r0)
        L2c7:
            long r5 = r41 & r20
            int r0 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r0 == 0) goto L2e1
            com.apple.android.music.common.CustomImageView r0 = r1.f72612Z
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            r3.<init>(r13)
            r0.setBackground(r3)
            com.apple.android.music.common.CustomImageView r0 = r1.f72613a0
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            r3.<init>(r14)
            r0.setBackground(r3)
        L2e1:
            r5 = 4096(0x1000, double:2.0237E-320)
            long r5 = r41 & r5
            int r0 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r0 == 0) goto L2fb
            com.apple.android.music.common.CustomImageView r0 = r1.f72612Z
            r3 = 0
            r0.setDefaultBackgroundVisible(r3)
            com.apple.android.music.common.CustomImageView r0 = r1.f72613a0
            r0.setDefaultBackgroundVisible(r3)
            com.apple.android.music.common.CustomImageView r0 = r1.f72613a0
            com.apple.android.music.common.CustomImageView$d r3 = com.apple.android.music.common.CustomImageView.d.POSITIVE_Y_BY_VIEW_HEIGHT
            r0.setTranslationStyle(r3)
        L2fb:
            r5 = 4352(0x1100, double:2.15E-320)
            long r5 = r41 & r5
            int r0 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r0 == 0) goto L32e
            androidx.databinding.f r0 = r1.f30570k
            r13 = r0
            q8.w0 r13 = (p338q8.InterfaceC6171w0) r13
            com.apple.android.music.common.CustomImageView r14 = r1.f72612Z
            r15 = r17
            j7.a r17 = p199j7.a.SPECIFIC_RECTANGLE
            r22 = 0
            r23 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r0 = r54
            p338q8.G0.m(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            androidx.databinding.f r3 = r1.f30570k
            r13 = r3
            q8.w0 r13 = (p338q8.InterfaceC6171w0) r13
            com.apple.android.music.common.CustomImageView r14 = r1.f72613a0
            q8.G0$c r21 = q8.G0.c.MULTIPLY_SHOWCASE
            p338q8.G0.m(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            goto L330
        L32e:
            r0 = r54
        L330:
            long r5 = r41 & r50
            int r3 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r3 == 0) goto L340
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72615c0
            I2.e.a(r3, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72615c0
            r0.setVisibility(r11)
        L340:
            r5 = 6144(0x1800, double:3.0355E-320)
            long r5 = r41 & r5
            int r0 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r0 == 0) goto L34d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72617e0
            I2.e.a(r0, r4)
        L34d:
            r3 = 4104(0x1008, double:2.0276E-320)
            long r3 = r41 & r3
            int r0 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r0 == 0) goto L35a
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72618f0
            I2.e.a(r0, r8)
        L35a:
            long r3 = r41 & r30
            int r0 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r0 == 0) goto L365
            android.widget.ImageView r0 = r1.f72619g0
            r0.setVisibility(r10)
        L365:
            long r3 = r41 & r28
            int r0 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r0 == 0) goto L370
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72620h0
            I2.e.a(r0, r12)
        L370:
            long r3 = r41 & r38
            int r0 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r0 == 0) goto L37f
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            if (r0 < r7) goto L37f
            com.google.android.material.card.MaterialCardView r0 = r1.f72621i0
            r0.setContentDescription(r2)
        L37f:
            long r2 = r41 & r43
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L38c
            android.widget.Space r0 = r1.f72623k0
            r2 = r35
            r0.setVisibility(r2)
        L38c:
            long r2 = r41 & r26
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L399
            android.view.TextureView r0 = r1.f72624l0
            r5 = r34
            r0.setVisibility(r5)
        L399:
            q8.Rd r0 = r1.f72725y0
            r0.m()
            return
        L39f:
            r0 = move-exception
            monitor-exit(r57)     // Catch: java.lang.Throwable -> L39f
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72726z0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Rd r4 = r4.f72725y0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 4096(0x1000, double:2.0237E-320)
            r2.f72726z0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Rd r0 = r2.f72725y0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
