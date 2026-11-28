package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Nb extends p338q8.Mb {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f70660h0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 181(0xb5, float:2.54E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Float r4 = (java.lang.Float) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 349(0x15d, float:4.89E-43)
            if (r0 != r3) goto L15
            java.lang.String r4 = (java.lang.String) r4
            r2.s0(r4)
            return r1
        L15:
            r0 = 347(0x15b, float:4.86E-43)
            if (r0 != r3) goto L1f
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r1
        L1f:
            r0 = 346(0x15a, float:4.85E-43)
            if (r0 != r3) goto L29
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.p0(r4)
            return r1
        L29:
            r0 = 348(0x15c, float:4.88E-43)
            if (r0 != r3) goto L33
            java.lang.String r4 = (java.lang.String) r4
            r2.r0(r4)
            return r1
        L33:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r51 = this;
            r1 = r51
            monitor-enter(r51)
            long r2 = r1.f70660h0     // Catch: java.lang.Throwable -> L27d
            r4 = 0
            r1.f70660h0 = r4     // Catch: java.lang.Throwable -> L27d
            monitor-exit(r51)     // Catch: java.lang.Throwable -> L27d
            java.lang.Float r0 = r1.f70574g0
            java.lang.String r6 = r1.f70570c0
            java.lang.String r7 = r1.f70572e0
            java.lang.CharSequence r8 = r1.f70573f0
            java.lang.String r9 = r1.f70571d0
            r10 = 33
            long r12 = r2 & r10
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 1
            r14 = 0
            if (r12 == 0) goto L2f
            if (r0 != 0) goto L22
            r15 = r13
            goto L23
        L22:
            r15 = r14
        L23:
            if (r12 == 0) goto L30
            if (r15 == 0) goto L2c
            r16 = 2048(0x800, double:1.012E-320)
        L29:
            long r2 = r2 | r16
            goto L30
        L2c:
            r16 = 1024(0x400, double:5.06E-321)
            goto L29
        L2f:
            r15 = r14
        L30:
            r16 = 50
            long r18 = r2 & r16
            int r12 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 131072(0x20000, double:6.4758E-319)
            r20 = 34
            r22 = 8
            if (r12 == 0) goto La7
            boolean r23 = android.text.TextUtils.isEmpty(r6)
            if (r12 == 0) goto L4f
            if (r23 == 0) goto L4a
            long r2 = r2 | r18
            goto L4f
        L4a:
            r24 = 65536(0x10000, double:3.2379E-319)
            long r2 = r2 | r24
        L4f:
            long r24 = r2 & r20
            int r12 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            if (r12 == 0) goto L61
            if (r23 == 0) goto L5d
            r24 = 8388608(0x800000, double:4.144523E-317)
        L5a:
            long r2 = r2 | r24
            goto L61
        L5d:
            r24 = 4194304(0x400000, double:2.0722615E-317)
            goto L5a
        L61:
            long r24 = r2 & r20
            int r12 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            if (r12 == 0) goto L6c
            if (r23 == 0) goto L6c
            r24 = r22
            goto L6e
        L6c:
            r24 = r14
        L6e:
            if (r12 == 0) goto La1
            if (r6 != 0) goto L75
            r25 = r13
            goto L77
        L75:
            r25 = r14
        L77:
            if (r12 == 0) goto L85
            if (r25 == 0) goto L81
            r26 = 536871424(0x20000200, double:2.65249727E-315)
        L7e:
            long r2 = r2 | r26
            goto L85
        L81:
            r26 = 268435712(0x10000100, double:1.326248634E-315)
            goto L7e
        L85:
            if (r25 == 0) goto L93
            com.apple.android.music.common.views.ExpandCollapseTextView r12 = r1.f70568a0
            r26 = r4
            r4 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r4 = androidx.databinding.ViewDataBinding.p(r12, r4)
            goto L9e
        L93:
            r26 = r4
            com.apple.android.music.common.views.ExpandCollapseTextView r4 = r1.f70568a0
            r5 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r5)
        L9e:
            r5 = r24
            goto Laf
        La1:
            r26 = r4
            r4 = r14
            r25 = r4
            goto L9e
        La7:
            r26 = r4
            r4 = r14
            r5 = r4
            r23 = r5
            r25 = r23
        Laf:
            r28 = 36
            long r30 = r2 & r28
            int r12 = (r30 > r26 ? 1 : (r30 == r26 ? 0 : -1))
            if (r12 == 0) goto Le8
            if (r7 != 0) goto Lbc
            r24 = r13
            goto Lbe
        Lbc:
            r24 = r14
        Lbe:
            boolean r30 = android.text.TextUtils.isEmpty(r7)
            if (r12 == 0) goto Lcf
            if (r24 == 0) goto Lcc
            r31 = 32768(0x8000, double:1.61895E-319)
        Lc9:
            long r2 = r2 | r31
            goto Lcf
        Lcc:
            r31 = 16384(0x4000, double:8.095E-320)
            goto Lc9
        Lcf:
            long r31 = r2 & r28
            int r12 = (r31 > r26 ? 1 : (r31 == r26 ? 0 : -1))
            if (r12 == 0) goto Le1
            if (r30 == 0) goto Ldd
            r31 = 33554432(0x2000000, double:1.6578092E-316)
        Lda:
            long r2 = r2 | r31
            goto Le1
        Ldd:
            r31 = 16777216(0x1000000, double:8.289046E-317)
            goto Lda
        Le1:
            if (r30 == 0) goto Le6
            r12 = r22
            goto Leb
        Le6:
            r12 = r14
            goto Leb
        Le8:
            r12 = r14
            r24 = r12
        Leb:
            r30 = 40
            long r32 = r2 & r30
            int r32 = (r32 > r26 ? 1 : (r32 == r26 ? 0 : -1))
            r33 = 262144(0x40000, double:1.295163E-318)
            r35 = 524288(0x80000, double:2.590327E-318)
            if (r32 == 0) goto L112
            boolean r37 = android.text.TextUtils.isEmpty(r8)
            if (r32 == 0) goto L106
            if (r37 == 0) goto L104
            long r2 = r2 | r35
            goto L106
        L104:
            long r2 = r2 | r33
        L106:
            if (r37 == 0) goto L10b
            r32 = r22
            goto L10d
        L10b:
            r32 = r14
        L10d:
            r37 = r10
            r10 = r32
            goto L115
        L112:
            r37 = r10
            r10 = r14
        L115:
            r39 = 56
            long r41 = r2 & r39
            int r11 = (r41 > r26 ? 1 : (r41 == r26 ? 0 : -1))
            r41 = 128(0x80, double:6.3E-322)
            r43 = 48
            r45 = 64
            if (r11 == 0) goto L14e
            boolean r32 = android.text.TextUtils.isEmpty(r9)
            if (r11 == 0) goto L130
            if (r32 == 0) goto L12e
            long r2 = r2 | r41
            goto L130
        L12e:
            long r2 = r2 | r45
        L130:
            long r47 = r2 & r43
            int r11 = (r47 > r26 ? 1 : (r47 == r26 ? 0 : -1))
            if (r11 == 0) goto L14b
            if (r9 != 0) goto L13b
            r47 = r13
            goto L13d
        L13b:
            r47 = r14
        L13d:
            if (r11 == 0) goto L152
            if (r47 == 0) goto L147
            r48 = 134217728(0x8000000, double:6.63123685E-316)
        L144:
            long r2 = r2 | r48
            goto L152
        L147:
            r48 = 67108864(0x4000000, double:3.3156184E-316)
            goto L144
        L14b:
            r47 = r14
            goto L152
        L14e:
            r32 = r14
            r47 = r32
        L152:
            long r48 = r2 & r20
            int r11 = (r48 > r26 ? 1 : (r48 == r26 ? 0 : -1))
            r48 = 0
            if (r11 == 0) goto L163
            if (r25 == 0) goto L15e
            java.lang.String r6 = ""
        L15e:
            android.text.Spanned r6 = android.text.Html.fromHtml(r6)
            goto L165
        L163:
            r6 = r48
        L165:
            long r49 = r2 & r37
            int r11 = (r49 > r26 ? 1 : (r49 == r26 ? 0 : -1))
            if (r11 == 0) goto L180
            if (r15 == 0) goto L17b
            com.google.android.material.card.MaterialCardView r0 = r1.f70565X
            android.content.res.Resources r0 = r0.getResources()
            r11 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r0 = r0.getDimension(r11)
            goto L181
        L17b:
            float r0 = r0.floatValue()
            goto L181
        L180:
            r0 = 0
        L181:
            long r49 = r2 & r28
            int r11 = (r49 > r26 ? 1 : (r49 == r26 ? 0 : -1))
            if (r11 == 0) goto L190
            if (r24 == 0) goto L18b
            java.lang.String r7 = ""
        L18b:
            android.text.Spanned r7 = android.text.Html.fromHtml(r7)
            goto L192
        L190:
            r7 = r48
        L192:
            r24 = 67239936(0x4020000, double:3.32209424E-316)
            long r24 = r2 & r24
            int r11 = (r24 > r26 ? 1 : (r24 == r26 ? 0 : -1))
            if (r11 == 0) goto L1b2
            long r18 = r2 & r18
            int r11 = (r18 > r26 ? 1 : (r18 == r26 ? 0 : -1))
            if (r11 == 0) goto L1b2
            boolean r32 = android.text.TextUtils.isEmpty(r9)
            long r18 = r2 & r39
            int r11 = (r18 > r26 ? 1 : (r18 == r26 ? 0 : -1))
            if (r11 == 0) goto L1b2
            if (r32 == 0) goto L1b0
            long r2 = r2 | r41
            goto L1b2
        L1b0:
            long r2 = r2 | r45
        L1b2:
            long r18 = r2 & r16
            int r11 = (r18 > r26 ? 1 : (r18 == r26 ? 0 : -1))
            if (r11 == 0) goto L1d1
            if (r23 == 0) goto L1bd
            r15 = r32
            goto L1be
        L1bd:
            r15 = r14
        L1be:
            if (r11 == 0) goto L1cc
            if (r15 == 0) goto L1c8
            r18 = 2097152(0x200000, double:1.036131E-317)
        L1c5:
            long r2 = r2 | r18
            goto L1cc
        L1c8:
            r18 = 1048576(0x100000, double:5.180654E-318)
            goto L1c5
        L1cc:
            if (r15 == 0) goto L1d1
            r11 = r22
            goto L1d2
        L1d1:
            r11 = r14
        L1d2:
            long r18 = r2 & r43
            int r15 = (r18 > r26 ? 1 : (r18 == r26 ? 0 : -1))
            if (r15 == 0) goto L1e0
            if (r47 == 0) goto L1dc
            java.lang.String r9 = ""
        L1dc:
            android.text.Spanned r48 = android.text.Html.fromHtml(r9)
        L1e0:
            r9 = r48
            long r18 = r2 & r45
            int r15 = (r18 > r26 ? 1 : (r18 == r26 ? 0 : -1))
            if (r15 == 0) goto L1fb
            boolean r15 = android.text.TextUtils.isEmpty(r8)
            long r18 = r2 & r30
            int r18 = (r18 > r26 ? 1 : (r18 == r26 ? 0 : -1))
            if (r18 == 0) goto L1f9
            if (r15 == 0) goto L1f7
            long r2 = r2 | r35
            goto L1f9
        L1f7:
            long r2 = r2 | r33
        L1f9:
            r15 = r15 ^ r13
            goto L1fc
        L1fb:
            r15 = r14
        L1fc:
            long r18 = r2 & r39
            int r18 = (r18 > r26 ? 1 : (r18 == r26 ? 0 : -1))
            if (r18 == 0) goto L216
            if (r32 == 0) goto L205
            goto L206
        L205:
            r13 = r15
        L206:
            if (r18 == 0) goto L212
            if (r13 == 0) goto L20f
            r18 = 8192(0x2000, double:4.0474E-320)
        L20c:
            long r2 = r2 | r18
            goto L212
        L20f:
            r18 = 4096(0x1000, double:2.0237E-320)
            goto L20c
        L212:
            if (r13 == 0) goto L216
            r14 = r22
        L216:
            long r18 = r2 & r37
            int r13 = (r18 > r26 ? 1 : (r18 == r26 ? 0 : -1))
            if (r13 == 0) goto L226
            com.google.android.material.card.MaterialCardView r13 = r1.f70565X
            p338q8.I8.z(r13, r0)
            com.google.android.material.card.MaterialCardView r13 = r1.f70565X
            p338q8.I8.y(r13, r0)
        L226:
            long r15 = r2 & r16
            int r0 = (r15 > r26 ? 1 : (r15 == r26 ? 0 : -1))
            if (r0 == 0) goto L231
            com.google.android.material.card.MaterialCardView r0 = r1.f70565X
            r0.setVisibility(r11)
        L231:
            long r15 = r2 & r28
            int r0 = (r15 > r26 ? 1 : (r15 == r26 ? 0 : -1))
            if (r0 == 0) goto L241
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70566Y
            I2.e.a(r0, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70566Y
            r0.setVisibility(r12)
        L241:
            long r11 = r2 & r30
            int r0 = (r11 > r26 ? 1 : (r11 == r26 ? 0 : -1))
            if (r0 == 0) goto L251
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70567Z
            I2.e.a(r0, r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70567Z
            r0.setVisibility(r10)
        L251:
            long r7 = r2 & r43
            int r0 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            if (r0 == 0) goto L25c
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r1.f70568a0
            I2.e.a(r0, r9)
        L25c:
            long r7 = r2 & r20
            int r0 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            if (r0 == 0) goto L271
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r1.f70568a0
            r0.setTextColor(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70569b0
            I2.e.a(r0, r6)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70569b0
            r0.setVisibility(r5)
        L271:
            long r2 = r2 & r39
            int r0 = (r2 > r26 ? 1 : (r2 == r26 ? 0 : -1))
            if (r0 == 0) goto L27c
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r1.f70568a0
            r0.setVisibility(r14)
        L27c:
            return
        L27d:
            r0 = move-exception
            monitor-exit(r51)     // Catch: java.lang.Throwable -> L27d
            throw r0
    }

    @Override // p338q8.Mb
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f70574g0 = r5
            monitor-enter(r4)
            long r0 = r4.f70660h0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f70660h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 181(0xb5, float:2.54E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Mb
    public final void p0(java.lang.CharSequence r5) {
            r4 = this;
            r4.f70573f0 = r5
            monitor-enter(r4)
            long r0 = r4.f70660h0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70660h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 346(0x15a, float:4.85E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Mb
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f70572e0 = r5
            monitor-enter(r4)
            long r0 = r4.f70660h0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f70660h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 347(0x15b, float:4.86E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Mb
    public final void r0(java.lang.String r5) {
            r4 = this;
            r4.f70571d0 = r5
            monitor-enter(r4)
            long r0 = r4.f70660h0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f70660h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 348(0x15c, float:4.88E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Mb
    public final void s0(java.lang.String r5) {
            r4 = this;
            r4.f70570c0 = r5
            monitor-enter(r4)
            long r0 = r4.f70660h0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70660h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 349(0x15d, float:4.89E-43)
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
            long r0 = r4.f70660h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70660h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
