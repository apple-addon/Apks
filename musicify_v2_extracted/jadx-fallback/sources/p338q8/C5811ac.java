package p338q8;

/* JADX INFO: renamed from: q8.ac, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5811ac extends p338q8.Zb {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71851w0 = null;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final p338q8.O7 f71852u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f71853v0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 2
            r0.<init>(r1)
            p338q8.C5811ac.f71851w0 = r0
            java.lang.String r1 = "large_list_d2_station_param_basic_types"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131559394(0x7f0d03e2, float:1.874413E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5811ac(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5811ac.f71851w0
            r1 = 2
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r1, r0, r2)
            r5 = 0
            r11 = 0
            r8 = 0
            r9 = 0
            r7 = 0
            r10 = 0
            r3 = r12
            r6 = r13
            r4 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r12 = -1
            r3.f71853v0 = r12
            r12 = 1
            r12 = r0[r12]
            q8.O7 r12 = (p338q8.O7) r12
            r3.f71852u0 = r12
            if (r12 == 0) goto L23
            r12.l = r3
        L23:
            r12 = 0
            r12 = r0[r12]
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            r12.setTag(r2)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r12, r3)
            r3.x()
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
            long r3 = r2.f71853v0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71853v0 = r3     // Catch: java.lang.Throwable -> L12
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
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71748d0 = r6
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r6) goto L3f
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71763s0 = r6
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 80
            if (r1 != r6) goto L5a
            java.lang.String r7 = (java.lang.String) r7
            r5.f71750f0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L57
            r2 = 8
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r1 = 209(0xd1, float:2.93E-43)
            if (r1 != r6) goto L79
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71751g0 = r6
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L76
            r2 = 16
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            r1 = 41
            if (r1 != r6) goto L94
            java.util.List r7 = (java.util.List) r7
            r5.f71764t0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L91
            r2 = 32
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L91
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L91
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L91:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L91
            throw r6
        L94:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r6) goto Laf
            java.lang.String r7 = (java.lang.String) r7
            r5.f71758n0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> Lac
            r2 = 64
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lac
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lac:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lac
            throw r6
        Laf:
            r1 = 68
            if (r1 != r6) goto Lca
            java.lang.String r7 = (java.lang.String) r7
            r5.f71755k0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> Lc7
            r2 = 128(0x80, double:6.3E-322)
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lc7
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lc7:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lc7
            throw r6
        Lca:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r6) goto Le5
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f71753i0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> Le2
            r2 = 256(0x100, double:1.265E-321)
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> Le2
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le2
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Le2:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le2
            throw r6
        Le5:
            r1 = 26
            if (r1 != r6) goto L100
            java.lang.String r7 = (java.lang.String) r7
            r5.f71752h0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> Lfd
            r2 = 512(0x200, double:2.53E-321)
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> Lfd
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lfd
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lfd:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lfd
            throw r6
        L100:
            r1 = 28
            if (r1 != r6) goto L11b
            com.apple.android.music.i0 r7 = (com.apple.android.music.EnumC3607i0) r7
            r5.f71754j0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L118
            r2 = 1024(0x400, double:5.06E-321)
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L118
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L118
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L118:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L118
            throw r6
        L11b:
            r1 = 392(0x188, float:5.5E-43)
            if (r1 != r6) goto L136
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f71761q0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L133
            r2 = 2048(0x800, double:1.012E-320)
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L133
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L133
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L133:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L133
            throw r6
        L136:
            r1 = 71
            if (r1 != r6) goto L151
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f71756l0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L14e
            r2 = 4096(0x1000, double:2.0237E-320)
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L14e
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L14e
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L14e:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L14e
            throw r6
        L151:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r6) goto L16c
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f71762r0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L169
            r2 = 8192(0x2000, double:4.0474E-320)
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L169
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L169
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L169:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L169
            throw r6
        L16c:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r6) goto L187
            java.lang.String r7 = (java.lang.String) r7
            r5.f71757m0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L184
            r2 = 16384(0x4000, double:8.095E-320)
            long r6 = r6 | r2
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L184
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L184
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L184:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L184
            throw r6
        L187:
            r1 = 0
            r2 = 191(0xbf, float:2.68E-43)
            if (r2 != r6) goto L1a6
            androidx.lifecycle.H r7 = (androidx.lifecycle.H) r7
            r5.m0(r1, r7)
            r5.f71749e0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L1a3
            r3 = 1
            long r6 = r6 | r3
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L1a3
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1a3
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L1a3:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1a3
            throw r6
        L1a6:
            r2 = 427(0x1ab, float:5.98E-43)
            if (r2 != r6) goto L1c2
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f71759o0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L1bf
            r3 = 32768(0x8000, double:1.61895E-319)
            long r6 = r6 | r3
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L1bf
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1bf
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L1bf:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1bf
            throw r6
        L1c2:
            r2 = 391(0x187, float:5.48E-43)
            if (r2 != r6) goto L1de
            java.lang.String r7 = (java.lang.String) r7
            r5.f71760p0 = r7
            monitor-enter(r5)
            long r6 = r5.f71853v0     // Catch: java.lang.Throwable -> L1db
            r3 = 65536(0x10000, double:3.2379E-319)
            long r6 = r6 | r3
            r5.f71853v0 = r6     // Catch: java.lang.Throwable -> L1db
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1db
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L1db:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1db
            throw r6
        L1de:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r40 = this;
            r1 = r40
            monitor-enter(r40)
            long r2 = r1.f71853v0     // Catch: java.lang.Throwable -> L13a
            r4 = 0
            r1.f71853v0 = r4     // Catch: java.lang.Throwable -> L13a
            monitor-exit(r40)     // Catch: java.lang.Throwable -> L13a
            int r0 = r1.f71748d0
            boolean r6 = r1.f71763s0
            java.lang.String r7 = r1.f71750f0
            boolean r8 = r1.f71751g0
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r9 = r1.f71764t0
            java.lang.String r10 = r1.f71758n0
            java.lang.String r11 = r1.f71755k0
            java.lang.Integer r12 = r1.f71753i0
            java.lang.String r13 = r1.f71752h0
            com.apple.android.music.i0 r14 = r1.f71754j0
            java.lang.Integer r15 = r1.f71761q0
            r16 = r4
            java.lang.Integer r4 = r1.f71756l0
            java.lang.Integer r5 = r1.f71762r0
            r18 = r2
            java.lang.String r2 = r1.f71757m0
            androidx.lifecycle.H<java.lang.String[]> r3 = r1.f71749e0
            r20 = r9
            java.lang.Integer r9 = r1.f71759o0
            r21 = r6
            java.lang.String r6 = r1.f71760p0
            r22 = 131074(0x20002, double:6.4759E-319)
            long r22 = r18 & r22
            int r22 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            r23 = 131076(0x20004, double:6.476E-319)
            long r23 = r18 & r23
            int r23 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
            r24 = 131080(0x20008, double:6.4762E-319)
            long r24 = r18 & r24
            int r24 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
            r25 = 131088(0x20010, double:6.4766E-319)
            long r25 = r18 & r25
            int r25 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            r26 = 131104(0x20020, double:6.4774E-319)
            long r26 = r18 & r26
            int r26 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            r27 = 131136(0x20040, double:6.479E-319)
            long r27 = r18 & r27
            int r27 = (r27 > r16 ? 1 : (r27 == r16 ? 0 : -1))
            r28 = 131200(0x20080, double:6.48214E-319)
            long r28 = r18 & r28
            int r28 = (r28 > r16 ? 1 : (r28 == r16 ? 0 : -1))
            r29 = 131328(0x20100, double:6.48847E-319)
            long r29 = r18 & r29
            int r29 = (r29 > r16 ? 1 : (r29 == r16 ? 0 : -1))
            r30 = 131584(0x20200, double:6.5011E-319)
            long r30 = r18 & r30
            int r30 = (r30 > r16 ? 1 : (r30 == r16 ? 0 : -1))
            r31 = 132096(0x20400, double:6.5264E-319)
            long r31 = r18 & r31
            int r31 = (r31 > r16 ? 1 : (r31 == r16 ? 0 : -1))
            r32 = 133120(0x20800, double:6.577E-319)
            long r32 = r18 & r32
            int r32 = (r32 > r16 ? 1 : (r32 == r16 ? 0 : -1))
            r33 = 135168(0x21000, double:6.6782E-319)
            long r33 = r18 & r33
            int r33 = (r33 > r16 ? 1 : (r33 == r16 ? 0 : -1))
            r34 = 139264(0x22000, double:6.88056E-319)
            long r34 = r18 & r34
            int r34 = (r34 > r16 ? 1 : (r34 == r16 ? 0 : -1))
            r35 = 147456(0x24000, double:7.2853E-319)
            long r35 = r18 & r35
            int r35 = (r35 > r16 ? 1 : (r35 == r16 ? 0 : -1))
            r36 = 131073(0x20001, double:6.47587E-319)
            long r36 = r18 & r36
            int r36 = (r36 > r16 ? 1 : (r36 == r16 ? 0 : -1))
            if (r36 == 0) goto La7
            if (r3 == 0) goto La7
            java.lang.Object r37 = r3.getValue()
            java.lang.String[] r37 = (java.lang.String[]) r37
        La7:
            r37 = 163840(0x28000, double:8.09477E-319)
            long r37 = r18 & r37
            int r37 = (r37 > r16 ? 1 : (r37 == r16 ? 0 : -1))
            r38 = 196608(0x30000, double:9.71373E-319)
            long r18 = r18 & r38
            int r16 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            r17 = r5
            if (r22 == 0) goto Lbe
            q8.O7 r5 = r1.f71852u0
            r5.setPosition(r0)
        Lbe:
            if (r36 == 0) goto Lc5
            q8.O7 r0 = r1.f71852u0
            r0.t0(r3)
        Lc5:
            if (r24 == 0) goto Lcc
            q8.O7 r0 = r1.f71852u0
            r0.r0(r7)
        Lcc:
            if (r25 == 0) goto Ld3
            q8.O7 r0 = r1.f71852u0
            r0.u0(r8)
        Ld3:
            if (r30 == 0) goto Lda
            q8.O7 r0 = r1.f71852u0
            r0.setArtworkBGColor(r13)
        Lda:
            if (r29 == 0) goto Le1
            q8.O7 r0 = r1.f71852u0
            r0.w0(r12)
        Le1:
            if (r31 == 0) goto Le8
            q8.O7 r0 = r1.f71852u0
            r0.o0(r14)
        Le8:
            if (r28 == 0) goto Lef
            q8.O7 r0 = r1.f71852u0
            r0.setCaption(r11)
        Lef:
            if (r33 == 0) goto Lf6
            q8.O7 r0 = r1.f71852u0
            r0.q0(r4)
        Lf6:
            if (r35 == 0) goto Lfd
            q8.O7 r0 = r1.f71852u0
            r0.setTitle(r2)
        Lfd:
            if (r27 == 0) goto L104
            q8.O7 r0 = r1.f71852u0
            r0.A0(r10)
        L104:
            if (r37 == 0) goto L10b
            q8.O7 r0 = r1.f71852u0
            r0.B0(r9)
        L10b:
            if (r16 == 0) goto L112
            q8.O7 r0 = r1.f71852u0
            r0.x0(r6)
        L112:
            if (r32 == 0) goto L119
            q8.O7 r0 = r1.f71852u0
            r0.y0(r15)
        L119:
            if (r34 == 0) goto L122
            q8.O7 r0 = r1.f71852u0
            r2 = r17
            r0.s0(r2)
        L122:
            if (r23 == 0) goto L12b
            q8.O7 r0 = r1.f71852u0
            r2 = r21
            r0.v0(r2)
        L12b:
            if (r26 == 0) goto L134
            q8.O7 r0 = r1.f71852u0
            r2 = r20
            r0.p0(r2)
        L134:
            q8.O7 r0 = r1.f71852u0
            r0.m()
            return
        L13a:
            r0 = move-exception
            monitor-exit(r40)     // Catch: java.lang.Throwable -> L13a
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71853v0     // Catch: java.lang.Throwable -> Lc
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
            q8.O7 r4 = r4.f71852u0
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
            r0 = 131072(0x20000, double:6.4758E-319)
            r2.f71853v0 = r0     // Catch: java.lang.Throwable -> L10
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            q8.O7 r0 = r2.f71852u0
            r0.x()
            r2.b0()
            return
        L10:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            throw r0
    }
}
