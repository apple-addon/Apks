package p338q8;

/* JADX INFO: renamed from: q8.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6036o0 extends p338q8.AbstractC6019n0 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73096n0 = null;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f73097m0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6036o0.f73096n0 = r0
            r1 = 2131364561(0x7f0a0ad1, float:1.8348963E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            androidx.lifecycle.H r5 = (androidx.lifecycle.H) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73097m0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73097m0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 205(0xcd, float:2.87E-43)
            r1 = 1
            if (r0 != r6) goto L8
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            return r1
        L8:
            r0 = 424(0x1a8, float:5.94E-43)
            if (r0 != r6) goto L23
            java.lang.String r7 = (java.lang.String) r7
            r5.f73016i0 = r7
            monitor-enter(r5)
            long r6 = r5.f73097m0     // Catch: java.lang.Throwable -> L20
            r2 = 4
            long r6 = r6 | r2
            r5.f73097m0 = r6     // Catch: java.lang.Throwable -> L20
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L20
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        L20:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L20
            throw r6
        L23:
            r0 = 323(0x143, float:4.53E-43)
            if (r0 != r6) goto L3e
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f73014g0 = r7
            monitor-enter(r5)
            long r6 = r5.f73097m0     // Catch: java.lang.Throwable -> L3b
            r2 = 8
            long r6 = r6 | r2
            r5.f73097m0 = r6     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3b
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        L3b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3b
            throw r6
        L3e:
            r0 = 252(0xfc, float:3.53E-43)
            if (r0 != r6) goto L5d
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73017j0 = r6
            monitor-enter(r5)
            long r6 = r5.f73097m0     // Catch: java.lang.Throwable -> L5a
            r2 = 16
            long r6 = r6 | r2
            r5.f73097m0 = r6     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5a
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        L5a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5a
            throw r6
        L5d:
            r0 = 26
            if (r0 != r6) goto L78
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f73013f0 = r7
            monitor-enter(r5)
            long r6 = r5.f73097m0     // Catch: java.lang.Throwable -> L75
            r2 = 32
            long r6 = r6 | r2
            r5.f73097m0 = r6     // Catch: java.lang.Throwable -> L75
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L75
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        L75:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L75
            throw r6
        L78:
            r0 = 309(0x135, float:4.33E-43)
            if (r0 != r6) goto L93
            java.lang.String r7 = (java.lang.String) r7
            r5.f73018k0 = r7
            monitor-enter(r5)
            long r6 = r5.f73097m0     // Catch: java.lang.Throwable -> L90
            r2 = 64
            long r6 = r6 | r2
            r5.f73097m0 = r6     // Catch: java.lang.Throwable -> L90
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L90
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        L90:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L90
            throw r6
        L93:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r6) goto Lae
            java.lang.String r7 = (java.lang.String) r7
            r5.f73015h0 = r7
            monitor-enter(r5)
            long r6 = r5.f73097m0     // Catch: java.lang.Throwable -> Lab
            r2 = 128(0x80, double:6.3E-322)
            long r6 = r6 | r2
            r5.f73097m0 = r6     // Catch: java.lang.Throwable -> Lab
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lab
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        Lab:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lab
            throw r6
        Lae:
            r0 = 245(0xf5, float:3.43E-43)
            if (r0 != r6) goto Lc9
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r5.f73019l0 = r7
            monitor-enter(r5)
            long r6 = r5.f73097m0     // Catch: java.lang.Throwable -> Lc6
            r2 = 256(0x100, double:1.265E-321)
            long r6 = r6 | r2
            r5.f73097m0 = r6     // Catch: java.lang.Throwable -> Lc6
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lc6
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        Lc6:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lc6
            throw r6
        Lc9:
            r0 = 0
            r2 = 191(0xbf, float:2.68E-43)
            if (r2 != r6) goto Le8
            androidx.lifecycle.H r7 = (androidx.lifecycle.H) r7
            r5.m0(r0, r7)
            r5.f73012e0 = r7
            monitor-enter(r5)
            long r6 = r5.f73097m0     // Catch: java.lang.Throwable -> Le5
            r3 = 1
            long r6 = r6 | r3
            r5.f73097m0 = r6     // Catch: java.lang.Throwable -> Le5
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le5
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        Le5:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le5
            throw r6
        Le8:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r31 = this;
            r1 = r31
            monitor-enter(r31)
            long r2 = r1.f73097m0     // Catch: java.lang.Throwable -> L156
            r4 = 0
            r1.f73097m0 = r4     // Catch: java.lang.Throwable -> L156
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L156
            java.lang.String r0 = r1.f73016i0
            java.lang.Integer r13 = r1.f73014g0
            boolean r6 = r1.f73017j0
            java.lang.Integer r7 = r1.f73013f0
            java.lang.String r8 = r1.f73018k0
            java.lang.String r9 = r1.f73015h0
            java.lang.Boolean r10 = r1.f73019l0
            androidx.lifecycle.H<java.lang.String[]> r11 = r1.f73012e0
            r14 = 516(0x204, double:2.55E-321)
            long r16 = r2 & r14
            int r12 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = r4
            r4 = 1
            if (r12 == 0) goto L3f
            if (r0 != 0) goto L2a
            r16 = r4
            goto L2c
        L2a:
            r16 = 0
        L2c:
            if (r12 == 0) goto L39
            if (r16 == 0) goto L36
            r19 = 32768(0x8000, double:1.61895E-319)
        L33:
            long r2 = r2 | r19
            goto L39
        L36:
            r19 = 16384(0x4000, double:8.095E-320)
            goto L33
        L39:
            if (r16 == 0) goto L3d
            r12 = 2
            goto L40
        L3d:
            r12 = r4
            goto L40
        L3f:
            r12 = 0
        L40:
            r19 = 521(0x209, double:2.574E-321)
            long r21 = r2 & r19
            int r16 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            r21 = 131072(0x20000, double:6.4758E-319)
            r23 = 0
            if (r16 == 0) goto L85
            if (r11 == 0) goto L56
            java.lang.Object r11 = r11.getValue()
            java.lang.String[] r11 = (java.lang.String[]) r11
            goto L58
        L56:
            r11 = r23
        L58:
            if (r11 == 0) goto L5c
            int r5 = r11.length
            goto L5d
        L5c:
            r5 = 0
        L5d:
            if (r5 <= r4) goto L62
            r24 = r4
            goto L64
        L62:
            r24 = 0
        L64:
            if (r5 != r4) goto L67
            goto L68
        L67:
            r4 = 0
        L68:
            if (r16 == 0) goto L74
            if (r24 == 0) goto L71
            r25 = 2048(0x800, double:1.012E-320)
        L6e:
            long r2 = r2 | r25
            goto L74
        L71:
            r25 = 1024(0x400, double:5.06E-321)
            goto L6e
        L74:
            long r25 = r2 & r19
            int r5 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r5 == 0) goto L8a
            if (r4 == 0) goto L7f
            long r2 = r2 | r21
            goto L8a
        L7f:
            r25 = 65536(0x10000, double:3.2379E-319)
            long r2 = r2 | r25
            goto L8a
        L85:
            r11 = r23
            r4 = 0
            r24 = 0
        L8a:
            r25 = 544(0x220, double:2.69E-321)
            long r27 = r2 & r25
            int r5 = (r27 > r17 ? 1 : (r27 == r17 ? 0 : -1))
            if (r5 == 0) goto L97
            int r5 = androidx.databinding.ViewDataBinding.e0(r7)
            goto L98
        L97:
            r5 = 0
        L98:
            r27 = 768(0x300, double:3.794E-321)
            long r29 = r2 & r27
            int r7 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r7 == 0) goto Lc0
            boolean r10 = androidx.databinding.ViewDataBinding.f0(r10)
            if (r7 == 0) goto Lb0
            if (r10 == 0) goto Lad
            r29 = 8192(0x2000, double:4.0474E-320)
        Laa:
            long r2 = r2 | r29
            goto Lb0
        Lad:
            r29 = 4096(0x1000, double:2.0237E-320)
            goto Laa
        Lb0:
            com.apple.android.music.common.views.CustomTextView r7 = r1.f73005X
            if (r10 == 0) goto Lbc
            r10 = 2131100658(0x7f0603f2, float:1.7813704E38)
        Lb7:
            int r7 = androidx.databinding.ViewDataBinding.p(r7, r10)
            goto Lc1
        Lbc:
            r10 = 2131099777(0x7f060081, float:1.7811917E38)
            goto Lb7
        Lc0:
            r7 = 0
        Lc1:
            long r19 = r2 & r19
            int r10 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r10 == 0) goto Lcc
            if (r24 == 0) goto Lcc
            r16 = r11
            goto Lce
        Lcc:
            r16 = r23
        Lce:
            long r19 = r2 & r21
            int r19 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r19 == 0) goto Ldd
            if (r11 == 0) goto Ldd
            java.lang.Object r11 = androidx.databinding.ViewDataBinding.r(r11)
            java.lang.String r11 = (java.lang.String) r11
            goto Ldf
        Ldd:
            r11 = r23
        Ldf:
            if (r10 == 0) goto Le5
            if (r4 == 0) goto Le5
            r23 = r11
        Le5:
            long r14 = r14 & r2
            int r4 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r4 == 0) goto Lfa
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            r11 = 16
            if (r4 < r11) goto Lf5
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73005X
            r4.setImportantForAccessibility(r12)
        Lf5:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73005X
            I2.e.a(r4, r0)
        Lfa:
            long r11 = r2 & r27
            int r0 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r0 == 0) goto L105
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73005X
            r0.setTextColor(r7)
        L105:
            long r11 = r2 & r25
            int r0 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r0 == 0) goto L110
            com.apple.android.music.common.CustomImageView r0 = r1.f73006Y
            r0.setBackgroundColor(r5)
        L110:
            if (r10 == 0) goto L12e
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r7 = r1.f73006Y
            com.apple.android.music.i0 r11 = com.apple.android.music.EnumC3607i0.SQUARE
            r10 = 0
            r14 = 0
            r4 = r9
            r9 = 0
            r15 = 0
            r12 = r16
            r16 = 0
            r5 = r6
            r6 = r0
            r0 = r5
            r5 = r4
            r4 = r8
            r8 = r23
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L131
        L12e:
            r0 = r6
            r4 = r8
            r5 = r9
        L131:
            r6 = 640(0x280, double:3.16E-321)
            long r6 = r6 & r2
            int r6 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r6 == 0) goto L13d
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73007Z
            I2.e.a(r6, r5)
        L13d:
            r5 = 528(0x210, double:2.61E-321)
            long r5 = r5 & r2
            int r5 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r5 == 0) goto L149
            com.apple.android.music.common.views.CustomCheckBox r5 = r1.f73010c0
            I2.a.a(r5, r0)
        L149:
            r5 = 576(0x240, double:2.846E-321)
            long r2 = r2 & r5
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L155
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73011d0
            I2.e.a(r0, r4)
        L155:
            return
        L156:
            r0 = move-exception
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L156
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73097m0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 512(0x200, double:2.53E-321)
            r2.f73097m0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
