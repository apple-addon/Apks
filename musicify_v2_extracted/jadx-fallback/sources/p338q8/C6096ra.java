package p338q8;

/* JADX INFO: renamed from: q8.ra, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6096ra extends p338q8.AbstractC6080qa implements U8.b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f73382f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f73383g0;

    public C6096ra(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r3 = 2
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = 0
            r0 = r0[r3]
            r9 = r0
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            r4 = r10
            r5 = r11
            r6 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r10 = -1
            r4.f73383g0 = r10
            com.apple.android.music.common.CustomImageView r10 = r4.f73285X
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r4.f73286Y
            r10.setTag(r1)
            android.widget.LinearLayout r10 = r4.f73287Z
            r10.setTag(r1)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r10, r4)
            U8.b r10 = new U8.b
            r10.<init>(r4, r2)
            r4.f73382f0 = r10
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            android.view.View$OnClickListener r0 = r0.f73290c0
            if (r0 == 0) goto L7
            r0.onClick(r1)
        L7:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 26
            if (r1 != r5) goto L1c
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f73292e0 = r6
            monitor-enter(r4)
            long r5 = r4.f73383g0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f73383g0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 183(0xb7, float:2.56E-43)
            if (r1 != r5) goto L37
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f73289b0 = r6
            monitor-enter(r4)
            long r5 = r4.f73383g0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f73383g0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 114(0x72, float:1.6E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f73288a0 = r6
            monitor-enter(r4)
            long r5 = r4.f73383g0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f73383g0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 79
            if (r1 != r5) goto L6d
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r4.f73290c0 = r6
            monitor-enter(r4)
            long r5 = r4.f73383g0     // Catch: java.lang.Throwable -> L6a
            r2 = 8
            long r5 = r5 | r2
            r4.f73383g0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L88
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f73291d0 = r6
            monitor-enter(r4)
            long r5 = r4.f73383g0     // Catch: java.lang.Throwable -> L85
            r2 = 16
            long r5 = r5 | r2
            r4.f73383g0 = r5     // Catch: java.lang.Throwable -> L85
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L85:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            throw r5
        L88:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f73383g0     // Catch: java.lang.Throwable -> Lce
            r2 = 0
            r15.f73383g0 = r2     // Catch: java.lang.Throwable -> Lce
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lce
            java.lang.Integer r4 = r15.f73292e0
            java.lang.Integer r5 = r15.f73289b0
            java.lang.String r6 = r15.f73288a0
            java.lang.Boolean r7 = r15.f73291d0
            r8 = 34
            long r10 = r0 & r8
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L29
            if (r5 != 0) goto L1d
            r12 = 1
            goto L1e
        L1d:
            r12 = r11
        L1e:
            if (r10 == 0) goto L2a
            if (r12 == 0) goto L26
            r13 = 128(0x80, double:6.3E-322)
        L24:
            long r0 = r0 | r13
            goto L2a
        L26:
            r13 = 64
            goto L24
        L29:
            r12 = r11
        L2a:
            r13 = 36
            long r13 = r13 & r0
            int r10 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 == 0) goto L4a
            if (r12 == 0) goto L44
            android.widget.LinearLayout r5 = r15.f73287Z
            android.content.res.Resources r5 = r5.getResources()
            r9 = 2131166503(0x7f070527, float:1.7947253E38)
            float r5 = r5.getDimension(r9)
            goto L4b
        L44:
            int r5 = r5.intValue()
            float r5 = (float) r5
            goto L4b
        L4a:
            r5 = 0
        L4b:
            r12 = 32
            long r12 = r12 & r0
            int r9 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r9 == 0) goto L5e
            com.apple.android.music.common.CustomImageView r9 = r15.f73285X
            r9.setDefaultBackgroundVisible(r11)
            android.widget.LinearLayout r9 = r15.f73287Z
            U8.b r11 = r15.f73382f0
            r9.setOnClickListener(r11)
        L5e:
            r11 = 49
            long r11 = r11 & r0
            int r9 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r9 == 0) goto La9
            com.apple.android.music.common.CustomImageView r9 = r15.f73285X
            android.view.animation.PathInterpolator r11 = p338q8.T1.f71163a
            java.lang.String r11 = "view"
            kotlin.jvm.internal.l.g(r9, r11)
            android.content.Context r11 = r9.getContext()
            java.lang.String r12 = "getContext(...)"
            kotlin.jvm.internal.l.f(r11, r12)
            if (r7 != 0) goto L81
            r4 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r4 = r11.getColor(r4)
            goto La2
        L81:
            int[][] r11 = p258m7.d.l
            boolean r11 = r7.booleanValue()
            m7.d r11 = m7.d.b.a(r11)
            java.lang.String r12 = "it"
            kotlin.jvm.internal.l.g(r11, r12)
            int r11 = r11.f65124a
            if (r4 == 0) goto La1
            int r4 = r4.intValue()
            boolean r12 = r7.booleanValue()
            int r4 = com.apple.android.music.utils.F.a(r4, r11, r12)
            goto La2
        La1:
            r4 = r11
        La2:
            android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r4)
            r9.setImageTintList(r4)
        La9:
            if (r10 == 0) goto Lb0
            com.apple.android.music.common.views.CustomTextView r4 = r15.f73286Y
            I2.e.a(r4, r6)
        Lb0:
            r9 = 48
            long r0 = r0 & r9
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lc1
            com.apple.android.music.common.views.CustomTextView r0 = r15.f73286Y
            p338q8.T1.j(r0, r7)
            android.widget.LinearLayout r0 = r15.f73287Z
            p338q8.T1.g(r0, r7)
        Lc1:
            if (r8 == 0) goto Lcd
            android.widget.LinearLayout r0 = r15.f73287Z
            I2.f.d(r0, r5)
            android.widget.LinearLayout r15 = r15.f73287Z
            I2.f.e(r15, r5)
        Lcd:
            return
        Lce:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lce
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73383g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73383g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
