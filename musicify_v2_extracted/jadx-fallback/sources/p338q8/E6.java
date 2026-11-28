package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E6 extends p338q8.D6 implements U8.b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final U8.b f69856b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69857c0;

    public E6(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r0, r1, r1)
            r2 = 2
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r2 = 0
            r2 = r0[r2]
            r5 = r2
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r2 = 1
            r0 = r0[r2]
            r8 = r0
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = r9
            r6 = r10
            r4 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = -1
            r3.f69857c0 = r9
            com.apple.android.music.common.views.CustomTextView r9 = r3.f69763X
            r9.setTag(r1)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r3.f69764Y
            r9.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r9 = r3.f69765Z
            r9.setTag(r1)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r9, r3)
            U8.b r9 = new U8.b
            r9.<init>(r3, r2)
            r3.f69856b0 = r9
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.b.a
    public final void a(android.view.View r4, int r5) {
            r3 = this;
            com.apple.android.music.player.e1 r3 = r3.f69766a0
            if (r3 == 0) goto L64
            boolean r4 = r3.f46413h0
            if (r4 == 0) goto L64
            com.apple.android.music.common.activity.BaseActivity r3 = r3.K()
            com.apple.android.music.player.L0 r4 = com.apple.android.music.player.L0.f45981a
            java.lang.String r4 = "context"
            kotlin.jvm.internal.l.g(r3, r4)
            com.apple.android.music.player.I0 r4 = new com.apple.android.music.player.I0
            r4.<init>()
            r5 = 2132017922(0x7f140302, float:1.9674136E38)
            java.lang.String r5 = r3.getString(r5)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017921(0x7f140301, float:1.9674134E38)
            java.lang.String r2 = r3.getString(r2)
            r1.<init>(r2, r4)
            r0.add(r1)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r1 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r1 = r3.getString(r1)
            r2 = 0
            r4.<init>(r1, r2)
            com.apple.android.music.commerce.fragments.b$c r4 = I6.P.d(r0, r4)
            r4.f40224b = r5
            r4.f40225c = r0
            com.apple.android.music.commerce.fragments.b$e r5 = com.apple.android.music.commerce.fragments.C3368b.e.VERTICAL
            if (r5 == 0) goto L54
            r4.f40228f = r5
        L54:
            r5 = 1
            r4.f40226d = r5
            com.apple.android.music.commerce.fragments.b r4 = com.apple.android.music.commerce.fragments.C3368b.e1(r4)
            androidx.fragment.app.H r3 = r3.M()
            java.lang.String r5 = "b"
            r4.show(r3, r5)
        L64:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 95
            if (r0 != r2) goto Lb
            com.apple.android.music.player.e1 r3 = (com.apple.android.music.player.e1) r3
            r1.o0(r3)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r8 = this;
            monitor-enter(r8)
            long r0 = r8.f69857c0     // Catch: java.lang.Throwable -> L7e
            r2 = 0
            r8.f69857c0 = r2     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L7e
            r4 = 2
            long r6 = r0 & r4
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L1f
            if (r6 == 0) goto L1f
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto L1c
            r6 = 8
        L1a:
            long r0 = r0 | r6
            goto L1f
        L1c:
            r6 = 4
            goto L1a
        L1f:
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L7d
            com.apple.android.music.common.views.CustomTextView r0 = r8.f69763X
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            r2 = 4
            if (r1 == 0) goto L2f
            r1 = 0
            goto L30
        L2f:
            r1 = r2
        L30:
            r0.setVisibility(r1)
            com.apple.android.music.common.views.CustomTextView r0 = r8.f69763X
            U8.b r1 = r8.f69856b0
            r0.setOnClickListener(r1)
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            if (r0 < r2) goto L7d
            com.apple.android.music.common.views.CustomTextView r0 = r8.f69763X
            android.content.res.Resources r1 = r0.getResources()
            com.apple.android.music.common.views.CustomTextView r2 = r8.f69763X
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2132017920(0x7f140300, float:1.9674132E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2132017741(0x7f14024d, float:1.9673769E38)
            java.lang.String r1 = r1.getString(r3, r2)
            r0.setContentDescription(r1)
            com.apple.android.music.common.views.CustomTextView r0 = r8.f69765Z
            android.content.res.Resources r1 = r0.getResources()
            com.apple.android.music.common.views.CustomTextView r8 = r8.f69765Z
            android.content.res.Resources r8 = r8.getResources()
            r2 = 2132019267(0x7f140843, float:1.9676864E38)
            java.lang.String r8 = r8.getString(r2)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r8 = r1.getString(r3, r8)
            r0.setContentDescription(r8)
        L7d:
            return
        L7e:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L7e
            throw r0
    }

    @Override // p338q8.D6
    public final void o0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f69766a0 = r5
            monitor-enter(r4)
            long r0 = r4.f69857c0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f69857c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69857c0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2
            r2.f69857c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
