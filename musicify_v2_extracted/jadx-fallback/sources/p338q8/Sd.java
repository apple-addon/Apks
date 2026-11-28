package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Sd extends p338q8.Rd {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71119h0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 90
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 89
            if (r0 != r3) goto L15
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.o0(r4)
            return r1
        L15:
            r0 = 339(0x153, float:4.75E-43)
            if (r0 != r3) goto L1f
            java.util.List r4 = (java.util.List) r4
            r2.q0(r4)
            return r1
        L1f:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r52 = this;
            r1 = r52
            monitor-enter(r52)
            long r2 = r1.f71119h0     // Catch: java.lang.Throwable -> L3ff
            r4 = 0
            r1.f71119h0 = r4     // Catch: java.lang.Throwable -> L3ff
            monitor-exit(r52)     // Catch: java.lang.Throwable -> L3ff
            java.lang.Integer r0 = r1.f71035f0
            java.lang.Integer r6 = r1.f71036g0
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r7 = r1.f71034e0
            r8 = 12
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 1
            r15 = 4294967296(0x100000000, double:2.121995791E-314)
            r17 = r4
            r4 = 2
            r19 = 0
            r5 = 0
            if (r10 == 0) goto L18b
            if (r7 == 0) goto L43
            java.lang.Object r21 = androidx.databinding.ViewDataBinding.t(r4, r7)
            ai.u r21 = (p020ai.u) r21
            java.lang.Object r22 = androidx.databinding.ViewDataBinding.t(r11, r7)
            ai.u r22 = (p020ai.u) r22
            java.lang.Object r23 = androidx.databinding.ViewDataBinding.t(r5, r7)
            ai.u r23 = (p020ai.u) r23
            r5 = r21
            r50 = r8
            r8 = r22
            r9 = r23
            r22 = r50
            goto L49
        L43:
            r22 = r8
            r5 = r19
            r8 = r5
            r9 = r8
        L49:
            if (r7 != 0) goto L4e
            r24 = r11
            goto L50
        L4e:
            r24 = 0
        L50:
            if (r10 == 0) goto L5d
            if (r24 == 0) goto L5c
            r25 = 8589934592(0x200000000, double:4.243991582E-314)
            long r2 = r2 | r25
            goto L5d
        L5c:
            long r2 = r2 | r15
        L5d:
            if (r5 == 0) goto L6c
            C r10 = r5.f29121c
            java.lang.String r10 = (java.lang.String) r10
            B r11 = r5.f29120b
            java.lang.String r11 = (java.lang.String) r11
            A r5 = r5.f29119a
            java.lang.String r5 = (java.lang.String) r5
            goto L70
        L6c:
            r5 = r19
            r10 = r5
            r11 = r10
        L70:
            if (r8 == 0) goto L81
            C r12 = r8.f29121c
            java.lang.String r12 = (java.lang.String) r12
            r27 = 32
            B r13 = r8.f29120b
            java.lang.String r13 = (java.lang.String) r13
            A r8 = r8.f29119a
            java.lang.String r8 = (java.lang.String) r8
            goto L87
        L81:
            r27 = 32
            r8 = r19
            r12 = r8
            r13 = r12
        L87:
            if (r9 == 0) goto L98
            B r14 = r9.f29120b
            java.lang.String r14 = (java.lang.String) r14
            r29 = r15
            C r15 = r9.f29121c
            java.lang.String r15 = (java.lang.String) r15
            A r9 = r9.f29119a
            java.lang.String r9 = (java.lang.String) r9
            goto L9e
        L98:
            r29 = r15
            r9 = r19
            r14 = r9
            r15 = r14
        L9e:
            if (r10 != 0) goto La3
            r16 = 1
            goto La5
        La3:
            r16 = 0
        La5:
            boolean r31 = android.text.TextUtils.isEmpty(r11)
            boolean r32 = android.text.TextUtils.isEmpty(r5)
            if (r12 != 0) goto Lb2
            r33 = 1
            goto Lb4
        Lb2:
            r33 = 0
        Lb4:
            boolean r34 = android.text.TextUtils.isEmpty(r13)
            boolean r35 = android.text.TextUtils.isEmpty(r8)
            boolean r36 = android.text.TextUtils.isEmpty(r14)
            if (r15 != 0) goto Lc5
            r37 = 1
            goto Lc7
        Lc5:
            r37 = 0
        Lc7:
            boolean r38 = android.text.TextUtils.isEmpty(r9)
            long r39 = r2 & r22
            int r39 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r39 == 0) goto Ldb
            if (r16 == 0) goto Ld8
            r39 = 512(0x200, double:2.53E-321)
        Ld5:
            long r2 = r2 | r39
            goto Ldb
        Ld8:
            r39 = 256(0x100, double:1.265E-321)
            goto Ld5
        Ldb:
            long r39 = r2 & r22
            int r39 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r39 == 0) goto Led
            if (r31 == 0) goto Le9
            r39 = 131072(0x20000, double:6.4758E-319)
        Le6:
            long r2 = r2 | r39
            goto Led
        Le9:
            r39 = 65536(0x10000, double:3.2379E-319)
            goto Le6
        Led:
            long r39 = r2 & r22
            int r39 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r39 == 0) goto Lff
            if (r33 == 0) goto Lfb
            r39 = 2097152(0x200000, double:1.036131E-317)
        Lf8:
            long r2 = r2 | r39
            goto Lff
        Lfb:
            r39 = 1048576(0x100000, double:5.180654E-318)
            goto Lf8
        Lff:
            long r39 = r2 & r22
            int r39 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r39 == 0) goto L10e
            if (r34 == 0) goto L10a
            long r2 = r2 | r27
            goto L10e
        L10a:
            r39 = 16
            long r2 = r2 | r39
        L10e:
            long r39 = r2 & r22
            int r39 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r39 == 0) goto L120
            if (r36 == 0) goto L11c
            r39 = 134217728(0x8000000, double:6.63123685E-316)
        L119:
            long r2 = r2 | r39
            goto L120
        L11c:
            r39 = 67108864(0x4000000, double:3.3156184E-316)
            goto L119
        L120:
            long r39 = r2 & r22
            int r39 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r39 == 0) goto L130
            if (r37 == 0) goto L12d
            r39 = 2048(0x800, double:1.012E-320)
        L12a:
            long r2 = r2 | r39
            goto L130
        L12d:
            r39 = 1024(0x400, double:5.06E-321)
            goto L12a
        L130:
            if (r31 == 0) goto L135
            r39 = 8
            goto L137
        L135:
            r39 = 0
        L137:
            r40 = r32 ^ 1
            r41 = r35 ^ 1
            if (r36 == 0) goto L140
            r42 = 4
            goto L142
        L140:
            r42 = 0
        L142:
            r43 = r38 ^ 1
            long r44 = r2 & r22
            int r44 = (r44 > r17 ? 1 : (r44 == r17 ? 0 : -1))
            if (r44 == 0) goto L156
            if (r32 != 0) goto L152
            r44 = 33554432(0x2000000, double:1.6578092E-316)
        L14f:
            long r2 = r2 | r44
            goto L156
        L152:
            r44 = 16777216(0x1000000, double:8.289046E-317)
            goto L14f
        L156:
            long r44 = r2 & r22
            int r32 = (r44 > r17 ? 1 : (r44 == r17 ? 0 : -1))
            if (r32 == 0) goto L167
            if (r35 != 0) goto L164
            r44 = 32768(0x8000, double:1.61895E-319)
        L161:
            long r2 = r2 | r44
            goto L167
        L164:
            r44 = 16384(0x4000, double:8.095E-320)
            goto L161
        L167:
            long r44 = r2 & r22
            int r32 = (r44 > r17 ? 1 : (r44 == r17 ? 0 : -1))
            if (r32 == 0) goto L173
            if (r38 != 0) goto L188
            r44 = 8192(0x2000, double:4.0474E-320)
        L171:
            long r2 = r2 | r44
        L173:
            r48 = r33
            r33 = r11
            r11 = r48
            r48 = r36
            r36 = r13
            r13 = r48
            r48 = r39
            r39 = r14
            r14 = r48
            r48 = r42
            goto L1b3
        L188:
            r44 = 4096(0x1000, double:2.0237E-320)
            goto L171
        L18b:
            r22 = r8
            r29 = r15
            r27 = 32
            r5 = r19
            r8 = r5
            r9 = r8
            r10 = r9
            r12 = r10
            r15 = r12
            r33 = r15
            r36 = r33
            r39 = r36
            r11 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r24 = 0
            r31 = 0
            r34 = 0
            r37 = 0
            r40 = 0
            r41 = 0
            r43 = 0
            r48 = 0
        L1b3:
            long r44 = r2 & r22
            int r32 = (r44 > r17 ? 1 : (r44 == r17 ? 0 : -1))
            if (r32 == 0) goto L21d
            if (r16 == 0) goto L1bd
            java.lang.String r10 = "#00000000"
        L1bd:
            if (r37 == 0) goto L1c1
            java.lang.String r15 = "#00000000"
        L1c1:
            if (r43 == 0) goto L1c4
            goto L1c5
        L1c4:
            r13 = 0
        L1c5:
            if (r41 == 0) goto L1ca
            r16 = r34
            goto L1cc
        L1ca:
            r16 = 0
        L1cc:
            if (r11 == 0) goto L1d0
            java.lang.String r12 = "#00000000"
        L1d0:
            if (r40 == 0) goto L1d3
            goto L1d5
        L1d3:
            r31 = 0
        L1d5:
            if (r32 == 0) goto L1e3
            if (r13 == 0) goto L1df
            r37 = 536870912(0x20000000, double:2.65249474E-315)
        L1dc:
            long r2 = r2 | r37
            goto L1e3
        L1df:
            r37 = 268435456(0x10000000, double:1.32624737E-315)
            goto L1dc
        L1e3:
            long r37 = r2 & r22
            int r11 = (r37 > r17 ? 1 : (r37 == r17 ? 0 : -1))
            if (r11 == 0) goto L1f5
            if (r16 == 0) goto L1f1
            r37 = 8388608(0x800000, double:4.144523E-317)
        L1ee:
            long r2 = r2 | r37
            goto L1f5
        L1f1:
            r37 = 4194304(0x400000, double:2.0722615E-317)
            goto L1ee
        L1f5:
            long r37 = r2 & r22
            int r11 = (r37 > r17 ? 1 : (r37 == r17 ? 0 : -1))
            if (r11 == 0) goto L207
            if (r31 == 0) goto L203
            r37 = 524288(0x80000, double:2.590327E-318)
        L200:
            long r2 = r2 | r37
            goto L207
        L203:
            r37 = 262144(0x40000, double:1.295163E-318)
            goto L200
        L207:
            if (r13 == 0) goto L20b
            r11 = 0
            goto L20d
        L20b:
            r11 = 8
        L20d:
            if (r16 == 0) goto L211
            r13 = 0
            goto L213
        L211:
            r13 = 8
        L213:
            if (r31 == 0) goto L218
            r16 = 0
            goto L21a
        L218:
            r16 = 8
        L21a:
            r49 = r16
            goto L225
        L21d:
            r10 = r19
            r12 = r10
            r15 = r12
            r11 = 0
            r13 = 0
            r49 = 0
        L225:
            long r29 = r2 & r29
            int r16 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r16 == 0) goto L232
            if (r7 == 0) goto L232
            boolean r16 = r7.isEmpty()
            goto L234
        L232:
            r16 = 0
        L234:
            long r27 = r2 & r27
            int r27 = (r27 > r17 ? 1 : (r27 == r17 ? 0 : -1))
            if (r27 == 0) goto L25b
            if (r7 == 0) goto L241
            int r7 = r7.size()
            goto L242
        L241:
            r7 = 0
        L242:
            if (r7 < r4) goto L246
            r4 = 1
            goto L247
        L246:
            r4 = 0
        L247:
            if (r27 == 0) goto L253
            if (r4 == 0) goto L250
            r27 = 128(0x80, double:6.3E-322)
        L24d:
            long r2 = r2 | r27
            goto L253
        L250:
            r27 = 64
            goto L24d
        L253:
            if (r4 == 0) goto L258
            r26 = 4
            goto L25d
        L258:
            r26 = 8
            goto L25d
        L25b:
            r26 = 0
        L25d:
            long r27 = r2 & r22
            int r4 = (r27 > r17 ? 1 : (r27 == r17 ? 0 : -1))
            if (r4 == 0) goto L288
            if (r34 == 0) goto L266
            goto L268
        L266:
            r26 = 0
        L268:
            if (r24 == 0) goto L26c
            r16 = 1
        L26c:
            if (r4 == 0) goto L27c
            if (r16 == 0) goto L278
            r24 = 2147483648(0x80000000, double:1.0609978955E-314)
        L275:
            long r2 = r2 | r24
            goto L27c
        L278:
            r24 = 1073741824(0x40000000, double:5.304989477E-315)
            goto L275
        L27c:
            if (r16 == 0) goto L281
            r20 = 8
            goto L283
        L281:
            r20 = 0
        L283:
            r7 = r20
            r4 = r26
            goto L28a
        L288:
            r4 = 0
            r7 = 0
        L28a:
            long r20 = r2 & r22
            int r16 = (r20 > r17 ? 1 : (r20 == r17 ? 0 : -1))
            if (r16 == 0) goto L339
            r16 = r0
            com.apple.android.music.common.CustomImageView r0 = r1.f71027X
            r20 = r2
            r2 = r48
            r0.setVisibility(r2)
            com.apple.android.music.common.CustomImageView r0 = r1.f71027X
            r0.setBackgroundColor(r15)
            androidx.databinding.f r0 = r1.f30570k
            r37 = r0
            q8.w0 r37 = (p338q8.InterfaceC6171w0) r37
            com.apple.android.music.common.CustomImageView r0 = r1.f71027X
            j7.a r40 = p199j7.a.SQUARE_CENTER_CROP
            com.apple.android.music.i0 r38 = com.apple.android.music.EnumC3607i0.CIRCLE
            r42 = 0
            r45 = 0
            r43 = r40
            r40 = 0
            r41 = 0
            r46 = 37
            r47 = 0
            r44 = r38
            r38 = r0
            p338q8.G0.n(r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47)
            r38 = r44
            com.apple.android.music.common.CustomImageView r0 = r1.f71028Y
            r0.setVisibility(r4)
            com.apple.android.music.common.CustomImageView r0 = r1.f71028Y
            r0.setBackgroundColor(r12)
            androidx.databinding.f r0 = r1.f30570k
            r34 = r0
            q8.w0 r34 = (p338q8.InterfaceC6171w0) r34
            com.apple.android.music.common.CustomImageView r0 = r1.f71028Y
            r39 = 0
            r42 = 0
            r37 = 0
            r41 = r38
            r38 = 0
            r40 = r43
            r43 = 37
            r44 = 0
            r35 = r0
            p338q8.G0.n(r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44)
            r43 = r40
            r38 = r41
            com.apple.android.music.common.CustomImageView r0 = r1.f71029Z
            r0.setVisibility(r14)
            com.apple.android.music.common.CustomImageView r0 = r1.f71029Z
            r0.setBackgroundColor(r10)
            androidx.databinding.f r0 = r1.f30570k
            r31 = r0
            q8.w0 r31 = (p338q8.InterfaceC6171w0) r31
            com.apple.android.music.common.CustomImageView r0 = r1.f71029Z
            r36 = 0
            r39 = 0
            r34 = 0
            r35 = 0
            r40 = 37
            r41 = 0
            r32 = r0
            r37 = r43
            p338q8.G0.n(r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41)
            com.apple.android.music.common.views.Monogram r0 = r1.f71030a0
            r0.setVisibility(r11)
            com.apple.android.music.common.views.Monogram r0 = r1.f71030a0
            r0.setUserName(r9)
            com.apple.android.music.common.views.Monogram r0 = r1.f71031b0
            r0.setVisibility(r13)
            com.apple.android.music.common.views.Monogram r0 = r1.f71031b0
            r0.setUserName(r8)
            com.apple.android.music.common.views.Monogram r0 = r1.f71032c0
            r2 = r49
            r0.setVisibility(r2)
            com.apple.android.music.common.views.Monogram r0 = r1.f71032c0
            r0.setUserName(r5)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f71033d0
            r0.setVisibility(r7)
            goto L33d
        L339:
            r16 = r0
            r20 = r2
        L33d:
            r2 = 8
            long r2 = r20 & r2
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L3ab
            com.apple.android.music.common.CustomImageView r0 = r1.f71028Y
            android.content.res.Resources r2 = r0.getResources()
            r3 = 2131166639(0x7f0705af, float:1.794753E38)
            float r2 = r2.getDimension(r3)
            com.apple.android.music.common.CustomImageView r4 = r1.f71028Y
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131166640(0x7f0705b0, float:1.7947531E38)
            float r4 = r4.getDimension(r5)
            float r2 = r2 - r4
            p338q8.I8.y(r0, r2)
            com.apple.android.music.common.CustomImageView r0 = r1.f71029Z
            android.content.res.Resources r2 = r0.getResources()
            float r2 = r2.getDimension(r3)
            com.apple.android.music.common.CustomImageView r4 = r1.f71029Z
            android.content.res.Resources r4 = r4.getResources()
            float r4 = r4.getDimension(r5)
            float r2 = r2 - r4
            p338q8.I8.y(r0, r2)
            com.apple.android.music.common.views.Monogram r0 = r1.f71031b0
            android.content.res.Resources r2 = r0.getResources()
            float r2 = r2.getDimension(r3)
            com.apple.android.music.common.views.Monogram r4 = r1.f71031b0
            android.content.res.Resources r4 = r4.getResources()
            float r4 = r4.getDimension(r5)
            float r2 = r2 - r4
            p338q8.I8.y(r0, r2)
            com.apple.android.music.common.views.Monogram r0 = r1.f71032c0
            android.content.res.Resources r2 = r0.getResources()
            float r2 = r2.getDimension(r3)
            com.apple.android.music.common.views.Monogram r3 = r1.f71032c0
            android.content.res.Resources r3 = r3.getResources()
            float r3 = r3.getDimension(r5)
            float r2 = r2 - r3
            p338q8.I8.y(r0, r2)
        L3ab:
            r2 = 9
            long r2 = r20 & r2
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L3d4
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f71033d0
            java.lang.String r2 = "view"
            kotlin.jvm.internal.l.g(r0, r2)
            if (r16 == 0) goto L3d4
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            boolean r3 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r3 == 0) goto L3c7
            androidx.constraintlayout.widget.ConstraintLayout$b r2 = (androidx.constraintlayout.widget.ConstraintLayout.b) r2
            goto L3c9
        L3c7:
            r2 = r19
        L3c9:
            if (r2 == 0) goto L3d4
            int r3 = r16.intValue()
            r2.f30242k = r3
            r0.setLayoutParams(r2)
        L3d4:
            r2 = 10
            long r2 = r20 & r2
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L3fe
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f71033d0
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.g(r0, r1)
            if (r6 == 0) goto L3fe
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            boolean r2 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r2 == 0) goto L3f1
            r19 = r1
            androidx.constraintlayout.widget.ConstraintLayout$b r19 = (androidx.constraintlayout.widget.ConstraintLayout.b) r19
        L3f1:
            r1 = r19
            if (r1 == 0) goto L3fe
            int r2 = r6.intValue()
            r1.l = r2
            r0.setLayoutParams(r1)
        L3fe:
            return
        L3ff:
            r0 = move-exception
            monitor-exit(r52)     // Catch: java.lang.Throwable -> L3ff
            throw r0
    }

    @Override // p338q8.Rd
    public final void o0(java.lang.Integer r5) {
            r4 = this;
            r4.f71036g0 = r5
            monitor-enter(r4)
            long r0 = r4.f71119h0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71119h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 89
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Rd
    public final void p0(java.lang.Integer r5) {
            r4 = this;
            r4.f71035f0 = r5
            monitor-enter(r4)
            long r0 = r4.f71119h0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f71119h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 90
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Rd
    public final void q0(java.util.List<p020ai.u<java.lang.String, java.lang.String, java.lang.String>> r5) {
            r4 = this;
            r4.f71034e0 = r5
            monitor-enter(r4)
            long r0 = r4.f71119h0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71119h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 339(0x153, float:4.75E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71119h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8
            r2.f71119h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
