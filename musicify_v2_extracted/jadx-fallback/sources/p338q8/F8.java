package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F8 extends p338q8.E8 implements U8.b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69933i0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.FrameLayout f69934d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.view.View f69935e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f69936f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f69937g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f69938h0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.F8.f69933i0 = r0
            r1 = 2131363575(0x7f0a06f7, float:1.8346963E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public F8(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.F8.f69933i0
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
            r5.f69938h0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            androidx.databinding.p r6 = r5.f69863X
            r6.f30598e = r5
            android.widget.ImageView r6 = r5.f69864Y
            r6.setTag(r2)
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f69934d0 = r6
            r6.setTag(r2)
            r6 = 1
            r1 = r0[r6]
            android.view.View r1 = (android.view.View) r1
            r5.f69935e0 = r1
            r1.setTag(r2)
            r1 = 3
            r0 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f69936f0 = r0
            r0.setTag(r2)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.b r7 = new U8.b
            r7.<init>(r5, r6)
            r5.f69937g0 = r7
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
            long r4 = r2.f69938h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f69938h0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f69938h0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f69938h0 = r4     // Catch: java.lang.Throwable -> L23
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
            com.apple.android.music.common.R0 r3 = r1.f69867b0
            int r0 = r1.f69868c0
            com.apple.android.music.model.CollectionItemView r1 = r1.f69865Z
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
            r5.f69866a0 = r6
            monitor-enter(r5)
            long r6 = r5.f69938h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f69938h0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f69868c0 = r6
            monitor-enter(r5)
            long r6 = r5.f69938h0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f69938h0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f69867b0 = r7
            monitor-enter(r5)
            long r6 = r5.f69938h0     // Catch: java.lang.Throwable -> L57
            r2 = 8
            long r6 = r6 | r2
            r5.f69938h0 = r6     // Catch: java.lang.Throwable -> L57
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
            r5.f69865Z = r7
            monitor-enter(r5)
            long r6 = r5.f69938h0     // Catch: java.lang.Throwable -> L76
            r3 = 1
            long r6 = r6 | r3
            r5.f69938h0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.f69938h0     // Catch: java.lang.Throwable -> L104
            r4 = 0
            r1.f69938h0 = r4     // Catch: java.lang.Throwable -> L104
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L104
            boolean r0 = r1.f69866a0
            int r6 = r1.f69868c0
            com.apple.android.music.common.R0 r7 = r1.f69867b0
            com.apple.android.music.model.CollectionItemView r8 = r1.f69865Z
            r9 = 34
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L22
            int r11 = p338q8.I8.f70159b
            if (r0 == 0) goto L1f
            goto L22
        L1f:
            r11 = 8
            goto L23
        L22:
            r11 = r10
        L23:
            r12 = 36
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 40
            long r13 = r13 & r2
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 49
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 33
            if (r14 == 0) goto L50
            long r17 = r2 & r15
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto L41
            int r17 = p338q8.G0.b(r8)
            goto L43
        L41:
            r17 = r10
        L43:
            if (r8 == 0) goto L49
            boolean r10 = r8.isInLibrary()
        L49:
            r20 = r17
            r17 = r10
            r10 = r20
            goto L52
        L50:
            r17 = r10
        L52:
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L7e
            androidx.databinding.p r15 = r1.f69863X
            boolean r15 = r15.a()
            if (r15 == 0) goto L6b
            androidx.databinding.p r15 = r1.f69863X
            androidx.databinding.ViewDataBinding r15 = r15.f30595b
            r18 = r4
            r4 = 75
            r15.j0(r4, r8)
            goto L6d
        L6b:
            r18 = r4
        L6d:
            android.view.View r4 = r1.f69935e0
            r4.setVisibility(r10)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f69936f0
            r4.c(r5, r8)
            goto L80
        L7e:
            r18 = r4
        L80:
            if (r13 == 0) goto L93
            androidx.databinding.p r4 = r1.f69863X
            boolean r4 = r4.a()
            if (r4 == 0) goto L93
            androidx.databinding.p r4 = r1.f69863X
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            r5 = 95
            r4.j0(r5, r7)
        L93:
            if (r9 == 0) goto Lbe
            androidx.databinding.p r4 = r1.f69863X
            boolean r4 = r4.a()
            if (r4 == 0) goto Laa
            androidx.databinding.p r4 = r1.f69863X
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5 = 219(0xdb, float:3.07E-43)
            r4.j0(r5, r0)
        Laa:
            androidx.databinding.p r0 = r1.f69863X
            boolean r0 = r0.a()
            if (r0 != 0) goto Lb9
            androidx.databinding.p r0 = r1.f69863X
            android.view.ViewStub r0 = r0.f30594a
            r0.setVisibility(r11)
        Lb9:
            android.widget.ImageView r0 = r1.f69864Y
            r0.setVisibility(r11)
        Lbe:
            if (r12 == 0) goto Ld5
            androidx.databinding.p r0 = r1.f69863X
            boolean r0 = r0.a()
            if (r0 == 0) goto Ld5
            androidx.databinding.p r0 = r1.f69863X
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            r5 = 76
            r0.j0(r5, r4)
        Ld5:
            if (r14 == 0) goto Lec
            androidx.databinding.p r0 = r1.f69863X
            boolean r0 = r0.a()
            if (r0 == 0) goto Lec
            androidx.databinding.p r0 = r1.f69863X
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r17)
            r5 = 233(0xe9, float:3.27E-43)
            r0.j0(r5, r4)
        Lec:
            r4 = 32
            long r2 = r2 & r4
            int r0 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r0 == 0) goto Lfa
            android.widget.FrameLayout r0 = r1.f69934d0
            U8.b r2 = r1.f69937g0
            r0.setOnClickListener(r2)
        Lfa:
            androidx.databinding.p r0 = r1.f69863X
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L103
            r0.m()
        L103:
            return
        L104:
            r0 = move-exception
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L104
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69938h0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f69938h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
