package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Fe extends p338q8.Ee {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f69954f0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p338q8.J6 f69955c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.recyclerview.AbsolutePeekCarousel f69956d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f69957e0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.Fe.f69954f0 = r0
            java.lang.String r1 = "header_section_a"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 2
            int[] r2 = new int[]{r2}
            r3 = 2131559351(0x7f0d03b7, float:1.8744044E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public Fe(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.Fe.f69954f0
            r1 = 3
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f69957e0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            r6 = 2
            r6 = r0[r6]
            q8.J6 r6 = (p338q8.J6) r6
            r5.f69955c0 = r6
            if (r6 == 0) goto L20
            r6.l = r5
        L20:
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = r0[r1]
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r6 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r6
            r5.f69956d0 = r6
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
            com.apple.android.music.model.PageModule r5 = (com.apple.android.music.model.PageModule) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f69957e0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f69957e0 = r3     // Catch: java.lang.Throwable -> L12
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
            r5.f69883Y = r7
            monitor-enter(r5)
            long r6 = r5.f69957e0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f69957e0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 420(0x1a4, float:5.89E-43)
            if (r1 != r6) goto L37
            f8.g r7 = (p119f8.g) r7
            r5.f69884Z = r7
            monitor-enter(r5)
            long r6 = r5.f69957e0     // Catch: java.lang.Throwable -> L34
            r2 = 4
            long r6 = r6 | r2
            r5.f69957e0 = r6     // Catch: java.lang.Throwable -> L34
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L34:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            throw r6
        L37:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L56
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69885a0 = r6
            monitor-enter(r5)
            long r6 = r5.f69957e0     // Catch: java.lang.Throwable -> L53
            r2 = 8
            long r6 = r6 | r2
            r5.f69957e0 = r6     // Catch: java.lang.Throwable -> L53
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L53:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            throw r6
        L56:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L75
            com.apple.android.music.model.PageModule r7 = (com.apple.android.music.model.PageModule) r7
            r5.n0(r1, r7)
            r5.f69882X = r7
            monitor-enter(r5)
            long r6 = r5.f69957e0     // Catch: java.lang.Throwable -> L72
            r3 = 1
            long r6 = r6 | r3
            r5.f69957e0 = r6     // Catch: java.lang.Throwable -> L72
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L72:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            throw r6
        L75:
            r2 = 357(0x165, float:5.0E-43)
            if (r2 != r6) goto L90
            androidx.recyclerview.widget.RecyclerView$t r7 = (androidx.recyclerview.widget.RecyclerView.t) r7
            r5.f69886b0 = r7
            monitor-enter(r5)
            long r6 = r5.f69957e0     // Catch: java.lang.Throwable -> L8d
            r3 = 16
            long r6 = r6 | r3
            r5.f69957e0 = r6     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L8d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8d
            throw r6
        L90:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f69957e0     // Catch: java.lang.Throwable -> L47
            r2 = 0
            r14.f69957e0 = r2     // Catch: java.lang.Throwable -> L47
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L47
            com.apple.android.music.common.R0 r4 = r14.f69883Y
            f8.g r8 = r14.f69884Z
            int r11 = r14.f69885a0
            com.apple.android.music.model.PageModule r7 = r14.f69882X
            androidx.recyclerview.widget.RecyclerView$t r9 = r14.f69886b0
            r5 = 34
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r12 = 61
            long r12 = r12 & r0
            int r6 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r5 == 0) goto L23
            q8.J6 r5 = r14.f69955c0
            r5.p0(r4)
        L23:
            r4 = 33
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L34
            q8.J6 r0 = r14.f69955c0
            r0.o0(r7)
            androidx.databinding.f r0 = r14.f30570k
            r0.p()
        L34:
            if (r6 == 0) goto L41
            androidx.databinding.f r0 = r14.f30570k
            r5 = r0
            q8.w0 r5 = (p338q8.InterfaceC6171w0) r5
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r6 = r14.f69956d0
            r10 = 7
            p338q8.G0.E(r5, r6, r7, r8, r9, r10, r11)
        L41:
            q8.J6 r14 = r14.f69955c0
            r14.m()
            return
        L47:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L47
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69957e0     // Catch: java.lang.Throwable -> Lc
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
            q8.J6 r4 = r4.f69955c0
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
            r2.f69957e0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.J6 r0 = r2.f69955c0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
