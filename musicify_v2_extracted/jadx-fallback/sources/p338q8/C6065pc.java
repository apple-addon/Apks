package p338q8;

/* JADX INFO: renamed from: q8.pc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6065pc extends p338q8.E1 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final U8.c f73213c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final U8.b f73214d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f73215e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73216f0;

    public C6065pc(androidx.databinding.f r9, android.view.View r10) {
            r8 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r2 = androidx.databinding.ViewDataBinding.C(r9, r10, r0, r1, r1)
            r3 = 1
            r4 = r2[r3]
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r5 = 2
            r6 = r2[r5]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r8.<init>(r9, r10, r4, r6)
            r6 = -1
            r8.f73216f0 = r6
            android.view.View r9 = r8.f69834a0
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r9.setTag(r1)
            android.view.View r9 = r8.f69831X
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r9.setTag(r1)
            r9 = 0
            r9 = r2[r9]
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            r9.setTag(r1)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r10.setTag(r9, r8)
            U8.c r9 = new U8.c
            r9.<init>(r8, r0)
            r8.f73213c0 = r9
            U8.b r9 = new U8.b
            r9.<init>(r8, r3)
            r8.f73214d0 = r9
            U8.b r9 = new U8.b
            r9.<init>(r8, r5)
            r8.f73215e0 = r9
            r8.x()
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
            long r4 = r2.f73216f0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73216f0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f73216f0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f73216f0 = r4     // Catch: java.lang.Throwable -> L23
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
            r0 = 1
            if (r3 == r0) goto L17
            r0 = 2
            if (r3 == r0) goto L7
            goto L26
        L7:
            java.lang.Object r3 = r1.f69832Y
            com.apple.android.music.common.R0 r3 = (com.apple.android.music.common.R0) r3
            int r0 = r1.f69833Z
            java.lang.Object r1 = r1.f69835b0
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r3 == 0) goto L26
            r3.z(r0, r2, r1)
            return
        L17:
            java.lang.Object r3 = r1.f69832Y
            com.apple.android.music.common.R0 r3 = (com.apple.android.music.common.R0) r3
            int r0 = r1.f69833Z
            java.lang.Object r1 = r1.f69835b0
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r3 == 0) goto L26
            r3.z(r0, r2, r1)
        L26:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            java.lang.Object r0 = r2.f69832Y
            com.apple.android.music.common.R0 r0 = (com.apple.android.music.common.R0) r0
            int r1 = r2.f69833Z
            java.lang.Object r2 = r2.f69835b0
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            if (r0 == 0) goto L11
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        L11:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 219(0xdb, float:3.07E-43)
            r1 = 1
            if (r0 != r6) goto Lb
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.getClass()
            return r1
        Lb:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r6) goto L2a
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69833Z = r6
            monitor-enter(r5)
            long r6 = r5.f73216f0     // Catch: java.lang.Throwable -> L27
            r2 = 4
            long r6 = r6 | r2
            r5.f73216f0 = r6     // Catch: java.lang.Throwable -> L27
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L27
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        L27:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L27
            throw r6
        L2a:
            r0 = 95
            if (r0 != r6) goto L45
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f69832Y = r7
            monitor-enter(r5)
            long r6 = r5.f73216f0     // Catch: java.lang.Throwable -> L42
            r2 = 8
            long r6 = r6 | r2
            r5.f73216f0 = r6     // Catch: java.lang.Throwable -> L42
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L42
            r5.notifyPropertyChanged(r0)
            r5.b0()
            return r1
        L42:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L42
            throw r6
        L45:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L64
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f69835b0 = r7
            monitor-enter(r5)
            long r6 = r5.f73216f0     // Catch: java.lang.Throwable -> L61
            r3 = 1
            long r6 = r6 | r3
            r5.f73216f0 = r6     // Catch: java.lang.Throwable -> L61
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L61:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            throw r6
        L64:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f73216f0     // Catch: java.lang.Throwable -> L6a
            r2 = 0
            r12.f73216f0 = r2     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L6a
            java.lang.Object r4 = r12.f69835b0
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r5 = 49
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 33
            r8 = 0
            r9 = 0
            if (r5 == 0) goto L32
            if (r4 == 0) goto L1d
            java.lang.String r8 = r4.getTitle()
        L1d:
            long r10 = r0 & r6
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 == 0) goto L32
            android.view.View r4 = r12.f30564d
            android.content.Context r4 = r4.getContext()
            int r9 = p338q8.I8.f70159b
            r9 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r9 = r4.getColor(r9)
        L32:
            r10 = 32
            long r10 = r10 & r0
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 == 0) goto L54
            android.view.View r4 = r12.f69834a0
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            U8.b r10 = r12.f73214d0
            r4.setOnClickListener(r10)
            android.view.View r4 = r12.f69831X
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            U8.b r10 = r12.f73215e0
            r4.setOnClickListener(r10)
            android.view.View r4 = r12.f69831X
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            U8.c r10 = r12.f73213c0
            r4.setOnLongClickListener(r10)
        L54:
            if (r5 == 0) goto L5d
            android.view.View r4 = r12.f69831X
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            I2.e.a(r4, r8)
        L5d:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L69
            android.view.View r12 = r12.f69831X
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r12.setTextColor(r9)
        L69:
            return
        L6a:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L6a
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73216f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73216f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
