package p338q8;

/* JADX INFO: renamed from: q8.tc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6132tc extends p338q8.AbstractC6115sc implements U8.b.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73577q0 = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final U8.b f73578o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73579p0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6132tc.f73577q0 = r0
            r1 = 2131364607(0x7f0a0aff, float:1.8349056E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362144(0x7f0a0160, float:1.834406E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    public C6132tc(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            android.util.SparseIntArray r0 = p338q8.C6132tc.f73577q0
            r1 = 8
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r1, r2, r0)
            r1 = 7
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 5
            r1 = r0[r1]
            r6 = r1
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r1 = 1
            r3 = r0[r1]
            r8 = r3
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r3 = 0
            r3 = r0[r3]
            r9 = r3
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            r3 = 4
            r3 = r0[r3]
            r10 = r3
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3 = 3
            r3 = r0[r3]
            r11 = r3
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3 = 6
            r0 = r0[r3]
            androidx.constraintlayout.widget.Guideline r0 = (androidx.constraintlayout.widget.Guideline) r0
            r3 = r12
            r4 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r12 = -1
            r3.f73579p0 = r12
            android.widget.ImageView r12 = r3.f73469X
            r12.setTag(r2)
            com.apple.android.music.common.CustomImageView r12 = r3.f73470Y
            r12.setTag(r2)
            android.widget.ImageView r12 = r3.f73471Z
            r12.setTag(r2)
            androidx.constraintlayout.widget.ConstraintLayout r12 = r3.f73472a0
            r12.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r12 = r3.f73473b0
            r12.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r12 = r3.f73474c0
            r12.setTag(r2)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r12, r3)
            U8.b r12 = new U8.b
            r12.<init>(r3, r1)
            r3.f73578o0 = r12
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
            long r3 = r2.f73579p0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73579p0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            android.view.View$OnClickListener r0 = r0.f73483l0
            if (r0 == 0) goto L7
            r0.onClick(r1)
        L7:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 224(0xe0, float:3.14E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73485n0 = r6
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 80
            if (r1 != r6) goto L3b
            java.lang.String r7 = (java.lang.String) r7
            r5.f73478g0 = r7
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 209(0xd1, float:2.93E-43)
            if (r1 != r6) goto L5a
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73479h0 = r6
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> L57
            r2 = 8
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r1 = 155(0x9b, float:2.17E-43)
            if (r1 != r6) goto L75
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r5.f73484m0 = r7
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> L72
            r2 = 16
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> L72
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L72:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            throw r6
        L75:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r6) goto L90
            java.lang.String r7 = (java.lang.String) r7
            r5.f73482k0 = r7
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> L8d
            r2 = 32
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L8d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8d
            throw r6
        L90:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r6) goto Lab
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f73477f0 = r7
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> La8
            r2 = 64
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> La8
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La8
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        La8:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La8
            throw r6
        Lab:
            r1 = 26
            if (r1 != r6) goto Lc6
            java.lang.String r7 = (java.lang.String) r7
            r5.f73476e0 = r7
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> Lc3
            r2 = 128(0x80, double:6.3E-322)
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lc3
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lc3:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lc3
            throw r6
        Lc6:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r6) goto Le1
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f73480i0 = r7
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> Lde
            r2 = 256(0x100, double:1.265E-321)
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> Lde
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lde
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lde:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lde
            throw r6
        Le1:
            r1 = 79
            if (r1 != r6) goto Lfc
            android.view.View$OnClickListener r7 = (android.view.View.OnClickListener) r7
            r5.f73483l0 = r7
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> Lf9
            r2 = 512(0x200, double:2.53E-321)
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> Lf9
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lf9
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lf9:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lf9
            throw r6
        Lfc:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r6) goto L117
            java.lang.String r7 = (java.lang.String) r7
            r5.f73481j0 = r7
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> L114
            r2 = 1024(0x400, double:5.06E-321)
            long r6 = r6 | r2
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> L114
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L114
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L114:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L114
            throw r6
        L117:
            r1 = 0
            r2 = 191(0xbf, float:2.68E-43)
            if (r2 != r6) goto L136
            androidx.lifecycle.H r7 = (androidx.lifecycle.H) r7
            r5.m0(r1, r7)
            r5.f73475d0 = r7
            monitor-enter(r5)
            long r6 = r5.f73579p0     // Catch: java.lang.Throwable -> L133
            r3 = 1
            long r6 = r6 | r3
            r5.f73579p0 = r6     // Catch: java.lang.Throwable -> L133
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L133
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L133:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L133
            throw r6
        L136:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r34 = this;
            r1 = r34
            monitor-enter(r34)
            long r2 = r1.f73579p0     // Catch: java.lang.Throwable -> L189
            r4 = 0
            r1.f73579p0 = r4     // Catch: java.lang.Throwable -> L189
            monitor-exit(r34)     // Catch: java.lang.Throwable -> L189
            boolean r0 = r1.f73485n0
            java.lang.String r10 = r1.f73478g0
            boolean r11 = r1.f73479h0
            java.lang.Boolean r6 = r1.f73484m0
            java.lang.String r7 = r1.f73482k0
            java.lang.Integer r14 = r1.f73477f0
            java.lang.String r8 = r1.f73476e0
            java.lang.Integer r9 = r1.f73480i0
            java.lang.String r12 = r1.f73481j0
            androidx.lifecycle.H<java.lang.String[]> r13 = r1.f73475d0
            r17 = 2050(0x802, double:1.013E-320)
            long r15 = r2 & r17
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 0
            if (r15 == 0) goto L3b
            if (r15 == 0) goto L36
            if (r0 == 0) goto L32
            r19 = 131072(0x20000, double:6.4758E-319)
        L2f:
            long r2 = r2 | r19
            goto L36
        L32:
            r19 = 65536(0x10000, double:3.2379E-319)
            goto L2f
        L36:
            if (r0 == 0) goto L39
            goto L3b
        L39:
            r0 = 4
            goto L3d
        L3b:
            r0 = r16
        L3d:
            r19 = 2381(0x94d, double:1.1764E-320)
            long r21 = r2 & r19
            int r15 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = 524288(0x80000, double:2.590327E-318)
            r23 = 0
            if (r15 == 0) goto L8c
            int r9 = androidx.databinding.ViewDataBinding.e0(r9)
            if (r13 == 0) goto L57
            java.lang.Object r13 = r13.getValue()
            java.lang.String[] r13 = (java.lang.String[]) r13
            goto L59
        L57:
            r13 = r23
        L59:
            r24 = r4
            if (r13 == 0) goto L5f
            int r4 = r13.length
            goto L61
        L5f:
            r4 = r16
        L61:
            r5 = 1
            if (r4 <= r5) goto L67
            r26 = r5
            goto L69
        L67:
            r26 = r16
        L69:
            if (r4 != r5) goto L6c
            goto L6e
        L6c:
            r5 = r16
        L6e:
            if (r15 == 0) goto L7a
            if (r26 == 0) goto L77
            r27 = 8192(0x2000, double:4.0474E-320)
        L74:
            long r2 = r2 | r27
            goto L7a
        L77:
            r27 = 4096(0x1000, double:2.0237E-320)
            goto L74
        L7a:
            long r27 = r2 & r19
            int r4 = (r27 > r24 ? 1 : (r27 == r24 ? 0 : -1))
            if (r4 == 0) goto L84
            if (r5 == 0) goto L86
            long r2 = r2 | r21
        L84:
            r15 = r9
            goto L95
        L86:
            r27 = 262144(0x40000, double:1.295163E-318)
            long r2 = r2 | r27
            goto L84
        L8c:
            r24 = r4
            r5 = r16
            r15 = r5
            r26 = r15
            r13 = r23
        L95:
            r27 = 2064(0x810, double:1.0198E-320)
            long r29 = r2 & r27
            int r4 = (r29 > r24 ? 1 : (r29 == r24 ? 0 : -1))
            r9 = 8
            if (r4 == 0) goto Lb6
            boolean r6 = androidx.databinding.ViewDataBinding.f0(r6)
            if (r4 == 0) goto Lb1
            if (r6 == 0) goto Lad
            r29 = 2097152(0x200000, double:1.036131E-317)
        Laa:
            long r2 = r2 | r29
            goto Lb1
        Lad:
            r29 = 1048576(0x100000, double:5.180654E-318)
            goto Laa
        Lb1:
            if (r6 == 0) goto Lb4
            goto Lb6
        Lb4:
            r4 = r9
            goto Lb8
        Lb6:
            r4 = r16
        Lb8:
            r29 = 2080(0x820, double:1.0277E-320)
            long r31 = r2 & r29
            int r6 = (r31 > r24 ? 1 : (r31 == r24 ? 0 : -1))
            if (r6 == 0) goto Ld5
            boolean r31 = android.text.TextUtils.isEmpty(r7)
            if (r6 == 0) goto Ld1
            if (r31 == 0) goto Lce
            r32 = 32768(0x8000, double:1.61895E-319)
        Lcb:
            long r2 = r2 | r32
            goto Ld1
        Lce:
            r32 = 16384(0x4000, double:8.095E-320)
            goto Lcb
        Ld1:
            if (r31 == 0) goto Ld5
            r16 = r9
        Ld5:
            r31 = 2176(0x880, double:1.075E-320)
            long r31 = r2 & r31
            int r6 = (r31 > r24 ? 1 : (r31 == r24 ? 0 : -1))
            r31 = 3072(0xc00, double:1.518E-320)
            long r31 = r2 & r31
            int r31 = (r31 > r24 ? 1 : (r31 == r24 ? 0 : -1))
            long r19 = r2 & r19
            int r9 = (r19 > r24 ? 1 : (r19 == r24 ? 0 : -1))
            if (r9 == 0) goto Lec
            if (r26 == 0) goto Lec
            r19 = r13
            goto Lee
        Lec:
            r19 = r23
        Lee:
            long r20 = r2 & r21
            int r20 = (r20 > r24 ? 1 : (r20 == r24 ? 0 : -1))
            if (r20 == 0) goto Lfd
            if (r13 == 0) goto Lfd
            java.lang.Object r13 = androidx.databinding.ViewDataBinding.r(r13)
            java.lang.String r13 = (java.lang.String) r13
            goto Lff
        Lfd:
            r13 = r23
        Lff:
            if (r9 == 0) goto L105
            if (r5 == 0) goto L105
            r23 = r13
        L105:
            long r20 = r2 & r27
            int r5 = (r20 > r24 ? 1 : (r20 == r24 ? 0 : -1))
            if (r5 == 0) goto L110
            android.widget.ImageView r5 = r1.f73469X
            r5.setVisibility(r4)
        L110:
            if (r6 == 0) goto L117
            com.apple.android.music.common.CustomImageView r4 = r1.f73470Y
            r4.setBackgroundColor(r8)
        L117:
            if (r9 == 0) goto L133
            androidx.databinding.f r4 = r1.f30570k
            r6 = r4
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            r4 = r7
            com.apple.android.music.common.CustomImageView r7 = r1.f73470Y
            r5 = r12
            r12 = 0
            r13 = 0
            r8 = r16
            r16 = 0
            r9 = r19
            r19 = r2
            r2 = r8
            r8 = r23
            p338q8.G0.n(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L139
        L133:
            r19 = r2
            r4 = r7
            r5 = r12
            r2 = r16
        L139:
            long r6 = r19 & r17
            int r3 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r3 == 0) goto L144
            android.widget.ImageView r3 = r1.f73471Z
            r3.setVisibility(r0)
        L144:
            r6 = 2048(0x800, double:1.012E-320)
            long r6 = r19 & r6
            int r0 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r0 == 0) goto L171
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f73472a0
            android.content.res.Resources r3 = r0.getResources()
            r6 = 2131166503(0x7f070527, float:1.7947253E38)
            float r3 = r3.getDimension(r6)
            androidx.constraintlayout.widget.ConstraintLayout r6 = r1.f73472a0
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2131165588(0x7f070194, float:1.7945397E38)
            float r6 = r6.getDimension(r7)
            float r3 = r3 - r6
            I2.f.e(r0, r3)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f73472a0
            U8.b r3 = r1.f73578o0
            r0.setOnClickListener(r3)
        L171:
            long r6 = r19 & r29
            int r0 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r0 == 0) goto L181
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73473b0
            I2.e.a(r0, r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73473b0
            r0.setVisibility(r2)
        L181:
            if (r31 == 0) goto L188
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73474c0
            I2.e.a(r0, r5)
        L188:
            return
        L189:
            r0 = move-exception
            monitor-exit(r34)     // Catch: java.lang.Throwable -> L189
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73579p0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2048(0x800, double:1.012E-320)
            r2.f73579p0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
