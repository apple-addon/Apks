package p338q8;

/* JADX INFO: renamed from: q8.dc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5862dc extends p338q8.AbstractC5845cc {

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72166E0 = null;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public long f72167D0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 2
            r0.<init>(r1)
            p338q8.C5862dc.f72166E0 = r0
            java.lang.String r1 = "swiping_chart_list_a2"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131560296(0x7f0d0768, float:1.874596E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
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
            q8.Rd r6 = (p338q8.Rd) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72167D0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72167D0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.ye r6 = (p338q8.AbstractC6219ye) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72167D0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f72167D0 = r4     // Catch: java.lang.Throwable -> L25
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
            r1 = 186(0xba, float:2.6E-43)
            if (r1 != r5) goto L1d
            java.lang.Float r6 = (java.lang.Float) r6
            r6.floatValue()
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L1a
            r2 = 4
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a
            throw r5
        L1d:
            r1 = 253(0xfd, float:3.55E-43)
            if (r1 != r5) goto L38
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f72050z0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L35
            r2 = 8
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L35
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L35:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            throw r5
        L38:
            r1 = 224(0xe0, float:3.14E-43)
            if (r1 != r5) goto L57
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72020B0 = r5
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L54
            r2 = 16
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L54
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L54
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L54:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L54
            throw r5
        L57:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L72
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f72042r0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L6f
            r2 = 32
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6f
            throw r5
        L72:
            r1 = 146(0x92, float:2.05E-43)
            if (r1 != r5) goto L8d
            java.lang.String r6 = (java.lang.String) r6
            r4.f72044t0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L8a
            r2 = 64
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L8a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8a
            throw r5
        L8d:
            r1 = 320(0x140, float:4.48E-43)
            if (r1 != r5) goto Lac
            java.lang.Long r6 = (java.lang.Long) r6
            long r5 = r6.longValue()
            r4.f72047w0 = r5
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> La9
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> La9
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La9
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La9:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La9
            throw r5
        Lac:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto Lc7
            java.lang.String r6 = (java.lang.String) r6
            r4.f72036l0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> Lc4
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> Lc4
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc4
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc4:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc4
            throw r5
        Lc7:
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r5) goto Le6
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72019A0 = r5
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> Le3
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> Le3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le3
            throw r5
        Le6:
            r1 = 240(0xf0, float:3.36E-43)
            if (r1 != r5) goto L105
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72021C0 = r5
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L102
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L102
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L102
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L102:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L102
            throw r5
        L105:
            r1 = 205(0xcd, float:2.87E-43)
            if (r1 != r5) goto L120
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f72049y0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L11d
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L11d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L11d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11d
            throw r5
        L120:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L13b
            java.lang.String r6 = (java.lang.String) r6
            r4.f72043s0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L138
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L138
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L138
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L138:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L138
            throw r5
        L13b:
            r1 = 68
            if (r1 != r5) goto L156
            java.lang.String r6 = (java.lang.String) r6
            r4.f72040p0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L153
            r2 = 8192(0x2000, double:4.0474E-320)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L153
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L153
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L153:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L153
            throw r5
        L156:
            r1 = 407(0x197, float:5.7E-43)
            if (r1 != r5) goto L15f
            java.lang.String r6 = (java.lang.String) r6
            r4.f72048x0 = r6
            return r0
        L15f:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L17b
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f72038n0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L178
            r2 = 32768(0x8000, double:1.61895E-319)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L178
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L178
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L178:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L178
            throw r5
        L17b:
            r1 = 26
            if (r1 != r5) goto L197
            java.lang.String r6 = (java.lang.String) r6
            r4.f72037m0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L194
            r2 = 65536(0x10000, double:3.2379E-319)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L194
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L194
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L194:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L194
            throw r5
        L197:
            r1 = 28
            if (r1 != r5) goto L1b3
            com.apple.android.music.i0 r6 = (com.apple.android.music.EnumC3607i0) r6
            r4.f72039o0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L1b0
            r2 = 131072(0x20000, double:6.4758E-319)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L1b0
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1b0
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1b0:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1b0
            throw r5
        L1b3:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto L1d3
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72045u0 = r5
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L1d0
            r2 = 262144(0x40000, double:1.295163E-318)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L1d0
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d0
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d0:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d0
            throw r5
        L1d3:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L1ef
            java.lang.String r6 = (java.lang.String) r6
            r4.f72041q0 = r6
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L1ec
            r2 = 524288(0x80000, double:2.590327E-318)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L1ec
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1ec
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1ec:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1ec
            throw r5
        L1ef:
            r1 = 56
            if (r1 != r5) goto L20f
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72046v0 = r5
            monitor-enter(r4)
            long r5 = r4.f72167D0     // Catch: java.lang.Throwable -> L20c
            r2 = 1048576(0x100000, double:5.180654E-318)
            long r5 = r5 | r2
            r4.f72167D0 = r5     // Catch: java.lang.Throwable -> L20c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L20c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L20c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L20c
            throw r5
        L20f:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r42 = this;
            r1 = r42
            monitor-enter(r42)
            long r2 = r1.f72167D0     // Catch: java.lang.Throwable -> L162
            r4 = 0
            r1.f72167D0 = r4     // Catch: java.lang.Throwable -> L162
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L162
            java.lang.Boolean r0 = r1.f72050z0
            boolean r6 = r1.f72020B0
            java.lang.Integer r7 = r1.f72042r0
            java.lang.String r8 = r1.f72044t0
            long r9 = r1.f72047w0
            java.lang.String r11 = r1.f72036l0
            boolean r12 = r1.f72019A0
            boolean r13 = r1.f72021C0
            java.lang.Boolean r14 = r1.f72049y0
            java.lang.String r15 = r1.f72043s0
            r16 = r4
            java.lang.String r4 = r1.f72040p0
            java.lang.Integer r5 = r1.f72038n0
            r18 = r2
            java.lang.String r2 = r1.f72037m0
            com.apple.android.music.i0 r3 = r1.f72039o0
            r20 = r14
            int r14 = r1.f72045u0
            r21 = r13
            java.lang.String r13 = r1.f72041q0
            r22 = r6
            int r6 = r1.f72046v0
            r23 = 2097156(0x200004, double:1.0361327E-317)
            long r23 = r18 & r23
            int r23 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
            r24 = 2097160(0x200008, double:1.0361347E-317)
            long r24 = r18 & r24
            int r24 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
            r25 = 2097168(0x200010, double:1.0361387E-317)
            long r25 = r18 & r25
            int r25 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            r26 = 2097184(0x200020, double:1.0361466E-317)
            long r26 = r18 & r26
            int r26 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            r27 = 2097216(0x200040, double:1.0361624E-317)
            long r27 = r18 & r27
            int r27 = (r27 > r16 ? 1 : (r27 == r16 ? 0 : -1))
            r28 = 2097280(0x200080, double:1.036194E-317)
            long r28 = r18 & r28
            int r28 = (r28 > r16 ? 1 : (r28 == r16 ? 0 : -1))
            r29 = 2097408(0x200100, double:1.036257E-317)
            long r29 = r18 & r29
            int r29 = (r29 > r16 ? 1 : (r29 == r16 ? 0 : -1))
            r30 = 2097664(0x200200, double:1.0363837E-317)
            long r30 = r18 & r30
            int r30 = (r30 > r16 ? 1 : (r30 == r16 ? 0 : -1))
            r31 = 2098176(0x200400, double:1.0366367E-317)
            long r31 = r18 & r31
            int r31 = (r31 > r16 ? 1 : (r31 == r16 ? 0 : -1))
            r32 = 2099200(0x200800, double:1.0371426E-317)
            long r32 = r18 & r32
            int r32 = (r32 > r16 ? 1 : (r32 == r16 ? 0 : -1))
            if (r32 == 0) goto L87
            boolean r20 = androidx.databinding.ViewDataBinding.f0(r20)
        L82:
            r33 = r12
            r12 = r20
            goto L8a
        L87:
            r20 = 0
            goto L82
        L8a:
            r34 = 2101248(0x201000, double:1.0381545E-317)
            long r34 = r18 & r34
            int r20 = (r34 > r16 ? 1 : (r34 == r16 ? 0 : -1))
            r34 = 2105344(0x202000, double:1.040178E-317)
            long r34 = r18 & r34
            int r34 = (r34 > r16 ? 1 : (r34 == r16 ? 0 : -1))
            r35 = 2129920(0x208000, double:1.0523203E-317)
            long r35 = r18 & r35
            int r35 = (r35 > r16 ? 1 : (r35 == r16 ? 0 : -1))
            r36 = 2162688(0x210000, double:1.06851E-317)
            long r36 = r18 & r36
            int r36 = (r36 > r16 ? 1 : (r36 == r16 ? 0 : -1))
            r37 = 2228224(0x220000, double:1.100889E-317)
            long r37 = r18 & r37
            int r37 = (r37 > r16 ? 1 : (r37 == r16 ? 0 : -1))
            r38 = 2359296(0x240000, double:1.165647E-317)
            long r38 = r18 & r38
            int r38 = (r38 > r16 ? 1 : (r38 == r16 ? 0 : -1))
            r39 = 2621440(0x280000, double:1.2951634E-317)
            long r39 = r18 & r39
            int r39 = (r39 > r16 ? 1 : (r39 == r16 ? 0 : -1))
            r40 = 3145728(0x300000, double:1.554196E-317)
            long r40 = r18 & r40
            int r40 = (r40 > r16 ? 1 : (r40 == r16 ? 0 : -1))
            if (r29 == 0) goto Lcc
            r29 = r0
            q8.ye r0 = r1.f72022X
            r0.setImageUrl(r11)
            goto Lce
        Lcc:
            r29 = r0
        Lce:
            if (r36 == 0) goto Ld5
            q8.ye r0 = r1.f72022X
            r0.setArtworkBGColor(r2)
        Ld5:
            if (r35 == 0) goto Ldc
            q8.ye r0 = r1.f72022X
            r0.y0(r5)
        Ldc:
            if (r37 == 0) goto Le3
            q8.ye r0 = r1.f72022X
            r0.o0(r3)
        Le3:
            if (r34 == 0) goto Lea
            q8.ye r0 = r1.f72022X
            r0.setCaption(r4)
        Lea:
            if (r39 == 0) goto Lf1
            q8.ye r0 = r1.f72022X
            r0.setTitle(r13)
        Lf1:
            if (r26 == 0) goto Lf8
            q8.ye r0 = r1.f72022X
            r0.A0(r7)
        Lf8:
            if (r20 == 0) goto Lff
            q8.ye r0 = r1.f72022X
            r0.B0(r15)
        Lff:
            if (r27 == 0) goto L106
            q8.ye r0 = r1.f72022X
            r0.r0(r8)
        L106:
            if (r38 == 0) goto L10d
            q8.ye r0 = r1.f72022X
            r0.q0(r14)
        L10d:
            if (r32 == 0) goto L114
            q8.ye r0 = r1.f72022X
            r0.t0(r12)
        L114:
            if (r23 == 0) goto L11b
            q8.ye r0 = r1.f72022X
            r0.getClass()
        L11b:
            if (r40 == 0) goto L122
            q8.ye r0 = r1.f72022X
            r0.p0(r6)
        L122:
            if (r28 == 0) goto L129
            q8.ye r0 = r1.f72022X
            r0.setPersistentId(r9)
        L129:
            r2 = 2097152(0x200000, double:1.036131E-317)
            long r2 = r18 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L138
            q8.ye r0 = r1.f72022X
            r2 = 1
            r0.s0(r2)
        L138:
            if (r24 == 0) goto L141
            q8.ye r0 = r1.f72022X
            r2 = r29
            r0.x0(r2)
        L141:
            if (r30 == 0) goto L14a
            q8.ye r0 = r1.f72022X
            r2 = r33
            r0.u0(r2)
        L14a:
            if (r25 == 0) goto L153
            q8.ye r0 = r1.f72022X
            r2 = r22
            r0.v0(r2)
        L153:
            if (r31 == 0) goto L15c
            q8.ye r0 = r1.f72022X
            r2 = r21
            r0.w0(r2)
        L15c:
            q8.ye r0 = r1.f72022X
            r0.m()
            return
        L162:
            r0 = move-exception
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L162
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72167D0     // Catch: java.lang.Throwable -> Lc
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
            q8.ye r4 = r4.f72022X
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
            r2.f72167D0 = r0     // Catch: java.lang.Throwable -> L10
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            q8.ye r0 = r2.f72022X
            r0.x()
            r2.b0()
            return
        L10:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            throw r0
    }
}
