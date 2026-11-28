package p338q8;

/* JADX INFO: renamed from: q8.ec, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5879ec extends p338q8.AbstractC5845cc {

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72248E0 = null;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72249F0 = null;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public long f72250D0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 16
            r0.<init>(r1)
            p338q8.C5879ec.f72248E0 = r0
            java.lang.String r1 = "social_badges"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 11
            int[] r2 = new int[]{r2}
            r3 = 2131560271(0x7f0d074f, float:1.874591E38)
            int[] r3 = new int[]{r3}
            r4 = 2
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5879ec.f72249F0 = r0
            r1 = 2131362074(0x7f0a011a, float:1.8343918E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131362283(0x7f0a01eb, float:1.8344342E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131362642(0x7f0a0352, float:1.834507E38)
            r2 = 14
            r0.put(r1, r2)
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 15
            r0.put(r1, r2)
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
            q8.ye r6 = (p338q8.AbstractC6219ye) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72250D0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72250D0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.Rd r6 = (p338q8.Rd) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72250D0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f72250D0 = r4     // Catch: java.lang.Throwable -> L25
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
            r0 = 186(0xba, float:2.6E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            java.lang.Float r6 = (java.lang.Float) r6
            r6.floatValue()
            return r1
        Lb:
            r0 = 224(0xe0, float:3.14E-43)
            if (r0 != r5) goto L2a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72020B0 = r5
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> L27
            r2 = 8
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> L27
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L27:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            throw r5
        L2a:
            r0 = 223(0xdf, float:3.12E-43)
            if (r0 != r5) goto L49
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72019A0 = r5
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> L46
            r2 = 16
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> L46
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L46
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L46:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L46
            throw r5
        L49:
            r0 = 205(0xcd, float:2.87E-43)
            if (r0 != r5) goto L64
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f72049y0 = r6
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> L61
            r2 = 32
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> L61
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L61:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            throw r5
        L64:
            r0 = 68
            if (r0 != r5) goto L6d
            java.lang.String r6 = (java.lang.String) r6
            r4.f72040p0 = r6
            return r1
        L6d:
            r0 = 26
            if (r0 != r5) goto L76
            java.lang.String r6 = (java.lang.String) r6
            r4.f72037m0 = r6
            return r1
        L76:
            r0 = 56
            if (r0 != r5) goto L95
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72046v0 = r5
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> L92
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> L92
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L92
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L92:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L92
            throw r5
        L95:
            r0 = 253(0xfd, float:3.55E-43)
            if (r0 != r5) goto Lb0
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f72050z0 = r6
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> Lad
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lad
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        Lad:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lad
            throw r5
        Lb0:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r5) goto Lb9
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f72042r0 = r6
            return r1
        Lb9:
            r0 = 146(0x92, float:2.05E-43)
            if (r0 != r5) goto Lc2
            java.lang.String r6 = (java.lang.String) r6
            r4.f72044t0 = r6
            return r1
        Lc2:
            r0 = 320(0x140, float:4.48E-43)
            if (r0 != r5) goto Le1
            java.lang.Long r6 = (java.lang.Long) r6
            long r5 = r6.longValue()
            r4.f72047w0 = r5
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> Lde
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> Lde
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lde
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        Lde:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lde
            throw r5
        Le1:
            r0 = 190(0xbe, float:2.66E-43)
            if (r0 != r5) goto Lfc
            java.lang.String r6 = (java.lang.String) r6
            r4.f72036l0 = r6
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> Lf9
            r2 = 8192(0x2000, double:4.0474E-320)
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> Lf9
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf9
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        Lf9:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf9
            throw r5
        Lfc:
            r0 = 240(0xf0, float:3.36E-43)
            if (r0 != r5) goto L11b
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72021C0 = r5
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> L118
            r2 = 16384(0x4000, double:8.095E-320)
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> L118
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L118:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L118
            throw r5
        L11b:
            r0 = 424(0x1a8, float:5.94E-43)
            if (r0 != r5) goto L137
            java.lang.String r6 = (java.lang.String) r6
            r4.f72043s0 = r6
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> L134
            r2 = 32768(0x8000, double:1.61895E-319)
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> L134
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L134
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L134:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L134
            throw r5
        L137:
            r0 = 407(0x197, float:5.7E-43)
            if (r0 != r5) goto L153
            java.lang.String r6 = (java.lang.String) r6
            r4.f72048x0 = r6
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> L150
            r2 = 65536(0x10000, double:3.2379E-319)
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> L150
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L150
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L150:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L150
            throw r5
        L153:
            r0 = 323(0x143, float:4.53E-43)
            if (r0 != r5) goto L15c
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f72038n0 = r6
            return r1
        L15c:
            r0 = 28
            if (r0 != r5) goto L165
            com.apple.android.music.i0 r6 = (com.apple.android.music.EnumC3607i0) r6
            r4.f72039o0 = r6
            return r1
        L165:
            r0 = 131(0x83, float:1.84E-43)
            if (r0 != r5) goto L185
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72045u0 = r5
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> L182
            r2 = 524288(0x80000, double:2.590327E-318)
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> L182
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L182
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L182:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L182
            throw r5
        L185:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r5) goto L1a1
            java.lang.String r6 = (java.lang.String) r6
            r4.f72041q0 = r6
            monitor-enter(r4)
            long r5 = r4.f72250D0     // Catch: java.lang.Throwable -> L19e
            r2 = 1048576(0x100000, double:5.180654E-318)
            long r5 = r5 | r2
            r4.f72250D0 = r5     // Catch: java.lang.Throwable -> L19e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19e
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L19e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19e
            throw r5
        L1a1:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r41 = this;
            r1 = r41
            monitor-enter(r41)
            long r2 = r1.f72250D0     // Catch: java.lang.Throwable -> L174
            r4 = 0
            r1.f72250D0 = r4     // Catch: java.lang.Throwable -> L174
            monitor-exit(r41)     // Catch: java.lang.Throwable -> L174
            boolean r0 = r1.f72020B0
            boolean r6 = r1.f72019A0
            java.lang.Boolean r7 = r1.f72049y0
            int r8 = r1.f72046v0
            java.lang.Boolean r9 = r1.f72050z0
            long r10 = r1.f72047w0
            java.lang.String r14 = r1.f72036l0
            boolean r12 = r1.f72021C0
            java.lang.String r13 = r1.f72043s0
            java.lang.String r15 = r1.f72048x0
            r23 = r4
            int r4 = r1.f72045u0
            java.lang.String r5 = r1.f72041q0
            r25 = 2097160(0x200008, double:1.0361347E-317)
            long r16 = r2 & r25
            int r16 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            r17 = 0
            r18 = r2
            if (r16 == 0) goto L4e
            r2 = 1
            if (r0 != r2) goto L35
            goto L37
        L35:
            r2 = r17
        L37:
            if (r16 == 0) goto L45
            if (r2 == 0) goto L41
            r20 = 134217728(0x8000000, double:6.63123685E-316)
        L3e:
            long r18 = r18 | r20
            goto L45
        L41:
            r20 = 67108864(0x4000000, double:3.3156184E-316)
            goto L3e
        L45:
            if (r2 == 0) goto L4a
            r0 = r17
            goto L4b
        L4a:
            r0 = 4
        L4b:
            r2 = r18
            goto L50
        L4e:
            r0 = r17
        L50:
            r27 = 2097184(0x200020, double:1.0361466E-317)
            long r18 = r2 & r27
            int r16 = (r18 > r23 ? 1 : (r18 == r23 ? 0 : -1))
            r18 = 8
            if (r16 == 0) goto L7e
            boolean r7 = androidx.databinding.ViewDataBinding.f0(r7)
            if (r16 == 0) goto L6d
            if (r7 == 0) goto L69
            r19 = 570425344(0x22000000, double:2.81827566E-315)
        L66:
            long r2 = r2 | r19
            goto L6d
        L69:
            r19 = 285212672(0x11000000, double:1.40913783E-315)
            goto L66
        L6d:
            if (r7 == 0) goto L72
            r16 = r18
            goto L74
        L72:
            r16 = r17
        L74:
            if (r7 == 0) goto L79
            r7 = r17
            goto L7b
        L79:
            r7 = r18
        L7b:
            r29 = r16
            goto L82
        L7e:
            r7 = r17
            r29 = r7
        L82:
            r30 = 2097664(0x200200, double:1.0363837E-317)
            long r19 = r2 & r30
            int r16 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r16 == 0) goto L90
            boolean r9 = androidx.databinding.ViewDataBinding.f0(r9)
            goto L92
        L90:
            r9 = r17
        L92:
            r32 = 2113536(0x204000, double:1.0442255E-317)
            long r19 = r2 & r32
            int r16 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r16 == 0) goto Lae
            if (r16 == 0) goto La9
            if (r12 == 0) goto La5
            r19 = 8388608(0x800000, double:4.144523E-317)
        La2:
            long r2 = r2 | r19
            goto La9
        La5:
            r19 = 4194304(0x400000, double:2.0722615E-317)
            goto La2
        La9:
            if (r12 == 0) goto Lac
            goto Lae
        Lac:
            r17 = r18
        Lae:
            r34 = r17
            r16 = 2129920(0x208000, double:1.0523203E-317)
            long r16 = r2 & r16
            int r35 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            r16 = 2162688(0x210000, double:1.06851E-317)
            long r16 = r2 & r16
            int r36 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            r16 = 2105344(0x202000, double:1.040178E-317)
            long r16 = r2 & r16
            int r16 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            r37 = r2
            if (r16 == 0) goto Lf6
            androidx.databinding.f r2 = r1.f30570k
            q8.w0 r2 = (p338q8.InterfaceC6171w0) r2
            r3 = r13
            com.apple.android.music.common.CustomImageView r13 = r1.f72024Z
            r19 = 0
            r20 = 0
            r16 = r15
            r15 = 0
            r17 = r16
            r16 = 0
            r18 = r17
            r17 = 0
            r21 = r18
            r18 = 0
            r22 = r21
            r21 = 0
            r39 = r22
            r22 = 0
            r40 = r12
            r12 = r2
            r2 = r40
            r40 = r39
            p338q8.G0.n(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            goto Lfa
        Lf6:
            r2 = r12
            r3 = r13
            r40 = r15
        Lfa:
            long r12 = r37 & r32
            int r12 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r12 == 0) goto L10c
            com.apple.android.music.common.views.ContentArtDancingBarView r12 = r1.f72026b0
            r13 = r34
            r12.setVisibility(r13)
            com.apple.android.music.common.views.ContentArtDancingBarView r12 = r1.f72026b0
            r12.setPlaying(r2)
        L10c:
            long r12 = r37 & r25
            int r2 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r2 == 0) goto L117
            android.widget.ImageView r2 = r1.f72027c0
            r2.setVisibility(r0)
        L117:
            long r12 = r37 & r27
            int r0 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r0 == 0) goto L129
            com.apple.android.music.common.views.TintableImageView r0 = r1.f72028d0
            r2 = r29
            r0.setVisibility(r2)
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f72030f0
            r0.setVisibility(r7)
        L129:
            long r12 = r37 & r30
            int r0 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r0 == 0) goto L134
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f72030f0
            I2.a.a(r0, r9)
        L134:
            if (r35 == 0) goto L13b
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72032h0
            I2.e.a(r0, r3)
        L13b:
            r2 = 2625792(0x281100, double:1.2973136E-317)
            long r2 = r37 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L149
            com.apple.android.music.common.SwipingTrackActionButton r0 = r1.f72033i0
            com.apple.android.music.common.SwipingAddDownloadStateButton.d(r0, r8, r4, r10)
        L149:
            r2 = 3145728(0x300000, double:1.554196E-317)
            long r2 = r37 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L157
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72034j0
            I2.e.a(r0, r5)
        L157:
            r2 = 3145744(0x300010, double:1.554204E-317)
            long r2 = r37 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L165
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72034j0
            p338q8.T1.b(r0, r6, r5)
        L165:
            if (r36 == 0) goto L16e
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72035k0
            r2 = r40
            I2.e.a(r0, r2)
        L16e:
            q8.Rd r0 = r1.f72031g0
            r0.m()
            return
        L174:
            r0 = move-exception
            monitor-exit(r41)     // Catch: java.lang.Throwable -> L174
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72250D0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Rd r4 = r4.f72031g0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 2097152(0x200000, double:1.036131E-317)
            r2.f72250D0 = r0     // Catch: java.lang.Throwable -> L10
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            q8.Rd r0 = r2.f72031g0
            r0.x()
            r2.b0()
            return
        L10:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            throw r0
    }
}
