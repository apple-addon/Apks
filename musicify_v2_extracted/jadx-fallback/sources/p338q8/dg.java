package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class dg extends p338q8.cg implements U8.d.a {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72185p0 = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72186q0 = null;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final android.widget.FrameLayout f72187m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final U8.d f72188n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f72189o0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.dg.f72185p0 = r0
            java.lang.String r1 = "download_progress_button"
            java.lang.String r2 = "view_waiting_ring"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 3
            r3 = 4
            int[] r2 = new int[]{r2, r3}
            r3 = 2131558914(0x7f0d0202, float:1.8743157E38)
            r4 = 2131560372(0x7f0d07b4, float:1.8746114E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.dg.f72186q0 = r0
            r1 = 2131361891(0x7f0a0063, float:1.8343547E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public dg(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.dg.f72185p0
            android.util.SparseIntArray r1 = p338q8.dg.f72186q0
            r2 = 5
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r2, r0, r1)
            r1 = 1
            r1 = r0[r1]
            r5 = r1
            com.apple.android.music.common.views.TintableImageView r5 = (com.apple.android.music.common.views.TintableImageView) r5
            androidx.databinding.p r6 = new androidx.databinding.p
            r1 = 2
            r1 = r0[r1]
            android.view.ViewStub r1 = (android.view.ViewStub) r1
            r6.<init>(r1)
            r1 = 4
            r1 = r0[r1]
            r7 = r1
            q8.gg r7 = (p338q8.gg) r7
            r1 = 3
            r1 = r0[r1]
            r8 = r1
            q8.b3 r8 = (p338q8.AbstractC5819b3) r8
            r2 = r9
            r3 = r10
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r9 = -1
            r2.f72189o0 = r9
            java.lang.Class<q8.w0> r9 = p338q8.InterfaceC6171w0.class
            r2.k(r9)
            com.apple.android.music.common.views.TintableImageView r9 = r2.f72079X
            r10 = 0
            r9.setTag(r10)
            androidx.databinding.p r9 = r2.f72080Y
            r9.f30598e = r2
            q8.gg r9 = r2.f72081Z
            if (r9 == 0) goto L44
            r9.l = r2
        L44:
            q8.b3 r9 = r2.f72082a0
            if (r9 == 0) goto L4a
            r9.l = r2
        L4a:
            r9 = 0
            r9 = r0[r9]
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r2.f72187m0 = r9
            r9.setTag(r10)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r9, r2)
            U8.d r9 = new U8.d
            r9.<init>(r2)
            r2.f72188n0 = r9
            r2.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L2b
            if (r4 == r0) goto L1a
            r1 = 2
            if (r4 == r1) goto L9
            goto L3c
        L9:
            q8.gg r6 = (p338q8.gg) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f72189o0     // Catch: java.lang.Throwable -> L17
            r1 = 4
            long r4 = r4 | r1
            r3.f72189o0 = r4     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            return r0
        L17:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
        L1a:
            com.apple.android.music.model.BaseContentItem r6 = (com.apple.android.music.model.BaseContentItem) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f72189o0     // Catch: java.lang.Throwable -> L28
            r1 = 2
            long r4 = r4 | r1
            r3.f72189o0 = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            return r0
        L28:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r4
        L2b:
            q8.b3 r6 = (p338q8.AbstractC5819b3) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f72189o0     // Catch: java.lang.Throwable -> L39
            r1 = 1
            long r4 = r4 | r1
            r3.f72189o0 = r4     // Catch: java.lang.Throwable -> L39
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            return r0
        L39:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            throw r4
        L3c:
            r3 = 0
            return r3
    }

    @Override // U8.d.a
    public final boolean h(android.view.View r1, android.view.MotionEvent r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72085d0 = r5
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> L1d
            r2 = 8
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> L1d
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
            r4.f72091j0 = r5
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> L3c
            r2 = 16
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> L3c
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
            r4.f72086e0 = r5
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> L5b
            r2 = 32
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> L5b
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
            r4.f72088g0 = r5
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> L7a
            r2 = 64
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L7a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7a
            throw r5
        L7d:
            r1 = 343(0x157, float:4.8E-43)
            if (r1 != r5) goto L9c
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f72087f0 = r5
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> L99
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> L99
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L99
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L99:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L99
            throw r5
        L9c:
            r1 = 233(0xe9, float:3.27E-43)
            if (r1 != r5) goto Lbb
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72089h0 = r5
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> Lb8
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lb8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb8
            throw r5
        Lbb:
            r1 = 92
            if (r1 != r5) goto Ld9
            com.apple.android.music.model.BaseContentItem r6 = (com.apple.android.music.model.BaseContentItem) r6
            r4.n0(r0, r6)
            r4.f72083b0 = r6
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> Ld6
            r2 = 2
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> Ld6
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld6
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Ld6:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld6
            throw r5
        Ld9:
            r1 = 206(0xce, float:2.89E-43)
            if (r1 != r5) goto Lf8
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72093l0 = r5
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> Lf5
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> Lf5
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf5
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lf5:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf5
            throw r5
        Lf8:
            r1 = 257(0x101, float:3.6E-43)
            if (r1 != r5) goto L117
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72092k0 = r5
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> L114
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> L114
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L114
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L114:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L114
            throw r5
        L117:
            r1 = 202(0xca, float:2.83E-43)
            if (r1 != r5) goto L136
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72090i0 = r5
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> L133
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> L133
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L133:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            throw r5
        L136:
            r1 = 95
            if (r1 != r5) goto L151
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f72084c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72189o0     // Catch: java.lang.Throwable -> L14e
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f72189o0 = r5     // Catch: java.lang.Throwable -> L14e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L14e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14e
            throw r5
        L151:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r37 = this;
            r1 = r37
            monitor-enter(r37)
            long r2 = r1.f72189o0     // Catch: java.lang.Throwable -> L310
            r4 = 0
            r1.f72189o0 = r4     // Catch: java.lang.Throwable -> L310
            monitor-exit(r37)     // Catch: java.lang.Throwable -> L310
            boolean r0 = r1.f72085d0
            boolean r6 = r1.f72091j0
            boolean r7 = r1.f72086e0
            int r8 = r1.f72088g0
            float r9 = r1.f72087f0
            boolean r10 = r1.f72089h0
            com.apple.android.music.model.BaseContentItem r11 = r1.f72083b0
            boolean r12 = r1.f72093l0
            boolean r13 = r1.f72092k0
            boolean r14 = r1.f72090i0
            com.apple.android.music.common.R0 r15 = r1.f72084c0
            r16 = 8242(0x2032, double:4.072E-320)
            long r18 = r2 & r16
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r19 = 16384(0x4000, double:8.095E-320)
            if (r18 == 0) goto L36
            if (r18 == 0) goto L36
            if (r6 == 0) goto L34
            r21 = 32768(0x8000, double:1.61895E-319)
            long r2 = r2 | r21
            goto L36
        L34:
            long r2 = r2 | r19
        L36:
            r21 = 8362(0x20aa, double:4.1314E-320)
            long r23 = r2 & r21
            int r18 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            r23 = r4
            if (r18 == 0) goto L7b
            boolean r25 = com.apple.android.music.common.TrackActionButton.j(r11, r0, r7, r9)
            boolean r26 = com.apple.android.music.common.TrackActionButton.k(r11, r0, r7, r9)
            if (r18 == 0) goto L56
            if (r25 == 0) goto L52
            r27 = 8388608(0x800000, double:4.144523E-317)
        L4f:
            long r2 = r2 | r27
            goto L56
        L52:
            r27 = 4194304(0x400000, double:2.0722615E-317)
            goto L4f
        L56:
            long r27 = r2 & r21
            int r18 = (r27 > r23 ? 1 : (r27 == r23 ? 0 : -1))
            if (r18 == 0) goto L68
            if (r26 == 0) goto L64
            r27 = 524288(0x80000, double:2.590327E-318)
        L61:
            long r2 = r2 | r27
            goto L68
        L64:
            r27 = 262144(0x40000, double:1.295163E-318)
            goto L61
        L68:
            if (r25 == 0) goto L6d
            r18 = 0
            goto L6f
        L6d:
            r18 = 8
        L6f:
            if (r26 == 0) goto L74
            r25 = 0
            goto L76
        L74:
            r25 = 8
        L76:
            r5 = r18
            r29 = r25
            goto L7e
        L7b:
            r5 = 0
            r29 = 0
        L7e:
            r25 = 9258(0x242a, double:4.574E-320)
            long r27 = r2 & r25
            int r27 = (r27 > r23 ? 1 : (r27 == r23 ? 0 : -1))
            r28 = 1
            if (r27 == 0) goto L130
            int r30 = com.apple.android.music.common.TrackActionButton.f40705x
            if (r13 == 0) goto Le8
            if (r11 == 0) goto Lde
            t8.e r4 = p398t8.e.a()
            long r31 = r11.getPersistentId()
            r33 = r2
            java.lang.String r2 = java.lang.Long.toString(r31)
            boolean r2 = r4.b(r2)
            if (r2 == 0) goto La3
            goto Laf
        La3:
            boolean r2 = r11.isDownloading()
            if (r2 == 0) goto Lb2
            boolean r2 = com.apple.android.music.download.controller.a.m()
            if (r2 == 0) goto Lb2
        Laf:
            r2 = r28
            goto Le1
        Lb2:
            boolean r2 = r11.isDownloaded()
            if (r2 == 0) goto Lb9
            goto Laf
        Lb9:
            int r2 = r11.getContentType()
            if (r2 == 0) goto Ld9
            boolean r2 = r11.isLoading()
            if (r2 != 0) goto Ld9
            boolean r2 = r11.isDownloading()
            if (r2 != 0) goto Ld9
            if (r7 != 0) goto Ld9
            boolean r2 = r11.isDownloaded()
            if (r2 == 0) goto Laf
            boolean r2 = r11.isInLibrary()
            if (r2 == 0) goto Laf
        Ld9:
            if (r0 == 0) goto Ldc
            goto Laf
        Ldc:
            r2 = 0
            goto Le1
        Lde:
            r33 = r2
            goto Laf
        Le1:
            r11.getTitle()
            r11.getPersistentId()
            goto L114
        Le8:
            r33 = r2
            if (r11 == 0) goto L105
            long r2 = r11.getPersistentId()
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 <= 0) goto L105
            t8.e r2 = p398t8.e.a()
            long r3 = r11.getPersistentId()
            java.lang.String r3 = java.lang.Long.toString(r3)
            boolean r2 = r2.c(r3)
            goto L106
        L105:
            r2 = 0
        L106:
            if (r11 == 0) goto L113
            boolean r3 = r11.isDownloaded()
            if (r3 != 0) goto L110
            if (r2 == 0) goto L113
        L110:
            r2 = r28
            goto L114
        L113:
            r2 = 0
        L114:
            if (r27 == 0) goto L122
            if (r2 == 0) goto L11e
            r3 = 131072(0x20000, double:6.4758E-319)
        L11b:
            long r3 = r33 | r3
            goto L124
        L11e:
            r3 = 65536(0x10000, double:3.2379E-319)
            goto L11b
        L122:
            r3 = r33
        L124:
            if (r2 == 0) goto L128
            r2 = 0
            goto L12a
        L128:
            r2 = 8
        L12a:
            r35 = r3
            r4 = r2
            r2 = r35
            goto L133
        L130:
            r33 = r2
            r4 = 0
        L133:
            long r19 = r2 & r19
            int r19 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r19 == 0) goto L157
            int r19 = com.apple.android.music.common.TrackActionButton.f40705x
            if (r7 == 0) goto L157
            r19 = r2
            int r2 = r11.getContentType()
            r3 = 3
            if (r2 == r3) goto L159
            r3 = 4
            if (r2 == r3) goto L159
            r3 = 5
            if (r2 == r3) goto L159
            r3 = 33
            if (r2 == r3) goto L159
            r3 = 35
            if (r2 == r3) goto L159
            r2 = r28
            goto L15a
        L157:
            r19 = r2
        L159:
            r2 = 0
        L15a:
            long r31 = r19 & r16
            int r3 = (r31 > r23 ? 1 : (r31 == r23 ? 0 : -1))
            if (r3 == 0) goto L17f
            if (r6 == 0) goto L163
            goto L165
        L163:
            r28 = r2
        L165:
            if (r3 == 0) goto L173
            if (r28 == 0) goto L16f
            r2 = 2097152(0x200000, double:1.036131E-317)
        L16c:
            long r2 = r19 | r2
            goto L175
        L16f:
            r2 = 1048576(0x100000, double:5.180654E-318)
            goto L16c
        L173:
            r2 = r19
        L175:
            if (r28 == 0) goto L17a
            r18 = 0
            goto L17c
        L17a:
            r18 = 8
        L17c:
            r6 = r18
            goto L182
        L17f:
            r2 = r19
            r6 = 0
        L182:
            r18 = 8192(0x2000, double:4.0474E-320)
            long r18 = r2 & r18
            int r18 = (r18 > r23 ? 1 : (r18 == r23 ? 0 : -1))
            if (r18 == 0) goto L194
            r18 = r2
            com.apple.android.music.common.views.TintableImageView r2 = r1.f72079X
            U8.d r3 = r1.f72188n0
            r2.setOnTouchListener(r3)
            goto L196
        L194:
            r18 = r2
        L196:
            long r2 = r18 & r25
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L1b4
            com.apple.android.music.common.views.TintableImageView r2 = r1.f72079X
            r2.setVisibility(r4)
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.TintableImageView r3 = r1.f72079X
            if (r7 == 0) goto L1b1
            r4 = 8
            r3.setVisibility(r4)
            goto L1b4
        L1b1:
            r2.K(r3, r11, r0, r13)
        L1b4:
            r2 = 8224(0x2020, double:4.063E-320)
            long r2 = r18 & r2
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L1db
            androidx.databinding.p r2 = r1.f72080Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L1d1
            androidx.databinding.p r2 = r1.f72080Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r7)
            r4 = 13
            r2.j0(r4, r3)
        L1d1:
            q8.gg r2 = r1.f72081Z
            r2.o0(r7)
            q8.b3 r2 = r1.f72082a0
            r2.o0(r7)
        L1db:
            r2 = 8194(0x2002, double:4.0484E-320)
            long r2 = r18 & r2
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L1fe
            androidx.databinding.p r2 = r1.f72080Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L1f4
            androidx.databinding.p r2 = r1.f72080Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            r3 = 75
            r2.j0(r3, r11)
        L1f4:
            q8.gg r2 = r1.f72081Z
            r2.r0(r11)
            q8.b3 r2 = r1.f72082a0
            r2.r0(r11)
        L1fe:
            r2 = 8256(0x2040, double:4.079E-320)
            long r2 = r18 & r2
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L21b
            androidx.databinding.p r2 = r1.f72080Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L21b
            androidx.databinding.p r2 = r1.f72080Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            r4 = 76
            r2.j0(r4, r3)
        L21b:
            r2 = 12288(0x3000, double:6.071E-320)
            long r2 = r18 & r2
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L23e
            androidx.databinding.p r2 = r1.f72080Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L234
            androidx.databinding.p r2 = r1.f72080Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            r3 = 95
            r2.j0(r3, r15)
        L234:
            q8.gg r2 = r1.f72081Z
            r2.p0(r15)
            q8.b3 r2 = r1.f72082a0
            r2.p0(r15)
        L23e:
            r2 = 8200(0x2008, double:4.0513E-320)
            long r2 = r18 & r2
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L265
            androidx.databinding.p r2 = r1.f72080Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L25b
            androidx.databinding.p r2 = r1.f72080Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            r4 = 219(0xdb, float:3.07E-43)
            r2.j0(r4, r3)
        L25b:
            q8.gg r2 = r1.f72081Z
            r2.q0(r0)
            q8.b3 r2 = r1.f72082a0
            r2.q0(r0)
        L265:
            r2 = 8448(0x2100, double:4.174E-320)
            long r2 = r18 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L282
            androidx.databinding.p r0 = r1.f72080Y
            boolean r0 = r0.a()
            if (r0 == 0) goto L282
            androidx.databinding.p r0 = r1.f72080Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r10)
            r3 = 233(0xe9, float:3.27E-43)
            r0.j0(r3, r2)
        L282:
            r2 = 8704(0x2200, double:4.3003E-320)
            long r2 = r18 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L29f
            androidx.databinding.p r0 = r1.f72080Y
            boolean r0 = r0.a()
            if (r0 == 0) goto L29f
            androidx.databinding.p r0 = r1.f72080Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            r3 = 206(0xce, float:2.89E-43)
            r0.j0(r3, r2)
        L29f:
            long r2 = r18 & r16
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L2b4
            androidx.databinding.p r0 = r1.f72080Y
            boolean r0 = r0.a()
            if (r0 != 0) goto L2b4
            androidx.databinding.p r0 = r1.f72080Y
            android.view.ViewStub r0 = r0.f30594a
            r0.setVisibility(r6)
        L2b4:
            r2 = 8320(0x2080, double:4.1106E-320)
            long r2 = r18 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L2c6
            q8.gg r0 = r1.f72081Z
            r0.setProgress(r9)
            q8.b3 r0 = r1.f72082a0
            r0.setProgress(r9)
        L2c6:
            long r2 = r18 & r21
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L2dc
            q8.gg r0 = r1.f72081Z
            android.view.View r0 = r0.f30564d
            r2 = r29
            r0.setVisibility(r2)
            q8.b3 r0 = r1.f72082a0
            android.view.View r0 = r0.f30564d
            r0.setVisibility(r5)
        L2dc:
            r2 = 10240(0x2800, double:5.059E-320)
            long r2 = r18 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L2e9
            android.widget.FrameLayout r0 = r1.f72187m0
            r0.setClickable(r14)
        L2e9:
            r2 = 8226(0x2022, double:4.064E-320)
            long r2 = r18 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L2fc
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            android.widget.FrameLayout r2 = r1.f72187m0
            r0.h(r2, r11)
        L2fc:
            q8.b3 r0 = r1.f72082a0
            r0.m()
            q8.gg r0 = r1.f72081Z
            r0.m()
            androidx.databinding.p r0 = r1.f72080Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L30f
            r0.m()
        L30f:
            return
        L310:
            r0 = move-exception
            monitor-exit(r37)     // Catch: java.lang.Throwable -> L310
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72189o0     // Catch: java.lang.Throwable -> Lc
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
            q8.b3 r0 = r4.f72082a0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.gg r4 = r4.f72081Z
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
            r0 = 8192(0x2000, double:4.0474E-320)
            r2.f72189o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.b3 r0 = r2.f72082a0
            r0.x()
            q8.gg r0 = r2.f72081Z
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
