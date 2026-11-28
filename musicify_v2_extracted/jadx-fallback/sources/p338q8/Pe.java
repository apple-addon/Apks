package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Pe extends p338q8.Oe {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70852r0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final p338q8.Rd f70853p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f70854q0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 6
            r0.<init>(r1)
            p338q8.Pe.f70852r0 = r0
            java.lang.String r1 = "social_badges"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 5
            int[] r2 = new int[]{r2}
            r3 = 2131560271(0x7f0d074f, float:1.874591E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public Pe(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.Pe.f70852r0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r0, r2)
            r1 = 2
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r1 = 1
            r1 = r0[r1]
            r5 = r1
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r1 = 4
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 0
            r1 = r0[r1]
            r6 = r1
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r1 = 3
            r1 = r0[r1]
            r10 = r1
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3 = r11
            r7 = r12
            r4 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r3.f70854q0 = r11
            com.apple.android.music.common.CustomImageView r11 = r3.f70766X
            r11.setTag(r2)
            android.widget.FrameLayout r11 = r3.f70767Y
            r11.setTag(r2)
            r11 = 5
            r11 = r0[r11]
            q8.Rd r11 = (p338q8.Rd) r11
            r3.f70853p0 = r11
            if (r11 == 0) goto L45
            r11.l = r3
        L45:
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70768Z
            r11.setTag(r2)
            androidx.constraintlayout.widget.ConstraintLayout r11 = r3.f70769a0
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70770b0
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r11, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            androidx.lifecycle.H r5 = (androidx.lifecycle.H) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f70854q0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f70854q0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final void g0(androidx.lifecycle.C r1) {
            r0 = this;
            super.g0(r1)
            q8.Rd r0 = r0.f70853p0
            r0.g0(r1)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 186(0xba, float:2.6E-43)
            if (r1 != r6) goto L20
            java.lang.Float r7 = (java.lang.Float) r7
            float r6 = r7.floatValue()
            r5.f70780l0 = r6
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 224(0xe0, float:3.14E-43)
            if (r1 != r6) goto L3f
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f70781m0 = r6
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r6) goto L5e
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f70782n0 = r6
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L5b
            r2 = 8
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r1 = 209(0xd1, float:2.93E-43)
            if (r1 != r6) goto L7d
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f70773e0 = r6
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L7a
            r2 = 16
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L7a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            throw r6
        L7d:
            r1 = 41
            if (r1 != r6) goto L98
            java.util.List r7 = (java.util.List) r7
            r5.f70783o0 = r7
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L95
            r2 = 32
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L95:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            throw r6
        L98:
            r1 = 26
            if (r1 != r6) goto Lb3
            java.lang.String r7 = (java.lang.String) r7
            r5.f70774f0 = r7
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> Lb0
            r2 = 64
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb0
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lb0:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb0
            throw r6
        Lb3:
            r1 = 80
            if (r1 != r6) goto Lce
            java.lang.String r7 = (java.lang.String) r7
            r5.f70772d0 = r7
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> Lcb
            r2 = 128(0x80, double:6.3E-322)
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> Lcb
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lcb
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lcb:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lcb
            throw r6
        Lce:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r6) goto Le9
            java.lang.String r7 = (java.lang.String) r7
            r5.f70778j0 = r7
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> Le6
            r2 = 256(0x100, double:1.265E-321)
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> Le6
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le6
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Le6:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le6
            throw r6
        Le9:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r6) goto L104
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f70775g0 = r7
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L101
            r2 = 512(0x200, double:2.53E-321)
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L101
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L101
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L101:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L101
            throw r6
        L104:
            r1 = 28
            if (r1 != r6) goto L11f
            com.apple.android.music.i0 r7 = (com.apple.android.music.EnumC3607i0) r7
            r5.f70776h0 = r7
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L11c
            r2 = 1024(0x400, double:5.06E-321)
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L11c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L11c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L11c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L11c
            throw r6
        L11f:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r6) goto L13a
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f70779k0 = r7
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L137
            r2 = 2048(0x800, double:1.012E-320)
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L137
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L137
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L137:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L137
            throw r6
        L13a:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r6) goto L155
            java.lang.String r7 = (java.lang.String) r7
            r5.f70777i0 = r7
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L152
            r2 = 4096(0x1000, double:2.0237E-320)
            long r6 = r6 | r2
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L152
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L152
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L152:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L152
            throw r6
        L155:
            r1 = 0
            r2 = 191(0xbf, float:2.68E-43)
            if (r2 != r6) goto L174
            androidx.lifecycle.H r7 = (androidx.lifecycle.H) r7
            r5.m0(r1, r7)
            r5.f70771c0 = r7
            monitor-enter(r5)
            long r6 = r5.f70854q0     // Catch: java.lang.Throwable -> L171
            r3 = 1
            long r6 = r6 | r3
            r5.f70854q0 = r6     // Catch: java.lang.Throwable -> L171
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L171
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L171:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L171
            throw r6
        L174:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r44 = this;
            r1 = r44
            monitor-enter(r44)
            long r2 = r1.f70854q0     // Catch: java.lang.Throwable -> L222
            r4 = 0
            r1.f70854q0 = r4     // Catch: java.lang.Throwable -> L222
            monitor-exit(r44)     // Catch: java.lang.Throwable -> L222
            float r0 = r1.f70780l0
            boolean r6 = r1.f70781m0
            boolean r7 = r1.f70782n0
            boolean r13 = r1.f70773e0
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r8 = r1.f70783o0
            java.lang.String r9 = r1.f70774f0
            java.lang.String r12 = r1.f70772d0
            java.lang.String r10 = r1.f70778j0
            java.lang.Integer r11 = r1.f70775g0
            com.apple.android.music.i0 r15 = r1.f70776h0
            java.lang.Integer r14 = r1.f70779k0
            r19 = r4
            java.lang.String r4 = r1.f70777i0
            androidx.lifecycle.H<java.lang.String[]> r5 = r1.f70771c0
            r16 = 8194(0x2002, double:4.0484E-320)
            long r21 = r2 & r16
            int r18 = (r21 > r19 ? 1 : (r21 == r19 ? 0 : -1))
            r21 = r2
            r23 = 0
            if (r18 == 0) goto L69
            r24 = 1065353216(0x3f800000, float:1.0)
            int r24 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            if (r24 <= 0) goto L3b
            r24 = 1
            goto L3d
        L3b:
            r24 = r23
        L3d:
            if (r18 == 0) goto L4b
            if (r24 == 0) goto L47
            r25 = 131072(0x20000, double:6.4758E-319)
        L44:
            long r21 = r21 | r25
            goto L4b
        L47:
            r25 = 65536(0x10000, double:3.2379E-319)
            goto L44
        L4b:
            if (r24 == 0) goto L5b
            android.widget.FrameLayout r3 = r1.f70767Y
            android.content.res.Resources r3 = r3.getResources()
            r2 = 2132020209(0x7f140bf1, float:1.9678775E38)
            java.lang.String r2 = r3.getString(r2)
            goto L6a
        L5b:
            android.widget.FrameLayout r2 = r1.f70767Y
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2132019913(0x7f140ac9, float:1.9678174E38)
            java.lang.String r2 = r2.getString(r3)
            goto L6a
        L69:
            r2 = 0
        L6a:
            r25 = 11921(0x2e91, double:5.89E-320)
            long r27 = r21 & r25
            int r3 = (r27 > r19 ? 1 : (r27 == r19 ? 0 : -1))
            r27 = 134217728(0x8000000, double:6.63123685E-316)
            r29 = r3
            r30 = 9216(0x2400, double:4.5533E-320)
            if (r29 == 0) goto L102
            long r32 = r21 & r30
            int r29 = (r32 > r19 ? 1 : (r32 == r19 ? 0 : -1))
            if (r29 == 0) goto La5
            com.apple.android.music.i0 r3 = com.apple.android.music.EnumC3607i0.CIRCLE
            if (r15 != r3) goto L85
            r3 = 1
            goto L87
        L85:
            r3 = r23
        L87:
            if (r29 == 0) goto L95
            if (r3 == 0) goto L91
            r33 = 578813952(0x22800000, double:2.85972089E-315)
        L8e:
            long r21 = r21 | r33
            goto L95
        L91:
            r33 = 289406976(0x11400000, double:1.429860445E-315)
            goto L8e
        L95:
            if (r3 == 0) goto L9a
            r29 = 17
            goto L9d
        L9a:
            r29 = 8388611(0x800003, float:1.1754948E-38)
        L9d:
            if (r3 == 0) goto La2
            r33 = 4
            goto Lab
        La2:
            r33 = 5
            goto Lab
        La5:
            r3 = r23
            r29 = r3
            r33 = r29
        Lab:
            int r14 = androidx.databinding.ViewDataBinding.e0(r14)
            if (r5 == 0) goto Lb8
            java.lang.Object r5 = r5.getValue()
            java.lang.String[] r5 = (java.lang.String[]) r5
            goto Lb9
        Lb8:
            r5 = 0
        Lb9:
            r34 = r3
            if (r5 == 0) goto Lc2
            int r3 = r5.length
        Lbe:
            r24 = r5
            r5 = 1
            goto Lc5
        Lc2:
            r3 = r23
            goto Lbe
        Lc5:
            if (r3 != r5) goto Lca
            r35 = r5
            goto Lcc
        Lca:
            r35 = r23
        Lcc:
            if (r3 <= r5) goto Ld0
            r3 = r5
            goto Ld2
        Ld0:
            r3 = r23
        Ld2:
            long r36 = r21 & r25
            int r36 = (r36 > r19 ? 1 : (r36 == r19 ? 0 : -1))
            if (r36 == 0) goto Le2
            if (r35 == 0) goto Ldd
            long r21 = r21 | r27
            goto Le2
        Ldd:
            r36 = 67108864(0x4000000, double:3.3156184E-316)
            long r21 = r21 | r36
        Le2:
            long r36 = r21 & r25
            int r36 = (r36 > r19 ? 1 : (r36 == r19 ? 0 : -1))
            if (r36 == 0) goto Lef
            if (r3 == 0) goto Lff
            r36 = 32768(0x8000, double:1.61895E-319)
        Led:
            long r21 = r21 | r36
        Lef:
            r5 = r29
            r29 = r8
            r8 = r33
            r43 = r14
            r14 = r3
            r3 = r34
            r33 = r16
            r17 = r43
            goto L111
        Lff:
            r36 = 16384(0x4000, double:8.095E-320)
            goto Led
        L102:
            r29 = r8
            r33 = r16
            r3 = r23
            r5 = r3
            r8 = r5
            r14 = r8
            r17 = r14
            r35 = r17
            r24 = 0
        L111:
            r36 = 8448(0x2100, double:4.174E-320)
            long r38 = r21 & r36
            int r38 = (r38 > r19 ? 1 : (r38 == r19 ? 0 : -1))
            if (r38 == 0) goto L14b
            if (r10 != 0) goto L11d
            r23 = 1
        L11d:
            boolean r39 = android.text.TextUtils.isEmpty(r10)
            if (r38 == 0) goto L12f
            if (r23 == 0) goto L12b
            r40 = 2097152(0x200000, double:1.036131E-317)
        L128:
            long r21 = r21 | r40
            goto L12f
        L12b:
            r40 = 1048576(0x100000, double:5.180654E-318)
            goto L128
        L12f:
            long r40 = r21 & r36
            int r38 = (r40 > r19 ? 1 : (r40 == r19 ? 0 : -1))
            if (r38 == 0) goto L141
            if (r39 == 0) goto L13d
            r40 = 524288(0x80000, double:2.590327E-318)
        L13a:
            long r21 = r21 | r40
            goto L141
        L13d:
            r40 = 262144(0x40000, double:1.295163E-318)
            goto L13a
        L141:
            if (r39 == 0) goto L146
            r16 = 2
            goto L148
        L146:
            r16 = 1
        L148:
            r42 = r16
            goto L14d
        L14b:
            r42 = r23
        L14d:
            long r25 = r21 & r25
            int r16 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r16 == 0) goto L158
            if (r14 == 0) goto L158
            r14 = r24
            goto L159
        L158:
            r14 = 0
        L159:
            long r25 = r21 & r27
            int r25 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r25 == 0) goto L168
            if (r24 == 0) goto L168
            java.lang.Object r24 = androidx.databinding.ViewDataBinding.r(r24)
            java.lang.String r24 = (java.lang.String) r24
            goto L16a
        L168:
            r24 = 0
        L16a:
            long r25 = r21 & r36
            int r25 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r25 == 0) goto L179
            if (r23 == 0) goto L174
            java.lang.String r10 = ""
        L174:
            android.text.Spanned r10 = android.text.Html.fromHtml(r10)
            goto L17a
        L179:
            r10 = 0
        L17a:
            if (r16 == 0) goto L181
            if (r35 == 0) goto L181
            r18 = r24
            goto L183
        L181:
            r18 = 0
        L183:
            long r23 = r21 & r33
            int r23 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            if (r23 == 0) goto L196
            r23 = r10
            com.apple.android.music.common.CustomImageView r10 = r1.f70766X
            r10.setAspectRatio(r0)
            android.widget.FrameLayout r0 = r1.f70767Y
            p338q8.G0.a(r0, r2)
            goto L198
        L196:
            r23 = r10
        L198:
            long r26 = r21 & r30
            int r0 = (r26 > r19 ? 1 : (r26 == r19 ? 0 : -1))
            if (r0 == 0) goto L1bd
            com.apple.android.music.common.CustomImageView r0 = r1.f70766X
            r0.setCircularImage(r3)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70768Z
            r0.setGravity(r5)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70770b0
            r0.setGravity(r5)
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 17
            if (r0 < r2) goto L1bd
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70768Z
            r0.setTextAlignment(r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70770b0
            r0.setTextAlignment(r8)
        L1bd:
            r2 = 8256(0x2040, double:4.079E-320)
            long r2 = r21 & r2
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L1ca
            com.apple.android.music.common.CustomImageView r0 = r1.f70766X
            r0.setBackgroundColor(r9)
        L1ca:
            if (r16 == 0) goto L1e3
            androidx.databinding.f r0 = r1.f30570k
            r8 = r0
            q8.w0 r8 = (p338q8.InterfaceC6171w0) r8
            com.apple.android.music.common.CustomImageView r9 = r1.f70766X
            r10 = r18
            r18 = 0
            r16 = r11
            r11 = r14
            r14 = 0
            r2 = r23
            r0 = r29
            p338q8.G0.n(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto L1e7
        L1e3:
            r2 = r23
            r0 = r29
        L1e7:
            r8 = 8224(0x2020, double:4.063E-320)
            long r8 = r21 & r8
            int r3 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r3 == 0) goto L1f4
            q8.Rd r3 = r1.f70853p0
            r3.q0(r0)
        L1f4:
            if (r25 == 0) goto L202
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70768Z
            I2.e.a(r0, r2)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70770b0
            r2 = r42
            r0.setMaxLines(r2)
        L202:
            r2 = 12288(0x3000, double:6.071E-320)
            long r2 = r21 & r2
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L20f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70770b0
            I2.e.a(r0, r4)
        L20f:
            r2 = 12300(0x300c, double:6.077E-320)
            long r2 = r21 & r2
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L21c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70770b0
            p338q8.T1.a(r0, r7, r6, r4)
        L21c:
            q8.Rd r0 = r1.f70853p0
            r0.m()
            return
        L222:
            r0 = move-exception
            monitor-exit(r44)     // Catch: java.lang.Throwable -> L222
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70854q0     // Catch: java.lang.Throwable -> Lc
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
            q8.Rd r4 = r4.f70853p0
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
            r0 = 8192(0x2000, double:4.0474E-320)
            r2.f70854q0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Rd r0 = r2.f70853p0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
