package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Qd extends p338q8.Pd {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70948f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f70949g0;

    public Qd(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r0, r1, r1)
            r2 = 0
            r2 = r0[r2]
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r2 = 1
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r2 = 3
            r2 = r0[r2]
            r8 = r2
            androidx.appcompat.widget.SwitchCompat r8 = (androidx.appcompat.widget.SwitchCompat) r8
            r3 = r9
            r4 = r10
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = -1
            r3.f70949g0 = r9
            java.lang.Class<q8.w0> r9 = p338q8.InterfaceC6171w0.class
            r3.k(r9)
            r9 = 2
            r9 = r0[r9]
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3.f70948f0 = r9
            r9.setTag(r1)
            android.widget.LinearLayout r9 = r3.f70844X
            r9.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r9 = r3.f70845Y
            r9.setTag(r1)
            androidx.appcompat.widget.SwitchCompat r9 = r3.f70846Z
            r9.setTag(r1)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r9, r3)
            r3.x()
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
            r1 = 253(0xfd, float:3.55E-43)
            if (r1 != r5) goto L1c
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70849c0 = r6
            monitor-enter(r4)
            long r5 = r4.f70949g0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f70949g0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 116(0x74, float:1.63E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f70847a0 = r6
            monitor-enter(r4)
            long r5 = r4.f70949g0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f70949g0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 115(0x73, float:1.61E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f70848b0 = r6
            monitor-enter(r4)
            long r5 = r4.f70949g0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f70949g0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 183(0xb7, float:2.56E-43)
            if (r1 != r5) goto L6d
            java.lang.Float r6 = (java.lang.Float) r6
            r4.f70851e0 = r6
            monitor-enter(r4)
            long r5 = r4.f70949g0     // Catch: java.lang.Throwable -> L6a
            r2 = 8
            long r5 = r5 | r2
            r4.f70949g0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r1 = 403(0x193, float:5.65E-43)
            if (r1 != r5) goto L8c
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70850d0 = r5
            monitor-enter(r4)
            long r5 = r4.f70949g0     // Catch: java.lang.Throwable -> L89
            r2 = 16
            long r5 = r5 | r2
            r4.f70949g0 = r5     // Catch: java.lang.Throwable -> L89
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L89:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            throw r5
        L8c:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r30 = this;
            r1 = r30
            monitor-enter(r30)
            long r2 = r1.f70949g0     // Catch: java.lang.Throwable -> Lf2
            r4 = 0
            r1.f70949g0 = r4     // Catch: java.lang.Throwable -> Lf2
            monitor-exit(r30)     // Catch: java.lang.Throwable -> Lf2
            java.lang.Boolean r0 = r1.f70849c0
            java.lang.String r6 = r1.f70847a0
            java.lang.String r7 = r1.f70848b0
            java.lang.Float r8 = r1.f70851e0
            boolean r9 = r1.f70850d0
            r10 = 33
            long r12 = r2 & r10
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 0
            if (r12 == 0) goto L22
            boolean r0 = androidx.databinding.ViewDataBinding.f0(r0)
            goto L23
        L22:
            r0 = r13
        L23:
            r14 = 36
            long r16 = r2 & r14
            int r12 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r16 = 1
            if (r12 == 0) goto L46
            if (r7 == 0) goto L32
            r17 = r16
            goto L34
        L32:
            r17 = r13
        L34:
            if (r12 == 0) goto L40
            if (r17 == 0) goto L3d
            r18 = 512(0x200, double:2.53E-321)
        L3a:
            long r2 = r2 | r18
            goto L40
        L3d:
            r18 = 256(0x100, double:1.265E-321)
            goto L3a
        L40:
            if (r17 == 0) goto L43
            goto L46
        L43:
            r12 = 8
            goto L47
        L46:
            r12 = r13
        L47:
            r17 = 40
            long r19 = r2 & r17
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L5f
            if (r8 != 0) goto L53
            r13 = r16
        L53:
            if (r19 == 0) goto L5f
            if (r13 == 0) goto L5c
            r19 = 128(0x80, double:6.3E-322)
        L59:
            long r2 = r2 | r19
            goto L5f
        L5c:
            r19 = 64
            goto L59
        L5f:
            r19 = 48
            long r21 = r2 & r19
            int r16 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = 0
            if (r16 == 0) goto L88
            if (r16 == 0) goto L75
            if (r9 == 0) goto L72
            r22 = 2048(0x800, double:1.012E-320)
        L6f:
            long r2 = r2 | r22
            goto L75
        L72:
            r22 = 1024(0x400, double:5.06E-321)
            goto L6f
        L75:
            if (r9 == 0) goto L78
            goto L88
        L78:
            android.widget.LinearLayout r9 = r1.f70844X
            android.content.res.Resources r9 = r9.getResources()
            r22 = r4
            r4 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r4 = r9.getDimension(r4)
            goto L8c
        L88:
            r22 = r4
            r4 = r21
        L8c:
            long r16 = r2 & r17
            int r5 = (r16 > r22 ? 1 : (r16 == r22 ? 0 : -1))
            if (r5 == 0) goto La9
            if (r13 == 0) goto La4
            android.widget.LinearLayout r8 = r1.f70844X
            android.content.res.Resources r8 = r8.getResources()
            r9 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r8 = r8.getDimension(r9)
        La1:
            r21 = r8
            goto La9
        La4:
            float r8 = r8.floatValue()
            goto La1
        La9:
            r26 = r21
            long r8 = r2 & r14
            int r8 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r8 == 0) goto Lbb
            com.apple.android.music.common.views.CustomTextView r8 = r1.f70948f0
            I2.e.a(r8, r7)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f70948f0
            r7.setVisibility(r12)
        Lbb:
            long r7 = r2 & r19
            int r7 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r7 == 0) goto Lc6
            android.widget.LinearLayout r7 = r1.f70844X
            I2.f.f(r7, r4)
        Lc6:
            if (r5 == 0) goto Ldb
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r24 = r4.p()
            android.widget.LinearLayout r4 = r1.f70844X
            r28 = 0
            r29 = 0
            r27 = r26
            r25 = r4
            r24.u(r25, r26, r27, r28, r29)
        Ldb:
            r4 = 34
            long r4 = r4 & r2
            int r4 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r4 == 0) goto Le7
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70845Y
            I2.e.a(r4, r6)
        Le7:
            long r2 = r2 & r10
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto Lf1
            androidx.appcompat.widget.SwitchCompat r1 = r1.f70846Z
            I2.a.a(r1, r0)
        Lf1:
            return
        Lf2:
            r0 = move-exception
            monitor-exit(r30)     // Catch: java.lang.Throwable -> Lf2
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70949g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70949g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
