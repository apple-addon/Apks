package p338q8;

/* JADX INFO: renamed from: q8.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6092r6 extends p338q8.AbstractC6076q6 implements U8.b.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73360o0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.PageHeaderActionButton f73361h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.views.TintableImageView f73362i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.b f73363j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.b f73364k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f73365l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.b f73366m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f73367n0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6092r6.f73360o0 = r0
            r1 = 2131363376(0x7f0a0630, float:1.834656E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362604(0x7f0a032c, float:1.8344993E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363709(0x7f0a077d, float:1.8347234E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public C6092r6(androidx.databinding.f r16, android.view.View r17) {
            r15 = this;
            r2 = r17
            android.util.SparseIntArray r0 = p338q8.C6092r6.f73360o0
            r1 = 11
            r9 = 0
            r3 = r16
            java.lang.Object[] r10 = androidx.databinding.ViewDataBinding.C(r3, r2, r1, r9, r0)
            r0 = 9
            r0 = r10[r0]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0 = 0
            r0 = r10[r0]
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            r1 = 8
            r1 = r10[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r11 = 3
            r1 = r10[r11]
            r4 = r1
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r12 = 4
            r1 = r10[r12]
            r5 = r1
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r1 = 5
            r1 = r10[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r13 = 2
            r1 = r10[r13]
            r7 = r1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r14 = 1
            r1 = r10[r14]
            r8 = r1
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r1 = 10
            r1 = r10[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1 = r3
            r3 = r0
            r0 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r3 = -1
            r15.f73367n0 = r3
            android.widget.RelativeLayout r1 = r15.f73262X
            r1.setTag(r9)
            com.apple.android.music.common.views.CustomTextView r1 = r15.f73263Y
            r1.setTag(r9)
            com.apple.android.music.common.views.CustomTextView r1 = r15.f73264Z
            r1.setTag(r9)
            com.apple.android.music.common.views.CustomTextView r1 = r15.f73265a0
            r1.setTag(r9)
            android.widget.ImageView r1 = r15.f73266b0
            r1.setTag(r9)
            com.apple.android.music.common.CustomImageView r1 = r15.f73267c0
            r1.setTag(r9)
            r1 = 6
            r1 = r10[r1]
            com.apple.android.music.common.PageHeaderActionButton r1 = (com.apple.android.music.common.PageHeaderActionButton) r1
            r15.f73361h0 = r1
            r1.setTag(r9)
            r1 = 7
            r1 = r10[r1]
            com.apple.android.music.common.views.TintableImageView r1 = (com.apple.android.music.common.views.TintableImageView) r1
            r15.f73362i0 = r1
            r1.setTag(r9)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r15)
            U8.b r1 = new U8.b
            r1.<init>(r15, r11)
            r15.f73363j0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r15, r14)
            r15.f73364k0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r15, r12)
            r15.f73365l0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r15, r13)
            r15.f73366m0 = r1
            r15.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L59
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f73367n0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73367n0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f73367n0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f73367n0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f73367n0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f73367n0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f73367n0     // Catch: java.lang.Throwable -> L45
            r0 = 64
            long r4 = r4 | r0
            r2.f73367n0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 370(0x172, float:5.18E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f73367n0     // Catch: java.lang.Throwable -> L56
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f73367n0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L2d
            r0 = 2
            if (r3 == r0) goto L21
            r0 = 3
            if (r3 == r0) goto L17
            r0 = 4
            if (r3 == r0) goto Ld
            goto L36
        Ld:
            com.apple.android.music.common.R0 r3 = r1.f73268d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73269e0
            if (r3 == 0) goto L36
            r3.f(r2, r1)
            return
        L17:
            com.apple.android.music.common.R0 r3 = r1.f73268d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73269e0
            if (r3 == 0) goto L36
            r3.t(r2, r1)
            return
        L21:
            com.apple.android.music.common.R0 r3 = r1.f73268d0
            int r0 = r1.f73271g0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73269e0
            if (r3 == 0) goto L36
            r3.z(r0, r2, r1)
            return
        L2d:
            com.apple.android.music.common.R0 r3 = r1.f73268d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73269e0
            if (r3 == 0) goto L36
            r3.b(r2, r1)
        L36:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73270f0 = r6
            monitor-enter(r5)
            long r6 = r5.f73367n0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73367n0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L3f
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f73271g0 = r6
            monitor-enter(r5)
            long r6 = r5.f73367n0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f73367n0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L5e
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73269e0 = r7
            monitor-enter(r5)
            long r6 = r5.f73367n0     // Catch: java.lang.Throwable -> L5b
            r3 = 1
            long r6 = r6 | r3
            r5.f73367n0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r2 = 95
            if (r2 != r6) goto L79
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73268d0 = r7
            monitor-enter(r5)
            long r6 = r5.f73367n0     // Catch: java.lang.Throwable -> L76
            r3 = 8
            long r6 = r6 | r3
            r5.f73367n0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r33 = this;
            r1 = r33
            monitor-enter(r33)
            long r2 = r1.f73367n0     // Catch: java.lang.Throwable -> L152
            r4 = 0
            r1.f73367n0 = r4     // Catch: java.lang.Throwable -> L152
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L152
            boolean r0 = r1.f73270f0
            com.apple.android.music.model.CollectionItemView r7 = r1.f73269e0
            r8 = 258(0x102, double:1.275E-321)
            long r10 = r2 & r8
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r10 = 0
            if (r6 == 0) goto L27
            if (r6 == 0) goto L22
            if (r0 == 0) goto L1f
            r11 = 16384(0x4000, double:8.095E-320)
        L1d:
            long r2 = r2 | r11
            goto L22
        L1f:
            r11 = 8192(0x2000, double:4.0474E-320)
            goto L1d
        L22:
            if (r0 == 0) goto L27
            r0 = 8
            goto L28
        L27:
            r0 = r10
        L28:
            r11 = 497(0x1f1, double:2.456E-321)
            long r11 = r11 & r2
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r11 = 385(0x181, double:1.9E-321)
            r13 = 273(0x111, double:1.35E-321)
            r15 = 289(0x121, double:1.43E-321)
            r17 = 321(0x141, double:1.586E-321)
            r19 = 0
            if (r6 == 0) goto La9
            long r20 = r2 & r17
            int r6 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r20 = 1
            if (r6 == 0) goto L5d
            if (r7 == 0) goto L48
            java.lang.String r21 = r7.getSubTitle()
            goto L4a
        L48:
            r21 = r19
        L4a:
            if (r21 != 0) goto L4f
            r22 = r20
            goto L51
        L4f:
            r22 = r10
        L51:
            if (r6 == 0) goto L61
            if (r22 == 0) goto L5a
            r23 = 1024(0x400, double:5.06E-321)
        L57:
            long r2 = r2 | r23
            goto L61
        L5a:
            r23 = 512(0x200, double:2.53E-321)
            goto L57
        L5d:
            r22 = r10
            r21 = r19
        L61:
            long r23 = r2 & r15
            int r6 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r6 == 0) goto L6e
            if (r7 == 0) goto L6e
            java.lang.String r6 = r7.getTitle()
            goto L70
        L6e:
            r6 = r19
        L70:
            long r23 = r2 & r13
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r23 == 0) goto L7d
            if (r7 == 0) goto L7d
            java.lang.String r23 = r7.getImageUrl()
            goto L7f
        L7d:
            r23 = r19
        L7f:
            long r24 = r2 & r11
            int r24 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            if (r24 == 0) goto La4
            if (r7 == 0) goto L8c
            java.lang.String r25 = r7.getSecondarySubTitle()
            goto L8e
        L8c:
            r25 = r19
        L8e:
            if (r25 != 0) goto L92
            r10 = r20
        L92:
            if (r24 == 0) goto L9a
            if (r10 == 0) goto La1
            r26 = 4096(0x1000, double:2.0237E-320)
        L98:
            long r2 = r2 | r26
        L9a:
            r20 = r10
        L9c:
            r10 = r22
            r24 = r23
            goto Lb3
        La1:
            r26 = 2048(0x800, double:1.012E-320)
            goto L98
        La4:
            r20 = r10
            r25 = r19
            goto L9c
        La9:
            r20 = r10
            r6 = r19
            r21 = r6
            r24 = r21
            r25 = r24
        Lb3:
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto Lc2
            if (r10 == 0) goto Lbd
            java.lang.String r21 = ""
        Lbd:
            android.text.Spanned r10 = android.text.Html.fromHtml(r21)
            goto Lc4
        Lc2:
            r10 = r19
        Lc4:
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto Ld1
            if (r20 == 0) goto Lcd
            java.lang.String r25 = ""
        Lcd:
            android.text.Spanned r19 = android.text.Html.fromHtml(r25)
        Ld1:
            r12 = r19
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto Ldd
            com.apple.android.music.common.views.CustomTextView r15 = r1.f73263Y
            I2.e.a(r15, r6)
        Ldd:
            r15 = 256(0x100, double:1.265E-321)
            long r15 = r15 & r2
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r6 == 0) goto L100
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73264Z
            U8.b r15 = r1.f73366m0
            r6.setOnClickListener(r15)
            android.widget.ImageView r6 = r1.f73266b0
            U8.b r15 = r1.f73364k0
            r6.setOnClickListener(r15)
            com.apple.android.music.common.PageHeaderActionButton r6 = r1.f73361h0
            U8.b r15 = r1.f73363j0
            r6.setOnClickListener(r15)
            com.apple.android.music.common.views.TintableImageView r6 = r1.f73362i0
            U8.b r15 = r1.f73365l0
            r6.setOnClickListener(r15)
        L100:
            if (r17 == 0) goto L107
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73264Z
            I2.e.a(r6, r10)
        L107:
            if (r11 == 0) goto L10e
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73265a0
            I2.e.a(r6, r12)
        L10e:
            long r10 = r2 & r13
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 == 0) goto L131
            androidx.databinding.f r6 = r1.f30570k
            r22 = r6
            q8.w0 r22 = (p338q8.InterfaceC6171w0) r22
            com.apple.android.music.common.CustomImageView r6 = r1.f73267c0
            j7.a r26 = p199j7.a.SPECIFIC_RECTANGLE
            r29 = 0
            r30 = 0
            r25 = 0
            r27 = 0
            r28 = 0
            r31 = 0
            r32 = 0
            r23 = r6
            p338q8.G0.m(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
        L131:
            long r8 = r8 & r2
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 == 0) goto L13b
            com.apple.android.music.common.PageHeaderActionButton r6 = r1.f73361h0
            r6.setVisibility(r0)
        L13b:
            r8 = 257(0x101, double:1.27E-321)
            long r2 = r2 & r8
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L151
            com.apple.android.music.common.PageHeaderActionButton r6 = r1.f73361h0
            r13 = 0
            r14 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            com.apple.android.music.common.AbstractC3407a.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L151:
            return
        L152:
            r0 = move-exception
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L152
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73367n0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 256(0x100, double:1.265E-321)
            r2.f73367n0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
