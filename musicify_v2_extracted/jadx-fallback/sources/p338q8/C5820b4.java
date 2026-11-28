package p338q8;

/* JADX INFO: renamed from: q8.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5820b4 extends p338q8.AbstractC5817b1 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.LinearLayout f71894a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f71895b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71896c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71897d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71898e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.c f71899f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f71900g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71901h0;

    public C5820b4(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 5
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f71901h0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f71894a0 = r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r5.f71895b0 = r6
            r6.setTag(r1)
            r6 = 2
            r3 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f71896c0 = r3
            r3.setTag(r1)
            r3 = 3
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f71897d0 = r3
            r3.setTag(r1)
            r3 = 4
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f71898e0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.c r7 = new U8.c
            r7.<init>(r5, r6)
            r5.f71899f0 = r7
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f71900g0 = r6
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
            long r4 = r2.f71901h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71901h0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71901h0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f71901h0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f71901h0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f71901h0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f71901h0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f71901h0 = r4     // Catch: java.lang.Throwable -> L45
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

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f71885Y
            int r1 = r2.f71886Z
            com.apple.android.music.model.CollectionItemView r2 = r2.f71884X
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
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
            long r6 = r5.f71901h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71901h0 = r6     // Catch: java.lang.Throwable -> L1d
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
            long r6 = r5.f71901h0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f71901h0 = r6     // Catch: java.lang.Throwable -> L3c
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
            long r6 = r5.f71901h0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f71901h0 = r6     // Catch: java.lang.Throwable -> L57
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
            r33 = this;
            r1 = r33
            monitor-enter(r33)
            long r2 = r1.f71901h0     // Catch: java.lang.Throwable -> L196
            r4 = 0
            r1.f71901h0 = r4     // Catch: java.lang.Throwable -> L196
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L196
            com.apple.android.music.model.CollectionItemView r9 = r1.f71884X
            r6 = 121(0x79, double:6.0E-322)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r10 = 16384(0x4000, double:8.095E-320)
            r12 = 73
            r17 = 81
            r14 = 97
            r8 = 1
            r19 = 65
            r16 = 0
            r21 = 0
            r22 = 0
            if (r0 == 0) goto Ld2
            long r23 = r2 & r17
            int r0 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r0 == 0) goto L31
            if (r9 == 0) goto L31
            java.lang.String r0 = r9.getTitle()
            goto L33
        L31:
            r0 = r16
        L33:
            long r23 = r2 & r12
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r23 == 0) goto L40
            if (r9 == 0) goto L40
            java.lang.String r24 = r9.getImageUrl()
            goto L42
        L40:
            r24 = r16
        L42:
            r25 = 105(0x69, double:5.2E-322)
            long r25 = r2 & r25
            int r25 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            if (r25 == 0) goto Lba
            if (r9 == 0) goto L57
            int r25 = r9.getContentType()
            r31 = r4
            r4 = r25
            r25 = r31
            goto L5b
        L57:
            r25 = r4
            r4 = r21
        L5b:
            if (r23 == 0) goto L95
            r5 = 6
            if (r4 != r5) goto L62
            r5 = r8
            goto L64
        L62:
            r5 = r21
        L64:
            if (r23 == 0) goto L70
            if (r5 == 0) goto L6d
            r27 = 1024(0x400, double:5.06E-321)
        L6a:
            long r2 = r2 | r27
            goto L70
        L6d:
            r27 = 512(0x200, double:2.53E-321)
            goto L6a
        L70:
            long r27 = r2 & r19
            int r23 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r23 == 0) goto L80
            if (r5 == 0) goto L7d
            r27 = 4096(0x1000, double:2.0237E-320)
        L7a:
            long r2 = r2 | r27
            goto L80
        L7d:
            r27 = 2048(0x800, double:1.012E-320)
            goto L7a
        L80:
            if (r5 == 0) goto L85
            com.apple.android.music.i0 r23 = com.apple.android.music.EnumC3607i0.CIRCLE
            goto L87
        L85:
            com.apple.android.music.i0 r23 = com.apple.android.music.EnumC3607i0.SQUARE
        L87:
            long r27 = r2 & r19
            int r27 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r27 == 0) goto L92
            if (r5 == 0) goto L92
            r5 = 8
            goto L98
        L92:
            r5 = r21
            goto L98
        L95:
            r23 = r16
            goto L92
        L98:
            long r27 = r2 & r14
            int r27 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r27 == 0) goto Lb5
            r27 = 8192(0x2000, double:4.0474E-320)
            r6 = 4
            if (r4 != r6) goto La5
            r4 = r8
            goto La7
        La5:
            r4 = r21
        La7:
            r6 = 225(0xe1, double:1.11E-321)
            long r6 = r6 & r2
            int r6 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r6 == 0) goto Lc3
            if (r4 == 0) goto Lb2
            long r2 = r2 | r10
            goto Lc3
        Lb2:
            long r2 = r2 | r27
            goto Lc3
        Lb5:
            r27 = 8192(0x2000, double:4.0474E-320)
            r4 = r21
            goto Lc3
        Lba:
            r25 = r4
            r27 = 8192(0x2000, double:4.0474E-320)
            r23 = r16
            r4 = r21
            r5 = r4
        Lc3:
            long r6 = r2 & r19
            int r6 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r6 == 0) goto Lcf
            if (r9 == 0) goto Lcf
            float r22 = r9.getImageAspectRatio()
        Lcf:
            r6 = r22
            goto Le0
        Ld2:
            r25 = r4
            r27 = 8192(0x2000, double:4.0474E-320)
            r0 = r16
            r23 = r0
            r24 = r23
            r4 = r21
            r5 = r4
            goto Lcf
        Le0:
            r29 = 24576(0x6000, double:1.2142E-319)
            long r29 = r2 & r29
            int r7 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r7 == 0) goto L106
            long r27 = r2 & r27
            int r7 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r7 == 0) goto Lf5
            if (r9 == 0) goto Lf5
            java.lang.String r7 = r9.getSubTitle()
            goto Lf7
        Lf5:
            r7 = r16
        Lf7:
            long r10 = r10 & r2
            int r10 = (r10 > r25 ? 1 : (r10 == r25 ? 0 : -1))
            if (r10 == 0) goto L103
            if (r9 == 0) goto L103
            java.lang.String r10 = r9.getShortDescription()
            goto L109
        L103:
            r10 = r16
            goto L109
        L106:
            r7 = r16
            r10 = r7
        L109:
            long r27 = r2 & r14
            int r11 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r11 == 0) goto L124
            if (r4 == 0) goto L112
            r7 = r10
        L112:
            if (r7 != 0) goto L115
            goto L117
        L115:
            r8 = r21
        L117:
            if (r11 == 0) goto L11e
            if (r8 == 0) goto L121
            r10 = 256(0x100, double:1.265E-321)
        L11d:
            long r2 = r2 | r10
        L11e:
            r21 = r8
            goto L126
        L121:
            r10 = 128(0x80, double:6.3E-322)
            goto L11d
        L124:
            r7 = r16
        L126:
            long r10 = r2 & r14
            int r4 = (r10 > r25 ? 1 : (r10 == r25 ? 0 : -1))
            if (r4 == 0) goto L134
            if (r21 == 0) goto L130
            java.lang.String r7 = ""
        L130:
            android.text.Spanned r16 = android.text.Html.fromHtml(r7)
        L134:
            r7 = 64
            long r7 = r7 & r2
            int r7 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r7 == 0) goto L149
            android.widget.LinearLayout r7 = r1.f71894a0
            U8.b r8 = r1.f71900g0
            r7.setOnClickListener(r8)
            android.widget.LinearLayout r7 = r1.f71894a0
            U8.c r8 = r1.f71899f0
            r7.setOnLongClickListener(r8)
        L149:
            long r7 = r2 & r19
            int r7 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r7 == 0) goto L163
            com.apple.android.music.common.CustomImageView r7 = r1.f71895b0
            r7.setAspectRatio(r6)
            com.apple.android.music.common.CustomImageView r6 = r1.f71895b0
            r6.setBadgeContentItem(r9)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71897d0
            r6.setVisibility(r5)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71898e0
            p338q8.G0.D(r5, r9)
        L163:
            long r5 = r2 & r12
            int r5 = (r5 > r25 ? 1 : (r5 == r25 ? 0 : -1))
            if (r5 == 0) goto L181
            androidx.databinding.f r5 = r1.f30570k
            r6 = r5
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f71895b0
            r13 = 0
            r14 = 0
            r10 = 0
            r12 = 0
            r15 = 0
            r5 = r16
            r16 = 0
            r11 = r23
            r8 = r24
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L183
        L181:
            r5 = r16
        L183:
            long r2 = r2 & r17
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L18e
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71896c0
            I2.e.a(r2, r0)
        L18e:
            if (r4 == 0) goto L195
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71897d0
            I2.e.a(r0, r5)
        L195:
            return
        L196:
            r0 = move-exception
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L196
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71901h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71901h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
