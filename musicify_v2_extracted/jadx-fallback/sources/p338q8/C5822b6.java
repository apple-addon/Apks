package p338q8;

/* JADX INFO: renamed from: q8.b6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5822b6 extends p338q8.AbstractC5805a6 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71917g0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.LinearLayout f71918c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p338q8.J6 f71919d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.recyclerview.AbsolutePeekCarousel f71920e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f71921f0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.C5822b6.f71917g0 = r0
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

    public C5822b6(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5822b6.f71917g0
            r1 = 3
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f71921f0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f71918c0 = r6
            r6.setTag(r2)
            r6 = 2
            r6 = r0[r6]
            q8.J6 r6 = (p338q8.J6) r6
            r5.f71919d0 = r6
            if (r6 == 0) goto L2a
            r6.l = r5
        L2a:
            r6 = r0[r1]
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r6 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r6
            r5.f71920e0 = r6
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
            long r3 = r2.f71921f0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71921f0 = r3     // Catch: java.lang.Throwable -> L12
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
            r1 = 420(0x1a4, float:5.89E-43)
            if (r1 != r6) goto L1c
            f8.g r7 = (p119f8.g) r7
            r5.f71824Z = r7
            monitor-enter(r5)
            long r6 = r5.f71921f0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f71921f0 = r6     // Catch: java.lang.Throwable -> L19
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
            if (r1 != r6) goto L3b
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71825a0 = r6
            monitor-enter(r5)
            long r6 = r5.f71921f0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f71921f0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 95
            if (r1 != r6) goto L56
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71823Y = r7
            monitor-enter(r5)
            long r6 = r5.f71921f0     // Catch: java.lang.Throwable -> L53
            r2 = 8
            long r6 = r6 | r2
            r5.f71921f0 = r6     // Catch: java.lang.Throwable -> L53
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
            r5.f71822X = r7
            monitor-enter(r5)
            long r6 = r5.f71921f0     // Catch: java.lang.Throwable -> L72
            r3 = 1
            long r6 = r6 | r3
            r5.f71921f0 = r6     // Catch: java.lang.Throwable -> L72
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
            r5.f71826b0 = r7
            monitor-enter(r5)
            long r6 = r5.f71921f0     // Catch: java.lang.Throwable -> L8d
            r3 = 16
            long r6 = r6 | r3
            r5.f71921f0 = r6     // Catch: java.lang.Throwable -> L8d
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
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.f71921f0     // Catch: java.lang.Throwable -> L90
            r4 = 0
            r1.f71921f0 = r4     // Catch: java.lang.Throwable -> L90
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L90
            f8.g r9 = r1.f71824Z
            int r12 = r1.f71825a0
            com.apple.android.music.common.R0 r0 = r1.f71823Y
            com.apple.android.music.model.PageModule r8 = r1.f71822X
            androidx.recyclerview.widget.RecyclerView$t r10 = r1.f71826b0
            r6 = 55
            long r13 = r2 & r6
            int r11 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 33
            r15 = 0
            if (r11 == 0) goto L48
            long r16 = r2 & r13
            int r11 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r11 == 0) goto L48
            if (r8 == 0) goto L2b
            boolean r15 = r8.getHasExtraBackgroundColor()
        L2b:
            if (r11 == 0) goto L37
            if (r15 == 0) goto L34
            r16 = 128(0x80, double:6.3E-322)
        L31:
            long r2 = r2 | r16
            goto L37
        L34:
            r16 = 64
            goto L31
        L37:
            android.widget.LinearLayout r11 = r1.f71918c0
            if (r15 == 0) goto L44
            r15 = 2131100656(0x7f0603f0, float:1.78137E38)
        L3e:
            int r11 = androidx.databinding.ViewDataBinding.p(r11, r15)
            r15 = r11
            goto L48
        L44:
            r15 = 2131099697(0x7f060031, float:1.7811755E38)
            goto L3e
        L48:
            r16 = 40
            long r16 = r2 & r16
            int r11 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            long r13 = r13 & r2
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 == 0) goto L67
            android.widget.LinearLayout r13 = r1.f71918c0
            android.graphics.drawable.ColorDrawable r14 = new android.graphics.drawable.ColorDrawable
            r14.<init>(r15)
            r13.setBackground(r14)
            q8.J6 r13 = r1.f71919d0
            r13.o0(r8)
            androidx.databinding.f r13 = r1.f30570k
            r13.p()
        L67:
            if (r11 == 0) goto L6e
            q8.J6 r11 = r1.f71919d0
            r11.p0(r0)
        L6e:
            r13 = 36
            long r13 = r13 & r2
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 == 0) goto L7a
            q8.J6 r0 = r1.f71919d0
            r0.setPosition(r12)
        L7a:
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L8a
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r7 = r1.f71920e0
            r11 = 1
            p338q8.G0.E(r6, r7, r8, r9, r10, r11, r12)
        L8a:
            q8.J6 r0 = r1.f71919d0
            r0.m()
            return
        L90:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L90
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71921f0     // Catch: java.lang.Throwable -> Lc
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
            q8.J6 r4 = r4.f71919d0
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
            r2.f71921f0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.J6 r0 = r2.f71919d0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
