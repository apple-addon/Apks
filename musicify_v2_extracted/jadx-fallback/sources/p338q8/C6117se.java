package p338q8;

/* JADX INFO: renamed from: q8.se, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6117se extends p338q8.AbstractC6100re {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73488q0 = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73489r0 = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final p338q8.Rd f73490o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73491p0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 11
            r0.<init>(r1)
            p338q8.C6117se.f73488q0 = r0
            java.lang.String r1 = "social_badges"
            java.lang.String r2 = "entitled_upcoming_badge"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 7
            r3 = 8
            int[] r2 = new int[]{r2, r3}
            r3 = 2131560271(0x7f0d074f, float:1.874591E38)
            r4 = 2131558935(0x7f0d0217, float:1.87432E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6117se.f73489r0 = r0
            r1 = 2131363602(0x7f0a0712, float:1.8347017E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131363604(0x7f0a0714, float:1.8347022E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363603(0x7f0a0713, float:1.834702E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public C6117se(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6117se.f73488q0
            android.util.SparseIntArray r1 = p338q8.C6117se.f73489r0
            r2 = 11
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r2, r0, r1)
            r1 = 1
            r1 = r0[r1]
            r5 = r1
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1 = 2
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r1 = 4
            r1 = r0[r1]
            r7 = r1
            android.view.View r7 = (android.view.View) r7
            r1 = 6
            r1 = r0[r1]
            r8 = r1
            android.view.View r8 = (android.view.View) r8
            r1 = 10
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 9
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 5
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 0
            r1 = r0[r1]
            r10 = r1
            com.google.android.material.card.MaterialCardView r10 = (com.google.android.material.card.MaterialCardView) r10
            r1 = 8
            r1 = r0[r1]
            r11 = r1
            q8.D3 r11 = (p338q8.D3) r11
            r1 = 3
            r1 = r0[r1]
            r12 = r1
            android.view.TextureView r12 = (android.view.TextureView) r12
            r2 = r13
            r3 = r14
            r4 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13 = -1
            r2.f73491p0 = r13
            androidx.constraintlayout.widget.ConstraintLayout r13 = r2.f73391X
            r14 = 0
            r13.setTag(r14)
            com.apple.android.music.common.CustomImageView r13 = r2.f73392Y
            r13.setTag(r14)
            android.view.View r13 = r2.f73393Z
            r13.setTag(r14)
            r13 = 7
            r13 = r0[r13]
            q8.Rd r13 = (p338q8.Rd) r13
            r2.f73490o0 = r13
            if (r13 == 0) goto L6c
            r13.l = r2
        L6c:
            com.apple.android.music.common.views.CustomTextView r13 = r2.f73395b0
            r13.setTag(r14)
            com.google.android.material.card.MaterialCardView r13 = r2.f73396c0
            r13.setTag(r14)
            q8.D3 r13 = r2.f73397d0
            if (r13 == 0) goto L7c
            r13.l = r2
        L7c:
            android.view.TextureView r13 = r2.f73398e0
            r13.setTag(r14)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r13, r2)
            r2.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.D3 r5 = (p338q8.D3) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73491p0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73491p0 = r3     // Catch: java.lang.Throwable -> L12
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
            r1 = 460(0x1cc, float:6.45E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f73401h0 = r6
            monitor-enter(r4)
            long r5 = r4.f73491p0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r5 = r5 | r2
            r4.f73491p0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 41
            if (r1 != r5) goto L37
            java.util.List r6 = (java.util.List) r6
            r4.f73407n0 = r6
            monitor-enter(r4)
            long r5 = r4.f73491p0     // Catch: java.lang.Throwable -> L34
            r2 = 4
            long r5 = r5 | r2
            r4.f73491p0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 113(0x71, float:1.58E-43)
            if (r1 != r5) goto L56
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f73404k0 = r5
            monitor-enter(r4)
            long r5 = r4.f73491p0     // Catch: java.lang.Throwable -> L53
            r2 = 8
            long r5 = r5 | r2
            r4.f73491p0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 26
            if (r1 != r5) goto L71
            java.lang.String r6 = (java.lang.String) r6
            r4.f73400g0 = r6
            monitor-enter(r4)
            long r5 = r4.f73491p0     // Catch: java.lang.Throwable -> L6e
            r2 = 16
            long r5 = r5 | r2
            r4.f73491p0 = r5     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r5
        L71:
            r1 = 454(0x1c6, float:6.36E-43)
            if (r1 != r5) goto L8c
            java.lang.String r6 = (java.lang.String) r6
            r4.f73406m0 = r6
            monitor-enter(r4)
            long r5 = r4.f73491p0     // Catch: java.lang.Throwable -> L89
            r2 = 32
            long r5 = r5 | r2
            r4.f73491p0 = r5     // Catch: java.lang.Throwable -> L89
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L89:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            throw r5
        L8c:
            r1 = 236(0xec, float:3.31E-43)
            if (r1 != r5) goto La7
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f73405l0 = r6
            monitor-enter(r4)
            long r5 = r4.f73491p0     // Catch: java.lang.Throwable -> La4
            r2 = 64
            long r5 = r5 | r2
            r4.f73491p0 = r5     // Catch: java.lang.Throwable -> La4
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La4
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La4:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La4
            throw r5
        La7:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto Lc2
            java.lang.String r6 = (java.lang.String) r6
            r4.f73399f0 = r6
            monitor-enter(r4)
            long r5 = r4.f73491p0     // Catch: java.lang.Throwable -> Lbf
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f73491p0 = r5     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lbf
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lbf:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lbf
            throw r5
        Lc2:
            r1 = 305(0x131, float:4.27E-43)
            if (r1 != r5) goto Ldd
            java.lang.String r6 = (java.lang.String) r6
            r4.f73402i0 = r6
            monitor-enter(r4)
            long r5 = r4.f73491p0     // Catch: java.lang.Throwable -> Lda
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f73491p0 = r5     // Catch: java.lang.Throwable -> Lda
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lda
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lda:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lda
            throw r5
        Ldd:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto Lf8
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f73403j0 = r6
            monitor-enter(r4)
            long r5 = r4.f73491p0     // Catch: java.lang.Throwable -> Lf5
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f73491p0 = r5     // Catch: java.lang.Throwable -> Lf5
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf5
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lf5:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf5
            throw r5
        Lf8:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r46 = this;
            r1 = r46
            monitor-enter(r46)
            long r2 = r1.f73491p0     // Catch: java.lang.Throwable -> L23b
            r4 = 0
            r1.f73491p0 = r4     // Catch: java.lang.Throwable -> L23b
            monitor-exit(r46)     // Catch: java.lang.Throwable -> L23b
            java.lang.String r0 = r1.f73401h0
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r6 = r1.f73407n0
            boolean r7 = r1.f73404k0
            java.lang.String r8 = r1.f73400g0
            java.lang.String r9 = r1.f73406m0
            java.lang.Boolean r10 = r1.f73405l0
            java.lang.String r13 = r1.f73399f0
            java.lang.String r11 = r1.f73402i0
            java.lang.Integer r12 = r1.f73403j0
            r22 = 1026(0x402, double:5.07E-321)
            long r14 = r2 & r22
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r24 = r4
            if (r14 == 0) goto L3d
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r14 == 0) goto L38
            if (r0 == 0) goto L34
            r16 = 65536(0x10000, double:3.2379E-319)
        L31:
            long r2 = r2 | r16
            goto L38
        L34:
            r16 = 32768(0x8000, double:1.61895E-319)
            goto L31
        L38:
            if (r0 == 0) goto L3d
            r0 = 8
            goto L3e
        L3d:
            r0 = 0
        L3e:
            r26 = 1288(0x508, double:6.364E-321)
            long r16 = r2 & r26
            int r5 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            r16 = 1048576(0x100000, double:5.180654E-318)
            if (r5 == 0) goto L55
            if (r5 == 0) goto L55
            if (r7 == 0) goto L50
            long r2 = r2 | r16
            goto L55
        L50:
            r18 = 524288(0x80000, double:2.590327E-318)
            long r2 = r2 | r18
        L55:
            r18 = 1040(0x410, double:5.14E-321)
            long r20 = r2 & r18
            int r5 = (r20 > r24 ? 1 : (r20 == r24 ? 0 : -1))
            if (r5 == 0) goto L62
            int r5 = com.apple.android.music.utils.F.o(r8)
            goto L63
        L62:
            r5 = 0
        L63:
            r28 = 1056(0x420, double:5.217E-321)
            long r20 = r2 & r28
            int r8 = (r20 > r24 ? 1 : (r20 == r24 ? 0 : -1))
            if (r8 == 0) goto L80
            boolean r14 = android.text.TextUtils.isEmpty(r9)
            if (r8 == 0) goto L7b
            if (r14 == 0) goto L78
            r20 = 4096(0x1000, double:2.0237E-320)
        L75:
            long r2 = r2 | r20
            goto L7b
        L78:
            r20 = 2048(0x800, double:1.012E-320)
            goto L75
        L7b:
            if (r14 == 0) goto L80
            r8 = 8
            goto L81
        L80:
            r8 = 0
        L81:
            r20 = 1024(0x400, double:5.06E-321)
            long r30 = r2 & r20
            int r14 = (r30 > r24 ? 1 : (r30 == r24 ? 0 : -1))
            r15 = 2131034135(0x7f050017, float:1.767878E38)
            if (r14 == 0) goto La4
            android.view.View r4 = r1.f30564d
            android.content.res.Resources r4 = r4.getResources()
            boolean r4 = r4.getBoolean(r15)
            if (r14 == 0) goto La4
            if (r4 == 0) goto La0
            r32 = 4210688(0x404000, double:2.0803563E-317)
        L9d:
            long r2 = r2 | r32
            goto La4
        La0:
            r32 = 2105344(0x202000, double:1.040178E-317)
            goto L9d
        La4:
            r32 = 1088(0x440, double:5.375E-321)
            long r34 = r2 & r32
            int r4 = (r34 > r24 ? 1 : (r34 == r24 ? 0 : -1))
            if (r4 == 0) goto Lc4
            boolean r10 = androidx.databinding.ViewDataBinding.f0(r10)
            if (r4 == 0) goto Lbe
            if (r10 == 0) goto Lba
            r34 = 262144(0x40000, double:1.295163E-318)
        Lb7:
            long r2 = r2 | r34
            goto Lbe
        Lba:
            r34 = 131072(0x20000, double:6.4758E-319)
            goto Lb7
        Lbe:
            if (r10 == 0) goto Lc1
            goto Lc4
        Lc1:
            r4 = 8
            goto Lc5
        Lc4:
            r4 = 0
        Lc5:
            r34 = 1664(0x680, double:8.22E-321)
            long r36 = r2 & r34
            int r10 = (r36 > r24 ? 1 : (r36 == r24 ? 0 : -1))
            if (r10 == 0) goto Ld2
            int r10 = androidx.databinding.ViewDataBinding.e0(r12)
            goto Ld3
        Ld2:
            r10 = 0
        Ld3:
            r36 = 1280(0x500, double:6.324E-321)
            long r38 = r2 & r36
            int r12 = (r38 > r24 ? 1 : (r38 == r24 ? 0 : -1))
            r38 = 134217728(0x8000000, double:6.63123685E-316)
            r40 = 268435456(0x10000000, double:1.32624737E-315)
            r14 = 1
            if (r12 == 0) goto L10f
            if (r11 != 0) goto Le7
            r42 = r14
            goto Le9
        Le7:
            r42 = 0
        Le9:
            boolean r43 = android.text.TextUtils.isEmpty(r11)
            if (r12 == 0) goto Lfb
            if (r42 == 0) goto Lf7
            r44 = 16777216(0x1000000, double:8.289046E-317)
        Lf4:
            long r2 = r2 | r44
            goto Lfb
        Lf7:
            r44 = 8388608(0x800000, double:4.144523E-317)
            goto Lf4
        Lfb:
            long r44 = r2 & r36
            int r12 = (r44 > r24 ? 1 : (r44 == r24 ? 0 : -1))
            if (r12 == 0) goto L108
            if (r43 == 0) goto L106
            long r2 = r2 | r40
            goto L108
        L106:
            long r2 = r2 | r38
        L108:
            if (r43 == 0) goto L10d
            r12 = 8
            goto L112
        L10d:
            r12 = 0
            goto L112
        L10f:
            r12 = 0
            r42 = 0
        L112:
            r43 = 9437184(0x900000, double:4.6625884E-317)
            long r43 = r2 & r43
            int r43 = (r43 > r24 ? 1 : (r43 == r24 ? 0 : -1))
            if (r43 == 0) goto L135
            long r16 = r2 & r16
            int r16 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            if (r16 == 0) goto L135
            boolean r16 = android.text.TextUtils.isEmpty(r11)
            long r43 = r2 & r36
            int r17 = (r43 > r24 ? 1 : (r43 == r24 ? 0 : -1))
            if (r17 == 0) goto L132
            if (r16 == 0) goto L130
            long r2 = r2 | r40
            goto L132
        L130:
            long r2 = r2 | r38
        L132:
            r14 = r16 ^ 1
            goto L136
        L135:
            r14 = 0
        L136:
            long r16 = r2 & r26
            int r16 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            if (r16 == 0) goto L158
            if (r7 == 0) goto L13f
            goto L140
        L13f:
            r14 = 0
        L140:
            if (r16 == 0) goto L14e
            if (r14 == 0) goto L14a
            r16 = 67108864(0x4000000, double:3.3156184E-316)
        L147:
            long r2 = r2 | r16
            goto L14e
        L14a:
            r16 = 33554432(0x2000000, double:1.6578092E-316)
            goto L147
        L14e:
            if (r14 == 0) goto L153
            r30 = 0
            goto L155
        L153:
            r30 = 8
        L155:
            r7 = r30
            goto L159
        L158:
            r7 = 0
        L159:
            long r16 = r2 & r36
            int r30 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            if (r30 == 0) goto L168
            if (r42 == 0) goto L163
            java.lang.String r11 = ""
        L163:
            android.text.Spanned r11 = android.text.Html.fromHtml(r11)
            goto L169
        L168:
            r11 = 0
        L169:
            long r16 = r2 & r18
            int r14 = (r16 > r24 ? 1 : (r16 == r24 ? 0 : -1))
            if (r14 == 0) goto L179
            com.apple.android.music.common.CustomImageView r14 = r1.f73392Y
            android.graphics.drawable.ColorDrawable r15 = new android.graphics.drawable.ColorDrawable
            r15.<init>(r5)
            r14.setBackground(r15)
        L179:
            long r14 = r2 & r20
            int r5 = (r14 > r24 ? 1 : (r14 == r24 ? 0 : -1))
            if (r5 == 0) goto L1bf
            com.apple.android.music.common.CustomImageView r5 = r1.f73392Y
            r14 = 0
            r5.setDefaultBackgroundVisible(r14)
            q8.Rd r5 = r1.f73490o0
            android.view.View r15 = r1.f30564d
            android.content.res.Resources r15 = r15.getResources()
            r14 = 2131034135(0x7f050017, float:1.767878E38)
            boolean r15 = r15.getBoolean(r14)
            if (r15 == 0) goto L19a
            r15 = 2131363916(0x7f0a084c, float:1.8347654E38)
            goto L19b
        L19a:
            r15 = -1
        L19b:
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r5.p0(r15)
            q8.Rd r5 = r1.f73490o0
            android.view.View r15 = r1.f30564d
            android.content.res.Resources r15 = r15.getResources()
            r14 = 2131034135(0x7f050017, float:1.767878E38)
            boolean r14 = r15.getBoolean(r14)
            if (r14 == 0) goto L1b6
            r31 = -1
            goto L1b8
        L1b6:
            r31 = 0
        L1b8:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r31)
            r5.o0(r14)
        L1bf:
            long r14 = r2 & r34
            int r5 = (r14 > r24 ? 1 : (r14 == r24 ? 0 : -1))
            if (r5 == 0) goto L1e3
            androidx.databinding.f r5 = r1.f30570k
            q8.w0 r5 = (p338q8.InterfaceC6171w0) r5
            r31 = r12
            com.apple.android.music.common.CustomImageView r12 = r1.f73392Y
            j7.a r17 = p199j7.a.SPECIFIC_RECTANGLE
            com.apple.android.music.i0 r18 = com.apple.android.music.EnumC3607i0.SQUARE
            r16 = 0
            r19 = 0
            r14 = 0
            r15 = 0
            r21 = 0
            r20 = r10
            r10 = r11
            r11 = r5
            r5 = r31
            p338q8.G0.n(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto L1e5
        L1e3:
            r10 = r11
            r5 = r12
        L1e5:
            long r11 = r2 & r26
            int r11 = (r11 > r24 ? 1 : (r11 == r24 ? 0 : -1))
            if (r11 == 0) goto L1f0
            android.view.View r11 = r1.f73393Z
            r11.setVisibility(r7)
        L1f0:
            long r11 = r2 & r32
            int r7 = (r11 > r24 ? 1 : (r11 == r24 ? 0 : -1))
            if (r7 == 0) goto L1fb
            android.view.View r7 = r1.f73394a0
            r7.setVisibility(r4)
        L1fb:
            r11 = 1028(0x404, double:5.08E-321)
            long r11 = r11 & r2
            int r4 = (r11 > r24 ? 1 : (r11 == r24 ? 0 : -1))
            if (r4 == 0) goto L207
            q8.Rd r4 = r1.f73490o0
            r4.q0(r6)
        L207:
            if (r30 == 0) goto L213
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73395b0
            I2.e.a(r4, r10)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73395b0
            r4.setVisibility(r5)
        L213:
            long r4 = r2 & r28
            int r4 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r4 == 0) goto L225
            q8.D3 r4 = r1.f73397d0
            r4.o0(r9)
            q8.D3 r4 = r1.f73397d0
            android.view.View r4 = r4.f30564d
            r4.setVisibility(r8)
        L225:
            long r2 = r2 & r22
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 == 0) goto L230
            android.view.TextureView r2 = r1.f73398e0
            r2.setVisibility(r0)
        L230:
            q8.Rd r0 = r1.f73490o0
            r0.m()
            q8.D3 r0 = r1.f73397d0
            r0.m()
            return
        L23b:
            r0 = move-exception
            monitor-exit(r46)     // Catch: java.lang.Throwable -> L23b
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73491p0     // Catch: java.lang.Throwable -> Lc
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
            q8.Rd r0 = r4.f73490o0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.D3 r4 = r4.f73397d0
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
            r0 = 1024(0x400, double:5.06E-321)
            r2.f73491p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Rd r0 = r2.f73490o0
            r0.x()
            q8.D3 r0 = r2.f73397d0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
