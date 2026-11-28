package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Jc extends p338q8.Ic {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70286s0 = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final android.view.View f70287q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f70288r0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Jc.f70286s0 = r0
            r1 = 2131362736(0x7f0a03b0, float:1.834526E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public Jc(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            android.util.SparseIntArray r0 = p338q8.Jc.f70286s0
            r1 = 10
            r11 = 0
            java.lang.Object[] r12 = androidx.databinding.ViewDataBinding.C(r14, r15, r1, r11, r0)
            r0 = 1
            r0 = r12[r0]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r1 = 9
            r1 = r12[r1]
            android.widget.Space r1 = (android.widget.Space) r1
            r1 = 7
            r1 = r12[r1]
            r4 = r1
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r1 = 8
            r1 = r12[r1]
            r5 = r1
            com.apple.android.music.common.CustomImageView r5 = (com.apple.android.music.common.CustomImageView) r5
            r1 = 0
            r1 = r12[r1]
            r6 = r1
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r1 = 5
            r1 = r12[r1]
            r7 = r1
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r1 = 4
            r1 = r12[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 3
            r1 = r12[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 2
            r1 = r12[r1]
            r10 = r1
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r1 = r14
            r2 = r15
            r3 = r0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r3 = -1
            r13.f70288r0 = r3
            com.apple.android.music.common.views.CustomTextView r1 = r13.f70172X
            r1.setTag(r11)
            r1 = 6
            r1 = r12[r1]
            android.view.View r1 = (android.view.View) r1
            r13.f70287q0 = r1
            r1.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r1 = r13.f70173Y
            r1.setTag(r11)
            com.apple.android.music.common.CustomImageView r1 = r13.f70174Z
            r1.setTag(r11)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r13.f70175a0
            r1.setTag(r11)
            com.apple.android.music.common.CustomImageView r1 = r13.f70176b0
            r1.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r1 = r13.f70177c0
            r1.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r1 = r13.f70178d0
            r1.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r1 = r13.f70179e0
            r1.setTag(r11)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r15.setTag(r1, r13)
            r13.x()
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
            r1 = 186(0xba, float:2.6E-43)
            if (r1 != r5) goto L20
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f70187m0 = r5
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 395(0x18b, float:5.54E-43)
            if (r1 != r5) goto L3b
            java.lang.String r6 = (java.lang.String) r6
            r4.f70189o0 = r6
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L56
            java.lang.String r6 = (java.lang.String) r6
            r4.f70180f0 = r6
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> L53
            r2 = 4
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 370(0x172, float:5.18E-43)
            if (r1 != r5) goto L5d
            java.lang.String r6 = (java.lang.String) r6
            return r0
        L5d:
            r1 = 429(0x1ad, float:6.01E-43)
            if (r1 != r5) goto L78
            java.lang.String r6 = (java.lang.String) r6
            r4.f70183i0 = r6
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> L75
            r2 = 16
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> L75
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L75
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L75:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L75
            throw r5
        L78:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L93
            java.lang.String r6 = (java.lang.String) r6
            r4.f70184j0 = r6
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> L90
            r2 = 32
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> L90
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L90
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L90:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L90
            throw r5
        L93:
            r1 = 368(0x170, float:5.16E-43)
            if (r1 != r5) goto Lae
            java.lang.String r6 = (java.lang.String) r6
            r4.f70190p0 = r6
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> Lab
            r2 = 64
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> Lab
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lab
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lab:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lab
            throw r5
        Lae:
            r1 = 68
            if (r1 != r5) goto Lc9
            java.lang.String r6 = (java.lang.String) r6
            r4.f70185k0 = r6
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> Lc6
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> Lc6
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc6
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc6:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc6
            throw r5
        Lc9:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto Ld0
            java.lang.Integer r6 = (java.lang.Integer) r6
            return r0
        Ld0:
            r1 = 26
            if (r1 != r5) goto Leb
            java.lang.String r6 = (java.lang.String) r6
            r4.f70181g0 = r6
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> Le8
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> Le8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le8
            throw r5
        Leb:
            r1 = 396(0x18c, float:5.55E-43)
            if (r1 != r5) goto L10a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70188n0 = r5
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> L107
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> L107
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L107
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L107:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L107
            throw r5
        L10a:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto L125
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70186l0 = r6
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> L122
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> L122
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L122
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L122:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L122
            throw r5
        L125:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L140
            java.lang.String r6 = (java.lang.String) r6
            r4.f70182h0 = r6
            monitor-enter(r4)
            long r5 = r4.f70288r0     // Catch: java.lang.Throwable -> L13d
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f70288r0 = r5     // Catch: java.lang.Throwable -> L13d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L13d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13d
            throw r5
        L140:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r42 = this;
            r1 = r42
            monitor-enter(r42)
            long r2 = r1.f70288r0     // Catch: java.lang.Throwable -> L209
            r4 = 0
            r1.f70288r0 = r4     // Catch: java.lang.Throwable -> L209
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L209
            float r0 = r1.f70187m0
            java.lang.String r6 = r1.f70189o0
            java.lang.String r9 = r1.f70180f0
            java.lang.String r7 = r1.f70183i0
            java.lang.String r8 = r1.f70184j0
            java.lang.String r12 = r1.f70190p0
            java.lang.String r10 = r1.f70185k0
            java.lang.String r11 = r1.f70181g0
            boolean r13 = r1.f70188n0
            java.lang.Integer r14 = r1.f70186l0
            java.lang.String r15 = r1.f70182h0
            r21 = 8208(0x2010, double:4.0553E-320)
            long r16 = r2 & r21
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 8
            r18 = 1
            r19 = 0
            if (r16 == 0) goto L4f
            if (r7 != 0) goto L33
            r20 = r18
            goto L35
        L33:
            r20 = r19
        L35:
            if (r16 == 0) goto L43
            if (r20 == 0) goto L3f
            r23 = 8388608(0x800000, double:4.144523E-317)
        L3c:
            long r2 = r2 | r23
            goto L43
        L3f:
            r23 = 4194304(0x400000, double:2.0722615E-317)
            goto L3c
        L43:
            if (r20 == 0) goto L48
            r16 = r17
            goto L4a
        L48:
            r16 = r19
        L4a:
            r23 = r4
            r4 = r16
            goto L53
        L4f:
            r23 = r4
            r4 = r19
        L53:
            r25 = 8224(0x2020, double:4.063E-320)
            long r27 = r2 & r25
            int r5 = (r27 > r23 ? 1 : (r27 == r23 ? 0 : -1))
            if (r5 == 0) goto L81
            if (r8 != 0) goto L60
            r16 = r18
            goto L62
        L60:
            r16 = r19
        L62:
            if (r5 == 0) goto L70
            if (r16 == 0) goto L6c
            r27 = 33587200(0x2008000, double:1.65942817E-316)
        L69:
            long r2 = r2 | r27
            goto L70
        L6c:
            r27 = 16793600(0x1004000, double:8.297141E-317)
            goto L69
        L70:
            if (r16 == 0) goto L75
            r5 = r17
            goto L77
        L75:
            r5 = r19
        L77:
            if (r16 == 0) goto L7c
            r16 = 2
            goto L7e
        L7c:
            r16 = r18
        L7e:
            r29 = r16
            goto L85
        L81:
            r5 = r19
            r29 = r5
        L85:
            r27 = 8256(0x2040, double:4.079E-320)
            long r30 = r2 & r27
            int r16 = (r30 > r23 ? 1 : (r30 == r23 ? 0 : -1))
            if (r16 == 0) goto Lb0
            if (r12 != 0) goto L92
            r20 = r18
            goto L94
        L92:
            r20 = r19
        L94:
            if (r16 == 0) goto La2
            if (r20 == 0) goto L9e
            r30 = 131072(0x20000, double:6.4758E-319)
        L9b:
            long r2 = r2 | r30
            goto La2
        L9e:
            r30 = 65536(0x10000, double:3.2379E-319)
            goto L9b
        La2:
            if (r20 == 0) goto La7
            r16 = r17
            goto La9
        La7:
            r16 = r19
        La9:
            r40 = r16
            r16 = r0
            r0 = r40
            goto Lb4
        Lb0:
            r16 = r0
            r0 = r19
        Lb4:
            r30 = 9216(0x2400, double:4.5533E-320)
            long r32 = r2 & r30
            int r20 = (r32 > r23 ? 1 : (r32 == r23 ? 0 : -1))
            if (r20 == 0) goto Ld1
            if (r20 == 0) goto Lca
            if (r13 == 0) goto Lc6
            r32 = 2097152(0x200000, double:1.036131E-317)
        Lc3:
            long r2 = r2 | r32
            goto Lca
        Lc6:
            r32 = 1048576(0x100000, double:5.180654E-318)
            goto Lc3
        Lca:
            if (r13 == 0) goto Lce
            r17 = r19
        Lce:
            r13 = r17
            goto Ld3
        Ld1:
            r13 = r19
        Ld3:
            r32 = 10241(0x2801, double:5.0597E-320)
            long r34 = r2 & r32
            int r17 = (r34 > r23 ? 1 : (r34 == r23 ? 0 : -1))
            r34 = 67108864(0x4000000, double:3.3156184E-316)
            if (r17 == 0) goto Lff
            int r14 = androidx.databinding.ViewDataBinding.e0(r14)
            r36 = r2
            r2 = 30
            if (r14 != r2) goto Leb
            r2 = r18
            goto Led
        Leb:
            r2 = r19
        Led:
            if (r17 == 0) goto Lf6
            if (r2 == 0) goto Lfc
            r38 = 134217728(0x8000000, double:6.63123685E-316)
            long r36 = r36 | r38
        Lf6:
            r40 = r14
            r14 = r2
            r2 = r40
            goto L104
        Lfc:
            long r36 = r36 | r34
            goto Lf6
        Lff:
            r36 = r2
            r2 = r19
            r14 = r2
        L104:
            long r34 = r36 & r34
            int r3 = (r34 > r23 ? 1 : (r34 == r23 ? 0 : -1))
            if (r3 == 0) goto L111
            r3 = 27
            if (r2 != r3) goto L111
            r2 = r18
            goto L113
        L111:
            r2 = r19
        L113:
            long r34 = r36 & r32
            int r3 = (r34 > r23 ? 1 : (r34 == r23 ? 0 : -1))
            if (r3 == 0) goto L130
            if (r14 == 0) goto L11c
            goto L11e
        L11c:
            r18 = r2
        L11e:
            if (r3 == 0) goto L12e
            if (r18 == 0) goto L12a
            r2 = 524288(0x80000, double:2.590327E-318)
        L125:
            long r2 = r36 | r2
            r19 = r18
            goto L132
        L12a:
            r2 = 262144(0x40000, double:1.295163E-318)
            goto L125
        L12e:
            r19 = r18
        L130:
            r2 = r36
        L132:
            long r17 = r2 & r32
            int r32 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            if (r32 == 0) goto L13f
            if (r19 == 0) goto L141
            r14 = 1065353216(0x3f800000, float:1.0)
            r16 = r14
            goto L141
        L13f:
            r16 = 0
        L141:
            r17 = 8320(0x2080, double:4.1106E-320)
            long r17 = r2 & r17
            int r14 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            if (r14 == 0) goto L14e
            com.apple.android.music.common.views.CustomTextView r14 = r1.f70172X
            I2.e.a(r14, r10)
        L14e:
            long r17 = r2 & r30
            int r10 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            if (r10 == 0) goto L159
            android.view.View r10 = r1.f70287q0
            r10.setVisibility(r13)
        L159:
            r13 = 8194(0x2002, double:4.0484E-320)
            long r13 = r13 & r2
            int r10 = (r13 > r23 ? 1 : (r13 == r23 ? 0 : -1))
            if (r10 == 0) goto L165
            com.apple.android.music.common.views.CustomTextView r10 = r1.f70173Y
            I2.e.a(r10, r6)
        L165:
            long r13 = r2 & r27
            int r6 = (r13 > r23 ? 1 : (r13 == r23 ? 0 : -1))
            if (r6 == 0) goto L196
            com.apple.android.music.common.CustomImageView r6 = r1.f70174Z
            r6.setVisibility(r0)
            androidx.databinding.f r0 = r1.f30570k
            r10 = r0
            q8.w0 r10 = (p338q8.InterfaceC6171w0) r10
            r0 = r11
            com.apple.android.music.common.CustomImageView r11 = r1.f70174Z
            r19 = 0
            r20 = 0
            r13 = 0
            r14 = 0
            r6 = r15
            r15 = 0
            r17 = r16
            r16 = 0
            r18 = r17
            r17 = 0
            r27 = r18
            r18 = 0
            r40 = r2
            r2 = r27
            r27 = r40
            p338q8.G0.m(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            goto L19c
        L196:
            r27 = r2
            r0 = r11
            r6 = r15
            r2 = r16
        L19c:
            if (r32 == 0) goto L1a3
            com.apple.android.music.common.CustomImageView r3 = r1.f70174Z
            r3.setAspectRatio(r2)
        L1a3:
            r2 = 8704(0x2200, double:4.3003E-320)
            long r2 = r27 & r2
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L1b0
            com.apple.android.music.common.CustomImageView r2 = r1.f70176b0
            r2.setBackgroundColor(r0)
        L1b0:
            r2 = 8196(0x2004, double:4.0494E-320)
            long r2 = r27 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L1d2
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            r2 = r8
            com.apple.android.music.common.CustomImageView r8 = r1.f70176b0
            r16 = 0
            r17 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r40 = r7
            r7 = r0
            r0 = r40
            p338q8.G0.m(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L1d4
        L1d2:
            r0 = r7
            r2 = r8
        L1d4:
            long r7 = r27 & r25
            int r3 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r3 == 0) goto L1eb
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70177c0
            I2.e.a(r3, r2)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70177c0
            r2.setVisibility(r5)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70179e0
            r3 = r29
            r2.setMaxLines(r3)
        L1eb:
            long r2 = r27 & r21
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L1fb
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70178d0
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70178d0
            r0.setVisibility(r4)
        L1fb:
            r2 = 12288(0x3000, double:6.071E-320)
            long r2 = r27 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L208
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70179e0
            I2.e.a(r0, r6)
        L208:
            return
        L209:
            r0 = move-exception
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L209
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70288r0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8192(0x2000, double:4.0474E-320)
            r2.f70288r0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
