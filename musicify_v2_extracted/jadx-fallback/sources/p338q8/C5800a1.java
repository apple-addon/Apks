package p338q8;

/* JADX INFO: renamed from: q8.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5800a1 extends p338q8.Z0 implements U8.b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final android.widget.LinearLayout f71793g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f71794h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f71795i0;

    public C5800a1(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            com.apple.android.music.common.views.CustomTextButton r3 = (com.apple.android.music.common.views.CustomTextButton) r3
            r4 = 2
            r4 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r5.<init>(r6, r7, r3, r4)
            r3 = -1
            r5.f71795i0 = r3
            com.apple.android.music.common.views.CustomTextButton r6 = r5.f71667X
            r6.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r6 = r5.f71668Y
            r6.setTag(r1)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f71793g0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f71794h0 = r6
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71795i0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71795i0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f71670a0
            int r0 = r1.f71671b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71669Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 52
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71674e0 = r6
            monitor-enter(r5)
            long r6 = r5.f71795i0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71795i0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L3f
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71671b0 = r6
            monitor-enter(r5)
            long r6 = r5.f71795i0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f71795i0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 95
            if (r1 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71670a0 = r7
            monitor-enter(r5)
            long r6 = r5.f71795i0     // Catch: java.lang.Throwable -> L57
            r2 = 8
            long r6 = r6 | r2
            r5.f71795i0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r1 = 422(0x1a6, float:5.91E-43)
            if (r1 != r6) goto L75
            java.lang.String r7 = (java.lang.String) r7
            r5.f71675f0 = r7
            monitor-enter(r5)
            long r6 = r5.f71795i0     // Catch: java.lang.Throwable -> L72
            r2 = 16
            long r6 = r6 | r2
            r5.f71795i0 = r6     // Catch: java.lang.Throwable -> L72
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L72:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            throw r6
        L75:
            r1 = 400(0x190, float:5.6E-43)
            if (r1 != r6) goto L94
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71673d0 = r6
            monitor-enter(r5)
            long r6 = r5.f71795i0     // Catch: java.lang.Throwable -> L91
            r2 = 32
            long r6 = r6 | r2
            r5.f71795i0 = r6     // Catch: java.lang.Throwable -> L91
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L91
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L91:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L91
            throw r6
        L94:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r6) goto Laf
            java.lang.String r7 = (java.lang.String) r7
            r5.f71672c0 = r7
            monitor-enter(r5)
            long r6 = r5.f71795i0     // Catch: java.lang.Throwable -> Lac
            r2 = 64
            long r6 = r6 | r2
            r5.f71795i0 = r6     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lac
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lac:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lac
            throw r6
        Laf:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto Lce
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f71669Z = r7
            monitor-enter(r5)
            long r6 = r5.f71795i0     // Catch: java.lang.Throwable -> Lcb
            r3 = 1
            long r6 = r6 | r3
            r5.f71795i0 = r6     // Catch: java.lang.Throwable -> Lcb
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lcb
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lcb:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lcb
            throw r6
        Lce:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f71795i0     // Catch: java.lang.Throwable -> Lbd
            r4 = 0
            r1.f71795i0 = r4     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lbd
            int r0 = r1.f71674e0
            java.lang.String r6 = r1.f71675f0
            int r7 = r1.f71673d0
            java.lang.String r8 = r1.f71672c0
            com.apple.android.music.model.CollectionItemView r9 = r1.f71669Z
            r10 = 144(0x90, double:7.1E-322)
            long r12 = r2 & r10
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 1
            r14 = 0
            if (r12 == 0) goto L35
            if (r6 == 0) goto L22
            r15 = r13
            goto L23
        L22:
            r15 = r14
        L23:
            if (r12 == 0) goto L2f
            if (r15 == 0) goto L2c
            r16 = 2048(0x800, double:1.012E-320)
        L29:
            long r2 = r2 | r16
            goto L2f
        L2c:
            r16 = 1024(0x400, double:5.06E-321)
            goto L29
        L2f:
            if (r15 == 0) goto L32
            goto L35
        L32:
            r12 = 8
            goto L36
        L35:
            r12 = r14
        L36:
            r15 = 193(0xc1, double:9.54E-322)
            long r17 = r2 & r15
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 256(0x100, double:1.265E-321)
            if (r17 == 0) goto L51
            if (r8 == 0) goto L43
            goto L44
        L43:
            r13 = r14
        L44:
            if (r17 == 0) goto L4c
            if (r13 == 0) goto L4e
            r20 = 512(0x200, double:2.53E-321)
            long r2 = r2 | r20
        L4c:
            r14 = r13
            goto L51
        L4e:
            long r2 = r2 | r18
            goto L4c
        L51:
            long r17 = r2 & r18
            int r13 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r17 = 0
            if (r13 == 0) goto L60
            if (r9 == 0) goto L60
            java.lang.String r9 = r9.getLabel()
            goto L62
        L60:
            r9 = r17
        L62:
            long r15 = r15 & r2
            int r13 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r13 == 0) goto L6c
            if (r14 == 0) goto L6a
            goto L6e
        L6a:
            r8 = r9
            goto L6e
        L6c:
            r8 = r17
        L6e:
            r14 = 128(0x80, double:6.3E-322)
            long r14 = r14 & r2
            int r9 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r9 == 0) goto L86
            com.apple.android.music.common.views.CustomTextButton r9 = r1.f71667X
            p338q8.G0.x(r9)
            com.apple.android.music.common.views.CustomTextButton r9 = r1.f71667X
            U8.b r14 = r1.f71794h0
            r9.setOnClickListener(r14)
            com.apple.android.music.common.views.CustomTextView r9 = r1.f71668Y
            p338q8.G0.x(r9)
        L86:
            if (r13 == 0) goto L8d
            com.apple.android.music.common.views.CustomTextButton r9 = r1.f71667X
            I2.e.a(r9, r8)
        L8d:
            long r8 = r2 & r10
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 == 0) goto L9d
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71668Y
            I2.e.a(r8, r6)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71668Y
            r6.setVisibility(r12)
        L9d:
            r8 = 160(0xa0, double:7.9E-322)
            long r8 = r8 & r2
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 == 0) goto Laf
            android.widget.LinearLayout r6 = r1.f71793g0
            float r7 = (float) r7
            I2.f.e(r6, r7)
            android.widget.LinearLayout r6 = r1.f71793g0
            I2.f.d(r6, r7)
        Laf:
            r6 = 130(0x82, double:6.4E-322)
            long r2 = r2 & r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lbc
            android.widget.LinearLayout r1 = r1.f71793g0
            float r0 = (float) r0
            I2.f.c(r1, r0)
        Lbc:
            return
        Lbd:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lbd
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71795i0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71795i0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
