package p338q8;

/* JADX INFO: renamed from: q8.j7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5958j7 extends p338q8.AbstractC5942i7 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72715l0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72716k0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5958j7.f72715l0 = r0
            r1 = 2131363456(0x7f0a0680, float:1.8346721E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362612(0x7f0a0334, float:1.834501E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 255(0xff, float:3.57E-43)
            if (r1 != r5) goto L1c
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f72598e0 = r6
            monitor-enter(r4)
            long r5 = r4.f72716k0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f72716k0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 459(0x1cb, float:6.43E-43)
            if (r1 != r5) goto L26
            java.lang.String r6 = (java.lang.String) r6
            r4.p0(r6)
            return r0
        L26:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L41
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f72603j0 = r6
            monitor-enter(r4)
            long r5 = r4.f72716k0     // Catch: java.lang.Throwable -> L3e
            r2 = 4
            long r5 = r5 | r2
            r4.f72716k0 = r5     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            throw r5
        L41:
            r1 = 341(0x155, float:4.78E-43)
            if (r1 != r5) goto L4b
            java.lang.String r6 = (java.lang.String) r6
            r4.o0(r6)
            return r0
        L4b:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L55
            java.lang.String r6 = (java.lang.String) r6
            r4.setTitle(r6)
            return r0
        L55:
            r1 = 401(0x191, float:5.62E-43)
            if (r1 != r5) goto L70
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f72602i0 = r6
            monitor-enter(r4)
            long r5 = r4.f72716k0     // Catch: java.lang.Throwable -> L6d
            r2 = 32
            long r5 = r5 | r2
            r4.f72716k0 = r5     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6d
            throw r5
        L70:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r29 = this;
            r1 = r29
            monitor-enter(r29)
            long r2 = r1.f72716k0     // Catch: java.lang.Throwable -> L17d
            r4 = 0
            r1.f72716k0 = r4     // Catch: java.lang.Throwable -> L17d
            monitor-exit(r29)     // Catch: java.lang.Throwable -> L17d
            java.lang.Boolean r0 = r1.f72598e0
            java.lang.String r6 = r1.f72599f0
            java.lang.Integer r15 = r1.f72603j0
            java.lang.String r9 = r1.f72601h0
            java.lang.String r7 = r1.f72600g0
            java.lang.Boolean r8 = r1.f72602i0
            r18 = 65
            long r10 = r2 & r18
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 8
            r12 = 0
            if (r10 == 0) goto L34
            boolean r0 = androidx.databinding.ViewDataBinding.f0(r0)
            if (r10 == 0) goto L30
            if (r0 == 0) goto L2d
            r13 = 256(0x100, double:1.265E-321)
        L2b:
            long r2 = r2 | r13
            goto L30
        L2d:
            r13 = 128(0x80, double:6.3E-322)
            goto L2b
        L30:
            if (r0 == 0) goto L34
            r0 = r11
            goto L35
        L34:
            r0 = r12
        L35:
            r13 = 78
            long r13 = r13 & r2
            int r10 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 1052672(0x101000, double:5.20089E-318)
            r16 = 74
            r20 = 1
            if (r10 == 0) goto L5c
            long r21 = r2 & r16
            int r10 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r10 == 0) goto L5c
            if (r9 != 0) goto L4e
            r21 = r20
            goto L50
        L4e:
            r21 = r12
        L50:
            if (r10 == 0) goto L5e
            if (r21 == 0) goto L56
            long r2 = r2 | r13
            goto L5e
        L56:
            r22 = 526336(0x80800, double:2.600445E-318)
            long r2 = r2 | r22
            goto L5e
        L5c:
            r21 = r12
        L5e:
            r22 = 96
            long r24 = r2 & r22
            int r10 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            r24 = 0
            if (r10 == 0) goto La3
            boolean r8 = androidx.databinding.ViewDataBinding.f0(r8)
            if (r10 == 0) goto L7a
            if (r8 == 0) goto L76
            r25 = 66560(0x10400, double:3.2885E-319)
        L73:
            long r2 = r2 | r25
            goto L7a
        L76:
            r25 = 33280(0x8200, double:1.64425E-319)
            goto L73
        L7a:
            if (r8 == 0) goto L81
            r25 = r4
            r4 = r24
            goto L90
        L81:
            android.widget.LinearLayout r10 = r1.f72593Z
            android.content.res.Resources r10 = r10.getResources()
            r25 = r4
            r4 = 2131165676(0x7f0701ec, float:1.7945576E38)
            float r4 = r10.getDimension(r4)
        L90:
            if (r8 == 0) goto L93
            goto La0
        L93:
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72595b0
            android.content.res.Resources r5 = r5.getResources()
            r8 = 2131165675(0x7f0701eb, float:1.7945574E38)
            float r24 = r5.getDimension(r8)
        La0:
            r5 = r24
            goto La8
        La3:
            r25 = r4
            r4 = r24
            r5 = r4
        La8:
            long r13 = r13 & r2
            int r8 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r8 == 0) goto Lec
            r13 = 1048576(0x100000, double:5.180654E-318)
            long r13 = r13 & r2
            int r8 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r8 == 0) goto Lcd
            if (r6 != 0) goto Lba
            r10 = r20
            goto Lbb
        Lba:
            r10 = r12
        Lbb:
            if (r8 == 0) goto Lc8
            if (r10 == 0) goto Lc4
            r13 = 262144(0x40000, double:1.295163E-318)
        Lc2:
            long r2 = r2 | r13
            goto Lc8
        Lc4:
            r13 = 131072(0x20000, double:6.4758E-319)
            goto Lc2
        Lc8:
            if (r10 == 0) goto Lcb
            goto Lcd
        Lcb:
            r8 = r11
            goto Lce
        Lcd:
            r8 = r12
        Lce:
            r13 = 4096(0x1000, double:2.0237E-320)
            long r13 = r13 & r2
            int r10 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r10 == 0) goto Lea
            if (r6 == 0) goto Ld8
            goto Lda
        Ld8:
            r20 = r12
        Lda:
            if (r10 == 0) goto Le5
            if (r20 == 0) goto Le2
            r13 = 16384(0x4000, double:8.095E-320)
        Le0:
            long r2 = r2 | r13
            goto Le5
        Le2:
            r13 = 8192(0x2000, double:4.0474E-320)
            goto Le0
        Le5:
            if (r20 == 0) goto Le8
            goto Lea
        Le8:
            r10 = r11
            goto Lee
        Lea:
            r10 = r12
            goto Lee
        Lec:
            r8 = r12
            r10 = r8
        Lee:
            long r13 = r2 & r16
            int r13 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r13 == 0) goto Lfb
            if (r21 == 0) goto Lf7
            r11 = r10
        Lf7:
            if (r21 == 0) goto Lfc
            r12 = r8
            goto Lfc
        Lfb:
            r11 = r12
        Lfc:
            if (r13 == 0) goto L108
            com.apple.android.music.common.CustomImageView r8 = r1.f72592Y
            r8.setVisibility(r12)
            com.apple.android.music.common.views.Monogram r8 = r1.f72594a0
            r8.setVisibility(r11)
        L108:
            r10 = 76
            long r10 = r10 & r2
            int r8 = (r10 > r25 ? 1 : (r10 == r25 ? 0 : -1))
            if (r8 == 0) goto L130
            androidx.databinding.f r8 = r1.f30570k
            q8.w0 r8 = (p338q8.InterfaceC6171w0) r8
            r10 = r7
            r7 = r8
            com.apple.android.music.common.CustomImageView r8 = r1.f72592Y
            j7.a r13 = p199j7.a.SQUARE_CENTER_CROP
            com.apple.android.music.i0 r14 = com.apple.android.music.EnumC3607i0.CIRCLE
            r11 = 0
            r12 = 0
            r16 = r10
            r10 = 0
            r17 = r16
            r16 = 37
            r20 = r17
            r17 = 0
            r27 = r2
            r2 = r20
            p338q8.G0.n(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L133
        L130:
            r27 = r2
            r2 = r7
        L133:
            long r7 = r27 & r22
            int r3 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r3 == 0) goto L14d
            android.widget.LinearLayout r3 = r1.f72593Z
            p338q8.I8.z(r3, r4)
            android.widget.LinearLayout r3 = r1.f72593Z
            p338q8.I8.y(r3, r4)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72595b0
            p338q8.I8.z(r3, r5)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72595b0
            p338q8.I8.y(r3, r5)
        L14d:
            long r3 = r27 & r18
            int r3 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r3 == 0) goto L15d
            android.widget.LinearLayout r3 = r1.f72593Z
            r3.setVisibility(r0)
            android.widget.LinearLayout r3 = r1.f72596c0
            r3.setVisibility(r0)
        L15d:
            r3 = 66
            long r3 = r27 & r3
            int r0 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r0 == 0) goto L16f
            com.apple.android.music.common.views.Monogram r0 = r1.f72594a0
            r0.setUserName(r6)
            com.apple.android.music.common.views.CustomEditText r0 = r1.f72597d0
            I2.e.a(r0, r6)
        L16f:
            r3 = 80
            long r3 = r27 & r3
            int r0 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r0 == 0) goto L17c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72595b0
            I2.e.a(r0, r2)
        L17c:
            return
        L17d:
            r0 = move-exception
            monitor-exit(r29)     // Catch: java.lang.Throwable -> L17d
            throw r0
    }

    @Override // p338q8.AbstractC5942i7
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f72601h0 = r5
            monitor-enter(r4)
            long r0 = r4.f72716k0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72716k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 341(0x155, float:4.78E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5942i7
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f72599f0 = r5
            monitor-enter(r4)
            long r0 = r4.f72716k0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72716k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 459(0x1cb, float:6.43E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5942i7
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f72600g0 = r5
            monitor-enter(r4)
            long r0 = r4.f72716k0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72716k0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f72716k0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72716k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
