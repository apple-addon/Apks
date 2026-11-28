package p338q8;

/* JADX INFO: renamed from: q8.nf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6034nf extends p338q8.AbstractC6017mf {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73088o0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73089p0 = null;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final android.widget.FrameLayout f73090m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f73091n0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C6034nf.f73088o0 = r0
            java.lang.String r1 = "swiping_download_progress_button"
            java.lang.String r2 = "swiping_view_waiting_ring"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 3
            r3 = 4
            int[] r2 = new int[]{r2, r3}
            r3 = 2131560297(0x7f0d0769, float:1.8745962E38)
            r4 = 2131560322(0x7f0d0782, float:1.8746013E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6034nf.f73089p0 = r0
            r1 = 2131361891(0x7f0a0063, float:1.8343547E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public C6034nf(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6034nf.f73088o0
            android.util.SparseIntArray r1 = p338q8.C6034nf.f73089p0
            r2 = 5
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r2, r0, r1)
            r1 = 1
            r1 = r0[r1]
            r5 = r1
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            androidx.databinding.p r6 = new androidx.databinding.p
            r1 = 2
            r1 = r0[r1]
            android.view.ViewStub r1 = (android.view.ViewStub) r1
            r6.<init>(r1)
            r1 = 4
            r1 = r0[r1]
            r7 = r1
            q8.of r7 = (p338q8.AbstractC6051of) r7
            r1 = 3
            r1 = r0[r1]
            r8 = r1
            q8.Ae r8 = (p338q8.Ae) r8
            r2 = r9
            r3 = r10
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r9 = -1
            r2.f73091n0 = r9
            android.widget.ImageView r9 = r2.f72988X
            r10 = 0
            r9.setTag(r10)
            androidx.databinding.p r9 = r2.f72989Y
            r9.f30598e = r2
            q8.of r9 = r2.f72990Z
            if (r9 == 0) goto L3f
            r9.l = r2
        L3f:
            q8.Ae r9 = r2.f72991a0
            if (r9 == 0) goto L45
            r9.l = r2
        L45:
            r9 = 0
            r9 = r0[r9]
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r2.f73090m0 = r9
            r9.setTag(r10)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r9, r2)
            r2.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            q8.of r6 = (p338q8.AbstractC6051of) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73091n0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f73091n0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.Ae r6 = (p338q8.Ae) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73091n0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f73091n0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72993c0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> L1d
            r2 = 4
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 254(0xfe, float:3.56E-43)
            if (r1 != r5) goto L3f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72999i0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> L3c
            r2 = 8
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 13
            if (r1 != r5) goto L5e
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72994d0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> L5b
            r2 = 16
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L5b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            throw r5
        L5e:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L7d
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72996f0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> L7a
            r2 = 32
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L7a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7a
            throw r5
        L7d:
            r1 = 320(0x140, float:4.48E-43)
            if (r1 != r5) goto L9c
            java.lang.Long r6 = (java.lang.Long) r6
            long r5 = r6.longValue()
            r4.f73001k0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> L99
            r2 = 64
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> L99
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L99
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L99:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L99
            throw r5
        L9c:
            r1 = 343(0x157, float:4.8E-43)
            if (r1 != r5) goto Lbb
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f72995e0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> Lb8
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lb8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb8
            throw r5
        Lbb:
            r1 = 93
            if (r1 != r5) goto Lda
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f73002l0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> Ld7
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> Ld7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Ld7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld7
            throw r5
        Lda:
            r1 = 233(0xe9, float:3.27E-43)
            if (r1 != r5) goto Lf9
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72997g0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> Lf6
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> Lf6
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf6
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lf6:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf6
            throw r5
        Lf9:
            r1 = 257(0x101, float:3.6E-43)
            if (r1 != r5) goto L115
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> L112
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> L112
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L112
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L112:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L112
            throw r5
        L115:
            r1 = 202(0xca, float:2.83E-43)
            if (r1 != r5) goto L134
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72998h0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> L131
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> L131
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L131
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L131:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L131
            throw r5
        L134:
            r1 = 95
            if (r1 != r5) goto L14f
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f72992b0 = r6
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> L14c
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> L14c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L14c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14c
            throw r5
        L14f:
            r1 = 56
            if (r1 != r5) goto L16e
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f73000j0 = r5
            monitor-enter(r4)
            long r5 = r4.f73091n0     // Catch: java.lang.Throwable -> L16b
            r2 = 8192(0x2000, double:4.0474E-320)
            long r5 = r5 | r2
            r4.f73091n0 = r5     // Catch: java.lang.Throwable -> L16b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L16b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L16b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L16b
            throw r5
        L16e:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r39 = this;
            r1 = r39
            monitor-enter(r39)
            long r2 = r1.f73091n0     // Catch: java.lang.Throwable -> L252
            r4 = 0
            r1.f73091n0 = r4     // Catch: java.lang.Throwable -> L252
            monitor-exit(r39)     // Catch: java.lang.Throwable -> L252
            boolean r8 = r1.f72993c0
            boolean r0 = r1.f72999i0
            boolean r9 = r1.f72994d0
            int r12 = r1.f72996f0
            long r6 = r1.f73001k0
            float r10 = r1.f72995e0
            int r13 = r1.f73002l0
            boolean r14 = r1.f72997g0
            boolean r15 = r1.f72998h0
            com.apple.android.music.common.R0 r11 = r1.f72992b0
            r16 = r11
            int r11 = r1.f73000j0
            r17 = 16664(0x4118, double:8.233E-320)
            long r19 = r2 & r17
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r20 = 32768(0x8000, double:1.61895E-319)
            if (r19 == 0) goto L39
            if (r19 == 0) goto L39
            if (r0 == 0) goto L37
            r22 = 65536(0x10000, double:3.2379E-319)
            long r2 = r2 | r22
            goto L39
        L37:
            long r2 = r2 | r20
        L39:
            r22 = 24788(0x60d4, double:1.2247E-319)
            long r24 = r2 & r22
            int r19 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            r24 = 1
            r25 = r4
            r4 = 3
            r5 = 4
            r27 = 0
            r28 = 24724(0x6094, double:1.22153E-319)
            r30 = 8
            if (r19 == 0) goto La6
            long r31 = r2 & r28
            int r19 = (r31 > r25 ? 1 : (r31 == r25 ? 0 : -1))
            if (r19 == 0) goto L81
            int r31 = com.apple.android.music.common.SwipingTrackActionButton.f40699Q
            if (r8 != 0) goto L69
            if (r9 == 0) goto L5a
            goto L69
        L5a:
            if (r11 != r5) goto L5d
            goto L66
        L5d:
            if (r11 != r4) goto L60
            goto L69
        L60:
            r31 = 0
            int r31 = (r10 > r31 ? 1 : (r10 == r31 ? 0 : -1))
            if (r31 <= 0) goto L69
        L66:
            r31 = r24
            goto L6b
        L69:
            r31 = r27
        L6b:
            if (r19 == 0) goto L79
            if (r31 == 0) goto L75
            r32 = 262144(0x40000, double:1.295163E-318)
        L72:
            long r2 = r2 | r32
            goto L79
        L75:
            r32 = 131072(0x20000, double:6.4758E-319)
            goto L72
        L79:
            if (r31 == 0) goto L7c
            goto L81
        L7c:
            r19 = r30
        L7e:
            r34 = r16
            goto L84
        L81:
            r19 = r27
            goto L7e
        L84:
            boolean r16 = com.apple.android.music.common.SwipingTrackActionButton.r(r6, r8, r9, r10, r11)
            long r31 = r2 & r22
            int r31 = (r31 > r25 ? 1 : (r31 == r25 ? 0 : -1))
            if (r31 == 0) goto L9a
            if (r16 == 0) goto L96
            r31 = 1048576(0x100000, double:5.180654E-318)
        L93:
            long r2 = r2 | r31
            goto L9a
        L96:
            r31 = 524288(0x80000, double:2.590327E-318)
            goto L93
        L9a:
            if (r16 == 0) goto L9f
            r16 = r27
            goto La1
        L9f:
            r16 = r30
        La1:
            r35 = r16
            r36 = r19
            goto Lac
        La6:
            r34 = r16
            r35 = r27
            r36 = r35
        Lac:
            r31 = 25684(0x6454, double:1.26896E-319)
            long r37 = r2 & r31
            int r16 = (r37 > r25 ? 1 : (r37 == r25 ? 0 : -1))
            if (r16 == 0) goto Le4
            int r19 = com.apple.android.music.common.SwipingTrackActionButton.f40699Q
            t8.e$a r19 = p398t8.e.f76164b
            t8.e r5 = r19.a()
            r19 = r0
            java.lang.String r0 = java.lang.String.valueOf(r6)
            boolean r0 = r5.c(r0)
            if (r11 == r4) goto Lce
            if (r0 == 0) goto Lcb
            goto Lce
        Lcb:
            r0 = r27
            goto Ld0
        Lce:
            r0 = r24
        Ld0:
            if (r16 == 0) goto Lde
            if (r0 == 0) goto Lda
            r37 = 4194304(0x400000, double:2.0722615E-317)
        Ld7:
            long r2 = r2 | r37
            goto Lde
        Lda:
            r37 = 2097152(0x200000, double:1.036131E-317)
            goto Ld7
        Lde:
            if (r0 == 0) goto Le1
            goto Le6
        Le1:
            r0 = r30
            goto Le8
        Le4:
            r19 = r0
        Le6:
            r0 = r27
        Le8:
            long r20 = r2 & r20
            int r5 = (r20 > r25 ? 1 : (r20 == r25 ? 0 : -1))
            if (r5 == 0) goto L105
            int r5 = com.apple.android.music.common.SwipingTrackActionButton.f40699Q
            if (r9 == 0) goto L105
            if (r13 == r4) goto L105
            r4 = 4
            if (r13 == r4) goto L105
            r4 = 5
            if (r13 == r4) goto L105
            r4 = 33
            if (r13 == r4) goto L105
            r4 = 35
            if (r13 == r4) goto L105
            r4 = r24
            goto L107
        L105:
            r4 = r27
        L107:
            long r20 = r2 & r17
            int r5 = (r20 > r25 ? 1 : (r20 == r25 ? 0 : -1))
            if (r5 == 0) goto L124
            if (r19 == 0) goto L110
            goto L112
        L110:
            r24 = r4
        L112:
            if (r5 == 0) goto L11f
            if (r24 == 0) goto L11b
            r4 = 16777216(0x1000000, double:8.289046E-317)
        L119:
            long r2 = r2 | r4
            goto L11f
        L11b:
            r4 = 8388608(0x800000, double:4.144523E-317)
            goto L119
        L11f:
            if (r24 == 0) goto L122
            goto L124
        L122:
            r27 = r30
        L124:
            r4 = r27
            long r19 = r2 & r31
            int r5 = (r19 > r25 ? 1 : (r19 == r25 ? 0 : -1))
            if (r5 == 0) goto L131
            android.widget.ImageView r5 = r1.f72988X
            r5.setVisibility(r0)
        L131:
            r19 = 16400(0x4010, double:8.1027E-320)
            long r19 = r2 & r19
            int r0 = (r19 > r25 ? 1 : (r19 == r25 ? 0 : -1))
            if (r0 == 0) goto L158
            androidx.databinding.p r0 = r1.f72989Y
            boolean r0 = r0.a()
            if (r0 == 0) goto L14e
            androidx.databinding.p r0 = r1.f72989Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r9)
            r13 = 13
            r0.j0(r13, r5)
        L14e:
            q8.of r0 = r1.f72990Z
            r0.o0(r9)
            q8.Ae r0 = r1.f72991a0
            r0.o0(r9)
        L158:
            r19 = 16416(0x4020, double:8.1106E-320)
            long r19 = r2 & r19
            int r0 = (r19 > r25 ? 1 : (r19 == r25 ? 0 : -1))
            if (r0 == 0) goto L175
            androidx.databinding.p r0 = r1.f72989Y
            boolean r0 = r0.a()
            if (r0 == 0) goto L175
            androidx.databinding.p r0 = r1.f72989Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r12)
            r9 = 76
            r0.j0(r9, r5)
        L175:
            r12 = 20480(0x5000, double:1.01185E-319)
            long r12 = r12 & r2
            int r0 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r0 == 0) goto L18f
            androidx.databinding.p r0 = r1.f72989Y
            boolean r0 = r0.a()
            if (r0 == 0) goto L18f
            androidx.databinding.p r0 = r1.f72989Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            r5 = 95
            r9 = r34
            r0.j0(r5, r9)
        L18f:
            r12 = 16388(0x4004, double:8.0967E-320)
            long r12 = r12 & r2
            int r0 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r0 == 0) goto L1b5
            androidx.databinding.p r0 = r1.f72989Y
            boolean r0 = r0.a()
            if (r0 == 0) goto L1ab
            androidx.databinding.p r0 = r1.f72989Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r8)
            r9 = 219(0xdb, float:3.07E-43)
            r0.j0(r9, r5)
        L1ab:
            q8.of r0 = r1.f72990Z
            r0.q0(r8)
            q8.Ae r0 = r1.f72991a0
            r0.q0(r8)
        L1b5:
            r8 = 16896(0x4200, double:8.3477E-320)
            long r8 = r8 & r2
            int r0 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
            if (r0 == 0) goto L1d1
            androidx.databinding.p r0 = r1.f72989Y
            boolean r0 = r0.a()
            if (r0 == 0) goto L1d1
            androidx.databinding.p r0 = r1.f72989Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r14)
            r8 = 233(0xe9, float:3.27E-43)
            r0.j0(r8, r5)
        L1d1:
            long r8 = r2 & r17
            int r0 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
            if (r0 == 0) goto L1e6
            androidx.databinding.p r0 = r1.f72989Y
            boolean r0 = r0.a()
            if (r0 != 0) goto L1e6
            androidx.databinding.p r0 = r1.f72989Y
            android.view.ViewStub r0 = r0.f30594a
            r0.setVisibility(r4)
        L1e6:
            r4 = 16512(0x4080, double:8.158E-320)
            long r4 = r4 & r2
            int r0 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r0 == 0) goto L1f7
            q8.of r0 = r1.f72990Z
            r0.setProgress(r10)
            q8.Ae r0 = r1.f72991a0
            r0.setProgress(r10)
        L1f7:
            r4 = 16448(0x4040, double:8.1264E-320)
            long r4 = r4 & r2
            int r0 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r0 == 0) goto L203
            q8.of r0 = r1.f72990Z
            r0.setPersistentId(r6)
        L203:
            r4 = 24576(0x6000, double:1.2142E-319)
            long r4 = r4 & r2
            int r0 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r0 == 0) goto L214
            q8.of r0 = r1.f72990Z
            r0.p0(r11)
            q8.Ae r0 = r1.f72991a0
            r0.p0(r11)
        L214:
            long r4 = r2 & r22
            int r0 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r0 == 0) goto L223
            q8.of r0 = r1.f72990Z
            android.view.View r0 = r0.f30564d
            r4 = r35
            r0.setVisibility(r4)
        L223:
            long r4 = r2 & r28
            int r0 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r0 == 0) goto L232
            q8.Ae r0 = r1.f72991a0
            android.view.View r0 = r0.f30564d
            r4 = r36
            r0.setVisibility(r4)
        L232:
            r4 = 18432(0x4800, double:9.1066E-320)
            long r2 = r2 & r4
            int r0 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r0 == 0) goto L23e
            android.widget.FrameLayout r0 = r1.f73090m0
            r0.setClickable(r15)
        L23e:
            q8.Ae r0 = r1.f72991a0
            r0.m()
            q8.of r0 = r1.f72990Z
            r0.m()
            androidx.databinding.p r0 = r1.f72989Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L251
            r0.m()
        L251:
            return
        L252:
            r0 = move-exception
            monitor-exit(r39)     // Catch: java.lang.Throwable -> L252
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73091n0     // Catch: java.lang.Throwable -> Lc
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
            q8.Ae r0 = r4.f72991a0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.of r4 = r4.f72990Z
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
            r0 = 16384(0x4000, double:8.095E-320)
            r2.f73091n0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Ae r0 = r2.f72991a0
            r0.x()
            q8.of r0 = r2.f72990Z
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
