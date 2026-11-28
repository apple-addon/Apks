package p338q8;

/* JADX INFO: renamed from: q8.oc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6048oc extends p338q8.AbstractC5987l2 implements U8.b.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final U8.b f73150d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f73151e0;

    public C6048oc(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r0, r1, r1)
            r2 = 2
            r2 = r0[r2]
            r6 = r2
            android.view.View r6 = (android.view.View) r6
            r2 = 0
            r2 = r0[r2]
            r7 = r2
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            r2 = 1
            r0 = r0[r2]
            r8 = r0
            com.apple.android.music.common.views.CustomTextButton r8 = (com.apple.android.music.common.views.CustomTextButton) r8
            r3 = r9
            r4 = r10
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = -1
            r3.f73151e0 = r9
            java.lang.Class<q8.w0> r9 = p338q8.InterfaceC6171w0.class
            r3.k(r9)
            android.view.View r9 = r3.f72839a0
            r9.setTag(r1)
            android.view.View r9 = r3.f72840b0
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            r9.setTag(r1)
            android.view.View r9 = r3.f72836X
            com.apple.android.music.common.views.CustomTextButton r9 = (com.apple.android.music.common.views.CustomTextButton) r9
            r9.setTag(r1)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r9, r3)
            U8.b r9 = new U8.b
            r9.<init>(r3, r2)
            r3.f73150d0 = r9
            r3.x()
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
            long r4 = r2.f73151e0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73151e0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f73151e0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f73151e0 = r4     // Catch: java.lang.Throwable -> L23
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
            com.apple.android.music.common.R0 r3 = r1.f72837Y
            int r0 = r1.f72838Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f72841c0
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f72838Z = r6
            monitor-enter(r5)
            long r6 = r5.f73151e0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73151e0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 95
            if (r1 != r6) goto L3b
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72837Y = r7
            monitor-enter(r5)
            long r6 = r5.f73151e0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f73151e0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L5a
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f72841c0 = r7
            monitor-enter(r5)
            long r6 = r5.f73151e0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f73151e0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f73151e0     // Catch: java.lang.Throwable -> L90
            r2 = 0
            r15.f73151e0 = r2     // Catch: java.lang.Throwable -> L90
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L90
            int r9 = r15.f72838Z
            com.apple.android.music.model.CollectionItemView r4 = r15.f72841c0
            r10 = 25
            long r5 = r0 & r10
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 17
            r8 = 0
            r12 = 0
            if (r5 == 0) goto L3c
            if (r4 == 0) goto L1e
            java.lang.String r12 = r4.getTitle()
        L1e:
            long r13 = r0 & r6
            int r5 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r5 == 0) goto L3c
            if (r4 == 0) goto L2b
            boolean r4 = r4.isDividerVisible()
            goto L2c
        L2b:
            r4 = r8
        L2c:
            if (r5 == 0) goto L37
            if (r4 == 0) goto L34
            r13 = 64
        L32:
            long r0 = r0 | r13
            goto L37
        L34:
            r13 = 32
            goto L32
        L37:
            if (r4 == 0) goto L3a
            goto L3c
        L3a:
            r8 = 8
        L3c:
            long r4 = r0 & r6
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L47
            android.view.View r4 = r15.f72839a0
            r4.setVisibility(r8)
        L47:
            r4 = 16
            long r4 = r4 & r0
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L57
            android.view.View r4 = r15.f72840b0
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            U8.b r5 = r15.f73150d0
            r4.setOnClickListener(r5)
        L57:
            r4 = 18
            long r4 = r4 & r0
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L83
            androidx.databinding.f r4 = r15.f30570k
            q8.W2 r4 = r4.p()
            android.view.View r5 = r15.f72840b0
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            android.content.res.Resources r6 = r5.getResources()
            r7 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r6 = r6.getDimension(r7)
            android.view.View r8 = r15.f72840b0
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            android.content.res.Resources r8 = r8.getResources()
            float r7 = r8.getDimension(r7)
            r8 = 0
            r4.u(r5, r6, r7, r8, r9)
        L83:
            long r0 = r0 & r10
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L8f
            android.view.View r15 = r15.f72836X
            com.apple.android.music.common.views.CustomTextButton r15 = (com.apple.android.music.common.views.CustomTextButton) r15
            I2.e.a(r15, r12)
        L8f:
            return
        L90:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L90
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73151e0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 16
            r2.f73151e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
