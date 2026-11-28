package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Vd extends p338q8.M7 implements U8.b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextToggleButton f71386g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f71387h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.views.Monogram f71388i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final android.widget.ImageView f71389j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71390k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f71391l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.b f71392m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final U8.b f71393n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f71394o0;

    public Vd(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            r0 = 11
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r3 = 2
            r4 = r0[r3]
            r8 = r4
            android.widget.FrameLayout r8 = (android.widget.FrameLayout) r8
            r4 = 6
            r4 = r0[r4]
            r9 = r4
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r4 = 0
            r4 = r0[r4]
            r10 = r4
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r4 = 5
            r4 = r0[r4]
            r11 = r4
            com.apple.android.music.common.CustomImageView r11 = (com.apple.android.music.common.CustomImageView) r11
            r4 = 8
            r4 = r0[r4]
            r12 = r4
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r4 = r13
            r5 = r14
            r6 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r13 = -1
            r4.f71394o0 = r13
            android.view.View r13 = r4.f70531c0
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            r13.setTag(r1)
            android.view.View r13 = r4.f70532d0
            android.widget.FrameLayout r13 = (android.widget.FrameLayout) r13
            r13.setTag(r1)
            r13 = 10
            r13 = r0[r13]
            com.apple.android.music.common.views.CustomTextToggleButton r13 = (com.apple.android.music.common.views.CustomTextToggleButton) r13
            r4.f71386g0 = r13
            r13.setTag(r1)
            r13 = 3
            r14 = r0[r13]
            com.apple.android.music.common.CustomImageView r14 = (com.apple.android.music.common.CustomImageView) r14
            r4.f71387h0 = r14
            r14.setTag(r1)
            r14 = 4
            r14 = r0[r14]
            com.apple.android.music.common.views.Monogram r14 = (com.apple.android.music.common.views.Monogram) r14
            r4.f71388i0 = r14
            r14.setTag(r1)
            r14 = 7
            r14 = r0[r14]
            android.widget.ImageView r14 = (android.widget.ImageView) r14
            r4.f71389j0 = r14
            r14.setTag(r1)
            r14 = 9
            r14 = r0[r14]
            com.apple.android.music.common.views.CustomTextView r14 = (com.apple.android.music.common.views.CustomTextView) r14
            r4.f71390k0 = r14
            r14.setTag(r1)
            com.apple.android.music.common.CustomImageView r14 = r4.f70526X
            r14.setTag(r1)
            android.view.View r14 = r4.f70533e0
            android.widget.FrameLayout r14 = (android.widget.FrameLayout) r14
            r14.setTag(r1)
            android.view.View r14 = r4.f70534f0
            com.apple.android.music.common.CustomImageView r14 = (com.apple.android.music.common.CustomImageView) r14
            r14.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r14 = r4.f70527Y
            r14.setTag(r1)
            r14 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r14, r4)
            U8.b r14 = new U8.b
            r14.<init>(r4, r2)
            r4.f71391l0 = r14
            U8.b r14 = new U8.b
            r14.<init>(r4, r3)
            r4.f71392m0 = r14
            U8.b r14 = new U8.b
            r14.<init>(r4, r13)
            r4.f71393n0 = r14
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L37
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71394o0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71394o0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71394o0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f71394o0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f71394o0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f71394o0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L22
            r0 = 2
            if (r3 == r0) goto L16
            r0 = 3
            if (r3 == r0) goto La
            goto L2d
        La:
            com.apple.android.music.common.R0 r3 = r1.f70529a0
            int r0 = r1.f70530b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70528Z
            if (r3 == 0) goto L2d
            r3.y(r0, r2, r1)
            return
        L16:
            com.apple.android.music.common.R0 r3 = r1.f70529a0
            int r0 = r1.f70530b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70528Z
            if (r3 == 0) goto L2d
            r3.z(r0, r2, r1)
            return
        L22:
            com.apple.android.music.common.R0 r3 = r1.f70529a0
            int r0 = r1.f70530b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70528Z
            if (r3 == 0) goto L2d
            r3.n(r0, r2, r1)
        L2d:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 0
            r1 = 1
            r2 = 92
            if (r2 != r6) goto L20
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f70528Z = r7
            monitor-enter(r5)
            long r6 = r5.f71394o0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f71394o0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 336(0x150, float:4.71E-43)
            if (r2 != r6) goto L3f
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f70530b0 = r6
            monitor-enter(r5)
            long r6 = r5.f71394o0     // Catch: java.lang.Throwable -> L3c
            r3 = 2
            long r6 = r6 | r3
            r5.f71394o0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f70529a0 = r7
            monitor-enter(r5)
            long r6 = r5.f71394o0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f71394o0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r47 = this;
            r1 = r47
            monitor-enter(r47)
            long r2 = r1.f71394o0     // Catch: java.lang.Throwable -> L335
            r4 = 0
            r1.f71394o0 = r4     // Catch: java.lang.Throwable -> L335
            monitor-exit(r47)     // Catch: java.lang.Throwable -> L335
            com.apple.android.music.model.CollectionItemView r9 = r1.f70528Z
            r6 = 57
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r6 = 0
            r7 = 1
            r17 = 49
            r12 = 33
            if (r0 == 0) goto L1d9
            long r15 = r2 & r12
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r15 = 13
            if (r0 == 0) goto L115
            boolean r16 = p338q8.G0.G(r9)
            r19 = r4
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            int r5 = r9.getContentType()
            com.apple.android.music.model.SocialProfileStatus r8 = r9.getSocialProfileFollowStatus()
            r22 = 41
            java.lang.String r10 = r9.getCaption()
            java.lang.String r4 = p338q8.G0.f(r4, r5, r8, r6, r10)
            int r5 = r9.getContentType()
            r8 = 37
            if (r5 != r8) goto L4c
            java.lang.String r5 = r9.getTitle()
            goto L58
        L4c:
            int r5 = r9.getContentType()
            if (r5 != r15) goto L57
            java.lang.String r5 = r9.getReason()
            goto L58
        L57:
            r5 = 0
        L58:
            int r8 = r9.getContentType()
            com.apple.android.music.model.SocialProfileStatus r10 = r9.getSocialProfileFollowStatus()
            if (r8 == r15) goto L6c
            com.apple.android.music.model.SocialProfileStatus r8 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING
            if (r10 == r8) goto L6a
            com.apple.android.music.model.SocialProfileStatus r8 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            if (r10 != r8) goto L6c
        L6a:
            r8 = r7
            goto L6d
        L6c:
            r8 = r6
        L6d:
            android.view.View r10 = r1.f30564d
            android.content.Context r10 = r10.getContext()
            int r11 = r9.getContentType()
            com.apple.android.music.model.SocialProfileStatus r6 = r9.getSocialProfileFollowStatus()
            r25 = r12
            java.lang.String r12 = r9.getCaption()
            r13 = -1
            java.lang.String r6 = p338q8.G0.f(r10, r11, r6, r13, r12)
            android.view.View r10 = r1.f30564d
            android.content.Context r10 = r10.getContext()
            int r11 = r9.getContentType()
            com.apple.android.music.model.SocialProfileStatus r12 = r9.getSocialProfileFollowStatus()
            java.lang.String r13 = r9.getCaption()
            java.lang.String r10 = p338q8.G0.f(r10, r11, r12, r7, r13)
            android.view.View r11 = r1.f30564d
            android.content.Context r11 = r11.getContext()
            java.lang.String r11 = p338q8.G0.g(r11, r9)
            int r12 = p338q8.G0.e(r9)
            if (r0 == 0) goto Lb8
            if (r16 == 0) goto Lb4
            r27 = 524288(0x80000, double:2.590327E-318)
        Lb1:
            long r2 = r2 | r27
            goto Lb8
        Lb4:
            r27 = 262144(0x40000, double:1.295163E-318)
            goto Lb1
        Lb8:
            java.lang.String r0 = r9.getSecondaryImageUrl()
            com.apple.android.music.model.SocialProfileStatus r13 = r9.getSocialProfileFollowStatus()
            if (r16 == 0) goto Lc5
            r16 = 0
            goto Lc7
        Lc5:
            r16 = 8
        Lc7:
            if (r0 == 0) goto Lcc
            r27 = r7
            goto Lce
        Lcc:
            r27 = 0
        Lce:
            com.apple.android.music.model.SocialProfileStatus r7 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING
            if (r13 != r7) goto Ld8
            r29 = 2131231898(0x7f08049a, float:1.807989E38)
            r14 = r29
            goto Le3
        Ld8:
            com.apple.android.music.model.SocialProfileStatus r14 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            if (r13 != r14) goto Le0
            r14 = 2131231899(0x7f08049b, float:1.8079892E38)
            goto Le3
        Le0:
            r14 = 2131231897(0x7f080499, float:1.8079888E38)
        Le3:
            android.view.View r15 = r1.f30564d
            android.content.Context r15 = r15.getContext()
            if (r13 != r7) goto Lef
            r7 = 2131100722(0x7f060432, float:1.7813833E38)
            goto Lfa
        Lef:
            com.apple.android.music.model.SocialProfileStatus r7 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            if (r13 != r7) goto Lf7
            r7 = 2131100658(0x7f0603f2, float:1.7813704E38)
            goto Lfa
        Lf7:
            r7 = 2131100754(0x7f060452, float:1.7813898E38)
        Lfa:
            int r7 = r15.getColor(r7)
            long r31 = r2 & r25
            int r13 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r13 == 0) goto L10e
            if (r27 == 0) goto L10b
            r31 = 8192(0x2000, double:4.0474E-320)
        L108:
            long r2 = r2 | r31
            goto L10e
        L10b:
            r31 = 4096(0x1000, double:2.0237E-320)
            goto L108
        L10e:
            if (r27 == 0) goto L112
            r13 = 0
            goto L128
        L112:
            r13 = 8
            goto L128
        L115:
            r19 = r4
            r25 = r12
            r22 = 41
            r0 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
        L128:
            long r31 = r2 & r17
            int r15 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r15 == 0) goto L135
            if (r9 == 0) goto L135
            java.lang.String r15 = r9.getTitle()
            goto L136
        L135:
            r15 = 0
        L136:
            long r31 = r2 & r22
            int r27 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r27 == 0) goto L1c3
            if (r9 == 0) goto L151
            java.lang.String r29 = r9.getImageUrl()
            int r31 = r9.getContentType()
            r32 = r31
            r31 = r0
            r0 = r32
        L14c:
            r32 = r2
            r2 = 13
            goto L157
        L151:
            r31 = r0
            r0 = 0
            r29 = 0
            goto L14c
        L157:
            if (r0 == r2) goto L15b
            r2 = 1
            goto L15c
        L15b:
            r2 = 0
        L15c:
            if (r27 == 0) goto L16a
            if (r2 == 0) goto L166
            r34 = 131584(0x20200, double:6.5011E-319)
        L163:
            long r32 = r32 | r34
            goto L16a
        L166:
            r34 = 65792(0x10100, double:3.25056E-319)
            goto L163
        L16a:
            long r34 = r32 & r25
            int r3 = (r34 > r19 ? 1 : (r34 == r19 ? 0 : -1))
            if (r3 == 0) goto L17b
            if (r2 == 0) goto L178
            r34 = 32768(0x8000, double:1.61895E-319)
        L175:
            long r32 = r32 | r34
            goto L17b
        L178:
            r34 = 16384(0x4000, double:8.095E-320)
            goto L175
        L17b:
            long r34 = r32 & r25
            int r3 = (r34 > r19 ? 1 : (r34 == r19 ? 0 : -1))
            if (r3 == 0) goto L187
            if (r2 == 0) goto L184
            goto L187
        L184:
            r27 = 4
            goto L189
        L187:
            r27 = 0
        L189:
            r34 = r2
            if (r3 == 0) goto L1ba
            r2 = 13
            if (r0 != r2) goto L193
            r0 = 1
            goto L194
        L193:
            r0 = 0
        L194:
            if (r3 == 0) goto L1a2
            if (r0 == 0) goto L19e
            r2 = 2097152(0x200000, double:1.036131E-317)
        L19b:
            long r2 = r32 | r2
            goto L1a4
        L19e:
            r2 = 1048576(0x100000, double:5.180654E-318)
            goto L19b
        L1a2:
            r2 = r32
        L1a4:
            if (r0 == 0) goto L1a8
            r0 = 0
            goto L1aa
        L1a8:
            r0 = 8
        L1aa:
            r37 = r29
            r29 = r2
            r2 = r14
            r3 = r16
        L1b1:
            r14 = r4
            r16 = r9
            r4 = r15
            r9 = r27
            r15 = r31
            goto L1f6
        L1ba:
            r2 = r14
            r3 = r16
            r37 = r29
            r29 = r32
            r0 = 0
            goto L1b1
        L1c3:
            r31 = r0
            r32 = r2
            r2 = r14
            r3 = r16
            r29 = r32
            r0 = 0
            r34 = 0
            r37 = 0
            r14 = r4
            r16 = r9
            r4 = r15
            r15 = r31
            r9 = 0
            goto L1f6
        L1d9:
            r19 = r4
            r25 = r12
            r22 = 41
            r29 = r2
            r16 = r9
            r0 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r34 = 0
            r37 = 0
        L1f6:
            r31 = 131072(0x20000, double:6.4758E-319)
            long r31 = r29 & r31
            int r27 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r27 == 0) goto L204
            if (r37 != 0) goto L204
            r27 = 1
            goto L206
        L204:
            r27 = 0
        L206:
            r31 = 512(0x200, double:2.53E-321)
            long r31 = r29 & r31
            int r31 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r31 == 0) goto L213
            if (r37 == 0) goto L213
            r28 = 1
            goto L215
        L213:
            r28 = 0
        L215:
            long r31 = r29 & r22
            int r31 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r31 == 0) goto L256
            if (r34 == 0) goto L21e
            goto L220
        L21e:
            r28 = 0
        L220:
            if (r34 == 0) goto L223
            goto L225
        L223:
            r27 = 0
        L225:
            if (r31 == 0) goto L231
            if (r28 == 0) goto L22e
            r31 = 128(0x80, double:6.3E-322)
        L22b:
            long r29 = r29 | r31
            goto L231
        L22e:
            r31 = 64
            goto L22b
        L231:
            long r31 = r29 & r22
            int r31 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r31 == 0) goto L241
            if (r27 == 0) goto L23e
            r31 = 2048(0x800, double:1.012E-320)
        L23b:
            long r29 = r29 | r31
            goto L241
        L23e:
            r31 = 1024(0x400, double:5.06E-321)
            goto L23b
        L241:
            if (r28 == 0) goto L246
            r28 = 0
            goto L248
        L246:
            r28 = 8
        L248:
            if (r27 == 0) goto L24d
            r21 = 0
            goto L24f
        L24d:
            r21 = 8
        L24f:
            r46 = r21
            r21 = r4
            r4 = r28
            goto L25b
        L256:
            r21 = r4
            r4 = 0
            r46 = 0
        L25b:
            r27 = 32
            long r27 = r29 & r27
            int r24 = (r27 > r19 ? 1 : (r27 == r19 ? 0 : -1))
            if (r24 == 0) goto L281
            r24 = r4
            android.view.View r4 = r1.f70531c0
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r27 = r5
            U8.b r5 = r1.f71391l0
            r4.setOnClickListener(r5)
            android.view.View r4 = r1.f70532d0
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            U8.b r5 = r1.f71392m0
            r4.setOnClickListener(r5)
            com.apple.android.music.common.views.CustomTextToggleButton r4 = r1.f71386g0
            U8.b r5 = r1.f71393n0
            r4.setOnClickListener(r5)
            goto L285
        L281:
            r24 = r4
            r27 = r5
        L285:
            long r4 = r29 & r25
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 == 0) goto L2de
            android.view.View r4 = r1.f70531c0
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r4.setVisibility(r9)
            com.apple.android.music.common.views.CustomTextToggleButton r4 = r1.f71386g0
            android.graphics.drawable.ColorDrawable r5 = new android.graphics.drawable.ColorDrawable
            r5.<init>(r2)
            r4.setBackground(r5)
            com.apple.android.music.common.views.CustomTextToggleButton r2 = r1.f71386g0
            r2.setTextColor(r7)
            com.apple.android.music.common.views.CustomTextToggleButton r2 = r1.f71386g0
            I2.a.a(r2, r8)
            com.apple.android.music.common.views.CustomTextToggleButton r2 = r1.f71386g0
            I2.e.a(r2, r14)
            com.apple.android.music.common.views.CustomTextToggleButton r2 = r1.f71386g0
            r2.setTextOff(r6)
            com.apple.android.music.common.views.CustomTextToggleButton r2 = r1.f71386g0
            r2.setTextOn(r10)
            android.widget.ImageView r2 = r1.f71389j0
            java.text.DateFormat r4 = p338q8.G0.f69971a
            r2.setImageResource(r12)
            android.widget.ImageView r2 = r1.f71389j0
            r2.setVisibility(r3)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71390k0
            I2.e.a(r2, r11)
            com.apple.android.music.common.CustomImageView r2 = r1.f70526X
            r2.setVisibility(r13)
            com.apple.android.music.common.CustomImageView r2 = r1.f70526X
            p338q8.G0.o(r2, r15)
            android.view.View r2 = r1.f70534f0
            com.apple.android.music.common.CustomImageView r2 = (com.apple.android.music.common.CustomImageView) r2
            r2.setVisibility(r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70527Y
            r5 = r27
            I2.e.a(r0, r5)
        L2de:
            long r2 = r29 & r22
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L327
            com.apple.android.music.common.CustomImageView r0 = r1.f71387h0
            r2 = r24
            r0.setVisibility(r2)
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f71387h0
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r9 = r16
            r16 = 0
            r8 = r37
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.android.music.common.views.Monogram r0 = r1.f71388i0
            r2 = r46
            r0.setVisibility(r2)
            androidx.databinding.f r0 = r1.f30570k
            r35 = r0
            q8.w0 r35 = (p338q8.InterfaceC6171w0) r35
            android.view.View r0 = r1.f70534f0
            r36 = r0
            com.apple.android.music.common.CustomImageView r36 = (com.apple.android.music.common.CustomImageView) r36
            r42 = 0
            r43 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r44 = 0
            r45 = 0
            p338q8.G0.m(r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45)
        L327:
            long r2 = r29 & r17
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L334
            com.apple.android.music.common.views.Monogram r0 = r1.f71388i0
            r15 = r21
            r0.setUserName(r15)
        L334:
            return
        L335:
            r0 = move-exception
            monitor-exit(r47)     // Catch: java.lang.Throwable -> L335
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71394o0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f71394o0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
