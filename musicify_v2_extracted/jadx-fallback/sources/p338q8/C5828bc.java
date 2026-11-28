package p338q8;

/* JADX INFO: renamed from: q8.bc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5828bc extends p338q8.Zb {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71937w0 = null;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71938x0 = null;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final p338q8.Rd f71939u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f71940v0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 11
            r0.<init>(r1)
            p338q8.C5828bc.f71937w0 = r0
            java.lang.String r1 = "social_badges"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 7
            int[] r2 = new int[]{r2}
            r3 = 2131560271(0x7f0d074f, float:1.874591E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5828bc.f71938x0 = r0
            r1 = 2131364607(0x7f0a0aff, float:1.8349056E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362144(0x7f0a0160, float:1.834406E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363460(0x7f0a0684, float:1.834673E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public C5828bc(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5828bc.f71937w0
            android.util.SparseIntArray r1 = p338q8.C5828bc.f71938x0
            r2 = 11
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r2, r0, r1)
            r1 = 9
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r1 = 4
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 6
            r1 = r0[r1]
            r4 = r1
            android.view.View r4 = (android.view.View) r4
            r1 = 10
            r1 = r0[r1]
            android.widget.Space r1 = (android.widget.Space) r1
            r1 = 1
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r1 = 5
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 3
            r1 = r0[r1]
            r10 = r1
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r1 = 8
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r2 = r11
            r5 = r12
            r3 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r2.f71940v0 = r11
            com.apple.android.music.common.views.CustomTextView r11 = r2.f71742X
            r12 = 0
            r11.setTag(r12)
            com.apple.android.music.common.views.CustomTextView r11 = r2.f71743Y
            r11.setTag(r12)
            android.view.View r11 = r2.f71744Z
            r11.setTag(r12)
            com.apple.android.music.common.CustomImageView r11 = r2.f71745a0
            r11.setTag(r12)
            r11 = 0
            r11 = r0[r11]
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r11.setTag(r12)
            r11 = 7
            r11 = r0[r11]
            q8.Rd r11 = (p338q8.Rd) r11
            r2.f71939u0 = r11
            if (r11 == 0) goto L72
            r11.l = r2
        L72:
            com.apple.android.music.common.views.CustomTextView r11 = r2.f71746b0
            r11.setTag(r12)
            com.apple.android.music.common.views.CustomTextView r11 = r2.f71747c0
            r11.setTag(r12)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r3.setTag(r11, r2)
            r2.x()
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
            long r3 = r2.f71940v0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71940v0 = r3     // Catch: java.lang.Throwable -> L12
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
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71763s0 = r6
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 209(0xd1, float:2.93E-43)
            if (r1 != r6) goto L3f
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71751g0 = r6
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 41
            if (r1 != r6) goto L5a
            java.util.List r7 = (java.util.List) r7
            r5.f71764t0 = r7
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L57
            r2 = 8
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r1 = 68
            if (r1 != r6) goto L75
            java.lang.String r7 = (java.lang.String) r7
            r5.f71755k0 = r7
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L72
            r2 = 16
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L72
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L72:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            throw r6
        L75:
            r1 = 26
            if (r1 != r6) goto L90
            java.lang.String r7 = (java.lang.String) r7
            r5.f71752h0 = r7
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L8d
            r2 = 32
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L8d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8d
            throw r6
        L90:
            r1 = 392(0x188, float:5.5E-43)
            if (r1 != r6) goto Lab
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f71761q0 = r7
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> La8
            r2 = 64
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> La8
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La8
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        La8:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La8
            throw r6
        Lab:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto Lca
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71748d0 = r6
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> Lc7
            r2 = 128(0x80, double:6.3E-322)
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lc7
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lc7:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lc7
            throw r6
        Lca:
            r1 = 80
            if (r1 != r6) goto Le5
            java.lang.String r7 = (java.lang.String) r7
            r5.f71750f0 = r7
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> Le2
            r2 = 256(0x100, double:1.265E-321)
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> Le2
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le2
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Le2:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le2
            throw r6
        Le5:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r6) goto L100
            java.lang.String r7 = (java.lang.String) r7
            r5.f71758n0 = r7
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> Lfd
            r2 = 512(0x200, double:2.53E-321)
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> Lfd
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lfd
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lfd:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lfd
            throw r6
        L100:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r6) goto L11b
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f71753i0 = r7
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L118
            r2 = 1024(0x400, double:5.06E-321)
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L118
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L118
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L118:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L118
            throw r6
        L11b:
            r1 = 28
            if (r1 != r6) goto L136
            com.apple.android.music.i0 r7 = (com.apple.android.music.EnumC3607i0) r7
            r5.f71754j0 = r7
            monitor-enter(r5)
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L133
            r2 = 2048(0x800, double:1.012E-320)
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L133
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
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L14e
            r2 = 4096(0x1000, double:2.0237E-320)
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L14e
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
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L169
            r2 = 8192(0x2000, double:4.0474E-320)
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L169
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
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L184
            r2 = 16384(0x4000, double:8.095E-320)
            long r6 = r6 | r2
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L184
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
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L1a3
            r3 = 1
            long r6 = r6 | r3
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L1a3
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
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L1bf
            r3 = 32768(0x8000, double:1.61895E-319)
            long r6 = r6 | r3
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L1bf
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
            long r6 = r5.f71940v0     // Catch: java.lang.Throwable -> L1db
            r3 = 65536(0x10000, double:3.2379E-319)
            long r6 = r6 | r3
            r5.f71940v0 = r6     // Catch: java.lang.Throwable -> L1db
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
            r51 = this;
            r1 = r51
            monitor-enter(r51)
            long r2 = r1.f71940v0     // Catch: java.lang.Throwable -> L28c
            r4 = 0
            r1.f71940v0 = r4     // Catch: java.lang.Throwable -> L28c
            monitor-exit(r51)     // Catch: java.lang.Throwable -> L28c
            boolean r0 = r1.f71763s0
            boolean r11 = r1.f71751g0
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r6 = r1.f71764t0
            java.lang.String r7 = r1.f71755k0
            java.lang.String r8 = r1.f71752h0
            java.lang.Integer r9 = r1.f71761q0
            int r10 = r1.f71748d0
            r12 = r10
            java.lang.String r10 = r1.f71750f0
            java.lang.String r13 = r1.f71758n0
            java.lang.Integer r14 = r1.f71753i0
            r15 = r13
            com.apple.android.music.i0 r13 = r1.f71754j0
            r17 = r4
            java.lang.Integer r4 = r1.f71756l0
            java.lang.Integer r5 = r1.f71762r0
            r19 = r2
            java.lang.String r2 = r1.f71757m0
            androidx.lifecycle.H<java.lang.String[]> r3 = r1.f71749e0
            r16 = r3
            java.lang.Integer r3 = r1.f71759o0
            r21 = r3
            java.lang.String r3 = r1.f71760p0
            r22 = 142597(0x22d05, double:7.04523E-319)
            long r24 = r19 & r22
            int r24 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            r25 = 2147483648(0x80000000, double:1.0609978955E-314)
            r27 = 0
            r28 = r4
            r29 = 0
            if (r24 == 0) goto L96
            int r5 = androidx.databinding.ViewDataBinding.e0(r5)
            if (r16 == 0) goto L59
            java.lang.Object r16 = r16.getValue()
            java.lang.String[] r16 = (java.lang.String[]) r16
            r4 = r16
            goto L5b
        L59:
            r4 = r27
        L5b:
            r30 = r5
            if (r4 == 0) goto L64
            int r5 = r4.length
        L60:
            r16 = r4
            r4 = 1
            goto L67
        L64:
            r5 = r29
            goto L60
        L67:
            if (r5 != r4) goto L6c
            r31 = r4
            goto L6e
        L6c:
            r31 = r29
        L6e:
            if (r5 <= r4) goto L72
            r5 = r4
            goto L74
        L72:
            r5 = r29
        L74:
            if (r24 == 0) goto L80
            if (r31 == 0) goto L7b
            long r19 = r19 | r25
            goto L80
        L7b:
            r32 = 1073741824(0x40000000, double:5.304989477E-315)
            long r19 = r19 | r32
        L80:
            long r32 = r19 & r22
            int r24 = (r32 > r17 ? 1 : (r32 == r17 ? 0 : -1))
            if (r24 == 0) goto L8d
            if (r5 == 0) goto L92
            r32 = 524288(0x80000, double:2.590327E-318)
        L8b:
            long r19 = r19 | r32
        L8d:
            r24 = r15
            r15 = r30
            goto La0
        L92:
            r32 = 262144(0x40000, double:1.295163E-318)
            goto L8b
        L96:
            r4 = 1
            r24 = r15
            r16 = r27
            r5 = r29
            r15 = r5
            r31 = r15
        La0:
            r32 = 131088(0x20010, double:6.4766E-319)
            long r34 = r19 & r32
            int r30 = (r34 > r17 ? 1 : (r34 == r17 ? 0 : -1))
            if (r30 == 0) goto Lbe
            if (r7 != 0) goto Lae
            r34 = r4
            goto Lb0
        Lae:
            r34 = r29
        Lb0:
            if (r30 == 0) goto Lc0
            if (r34 == 0) goto Lba
            r35 = 8388608(0x800000, double:4.144523E-317)
        Lb7:
            long r19 = r19 | r35
            goto Lc0
        Lba:
            r35 = 4194304(0x400000, double:2.0722615E-317)
            goto Lb7
        Lbe:
            r34 = r29
        Lc0:
            r35 = 131136(0x20040, double:6.479E-319)
            long r37 = r19 & r35
            int r30 = (r37 > r17 ? 1 : (r37 == r17 ? 0 : -1))
            if (r30 == 0) goto Le2
            if (r9 != 0) goto Lce
            r37 = r4
            goto Ld0
        Lce:
            r37 = r29
        Ld0:
            if (r30 == 0) goto Le4
            if (r37 == 0) goto Ldc
            r38 = 8589934592(0x200000000, double:4.243991582E-314)
        Ld9:
            long r19 = r19 | r38
            goto Le4
        Ldc:
            r38 = 4294967296(0x100000000, double:2.121995791E-314)
            goto Ld9
        Le2:
            r37 = r29
        Le4:
            r38 = 131200(0x20080, double:6.48214E-319)
            long r40 = r19 & r38
            int r30 = (r40 > r17 ? 1 : (r40 == r17 ? 0 : -1))
            if (r30 == 0) goto L106
            if (r12 != 0) goto Lf1
            r12 = r4
            goto Lf3
        Lf1:
            r12 = r29
        Lf3:
            if (r30 == 0) goto L101
            if (r12 == 0) goto Lfd
            r40 = 536870912(0x20000000, double:2.65249474E-315)
        Lfa:
            long r19 = r19 | r40
            goto L101
        Lfd:
            r40 = 268435456(0x10000000, double:1.32624737E-315)
            goto Lfa
        L101:
            if (r12 == 0) goto L106
            r12 = 8
            goto L108
        L106:
            r12 = r29
        L108:
            r40 = 131584(0x20200, double:6.5011E-319)
            long r42 = r19 & r40
            int r30 = (r42 > r17 ? 1 : (r42 == r17 ? 0 : -1))
            if (r30 == 0) goto L126
            if (r24 != 0) goto L116
            r42 = r4
            goto L118
        L116:
            r42 = r29
        L118:
            if (r30 == 0) goto L128
            if (r42 == 0) goto L122
            r43 = 2097152(0x200000, double:1.036131E-317)
        L11f:
            long r19 = r19 | r43
            goto L128
        L122:
            r43 = 1048576(0x100000, double:5.180654E-318)
            goto L11f
        L126:
            r42 = r29
        L128:
            r43 = 135168(0x21000, double:6.6782E-319)
            long r45 = r19 & r43
            int r30 = (r45 > r17 ? 1 : (r45 == r17 ? 0 : -1))
            if (r30 == 0) goto L146
            if (r28 != 0) goto L136
            r45 = r4
            goto L138
        L136:
            r45 = r29
        L138:
            if (r30 == 0) goto L148
            if (r45 == 0) goto L142
            r46 = 134217728(0x8000000, double:6.63123685E-316)
        L13f:
            long r19 = r19 | r46
            goto L148
        L142:
            r46 = 67108864(0x4000000, double:3.3156184E-316)
            goto L13f
        L146:
            r45 = r29
        L148:
            r46 = 163840(0x28000, double:8.09477E-319)
            long r48 = r19 & r46
            int r30 = (r48 > r17 ? 1 : (r48 == r17 ? 0 : -1))
            if (r30 == 0) goto L164
            if (r21 != 0) goto L154
            goto L156
        L154:
            r4 = r29
        L156:
            if (r30 == 0) goto L166
            if (r4 == 0) goto L160
            r48 = 33554432(0x2000000, double:1.6578092E-316)
        L15d:
            long r19 = r19 | r48
            goto L166
        L160:
            r48 = 16777216(0x1000000, double:8.289046E-317)
            goto L15d
        L164:
            r4 = r29
        L166:
            r48 = 196608(0x30000, double:9.71373E-319)
            long r48 = r19 & r48
            int r30 = (r48 > r17 ? 1 : (r48 == r17 ? 0 : -1))
            long r22 = r19 & r22
            int r22 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1))
            if (r22 == 0) goto L178
            if (r5 == 0) goto L178
            r5 = r16
            goto L17a
        L178:
            r5 = r27
        L17a:
            long r25 = r19 & r25
            int r23 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r23 == 0) goto L189
            if (r16 == 0) goto L189
            java.lang.Object r16 = androidx.databinding.ViewDataBinding.r(r16)
            java.lang.String r16 = (java.lang.String) r16
            goto L18b
        L189:
            r16 = r27
        L18b:
            long r25 = r19 & r40
            int r23 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r23 == 0) goto L1a0
            if (r42 == 0) goto L195
            java.lang.String r24 = ""
        L195:
            android.text.Spanned r24 = android.text.Html.fromHtml(r24)
            r50 = r24
            r24 = r4
            r4 = r50
            goto L1a4
        L1a0:
            r24 = r4
            r4 = r27
        L1a4:
            long r25 = r19 & r32
            int r25 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r25 == 0) goto L1b3
            if (r34 == 0) goto L1ae
            java.lang.String r7 = ""
        L1ae:
            android.text.Spanned r7 = android.text.Html.fromHtml(r7)
            goto L1b5
        L1b3:
            r7 = r27
        L1b5:
            long r32 = r19 & r46
            int r26 = (r32 > r17 ? 1 : (r32 == r17 ? 0 : -1))
            if (r26 == 0) goto L1cb
            if (r24 == 0) goto L1c0
            r21 = r29
            goto L1c4
        L1c0:
            int r21 = r21.intValue()
        L1c4:
            r50 = r21
            r21 = r5
            r5 = r50
            goto L1cf
        L1cb:
            r21 = r5
            r5 = r29
        L1cf:
            long r32 = r19 & r43
            int r24 = (r32 > r17 ? 1 : (r32 == r17 ? 0 : -1))
            if (r24 == 0) goto L1e5
            if (r45 == 0) goto L1da
            r28 = r29
            goto L1de
        L1da:
            int r28 = r28.intValue()
        L1de:
            r50 = r28
            r28 = r6
            r6 = r50
            goto L1e9
        L1e5:
            r28 = r6
            r6 = r29
        L1e9:
            long r32 = r19 & r35
            int r32 = (r32 > r17 ? 1 : (r32 == r17 ? 0 : -1))
            if (r32 == 0) goto L1f6
            if (r37 == 0) goto L1f2
            goto L1f6
        L1f2:
            int r29 = r9.intValue()
        L1f6:
            if (r22 == 0) goto L1fc
            if (r31 == 0) goto L1fc
            r27 = r16
        L1fc:
            if (r25 == 0) goto L203
            com.apple.android.music.common.views.CustomTextView r9 = r1.f71742X
            I2.e.a(r9, r7)
        L203:
            if (r24 == 0) goto L20a
            com.apple.android.music.common.views.CustomTextView r7 = r1.f71742X
            r7.setVisibility(r6)
        L20a:
            if (r23 == 0) goto L211
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71743Y
            I2.e.a(r6, r4)
        L211:
            if (r26 == 0) goto L218
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71743Y
            r4.setVisibility(r5)
        L218:
            long r4 = r19 & r38
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L223
            android.view.View r4 = r1.f71744Z
            r4.setVisibility(r12)
        L223:
            r4 = 131104(0x20020, double:6.4774E-319)
            long r4 = r19 & r4
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L231
            com.apple.android.music.common.CustomImageView r4 = r1.f71745a0
            r4.setBackgroundColor(r8)
        L231:
            if (r22 == 0) goto L24a
            androidx.databinding.f r4 = r1.f30570k
            r6 = r4
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f71745a0
            j7.a r12 = p199j7.a.SPECIFIC_RECTANGLE
            r16 = 0
            r9 = r21
            r8 = r27
            r4 = r28
            r5 = r29
            p338q8.G0.n(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L24e
        L24a:
            r4 = r28
            r5 = r29
        L24e:
            r6 = 131080(0x20008, double:6.4762E-319)
            long r6 = r19 & r6
            int r6 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r6 == 0) goto L25c
            q8.Rd r6 = r1.f71939u0
            r6.q0(r4)
        L25c:
            if (r30 == 0) goto L263
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71746b0
            I2.e.a(r4, r3)
        L263:
            if (r32 == 0) goto L26a
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71746b0
            r3.setVisibility(r5)
        L26a:
            r3 = 147456(0x24000, double:7.2853E-319)
            long r3 = r19 & r3
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r3 == 0) goto L278
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71747c0
            I2.e.a(r3, r2)
        L278:
            r3 = 147458(0x24002, double:7.2854E-319)
            long r3 = r19 & r3
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r3 == 0) goto L286
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71747c0
            p338q8.T1.b(r3, r0, r2)
        L286:
            q8.Rd r0 = r1.f71939u0
            r0.m()
            return
        L28c:
            r0 = move-exception
            monitor-exit(r51)     // Catch: java.lang.Throwable -> L28c
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71940v0     // Catch: java.lang.Throwable -> Lc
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
            q8.Rd r4 = r4.f71939u0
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
            r2.f71940v0 = r0     // Catch: java.lang.Throwable -> L10
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            q8.Rd r0 = r2.f71939u0
            r0.x()
            r2.b0()
            return
        L10:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            throw r0
    }
}
