package p338q8;

/* JADX INFO: renamed from: q8.a8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5807a8 extends p338q8.Z7 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f71834i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71835j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71836k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71837l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71838m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final U8.b f71839n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final U8.c f71840o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f71841p0;

    public C5807a8(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            r0 = 10
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r0, r1, r1)
            r2 = 9
            r2 = r0[r2]
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r2 = 4
            r2 = r0[r2]
            r7 = r2
            android.view.View r7 = (android.view.View) r7
            r2 = 2
            r3 = r0[r2]
            r8 = r3
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r3 = 3
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r11 = 1
            r3 = r0[r11]
            r10 = r3
            android.view.View r10 = (android.view.View) r10
            r3 = r12
            r4 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r12 = -1
            r3.f71841p0 = r12
            java.lang.Class<q8.w0> r12 = p338q8.InterfaceC6171w0.class
            r3.k(r12)
            android.widget.ImageView r12 = r3.f71708X
            r12.setTag(r1)
            android.view.View r12 = r3.f71709Y
            r12.setTag(r1)
            android.widget.ImageView r12 = r3.f71710Z
            r12.setTag(r1)
            com.apple.android.music.common.CustomImageView r12 = r3.f71711a0
            r12.setTag(r1)
            r12 = 0
            r12 = r0[r12]
            androidx.constraintlayout.widget.ConstraintLayout r12 = (androidx.constraintlayout.widget.ConstraintLayout) r12
            r3.f71834i0 = r12
            r12.setTag(r1)
            r12 = 5
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f71835j0 = r12
            r12.setTag(r1)
            r12 = 6
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f71836k0 = r12
            r12.setTag(r1)
            r12 = 7
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f71837l0 = r12
            r12.setTag(r1)
            r12 = 8
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f71838m0 = r12
            r12.setTag(r1)
            android.view.View r12 = r3.f71712b0
            r12.setTag(r1)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r12, r3)
            U8.b r12 = new U8.b
            r12.<init>(r3, r11)
            r3.f71839n0 = r12
            U8.c r12 = new U8.c
            r12.<init>(r3, r2)
            r3.f71840o0 = r12
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L6a
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71841p0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71841p0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 271(0x10f, float:3.8E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f71841p0     // Catch: java.lang.Throwable -> L23
            r0 = 64
            long r4 = r4 | r0
            r2.f71841p0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f71841p0     // Catch: java.lang.Throwable -> L34
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f71841p0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f71841p0     // Catch: java.lang.Throwable -> L45
            r0 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r0
            r2.f71841p0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f71841p0     // Catch: java.lang.Throwable -> L56
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f71841p0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L6a
            monitor-enter(r2)
            long r4 = r2.f71841p0     // Catch: java.lang.Throwable -> L67
            r0 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r0
            r2.f71841p0 = r4     // Catch: java.lang.Throwable -> L67
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
            return r3
        L67:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
            throw r3
        L6a:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f71714d0
            int r0 = r1.f71715e0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71713c0
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f71714d0
            int r1 = r2.f71715e0
            com.apple.android.music.model.CollectionItemView r2 = r2.f71713c0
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
            r0 = 0
            r1 = 1
            r2 = 92
            if (r2 != r6) goto L20
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f71713c0 = r7
            monitor-enter(r5)
            long r6 = r5.f71841p0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f71841p0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f71715e0 = r6
            monitor-enter(r5)
            long r6 = r5.f71841p0     // Catch: java.lang.Throwable -> L3c
            r3 = 2
            long r6 = r6 | r3
            r5.f71841p0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 210(0xd2, float:2.94E-43)
            if (r2 != r6) goto L5e
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71718h0 = r6
            monitor-enter(r5)
            long r6 = r5.f71841p0     // Catch: java.lang.Throwable -> L5b
            r3 = 4
            long r6 = r6 | r3
            r5.f71841p0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r2 = 264(0x108, float:3.7E-43)
            if (r2 != r6) goto L7d
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71716f0 = r6
            monitor-enter(r5)
            long r6 = r5.f71841p0     // Catch: java.lang.Throwable -> L7a
            r3 = 8
            long r6 = r6 | r3
            r5.f71841p0 = r6     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L7a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            throw r6
        L7d:
            r2 = 95
            if (r2 != r6) goto L98
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71714d0 = r7
            monitor-enter(r5)
            long r6 = r5.f71841p0     // Catch: java.lang.Throwable -> L95
            r3 = 16
            long r6 = r6 | r3
            r5.f71841p0 = r6     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L95:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            throw r6
        L98:
            r2 = 175(0xaf, float:2.45E-43)
            if (r2 != r6) goto Lb7
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71717g0 = r6
            monitor-enter(r5)
            long r6 = r5.f71841p0     // Catch: java.lang.Throwable -> Lb4
            r3 = 32
            long r6 = r6 | r3
            r5.f71841p0 = r6     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb4
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        Lb4:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb4
            throw r6
        Lb7:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r57 = this;
            r1 = r57
            monitor-enter(r57)
            long r2 = r1.f71841p0     // Catch: java.lang.Throwable -> L34d
            r4 = 0
            r1.f71841p0 = r4     // Catch: java.lang.Throwable -> L34d
            monitor-exit(r57)     // Catch: java.lang.Throwable -> L34d
            com.apple.android.music.model.CollectionItemView r9 = r1.f71713c0
            int r0 = r1.f71715e0
            boolean r6 = r1.f71718h0
            boolean r7 = r1.f71716f0
            int r8 = r1.f71717g0
            r10 = 3977(0xf89, double:1.965E-320)
            long r10 = r10 & r2
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r17 = 2433(0x981, double:1.202E-320)
            r19 = 3585(0xe01, double:1.771E-320)
            r13 = 2049(0x801, double:1.0123E-320)
            r21 = r4
            if (r10 == 0) goto Ld4
            long r23 = r2 & r13
            int r10 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r10 == 0) goto L96
            android.view.View r11 = r1.f30564d
            android.content.Context r11 = r11.getContext()
            int r11 = p338q8.H7.N(r11, r9)
            android.view.View r12 = r1.f30564d
            android.content.Context r12 = r12.getContext()
            java.lang.String r12 = p338q8.H7.M(r12, r9)
            r24 = r13
            android.view.View r13 = r1.f30564d
            r13.getContext()
            java.lang.String r13 = p338q8.H7.O(r9)
            if (r9 == 0) goto L5d
            java.lang.String r14 = r9.getSubTitle()
            if (r14 == 0) goto L5d
            java.lang.String r14 = r9.getSubTitle()
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L5b
            goto L5d
        L5b:
            r14 = 0
            goto L5f
        L5d:
            r14 = 8
        L5f:
            if (r9 == 0) goto L66
            float r26 = r9.getImageAspectRatio()
            goto L68
        L66:
            r26 = 0
        L68:
            if (r12 != 0) goto L6d
            r27 = 1
            goto L6f
        L6d:
            r27 = 0
        L6f:
            if (r13 != 0) goto L74
            r28 = 1
            goto L76
        L74:
            r28 = 0
        L76:
            if (r10 == 0) goto L84
            if (r27 == 0) goto L80
            r29 = 33554432(0x2000000, double:1.6578092E-316)
        L7d:
            long r2 = r2 | r29
            goto L84
        L80:
            r29 = 16777216(0x1000000, double:8.289046E-317)
            goto L7d
        L84:
            long r29 = r2 & r24
            int r10 = (r29 > r21 ? 1 : (r29 == r21 ? 0 : -1))
            if (r10 == 0) goto La2
            if (r28 == 0) goto L92
            r29 = 8388608(0x800000, double:4.144523E-317)
        L8f:
            long r2 = r2 | r29
            goto La2
        L92:
            r29 = 4194304(0x400000, double:2.0722615E-317)
            goto L8f
        L96:
            r24 = r13
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r26 = 0
            r27 = 0
            r28 = 0
        La2:
            long r29 = r2 & r19
            int r10 = (r29 > r21 ? 1 : (r29 == r21 ? 0 : -1))
            if (r10 == 0) goto Lb3
            if (r9 == 0) goto Lb3
            boolean r10 = r9.isExplicit()
            java.lang.String r29 = r9.getTitle()
            goto Lb6
        Lb3:
            r10 = 0
            r29 = 0
        Lb6:
            long r30 = r2 & r17
            int r30 = (r30 > r21 ? 1 : (r30 == r21 ? 0 : -1))
            if (r30 == 0) goto Lcb
            if (r9 == 0) goto Lcb
            java.lang.String r30 = r9.getImageUrl()
            java.lang.String[] r31 = r9.getImageUrls()
            r5 = r26
            r32 = r29
            goto Le6
        Lcb:
            r5 = r26
            r32 = r29
            r30 = 0
            r31 = 0
            goto Le6
        Ld4:
            r24 = r13
            r5 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r27 = 0
            r28 = 0
            r30 = 0
            r31 = 0
            r32 = 0
        Le6:
            r33 = 2082(0x822, double:1.0286E-320)
            long r35 = r2 & r33
            int r29 = (r35 > r21 ? 1 : (r35 == r21 ? 0 : -1))
            r35 = 2050(0x802, double:1.013E-320)
            if (r29 == 0) goto L135
            long r37 = r2 & r35
            int r29 = (r37 > r21 ? 1 : (r37 == r21 ? 0 : -1))
            if (r29 == 0) goto L119
            if (r0 != 0) goto Lfb
            r37 = 1
            goto Lfd
        Lfb:
            r37 = 0
        Lfd:
            if (r29 == 0) goto L109
            if (r37 == 0) goto L106
            r38 = 8192(0x2000, double:4.0474E-320)
        L103:
            long r2 = r2 | r38
            goto L109
        L106:
            r38 = 4096(0x1000, double:2.0237E-320)
            goto L103
        L109:
            if (r37 == 0) goto L119
            androidx.constraintlayout.widget.ConstraintLayout r15 = r1.f71834i0
            android.content.res.Resources r15 = r15.getResources()
            r4 = 2131166626(0x7f0705a2, float:1.7947503E38)
            float r4 = r15.getDimension(r4)
            goto L11a
        L119:
            r4 = 0
        L11a:
            if (r0 != r8) goto L11e
            r8 = 1
            goto L11f
        L11e:
            r8 = 0
        L11f:
            long r38 = r2 & r33
            int r15 = (r38 > r21 ? 1 : (r38 == r21 ? 0 : -1))
            if (r15 == 0) goto L130
            if (r8 == 0) goto L12d
            r38 = 32768(0x8000, double:1.61895E-319)
        L12a:
            long r2 = r2 | r38
            goto L130
        L12d:
            r38 = 16384(0x4000, double:8.095E-320)
            goto L12a
        L130:
            if (r8 == 0) goto L136
            r8 = 8
            goto L137
        L135:
            r4 = 0
        L136:
            r8 = 0
        L137:
            r38 = 2052(0x804, double:1.014E-320)
            long r40 = r2 & r38
            int r15 = (r40 > r21 ? 1 : (r40 == r21 ? 0 : -1))
            if (r15 == 0) goto L153
            if (r15 == 0) goto L14d
            if (r6 == 0) goto L149
            r40 = 524288(0x80000, double:2.590327E-318)
        L146:
            long r2 = r2 | r40
            goto L14d
        L149:
            r40 = 262144(0x40000, double:1.295163E-318)
            goto L146
        L14d:
            if (r6 == 0) goto L150
            goto L153
        L150:
            r6 = 8
            goto L154
        L153:
            r6 = 0
        L154:
            r40 = 2121(0x849, double:1.048E-320)
            long r42 = r2 & r40
            int r15 = (r42 > r21 ? 1 : (r42 == r21 ? 0 : -1))
            r42 = 2057(0x809, double:1.0163E-320)
            r44 = 1048576(0x100000, double:5.180654E-318)
            if (r15 == 0) goto L178
            if (r15 == 0) goto L16d
            if (r7 == 0) goto L16b
            r46 = 2097152(0x200000, double:1.036131E-317)
            long r2 = r2 | r46
            goto L16d
        L16b:
            long r2 = r2 | r44
        L16d:
            long r46 = r2 & r42
            int r15 = (r46 > r21 ? 1 : (r46 == r21 ? 0 : -1))
            if (r15 == 0) goto L178
            float r15 = p338q8.H7.P(r9, r7)
            goto L179
        L178:
            r15 = 0
        L179:
            long r44 = r2 & r44
            int r29 = (r44 > r21 ? 1 : (r44 == r21 ? 0 : -1))
            r44 = r10
            r10 = 2
            if (r29 == 0) goto L1af
            if (r9 == 0) goto L18f
            int r46 = r9.getLikeState()
            r55 = r2
            r2 = r46
            r46 = r55
            goto L192
        L18f:
            r46 = r2
            r2 = 0
        L192:
            if (r2 != r10) goto L196
            r2 = 1
            goto L197
        L196:
            r2 = 0
        L197:
            if (r29 == 0) goto L1a5
            if (r2 == 0) goto L1a1
            r48 = 131072(0x20000, double:6.4758E-319)
        L19e:
            long r46 = r46 | r48
            goto L1a5
        L1a1:
            r48 = 65536(0x10000, double:3.2379E-319)
            goto L19e
        L1a5:
            if (r2 == 0) goto L1a9
            r2 = 0
            goto L1aa
        L1a9:
            r2 = 4
        L1aa:
            r29 = r2
            r2 = r46
            goto L1b3
        L1af:
            r46 = r2
            r29 = 0
        L1b3:
            long r24 = r2 & r24
            int r24 = (r24 > r21 ? 1 : (r24 == r21 ? 0 : -1))
            if (r24 == 0) goto L1ca
            if (r28 == 0) goto L1bd
            java.lang.String r13 = ""
        L1bd:
            if (r27 == 0) goto L1c1
            java.lang.String r12 = ""
        L1c1:
            android.text.Spanned r13 = android.text.Html.fromHtml(r13)
            android.text.Spanned r12 = android.text.Html.fromHtml(r12)
            goto L1cc
        L1ca:
            r12 = 0
            r13 = 0
        L1cc:
            long r27 = r2 & r40
            int r25 = (r27 > r21 ? 1 : (r27 == r21 ? 0 : -1))
            if (r25 == 0) goto L1da
            if (r7 == 0) goto L1d7
            r16 = 8
            goto L1dc
        L1d7:
            r16 = r29
            goto L1dc
        L1da:
            r16 = 0
        L1dc:
            long r27 = r2 & r38
            int r7 = (r27 > r21 ? 1 : (r27 == r21 ? 0 : -1))
            if (r7 == 0) goto L1e7
            android.widget.ImageView r7 = r1.f71708X
            r7.setVisibility(r6)
        L1e7:
            long r6 = r2 & r33
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto L1f2
            android.view.View r6 = r1.f71709Y
            r6.setVisibility(r8)
        L1f2:
            if (r24 == 0) goto L2bd
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            android.view.View r7 = r1.f71709Y
            r8 = r13
            r13 = 0
            r23 = r14
            r14 = 0
            r24 = r8
            r8 = 0
            r27 = r10
            r10 = 0
            r28 = r11
            r11 = 0
            r29 = r12
            r12 = 0
            r33 = r15
            r15 = 0
            r34 = r16
            r16 = 0
            r38 = r2
            r3 = r23
            r53 = r24
            r2 = r28
            r52 = r29
            r51 = r33
            r54 = r34
            r50 = r44
            r23 = r0
            r0 = r27
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.android.music.common.CustomImageView r6 = r1.f71711a0
            int r7 = p338q8.H7.f70096c
            int r7 = r9.getContentType()
            r8 = 2131165640(0x7f0701c8, float:1.7945503E38)
            r10 = 6
            r11 = 2131165644(0x7f0701cc, float:1.794551E38)
            if (r7 == r0) goto L23f
            r12 = 4
            if (r7 == r12) goto L23f
            if (r7 == r10) goto L241
        L23f:
            r7 = r11
            goto L242
        L241:
            r7 = r8
        L242:
            android.content.Context r12 = r6.getContext()
            android.content.res.Resources r12 = r12.getResources()
            float r7 = r12.getDimension(r7)
            android.view.ViewGroup$LayoutParams r12 = r6.getLayoutParams()
            int r7 = (int) r7
            r12.width = r7
            r6.setLayoutParams(r12)
            com.apple.android.music.common.CustomImageView r6 = r1.f71711a0
            int r7 = r9.getContentType()
            if (r7 == r0) goto L265
            r12 = 4
            if (r7 == r12) goto L265
            if (r7 == r10) goto L266
        L265:
            r8 = r11
        L266:
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r0 = r0.getResources()
            float r0 = r0.getDimension(r8)
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            int r0 = (int) r0
            r7.height = r0
            r6.setLayoutParams(r7)
            com.apple.android.music.common.CustomImageView r0 = r1.f71711a0
            r0.setAspectRatio(r5)
            com.apple.android.music.common.CustomImageView r0 = r1.f71711a0
            r0.setBadgeContentItem(r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71835j0
            r12 = r52
            I2.e.a(r0, r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71835j0
            r0.setVisibility(r2)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71836k0
            p338q8.G0.w(r0, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71836k0
            p338q8.G0.C(r0, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71836k0
            p338q8.G0.t(r0, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71837l0
            r8 = r53
            I2.e.a(r0, r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71837l0
            r0.setVisibility(r3)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            androidx.databinding.f r2 = r1.f30570k
            q8.w0 r2 = (p338q8.InterfaceC6171w0) r2
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71838m0
            r0.J(r2, r9)
            goto L2c7
        L2bd:
            r23 = r0
            r38 = r2
            r51 = r15
            r54 = r16
            r50 = r44
        L2c7:
            if (r25 == 0) goto L2d0
            android.widget.ImageView r0 = r1.f71710Z
            r2 = r54
            r0.setVisibility(r2)
        L2d0:
            r2 = 2048(0x800, double:1.012E-320)
            long r2 = r38 & r2
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L2ec
            com.apple.android.music.common.CustomImageView r0 = r1.f71711a0
            r2 = 1
            r0.setSmallBadgeSize(r2)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f71834i0
            U8.b r2 = r1.f71839n0
            r0.setOnClickListener(r2)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f71834i0
            U8.c r2 = r1.f71840o0
            r0.setOnLongClickListener(r2)
        L2ec:
            long r2 = r38 & r17
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L307
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f71711a0
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r15 = 0
            r16 = 0
            r8 = r30
            r12 = r31
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L307:
            long r2 = r38 & r35
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L320
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f71834i0
            I2.f.f(r0, r4)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            android.view.View r2 = r1.f71712b0
            r3 = r23
            r4 = 0
            r0.a(r3, r2, r4)
        L320:
            long r2 = r38 & r42
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L32d
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f71834i0
            r15 = r51
            I2.f.c(r0, r15)
        L32d:
            r2 = 2561(0xa01, double:1.2653E-320)
            long r2 = r38 & r2
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L33d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71836k0
            r5 = r32
            I2.e.a(r0, r5)
            goto L33f
        L33d:
            r5 = r32
        L33f:
            long r2 = r38 & r19
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L34c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71836k0
            r10 = r50
            p338q8.T1.b(r0, r10, r5)
        L34c:
            return
        L34d:
            r0 = move-exception
            monitor-exit(r57)     // Catch: java.lang.Throwable -> L34d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71841p0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2048(0x800, double:1.012E-320)
            r2.f71841p0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
