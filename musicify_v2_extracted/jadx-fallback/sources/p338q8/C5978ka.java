package p338q8;

/* JADX INFO: renamed from: q8.ka, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5978ka extends p338q8.AbstractC5817b1 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72805c0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p338q8.M5 f72806a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f72807b0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 2
            r0.<init>(r1)
            p338q8.C5978ka.f72805c0 = r0
            java.lang.String r1 = "grid_a_c"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131559318(0x7f0d0396, float:1.8743977E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5978ka(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5978ka.f72805c0
            r1 = 2
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f72807b0 = r3
            r6 = r0[r1]
            q8.M5 r6 = (p338q8.M5) r6
            r5.f72806a0 = r6
            if (r6 == 0) goto L1a
            r6.l = r5
        L1a:
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f72807b0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72807b0 = r3     // Catch: java.lang.Throwable -> L12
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
            r1 = 235(0xeb, float:3.3E-43)
            if (r1 != r6) goto L1d
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.booleanValue()
            monitor-enter(r5)
            long r6 = r5.f72807b0     // Catch: java.lang.Throwable -> L1a
            r2 = 2
            long r6 = r6 | r2
            r5.f72807b0 = r6     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1a
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1a
            throw r6
        L1d:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L3c
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71886Z = r6
            monitor-enter(r5)
            long r6 = r5.f72807b0     // Catch: java.lang.Throwable -> L39
            r2 = 4
            long r6 = r6 | r2
            r5.f72807b0 = r6     // Catch: java.lang.Throwable -> L39
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L39
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L39:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L39
            throw r6
        L3c:
            r1 = 95
            if (r1 != r6) goto L57
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71885Y = r7
            monitor-enter(r5)
            long r6 = r5.f72807b0     // Catch: java.lang.Throwable -> L54
            r2 = 8
            long r6 = r6 | r2
            r5.f72807b0 = r6     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L54:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            throw r6
        L57:
            r1 = 294(0x126, float:4.12E-43)
            if (r1 != r6) goto L73
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.intValue()
            monitor-enter(r5)
            long r6 = r5.f72807b0     // Catch: java.lang.Throwable -> L70
            r2 = 16
            long r6 = r6 | r2
            r5.f72807b0 = r6     // Catch: java.lang.Throwable -> L70
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L70
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L70:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L70
            throw r6
        L73:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L92
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f71884X = r7
            monitor-enter(r5)
            long r6 = r5.f72807b0     // Catch: java.lang.Throwable -> L8f
            r3 = 1
            long r6 = r6 | r3
            r5.f72807b0 = r6     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8f
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L8f:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8f
            throw r6
        L92:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f72807b0     // Catch: java.lang.Throwable -> L50
            r2 = 0
            r13.f72807b0 = r2     // Catch: java.lang.Throwable -> L50
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L50
            int r4 = r13.f71886Z
            com.apple.android.music.common.R0 r5 = r13.f71885Y
            com.apple.android.music.model.CollectionItemView r6 = r13.f71884X
            r7 = 34
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 36
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 40
            long r9 = r9 & r0
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 48
            long r10 = r10 & r0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 33
            long r0 = r0 & r11
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2e
            q8.M5 r0 = r13.f72806a0
            r0.o0(r6)
        L2e:
            if (r9 == 0) goto L35
            q8.M5 r0 = r13.f72806a0
            r0.p0(r5)
        L35:
            if (r7 == 0) goto L3c
            q8.M5 r0 = r13.f72806a0
            r0.getClass()
        L3c:
            if (r10 == 0) goto L43
            q8.M5 r0 = r13.f72806a0
            r0.getClass()
        L43:
            if (r8 == 0) goto L4a
            q8.M5 r0 = r13.f72806a0
            r0.setPosition(r4)
        L4a:
            q8.M5 r13 = r13.f72806a0
            r13.m()
            return
        L50:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L50
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72807b0     // Catch: java.lang.Throwable -> Lc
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
            q8.M5 r4 = r4.f72806a0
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
            r0 = 32
            r2.f72807b0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.M5 r0 = r2.f72806a0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
