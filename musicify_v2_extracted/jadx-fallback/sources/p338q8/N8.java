package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N8 extends p338q8.M8 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70654o0 = null;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final android.view.View f70655m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f70656n0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.N8.f70654o0 = r0
            r1 = 2131362224(0x7f0a01b0, float:1.8344223E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public N8(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            android.util.SparseIntArray r0 = p338q8.N8.f70654o0
            r1 = 10
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r1, r2, r0)
            r1 = 6
            r1 = r0[r1]
            r6 = r1
            android.widget.ImageButton r6 = (android.widget.ImageButton) r6
            r1 = 9
            r1 = r0[r1]
            androidx.constraintlayout.widget.Barrier r1 = (androidx.constraintlayout.widget.Barrier) r1
            r1 = 7
            r1 = r0[r1]
            r7 = r1
            android.widget.ImageButton r7 = (android.widget.ImageButton) r7
            r1 = 8
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextToggleButton r8 = (com.apple.android.music.common.views.CustomTextToggleButton) r8
            r1 = 2
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.Monogram r9 = (com.apple.android.music.common.views.Monogram) r9
            r1 = 3
            r1 = r0[r1]
            r10 = r1
            com.apple.android.music.common.CustomImageView r10 = (com.apple.android.music.common.CustomImageView) r10
            r1 = 5
            r1 = r0[r1]
            r11 = r1
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r1 = 4
            r1 = r0[r1]
            r12 = r1
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3 = r13
            r4 = r14
            r5 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13 = -1
            r3.f70656n0 = r13
            android.widget.ImageButton r13 = r3.f70535X
            r13.setTag(r2)
            android.widget.ImageButton r13 = r3.f70536Y
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextToggleButton r13 = r3.f70537Z
            r13.setTag(r2)
            r13 = 0
            r13 = r0[r13]
            androidx.constraintlayout.widget.ConstraintLayout r13 = (androidx.constraintlayout.widget.ConstraintLayout) r13
            r13.setTag(r2)
            r13 = 1
            r13 = r0[r13]
            android.view.View r13 = (android.view.View) r13
            r3.f70655m0 = r13
            r13.setTag(r2)
            com.apple.android.music.common.views.Monogram r13 = r3.f70538a0
            r13.setTag(r2)
            com.apple.android.music.common.CustomImageView r13 = r3.f70539b0
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f70540c0
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f70541d0
            r13.setTag(r2)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r13, r3)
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
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            return r1
        Lb:
            r0 = 386(0x182, float:5.41E-43)
            if (r0 != r5) goto L26
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70546i0 = r6
            monitor-enter(r4)
            long r5 = r4.f70656n0     // Catch: java.lang.Throwable -> L23
            r2 = 2
            long r5 = r5 | r2
            r4.f70656n0 = r5     // Catch: java.lang.Throwable -> L23
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L23:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r5
        L26:
            r0 = 190(0xbe, float:2.66E-43)
            if (r0 != r5) goto L41
            java.lang.String r6 = (java.lang.String) r6
            r4.f70544g0 = r6
            monitor-enter(r4)
            long r5 = r4.f70656n0     // Catch: java.lang.Throwable -> L3e
            r2 = 4
            long r5 = r5 | r2
            r4.f70656n0 = r5     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L3e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            throw r5
        L41:
            r0 = 405(0x195, float:5.68E-43)
            if (r0 != r5) goto L48
            java.lang.String r6 = (java.lang.String) r6
            return r1
        L48:
            r0 = 424(0x1a8, float:5.94E-43)
            if (r0 != r5) goto L63
            java.lang.String r6 = (java.lang.String) r6
            r4.f70543f0 = r6
            monitor-enter(r4)
            long r5 = r4.f70656n0     // Catch: java.lang.Throwable -> L60
            r2 = 16
            long r5 = r5 | r2
            r4.f70656n0 = r5     // Catch: java.lang.Throwable -> L60
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L60
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L60:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L60
            throw r5
        L63:
            r0 = 385(0x181, float:5.4E-43)
            if (r0 != r5) goto L7e
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70547j0 = r6
            monitor-enter(r4)
            long r5 = r4.f70656n0     // Catch: java.lang.Throwable -> L7b
            r2 = 32
            long r5 = r5 | r2
            r4.f70656n0 = r5     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7b
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L7b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7b
            throw r5
        L7e:
            r0 = 65
            if (r0 != r5) goto L99
            java.lang.String r6 = (java.lang.String) r6
            r4.f70548k0 = r6
            monitor-enter(r4)
            long r5 = r4.f70656n0     // Catch: java.lang.Throwable -> L96
            r2 = 64
            long r5 = r5 | r2
            r4.f70656n0 = r5     // Catch: java.lang.Throwable -> L96
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L96
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L96:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L96
            throw r5
        L99:
            r0 = 382(0x17e, float:5.35E-43)
            if (r0 != r5) goto Lb4
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70545h0 = r6
            monitor-enter(r4)
            long r5 = r4.f70656n0     // Catch: java.lang.Throwable -> Lb1
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f70656n0 = r5     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb1
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        Lb1:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb1
            throw r5
        Lb4:
            r0 = 227(0xe3, float:3.18E-43)
            if (r0 != r5) goto Lcf
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70549l0 = r6
            monitor-enter(r4)
            long r5 = r4.f70656n0     // Catch: java.lang.Throwable -> Lcc
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f70656n0 = r5     // Catch: java.lang.Throwable -> Lcc
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lcc
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        Lcc:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lcc
            throw r5
        Lcf:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r5) goto Lea
            java.lang.String r6 = (java.lang.String) r6
            r4.f70542e0 = r6
            monitor-enter(r4)
            long r5 = r4.f70656n0     // Catch: java.lang.Throwable -> Le7
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f70656n0 = r5     // Catch: java.lang.Throwable -> Le7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le7
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        Le7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le7
            throw r5
        Lea:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r30 = this;
            r1 = r30
            monitor-enter(r30)
            long r2 = r1.f70656n0     // Catch: java.lang.Throwable -> L164
            r4 = 0
            r1.f70656n0 = r4     // Catch: java.lang.Throwable -> L164
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L164
            java.lang.Boolean r0 = r1.f70546i0
            java.lang.String r8 = r1.f70544g0
            java.lang.String r6 = r1.f70543f0
            java.lang.Boolean r7 = r1.f70547j0
            java.lang.String r9 = r1.f70548k0
            java.lang.Boolean r10 = r1.f70545h0
            java.lang.Boolean r11 = r1.f70549l0
            java.lang.String r12 = r1.f70542e0
            r13 = 1026(0x402, double:5.07E-321)
            long r15 = r2 & r13
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 8
            r17 = 0
            if (r15 == 0) goto L3c
            boolean r0 = androidx.databinding.ViewDataBinding.f0(r0)
            if (r15 == 0) goto L36
            if (r0 == 0) goto L33
            r18 = 16384(0x4000, double:8.095E-320)
        L30:
            long r2 = r2 | r18
            goto L36
        L33:
            r18 = 8192(0x2000, double:4.0474E-320)
            goto L30
        L36:
            if (r0 == 0) goto L39
            goto L3c
        L39:
            r0 = r16
            goto L3e
        L3c:
            r0 = r17
        L3e:
            r18 = 1028(0x404, double:5.08E-321)
            long r20 = r2 & r18
            int r15 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r20 = r4
            r4 = 1
            if (r15 == 0) goto L63
            if (r8 == 0) goto L4d
            r5 = r4
            goto L4f
        L4d:
            r5 = r17
        L4f:
            if (r15 == 0) goto L5d
            if (r5 == 0) goto L59
            r22 = 1048576(0x100000, double:5.180654E-318)
        L56:
            long r2 = r2 | r22
            goto L5d
        L59:
            r22 = 524288(0x80000, double:2.590327E-318)
            goto L56
        L5d:
            if (r5 == 0) goto L60
            goto L63
        L60:
            r5 = r16
            goto L65
        L63:
            r5 = r17
        L65:
            r22 = 1040(0x410, double:5.14E-321)
            long r24 = r2 & r22
            int r15 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r15 == 0) goto L85
            if (r6 != 0) goto L72
            r24 = r4
            goto L74
        L72:
            r24 = r17
        L74:
            if (r15 == 0) goto L80
            if (r24 == 0) goto L7d
            r25 = 4096(0x1000, double:2.0237E-320)
        L7a:
            long r2 = r2 | r25
            goto L80
        L7d:
            r25 = 2048(0x800, double:1.012E-320)
            goto L7a
        L80:
            if (r24 == 0) goto L85
            r15 = r16
            goto L87
        L85:
            r15 = r17
        L87:
            r24 = 1056(0x420, double:5.217E-321)
            long r26 = r2 & r24
            int r26 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            if (r26 == 0) goto Lac
            boolean r7 = androidx.databinding.ViewDataBinding.f0(r7)
            if (r7 != r4) goto L96
            goto L98
        L96:
            r4 = r17
        L98:
            if (r26 == 0) goto La6
            if (r4 == 0) goto La2
            r26 = 262144(0x40000, double:1.295163E-318)
        L9f:
            long r2 = r2 | r26
            goto La6
        La2:
            r26 = 131072(0x20000, double:6.4758E-319)
            goto L9f
        La6:
            if (r4 == 0) goto La9
            goto Lac
        La9:
            r4 = r16
            goto Lae
        Lac:
            r4 = r17
        Lae:
            r26 = 1152(0x480, double:5.69E-321)
            long r28 = r2 & r26
            int r7 = (r28 > r20 ? 1 : (r28 == r20 ? 0 : -1))
            if (r7 == 0) goto Lcf
            boolean r10 = androidx.databinding.ViewDataBinding.f0(r10)
            if (r7 == 0) goto Lc8
            if (r10 == 0) goto Lc4
            r28 = 65536(0x10000, double:3.2379E-319)
        Lc1:
            long r2 = r2 | r28
            goto Lc8
        Lc4:
            r28 = 32768(0x8000, double:1.61895E-319)
            goto Lc1
        Lc8:
            if (r10 == 0) goto Lcc
            r16 = r17
        Lcc:
            r7 = r16
            goto Ld1
        Lcf:
            r7 = r17
        Ld1:
            r28 = 1280(0x500, double:6.324E-321)
            long r28 = r2 & r28
            int r10 = (r28 > r20 ? 1 : (r28 == r20 ? 0 : -1))
            if (r10 == 0) goto Ldd
            boolean r17 = androidx.databinding.ViewDataBinding.f0(r11)
        Ldd:
            r11 = r17
            r16 = 1536(0x600, double:7.59E-321)
            long r16 = r2 & r16
            int r16 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            long r26 = r2 & r26
            int r17 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            r26 = r13
            if (r17 == 0) goto Lf7
            android.widget.ImageButton r13 = r1.f70535X
            r13.setVisibility(r7)
            android.widget.ImageButton r13 = r1.f70536Y
            r13.setVisibility(r7)
        Lf7:
            if (r10 == 0) goto Lfe
            com.apple.android.music.common.views.CustomTextToggleButton r7 = r1.f70537Z
            I2.a.a(r7, r11)
        Lfe:
            r10 = 1088(0x440, double:5.375E-321)
            long r10 = r10 & r2
            int r7 = (r10 > r20 ? 1 : (r10 == r20 ? 0 : -1))
            if (r7 == 0) goto L10a
            com.apple.android.music.common.views.CustomTextToggleButton r7 = r1.f70537Z
            I2.e.a(r7, r9)
        L10a:
            long r9 = r2 & r26
            int r7 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
            if (r7 == 0) goto L115
            com.apple.android.music.common.views.CustomTextToggleButton r7 = r1.f70537Z
            r7.setVisibility(r0)
        L115:
            long r9 = r2 & r24
            int r0 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
            if (r0 == 0) goto L120
            android.view.View r0 = r1.f70655m0
            r0.setVisibility(r4)
        L120:
            if (r16 == 0) goto L12c
            com.apple.android.music.common.views.Monogram r0 = r1.f70538a0
            r0.setUserName(r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70541d0
            I2.e.a(r0, r12)
        L12c:
            long r9 = r2 & r18
            int r0 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
            if (r0 == 0) goto L151
            com.apple.android.music.common.CustomImageView r0 = r1.f70539b0
            r0.setVisibility(r5)
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r7 = r1.f70539b0
            r17 = r15
            r15 = 0
            r16 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r4 = r6
            r6 = r0
            r0 = r4
            r4 = r17
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L153
        L151:
            r0 = r6
            r4 = r15
        L153:
            long r2 = r2 & r22
            int r2 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r2 == 0) goto L163
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70540c0
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70540c0
            r0.setVisibility(r4)
        L163:
            return
        L164:
            r0 = move-exception
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L164
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70656n0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 1024(0x400, double:5.06E-321)
            r2.f70656n0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
