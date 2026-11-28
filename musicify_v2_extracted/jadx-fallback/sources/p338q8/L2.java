package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L2 extends p338q8.K2 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f70411l0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.r0(r6)
            return r1
        Lb:
            r0 = 190(0xbe, float:2.66E-43)
            if (r0 != r5) goto L15
            java.lang.String r6 = (java.lang.String) r6
            r4.setImageUrl(r6)
            return r1
        L15:
            r0 = 154(0x9a, float:2.16E-43)
            if (r0 != r5) goto L23
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.p0(r5)
            return r1
        L23:
            r0 = 68
            if (r0 != r5) goto L2d
            java.lang.String r6 = (java.lang.String) r6
            r4.setCaption(r6)
            return r1
        L2d:
            r0 = 323(0x143, float:4.53E-43)
            if (r0 != r5) goto L37
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.q0(r6)
            return r1
        L37:
            r0 = 28
            if (r0 != r5) goto L41
            com.apple.android.music.i0 r6 = (com.apple.android.music.EnumC3607i0) r6
            r4.o0(r6)
            return r1
        L41:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r5) goto L4b
            java.lang.String r6 = (java.lang.String) r6
            r4.setTitle(r6)
            return r1
        L4b:
            r0 = 188(0xbc, float:2.63E-43)
            if (r0 != r5) goto L66
            android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6
            r4.f70325e0 = r6
            monitor-enter(r4)
            long r5 = r4.f70411l0     // Catch: java.lang.Throwable -> L63
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f70411l0 = r5     // Catch: java.lang.Throwable -> L63
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L63
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L63:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L63
            throw r5
        L66:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r32 = this;
            r1 = r32
            monitor-enter(r32)
            long r2 = r1.f70411l0     // Catch: java.lang.Throwable -> L164
            r4 = 0
            r1.f70411l0 = r4     // Catch: java.lang.Throwable -> L164
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L164
            java.lang.Integer r0 = r1.f70329i0
            java.lang.String r8 = r1.f70324d0
            boolean r6 = r1.f70331k0
            java.lang.String r7 = r1.f70328h0
            java.lang.Integer r14 = r1.f70326f0
            com.apple.android.music.i0 r13 = r1.f70330j0
            java.lang.String r9 = r1.f70327g0
            android.graphics.drawable.Drawable r10 = r1.f70325e0
            r17 = 257(0x101, double:1.27E-321)
            long r11 = r2 & r17
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L3e
            int r0 = androidx.databinding.ViewDataBinding.e0(r0)
            if (r0 != 0) goto L2a
            r0 = 1
            goto L2b
        L2a:
            r0 = 0
        L2b:
            if (r11 == 0) goto L39
            if (r0 == 0) goto L35
            r19 = 262144(0x40000, double:1.295163E-318)
        L32:
            long r2 = r2 | r19
            goto L39
        L35:
            r19 = 131072(0x20000, double:6.4758E-319)
            goto L32
        L39:
            if (r0 == 0) goto L3e
            r0 = 8
            goto L3f
        L3e:
            r0 = 0
        L3f:
            r19 = 260(0x104, double:1.285E-321)
            long r21 = r2 & r19
            int r11 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r11 == 0) goto L6c
            if (r11 == 0) goto L55
            if (r6 == 0) goto L51
            r21 = 81920(0x14000, double:4.0474E-319)
        L4e:
            long r2 = r2 | r21
            goto L55
        L51:
            r21 = 40960(0xa000, double:2.0237E-319)
            goto L4e
        L55:
            r11 = r6 ^ 1
            if (r6 == 0) goto L5c
            r16 = 0
            goto L5e
        L5c:
            r16 = 8
        L5e:
            if (r6 == 0) goto L64
            r6 = 16843534(0x101030e, float:2.369575E-38)
            goto L67
        L64:
            r6 = 17170445(0x106000d, float:2.461195E-38)
        L67:
            r21 = r4
            r4 = r16
            goto L71
        L6c:
            r21 = r4
            r4 = 0
            r6 = 0
            r11 = 0
        L71:
            r23 = 264(0x108, double:1.304E-321)
            long r25 = r2 & r23
            int r5 = (r25 > r21 ? 1 : (r25 == r21 ? 0 : -1))
            r16 = 0
            if (r5 == 0) goto Lbb
            boolean r26 = android.text.TextUtils.isEmpty(r7)
            com.apple.android.music.common.views.CustomTextView r15 = r1.f70318X
            android.content.res.Resources r15 = r15.getResources()
            r12 = 2132017740(0x7f14024c, float:1.9673767E38)
            r28 = r2
            java.lang.Object[] r2 = new java.lang.Object[]{r7}
            java.lang.String r2 = r15.getString(r12, r2)
            if (r5 == 0) goto L9e
            if (r26 == 0) goto L9b
            r30 = 5120(0x1400, double:2.5296E-320)
        L98:
            long r28 = r28 | r30
            goto L9e
        L9b:
            r30 = 2560(0xa00, double:1.265E-320)
            goto L98
        L9e:
            if (r26 == 0) goto La3
            r12 = 8
            goto La4
        La3:
            r12 = 0
        La4:
            if (r26 == 0) goto Lb4
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70319Y
            android.content.res.Resources r3 = r3.getResources()
            r5 = 2131165684(0x7f0701f4, float:1.7945592E38)
            float r3 = r3.getDimension(r5)
            goto Lb5
        Lb4:
            r3 = 0
        Lb5:
            r5 = r2
            r15 = r12
            r12 = r3
            r2 = r28
            goto Lc1
        Lbb:
            r28 = r2
            r5 = r16
            r12 = 0
            r15 = 0
        Lc1:
            r25 = 320(0x140, double:1.58E-321)
            long r25 = r2 & r25
            int r25 = (r25 > r21 ? 1 : (r25 == r21 ? 0 : -1))
            r26 = r2
            if (r25 == 0) goto Le1
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70319Y
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2132017741(0x7f14024d, float:1.9673769E38)
            r28 = r8
            java.lang.Object[] r8 = new java.lang.Object[]{r9}
            java.lang.String r16 = r2.getString(r3, r8)
        Lde:
            r2 = r16
            goto Le4
        Le1:
            r28 = r8
            goto Lde
        Le4:
            r29 = 384(0x180, double:1.897E-321)
            long r29 = r26 & r29
            int r3 = (r29 > r21 ? 1 : (r29 == r21 ? 0 : -1))
            long r23 = r26 & r23
            int r8 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            r16 = r3
            r3 = 4
            if (r8 == 0) goto L10c
            int r8 = androidx.databinding.ViewDataBinding.f30553L
            if (r8 < r3) goto Lfc
            com.apple.android.music.common.views.CustomTextView r8 = r1.f70318X
            r8.setContentDescription(r5)
        Lfc:
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70318X
            I2.e.a(r5, r7)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70318X
            r5.setVisibility(r15)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70319Y
            r7 = 0
            p338q8.G0.A(r5, r7, r12)
        L10c:
            if (r25 == 0) goto L11c
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            if (r5 < r3) goto L117
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70319Y
            r3.setContentDescription(r2)
        L117:
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70319Y
            I2.e.a(r2, r9)
        L11c:
            if (r16 == 0) goto L123
            com.apple.android.music.common.CustomImageView r2 = r1.f70320Z
            r2.setImageDrawable(r10)
        L123:
            long r2 = r26 & r19
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto L13d
            com.apple.android.music.common.CustomImageView r2 = r1.f70320Z
            r2.setSuppressClickState(r11)
            android.widget.ImageView r2 = r1.f70321a0
            r2.setVisibility(r4)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f70322b0
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            r3.<init>(r6)
            r2.setBackground(r3)
        L13d:
            r2 = 306(0x132, double:1.51E-321)
            long r2 = r26 & r2
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto L158
            androidx.databinding.f r2 = r1.f30570k
            r6 = r2
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f70320Z
            r11 = 0
            r12 = 0
            r9 = 0
            r10 = 0
            r15 = 0
            r16 = 0
            r8 = r28
            p338q8.G0.n(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L158:
            long r2 = r26 & r17
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto L163
            android.view.View r1 = r1.f70323c0
            r1.setVisibility(r0)
        L163:
            return
        L164:
            r0 = move-exception
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L164
            throw r0
    }

    @Override // p338q8.K2
    public final void o0(com.apple.android.music.EnumC3607i0 r5) {
            r4 = this;
            r4.f70330j0 = r5
            monitor-enter(r4)
            long r0 = r4.f70411l0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f70411l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 28
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.K2
    public final void p0(boolean r5) {
            r4 = this;
            r4.f70331k0 = r5
            monitor-enter(r4)
            long r0 = r4.f70411l0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f70411l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 154(0x9a, float:2.16E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.K2
    public final void q0(java.lang.Integer r5) {
            r4 = this;
            r4.f70326f0 = r5
            monitor-enter(r4)
            long r0 = r4.f70411l0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f70411l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 323(0x143, float:4.53E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.K2
    public final void r0(java.lang.Integer r5) {
            r4 = this;
            r4.f70329i0 = r5
            monitor-enter(r4)
            long r0 = r4.f70411l0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f70411l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 336(0x150, float:4.71E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.K2
    public final void setCaption(java.lang.String r5) {
            r4 = this;
            r4.f70328h0 = r5
            monitor-enter(r4)
            long r0 = r4.f70411l0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70411l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 68
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.K2
    public final void setImageUrl(java.lang.String r5) {
            r4 = this;
            r4.f70324d0 = r5
            monitor-enter(r4)
            long r0 = r4.f70411l0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70411l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 190(0xbe, float:2.66E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.K2
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f70327g0 = r5
            monitor-enter(r4)
            long r0 = r4.f70411l0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f70411l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 441(0x1b9, float:6.18E-43)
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
            long r0 = r4.f70411l0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70411l0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
