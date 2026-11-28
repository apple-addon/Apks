package p338q8;

/* JADX INFO: renamed from: q8.sf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6118sf extends p338q8.AbstractC6072q2 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73492b0 = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final p338q8.S6 f73493Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73494a0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 2
            r0.<init>(r1)
            p338q8.C6118sf.f73492b0 = r0
            java.lang.String r1 = "header_section_b2"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131559357(0x7f0d03bd, float:1.8744056E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C6118sf(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6118sf.f73492b0
            r1 = 2
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f73494a0 = r3
            r6 = r0[r1]
            q8.S6 r6 = (p338q8.S6) r6
            r5.f73493Z = r6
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
            long r3 = r2.f73494a0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73494a0 = r3     // Catch: java.lang.Throwable -> L12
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
            r1 = 95
            if (r1 != r6) goto L1c
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73242Y = r7
            monitor-enter(r5)
            long r6 = r5.f73494a0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f73494a0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L38
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.intValue()
            monitor-enter(r5)
            long r6 = r5.f73494a0     // Catch: java.lang.Throwable -> L35
            r2 = 4
            long r6 = r6 | r2
            r5.f73494a0 = r6     // Catch: java.lang.Throwable -> L35
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L35
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L35:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L35
            throw r6
        L38:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L57
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73241X = r7
            monitor-enter(r5)
            long r6 = r5.f73494a0     // Catch: java.lang.Throwable -> L54
            r3 = 1
            long r6 = r6 | r3
            r5.f73494a0 = r6     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L54:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            throw r6
        L57:
            r2 = 250(0xfa, float:3.5E-43)
            if (r2 != r6) goto L73
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.booleanValue()
            monitor-enter(r5)
            long r6 = r5.f73494a0     // Catch: java.lang.Throwable -> L70
            r3 = 8
            long r6 = r6 | r3
            r5.f73494a0 = r6     // Catch: java.lang.Throwable -> L70
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L70
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L70:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L70
            throw r6
        L73:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f73494a0     // Catch: java.lang.Throwable -> L69
            r2 = 0
            r12.f73494a0 = r2     // Catch: java.lang.Throwable -> L69
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L69
            com.apple.android.music.common.R0 r4 = r12.f73242Y
            com.apple.android.music.model.CollectionItemView r5 = r12.f73241X
            r6 = 18
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 20
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 17
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 24
            long r9 = r9 & r0
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 16
            long r0 = r0 & r10
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L47
            q8.S6 r0 = r12.f73493Z
            android.view.View r1 = r12.f30564d
            r2 = 2131099697(0x7f060031, float:1.7811755E38)
            int r1 = androidx.databinding.ViewDataBinding.p(r1, r2)
            r0.o0(r1)
            q8.S6 r0 = r12.f73493Z
            android.view.View r1 = r12.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r1 = r1.getDimension(r2)
            r0.r0(r1)
        L47:
            if (r8 == 0) goto L4e
            q8.S6 r0 = r12.f73493Z
            r0.p0(r5)
        L4e:
            if (r6 == 0) goto L55
            q8.S6 r0 = r12.f73493Z
            r0.q0(r4)
        L55:
            if (r9 == 0) goto L5c
            q8.S6 r0 = r12.f73493Z
            r0.getClass()
        L5c:
            if (r7 == 0) goto L63
            q8.S6 r0 = r12.f73493Z
            r0.getClass()
        L63:
            q8.S6 r12 = r12.f73493Z
            r12.m()
            return
        L69:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L69
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73494a0     // Catch: java.lang.Throwable -> Lc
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
            q8.S6 r4 = r4.f73493Z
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
            r0 = 16
            r2.f73494a0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.S6 r0 = r2.f73493Z
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
