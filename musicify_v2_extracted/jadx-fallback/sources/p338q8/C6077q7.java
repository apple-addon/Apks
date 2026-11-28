package p338q8;

/* JADX INFO: renamed from: q8.q7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6077q7 extends p338q8.AbstractC5817b1 implements U8.b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.LinearLayout f73272a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f73273b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.Monogram f73274c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73275d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73276e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f73277f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f73278g0;

    public C6077q7(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 5
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f73278g0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f73272a0 = r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r5.f73273b0 = r6
            r6.setTag(r1)
            r6 = 2
            r6 = r0[r6]
            com.apple.android.music.common.views.Monogram r6 = (com.apple.android.music.common.views.Monogram) r6
            r5.f73274c0 = r6
            r6.setTag(r1)
            r6 = 3
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f73275d0 = r6
            r6.setTag(r1)
            r6 = 4
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f73276e0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f73277f0 = r6
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L48
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f73278g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73278g0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f73278g0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f73278g0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f73278g0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f73278g0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 191(0xbf, float:2.68E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f73278g0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f73278g0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f71885Y
            int r0 = r1.f71886Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f71884X
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71886Z = r6
            monitor-enter(r5)
            long r6 = r5.f73278g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73278g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3f
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f71884X = r7
            monitor-enter(r5)
            long r6 = r5.f73278g0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f73278g0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71885Y = r7
            monitor-enter(r5)
            long r6 = r5.f73278g0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f73278g0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r32 = this;
            r1 = r32
            monitor-enter(r32)
            long r2 = r1.f73278g0     // Catch: java.lang.Throwable -> L1a4
            r4 = 0
            r1.f73278g0 = r4     // Catch: java.lang.Throwable -> L1a4
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L1a4
            com.apple.android.music.model.CollectionItemView r9 = r1.f71884X
            r6 = 121(0x79, double:6.0E-322)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r6 = 4
            r7 = 65
            r10 = 256(0x100, double:1.265E-321)
            r12 = 113(0x71, double:5.6E-322)
            r17 = 81
            r14 = 1
            r15 = 73
            r19 = 0
            r20 = 0
            r21 = 0
            if (r0 == 0) goto Le2
            long r22 = r2 & r15
            int r0 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r0 == 0) goto L5f
            if (r9 == 0) goto L32
            java.lang.String r22 = r9.getTitle()
            goto L34
        L32:
            r22 = r19
        L34:
            if (r22 != 0) goto L3b
            r23 = r14
        L38:
            r24 = r4
            goto L3e
        L3b:
            r23 = r20
            goto L38
        L3e:
            android.widget.LinearLayout r4 = r1.f73272a0
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132019670(0x7f1409d6, float:1.9677681E38)
            java.lang.String r4 = r4.getString(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r22}
            java.lang.String r4 = java.lang.String.format(r4, r5)
            if (r0 == 0) goto L67
            if (r23 == 0) goto L5c
            r26 = 1024(0x400, double:5.06E-321)
        L59:
            long r2 = r2 | r26
            goto L67
        L5c:
            r26 = 512(0x200, double:2.53E-321)
            goto L59
        L5f:
            r24 = r4
            r4 = r19
            r22 = r4
            r23 = r20
        L67:
            long r26 = r2 & r12
            int r0 = (r26 > r24 ? 1 : (r26 == r24 ? 0 : -1))
            if (r0 == 0) goto L96
            if (r9 == 0) goto L78
            java.lang.String r0 = r9.getImageUrl()
            java.lang.String[] r5 = r9.getImageUrls()
            goto L7b
        L78:
            r0 = r19
            r5 = r0
        L7b:
            long r26 = r2 & r17
            int r26 = (r26 > r24 ? 1 : (r26 == r24 ? 0 : -1))
            if (r26 == 0) goto L93
            if (r0 != 0) goto L86
            r27 = r14
            goto L88
        L86:
            r27 = r20
        L88:
            if (r26 == 0) goto L9a
            if (r27 == 0) goto L8e
            long r2 = r2 | r10
            goto L9a
        L8e:
            r28 = 128(0x80, double:6.3E-322)
            long r2 = r2 | r28
            goto L9a
        L93:
            r27 = r20
            goto L9a
        L96:
            r0 = r19
            r5 = r0
            goto L93
        L9a:
            long r28 = r2 & r7
            int r26 = (r28 > r24 ? 1 : (r28 == r24 ? 0 : -1))
            r28 = r7
            if (r26 == 0) goto Ldc
            android.view.View r7 = r1.f30564d
            android.content.Context r7 = r7.getContext()
            java.text.DateFormat r8 = p338q8.G0.f69971a
            int r8 = r9.getContentType()
            r30 = r10
            r10 = 3
            if (r8 == r10) goto Lcb
            if (r8 == r6) goto Lc3
            r10 = 6
            if (r8 == r10) goto Lbb
            java.lang.String r7 = ""
            goto Ld2
        Lbb:
            r8 = 2132019174(0x7f1407e6, float:1.9676675E38)
            java.lang.String r7 = r7.getString(r8)
            goto Ld2
        Lc3:
            r8 = 2132019175(0x7f1407e7, float:1.9676677E38)
            java.lang.String r7 = r7.getString(r8)
            goto Ld2
        Lcb:
            r8 = 2132019173(0x7f1407e5, float:1.9676673E38)
            java.lang.String r7 = r7.getString(r8)
        Ld2:
            float r21 = r9.getImageAspectRatio()
            r8 = r0
        Ld7:
            r0 = r21
            r10 = r22
            goto Lf4
        Ldc:
            r30 = r10
            r8 = r0
            r7 = r19
            goto Ld7
        Le2:
            r24 = r4
            r28 = r7
            r30 = r10
            r4 = r19
            r5 = r4
            r7 = r5
            r8 = r7
            r10 = r8
            r23 = r20
            r27 = r23
            r0 = r21
        Lf4:
            long r21 = r2 & r15
            int r11 = (r21 > r24 ? 1 : (r21 == r24 ? 0 : -1))
            if (r11 == 0) goto L104
            if (r23 == 0) goto Lff
            java.lang.String r11 = ""
            goto L100
        Lff:
            r11 = r10
        L100:
            android.text.Spanned r19 = android.text.Html.fromHtml(r11)
        L104:
            r11 = r19
            long r21 = r2 & r30
            int r19 = (r21 > r24 ? 1 : (r21 == r24 ? 0 : -1))
            if (r19 == 0) goto L120
            if (r9 == 0) goto L117
            int r19 = r9.getContentType()
            r21 = r12
            r12 = r19
            goto L11b
        L117:
            r21 = r12
            r12 = r20
        L11b:
            r13 = 37
            if (r12 != r13) goto L122
            goto L124
        L120:
            r21 = r12
        L122:
            r14 = r20
        L124:
            long r12 = r2 & r17
            int r12 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r12 == 0) goto L13f
            if (r27 == 0) goto L12d
            goto L12f
        L12d:
            r14 = r20
        L12f:
            if (r12 == 0) goto L13a
            if (r14 == 0) goto L137
            r12 = 4096(0x1000, double:2.0237E-320)
        L135:
            long r2 = r2 | r12
            goto L13a
        L137:
            r12 = 2048(0x800, double:1.012E-320)
            goto L135
        L13a:
            if (r14 == 0) goto L13d
            goto L13f
        L13d:
            r20 = 8
        L13f:
            long r12 = r2 & r15
            int r12 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r12 == 0) goto L158
            int r12 = androidx.databinding.ViewDataBinding.f30553L
            if (r12 < r6) goto L14e
            android.widget.LinearLayout r6 = r1.f73272a0
            r6.setContentDescription(r4)
        L14e:
            com.apple.android.music.common.views.Monogram r4 = r1.f73274c0
            r4.setUserName(r10)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73276e0
            I2.e.a(r4, r11)
        L158:
            r10 = 64
            long r10 = r10 & r2
            int r4 = (r10 > r24 ? 1 : (r10 == r24 ? 0 : -1))
            if (r4 == 0) goto L166
            android.widget.LinearLayout r4 = r1.f73272a0
            U8.b r6 = r1.f73277f0
            r4.setOnClickListener(r6)
        L166:
            long r10 = r2 & r28
            int r4 = (r10 > r24 ? 1 : (r10 == r24 ? 0 : -1))
            if (r4 == 0) goto L17b
            com.apple.android.music.common.CustomImageView r4 = r1.f73273b0
            r4.setAspectRatio(r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73275d0
            I2.e.a(r0, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73276e0
            p338q8.G0.t(r0, r9)
        L17b:
            long r6 = r2 & r21
            int r0 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r0 == 0) goto L196
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f73273b0
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r15 = 0
            r16 = 0
            r12 = r5
            r0 = r20
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L198
        L196:
            r0 = r20
        L198:
            long r2 = r2 & r17
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 == 0) goto L1a3
            com.apple.android.music.common.views.Monogram r1 = r1.f73274c0
            r1.setVisibility(r0)
        L1a3:
            return
        L1a4:
            r0 = move-exception
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L1a4
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73278g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73278g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
