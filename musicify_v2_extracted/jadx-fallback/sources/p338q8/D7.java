package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D7 extends p338q8.C7 implements U8.b.a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69767j0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.FrameLayout f69768e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.view.View f69769f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f69770g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f69771h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f69772i0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.D7.f69767j0 = r0
            r1 = 2131363575(0x7f0a06f7, float:1.8346963E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public D7(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.D7.f69767j0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            androidx.databinding.p r1 = new androidx.databinding.p
            r3 = 2
            r3 = r0[r3]
            android.view.ViewStub r3 = (android.view.ViewStub) r3
            r1.<init>(r3)
            r3 = 4
            r3 = r0[r3]
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f69772i0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            androidx.databinding.p r6 = r5.f69708X
            r6.f30598e = r5
            android.widget.ImageView r6 = r5.f69709Y
            r6.setTag(r2)
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f69768e0 = r6
            r6.setTag(r2)
            r6 = 1
            r1 = r0[r6]
            android.view.View r1 = (android.view.View) r1
            r5.f69769f0 = r1
            r1.setTag(r2)
            r1 = 3
            r0 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f69770g0 = r0
            r0.setTag(r2)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.b r7 = new U8.b
            r7.<init>(r5, r6)
            r5.f69771h0 = r7
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f69772i0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f69772i0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 195(0xc3, float:2.73E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f69772i0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f69772i0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f69712b0
            int r0 = r1.f69713c0
            com.apple.android.music.model.CollectionItemView r1 = r1.f69710Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f69711a0 = r6
            monitor-enter(r5)
            long r6 = r5.f69772i0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f69772i0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f69713c0 = r6
            monitor-enter(r5)
            long r6 = r5.f69772i0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f69772i0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f69712b0 = r7
            monitor-enter(r5)
            long r6 = r5.f69772i0     // Catch: java.lang.Throwable -> L57
            r2 = 8
            long r6 = r6 | r2
            r5.f69772i0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L79
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f69710Z = r7
            monitor-enter(r5)
            long r6 = r5.f69772i0     // Catch: java.lang.Throwable -> L76
            r3 = 1
            long r6 = r6 | r3
            r5.f69772i0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            r2 = 175(0xaf, float:2.45E-43)
            if (r2 != r6) goto L98
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69714d0 = r6
            monitor-enter(r5)
            long r6 = r5.f69772i0     // Catch: java.lang.Throwable -> L95
            r3 = 16
            long r6 = r6 | r3
            r5.f69772i0 = r6     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L95:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            throw r6
        L98:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r31 = this;
            r1 = r31
            monitor-enter(r31)
            long r2 = r1.f69772i0     // Catch: java.lang.Throwable -> L172
            r4 = 0
            r1.f69772i0 = r4     // Catch: java.lang.Throwable -> L172
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L172
            boolean r0 = r1.f69711a0
            int r6 = r1.f69713c0
            com.apple.android.music.common.R0 r7 = r1.f69712b0
            com.apple.android.music.model.CollectionItemView r11 = r1.f69710Z
            int r8 = r1.f69714d0
            r19 = 66
            long r9 = r2 & r19
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 8
            r12 = 0
            if (r9 == 0) goto L26
            int r9 = p338q8.I8.f70159b
            if (r0 == 0) goto L24
            goto L26
        L24:
            r9 = r10
            goto L27
        L26:
            r9 = r12
        L27:
            r21 = 84
            long r13 = r2 & r21
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 == 0) goto L42
            if (r6 != r8) goto L33
            r8 = 1
            goto L34
        L33:
            r8 = r12
        L34:
            if (r13 == 0) goto L3f
            if (r8 == 0) goto L3c
            r13 = 256(0x100, double:1.265E-321)
        L3a:
            long r2 = r2 | r13
            goto L3f
        L3c:
            r13 = 128(0x80, double:6.3E-322)
            goto L3a
        L3f:
            if (r8 == 0) goto L42
            goto L43
        L42:
            r10 = r12
        L43:
            r13 = 72
            long r13 = r13 & r2
            int r23 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 97
            long r13 = r13 & r2
            int r24 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r24 == 0) goto L55
            if (r11 == 0) goto L55
            boolean r12 = r11.isInLibrary()
        L55:
            r25 = r12
            r12 = 65
            long r12 = r12 & r2
            int r8 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r8 == 0) goto La2
            androidx.databinding.p r8 = r1.f69708X
            boolean r8 = r8.a()
            if (r8 == 0) goto L6f
            androidx.databinding.p r8 = r1.f69708X
            androidx.databinding.ViewDataBinding r8 = r8.f30595b
            r12 = 75
            r8.j0(r12, r11)
        L6f:
            androidx.databinding.f r8 = r1.f30570k
            q8.w0 r8 = (p338q8.InterfaceC6171w0) r8
            r12 = r9
            android.view.View r9 = r1.f69769f0
            r15 = 0
            r16 = 0
            r13 = r10
            r10 = 0
            r14 = r12
            r12 = 0
            r17 = r13
            r13 = 0
            r18 = r14
            r14 = 0
            r26 = r17
            r17 = 0
            r27 = r18
            r18 = 0
            r28 = r27
            r29 = r4
            r4 = r26
            r26 = r29
            p338q8.G0.m(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            androidx.databinding.f r5 = r1.f30570k
            q8.W2 r5 = r5.p()
            com.apple.android.music.common.views.CustomTextView r8 = r1.f69770g0
            r5.c(r8, r11)
            goto La7
        La2:
            r26 = r4
            r28 = r9
            r4 = r10
        La7:
            if (r23 == 0) goto Lba
            androidx.databinding.p r5 = r1.f69708X
            boolean r5 = r5.a()
            if (r5 == 0) goto Lba
            androidx.databinding.p r5 = r1.f69708X
            androidx.databinding.ViewDataBinding r5 = r5.f30595b
            r8 = 95
            r5.j0(r8, r7)
        Lba:
            r7 = 68
            long r7 = r7 & r2
            int r5 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            if (r5 == 0) goto Ld6
            androidx.databinding.p r5 = r1.f69708X
            boolean r5 = r5.a()
            if (r5 == 0) goto Ld6
            androidx.databinding.p r5 = r1.f69708X
            androidx.databinding.ViewDataBinding r5 = r5.f30595b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 76
            r5.j0(r7, r6)
        Ld6:
            long r5 = r2 & r19
            int r5 = (r5 > r26 ? 1 : (r5 == r26 ? 0 : -1))
            if (r5 == 0) goto L11f
            androidx.databinding.p r5 = r1.f69708X
            boolean r5 = r5.a()
            if (r5 == 0) goto Lf1
            androidx.databinding.p r5 = r1.f69708X
            androidx.databinding.ViewDataBinding r5 = r5.f30595b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6 = 219(0xdb, float:3.07E-43)
            r5.j0(r6, r0)
        Lf1:
            androidx.databinding.p r0 = r1.f69708X
            boolean r0 = r0.a()
            if (r0 == 0) goto L106
            androidx.databinding.p r0 = r1.f69708X
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r28)
            r6 = 77
            r0.j0(r6, r5)
        L106:
            androidx.databinding.p r0 = r1.f69708X
            boolean r0 = r0.a()
            if (r0 != 0) goto L118
            androidx.databinding.p r0 = r1.f69708X
            android.view.ViewStub r0 = r0.f30594a
            r12 = r28
            r0.setVisibility(r12)
            goto L11a
        L118:
            r12 = r28
        L11a:
            android.widget.ImageView r0 = r1.f69709Y
            r0.setVisibility(r12)
        L11f:
            if (r24 == 0) goto L136
            androidx.databinding.p r0 = r1.f69708X
            boolean r0 = r0.a()
            if (r0 == 0) goto L136
            androidx.databinding.p r0 = r1.f69708X
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r25)
            r6 = 233(0xe9, float:3.27E-43)
            r0.j0(r6, r5)
        L136:
            r5 = 64
            long r5 = r5 & r2
            int r0 = (r5 > r26 ? 1 : (r5 == r26 ? 0 : -1))
            if (r0 == 0) goto L15d
            android.widget.FrameLayout r0 = r1.f69768e0
            U8.b r5 = r1.f69771h0
            r0.setOnClickListener(r5)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r5 = r0.p()
            android.widget.FrameLayout r6 = r1.f69768e0
            android.content.res.Resources r0 = r6.getResources()
            r7 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r7 = r0.getDimension(r7)
            r10 = 0
            r8 = 0
            r9 = 0
            r5.u(r6, r7, r8, r9, r10)
        L15d:
            long r2 = r2 & r21
            int r0 = (r2 > r26 ? 1 : (r2 == r26 ? 0 : -1))
            if (r0 == 0) goto L168
            android.view.View r0 = r1.f69769f0
            r0.setVisibility(r4)
        L168:
            androidx.databinding.p r0 = r1.f69708X
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L171
            r0.m()
        L171:
            return
        L172:
            r0 = move-exception
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L172
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69772i0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f69772i0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
