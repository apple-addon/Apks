package p338q8;

/* JADX INFO: renamed from: q8.hf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5933hf extends p338q8.AbstractC5916gf {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72563n0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72564i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72565j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72566k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72567l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f72568m0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5933hf.f72563n0 = r0
            r1 = 2131364543(0x7f0a0abf, float:1.8348926E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    public C5933hf(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.C5933hf.f72563n0
            r1 = 8
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            r1 = 6
            r1 = r0[r1]
            android.view.View r1 = (android.view.View) r1
            r3 = 1
            r3 = r0[r3]
            com.apple.android.music.common.CustomImageView r3 = (com.apple.android.music.common.CustomImageView) r3
            r4 = 7
            r4 = r0[r4]
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r5.<init>(r7, r1, r6, r3)
            r3 = -1
            r5.f72568m0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            android.view.View r6 = r5.f72476X
            r6.setTag(r2)
            com.apple.android.music.common.CustomImageView r6 = r5.f72477Y
            r6.setTag(r2)
            r6 = 0
            r6 = r0[r6]
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r6.setTag(r2)
            r6 = 2
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f72564i0 = r6
            r6.setTag(r2)
            r6 = 3
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f72565j0 = r6
            r6.setTag(r2)
            r6 = 4
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f72566k0 = r6
            r6.setTag(r2)
            r6 = 5
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f72567l0 = r6
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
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
            r4.f72482d0 = r5
            monitor-enter(r4)
            long r5 = r4.f72568m0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f72568m0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L3f
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72478Z = r5
            monitor-enter(r4)
            long r5 = r4.f72568m0     // Catch: java.lang.Throwable -> L3c
            r2 = 2
            long r5 = r5 | r2
            r4.f72568m0 = r5     // Catch: java.lang.Throwable -> L3c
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
            r4.f72484f0 = r6
            monitor-enter(r4)
            long r5 = r4.f72568m0     // Catch: java.lang.Throwable -> L57
            r2 = 4
            long r5 = r5 | r2
            r4.f72568m0 = r5     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L57:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L75
            java.lang.String r6 = (java.lang.String) r6
            r4.f72481c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72568m0     // Catch: java.lang.Throwable -> L72
            r2 = 8
            long r5 = r5 | r2
            r4.f72568m0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L90
            java.lang.String r6 = (java.lang.String) r6
            r4.f72480b0 = r6
            monitor-enter(r4)
            long r5 = r4.f72568m0     // Catch: java.lang.Throwable -> L8d
            r2 = 16
            long r5 = r5 | r2
            r4.f72568m0 = r5     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L8d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            throw r5
        L90:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto Lab
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f72486h0 = r6
            monitor-enter(r4)
            long r5 = r4.f72568m0     // Catch: java.lang.Throwable -> La8
            r2 = 32
            long r5 = r5 | r2
            r4.f72568m0 = r5     // Catch: java.lang.Throwable -> La8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            throw r5
        Lab:
            r1 = 26
            if (r1 != r5) goto Lc6
            java.lang.String r6 = (java.lang.String) r6
            r4.f72483e0 = r6
            monitor-enter(r4)
            long r5 = r4.f72568m0     // Catch: java.lang.Throwable -> Lc3
            r2 = 64
            long r5 = r5 | r2
            r4.f72568m0 = r5     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            throw r5
        Lc6:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Le1
            java.lang.String r6 = (java.lang.String) r6
            r4.f72479a0 = r6
            monitor-enter(r4)
            long r5 = r4.f72568m0     // Catch: java.lang.Throwable -> Lde
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f72568m0 = r5     // Catch: java.lang.Throwable -> Lde
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lde
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lde:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lde
            throw r5
        Le1:
            r1 = 391(0x187, float:5.48E-43)
            if (r1 != r5) goto Lfc
            java.lang.String r6 = (java.lang.String) r6
            r4.f72485g0 = r6
            monitor-enter(r4)
            long r5 = r4.f72568m0     // Catch: java.lang.Throwable -> Lf9
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f72568m0 = r5     // Catch: java.lang.Throwable -> Lf9
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf9
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lf9:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf9
            throw r5
        Lfc:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r33 = this;
            r1 = r33
            monitor-enter(r33)
            long r2 = r1.f72568m0     // Catch: java.lang.Throwable -> L180
            r4 = 0
            r1.f72568m0 = r4     // Catch: java.lang.Throwable -> L180
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L180
            float r0 = r1.f72482d0
            int r6 = r1.f72478Z
            java.lang.String r9 = r1.f72484f0
            java.lang.String r7 = r1.f72481c0
            java.lang.String r8 = r1.f72480b0
            java.lang.Integer r15 = r1.f72486h0
            java.lang.String r10 = r1.f72483e0
            java.lang.String r11 = r1.f72479a0
            java.lang.String r12 = r1.f72485g0
            r13 = 520(0x208, double:2.57E-321)
            long r16 = r2 & r13
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 1
            r18 = 8
            r19 = 0
            if (r16 == 0) goto L63
            if (r7 != 0) goto L2f
            r20 = r17
            goto L31
        L2f:
            r20 = r19
        L31:
            boolean r21 = android.text.TextUtils.isEmpty(r7)
            if (r16 == 0) goto L43
            if (r20 == 0) goto L3f
            r22 = 131072(0x20000, double:6.4758E-319)
        L3c:
            long r2 = r2 | r22
            goto L43
        L3f:
            r22 = 65536(0x10000, double:3.2379E-319)
            goto L3c
        L43:
            long r22 = r2 & r13
            int r16 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r16 == 0) goto L53
            if (r21 == 0) goto L50
            r22 = 8192(0x2000, double:4.0474E-320)
        L4d:
            long r2 = r2 | r22
            goto L53
        L50:
            r22 = 4096(0x1000, double:2.0237E-320)
            goto L4d
        L53:
            if (r21 == 0) goto L58
            r16 = r18
            goto L5a
        L58:
            r16 = r19
        L5a:
            r31 = r4
            r5 = r20
            r20 = r31
            r4 = r16
            goto L68
        L63:
            r20 = r4
            r4 = r19
            r5 = r4
        L68:
            r22 = 528(0x210, double:2.61E-321)
            long r24 = r2 & r22
            int r16 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r16 == 0) goto La0
            if (r8 != 0) goto L73
            goto L75
        L73:
            r17 = r19
        L75:
            boolean r24 = android.text.TextUtils.isEmpty(r8)
            if (r16 == 0) goto L86
            if (r17 == 0) goto L83
            r25 = 32768(0x8000, double:1.61895E-319)
        L80:
            long r2 = r2 | r25
            goto L86
        L83:
            r25 = 16384(0x4000, double:8.095E-320)
            goto L80
        L86:
            long r25 = r2 & r22
            int r16 = (r25 > r20 ? 1 : (r25 == r20 ? 0 : -1))
            if (r16 == 0) goto L96
            if (r24 == 0) goto L93
            r25 = 2048(0x800, double:1.012E-320)
        L90:
            long r2 = r2 | r25
            goto L96
        L93:
            r25 = 1024(0x400, double:5.06E-321)
            goto L90
        L96:
            if (r24 == 0) goto L9b
            r16 = r18
            goto L9d
        L9b:
            r16 = r19
        L9d:
            r27 = r16
            goto La4
        La0:
            r17 = r19
            r27 = r17
        La4:
            r24 = 768(0x300, double:3.794E-321)
            long r28 = r2 & r24
            int r16 = (r28 > r20 ? 1 : (r28 == r20 ? 0 : -1))
            if (r16 == 0) goto Lc6
            boolean r26 = android.text.TextUtils.isEmpty(r12)
            if (r16 == 0) goto Lbe
            if (r26 == 0) goto Lba
            r28 = 524288(0x80000, double:2.590327E-318)
        Lb7:
            long r2 = r2 | r28
            goto Lbe
        Lba:
            r28 = 262144(0x40000, double:1.295163E-318)
            goto Lb7
        Lbe:
            if (r26 == 0) goto Lc1
            goto Lc3
        Lc1:
            r18 = r19
        Lc3:
            r30 = r18
            goto Lc8
        Lc6:
            r30 = r19
        Lc8:
            long r18 = r2 & r22
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            r22 = r13
            r13 = 0
            if (r18 == 0) goto Lda
            if (r17 == 0) goto Ld5
            java.lang.String r8 = ""
        Ld5:
            android.text.Spanned r8 = android.text.Html.fromHtml(r8)
            goto Ldb
        Lda:
            r8 = r13
        Ldb:
            long r16 = r2 & r22
            int r19 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r19 == 0) goto Lea
            if (r5 == 0) goto Le5
            java.lang.String r7 = ""
        Le5:
            android.text.Spanned r5 = android.text.Html.fromHtml(r7)
            goto Leb
        Lea:
            r5 = r13
        Leb:
            r16 = 514(0x202, double:2.54E-321)
            long r16 = r2 & r16
            int r7 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r7 == 0) goto Lfe
            androidx.databinding.f r7 = r1.f30570k
            q8.W2 r7 = r7.p()
            android.view.View r14 = r1.f72476X
            r7.a(r6, r14, r13)
        Lfe:
            r6 = 576(0x240, double:2.846E-321)
            long r6 = r6 & r2
            int r6 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
            if (r6 == 0) goto L10a
            com.apple.android.music.common.CustomImageView r6 = r1.f72477Y
            r6.setBackgroundColor(r10)
        L10a:
            r6 = 513(0x201, double:2.535E-321)
            long r6 = r6 & r2
            int r6 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
            if (r6 == 0) goto L116
            com.apple.android.music.common.CustomImageView r6 = r1.f72477Y
            r6.setAspectRatio(r0)
        L116:
            r6 = 548(0x224, double:2.707E-321)
            long r6 = r6 & r2
            int r0 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
            if (r0 == 0) goto L141
            androidx.databinding.f r0 = r1.f30570k
            r7 = r0
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r13 = r8
            com.apple.android.music.common.CustomImageView r8 = r1.f72477Y
            r0 = r13
            r13 = 0
            r14 = 0
            r10 = 0
            r6 = r11
            r11 = 0
            r16 = r12
            r12 = 0
            r17 = r16
            r16 = 0
            r22 = r17
            r17 = 0
            r31 = r2
            r2 = r0
            r0 = r22
            r22 = r31
            p338q8.G0.n(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L146
        L141:
            r22 = r2
            r2 = r8
            r6 = r11
            r0 = r12
        L146:
            r7 = 640(0x280, double:3.16E-321)
            long r7 = r22 & r7
            int r3 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r3 == 0) goto L153
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72564i0
            I2.e.a(r3, r6)
        L153:
            if (r18 == 0) goto L161
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72565j0
            I2.e.a(r3, r2)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72565j0
            r3 = r27
            r2.setVisibility(r3)
        L161:
            if (r19 == 0) goto L16d
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72566k0
            I2.e.a(r2, r5)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72566k0
            r2.setVisibility(r4)
        L16d:
            long r2 = r22 & r24
            int r2 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r2 == 0) goto L17f
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72567l0
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72567l0
            r1 = r30
            r0.setVisibility(r1)
        L17f:
            return
        L180:
            r0 = move-exception
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L180
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72568m0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72568m0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
