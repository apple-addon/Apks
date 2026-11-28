package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ff extends p338q8.Ef implements U8.b.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.FrameLayout f69958c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.Monogram f69959d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f69960e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f69961f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f69962g0;

    public Ff(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 3
            r2 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r4.<init>(r5, r6, r2)
            r2 = -1
            r4.f69962g0 = r2
            r5 = 0
            r5 = r0[r5]
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r4.f69958c0 = r5
            r5.setTag(r1)
            r5 = 1
            r2 = r0[r5]
            com.apple.android.music.common.views.Monogram r2 = (com.apple.android.music.common.views.Monogram) r2
            r4.f69959d0 = r2
            r2.setTag(r1)
            r2 = 2
            r0 = r0[r2]
            com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
            r4.f69960e0 = r0
            r0.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r0 = r4.f69888X
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r0, r4)
            U8.b r6 = new U8.b
            r6.<init>(r4, r5)
            r4.f69961f0 = r6
            r4.x()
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
            long r4 = r2.f69962g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f69962g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f69962g0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f69962g0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f69962g0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f69962g0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 68
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f69962g0     // Catch: java.lang.Throwable -> L45
            r0 = 64
            long r4 = r4 | r0
            r2.f69962g0 = r4     // Catch: java.lang.Throwable -> L45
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
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            com.apple.android.music.common.R0 r2 = r0.f69889Y
            com.apple.android.music.model.CollectionItemView r0 = r0.f69890Z
            if (r2 == 0) goto L9
            r2.x(r1, r0)
        L9:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 241(0xf1, float:3.38E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f69891a0 = r5
            monitor-enter(r4)
            long r5 = r4.f69962g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r5 = r5 | r2
            r4.f69962g0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 92
            if (r1 != r5) goto L2a
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.o0(r6)
            return r0
        L2a:
            r1 = 342(0x156, float:4.79E-43)
            if (r1 != r5) goto L31
            java.lang.String r6 = (java.lang.String) r6
            return r0
        L31:
            r1 = 95
            if (r1 != r5) goto L4c
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f69889Y = r6
            monitor-enter(r4)
            long r5 = r4.f69962g0     // Catch: java.lang.Throwable -> L49
            r2 = 8
            long r5 = r5 | r2
            r4.f69962g0 = r5     // Catch: java.lang.Throwable -> L49
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L49
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L49:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L49
            throw r5
        L4c:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r55 = this;
            r1 = r55
            monitor-enter(r55)
            long r2 = r1.f69962g0     // Catch: java.lang.Throwable -> L2d9
            r4 = 0
            r1.f69962g0 = r4     // Catch: java.lang.Throwable -> L2d9
            monitor-exit(r55)     // Catch: java.lang.Throwable -> L2d9
            boolean r0 = r1.f69891a0
            com.apple.android.music.model.CollectionItemView r6 = r1.f69890Z
            r7 = 195(0xc3, double:9.63E-322)
            long r9 = r2 & r7
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 8192(0x2000, double:4.0474E-320)
            r12 = 130(0x82, double:6.4E-322)
            if (r9 == 0) goto Ld2
            long r15 = r2 & r12
            int r9 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r9 == 0) goto L2b
            if (r0 == 0) goto L27
            r15 = 170525184(0xa2a0200, double:8.4250635E-316)
        L25:
            long r2 = r2 | r15
            goto L2b
        L27:
            r15 = 85262592(0x5150100, double:4.21253176E-316)
            goto L25
        L2b:
            long r15 = r2 & r7
            int r9 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r9 == 0) goto L38
            if (r0 == 0) goto L35
            long r2 = r2 | r10
            goto L38
        L35:
            r15 = 4096(0x1000, double:2.0237E-320)
            long r2 = r2 | r15
        L38:
            long r15 = r2 & r12
            int r9 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r9 == 0) goto Ld2
            com.apple.android.music.common.views.CustomTextView r9 = r1.f69888X
            android.content.res.Resources r9 = r9.getResources()
            if (r0 == 0) goto L4e
            r15 = 2131166541(0x7f07054d, float:1.794733E38)
        L49:
            float r9 = r9.getDimension(r15)
            goto L52
        L4e:
            r15 = 2131166542(0x7f07054e, float:1.7947332E38)
            goto L49
        L52:
            r15 = 2131166538(0x7f07054a, float:1.7947324E38)
            r16 = r4
            r4 = 2131166544(0x7f070550, float:1.7947336E38)
            com.apple.android.music.common.CustomImageView r5 = r1.f69960e0
            android.content.res.Resources r5 = r5.getResources()
            if (r0 == 0) goto L67
            float r5 = r5.getDimension(r4)
            goto L6b
        L67:
            float r5 = r5.getDimension(r15)
        L6b:
            if (r0 == 0) goto L7a
            com.apple.android.music.common.views.Monogram r15 = r1.f69959d0
            android.content.res.Resources r15 = r15.getResources()
            float r15 = r15.getDimension(r4)
            r18 = r7
            goto L86
        L7a:
            r18 = r7
            com.apple.android.music.common.views.Monogram r7 = r1.f69959d0
            android.content.res.Resources r7 = r7.getResources()
            float r15 = r7.getDimension(r15)
        L86:
            if (r0 == 0) goto L93
            android.widget.FrameLayout r7 = r1.f69958c0
            android.content.res.Resources r7 = r7.getResources()
            float r4 = r7.getDimension(r4)
            goto La0
        L93:
            android.widget.FrameLayout r4 = r1.f69958c0
            android.content.res.Resources r4 = r4.getResources()
            r7 = 2131166537(0x7f070549, float:1.7947322E38)
            float r4 = r4.getDimension(r7)
        La0:
            com.apple.android.music.common.views.CustomTextView r7 = r1.f69888X
            android.content.res.Resources r7 = r7.getResources()
            if (r0 == 0) goto Lb0
            r8 = 2131166543(0x7f07054f, float:1.7947334E38)
        Lab:
            float r7 = r7.getDimension(r8)
            goto Lb4
        Lb0:
            r8 = 2131166540(0x7f07054c, float:1.7947328E38)
            goto Lab
        Lb4:
            if (r0 == 0) goto Lc6
            com.apple.android.music.common.views.Monogram r8 = r1.f69959d0
            android.content.res.Resources r8 = r8.getResources()
            r20 = r10
            r10 = 2131166545(0x7f070551, float:1.7947338E38)
        Lc1:
            float r8 = r8.getDimension(r10)
            goto Lde
        Lc6:
            r20 = r10
            com.apple.android.music.common.views.Monogram r8 = r1.f69959d0
            android.content.res.Resources r8 = r8.getResources()
            r10 = 2131166539(0x7f07054b, float:1.7947326E38)
            goto Lc1
        Ld2:
            r16 = r4
            r18 = r7
            r20 = r10
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r15 = 0
        Lde:
            r10 = 241(0xf1, double:1.19E-321)
            long r10 = r10 & r2
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            r22 = 129(0x81, double:6.37E-322)
            r24 = 193(0xc1, double:9.54E-322)
            r26 = 145(0x91, double:7.16E-322)
            r28 = 161(0xa1, double:7.95E-322)
            r30 = 0
            if (r10 == 0) goto L1c1
            long r31 = r2 & r26
            int r10 = (r31 > r16 ? 1 : (r31 == r16 ? 0 : -1))
            if (r10 == 0) goto L111
            if (r6 == 0) goto Lfc
            java.lang.String r10 = r6.getTitle()
            goto Lfd
        Lfc:
            r10 = 0
        Lfd:
            android.widget.FrameLayout r11 = r1.f69958c0
            android.content.res.Resources r11 = r11.getResources()
            r32 = r12
            r12 = 2132017760(0x7f140260, float:1.9673808E38)
            java.lang.Object[] r13 = new java.lang.Object[]{r10}
            java.lang.String r11 = r11.getString(r12, r13)
            goto L115
        L111:
            r32 = r12
            r10 = 0
            r11 = 0
        L115:
            long r12 = r2 & r28
            int r12 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            r13 = 1
            r34 = 8
            if (r12 == 0) goto L164
            if (r6 == 0) goto L125
            java.lang.String r35 = r6.getImageUrl()
            goto L127
        L125:
            r35 = 0
        L127:
            if (r35 != 0) goto L12c
            r36 = r13
            goto L12e
        L12c:
            r36 = r30
        L12e:
            if (r35 == 0) goto L133
            r37 = r13
            goto L135
        L133:
            r37 = r30
        L135:
            if (r12 == 0) goto L143
            if (r36 == 0) goto L13f
            r38 = 536870912(0x20000000, double:2.65249474E-315)
        L13c:
            long r2 = r2 | r38
            goto L143
        L13f:
            r38 = 268435456(0x10000000, double:1.32624737E-315)
            goto L13c
        L143:
            long r38 = r2 & r28
            int r12 = (r38 > r16 ? 1 : (r38 == r16 ? 0 : -1))
            if (r12 == 0) goto L155
            if (r37 == 0) goto L151
            r38 = 8388608(0x800000, double:4.144523E-317)
        L14e:
            long r2 = r2 | r38
            goto L155
        L151:
            r38 = 4194304(0x400000, double:2.0722615E-317)
            goto L14e
        L155:
            if (r36 == 0) goto L15a
            r12 = r30
            goto L15c
        L15a:
            r12 = r34
        L15c:
            if (r37 == 0) goto L161
            r36 = r30
            goto L16a
        L161:
            r36 = r34
            goto L16a
        L164:
            r12 = r30
            r36 = r12
            r35 = 0
        L16a:
            long r37 = r2 & r24
            int r37 = (r37 > r16 ? 1 : (r37 == r16 ? 0 : -1))
            if (r37 == 0) goto L193
            if (r6 == 0) goto L177
            java.lang.String r38 = r6.getCaption()
            goto L179
        L177:
            r38 = 0
        L179:
            if (r38 == 0) goto L17c
            goto L17e
        L17c:
            r13 = r30
        L17e:
            if (r37 == 0) goto L18b
            if (r13 == 0) goto L188
            r39 = 32768(0x8000, double:1.61895E-319)
        L185:
            long r2 = r2 | r39
            goto L18b
        L188:
            r39 = 16384(0x4000, double:8.095E-320)
            goto L185
        L18b:
            if (r13 == 0) goto L190
            r13 = r30
            goto L197
        L190:
            r13 = r34
            goto L197
        L193:
            r13 = r30
            r38 = 0
        L197:
            long r39 = r2 & r22
            int r37 = (r39 > r16 ? 1 : (r39 == r16 ? 0 : -1))
            if (r37 == 0) goto L1b6
            if (r6 == 0) goto L1a4
            boolean r39 = r6.isAvailable()
            goto L1a6
        L1a4:
            r39 = r30
        L1a6:
            if (r37 == 0) goto L1b2
            if (r39 != 0) goto L1af
            r40 = 2048(0x800, double:1.012E-320)
        L1ac:
            long r2 = r2 | r40
            goto L1b2
        L1af:
            r40 = 1024(0x400, double:5.06E-321)
            goto L1ac
        L1b2:
            if (r39 != 0) goto L1b6
            r30 = r34
        L1b6:
            r42 = r12
            r43 = r13
            r12 = r30
            r46 = r35
            r13 = r36
            goto L1d0
        L1c1:
            r32 = r12
            r12 = r30
            r13 = r12
            r42 = r13
            r43 = r42
            r10 = 0
            r11 = 0
            r38 = 0
            r46 = 0
        L1d0:
            long r20 = r2 & r20
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r20 == 0) goto L1dc
            if (r6 == 0) goto L1dc
            java.lang.String r38 = r6.getCaption()
        L1dc:
            long r18 = r2 & r18
            int r6 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r6 == 0) goto L1ec
            if (r0 == 0) goto L1e7
            r31 = r38
            goto L1e9
        L1e7:
            r31 = 0
        L1e9:
            r0 = r31
            goto L1ed
        L1ec:
            r0 = 0
        L1ed:
            long r18 = r2 & r32
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 == 0) goto L264
            android.widget.FrameLayout r14 = r1.f69958c0
            java.text.DateFormat r19 = p338q8.G0.f69971a
            r19 = r2
            android.view.ViewGroup$LayoutParams r2 = r14.getLayoutParams()
            int r3 = (int) r4
            r2.width = r3
            r14.setLayoutParams(r2)
            android.widget.FrameLayout r2 = r1.f69958c0
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            r4.height = r3
            r2.setLayoutParams(r4)
            com.apple.android.music.common.views.Monogram r2 = r1.f69959d0
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            int r4 = (int) r15
            r3.width = r4
            r2.setLayoutParams(r3)
            com.apple.android.music.common.views.Monogram r2 = r1.f69959d0
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            r3.height = r4
            r2.setLayoutParams(r3)
            com.apple.android.music.common.views.Monogram r2 = r1.f69959d0
            r2.setInitialsSize(r8)
            com.apple.android.music.common.CustomImageView r2 = r1.f69960e0
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            int r4 = (int) r5
            r3.width = r4
            r2.setLayoutParams(r3)
            com.apple.android.music.common.CustomImageView r2 = r1.f69960e0
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            r3.height = r4
            r2.setLayoutParams(r3)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69888X
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            int r4 = (int) r9
            r3.width = r4
            r2.setLayoutParams(r3)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69888X
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            r3.height = r4
            r2.setLayoutParams(r3)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69888X
            p338q8.G0.y(r2, r7)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69888X
            r3 = 0
            p338q8.G0.A(r2, r7, r3)
            goto L266
        L264:
            r19 = r2
        L266:
            long r2 = r19 & r22
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L271
            android.widget.FrameLayout r2 = r1.f69958c0
            r2.setVisibility(r12)
        L271:
            r2 = 128(0x80, double:6.3E-322)
            long r2 = r19 & r2
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L280
            android.widget.FrameLayout r2 = r1.f69958c0
            U8.b r3 = r1.f69961f0
            r2.setOnClickListener(r3)
        L280:
            long r2 = r19 & r26
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L295
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 4
            if (r2 < r3) goto L290
            android.widget.FrameLayout r2 = r1.f69958c0
            r2.setContentDescription(r11)
        L290:
            com.apple.android.music.common.views.Monogram r2 = r1.f69959d0
            r2.setUserName(r10)
        L295:
            long r2 = r19 & r28
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L2c4
            com.apple.android.music.common.views.Monogram r2 = r1.f69959d0
            r12 = r42
            r2.setVisibility(r12)
            com.apple.android.music.common.CustomImageView r2 = r1.f69960e0
            r2.setVisibility(r13)
            androidx.databinding.f r2 = r1.f30570k
            r44 = r2
            q8.w0 r44 = (p338q8.InterfaceC6171w0) r44
            com.apple.android.music.common.CustomImageView r2 = r1.f69960e0
            r51 = 0
            r52 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r53 = 0
            r54 = 0
            r45 = r2
            p338q8.G0.m(r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54)
        L2c4:
            if (r6 == 0) goto L2cb
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69888X
            I2.e.a(r2, r0)
        L2cb:
            long r2 = r19 & r24
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L2d8
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69888X
            r13 = r43
            r0.setVisibility(r13)
        L2d8:
            return
        L2d9:
            r0 = move-exception
            monitor-exit(r55)     // Catch: java.lang.Throwable -> L2d9
            throw r0
    }

    @Override // p338q8.Ef
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f69890Z = r5
            monitor-enter(r4)
            long r0 = r4.f69962g0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f69962g0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69962g0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f69962g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
