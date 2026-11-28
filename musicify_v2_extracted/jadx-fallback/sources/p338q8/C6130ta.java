package p338q8;

/* JADX INFO: renamed from: q8.ta, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6130ta extends p338q8.AbstractC6113sa {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73560i0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73561h0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6130ta.f73560i0 = r0
            r1 = 2131364585(0x7f0a0ae9, float:1.8349011E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364576(0x7f0a0ae0, float:1.8348993E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 260(0x104, float:3.64E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f73463d0 = r5
            monitor-enter(r4)
            long r5 = r4.f73561h0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f73561h0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L3b
            java.lang.String r6 = (java.lang.String) r6
            r4.f73462c0 = r6
            monitor-enter(r4)
            long r5 = r4.f73561h0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f73561h0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 214(0xd6, float:3.0E-43)
            if (r1 != r5) goto L5a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f73466g0 = r5
            monitor-enter(r4)
            long r5 = r4.f73561h0     // Catch: java.lang.Throwable -> L57
            r2 = 4
            long r5 = r5 | r2
            r4.f73561h0 = r5     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L57:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L75
            java.lang.String r6 = (java.lang.String) r6
            r4.f73464e0 = r6
            monitor-enter(r4)
            long r5 = r4.f73561h0     // Catch: java.lang.Throwable -> L72
            r2 = 8
            long r5 = r5 | r2
            r4.f73561h0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 215(0xd7, float:3.01E-43)
            if (r1 != r5) goto L94
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f73465f0 = r5
            monitor-enter(r4)
            long r5 = r4.f73561h0     // Catch: java.lang.Throwable -> L91
            r2 = 16
            long r5 = r5 | r2
            r4.f73561h0 = r5     // Catch: java.lang.Throwable -> L91
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L91:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            throw r5
        L94:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f73561h0     // Catch: java.lang.Throwable -> L6c
            r2 = 0
            r15.f73561h0 = r2     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L6c
            boolean r4 = r15.f73463d0
            java.lang.String r5 = r15.f73462c0
            boolean r6 = r15.f73466g0
            java.lang.String r7 = r15.f73464e0
            boolean r8 = r15.f73465f0
            r9 = 48
            long r11 = r0 & r9
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r12 = 0
            if (r11 == 0) goto L2b
            if (r11 == 0) goto L26
            if (r8 == 0) goto L23
            r13 = 128(0x80, double:6.3E-322)
        L21:
            long r0 = r0 | r13
            goto L26
        L23:
            r13 = 64
            goto L21
        L26:
            if (r8 == 0) goto L29
            goto L2b
        L29:
            r12 = 8
        L2b:
            r13 = 40
            long r13 = r13 & r0
            int r8 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r8 == 0) goto L37
            com.apple.android.music.common.views.CustomEditText r8 = r15.f73457X
            I2.e.a(r8, r7)
        L37:
            long r7 = r0 & r9
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L47
            com.apple.android.music.common.views.CustomEditText r7 = r15.f73457X
            r7.setVisibility(r12)
            android.view.View r7 = r15.f73460a0
            r7.setVisibility(r12)
        L47:
            r7 = 36
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L53
            com.apple.android.music.common.views.CustomEditText r7 = r15.f73457X
            r7.setEnabled(r6)
        L53:
            r6 = 34
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L5f
            com.apple.android.music.common.views.CustomEditText r6 = r15.f73458Y
            I2.e.a(r6, r5)
        L5f:
            r5 = 33
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6b
            com.apple.android.music.common.views.CustomEditText r15 = r15.f73458Y
            r15.setEnabled(r4)
        L6b:
            return
        L6c:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L6c
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73561h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73561h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
