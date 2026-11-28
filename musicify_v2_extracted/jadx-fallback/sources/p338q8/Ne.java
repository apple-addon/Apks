package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ne extends p338q8.Me {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70673w0 = null;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final p338q8.Rd f70674u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f70675v0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 8
            r0.<init>(r1)
            p338q8.Ne.f70673w0 = r0
            java.lang.String r1 = "calendar_badge_extra_small"
            java.lang.String r2 = "social_badges"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 6
            r3 = 7
            int[] r2 = new int[]{r2, r3}
            r3 = 2131558753(0x7f0d0161, float:1.874283E38)
            r4 = 2131560271(0x7f0d074f, float:1.874591E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public Ne(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.Ne.f70673w0
            r1 = 8
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r1, r0, r2)
            r1 = 6
            r1 = r0[r1]
            r6 = r1
            q8.x1 r6 = (p338q8.AbstractC6189x1) r6
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r1 = 1
            r1 = r0[r1]
            r8 = r1
            android.widget.FrameLayout r8 = (android.widget.FrameLayout) r8
            r1 = 5
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 4
            r1 = r0[r1]
            r10 = r1
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r1 = 0
            r1 = r0[r1]
            r11 = r1
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r1 = 3
            r1 = r0[r1]
            r12 = r1
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3 = r13
            r4 = r14
            r5 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13 = -1
            r3.f70675v0 = r13
            q8.x1 r13 = r3.f70581X
            if (r13 == 0) goto L43
            r13.l = r3
        L43:
            com.apple.android.music.common.CustomImageView r13 = r3.f70582Y
            r13.setTag(r2)
            android.widget.FrameLayout r13 = r3.f70583Z
            r13.setTag(r2)
            r13 = 7
            r13 = r0[r13]
            q8.Rd r13 = (p338q8.Rd) r13
            r3.f70674u0 = r13
            if (r13 == 0) goto L58
            r13.l = r3
        L58:
            com.apple.android.music.common.views.CustomTextView r13 = r3.f70584a0
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f70585b0
            r13.setTag(r2)
            androidx.constraintlayout.widget.ConstraintLayout r13 = r3.f70586c0
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f70587d0
            r13.setTag(r2)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r13, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.x1 r5 = (p338q8.AbstractC6189x1) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f70675v0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f70675v0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 186(0xba, float:2.6E-43)
            if (r1 != r5) goto L20
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f70596m0 = r5
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L1d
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
            r4.f70599p0 = r5
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L3c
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
            r4.f70598o0 = r5
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L5b
            r2 = 8
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L5b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            throw r5
        L5e:
            r1 = 41
            if (r1 != r5) goto L79
            java.util.List r6 = (java.util.List) r6
            r4.f70597n0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L76
            r2 = 16
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L76
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L76:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            throw r5
        L79:
            r1 = 26
            if (r1 != r5) goto L94
            java.lang.String r6 = (java.lang.String) r6
            r4.f70589f0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L91
            r2 = 32
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L91
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L91:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            throw r5
        L94:
            r1 = 425(0x1a9, float:5.96E-43)
            if (r1 != r5) goto Laf
            java.lang.String r6 = (java.lang.String) r6
            r4.f70594k0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> Lac
            r2 = 64
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lac:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            throw r5
        Laf:
            r1 = 295(0x127, float:4.13E-43)
            if (r1 != r5) goto Lca
            java.lang.String r6 = (java.lang.String) r6
            r4.f70600q0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> Lc7
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            throw r5
        Lca:
            r1 = 84
            if (r1 != r5) goto Le5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70603t0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> Le2
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> Le2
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
            r4.f70588e0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> Lfd
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> Lfd
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lfd:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            throw r5
        L100:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L11b
            java.lang.String r6 = (java.lang.String) r6
            r4.f70593j0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L118
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L118
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L118:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            throw r5
        L11b:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L136
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70590g0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L133
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L133
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L133:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            throw r5
        L136:
            r1 = 28
            if (r1 != r5) goto L151
            com.apple.android.music.i0 r6 = (com.apple.android.music.EnumC3607i0) r6
            r4.f70591h0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L14e
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L14e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L14e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            throw r5
        L151:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto L16c
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70595l0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L169
            r2 = 8192(0x2000, double:4.0474E-320)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L169
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L169
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L169:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L169
            throw r5
        L16c:
            r1 = 103(0x67, float:1.44E-43)
            if (r1 != r5) goto L187
            java.lang.String r6 = (java.lang.String) r6
            r4.f70601r0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L184
            r2 = 16384(0x4000, double:8.095E-320)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L184
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L184
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L184:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L184
            throw r5
        L187:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L1a3
            java.lang.String r6 = (java.lang.String) r6
            r4.f70592i0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L1a0
            r2 = 32768(0x8000, double:1.61895E-319)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L1a0
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a0
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1a0:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a0
            throw r5
        L1a3:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L1bf
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70602s0 = r6
            monitor-enter(r4)
            long r5 = r4.f70675v0     // Catch: java.lang.Throwable -> L1bc
            r2 = 65536(0x10000, double:3.2379E-319)
            long r5 = r5 | r2
            r4.f70675v0 = r5     // Catch: java.lang.Throwable -> L1bc
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1bc
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1bc:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1bc
            throw r5
        L1bf:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r56 = this;
            r1 = r56
            monitor-enter(r56)
            long r2 = r1.f70675v0     // Catch: java.lang.Throwable -> L388
            r4 = 0
            r1.f70675v0 = r4     // Catch: java.lang.Throwable -> L388
            monitor-exit(r56)     // Catch: java.lang.Throwable -> L388
            float r0 = r1.f70596m0
            boolean r6 = r1.f70599p0
            boolean r7 = r1.f70598o0
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r8 = r1.f70597n0
            java.lang.String r9 = r1.f70589f0
            java.lang.String r10 = r1.f70594k0
            java.lang.String r11 = r1.f70600q0
            java.lang.Integer r12 = r1.f70603t0
            java.lang.String r15 = r1.f70588e0
            java.lang.String r13 = r1.f70593j0
            java.lang.Integer r14 = r1.f70590g0
            r24 = r4
            com.apple.android.music.i0 r4 = r1.f70591h0
            java.lang.Integer r5 = r1.f70595l0
            r16 = r2
            java.lang.String r2 = r1.f70601r0
            java.lang.String r3 = r1.f70592i0
            r18 = r5
            java.lang.Boolean r5 = r1.f70602s0
            r19 = 131074(0x20002, double:6.4759E-319)
            long r21 = r16 & r19
            int r21 = (r21 > r24 ? 1 : (r21 == r24 ? 0 : -1))
            r22 = 1
            r23 = r5
            r26 = 0
            if (r21 == 0) goto L76
            r27 = 1065353216(0x3f800000, float:1.0)
            int r27 = (r0 > r27 ? 1 : (r0 == r27 ? 0 : -1))
            if (r27 <= 0) goto L48
            r27 = r22
            goto L4a
        L48:
            r27 = r26
        L4a:
            if (r21 == 0) goto L58
            if (r27 == 0) goto L54
            r28 = 33554432(0x2000000, double:1.6578092E-316)
        L51:
            long r16 = r16 | r28
            goto L58
        L54:
            r28 = 16777216(0x1000000, double:8.289046E-317)
            goto L51
        L58:
            if (r27 == 0) goto L6a
            android.widget.FrameLayout r5 = r1.f70583Z
            android.content.res.Resources r5 = r5.getResources()
            r21 = r10
            r10 = 2132020209(0x7f140bf1, float:1.9678775E38)
        L65:
            java.lang.String r5 = r5.getString(r10)
            goto L79
        L6a:
            r21 = r10
            android.widget.FrameLayout r5 = r1.f70583Z
            android.content.res.Resources r5 = r5.getResources()
            r10 = 2132019913(0x7f140ac9, float:1.9678174E38)
            goto L65
        L76:
            r21 = r10
            r5 = 0
        L79:
            r28 = 131136(0x20040, double:6.479E-319)
            long r30 = r16 & r28
            int r10 = (r30 > r24 ? 1 : (r30 == r24 ? 0 : -1))
            r30 = 8
            if (r10 == 0) goto Lbb
            boolean r31 = android.text.TextUtils.isEmpty(r21)
            if (r21 != 0) goto L8d
            r32 = r22
            goto L8f
        L8d:
            r32 = r26
        L8f:
            if (r10 == 0) goto L9d
            if (r31 == 0) goto L99
            r33 = 2097152(0x200000, double:1.036131E-317)
        L96:
            long r16 = r16 | r33
            goto L9d
        L99:
            r33 = 1048576(0x100000, double:5.180654E-318)
            goto L96
        L9d:
            long r33 = r16 & r28
            int r10 = (r33 > r24 ? 1 : (r33 == r24 ? 0 : -1))
            if (r10 == 0) goto Lb3
            if (r32 == 0) goto Lad
            r33 = 137438953472(0x2000000000, double:6.7903865311E-313)
        Laa:
            long r16 = r16 | r33
            goto Lb3
        Lad:
            r33 = 68719476736(0x1000000000, double:3.39519326554E-313)
            goto Laa
        Lb3:
            if (r31 == 0) goto Lb8
            r10 = r30
            goto Lbf
        Lb8:
            r10 = r26
            goto Lbf
        Lbb:
            r10 = r26
            r32 = r10
        Lbf:
            r33 = 196864(0x30100, double:9.72637E-319)
            long r35 = r16 & r33
            int r31 = (r35 > r24 ? 1 : (r35 == r24 ? 0 : -1))
            if (r31 == 0) goto Ldd
            if (r12 == 0) goto Lcd
            r35 = r22
            goto Lcf
        Lcd:
            r35 = r26
        Lcf:
            if (r31 == 0) goto Ldf
            if (r35 == 0) goto Ld9
            r36 = 524288(0x80000, double:2.590327E-318)
        Ld6:
            long r16 = r16 | r36
            goto Ldf
        Ld9:
            r36 = 262144(0x40000, double:1.295163E-318)
            goto Ld6
        Ldd:
            r35 = r26
        Ldf:
            r36 = 145920(0x23a00, double:7.2094E-319)
            long r38 = r16 & r36
            int r31 = (r38 > r24 ? 1 : (r38 == r24 ? 0 : -1))
            r38 = r13
            r39 = 135168(0x21000, double:6.6782E-319)
            if (r31 == 0) goto L135
            long r41 = r16 & r39
            int r31 = (r41 > r24 ? 1 : (r41 == r24 ? 0 : -1))
            if (r31 == 0) goto L11e
            com.apple.android.music.i0 r13 = com.apple.android.music.EnumC3607i0.CIRCLE
            if (r4 != r13) goto Lfa
            r13 = r22
            goto Lfc
        Lfa:
            r13 = r26
        Lfc:
            if (r31 == 0) goto L10e
            if (r13 == 0) goto L108
            r42 = 2241972928512(0x20a00000000, double:1.107681802884E-311)
        L105:
            long r16 = r16 | r42
            goto L10e
        L108:
            r42 = 1120986464256(0x10500000000, double:5.53840901442E-312)
            goto L105
        L10e:
            if (r13 == 0) goto L113
            r31 = 17
            goto L116
        L113:
            r31 = 8388611(0x800003, float:1.1754948E-38)
        L116:
            if (r13 == 0) goto L11b
            r42 = 4
            goto L124
        L11b:
            r42 = 5
            goto L124
        L11e:
            r13 = r26
            r31 = r13
            r42 = r31
        L124:
            int r18 = androidx.databinding.ViewDataBinding.e0(r18)
            r55 = r31
            r31 = r4
            r4 = r55
            r55 = r42
            r42 = r14
            r14 = r55
            goto L13f
        L135:
            r31 = r4
            r42 = r14
            r4 = r26
            r13 = r4
            r14 = r13
            r18 = r14
        L13f:
            r43 = 132096(0x20400, double:6.5264E-319)
            long r45 = r16 & r43
            int r45 = (r45 > r24 ? 1 : (r45 == r24 ? 0 : -1))
            if (r45 == 0) goto L18d
            if (r38 != 0) goto L14d
            r46 = r22
            goto L14f
        L14d:
            r46 = r26
        L14f:
            boolean r47 = android.text.TextUtils.isEmpty(r38)
            if (r45 == 0) goto L161
            if (r46 == 0) goto L15d
            r48 = 536870912(0x20000000, double:2.65249474E-315)
        L15a:
            long r16 = r16 | r48
            goto L161
        L15d:
            r48 = 268435456(0x10000000, double:1.32624737E-315)
            goto L15a
        L161:
            long r48 = r16 & r43
            int r45 = (r48 > r24 ? 1 : (r48 == r24 ? 0 : -1))
            if (r45 == 0) goto L175
            if (r47 == 0) goto L171
            r48 = 2281701376(0x88000000, double:1.127310264E-314)
        L16e:
            long r16 = r16 | r48
            goto L175
        L171:
            r48 = 1140850688(0x44000000, double:5.63655132E-315)
            goto L16e
        L175:
            if (r47 == 0) goto L179
            r22 = 2
        L179:
            if (r47 == 0) goto L17e
            r45 = r30
            goto L180
        L17e:
            r45 = r26
        L180:
            r55 = r45
            r45 = r6
            r6 = r22
            r22 = r46
            r46 = r7
            r7 = r55
            goto L196
        L18d:
            r45 = r6
            r46 = r7
            r6 = r26
            r7 = r6
            r22 = r7
        L196:
            r47 = 147584(0x24080, double:7.2916E-319)
            long r49 = r16 & r47
            int r49 = (r49 > r24 ? 1 : (r49 == r24 ? 0 : -1))
            r50 = 8388608(0x800000, double:4.144523E-317)
            if (r49 == 0) goto L1b3
            boolean r52 = android.text.TextUtils.isEmpty(r2)
            if (r49 == 0) goto L1b5
            if (r52 == 0) goto L1ad
            long r16 = r16 | r50
            goto L1b5
        L1ad:
            r53 = 4194304(0x400000, double:2.0722615E-317)
            long r16 = r16 | r53
            goto L1b5
        L1b3:
            r52 = r26
        L1b5:
            long r53 = r16 & r43
            int r49 = (r53 > r24 ? 1 : (r53 == r24 ? 0 : -1))
            if (r49 == 0) goto L1cb
            if (r22 == 0) goto L1c0
            java.lang.String r22 = ""
            goto L1c2
        L1c0:
            r22 = r38
        L1c2:
            android.text.Spanned r22 = android.text.Html.fromHtml(r22)
            r38 = r3
            r3 = r22
            goto L1ce
        L1cb:
            r38 = r3
            r3 = 0
        L1ce:
            long r49 = r16 & r50
            int r22 = (r49 > r24 ? 1 : (r49 == r24 ? 0 : -1))
            if (r22 == 0) goto L1d9
            boolean r22 = android.text.TextUtils.isEmpty(r11)
            goto L1db
        L1d9:
            r22 = r26
        L1db:
            long r49 = r16 & r28
            int r49 = (r49 > r24 ? 1 : (r49 == r24 ? 0 : -1))
            if (r49 == 0) goto L1ee
            if (r32 == 0) goto L1e5
            java.lang.String r21 = ""
        L1e5:
            android.text.Spanned r21 = android.text.Html.fromHtml(r21)
            r32 = r6
            r6 = r21
            goto L1f1
        L1ee:
            r32 = r6
            r6 = 0
        L1f1:
            long r49 = r16 & r33
            int r21 = (r49 > r24 ? 1 : (r49 == r24 ? 0 : -1))
            if (r21 == 0) goto L201
            if (r35 == 0) goto L1fa
            goto L1fc
        L1fa:
            r23 = 0
        L1fc:
            r35 = r7
            r7 = r23
            goto L204
        L201:
            r35 = r7
            r7 = 0
        L204:
            long r49 = r16 & r47
            int r21 = (r49 > r24 ? 1 : (r49 == r24 ? 0 : -1))
            if (r21 == 0) goto L225
            if (r52 == 0) goto L20d
            goto L20f
        L20d:
            r22 = r26
        L20f:
            if (r21 == 0) goto L221
            if (r22 == 0) goto L21b
            r49 = 549755813888(0x8000000000, double:2.716154612436E-312)
        L218:
            long r16 = r16 | r49
            goto L221
        L21b:
            r49 = 274877906944(0x4000000000, double:1.35807730622E-312)
            goto L218
        L221:
            if (r22 == 0) goto L225
            r26 = r30
        L225:
            r49 = r16
            r16 = r15
            r15 = r26
            long r21 = r49 & r47
            int r17 = (r21 > r24 ? 1 : (r21 == r24 ? 0 : -1))
            r26 = r3
            if (r17 == 0) goto L23a
            q8.x1 r3 = r1.f70581X
            android.view.View r3 = r3.f30564d
            r3.setVisibility(r15)
        L23a:
            r21 = 131072(0x20000, double:6.4758E-319)
            long r21 = r49 & r21
            int r3 = (r21 > r24 ? 1 : (r21 == r24 ? 0 : -1))
            if (r3 == 0) goto L270
            q8.x1 r3 = r1.f70581X
            android.view.View r15 = r1.f30564d
            r30 = r7
            r7 = 2131100656(0x7f0603f0, float:1.78137E38)
            int r7 = androidx.databinding.ViewDataBinding.p(r15, r7)
            r3.o0(r7)
            q8.x1 r3 = r1.f70581X
            android.view.View r7 = r1.f30564d
            r15 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r7 = androidx.databinding.ViewDataBinding.p(r7, r15)
            r3.q0(r7)
            q8.x1 r3 = r1.f70581X
            android.view.View r7 = r1.f30564d
            r15 = 2131099777(0x7f060081, float:1.7811917E38)
            int r7 = androidx.databinding.ViewDataBinding.p(r7, r15)
            r3.s0(r7)
            goto L272
        L270:
            r30 = r7
        L272:
            r21 = 147456(0x24000, double:7.2853E-319)
            long r21 = r49 & r21
            int r3 = (r21 > r24 ? 1 : (r21 == r24 ? 0 : -1))
            if (r3 == 0) goto L280
            q8.x1 r3 = r1.f70581X
            r3.p0(r2)
        L280:
            r2 = 131200(0x20080, double:6.48214E-319)
            long r2 = r49 & r2
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 == 0) goto L28e
            q8.x1 r2 = r1.f70581X
            r2.r0(r11)
        L28e:
            long r2 = r49 & r19
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 == 0) goto L29e
            com.apple.android.music.common.CustomImageView r2 = r1.f70582Y
            r2.setAspectRatio(r0)
            android.widget.FrameLayout r0 = r1.f70583Z
            p338q8.G0.a(r0, r5)
        L29e:
            long r2 = r49 & r39
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L2cd
            com.apple.android.music.common.CustomImageView r0 = r1.f70582Y
            r0.setCircularImage(r13)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70584a0
            r0.setGravity(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70585b0
            r0.setGravity(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70587d0
            r0.setGravity(r4)
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 17
            if (r0 < r2) goto L2cd
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70584a0
            r0.setTextAlignment(r14)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70585b0
            r0.setTextAlignment(r14)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70587d0
            r0.setTextAlignment(r14)
        L2cd:
            r2 = 131104(0x20020, double:6.4774E-319)
            long r2 = r49 & r2
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L2db
            com.apple.android.music.common.CustomImageView r0 = r1.f70582Y
            r0.setBackgroundColor(r9)
        L2db:
            long r2 = r49 & r36
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L2fd
            androidx.databinding.f r0 = r1.f30570k
            r13 = r0
            q8.w0 r13 = (p338q8.InterfaceC6171w0) r13
            com.apple.android.music.common.CustomImageView r14 = r1.f70582Y
            r22 = r18
            r18 = 0
            r19 = 0
            r15 = r16
            r16 = 0
            r17 = 0
            r23 = 0
            r20 = r31
            r21 = r42
            p338q8.G0.n(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
        L2fd:
            r2 = 131088(0x20010, double:6.4766E-319)
            long r2 = r49 & r2
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L30b
            q8.Rd r0 = r1.f70674u0
            r0.q0(r8)
        L30b:
            long r2 = r49 & r28
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L31b
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70584a0
            I2.e.a(r0, r6)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70584a0
            r0.setVisibility(r10)
        L31b:
            long r2 = r49 & r33
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L33d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70584a0
            r2 = r30
            p338q8.T1.k(r0, r2, r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70585b0
            p338q8.T1.k(r0, r2, r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70587d0
            p338q8.T1.o(r0, r2, r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70587d0
            r3 = 0
            p338q8.T1.p(r0, r2, r12, r3)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70587d0
            p338q8.T1.j(r0, r2)
        L33d:
            long r2 = r49 & r43
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L358
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70585b0
            r2 = r26
            I2.e.a(r0, r2)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70585b0
            r2 = r35
            r0.setVisibility(r2)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70587d0
            r2 = r32
            r0.setMaxLines(r2)
        L358:
            r2 = 163840(0x28000, double:8.09477E-319)
            long r2 = r49 & r2
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L369
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70587d0
            r2 = r38
            I2.e.a(r0, r2)
            goto L36b
        L369:
            r2 = r38
        L36b:
            r3 = 163852(0x2800c, double:8.09536E-319)
            long r3 = r49 & r3
            int r0 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r0 == 0) goto L37d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70587d0
            r3 = r45
            r4 = r46
            p338q8.T1.a(r0, r4, r3, r2)
        L37d:
            q8.x1 r0 = r1.f70581X
            r0.m()
            q8.Rd r0 = r1.f70674u0
            r0.m()
            return
        L388:
            r0 = move-exception
            monitor-exit(r56)     // Catch: java.lang.Throwable -> L388
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70675v0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L23
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.x1 r0 = r4.f70581X
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Rd r4 = r4.f70674u0
            boolean r4 = r4.v()
            if (r4 == 0) goto L21
            return r1
        L21:
            r4 = 0
            return r4
        L23:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 131072(0x20000, double:6.4758E-319)
            r2.f70675v0 = r0     // Catch: java.lang.Throwable -> L15
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            q8.x1 r0 = r2.f70581X
            r0.x()
            q8.Rd r0 = r2.f70674u0
            r0.x()
            r2.b0()
            return
        L15:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r0
    }
}
