package p338q8;

/* JADX INFO: renamed from: q8.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6004m2 extends p338q8.AbstractC5987l2 implements U8.b.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final U8.b f72936d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f72937e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f72938f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72939g0;

    public C6004m2(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r0, r1, r1)
            r2 = 2
            r3 = r0[r2]
            r7 = r3
            com.apple.android.music.common.views.CustomTextButton r7 = (com.apple.android.music.common.views.CustomTextButton) r7
            r3 = 1
            r4 = r0[r3]
            r8 = r4
            com.apple.android.music.common.views.CustomTextToggleButton r8 = (com.apple.android.music.common.views.CustomTextToggleButton) r8
            r10 = 3
            r4 = r0[r10]
            r9 = r4
            com.apple.android.music.common.views.CustomTextButton r9 = (com.apple.android.music.common.views.CustomTextButton) r9
            r4 = r11
            r5 = r12
            r6 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r11 = -1
            r4.f72939g0 = r11
            android.view.View r11 = r4.f72836X
            com.apple.android.music.common.views.CustomTextButton r11 = (com.apple.android.music.common.views.CustomTextButton) r11
            r11.setTag(r1)
            android.view.View r11 = r4.f72840b0
            com.apple.android.music.common.views.CustomTextToggleButton r11 = (com.apple.android.music.common.views.CustomTextToggleButton) r11
            r11.setTag(r1)
            r11 = 0
            r11 = r0[r11]
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r11.setTag(r1)
            android.view.View r11 = r4.f72839a0
            com.apple.android.music.common.views.CustomTextButton r11 = (com.apple.android.music.common.views.CustomTextButton) r11
            r11.setTag(r1)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r11, r4)
            U8.b r11 = new U8.b
            r11.<init>(r4, r10)
            r4.f72936d0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r4, r3)
            r4.f72937e0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r4, r2)
            r4.f72938f0 = r11
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.ConnectPost r5 = (com.apple.android.music.model.ConnectPost) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f72939g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72939g0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L26
            r0 = 2
            if (r3 == r0) goto L18
            r0 = 3
            if (r3 == r0) goto La
            goto L33
        La:
            com.apple.android.music.common.R0 r3 = r1.f72837Y
            int r0 = r1.f72838Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f72841c0
            com.apple.android.music.model.ConnectPost r1 = (com.apple.android.music.model.ConnectPost) r1
            if (r3 == 0) goto L33
            r3.z(r0, r2, r1)
            return
        L18:
            com.apple.android.music.common.R0 r3 = r1.f72837Y
            int r0 = r1.f72838Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f72841c0
            com.apple.android.music.model.ConnectPost r1 = (com.apple.android.music.model.ConnectPost) r1
            if (r3 == 0) goto L33
            r3.z(r0, r2, r1)
            return
        L26:
            com.apple.android.music.common.R0 r3 = r1.f72837Y
            int r0 = r1.f72838Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f72841c0
            com.apple.android.music.model.ConnectPost r1 = (com.apple.android.music.model.ConnectPost) r1
            if (r3 == 0) goto L33
            r3.z(r0, r2, r1)
        L33:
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
            long r6 = r5.f72939g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72939g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3f
            com.apple.android.music.model.ConnectPost r7 = (com.apple.android.music.model.ConnectPost) r7
            r5.n0(r1, r7)
            r5.f72841c0 = r7
            monitor-enter(r5)
            long r6 = r5.f72939g0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f72939g0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72837Y = r7
            monitor-enter(r5)
            long r6 = r5.f72939g0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f72939g0 = r6     // Catch: java.lang.Throwable -> L57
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
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f72939g0     // Catch: java.lang.Throwable -> La3
            r2 = 0
            r13.f72939g0 = r2     // Catch: java.lang.Throwable -> La3
            monitor-exit(r13)     // Catch: java.lang.Throwable -> La3
            com.apple.android.music.model.CollectionItemView r4 = r13.f72841c0
            com.apple.android.music.model.ConnectPost r4 = (com.apple.android.music.model.ConnectPost) r4
            r5 = 8
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L33
            int r9 = p338q8.C6105s2.f73415b
            com.apple.android.music.storeapi.model.BagConfig r9 = H.C1151a.b()
            if (r9 == 0) goto L22
            boolean r9 = r9.getHasConnectRestrictions()
            goto L23
        L22:
            r9 = r8
        L23:
            if (r7 == 0) goto L2e
            if (r9 == 0) goto L2b
            r10 = 32
        L29:
            long r0 = r0 | r10
            goto L2e
        L2b:
            r10 = 16
            goto L29
        L2e:
            if (r9 == 0) goto L33
            r7 = 8
            goto L34
        L33:
            r7 = r8
        L34:
            r9 = 9
            long r11 = r0 & r9
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto L53
            if (r4 == 0) goto L43
            int r4 = r4.getLikeState()
            goto L44
        L43:
            r4 = r8
        L44:
            r12 = 2
            if (r4 != r12) goto L48
            r8 = 1
        L48:
            if (r11 == 0) goto L53
            if (r8 == 0) goto L50
            r11 = 128(0x80, double:6.3E-322)
        L4e:
            long r0 = r0 | r11
            goto L53
        L50:
            r11 = 64
            goto L4e
        L53:
            long r4 = r0 & r5
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L96
            android.view.View r4 = r13.f72836X
            com.apple.android.music.common.views.CustomTextButton r4 = (com.apple.android.music.common.views.CustomTextButton) r4
            U8.b r5 = r13.f72938f0
            r4.setOnClickListener(r5)
            android.view.View r4 = r13.f72836X
            com.apple.android.music.common.views.CustomTextButton r4 = (com.apple.android.music.common.views.CustomTextButton) r4
            java.lang.String r5 = "comment"
            r4.setTag(r5)
            android.view.View r4 = r13.f72836X
            com.apple.android.music.common.views.CustomTextButton r4 = (com.apple.android.music.common.views.CustomTextButton) r4
            r4.setVisibility(r7)
            android.view.View r4 = r13.f72840b0
            com.apple.android.music.common.views.CustomTextToggleButton r4 = (com.apple.android.music.common.views.CustomTextToggleButton) r4
            U8.b r5 = r13.f72937e0
            r4.setOnClickListener(r5)
            android.view.View r4 = r13.f72840b0
            com.apple.android.music.common.views.CustomTextToggleButton r4 = (com.apple.android.music.common.views.CustomTextToggleButton) r4
            java.lang.String r5 = "like"
            r4.setTag(r5)
            android.view.View r4 = r13.f72839a0
            com.apple.android.music.common.views.CustomTextButton r4 = (com.apple.android.music.common.views.CustomTextButton) r4
            U8.b r5 = r13.f72936d0
            r4.setOnClickListener(r5)
            android.view.View r4 = r13.f72839a0
            com.apple.android.music.common.views.CustomTextButton r4 = (com.apple.android.music.common.views.CustomTextButton) r4
            java.lang.String r5 = "share"
            r4.setTag(r5)
        L96:
            long r0 = r0 & r9
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La2
            android.view.View r13 = r13.f72840b0
            com.apple.android.music.common.views.CustomTextToggleButton r13 = (com.apple.android.music.common.views.CustomTextToggleButton) r13
            I2.a.a(r13, r8)
        La2:
            return
        La3:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> La3
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72939g0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8
            r2.f72939g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
