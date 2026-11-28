package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class He extends p338q8.Ge {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70123s0 = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final p338q8.Rd f70124q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f70125r0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 7
            r0.<init>(r1)
            p338q8.He.f70123s0 = r0
            java.lang.String r1 = "social_badges"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 6
            int[] r2 = new int[]{r2}
            r3 = 2131560271(0x7f0d074f, float:1.874591E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public He(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.He.f70123s0
            r1 = 7
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r1, r0, r2)
            r1 = 2
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r1 = 1
            r1 = r0[r1]
            r7 = r1
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            r1 = 5
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 4
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 0
            r1 = r0[r1]
            r10 = r1
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            r1 = 3
            r1 = r0[r1]
            r11 = r1
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3 = r12
            r4 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r12 = -1
            r3.f70125r0 = r12
            com.apple.android.music.common.CustomImageView r12 = r3.f70039X
            r12.setTag(r2)
            android.widget.FrameLayout r12 = r3.f70040Y
            r12.setTag(r2)
            r12 = 6
            r12 = r0[r12]
            q8.Rd r12 = (p338q8.Rd) r12
            r3.f70124q0 = r12
            if (r12 == 0) goto L4b
            r12.l = r3
        L4b:
            com.apple.android.music.common.views.CustomTextView r12 = r3.f70041Z
            r12.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r12 = r3.f70042a0
            r12.setTag(r2)
            androidx.constraintlayout.widget.ConstraintLayout r12 = r3.f70043b0
            r12.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r12 = r3.f70044c0
            r12.setTag(r2)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r12, r3)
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
            r4.f70053l0 = r5
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> L1d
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
            r4.f70056o0 = r5
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> L3c
            r2 = 2
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r5) goto L5e
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70055n0 = r5
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> L5b
            r2 = 4
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L5b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            throw r5
        L5e:
            r1 = 181(0xb5, float:2.54E-43)
            if (r1 != r5) goto L79
            java.lang.Float r6 = (java.lang.Float) r6
            r4.f70057p0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> L76
            r2 = 8
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> L76
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L76:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            throw r5
        L79:
            r1 = 41
            if (r1 != r5) goto L94
            java.util.List r6 = (java.util.List) r6
            r4.f70054m0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> L91
            r2 = 16
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> L91
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L91:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            throw r5
        L94:
            r1 = 26
            if (r1 != r5) goto Laf
            java.lang.String r6 = (java.lang.String) r6
            r4.f70046e0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> Lac
            r2 = 32
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lac:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            throw r5
        Laf:
            r1 = 425(0x1a9, float:5.96E-43)
            if (r1 != r5) goto Lca
            java.lang.String r6 = (java.lang.String) r6
            r4.f70051j0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> Lc7
            r2 = 64
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            throw r5
        Lca:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto Le5
            java.lang.String r6 = (java.lang.String) r6
            r4.f70045d0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> Le2
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> Le2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            throw r5
        Le5:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L100
            java.lang.String r6 = (java.lang.String) r6
            r4.f70050i0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> Lfd
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> Lfd
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lfd:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            throw r5
        L100:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L11b
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70047f0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> L118
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> L118
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L118:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            throw r5
        L11b:
            r1 = 28
            if (r1 != r5) goto L136
            com.apple.android.music.i0 r6 = (com.apple.android.music.EnumC3607i0) r6
            r4.f70048g0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> L133
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> L133
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L133:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            throw r5
        L136:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto L151
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70052k0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> L14e
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> L14e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L14e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            throw r5
        L151:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L16c
            java.lang.String r6 = (java.lang.String) r6
            r4.f70049h0 = r6
            monitor-enter(r4)
            long r5 = r4.f70125r0     // Catch: java.lang.Throwable -> L169
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f70125r0 = r5     // Catch: java.lang.Throwable -> L169
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L169
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L169:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L169
            throw r5
        L16c:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r43 = this;
            r1 = r43
            monitor-enter(r43)
            long r2 = r1.f70125r0     // Catch: java.lang.Throwable -> L1ee
            r4 = 0
            r1.f70125r0 = r4     // Catch: java.lang.Throwable -> L1ee
            monitor-exit(r43)     // Catch: java.lang.Throwable -> L1ee
            float r0 = r1.f70053l0
            boolean r6 = r1.f70056o0
            boolean r7 = r1.f70055n0
            java.lang.Float r8 = r1.f70057p0
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r9 = r1.f70054m0
            java.lang.String r10 = r1.f70046e0
            java.lang.String r11 = r1.f70051j0
            java.lang.String r14 = r1.f70045d0
            java.lang.String r12 = r1.f70050i0
            java.lang.Integer r13 = r1.f70047f0
            com.apple.android.music.i0 r15 = r1.f70048g0
            r23 = r4
            java.lang.Integer r4 = r1.f70052k0
            java.lang.String r5 = r1.f70049h0
            r16 = 8193(0x2001, double:4.048E-320)
            long r18 = r2 & r16
            int r18 = (r18 > r23 ? 1 : (r18 == r23 ? 0 : -1))
            r19 = 0
            r20 = 1
            r21 = 0
            if (r18 == 0) goto L63
            r22 = 1065353216(0x3f800000, float:1.0)
            int r22 = (r0 > r22 ? 1 : (r0 == r22 ? 0 : -1))
            if (r22 <= 0) goto L3d
            r22 = r20
            goto L3f
        L3d:
            r22 = r21
        L3f:
            if (r18 == 0) goto L4d
            if (r22 == 0) goto L49
            r25 = 131072(0x20000, double:6.4758E-319)
        L46:
            long r2 = r2 | r25
            goto L4d
        L49:
            r25 = 65536(0x10000, double:3.2379E-319)
            goto L46
        L4d:
            r25 = r2
            android.widget.FrameLayout r2 = r1.f70040Y
            android.content.res.Resources r2 = r2.getResources()
            if (r22 == 0) goto L5f
            r3 = 2132020209(0x7f140bf1, float:1.9678775E38)
        L5a:
            java.lang.String r2 = r2.getString(r3)
            goto L67
        L5f:
            r3 = 2132019913(0x7f140ac9, float:1.9678174E38)
            goto L5a
        L63:
            r25 = r2
            r2 = r19
        L67:
            r27 = 8200(0x2008, double:4.0513E-320)
            long r29 = r25 & r27
            int r3 = (r29 > r23 ? 1 : (r29 == r23 ? 0 : -1))
            if (r3 == 0) goto L74
            float r3 = androidx.databinding.ViewDataBinding.c0(r8)
            goto L75
        L74:
            r3 = 0
        L75:
            r29 = 8256(0x2040, double:4.079E-320)
            long r31 = r25 & r29
            int r8 = (r31 > r23 ? 1 : (r31 == r23 ? 0 : -1))
            r18 = 8
            if (r8 == 0) goto Lb1
            boolean r22 = android.text.TextUtils.isEmpty(r11)
            if (r11 != 0) goto L88
            r31 = r20
            goto L8a
        L88:
            r31 = r21
        L8a:
            if (r8 == 0) goto L97
            if (r22 == 0) goto L94
            r32 = 32768(0x8000, double:1.61895E-319)
        L91:
            long r25 = r25 | r32
            goto L97
        L94:
            r32 = 16384(0x4000, double:8.095E-320)
            goto L91
        L97:
            long r32 = r25 & r29
            int r8 = (r32 > r23 ? 1 : (r32 == r23 ? 0 : -1))
            if (r8 == 0) goto La9
            if (r31 == 0) goto La5
            r32 = 33554432(0x2000000, double:1.6578092E-316)
        La2:
            long r25 = r25 | r32
            goto La9
        La5:
            r32 = 16777216(0x1000000, double:8.289046E-317)
            goto La2
        La9:
            if (r22 == 0) goto Lae
            r8 = r18
            goto Lb5
        Lae:
            r8 = r21
            goto Lb5
        Lb1:
            r8 = r21
            r31 = r8
        Lb5:
            r32 = 11904(0x2e80, double:5.8814E-320)
            long r34 = r25 & r32
            int r22 = (r34 > r23 ? 1 : (r34 == r23 ? 0 : -1))
            r34 = 9216(0x2400, double:4.5533E-320)
            if (r22 == 0) goto Le5
            long r36 = r25 & r34
            int r22 = (r36 > r23 ? 1 : (r36 == r23 ? 0 : -1))
            r36 = r4
            if (r22 == 0) goto Lde
            com.apple.android.music.i0 r4 = com.apple.android.music.EnumC3607i0.CIRCLE
            if (r15 != r4) goto Lce
            r4 = r20
            goto Ld0
        Lce:
            r4 = r21
        Ld0:
            if (r22 == 0) goto Le0
            if (r4 == 0) goto Lda
            r37 = 8388608(0x800000, double:4.144523E-317)
        Ld7:
            long r25 = r25 | r37
            goto Le0
        Lda:
            r37 = 4194304(0x400000, double:2.0722615E-317)
            goto Ld7
        Lde:
            r4 = r21
        Le0:
            int r22 = androidx.databinding.ViewDataBinding.e0(r36)
            goto Le9
        Le5:
            r4 = r21
            r22 = r4
        Le9:
            r36 = 8448(0x2100, double:4.174E-320)
            long r38 = r25 & r36
            int r38 = (r38 > r23 ? 1 : (r38 == r23 ? 0 : -1))
            if (r38 == 0) goto L123
            if (r12 != 0) goto Lf4
            goto Lf6
        Lf4:
            r20 = r21
        Lf6:
            boolean r39 = android.text.TextUtils.isEmpty(r12)
            if (r38 == 0) goto L108
            if (r20 == 0) goto L104
            r40 = 524288(0x80000, double:2.590327E-318)
        L101:
            long r25 = r25 | r40
            goto L108
        L104:
            r40 = 262144(0x40000, double:1.295163E-318)
            goto L101
        L108:
            long r40 = r25 & r36
            int r38 = (r40 > r23 ? 1 : (r40 == r23 ? 0 : -1))
            if (r38 == 0) goto L11a
            if (r39 == 0) goto L116
            r40 = 2097152(0x200000, double:1.036131E-317)
        L113:
            long r25 = r25 | r40
            goto L11a
        L116:
            r40 = 1048576(0x100000, double:5.180654E-318)
            goto L113
        L11a:
            if (r39 == 0) goto L11e
            r21 = r18
        L11e:
            r42 = r21
            r21 = r20
            goto L125
        L123:
            r42 = r21
        L125:
            long r36 = r25 & r36
            int r36 = (r36 > r23 ? 1 : (r36 == r23 ? 0 : -1))
            if (r36 == 0) goto L134
            if (r21 == 0) goto L12f
            java.lang.String r12 = ""
        L12f:
            android.text.Spanned r12 = android.text.Html.fromHtml(r12)
            goto L136
        L134:
            r12 = r19
        L136:
            long r20 = r25 & r29
            int r29 = (r20 > r23 ? 1 : (r20 == r23 ? 0 : -1))
            if (r29 == 0) goto L144
            if (r31 == 0) goto L140
            java.lang.String r11 = ""
        L140:
            android.text.Spanned r19 = android.text.Html.fromHtml(r11)
        L144:
            r11 = r19
            long r16 = r25 & r16
            int r16 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            if (r16 == 0) goto L159
            r16 = r12
            com.apple.android.music.common.CustomImageView r12 = r1.f70039X
            r12.setAspectRatio(r0)
            android.widget.FrameLayout r0 = r1.f70040Y
            p338q8.G0.a(r0, r2)
            goto L15b
        L159:
            r16 = r12
        L15b:
            long r17 = r25 & r34
            int r0 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            if (r0 == 0) goto L166
            com.apple.android.music.common.CustomImageView r0 = r1.f70039X
            r0.setCircularImage(r4)
        L166:
            r17 = 8224(0x2020, double:4.063E-320)
            long r17 = r25 & r17
            int r0 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            if (r0 == 0) goto L173
            com.apple.android.music.common.CustomImageView r0 = r1.f70039X
            r0.setBackgroundColor(r10)
        L173:
            long r17 = r25 & r32
            int r0 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            if (r0 == 0) goto L195
            androidx.databinding.f r0 = r1.f30570k
            r12 = r0
            q8.w0 r12 = (p338q8.InterfaceC6171w0) r12
            r20 = r13
            com.apple.android.music.common.CustomImageView r13 = r1.f70039X
            r17 = 0
            r18 = 0
            r19 = r15
            r15 = 0
            r0 = r16
            r16 = 0
            r21 = r22
            r22 = 0
            p338q8.G0.n(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            goto L197
        L195:
            r0 = r16
        L197:
            r12 = 8208(0x2010, double:4.0553E-320)
            long r12 = r25 & r12
            int r2 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r2 == 0) goto L1a4
            q8.Rd r2 = r1.f70124q0
            r2.q0(r9)
        L1a4:
            if (r29 == 0) goto L1b0
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70041Z
            I2.e.a(r2, r11)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70041Z
            r2.setVisibility(r8)
        L1b0:
            if (r36 == 0) goto L1be
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70042a0
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70042a0
            r2 = r42
            r0.setVisibility(r2)
        L1be:
            long r8 = r25 & r27
            int r0 = (r8 > r23 ? 1 : (r8 == r23 ? 0 : -1))
            if (r0 == 0) goto L1ce
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f70043b0
            p338q8.G0.z(r0, r3)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f70043b0
            p338q8.G0.y(r0, r3)
        L1ce:
            r2 = 12288(0x3000, double:6.071E-320)
            long r2 = r25 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L1db
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70044c0
            I2.e.a(r0, r5)
        L1db:
            r2 = 12294(0x3006, double:6.074E-320)
            long r2 = r25 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L1e8
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70044c0
            p338q8.T1.a(r0, r7, r6, r5)
        L1e8:
            q8.Rd r0 = r1.f70124q0
            r0.m()
            return
        L1ee:
            r0 = move-exception
            monitor-exit(r43)     // Catch: java.lang.Throwable -> L1ee
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70125r0     // Catch: java.lang.Throwable -> Lc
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
            q8.Rd r4 = r4.f70124q0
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
            r2.f70125r0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Rd r0 = r2.f70124q0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
