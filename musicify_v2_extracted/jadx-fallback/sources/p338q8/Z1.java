package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z1 extends p338q8.Y1 {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71676j0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71677k0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f71678i0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 8
            r0.<init>(r1)
            p338q8.Z1.f71676j0 = r0
            java.lang.String r1 = "calendar_badge_large"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 5
            int[] r2 = new int[]{r2}
            r3 = 2131558754(0x7f0d0162, float:1.8742833E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Z1.f71677k0 = r0
            r1 = 2131362642(0x7f0a0352, float:1.834507E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131363692(0x7f0a076c, float:1.83472E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.z1 r5 = (p338q8.AbstractC6223z1) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71678i0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71678i0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L1c
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f71610h0 = r6
            monitor-enter(r4)
            long r5 = r4.f71678i0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r5 = r5 | r2
            r4.f71678i0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 103(0x67, float:1.44E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f71609g0 = r6
            monitor-enter(r4)
            long r5 = r4.f71678i0     // Catch: java.lang.Throwable -> L34
            r2 = 4
            long r5 = r5 | r2
            r4.f71678i0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f71606d0 = r6
            monitor-enter(r4)
            long r5 = r4.f71678i0     // Catch: java.lang.Throwable -> L4f
            r2 = 8
            long r5 = r5 | r2
            r4.f71678i0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L6d
            java.lang.String r6 = (java.lang.String) r6
            r4.f71607e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71678i0     // Catch: java.lang.Throwable -> L6a
            r2 = 16
            long r5 = r5 | r2
            r4.f71678i0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r1 = 295(0x127, float:4.13E-43)
            if (r1 != r5) goto L88
            java.lang.String r6 = (java.lang.String) r6
            r4.f71608f0 = r6
            monitor-enter(r4)
            long r5 = r4.f71678i0     // Catch: java.lang.Throwable -> L85
            r2 = 32
            long r5 = r5 | r2
            r4.f71678i0 = r5     // Catch: java.lang.Throwable -> L85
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
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.f71678i0     // Catch: java.lang.Throwable -> Lac
            r4 = 0
            r1.f71678i0 = r4     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lac
            java.lang.Integer r0 = r1.f71610h0
            java.lang.String r6 = r1.f71609g0
            java.lang.String r7 = r1.f71606d0
            java.lang.String r8 = r1.f71607e0
            java.lang.String r9 = r1.f71608f0
            r10 = 66
            long r12 = r2 & r10
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 0
            if (r12 == 0) goto L35
            int r0 = androidx.databinding.ViewDataBinding.e0(r0)
            if (r0 != 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = r13
        L26:
            if (r12 == 0) goto L31
            if (r0 == 0) goto L2e
            r14 = 256(0x100, double:1.265E-321)
        L2c:
            long r2 = r2 | r14
            goto L31
        L2e:
            r14 = 128(0x80, double:6.3E-322)
            goto L2c
        L31:
            if (r0 == 0) goto L35
            r13 = 8
        L35:
            r14 = 68
            long r14 = r14 & r2
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 72
            long r14 = r14 & r2
            int r12 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 80
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 96
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L50
            q8.z1 r0 = r1.f71600X
            r0.p0(r6)
        L50:
            r16 = 64
            long r16 = r2 & r16
            int r0 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r0 == 0) goto L85
            q8.z1 r0 = r1.f71600X
            android.view.View r6 = r1.f30564d
            r16 = r4
            r4 = 2131100656(0x7f0603f0, float:1.78137E38)
            int r4 = androidx.databinding.ViewDataBinding.p(r6, r4)
            r0.o0(r4)
            q8.z1 r0 = r1.f71600X
            android.view.View r4 = r1.f30564d
            r5 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r5)
            r0.q0(r4)
            q8.z1 r0 = r1.f71600X
            android.view.View r4 = r1.f30564d
            r5 = 2131099777(0x7f060081, float:1.7811917E38)
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r5)
            r0.s0(r4)
            goto L87
        L85:
            r16 = r4
        L87:
            if (r15 == 0) goto L8e
            q8.z1 r0 = r1.f71600X
            r0.r0(r9)
        L8e:
            long r2 = r2 & r10
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L98
            android.view.View r0 = r1.f71601Y
            r0.setVisibility(r13)
        L98:
            if (r14 == 0) goto L9f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71604b0
            I2.e.a(r0, r8)
        L9f:
            if (r12 == 0) goto La6
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71605c0
            I2.e.a(r0, r7)
        La6:
            q8.z1 r0 = r1.f71600X
            r0.m()
            return
        Lac:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lac
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71678i0     // Catch: java.lang.Throwable -> Lc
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
            q8.z1 r4 = r4.f71600X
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
            r0 = 64
            r2.f71678i0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.z1 r0 = r2.f71600X
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
