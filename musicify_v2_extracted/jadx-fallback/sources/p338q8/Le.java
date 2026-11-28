package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Le extends p338q8.Ke {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70454s0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final android.widget.LinearLayout f70455p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70456q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f70457r0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Le.f70454s0 = r0
            r1 = 2131363588(0x7f0a0704, float:1.834699E38)
            r2 = 8
            r0.put(r1, r2)
            return
    }

    public Le(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            android.util.SparseIntArray r0 = p338q8.Le.f70454s0
            r1 = 9
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r2, r0)
            r1 = 3
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r1 = 4
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r1 = 6
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 8
            r1 = r0[r1]
            com.apple.android.music.common.SquareFrameLayout r1 = (com.apple.android.music.common.SquareFrameLayout) r1
            r1 = 5
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 1
            r1 = r0[r1]
            r10 = r1
            com.apple.android.music.common.CustomImageView r10 = (com.apple.android.music.common.CustomImageView) r10
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r3.f70457r0 = r11
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70381X
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70382Y
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70383Z
            r11.setTag(r2)
            r11 = 0
            r11 = r0[r11]
            android.widget.FrameLayout r11 = (android.widget.FrameLayout) r11
            r11.setTag(r2)
            r11 = 2
            r11 = r0[r11]
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r3.f70455p0 = r11
            r11.setTag(r2)
            r11 = 7
            r11 = r0[r11]
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3.f70456q0 = r11
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f70384a0
            r11.setTag(r2)
            com.apple.android.music.common.CustomImageView r11 = r3.f70385b0
            r11.setTag(r2)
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
            r4.f70395l0 = r5
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L1d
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
            r4.f70392i0 = r5
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L3c
            r2 = 2
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L5a
            java.lang.String r6 = (java.lang.String) r6
            r4.f70394k0 = r6
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L57
            r2 = 4
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L57:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r5) goto L79
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70391h0 = r5
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L76
            r2 = 8
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L76
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L76:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            throw r5
        L79:
            r1 = 93
            if (r1 != r5) goto L98
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f70393j0 = r5
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L95
            r2 = 16
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L95
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L95
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L95:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L95
            throw r5
        L98:
            r1 = 70
            if (r1 != r5) goto Lb3
            java.lang.String r6 = (java.lang.String) r6
            r4.f70390g0 = r6
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> Lb0
            r2 = 32
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb0
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lb0:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb0
            throw r5
        Lb3:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto Lce
            java.lang.String r6 = (java.lang.String) r6
            r4.f70388e0 = r6
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> Lcb
            r2 = 64
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> Lcb
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lcb
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lcb:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lcb
            throw r5
        Lce:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto Le9
            java.lang.String r6 = (java.lang.String) r6
            r4.f70387d0 = r6
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> Le6
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> Le6
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le6
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le6:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le6
            throw r5
        Le9:
            r1 = 26
            if (r1 != r5) goto L104
            java.lang.String r6 = (java.lang.String) r6
            r4.f70396m0 = r6
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L101
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L101
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L101
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L101:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L101
            throw r5
        L104:
            r1 = 28
            if (r1 != r5) goto L11f
            com.apple.android.music.i0 r6 = (com.apple.android.music.EnumC3607i0) r6
            r4.f70398o0 = r6
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L11c
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L11c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L11c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11c
            throw r5
        L11f:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto L13e
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f70397n0 = r5
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L13b
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L13b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L13b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13b
            throw r5
        L13e:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L159
            java.lang.String r6 = (java.lang.String) r6
            r4.f70386c0 = r6
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L156
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L156
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L156
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L156:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L156
            throw r5
        L159:
            r1 = 69
            if (r1 != r5) goto L174
            java.lang.String r6 = (java.lang.String) r6
            r4.f70389f0 = r6
            monitor-enter(r4)
            long r5 = r4.f70457r0     // Catch: java.lang.Throwable -> L171
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f70457r0 = r5     // Catch: java.lang.Throwable -> L171
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L171
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L171:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L171
            throw r5
        L174:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r50 = this;
            r1 = r50
            monitor-enter(r50)
            long r2 = r1.f70457r0     // Catch: java.lang.Throwable -> L210
            r4 = 0
            r1.f70457r0 = r4     // Catch: java.lang.Throwable -> L210
            monitor-exit(r50)     // Catch: java.lang.Throwable -> L210
            float r0 = r1.f70395l0
            boolean r6 = r1.f70392i0
            java.lang.String r9 = r1.f70394k0
            boolean r7 = r1.f70391h0
            int r8 = r1.f70393j0
            java.lang.String r10 = r1.f70390g0
            java.lang.String r11 = r1.f70388e0
            java.lang.String r12 = r1.f70387d0
            java.lang.String r13 = r1.f70396m0
            com.apple.android.music.i0 r14 = r1.f70398o0
            int r15 = r1.f70397n0
            r16 = r4
            java.lang.String r4 = r1.f70386c0
            java.lang.String r5 = r1.f70389f0
            r18 = 10250(0x280a, double:5.064E-320)
            long r20 = r2 & r18
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            r21 = 10240(0x2800, double:5.059E-320)
            r23 = 8
            r24 = 0
            if (r20 == 0) goto L58
            long r25 = r2 & r21
            int r20 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            if (r20 == 0) goto L58
            boolean r25 = android.text.TextUtils.isEmpty(r4)
            if (r20 == 0) goto L4c
            if (r25 == 0) goto L48
            r26 = 33554432(0x2000000, double:1.6578092E-316)
        L45:
            long r2 = r2 | r26
            goto L4c
        L48:
            r26 = 16777216(0x1000000, double:8.289046E-317)
            goto L45
        L4c:
            if (r25 == 0) goto L51
            r20 = r23
            goto L53
        L51:
            r20 = r24
        L53:
            r25 = r2
            r2 = r20
            goto L5c
        L58:
            r25 = r2
            r2 = r24
        L5c:
            r27 = 12304(0x3010, double:6.079E-320)
            long r29 = r25 & r27
            int r3 = (r29 > r16 ? 1 : (r29 == r16 ? 0 : -1))
            r29 = 131072(0x20000, double:6.4758E-319)
            r20 = 1
            if (r3 == 0) goto L81
            r31 = r3
            r3 = 12
            if (r8 != r3) goto L72
            r3 = r20
            goto L74
        L72:
            r3 = r24
        L74:
            if (r31 == 0) goto L83
            if (r3 == 0) goto L7b
            long r25 = r25 | r29
            goto L83
        L7b:
            r31 = 65536(0x10000, double:3.2379E-319)
            long r25 = r25 | r31
            goto L83
        L81:
            r3 = r24
        L83:
            r31 = 8224(0x2020, double:4.063E-320)
            long r33 = r25 & r31
            int r8 = (r33 > r16 ? 1 : (r33 == r16 ? 0 : -1))
            if (r8 == 0) goto La0
            if (r10 != 0) goto L90
            r33 = r20
            goto L92
        L90:
            r33 = r24
        L92:
            if (r8 == 0) goto La2
            if (r33 == 0) goto L9c
            r34 = 134217728(0x8000000, double:6.63123685E-316)
        L99:
            long r25 = r25 | r34
            goto La2
        L9c:
            r34 = 67108864(0x4000000, double:3.3156184E-316)
            goto L99
        La0:
            r33 = r24
        La2:
            r34 = 8256(0x2040, double:4.079E-320)
            long r36 = r25 & r34
            int r8 = (r36 > r16 ? 1 : (r36 == r16 ? 0 : -1))
            if (r8 == 0) goto Lc1
            boolean r36 = android.text.TextUtils.isEmpty(r11)
            if (r8 == 0) goto Lbc
            if (r36 == 0) goto Lb8
            r37 = 8388608(0x800000, double:4.144523E-317)
        Lb5:
            long r25 = r25 | r37
            goto Lbc
        Lb8:
            r37 = 4194304(0x400000, double:2.0722615E-317)
            goto Lb5
        Lbc:
            if (r36 == 0) goto Lc1
            r8 = r23
            goto Lc3
        Lc1:
            r8 = r24
        Lc3:
            r36 = 8320(0x2080, double:4.1106E-320)
            long r38 = r25 & r36
            int r38 = (r38 > r16 ? 1 : (r38 == r16 ? 0 : -1))
            if (r38 == 0) goto Leb
            boolean r39 = android.text.TextUtils.isEmpty(r12)
            if (r38 == 0) goto Ldd
            if (r39 == 0) goto Ld9
            r40 = 524288(0x80000, double:2.590327E-318)
        Ld6:
            long r25 = r25 | r40
            goto Ldd
        Ld9:
            r40 = 262144(0x40000, double:1.295163E-318)
            goto Ld6
        Ldd:
            if (r39 == 0) goto Le2
            r38 = r23
            goto Le4
        Le2:
            r38 = r24
        Le4:
            r49 = r38
            r38 = r3
            r3 = r49
            goto Lef
        Leb:
            r38 = r3
            r3 = r24
        Lef:
            r39 = 12288(0x3000, double:6.071E-320)
            long r41 = r25 & r39
            int r41 = (r41 > r16 ? 1 : (r41 == r16 ? 0 : -1))
            r42 = 1048576(0x100000, double:5.180654E-318)
            r44 = 2097152(0x200000, double:1.036131E-317)
            if (r41 == 0) goto L10e
            if (r5 != 0) goto L102
            r46 = r20
            goto L104
        L102:
            r46 = r24
        L104:
            if (r41 == 0) goto L110
            if (r46 == 0) goto L10b
            long r25 = r25 | r44
            goto L110
        L10b:
            long r25 = r25 | r42
            goto L110
        L10e:
            r46 = r24
        L110:
            long r47 = r25 & r31
            int r41 = (r47 > r16 ? 1 : (r47 == r16 ? 0 : -1))
            r47 = 0
            if (r41 == 0) goto L121
            if (r33 == 0) goto L11c
            java.lang.String r10 = ""
        L11c:
            android.text.Spanned r10 = android.text.Html.fromHtml(r10)
            goto L123
        L121:
            r10 = r47
        L123:
            long r29 = r25 & r29
            int r29 = (r29 > r16 ? 1 : (r29 == r16 ? 0 : -1))
            if (r29 == 0) goto L13e
            if (r5 != 0) goto L12c
            goto L12e
        L12c:
            r20 = r24
        L12e:
            long r29 = r25 & r39
            int r29 = (r29 > r16 ? 1 : (r29 == r16 ? 0 : -1))
            if (r29 == 0) goto L138
            if (r20 == 0) goto L13b
            long r25 = r25 | r44
        L138:
            r46 = r20
            goto L13e
        L13b:
            long r25 = r25 | r42
            goto L138
        L13e:
            long r29 = r25 & r27
            int r20 = (r29 > r16 ? 1 : (r29 == r16 ? 0 : -1))
            if (r20 == 0) goto L162
            if (r38 == 0) goto L149
            r29 = r46
            goto L14b
        L149:
            r29 = r24
        L14b:
            if (r20 == 0) goto L158
            if (r29 == 0) goto L155
            r41 = 32768(0x8000, double:1.61895E-319)
        L152:
            long r25 = r25 | r41
            goto L158
        L155:
            r41 = 16384(0x4000, double:8.095E-320)
            goto L152
        L158:
            if (r29 == 0) goto L15b
            goto L15d
        L15b:
            r23 = r24
        L15d:
            r20 = r5
            r5 = r23
            goto L166
        L162:
            r20 = r5
            r5 = r24
        L166:
            long r23 = r25 & r39
            int r23 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
            if (r23 == 0) goto L174
            if (r46 == 0) goto L170
            java.lang.String r20 = ""
        L170:
            android.text.Spanned r47 = android.text.Html.fromHtml(r20)
        L174:
            r20 = r9
            r9 = r47
            if (r23 == 0) goto L182
            r23 = r14
            com.apple.android.music.common.views.CustomTextView r14 = r1.f70381X
            I2.e.a(r14, r9)
            goto L184
        L182:
            r23 = r14
        L184:
            long r29 = r25 & r31
            int r9 = (r29 > r16 ? 1 : (r29 == r16 ? 0 : -1))
            if (r9 == 0) goto L18f
            com.apple.android.music.common.views.CustomTextView r9 = r1.f70382Y
            I2.e.a(r9, r10)
        L18f:
            long r9 = r25 & r36
            int r9 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r9 == 0) goto L19f
            com.apple.android.music.common.views.CustomTextView r9 = r1.f70383Z
            r9.setVisibility(r3)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70383Z
            I2.e.a(r3, r12)
        L19f:
            long r9 = r25 & r27
            int r3 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r3 == 0) goto L1aa
            android.widget.LinearLayout r3 = r1.f70455p0
            r3.setVisibility(r5)
        L1aa:
            long r9 = r25 & r34
            int r3 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r3 == 0) goto L1ba
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70456q0
            r3.setVisibility(r8)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70456q0
            I2.e.a(r3, r11)
        L1ba:
            long r8 = r25 & r21
            int r3 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r3 == 0) goto L1ca
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70384a0
            I2.e.a(r3, r4)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70384a0
            r3.setVisibility(r2)
        L1ca:
            long r2 = r25 & r18
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L1d5
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70384a0
            p338q8.T1.a(r2, r7, r6, r4)
        L1d5:
            r2 = 8448(0x2100, double:4.174E-320)
            long r2 = r25 & r2
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L1e2
            com.apple.android.music.common.CustomImageView r2 = r1.f70385b0
            r2.setBackgroundColor(r13)
        L1e2:
            r2 = 8193(0x2001, double:4.048E-320)
            long r2 = r25 & r2
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L1ef
            com.apple.android.music.common.CustomImageView r2 = r1.f70385b0
            r2.setAspectRatio(r0)
        L1ef:
            r2 = 9732(0x2604, double:4.808E-320)
            long r2 = r25 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L20f
            androidx.databinding.f r0 = r1.f30570k
            r7 = r0
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            com.apple.android.music.common.CustomImageView r8 = r1.f70385b0
            j7.a r13 = p199j7.a.SPECIFIC_RECTANGLE
            r12 = 0
            r16 = r15
            r15 = 0
            r10 = 0
            r11 = 0
            r17 = 0
            r9 = r20
            r14 = r23
            p338q8.G0.n(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L20f:
            return
        L210:
            r0 = move-exception
            monitor-exit(r50)     // Catch: java.lang.Throwable -> L210
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70457r0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8192(0x2000, double:4.0474E-320)
            r2.f70457r0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
