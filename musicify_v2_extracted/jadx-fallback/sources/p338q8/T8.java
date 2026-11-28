package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T8 extends p338q8.S8 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71183i0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71184h0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.T8.f71183i0 = r0
            r1 = 2131364018(0x7f0a08b2, float:1.8347861E38)
            r2 = 4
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
            r0 = 318(0x13e, float:4.46E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            java.lang.String r6 = (java.lang.String) r6
            r4.p0(r6)
            return r1
        Lb:
            r0 = 342(0x156, float:4.79E-43)
            if (r0 != r5) goto L26
            java.lang.String r6 = (java.lang.String) r6
            r4.f71096f0 = r6
            monitor-enter(r4)
            long r5 = r4.f71184h0     // Catch: java.lang.Throwable -> L23
            r2 = 2
            long r5 = r5 | r2
            r4.f71184h0 = r5     // Catch: java.lang.Throwable -> L23
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L23:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r5
        L26:
            r0 = 26
            if (r0 != r5) goto L41
            java.lang.String r6 = (java.lang.String) r6
            r4.f71095e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71184h0     // Catch: java.lang.Throwable -> L3e
            r2 = 4
            long r5 = r5 | r2
            r4.f71184h0 = r5     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L3e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            throw r5
        L41:
            r0 = 341(0x155, float:4.78E-43)
            if (r0 != r5) goto L5c
            java.lang.String r6 = (java.lang.String) r6
            r4.f71094d0 = r6
            monitor-enter(r4)
            long r5 = r4.f71184h0     // Catch: java.lang.Throwable -> L59
            r2 = 8
            long r5 = r5 | r2
            r4.f71184h0 = r5     // Catch: java.lang.Throwable -> L59
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L59
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L59:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L59
            throw r5
        L5c:
            r0 = 50
            if (r0 != r5) goto L66
            java.lang.Float r6 = (java.lang.Float) r6
            r4.o0(r6)
            return r1
        L66:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f71184h0     // Catch: java.lang.Throwable -> L1bb
            r4 = 0
            r1.f71184h0 = r4     // Catch: java.lang.Throwable -> L1bb
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L1bb
            java.lang.String r0 = r1.f71093c0
            java.lang.String r6 = r1.f71096f0
            java.lang.String r7 = r1.f71095e0
            java.lang.String r10 = r1.f71094d0
            java.lang.Float r8 = r1.f71097g0
            r11 = 42
            long r13 = r2 & r11
            int r9 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 34
            r15 = 0
            r16 = 0
            if (r9 == 0) goto L88
            boolean r17 = android.text.TextUtils.isEmpty(r6)
            boolean r18 = android.text.TextUtils.isEmpty(r10)
            if (r9 == 0) goto L35
            if (r17 == 0) goto L32
            r19 = 128(0x80, double:6.3E-322)
        L2f:
            long r2 = r2 | r19
            goto L35
        L32:
            r19 = 64
            goto L2f
        L35:
            long r19 = r2 & r11
            int r9 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r9 == 0) goto L45
            if (r18 == 0) goto L42
            r19 = 2048(0x800, double:1.012E-320)
        L3f:
            long r2 = r2 | r19
            goto L45
        L42:
            r19 = 1024(0x400, double:5.06E-321)
            goto L3f
        L45:
            r9 = r17 ^ 1
            long r19 = r2 & r11
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L57
            if (r17 != 0) goto L54
            r19 = 8192(0x2000, double:4.0474E-320)
        L51:
            long r2 = r2 | r19
            goto L57
        L54:
            r19 = 4096(0x1000, double:2.0237E-320)
            goto L51
        L57:
            long r19 = r2 & r13
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L81
            r19 = r4
            com.apple.android.music.common.views.Monogram r4 = r1.f71092b0
            android.content.res.Resources r4 = r4.getResources()
            java.lang.Object[] r5 = new java.lang.Object[]{r6}
            r21 = r11
            r11 = 2132017760(0x7f140260, float:1.9673808E38)
            java.lang.String r4 = r4.getString(r11, r5)
            com.apple.android.music.common.CustomImageView r5 = r1.f71091a0
            android.content.res.Resources r5 = r5.getResources()
            java.lang.Object[] r12 = new java.lang.Object[]{r6}
            java.lang.String r5 = r5.getString(r11, r12)
            goto L94
        L81:
            r19 = r4
            r21 = r11
            r4 = r15
            r5 = r4
            goto L94
        L88:
            r19 = r4
            r21 = r11
            r4 = r15
            r5 = r4
            r9 = r16
            r17 = r9
            r18 = r17
        L94:
            r11 = 48
            long r23 = r2 & r11
            int r23 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            if (r23 == 0) goto Lb1
            if (r8 != 0) goto La1
            r24 = 1
            goto La3
        La1:
            r24 = r16
        La3:
            if (r23 == 0) goto Lb3
            if (r24 == 0) goto Lad
            r25 = 131072(0x20000, double:6.4758E-319)
        Laa:
            long r2 = r2 | r25
            goto Lb3
        Lad:
            r25 = 65536(0x10000, double:3.2379E-319)
            goto Laa
        Lb1:
            r24 = r16
        Lb3:
            long r25 = r2 & r21
            int r23 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r23 == 0) goto Lf8
            if (r17 == 0) goto Lbe
            r17 = r18
            goto Lc0
        Lbe:
            r17 = r16
        Lc0:
            if (r18 == 0) goto Lc3
            goto Lc4
        Lc3:
            r6 = r15
        Lc4:
            if (r9 == 0) goto Lc7
            goto Lc9
        Lc7:
            r18 = r16
        Lc9:
            if (r23 == 0) goto Ld5
            if (r17 == 0) goto Ld2
            r25 = 512(0x200, double:2.53E-321)
        Lcf:
            long r2 = r2 | r25
            goto Ld5
        Ld2:
            r25 = 256(0x100, double:1.265E-321)
            goto Lcf
        Ld5:
            long r25 = r2 & r21
            int r9 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r9 == 0) goto Le6
            if (r18 == 0) goto Le3
            r25 = 32768(0x8000, double:1.61895E-319)
        Le0:
            long r2 = r2 | r25
            goto Le6
        Le3:
            r25 = 16384(0x4000, double:8.095E-320)
            goto Le0
        Le6:
            r9 = 8
            if (r17 == 0) goto Lec
            r15 = r9
            goto Lee
        Lec:
            r15 = r16
        Lee:
            if (r18 == 0) goto Lf1
            goto Lf3
        Lf1:
            r16 = r9
        Lf3:
            r9 = r15
            r15 = r6
            r6 = r16
            goto Lfb
        Lf8:
            r6 = r16
            r9 = r6
        Lfb:
            long r11 = r11 & r2
            int r11 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r11 == 0) goto L115
            if (r24 == 0) goto L110
            androidx.constraintlayout.widget.ConstraintLayout r8 = r1.f71088X
            android.content.res.Resources r8 = r8.getResources()
            r12 = 2131166721(0x7f070601, float:1.7947695E38)
            float r8 = r8.getDimension(r12)
            goto L116
        L110:
            float r8 = r8.floatValue()
            goto L116
        L115:
            r8 = 0
        L116:
            r16 = 32
            long r16 = r2 & r16
            int r12 = (r16 > r19 ? 1 : (r16 == r19 ? 0 : -1))
            if (r12 == 0) goto L141
            androidx.constraintlayout.widget.ConstraintLayout r12 = r1.f71088X
            r16 = r13
            android.content.res.Resources r13 = r12.getResources()
            r14 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r13 = r13.getDimension(r14)
            androidx.constraintlayout.widget.ConstraintLayout r14 = r1.f71088X
            android.content.res.Resources r14 = r14.getResources()
            r23 = r2
            r2 = 2131165592(0x7f070198, float:1.7945405E38)
            float r2 = r14.getDimension(r2)
            float r13 = r13 - r2
            p338q8.G0.y(r12, r13)
            goto L145
        L141:
            r23 = r2
            r16 = r13
        L145:
            if (r11 == 0) goto L157
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f71088X
            android.content.res.Resources r3 = r2.getResources()
            r11 = 2131166722(0x7f070602, float:1.7947697E38)
            float r3 = r3.getDimension(r11)
            p338q8.G0.A(r2, r3, r8)
        L157:
            r2 = 33
            long r2 = r23 & r2
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 == 0) goto L164
            com.apple.android.music.common.views.AutosizeTextView r2 = r1.f71089Y
            I2.e.a(r2, r0)
        L164:
            long r2 = r23 & r16
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L179
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 4
            if (r0 < r2) goto L179
            com.apple.android.music.common.CustomImageView r0 = r1.f71091a0
            r0.setContentDescription(r5)
            com.apple.android.music.common.views.Monogram r0 = r1.f71092b0
            r0.setContentDescription(r4)
        L179:
            long r2 = r23 & r21
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L18e
            com.apple.android.music.common.CustomImageView r0 = r1.f71091a0
            r0.setVisibility(r9)
            com.apple.android.music.common.views.Monogram r0 = r1.f71092b0
            r0.setVisibility(r6)
            com.apple.android.music.common.views.Monogram r0 = r1.f71092b0
            r0.setUserName(r15)
        L18e:
            r2 = 36
            long r2 = r23 & r2
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L19b
            com.apple.android.music.common.CustomImageView r0 = r1.f71091a0
            r0.setBackgroundColor(r7)
        L19b:
            r2 = 40
            long r2 = r23 & r2
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L1ba
            androidx.databinding.f r0 = r1.f30570k
            r8 = r0
            q8.w0 r8 = (p338q8.InterfaceC6171w0) r8
            com.apple.android.music.common.CustomImageView r9 = r1.f71091a0
            j7.a r14 = p199j7.a.SQUARE_CENTER_CROP
            com.apple.android.music.i0 r15 = com.apple.android.music.EnumC3607i0.CIRCLE
            r13 = 0
            r16 = 0
            r11 = 0
            r12 = 0
            r17 = 37
            r18 = 0
            p338q8.G0.n(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        L1ba:
            return
        L1bb:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L1bb
            throw r0
    }

    @Override // p338q8.S8
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f71097g0 = r5
            monitor-enter(r4)
            long r0 = r4.f71184h0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71184h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 50
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.S8
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f71093c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71184h0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f71184h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 318(0x13e, float:4.46E-43)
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
            long r0 = r4.f71184h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71184h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
